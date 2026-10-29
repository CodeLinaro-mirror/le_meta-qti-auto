SUMMARY = "Minimal stub DIAG client library"
DESCRIPTION = "ABI-compatible stand-in for libdiag.so.1 that prints every \
legacy F3/MSG log call to stdout instead of talking to a real diag driver. \
Built purely for the ramdisk's early-boot environment."
HOMEPAGE = "https://www.codelinaro.org/"
PR = "r0"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta-qti-bsp/files/common-licenses/${LICENSE};md5=3771d4920bd6cdb8cbdf1e8344489ee0"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://telematics/platform/oss/diag-stub/"
SRC_DIR = "${WORKSPACE}/telematics/platform/oss/diag-stub"
S = "${WORKDIR}/telematics/platform/oss/diag-stub"

inherit autotools-brokensep deploy

do_deploy() {
    install -d ${DEPLOYDIR}/diag-stub
    install -m 0755 ${D}${libdir}/libdiag.so.1.0.0 ${DEPLOYDIR}/diag-stub/
    cp -a ${D}${libdir}/libdiag.so.1 ${DEPLOYDIR}/diag-stub/
}

addtask deploy after do_install
