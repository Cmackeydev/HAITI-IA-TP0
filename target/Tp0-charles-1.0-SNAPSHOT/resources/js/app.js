function copierTexte(elementId) {
    var el = document.getElementById(elementId);
    if (!el) return;
    var texte = el.value || el.innerText || "";
    if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(texte).catch(function () {
            copierFallback(el);
        });
    } else {
        copierFallback(el);
    }
}

function copierFallback(el) {
    el.select();
    document.execCommand("copy");
}

// Faire défiler la zone de conversation vers le bas après chaque chargement
window.addEventListener("load", function () {
    var conv = document.getElementById("mainForm:conversation");
    if (conv) {
        conv.scrollTop = conv.scrollHeight;
    }
});
