SUMMARY = "Minimal stub DLT client library"
DESCRIPTION = "ABI-compatible stand-in for libdlt.so.2 that prints every DLT_LOG \
call to stdout instead of talking to a dlt-daemon. Built purely for the ramdisk's \
early-boot environment."
HOMEPAGE = "https://www.codelinaro.org/"
PR = "r0"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta-qti-bsp/files/common-licenses/${LICENSE};md5=3771d4920bd6cdb8cbdf1e8344489ee0"

FILESPATH =+ "${WORKSPACE}:"

SRC_URI = "file://telematics/platform/oss/dlt-stub/"
SRC_DIR = "${WORKSPACE}/telematics/platform/oss/dlt-stub"
S = "${WORKDIR}/telematics/platform/oss/dlt-stub"

inherit autotools-brokensep deploy

do_deploy() {
    install -d ${DEPLOYDIR}/dlt-stub
    install -m 0755 ${D}${libdir}/libdlt.so.2.18.10 ${DEPLOYDIR}/dlt-stub/
    cp -a ${D}${libdir}/libdlt.so.2 ${DEPLOYDIR}/dlt-stub/
}

addtask deploy after do_install
