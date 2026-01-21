FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "file://eth0.network \
            file://25-usb.network \
"

do_install:append () {
    install -D -m 0644  ${WORKDIR}/eth0.network ${D}${sysconfdir}/systemd/network/10-eth0.network
    install -D -m 0644  ${WORKDIR}/25-usb.network ${D}${sysconfdir}/systemd/network/25-usb.network
}

FILES:${PN} += "${sysconfdir}/systemd/*"
FILES:${PN} += "${sysconfdir}/udev/*"
