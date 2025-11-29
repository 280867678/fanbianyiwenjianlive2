package com.lahm.library;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;

/* renamed from: com.lahm.library.f */
/* loaded from: classes2.dex */
public class EmulatorCheckUtil {
    private EmulatorCheckUtil() {
    }

    /* compiled from: EmulatorCheckUtil.java */
    /* renamed from: com.lahm.library.f$a */
    /* loaded from: classes2.dex */
    private static class C4726a {

        /* renamed from: a */
        private static final EmulatorCheckUtil f26814a = new EmulatorCheckUtil();

        private C4726a() {
        }
    }

    /* renamed from: a */
    public static final EmulatorCheckUtil m14545a() {
        return C4726a.f26814a;
    }

    /* renamed from: a */
    public boolean m14544a(Context context, EmulatorCheckCallback eVar) {
        if (context != null) {
            String b = m14542b("gsm.version.baseband");
            int i = (b == null || b.contains("1.0.0.0")) ? 1 : 0;
            String b2 = m14542b("ro.build.flavor");
            if (b2 == null || b2.contains("vbox") || b2.contains("sdk_gphone")) {
                i++;
            }
            String b3 = m14542b("ro.product.board");
            if (b3 == null || (b3.contains("android") || b3.contains("goldfish"))) {
                i++;
            }
            String b4 = m14542b("ro.board.platform");
            if (b4 == null || b4.contains("android")) {
                i++;
            }
            String b5 = m14542b("ro.hardware");
            if (b5 == null) {
                i++;
            } else if (b5.toLowerCase().contains("ttvm")) {
                i += 10;
            } else if (b5.toLowerCase().contains("nox")) {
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
            int a = m14543a(CommandUtil.m14562a().m14559b("pm list package -3"));
            if (a < 5) {
                i++;
            }
            String str3 = "userAppNum" + a;
            String b6 = CommandUtil.m14562a().m14559b("cat /proc/self/cgroup");
            if (b6 == null) {
                i++;
            }
            if (eVar != null) {
                StringBuffer stringBuffer = new StringBuffer("ceshi start|");
                stringBuffer.append(b);
                stringBuffer.append("|");
                stringBuffer.append(b2);
                stringBuffer.append("|");
                stringBuffer.append(b3);
                stringBuffer.append("|");
                stringBuffer.append(b4);
                stringBuffer.append("|");
                stringBuffer.append(b5);
                stringBuffer.append("|");
                stringBuffer.append(str);
                stringBuffer.append("|");
                stringBuffer.append(str2);
                stringBuffer.append("|");
                stringBuffer.append(str3);
                stringBuffer.append("|");
                stringBuffer.append(b6);
                stringBuffer.append("|end");
                eVar.m14546a(stringBuffer.toString());
            }
            return i > 3;
        }
        throw new IllegalArgumentException("context must not be null");
    }

    /* renamed from: a */
    private int m14543a(String str) {
        return str.split("package:").length;
    }

    /* renamed from: b */
    private String m14542b(String str) {
        String a = CommandUtil.m14562a().m14560a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return a;
    }
}
