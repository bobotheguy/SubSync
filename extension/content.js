//Netflix subtitle


let container = document.querySelector(".atvwebplayersdk-captions-text")

let previousSubtitle = "";

let observerOptions = {
    characterData: true,
    childList: true,
    subtree: true
};

function logChanges() {
        let subtitleText = document.querySelector(".atvwebplayersdk-captions-text")?.innerText
        if (!subtitleText?.trim()) {
                div.textContent = "";
                return;
        }
        if(previousSubtitle !== subtitleText){
                console.log(subtitleText)
                chrome.runtime.sendMessage({
                    subtitleText: subtitleText
                }).then(response => {
                           console.log(response.translatedText);
                           div.textContent = response.translatedText;
                       });
                previousSubtitle = subtitleText





        }

}

const observer = new MutationObserver(logChanges);
observer.observe(document.body, observerOptions);

function CreateDiv(){
    console.log("Created");
    var div = document.createElement("div");
    div.style.width = "80%";
    div.style.height = "auto";
    div.style.left = "50%";
    div.style.transform = "translateX(-50%)";
    div.style.textAlign = "center";
    div.style.fontSize = "24px";
    div.style.position = "fixed";
    div.style.bottom = "100px";
    div.style.zIndex = "99999";
    div.style.color = "white";
    div.style.backgroundColor = "rgba(0, 0, 0, 0.6)";
    div.style.pointerEvents = "none";
    document.body.appendChild(div);

    return div
}

const div = CreateDiv();


console.log("Loaded");




