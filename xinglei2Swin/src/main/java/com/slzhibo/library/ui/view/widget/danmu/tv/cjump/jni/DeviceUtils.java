package com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class DeviceUtils {
    public static final String ABI_MIPS = "mips";
    public static final String ABI_X86 = "x86";
    private static final int EM_386 = 3;
    private static final int EM_AARCH64 = 183;
    private static final int EM_ARM = 40;
    private static final int EM_MIPS = 8;
    private static ARCH sArch = ARCH.Unknown;

    public enum ARCH {
        Unknown,
        ARM,
        X86,
        MIPS,
        ARM64
    }

    public static synchronized ARCH getMyCpuArch() {
        IOException e;
        ARCH arch;
        FileNotFoundException e2;
        Throwable th;
        synchronized (DeviceUtils.class) {
            byte[] bArr = new byte[20];
            File file = new File(Environment.getRootDirectory(), "lib/libc.so");
            if (file.canRead()) {
                RandomAccessFile randomAccessFile = null;
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                    try {
                        randomAccessFile2.readFully(bArr);
                        int i = bArr[18] | (bArr[19] << 8);
                        if (i == 3) {
                            sArch = ARCH.X86;
                        } else if (i == 8) {
                            sArch = ARCH.MIPS;
                        } else if (i == 40) {
                            sArch = ARCH.ARM;
                        } else if (i != EM_AARCH64) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("libc.so is unknown arch: ");
                            stringBuilder.append(Integer.toHexString(i));
                            Log.e("NativeBitmapFactory", stringBuilder.toString());
                        } else {
                            sArch = ARCH.ARM64;
                        }
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e3) {
                            e = e3;
                            e.printStackTrace();
                            arch = sArch;
                            return arch;
                        }
                    } catch (FileNotFoundException e4) {
                        e2 = e4;
                        randomAccessFile = randomAccessFile2;
                        e2.printStackTrace();
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e5) {
                                e = e5;
                                e.printStackTrace();
                                arch = sArch;
                                return arch;
                            }
                        }
                        arch = sArch;
                        return arch;
                    } catch (IOException e6) {
                        e = e6;
                        randomAccessFile = randomAccessFile2;
                        try {
                            e.printStackTrace();
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e7) {
                                    e = e7;
                                    e.printStackTrace();
                                    arch = sArch;
                                    return arch;
                                }
                            }
                            arch = sArch;
                            return arch;
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile2 = randomAccessFile;
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e9) {
                    e2 = e9;
                    e2.printStackTrace();
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    arch = sArch;
                    return arch;
                } catch (IOException e10) {
                    e = e10;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    arch = sArch;
                    return arch;
                }
            }
            arch = sArch;
        }
        return arch;
    }

    public static String get_CPU_ABI() {
        return Build.CPU_ABI;
    }

    public static java.lang.String get_CPU_ABI2() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = android.os.Build.class;	 Catch:{ Exception -> 0x0018 }
        r2 = "CPU_ABI2";	 Catch:{ Exception -> 0x0018 }
        r1 = r1.getDeclaredField(r2);	 Catch:{ Exception -> 0x0018 }
        if (r1 != 0) goto L_0x000c;	 Catch:{ Exception -> 0x0018 }
    L_0x000b:
        return r0;	 Catch:{ Exception -> 0x0018 }
    L_0x000c:
        r1 = r1.get(r0);	 Catch:{ Exception -> 0x0018 }
        r2 = r1 instanceof java.lang.String;	 Catch:{ Exception -> 0x0018 }
        if (r2 != 0) goto L_0x0015;	 Catch:{ Exception -> 0x0018 }
    L_0x0014:
        return r0;	 Catch:{ Exception -> 0x0018 }
    L_0x0015:
        r1 = (java.lang.String) r1;	 Catch:{ Exception -> 0x0018 }
        return r1;
    L_0x0018:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.DeviceUtils.get_CPU_ABI2():java.lang.String");
    }

    public static boolean supportABI(String str) {
        String _cpu_abi = get_CPU_ABI();
        boolean z = true;
        if (!TextUtils.isEmpty(_cpu_abi) && _cpu_abi.equalsIgnoreCase(str)) {
            return true;
        }
        if (TextUtils.isEmpty(get_CPU_ABI2()) || _cpu_abi.equalsIgnoreCase(str) == null) {
            z = false;
        }
        return z;
    }

    public static boolean supportX86() {
        return supportABI("x86");
    }

    public static boolean supportMips() {
        return supportABI(ABI_MIPS);
    }

    public static boolean isARMSimulatedByX86() {
        return !supportX86() && ARCH.X86.equals(getMyCpuArch());
    }

    public static boolean isMiBox2Device() {
        return Build.MANUFACTURER.equalsIgnoreCase("Xiaomi") && Build.PRODUCT.equalsIgnoreCase("dredd");
    }

    public static boolean isMagicBoxDevice() {
        String str = "MagicBox";
        return Build.MANUFACTURER.equalsIgnoreCase(str) && Build.PRODUCT.equalsIgnoreCase(str);
    }

    public static boolean isProblemBoxDevice() {
        if (!isMiBox2Device()) {
            if (!isMagicBoxDevice()) {
                return false;
            }
        }
        return true;
    }

    public static boolean isRealARMArch() {
        return (supportABI("armeabi-v7a") || supportABI("armeabi")) && ARCH.ARM.equals(getMyCpuArch());
    }

    public static boolean isRealX86Arch() {
        ARCH myCpuArch = getMyCpuArch();
        if (!supportABI("x86")) {
            if (!ARCH.X86.equals(myCpuArch)) {
                return false;
            }
        }
        return true;
    }
}
