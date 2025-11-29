package com.alipay.sdk.p208h;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.p200a.C1869a;
import com.p401ta.utdid2.device.UTDevice;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;

/* renamed from: com.alipay.sdk.h.b */
/* loaded from: classes.dex */
public final class C1916b {

    /* renamed from: b */
    private static C1916b f8292b;

    /* renamed from: a */
    public Context f8293a;

    private C1916b() {
    }

    /* renamed from: a */
    public static C1916b m16403a() {
        if (f8292b == null) {
            f8292b = new C1916b();
        }
        return f8292b;
    }

    /* renamed from: a */
    public final void m16402a(Context context) {
        this.f8293a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static boolean m16400b() {
        String[] strArr = {"/system/xbin/", "/system/bin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            try {
                String str = strArr[i] + "su";
                if (new File(str).exists()) {
                    String a = m16401a(new String[]{"ls", "-l", str});
                    if (!TextUtils.isEmpty(a)) {
                        if (a.indexOf("root") != a.lastIndexOf("root")) {
                            return true;
                        }
                    }
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    private static String m16401a(String[] strArr) {
        String str = "";
        Process process = null;
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(strArr);
            processBuilder.redirectErrorStream(false);
            process = processBuilder.start();
            DataOutputStream dataOutputStream = new DataOutputStream(process.getOutputStream());
            str = new DataInputStream(process.getInputStream()).readLine();
            dataOutputStream.writeBytes("exit\n");
            dataOutputStream.flush();
            process.waitFor();
        } catch (Throwable unused) {
        }
        try {
            process.destroy();
        } catch (Exception unused2) {
            return str;
        }
    }

    /* renamed from: c */
    public final String m16399c() {
        try {
            return UTDevice.getUtdid(this.f8293a);
        } catch (Throwable th) {
            C1869a.m16486a("third", "GetUtdidEx", th);
            return "";
        }
    }
}
