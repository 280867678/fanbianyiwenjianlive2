package com.lahm.library;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;

/* compiled from: EmulatorCheckUtil.java */
/* loaded from: classes2.dex */
public class f {

    /* compiled from: EmulatorCheckUtil.java */
    /* loaded from: classes2.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final f f7752a = new f();

        private b() {
        }
    }

    public static final f a() {
        return b.f7752a;
    }

    private int b(String str) {
        return str.split("package:").length;
    }

    private f() {
    }

    public boolean a(Context context, e eVar) {
        if (context != null) {
            String a2 = a("gsm.version.baseband");
            int i = (a2 == null || a2.contains("1.0.0.0")) ? 1 : 0;
            String a3 = a("ro.build.flavor");
            if (a3 == null || a3.contains("vbox") || a3.contains("sdk_gphone")) {
                i++;
            }
            String a4 = a("ro.product.board");
            if (a4 == null || (a4.contains("android") || a4.contains("goldfish"))) {
                i++;
            }
            String a5 = a("ro.board.platform");
            if (a5 == null || a5.contains("android")) {
                i++;
            }
            String a6 = a("ro.hardware");
            if (a6 == null) {
                i++;
            } else if (a6.toLowerCase().contains("ttvm") || a6.toLowerCase().contains("nox")) {
                i += 10;
            }
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
            if (!hasSystemFeature) {
                i++;
            }
            String str = hasSystemFeature ? "support CameraFlash" : "unsupport CameraFlash";
            int size = ((SensorManager) context.getSystemService("sensor")).getSensorList(-1).size();
            if (size < 7) {
                i++;
            }
            String str2 = "sensorNum" + size;
            int b2 = b(c.a().a("pm list package -3"));
            if (b2 < 5) {
                i++;
            }
            String str3 = "userAppNum" + b2;
            String a7 = c.a().a("cat /proc/self/cgroup");
            if (a7 == null) {
                i++;
            }
            if (eVar != null) {
                StringBuffer stringBuffer = new StringBuffer("ceshi start|");
                stringBuffer.append(a2);
                stringBuffer.append("|");
                stringBuffer.append(a3);
                stringBuffer.append("|");
                stringBuffer.append(a4);
                stringBuffer.append("|");
                stringBuffer.append(a5);
                stringBuffer.append("|");
                stringBuffer.append(a6);
                stringBuffer.append("|");
                stringBuffer.append(str);
                stringBuffer.append("|");
                stringBuffer.append(str2);
                stringBuffer.append("|");
                stringBuffer.append(str3);
                stringBuffer.append("|");
                stringBuffer.append(a7);
                stringBuffer.append("|end");
                eVar.a(stringBuffer.toString());
            }
            return i > 3;
        }
        throw new IllegalArgumentException("context must not be null");
    }

    private String a(String str) {
        String b2 = c.a().b(str);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        return b2;
    }
}
