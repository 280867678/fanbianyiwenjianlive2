package com.kuaishou.weapon.p0;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import org.fourthline.cling.model.Namespace;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ᴵ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0208 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m2231(Context context) {
        try {
            return C0075.m1491(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m2232() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m2234("/data", true) ? 1 : 0);
            jSONObject.put("1", m2234("/system/bin", true) ? 1 : 0);
            jSONObject.put("2", m2234("/system/lib", true) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2233(String str) {
        return new File(File.separator + "proc" + File.separator + str).canWrite();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2234(String str, boolean z) {
        String sb;
        FileOutputStream fileOutputStream;
        if (z) {
            try {
                str = str + "/-" + System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb = sb2.toString();
            } catch (Throwable unused) {
                fileOutputStream = null;
                if (fileOutputStream != null) {
                }
            }
        } else {
            sb = "";
        }
        File file = new File(str);
        file.exists();
        fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(sb.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
            if (z) {
                file.delete();
            }
            try {
                fileOutputStream.close();
                return true;
            } catch (Exception unused2) {
                return true;
            }
        } catch (Throwable unused3) {
            if (fileOutputStream != null) {
                return false;
            }
            try {
                fileOutputStream.close();
                return false;
            } catch (Exception unused4) {
                return false;
            }
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject m2235() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m2234("/sys", true) ? 1 : 0);
            jSONObject.put("1", m2234("/sbin", true) ? 1 : 0);
            jSONObject.put("2", m2234("/etc", true) ? 1 : 0);
            jSONObject.put("3", m2234(Namespace.DEVICE, true) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public boolean m2236(String str) {
        return m2234(str, false);
    }
}
