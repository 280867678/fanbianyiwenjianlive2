package com.tencent.qmsp.sdk.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qmsp.sdk.a.c;
import com.tencent.qmsp.sdk.d.d;
import com.tencent.qmsp.sdk.f.g;
import com.tencent.qmsp.sdk.f.k;
import e.u.d.a.a.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public List<d.b> f6550a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public SharedPreferences f6551b;

    public b() {
        Context context;
        this.f6551b = null;
        context = a.getContext();
        this.f6551b = context.getSharedPreferences(a(d.f6573b), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
        /*
            r1 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x0024
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x000f
            goto L_0x0024
        L_0x000f:
            java.lang.String r0 = "2"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0021
            android.content.Context r2 = com.tencent.qmsp.sdk.app.QmspSDK.getContext()
            r0 = 0
            java.io.File r2 = r2.getExternalFilesDir(r0)
            goto L_0x002c
        L_0x0021:
            java.lang.String r2 = ""
            goto L_0x0030
        L_0x0024:
            android.content.Context r2 = com.tencent.qmsp.sdk.app.QmspSDK.getContext()
            java.io.File r2 = r2.getFilesDir()
        L_0x002c:
            java.lang.String r2 = r2.getParent()
        L_0x0030:
            java.lang.String r0 = java.io.File.separator
            boolean r0 = r2.endsWith(r0)
            if (r0 != 0) goto L_0x0051
            java.lang.String r0 = java.io.File.separator
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L_0x0051
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = java.io.File.separator
            r0.append(r2)
            java.lang.String r2 = r0.toString()
        L_0x0051:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = java.io.File.separator
            boolean r3 = r3.endsWith(r0)
            if (r3 == 0) goto L_0x006e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            goto L_0x0078
        L_0x006e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = java.io.File.separator
        L_0x0078:
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.d.b.a(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private String a(byte[] bArr) {
        return k.a(bArr);
    }

    private boolean a(String str, long j, long j2) {
        int i2;
        int i3;
        if (str == null || !str.equals(ResourceDrawableDecoder.ANDROID_PACKAGE_NAME) || j < 0 || j2 < 0) {
            return false;
        }
        long j3 = Build.VERSION.SDK_INT;
        if (i2 == 0 && i3 == 0) {
            return true;
        }
        return (i2 != 0 || i3 <= 0) ? (i2 <= 0 || i3 != 0) ? i2 > 0 && i3 > 0 && j3 >= j && j3 <= j2 : j3 >= j : j3 <= j2;
    }

    private boolean a(String str, String str2) {
        if (!(str == null || str2 == null)) {
            String replace = str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
            String replace2 = str2.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
            boolean equals = replace.equals("*");
            boolean equals2 = replace2.equals("*");
            if (equals && equals2) {
                return true;
            }
            String c2 = c.c();
            if (TextUtils.isEmpty(c2)) {
                return false;
            }
            try {
                return (!equals || equals2) ? (equals || !equals2) ? !equals && !equals2 && b(c2, replace2) <= 0 && b(c2, replace) >= 0 : b(c2, replace) >= 0 : b(c2, replace2) <= 0;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    private int b(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int length = split.length < split2.length ? split.length : split2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int parseInt = Integer.parseInt(split[i2]);
            int parseInt2 = Integer.parseInt(split2[i2]);
            if (parseInt > parseInt2) {
                return 1;
            }
            if (parseInt < parseInt2) {
                return -1;
            }
        }
        return 0;
    }

    private String b() {
        return com.tencent.qmsp.sdk.a.b.c() + a(d.f6572a);
    }

    private boolean b(String str) {
        if (str == null) {
            return false;
        }
        String replace = str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
        if (replace.equals("*")) {
            return true;
        }
        String str2 = Build.CPU_ABI;
        String[] split = replace.split(",");
        if (split == null) {
            return false;
        }
        for (String str3 : split) {
            if (str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    private boolean c(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getLong(a(d.f6578g[0]));
            jSONObject.getBoolean(a(d.f6578g[1]));
            JSONArray jSONArray = jSONObject.getJSONArray(a(d.f6578g[2]));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                d.b bVar = new d.b();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                bVar.f6588a = jSONObject2.getLong(a(d.f6578g[3]));
                bVar.f6589b = jSONObject2.getLong(a(d.f6578g[4]));
                jSONObject2.getLong(a(d.f6578g[7]));
                bVar.f6590c = jSONObject2.getString(a(d.f6578g[5]));
                bVar.f6591d = jSONObject2.getString(a(d.f6578g[6]));
                bVar.f6592e = jSONObject2.getString(a(d.f6578g[8]));
                bVar.f6593f = jSONObject2.getLong(a(d.f6578g[15]));
                bVar.f6594g = jSONObject2.getLong(a(d.f6578g[16]));
                bVar.j = jSONObject2.getString(a(d.f6578g[18]));
                bVar.f6595h = jSONObject2.getString(a(d.f6578g[10]));
                bVar.f6596i = jSONObject2.getString(a(d.f6578g[11]));
                bVar.k = jSONObject2.getString(a(d.f6578g[9]));
                bVar.m = a(bVar.k, bVar.f6593f, bVar.f6594g);
                bVar.n = b(bVar.j);
                bVar.l = a(bVar.f6595h, bVar.f6596i);
                if (jSONObject2.has(a(d.f6578g[20]))) {
                    bVar.u = jSONObject2.getInt(a(d.f6578g[20]));
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray(a(d.f6578g[12]));
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    d.a aVar = new d.a();
                    jSONObject3.getLong(a(d.f6578g[7]));
                    aVar.f6582d = jSONObject3.getString(a(d.f6578g[13]));
                    aVar.f6583e = jSONObject3.getString(a(d.f6578g[14]));
                    aVar.f6579a = jSONObject3.getString(a(d.f6578g[5]));
                    aVar.f6584f = a(aVar.f6582d, aVar.f6583e, aVar.f6579a);
                    aVar.f6580b = jSONObject3.getString(a(d.f6578g[6]));
                    aVar.f6586h = jSONObject3.getLong(a(d.f6578g[17]));
                    if (jSONObject3.has(a(d.f6578g[19]))) {
                        aVar.f6587i = jSONObject3.getString(a(d.f6578g[19]));
                    }
                    bVar.o.add(aVar);
                }
                arrayList.add(bVar);
            }
            this.f6550a = arrayList;
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            g.a("Qp.QPUpdate", 1, "[SFU] parsing config error");
            return false;
        }
    }

    public List<d.b> a() {
        return this.f6550a;
    }

    public List<d.b> a(long j) {
        ArrayList arrayList = new ArrayList();
        if (a(b()) && !this.f6550a.isEmpty()) {
            for (int i2 = 0; i2 < this.f6550a.size(); i2++) {
                d.b bVar = this.f6550a.get(i2);
                if (bVar.f6589b == j) {
                    for (int i3 = 0; i3 < bVar.o.size(); i3++) {
                        d.a aVar = bVar.o.get(i3);
                        aVar.f6585g = this.f6551b.getString(aVar.f6584f, "");
                    }
                    for (int i4 = 0; i4 < bVar.q.size(); i4++) {
                        d.a aVar2 = bVar.q.get(i4);
                        aVar2.f6585g = this.f6551b.getString(aVar2.f6584f, "");
                    }
                    for (int i5 = 0; i5 < bVar.p.size(); i5++) {
                        d.a aVar3 = bVar.p.get(i5);
                        aVar3.f6585g = this.f6551b.getString(aVar3.f6584f, "");
                    }
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    public boolean a(String str) {
        byte[] a2 = e.a(new File(str), null);
        if (a2 != null) {
            return c(new String(a2));
        }
        g.a("Qp.QPUpdate", 1, String.format("[SFU] invalid sig of config: %s", str));
        return false;
    }
}
