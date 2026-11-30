# Builds the misc-modules examples (hello, faulty, ...) from the assignment 7
# ldd3 repository and installs an init script that loads faulty and hello at
# boot.
SUMMARY = "misc-modules examples from Linux Device Drivers, 3rd edition"

# The ldd3 sources carry their own (BSD-like) license text, not a common one
LICENSE = "LDD3"
NO_GENERIC_LICENSE[LDD3] = "LICENSE"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f098732a73b5f6f3430472f5b094ffdb"

# module must come before FILES:${PN}: module.bbclass resets FILES:${PN}
inherit module update-rc.d

SRC_URI = "git://github.com/hanpov/aesd-ldd3.git;protocol=https;branch=main \
           file://misc-modules-start-stop \
          "
PV = "1.0+git"
SRCREV = "e3ccea860f7b132601c2c2344fcfb730b77d1350"

# Build only the misc-modules directory, against the target kernel. The
# Makefile there adds ../include to the include path, so S must stay the
# repository root.
EXTRA_OEMAKE += "-C ${STAGING_KERNEL_DIR} M=${S}/misc-modules"
MODULES_MODULE_SYMVERS_LOCATION = "misc-modules"

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "misc-modules-start-stop"
INITSCRIPT_PARAMS:${PN} = "defaults 98"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${UNPACKDIR}/misc-modules-start-stop ${D}${sysconfdir}/init.d/
}

FILES:${PN} += "${sysconfdir}/init.d/misc-modules-start-stop"
