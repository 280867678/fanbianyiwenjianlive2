package com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import android.util.Log;
import java.lang.reflect.Field;

public class NativeBitmapFactory {
    static Field nativeIntField;
    static boolean nativeLibLoaded;
    static boolean notLoadAgain;

    private static native Bitmap createBitmap(int i, int i2, int i3, boolean z);

    private static native Bitmap createBitmap19(int i, int i2, int i3, boolean z);

    private static native boolean init();

    private static native boolean release();

    @android.annotation.SuppressLint({"NewApi"})
    private static boolean testLib() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory.testLib():boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = nativeIntField;
        r1 = 0;
        if (r0 != 0) goto L_0x0006;
        return r1;
        r0 = 0;
        r2 = android.graphics.Bitmap.Config.ARGB_8888;
        r3 = 1;
        r4 = 2;
        r0 = createNativeBitmap(r4, r4, r2, r3);
        if (r0 == 0) goto L_0x001f;
        r2 = r0.getWidth();
        if (r2 != r4) goto L_0x001f;
        r2 = r0.getHeight();
        if (r2 != r4) goto L_0x001f;
        r2 = 1;
        goto L_0x0020;
        r2 = 0;
        if (r2 == 0) goto L_0x0064;
        r4 = android.os.Build.VERSION.SDK_INT;
        r5 = 17;
        if (r4 < r5) goto L_0x0031;
        r4 = r0.isPremultiplied();
        if (r4 != 0) goto L_0x0031;
        r0.setPremultiplied(r3);
        r3 = new android.graphics.Canvas;
        r3.<init>(r0);
        r4 = new android.graphics.Paint;
        r4.<init>();
        r6 = -65536; // 0xffffffffffff0000 float:NaN double:NaN;
        r4.setColor(r6);
        r6 = 1101004800; // 0x41a00000 float:20.0 double:5.439686476E-315;
        r4.setTextSize(r6);
        r7 = 0;
        r8 = 0;
        r6 = r0.getWidth();
        r9 = (float) r6;
        r6 = r0.getHeight();
        r10 = (float) r6;
        r6 = r3;
        r11 = r4;
        r6.drawRect(r7, r8, r9, r10, r11);
        r6 = "TestLib";
        r7 = 0;
        r3.drawText(r6, r7, r7, r4);
        r3 = android.os.Build.VERSION.SDK_INT;
        if (r3 < r5) goto L_0x0064;
        r2 = r0.isPremultiplied();
        if (r0 == 0) goto L_0x0069;
        r0.recycle();
        return r2;
        r1 = move-exception;
        goto L_0x0094;
        if (r0 == 0) goto L_0x0072;
        r0.recycle();
        return r1;
    L_0x0073:
        r2 = move-exception;
        r3 = "NativeBitmapFactory";
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "exception:";
        r4.append(r5);
        r2 = r2.toString();
        r4.append(r2);
        r2 = r4.toString();
        android.util.Log.e(r3, r2);
        if (r0 == 0) goto L_0x0093;
        r0.recycle();
        return r1;
        if (r0 == 0) goto L_0x0099;
        r0.recycle();
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory.testLib():boolean");
    }

    public static boolean isInNativeAlloc() {
        if (VERSION.SDK_INT >= 11) {
            if (!nativeLibLoaded || nativeIntField == null) {
                return false;
            }
        }
        return true;
    }

    public static void loadLibs() {
        if (!notLoadAgain) {
            if (!DeviceUtils.isRealARMArch() && !DeviceUtils.isRealX86Arch()) {
                notLoadAgain = true;
                nativeLibLoaded = false;
            } else if (!nativeLibLoaded) {
                try {
                    StringBuilder stringBuilder;
                    if (VERSION.SDK_INT < 11 || VERSION.SDK_INT >= 23) {
                        notLoadAgain = true;
                        nativeLibLoaded = false;
                        if (nativeLibLoaded) {
                            if (init()) {
                                release();
                                notLoadAgain = true;
                                nativeLibLoaded = false;
                            } else {
                                initField();
                                if (!testLib()) {
                                    release();
                                    notLoadAgain = true;
                                    nativeLibLoaded = false;
                                }
                            }
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("loaded");
                        stringBuilder.append(nativeLibLoaded);
                        Log.e("NativeBitmapFactory", stringBuilder.toString());
                    }
                    System.loadLibrary("ndkbitmap");
                    nativeLibLoaded = true;
                    if (nativeLibLoaded) {
                        if (init()) {
                            initField();
                            if (testLib()) {
                                release();
                                notLoadAgain = true;
                                nativeLibLoaded = false;
                            }
                        } else {
                            release();
                            notLoadAgain = true;
                            nativeLibLoaded = false;
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("loaded");
                    stringBuilder.append(nativeLibLoaded);
                    Log.e("NativeBitmapFactory", stringBuilder.toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    notLoadAgain = true;
                    nativeLibLoaded = false;
                } catch (Error e2) {
                    e2.printStackTrace();
                    notLoadAgain = true;
                    nativeLibLoaded = false;
                }
            }
        }
    }

    public static synchronized void releaseLibs() {
        synchronized (NativeBitmapFactory.class) {
            boolean z = nativeLibLoaded;
            nativeIntField = null;
            nativeLibLoaded = false;
            if (z) {
                release();
            }
        }
    }

    static void initField() {
        try {
            nativeIntField = Config.class.getDeclaredField("nativeInt");
            nativeIntField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            nativeIntField = null;
            e.printStackTrace();
        }
    }

    public static int getNativeConfig(Config config) {
        try {
            if (nativeIntField == null) {
                return 0;
            }
            return nativeIntField.getInt(config);
        } catch (Config config2) {
            config2.printStackTrace();
            return 0;
        } catch (Config config22) {
            config22.printStackTrace();
            return 0;
        }
    }

    public static Bitmap createBitmap(int i, int i2, Config config) {
        boolean z;
        if (!config.equals(Config.ARGB_4444)) {
            if (!config.equals(Config.ARGB_8888)) {
                z = false;
                return createBitmap(i, i2, config, z);
            }
        }
        z = true;
        return createBitmap(i, i2, config, z);
    }

    public static void recycle(Bitmap bitmap) {
        bitmap.recycle();
    }

    public static synchronized Bitmap createBitmap(int i, int i2, Config config, boolean z) {
        synchronized (NativeBitmapFactory.class) {
            if (nativeLibLoaded) {
                if (nativeIntField != null) {
                    i = createNativeBitmap(i, i2, config, z);
                    return i;
                }
            }
            i = Bitmap.createBitmap(i, i2, config);
            return i;
        }
    }

    private static Bitmap createNativeBitmap(int i, int i2, Config config, boolean z) {
        int nativeConfig = getNativeConfig(config);
        if (VERSION.SDK_INT == 19) {
            return createBitmap19(i, i2, nativeConfig, z);
        }
        return createBitmap(i, i2, nativeConfig, z);
    }
}
