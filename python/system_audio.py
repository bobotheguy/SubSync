import sys


import pyaudiowpatch as pyaudio
import numpy as np
from scipy.signal import resample_poly
import math


p = pyaudio.PyAudio()
device = p.get_default_wasapi_loopback()

print(device)
target_sr = 16000
orig_sr = int(device["defaultSampleRate"])
# 2. Find the simplest integer ratio (up / down)
gcd = math.gcd(orig_sr, target_sr)
up = target_sr // gcd
down = orig_sr // gcd




stream = p.open(
    format=pyaudio.paInt16,
    channels=device["maxInputChannels"],
    rate=int(device["defaultSampleRate"]),
    input=True,
    input_device_index=device["index"],
    frames_per_buffer=1024
)

def convert_to_usable(data):
    #Converting to mono channel
    samples = np.frombuffer(data, dtype="<i2")
    samples = samples.reshape(-1, device["maxInputChannels"])
    mono_audio = np.mean(samples, axis=1)
    # 3. Resample (axis=0 handles both mono 1D and stereo 2D arrays)

    resampled_data = resample_poly(mono_audio, up, down, axis=0)

    resampled_data = np.clip(resampled_data, -32768, 32767).astype("<i2")
    return resampled_data.tobytes()






while True:

    data = stream.read(1024)
    converted_data = convert_to_usable(data)
    sys.stdout.buffer.write(converted_data)
    sys.stdout.buffer.flush()


