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
const kuldesGomb = urlap.querySelector("button[type='submit']");
const applicationApiUrl = "http://localhost:8080/api/applications";
let kivalasztottWorkshopId = null;

jelentkezesGombok.forEach(gomb => {
  gomb.addEventListener("click", () => {
    const workshopNeve = gomb.dataset.workshop;
    kivalasztottWorkshopId = Number(gomb.dataset.workshopId);

    workshopInput.value = workshopNeve;
    kivalasztottSzoveg.textContent = "Kiválasztott workshop: " + workshopNeve;

    uzenet.textContent = "";
    uzenet.className = "";
  });
});

urlap.addEventListener("submit", async function(event) {
  event.preventDefault();

  const nev = nevInput.value.trim();
  const email = emailInput.value.trim();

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

  if (kivalasztottWorkshopId === null) {
    uzenet.textContent = "Kérlek, válassz ki egy workshopot!";
    uzenet.classList.add("hiba");
    return;
  }

  kuldesGomb.disabled = true;

  try {
    const response = await fetch(applicationApiUrl, {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        name: nev,
        email: email,
        workshopId: kivalasztottWorkshopId
      })
    });

    const data = await response.json();

    if (!response.ok) {
      const hibak = data.errors ? Object.values(data.errors).join(" ") : "A jelentkezést nem sikerült elküldeni.";
      uzenet.textContent = hibak;
      uzenet.classList.add("hiba");
      return;
    }

    uzenet.textContent = "Köszönjük a jelentkezést! Hamarosan felvesszük veled a kapcsolatot.";
    uzenet.classList.add("siker");

    nevInput.value = "";
    emailInput.value = "";
    workshopInput.value = "";
    kivalasztottWorkshopId = null;
    kivalasztottSzoveg.textContent = "Még nem választottál workshopot.";
  } catch (error) {
    uzenet.textContent = "A backend nem érhető el. Indítsd el a Spring Boot alkalmazást.";
    uzenet.classList.add("hiba");
  } finally {
    kuldesGomb.disabled = false;
  }
});
