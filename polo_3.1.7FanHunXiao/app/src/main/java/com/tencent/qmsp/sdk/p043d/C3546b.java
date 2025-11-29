package com.tencent.qmsp.sdk.p043d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qmsp.sdk.p040a.C3480b;
import com.tencent.qmsp.sdk.p040a.C3481c;
import com.tencent.qmsp.sdk.p043d.AbstractC3551d;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.d.b */
/* loaded from: classes2.dex */
public class C3546b {

    /* renamed from: a */
    public List<AbstractC3551d.C3553b> f10551a = new ArrayList();

    /* renamed from: b */
    public SharedPreferences f10552b;

    public C3546b() {
        Context context;
        this.f10552b = null;
        context = AbstractC6080a.getContext();
        this.f10552b = context.getSharedPreferences(m12189a(AbstractC3551d.f10577b), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m12190a(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p043d.C3546b.m12190a(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private String m12189a(byte[] bArr) {
        return C3573k.m12111a(bArr);
    }

    /* renamed from: a */
    private boolean m12192a(String str, long j, long j2) {
        int i;
        int i2;
        if (str == null || !str.equals(ResourceDrawableDecoder.ANDROID_PACKAGE_NAME) || j < 0 || j2 < 0) {
            return false;
        }
        long j3 = Build.VERSION.SDK_INT;
        if (i == 0 && i2 == 0) {
            return true;
        }
        return (i != 0 || i2 <= 0) ? (i <= 0 || i2 != 0) ? i > 0 && i2 > 0 && j3 >= j && j3 <= j2 : j3 >= j : j3 <= j2;
    }

    /* renamed from: a */
    private boolean m12191a(String str, String str2) {
        if (!(str == null || str2 == null)) {
            String replace = str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
            String replace2 = str2.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
            boolean equals = replace.equals("*");
            boolean equals2 = replace2.equals("*");
            if (equals && equals2) {
                return true;
            }
            String c = C3481c.m12385c();
            if (TextUtils.isEmpty(c)) {
                return false;
            }
            try {
                return (!equals || equals2) ? (equals || !equals2) ? !equals && !equals2 && m12186b(c, replace2) <= 0 && m12186b(c, replace) >= 0 : m12186b(c, replace) >= 0 : m12186b(c, replace2) <= 0;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: b */
    private int m12186b(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int length = split.length < split2.length ? split.length : split2.length;
        for (int i = 0; i < length; i++) {
            int parseInt = Integer.parseInt(split[i]);
            int parseInt2 = Integer.parseInt(split2[i]);
            if (parseInt > parseInt2) {
                return 1;
            }
            if (parseInt < parseInt2) {
                return -1;
            }
        }
        return 0;
    }

    /* renamed from: b */
    private String m12188b() {
        return C3480b.m12390c() + m12189a(AbstractC3551d.f10576a);
    }

    /* renamed from: b */
    private boolean m12187b(String str) {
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

    /* renamed from: c */
    private boolean m12185c(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getLong(m12189a(AbstractC3551d.f10582g[0]));
            jSONObject.getBoolean(m12189a(AbstractC3551d.f10582g[1]));
            JSONArray jSONArray = jSONObject.getJSONArray(m12189a(AbstractC3551d.f10582g[2]));
            for (int i = 0; i < jSONArray.length(); i++) {
                AbstractC3551d.C3553b bVar = new AbstractC3551d.C3553b();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                bVar.f10593a = jSONObject2.getLong(m12189a(AbstractC3551d.f10582g[3]));
                bVar.f10594b = jSONObject2.getLong(m12189a(AbstractC3551d.f10582g[4]));
                jSONObject2.getLong(m12189a(AbstractC3551d.f10582g[7]));
                bVar.f10595c = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[5]));
                bVar.f10596d = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[6]));
                bVar.f10597e = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[8]));
                bVar.f10598f = jSONObject2.getLong(m12189a(AbstractC3551d.f10582g[15]));
                bVar.f10599g = jSONObject2.getLong(m12189a(AbstractC3551d.f10582g[16]));
                bVar.f10602j = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[18]));
                bVar.f10600h = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[10]));
                bVar.f10601i = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[11]));
                bVar.f10603k = jSONObject2.getString(m12189a(AbstractC3551d.f10582g[9]));
                bVar.f10605m = m12192a(bVar.f10603k, bVar.f10598f, bVar.f10599g);
                bVar.f10606n = m12187b(bVar.f10602j);
                bVar.f10604l = m12191a(bVar.f10600h, bVar.f10601i);
                if (jSONObject2.has(m12189a(AbstractC3551d.f10582g[20]))) {
                    bVar.f10613u = jSONObject2.getInt(m12189a(AbstractC3551d.f10582g[20]));
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray(m12189a(AbstractC3551d.f10582g[12]));
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                    AbstractC3551d.C3552a aVar = new AbstractC3551d.C3552a();
                    jSONObject3.getLong(m12189a(AbstractC3551d.f10582g[7]));
                    aVar.f10586d = jSONObject3.getString(m12189a(AbstractC3551d.f10582g[13]));
                    aVar.f10587e = jSONObject3.getString(m12189a(AbstractC3551d.f10582g[14]));
                    aVar.f10583a = jSONObject3.getString(m12189a(AbstractC3551d.f10582g[5]));
                    aVar.f10588f = m12190a(aVar.f10586d, aVar.f10587e, aVar.f10583a);
                    aVar.f10584b = jSONObject3.getString(m12189a(AbstractC3551d.f10582g[6]));
                    aVar.f10590h = jSONObject3.getLong(m12189a(AbstractC3551d.f10582g[17]));
                    if (jSONObject3.has(m12189a(AbstractC3551d.f10582g[19]))) {
                        aVar.f10591i = jSONObject3.getString(m12189a(AbstractC3551d.f10582g[19]));
                    }
                    bVar.f10607o.add(aVar);
                }
                arrayList.add(bVar);
            }
            this.f10551a = arrayList;
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            C3569g.m12123a("Qp.QPUpdate", 1, "[SFU] parsing config error");
            return false;
        }
    }

    /* renamed from: a */
    public List<AbstractC3551d.C3553b> m12195a() {
        return this.f10551a;
    }

    /* renamed from: a */
    public List<AbstractC3551d.C3553b> m12194a(long j) {
        ArrayList arrayList = new ArrayList();
        if (m12193a(m12188b()) && !this.f10551a.isEmpty()) {
            for (int i = 0; i < this.f10551a.size(); i++) {
                AbstractC3551d.C3553b bVar = this.f10551a.get(i);
                if (bVar.f10594b == j) {
                    for (int i2 = 0; i2 < bVar.f10607o.size(); i2++) {
                        AbstractC3551d.C3552a aVar = bVar.f10607o.get(i2);
                        aVar.f10589g = this.f10552b.getString(aVar.f10588f, "");
                    }
                    for (int i3 = 0; i3 < bVar.f10609q.size(); i3++) {
                        AbstractC3551d.C3552a aVar2 = bVar.f10609q.get(i3);
                        aVar2.f10589g = this.f10552b.getString(aVar2.f10588f, "");
                    }
                    for (int i4 = 0; i4 < bVar.f10608p.size(); i4++) {
                        AbstractC3551d.C3552a aVar3 = bVar.f10608p.get(i4);
                        aVar3.f10589g = this.f10552b.getString(aVar3.f10588f, "");
                    }
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public boolean m12193a(String str) {
        byte[] a = C3554e.m12141a(new File(str), null);
        if (a != null) {
            return m12185c(new String(a));
        }
        C3569g.m12123a("Qp.QPUpdate", 1, String.format("[SFU] invalid sig of config: %s", str));
        return false;
    }
}
