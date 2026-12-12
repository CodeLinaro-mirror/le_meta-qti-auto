SUMMARY = "Minimal stub liblog (Android logcat) client library"
DESCRIPTION = "ABI-compatible stand-in for liblog.so.0 that prints every \
__android_log_print() call to stdout instead of talking to a real \
logd/logcat backend. Built purely for the ramdisk's early-boot environment."
HOMEPAGE = "https://www.codelinaro.org/"
PR = "r0"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta-qti-bsp/files/common-licenses/${LICENSE};md5=3771d4920bd6cdb8cbdf1e8344489ee0"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://telematics/platform/oss/logcat-stub/"
SRC_DIR = "${WORKSPACE}/telematics/platform/oss/logcat-stub"
S = "${WORKDIR}/telematics/platform/oss/logcat-stub"

inherit autotools-brokensep deploy

do_deploy() {
    install -d ${DEPLOYDIR}/logcat-stub
    install -m 0755 ${D}${libdir}/liblog.so.0.0.0 ${DEPLOYDIR}/logcat-stub/
    cp -a ${D}${libdir}/liblog.so.0 ${DEPLOYDIR}/logcat-stub/
}

addtask deploy after do_install
