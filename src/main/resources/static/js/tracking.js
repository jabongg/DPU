let map;
let marker;
let infoWindow;

function getVehicleId() {

    const params = new URLSearchParams(window.location.search);
    const id = params.get("vehicleId");

    if (!id) {
        console.error("vehicleId missing in URL");
        alert("vehicleId missing in URL. Example: tracking.html?vehicleId=1");
        return null;
    }

    return id;
}

function initMap() {

    const vehicleId = getVehicleId();

    if (!vehicleId) return;

    map = new google.maps.Map(document.getElementById("map"), {
        zoom: 15,
        center: { lat: 22.5726, lng: 88.3639 }
    });

    infoWindow = new google.maps.InfoWindow(); // ✅ important

    fetchLocation(vehicleId);

    setInterval(() => {
        fetchLocation(vehicleId);
    }, 3000);

}

function fetchLocation(vehicleId) {

    fetch("/track/" + vehicleId)
        .then(res => res.json())
        .then(data => {

            const position = {
                lat: data.latitude,
                lng: data.longitude
            };

            const infoContent = `
                <div>
                    <b>Vehicle Info</b><br>
                    Device: ${data.deviceId}<br>
                    Speed: ${data.speed.toFixed(1)} km/h<br>
                    Ignition: ${data.ignition ? "ON" : "OFF"}
                </div>
            `;

            if (!marker) {

                marker = new google.maps.Marker({
                    position: position,
                    map: map,
                    title: "Device: " + data.deviceId,
                    icon: {
                        url: "/car.png",
                        scaledSize: new google.maps.Size(40, 40)
                    }
                });

                marker.addListener("click", () => {
                    infoWindow.setContent(infoContent);
                    infoWindow.open(map, marker);
                });

            } else {

                marker.setPosition(position);

                // update popup content for new data
                infoWindow.setContent(infoContent);
            }

            map.panTo(position);
        });
}