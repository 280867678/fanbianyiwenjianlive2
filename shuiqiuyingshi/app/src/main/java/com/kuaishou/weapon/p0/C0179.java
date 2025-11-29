package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.kuaishou.weapon.p0.jni.A;
import org.json.JSONArray;

/* renamed from: com.kuaishou.weapon.p0.ˋ */
/* loaded from: classes6.dex */
public class C0179 {

    /* renamed from: ʻ */
    public Context f474;

    /* renamed from: ʼ */
    public int f475;

    /* renamed from: ʽ */
    public C0145 f476;

    public C0179(Context context) {
        this.f475 = 0;
        this.f474 = context;
        C0145 m1703 = C0145.m1703(context);
        this.f476 = m1703;
        if (m1703 != null) {
            this.f475 = m1703.m1706(C0145.f316, 0);
        }
    }

    /* renamed from: ʻ */
    public JSONArray m1893(int i) {
        return m1894(i);
    }

    /* renamed from: ʼ */
    public JSONArray m1894(int i) {
        JSONArray jSONArray = new JSONArray();
        try {
            PackageManager packageManager = this.f474.getPackageManager();
            for (int i2 = 1000; i2 <= 19999; i2++) {
                String[] strArr = null;
                try {
                    strArr = packageManager.getPackagesForUid(i2);
                } catch (Exception unused) {
                }
                if (strArr != null) {
                    for (String str : strArr) {
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                            if (i != 1 || (packageInfo.applicationInfo.flags & 1) != 1) {
                                C0177 c0177 = new C0177(packageInfo, this.f474);
                                c0177.m1883();
                                jSONArray.put(c0177.m1867());
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return jSONArray;
    }

    /* renamed from: ʽ */
    public JSONArray m1895(int i) {
        try {
            return m1893(i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʾ */
    public JSONArray m1896(int i) {
        try {
            new A(this.f474, i);
            JSONArray jsonObject = A.getJsonObject();
            JSONArray jSONArray = new JSONArray();
            if (jsonObject != null) {
                for (int i2 = 0; i2 < jsonObject.length(); i2++) {
                    jSONArray.put(jsonObject.get(i2));
                }
                A.setJsonObject(null);
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
