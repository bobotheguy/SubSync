
chrome.runtime.onMessage.addListener(
    (message, sender, sendResponse) => {
        postData(message.subtitleText).then(translatedText => {
        sendResponse({
            translatedText: translatedText
        });

        });
    return true;
    }
);
async function postData(subtitleText) {
  const url = 'http://localhost:8080/translate';
  const payload = {
    q: subtitleText,
    source: "en",
    target: "zh",
    format: "text"
  };

  try {
    const response = await fetch(url, {
      method: 'POST', // Specify the HTTP method
      headers: {
        'Content-Type': 'application/json', // Tell the server you're sending JSON
        // 'Authorization': 'Bearer YOUR_TOKEN' // Add auth tokens here if needed
      },
      body: JSON.stringify(payload) // Convert the JS object into a JSON string
    });
    console.log("Response status:", response.status);

    // fetch() doesn't throw on HTTP errors (like 404 or 500), so check response.ok
    if (!response.ok) {
      throw new Error(`HTTP error! Status: ${response.status}`);
    }

    const result = await response.json(); // Parse the JSON response

    console.log(result);

    console.log(result.translatedText);
    return result.translatedText



  } catch (error) {
    console.error('Error:', error);
  }



}

