console.log("ARQUIVO DE BLOQUEIO CARREGOU");
window.focus();

console.log("FOCO FORÇADO");

function bloquearTecla(event) {

    if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "p") {

        console.warn("CTRL P BLOQUEADO");

        event.preventDefault();
        event.stopPropagation();
        event.stopImmediatePropagation();

        return false;
    }

}


window.addEventListener("keydown", bloquearTecla, true);

document.addEventListener("keydown", bloquearTecla, true);


// Bloqueia qualquer chamada direta de impressão
window.print = function () {
    console.warn("window.print bloqueado");
    return false;
};


document.addEventListener("keydown", function (event) {

    // Bloqueia Ctrl + P
    if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "p") {

        console.log("Ctrl + P bloqueado");

        event.preventDefault();
        event.stopPropagation();
        event.stopImmediatePropagation();

        return false;
    }


    // Bloqueia Ctrl + S
    if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "s") {

        console.log("Ctrl + S bloqueado");

        event.preventDefault();
        event.stopPropagation();
        event.stopImmediatePropagation();

        return false;
    }


    // Bloqueia Ctrl + I
    if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "i") {

        console.log("Ctrl + I bloqueado");

        event.preventDefault();
        event.stopPropagation();
        event.stopImmediatePropagation();

        return false;
    }


    // Bloqueia F12
    if (event.key === "F12") {

        console.log("F12 bloqueado");

        event.preventDefault();
        event.stopImmediatePropagation();

        return false;
    }
    // Ctrl + Shift + S
    if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "s") {

        console.log("Ctrl + S / Ctrl + Shift + S bloqueado");

        event.preventDefault();
        event.stopPropagation();
        event.stopImmediatePropagation();

        return false;
    }


}, true);


// Bloqueia evento de impressão
window.addEventListener("beforeprint", function () {
    console.warn("beforeprint bloqueado");
    return false;
});