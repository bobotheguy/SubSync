//Netflix subtitle


let container = document.querySelector(".player-timedtext")

let previousSubtitle = "";

let observerOptions = {
    characterData: true,
    childList: true,
    subtree: true
};

function logChanges() {
        let subtitleText = document.querySelector(".player-timedtext")?.innerText

        if(previousSubtitle !== subtitleText){
                console.log(subtitleText)
                if (!subtitleText?.trim()) {
                    return;
                }
                chrome.runtime.sendMessage({
                    subtitleText: subtitleText
                });

                previousSubtitle = subtitleText
        }




}

const observer = new MutationObserver(logChanges);
observer.observe(document.body, observerOptions);


