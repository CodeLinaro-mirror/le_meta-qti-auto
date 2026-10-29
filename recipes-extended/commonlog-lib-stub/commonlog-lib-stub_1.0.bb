SUMMARY = "Minimal stub CLOG client library"
DESCRIPTION = "ABI-compatible stand-in for libclog.so.1 that prints every CLOG_LOG \
call to stdout as instead of routing to the real DLT/DIAG/syslog/logcat/file backends. \
Built purely for the FDE ramdisk's early-boot environment."

HOMEPAGE = "https://www.codelinaro.org/"
PR = "r0"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta-qti-bsp/files/common-licenses/${LICENSE};md5=3771d4920bd6cdb8cbdf1e8344489ee0"

FILESPATH =+ "${WORKSPACE}:"

SRC_URI = "file://telematics/platform/oss/commonlog/commonlog-lib-stub/"
SRC_DIR = "${WORKSPACE}/telematics/platform/oss/commonlog/commonlog-lib-stub"
S = "${WORKDIR}/telematics/platform/oss/commonlog/commonlog-lib-stub"

inherit autotools-brokensep deploy

do_deploy() {
    install -d ${DEPLOYDIR}/commonlog-lib-stub
    install -m 0755 ${D}${libdir}/libclog.so.1.0.0 ${DEPLOYDIR}/commonlog-lib-stub/
    cp -a ${D}${libdir}/libclog.so.1 ${DEPLOYDIR}/commonlog-lib-stub/
}

addtask deploy after do_install
