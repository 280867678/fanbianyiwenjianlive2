package com.eclipsesource.p057v8;

import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* renamed from: com.eclipsesource.v8.PlatformDetector */
public class PlatformDetector {

    /* renamed from: com.eclipsesource.v8.PlatformDetector$Arch */
    public static class Arch {
        public static String getName() {
            String property = System.getProperty("os.arch");
            String normalizeArch = PlatformDetector.normalizeArch(property);
            if (!normalizeArch.equals("unknown")) {
                return normalizeArch;
            }
            throw new UnsatisfiedLinkError("Unsupported arch: " + property);
        }
    }

    /* renamed from: com.eclipsesource.v8.PlatformDetector$OS */
    public static class C1272OS {
        public static String getName() {
            String property = System.getProperty("os.name");
            String normalizeOs = PlatformDetector.normalizeOs(property);
            String property2 = System.getProperty("java.specification.vendor");
            if (PlatformDetector.normalize(property2).contains(Platform.ANDROID) || normalizeOs.contains(Platform.ANDROID)) {
                return Platform.ANDROID;
            }
            if (!normalizeOs.equals("unknown")) {
                return normalizeOs;
            }
            throw new UnsatisfiedLinkError("Unsupported platform/vendor: " + property + " / " + property2);
        }

        public static boolean isWindows() {
            return getName().equals(Platform.WINDOWS);
        }

        public static boolean isMac() {
            return getName().equals(Platform.MACOSX);
        }

        public static boolean isLinux() {
            return getName().equals(Platform.LINUX);
        }

        public static boolean isNativeClient() {
            return getName().equals(Platform.NATIVE_CLIENT);
        }

        public static boolean isAndroid() {
            return getName().equals(Platform.ANDROID);
        }

        public static String getLibFileExtension() {
            if (isWindows()) {
                return "dll";
            }
            if (isMac()) {
                return "dylib";
            }
            if (isLinux() || isAndroid() || isNativeClient()) {
                return "so";
            }
            throw new UnsatisfiedLinkError("Unsupported platform library-extension for: " + getName());
        }
    }

    /* renamed from: com.eclipsesource.v8.PlatformDetector$Vendor */
    public static class Vendor {
        private static final String LINUX_ID_PREFIX = "ID=";
        private static final String[] LINUX_OS_RELEASE_FILES = {"/etc/os-release", "/usr/lib/os-release"};
        private static final String REDHAT_RELEASE_FILE = "/etc/redhat-release";

        public static String getName() {
            if (C1272OS.isWindows()) {
                return "microsoft";
            }
            if (C1272OS.isMac()) {
                return "apple";
            }
            if (C1272OS.isLinux()) {
                return getLinuxOsReleaseId();
            }
            if (C1272OS.isAndroid()) {
                return "google";
            }
            throw new UnsatisfiedLinkError("Unsupported vendor: " + getName());
        }

        private static String getLinuxOsReleaseId() {
            for (String str : LINUX_OS_RELEASE_FILES) {
                File file = new File(str);
                if (file.exists()) {
                    return parseLinuxOsReleaseFile(file);
                }
            }
            File file2 = new File(REDHAT_RELEASE_FILE);
            if (file2.exists()) {
                return parseLinuxRedhatReleaseFile(file2);
            }
            throw new UnsatisfiedLinkError("Unsupported linux vendor: " + getName());
        }

