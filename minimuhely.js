const szuroGombok = document.querySelectorAll(".szuro");
const workshopKartyak = document.querySelectorAll(".workshop-kartya");

szuroGombok.forEach(gomb => {
  gomb.addEventListener("click", () => {
    const kivalasztottKategoria = gomb.dataset.szuro;

    szuroGombok.forEach(btn => btn.classList.remove("active"));
    gomb.classList.add("active");

    workshopKartyak.forEach(kartya => {
      const kartyaKategoria = kartya.dataset.kategoria;

      if (kivalasztottKategoria === "osszes" || kivalasztottKategoria === kartyaKategoria) {
        kartya.style.display = "block";
      } else {
        kartya.style.display = "none";
      }
    });
  });
});

const jelentkezesGombok = document.querySelectorAll(".jelentkezes-gomb");
const workshopInput = document.getElementById("workshop");
const kivalasztottSzoveg = document.getElementById("kivalasztott-szoveg");

const urlap = document.getElementById("jelentkezes-urlap");
const nevInput = document.getElementById("nev");
const emailInput = document.getElementById("email");
const uzenet = document.getElementById("uzenet");

jelentkezesGombok.forEach(gomb => {
  gomb.addEventListener("click", () => {
    const workshopNeve = gomb.dataset.workshop;

    workshopInput.value = workshopNeve;
    kivalasztottSzoveg.textContent = "Kiválasztott workshop: " + workshopNeve;

    uzenet.textContent = "";
    uzenet.className = "";
  });
});

urlap.addEventListener("submit", function(event) {
  event.preventDefault();

  const nev = nevInput.value.trim();
  const email = emailInput.value.trim();
  const workshop = workshopInput.value.trim();

  uzenet.className = "";

  if (nev === "") {
    uzenet.textContent = "Kérlek, add meg a neved!";
    uzenet.classList.add("hiba");
    return;
  }

  if (email === "") {
    uzenet.textContent = "Kérlek, add meg az email címed!";
    uzenet.classList.add("hiba");
    return;
  }

  if (!email.includes("@") || !email.includes(".")) {
    uzenet.textContent = "Kérlek, érvényes email címet adj meg!";
    uzenet.classList.add("hiba");
    return;
  }

  if (workshop === "") {
    uzenet.textContent = "Kérlek, válassz ki egy workshopot!";
    uzenet.classList.add("hiba");
    return;
  }

  uzenet.textContent = "Köszönjük a jelentkezést! Hamarosan felvesszük veled a kapcsolatot.";
  uzenet.classList.add("siker");

  nevInput.value = "";
  emailInput.value = "";
});