        private static String parseLinuxOsReleaseFile(File file) {
            BufferedReader bufferedReader;
            Throwable th;
            BufferedReader bufferedReader2 = null;
            String str = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), EncryptUtil.CHARSET));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            if (readLine.startsWith(LINUX_ID_PREFIX)) {
                                str = PlatformDetector.normalizeOsReleaseValue(readLine.substring(3));
                                break;
                            }
                        } else {
                            break;
                        }
                    } catch (IOException unused) {
                        closeQuietly(bufferedReader);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        closeQuietly(bufferedReader2);
                        throw th;
                    }
                }
                closeQuietly(bufferedReader);
                return str;
            } catch (IOException unused2) {
                bufferedReader = null;
                closeQuietly(bufferedReader);
                return null;
            } catch (Throwable th3) {
                th = th3;
                closeQuietly(bufferedReader2);
                throw th;
            }
        }

        private static String parseLinuxRedhatReleaseFile(File file) {
            BufferedReader bufferedReader;
            Throwable th;
            String str = "centos";
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), EncryptUtil.CHARSET));
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String lowerCase = readLine.toLowerCase(Locale.US);
                        if (!lowerCase.contains(str)) {
                            if (lowerCase.contains("fedora")) {
                                str = "fedora";
                            } else if (lowerCase.contains("red hat enterprise linux")) {
                                str = "rhel";
                            } else {
                                closeQuietly(bufferedReader);
                                return null;
                            }
                        }
                        closeQuietly(bufferedReader);
                        return str;
                    }
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    th = th2;
                    closeQuietly(bufferedReader);
                    throw th;
                }
            } catch (IOException unused2) {
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                closeQuietly(bufferedReader);
                throw th;
            }
            closeQuietly(bufferedReader);
            return null;
        }

        private static void closeQuietly(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static String normalizeOsReleaseValue(String str) {
        return str.trim().replace("\"", "");
    }

    /* access modifiers changed from: private */
    public static String normalizeOs(String str) {
        String normalize = normalize(str);
        if (normalize.startsWith("aix")) {
            return "aix";
        }
        if (normalize.startsWith("hpux")) {
            return "hpux";
        }
        if (normalize.startsWith("os400") && (normalize.length() <= 5 || !Character.isDigit(normalize.charAt(5)))) {
            return "os400";
        }
        if (normalize.startsWith(Platform.ANDROID)) {
            return Platform.ANDROID;
        }
        if (normalize.startsWith(Platform.LINUX)) {
            return Platform.LINUX;
        }
        if (normalize.startsWith(Platform.NATIVE_CLIENT)) {
            return Platform.NATIVE_CLIENT;
        }
        if (normalize.startsWith(Platform.MACOSX) || normalize.startsWith("osx")) {
            return Platform.MACOSX;
        }
        if (normalize.startsWith("freebsd")) {
            return "freebsd";
        }
        if (normalize.startsWith("openbsd")) {
            return "openbsd";
        }
        if (normalize.startsWith("netbsd")) {
            return "netbsd";
        }
        if (normalize.startsWith("solaris") || normalize.startsWith("sunos")) {
            return "sunos";
        }
        if (normalize.startsWith(Platform.WINDOWS)) {
            return Platform.WINDOWS;
        }
        return "unknown";
    }

    /* access modifiers changed from: private */
    public static String normalizeArch(String str) {
        String normalize = normalize(str);
        if (normalize.matches("^(x8664|amd64|ia32e|em64t|x64)$")) {
            return "x86_64";
        }
        if (normalize.matches("^(x8632|x86|i[3-6]86|ia32|x32)$")) {
            return "x86_32";
        }
        if (normalize.matches("^(ia64|itanium64)$")) {
            return "itanium_64";
        }
        if (normalize.matches("^(sparc|sparc32)$")) {
            return "sparc_32";
        }
        if (normalize.matches("^(sparcv9|sparc64)$")) {
            return "sparc_64";
        }
        if (normalize.matches("^(arm|arm32)$") || normalize.startsWith("armv7")) {
            return "arm_32";
        }
        if ("aarch64".equals(normalize) || normalize.startsWith("armv8")) {
            return "aarch_64";
        }
        if (normalize.matches("^(ppc|ppc32)$")) {
            return "ppc_32";
        }
        if ("ppc64".equals(normalize)) {
            return "ppc_64";
        }
        if ("ppc64le".equals(normalize)) {
            return "ppcle_64";
        }
        if ("s390".equals(normalize)) {
            return "s390_32";
        }
        return "s390x".equals(normalize) ? "s390_64" : "unknown";
    }

    /* access modifiers changed from: private */
    public static String normalize(String str) {
        return str == null ? "" : str.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
    }
}
