package com.umeng.commonsdk.stateless;

import android.content.Context;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16138j;

/* renamed from: com.umeng.commonsdk.stateless.d */
/* loaded from: classes3.dex */
public class C16102d {

    /* renamed from: e */
    private String f50093e;

    /* renamed from: j */
    private int f50098j;

    /* renamed from: k */
    private int f50099k;

    /* renamed from: l */
    private byte[] f50100l;

    /* renamed from: m */
    private byte[] f50101m;

    /* renamed from: a */
    private final byte[] f50089a = {0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b */
    private final int f50090b = 1;

    /* renamed from: c */
    private final int f50091c = 0;

    /* renamed from: d */
    private String f50092d = "1.0";

    /* renamed from: f */
    private byte[] f50094f = null;

    /* renamed from: g */
    private byte[] f50095g = null;

    /* renamed from: h */
    private byte[] f50096h = null;

    /* renamed from: i */
    private int f50097i = 0;

    /* renamed from: n */
    private boolean f50102n = false;

    private C16102d(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.f50093e = null;
        this.f50098j = 0;
        this.f50099k = 0;
        this.f50100l = null;
        this.f50101m = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.f50093e = str;
        this.f50099k = bArr.length;
        this.f50100l = C16108g.m24055a(bArr);
        this.f50098j = (int) (System.currentTimeMillis() / 1000);
        this.f50101m = bArr2;
    }

    /* renamed from: a */
    public static C16102d m24080a(Context context, String str, byte[] bArr) {
        try {
            String s = C16113b.m23993s(context);
            String f = C16113b.m24007f(context);
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            sb.append("[stateless] build envelope, raw is  ");
            sb.append(bArr == null);
            sb.append("m app key is ");
            sb.append(str);
            sb.append("device id is ");
            sb.append(f);
            sb.append(", mac is ");
            sb.append(s);
            objArr[0] = sb.toString();
            C16138j.m23900a("walle", objArr);
            C16102d dVar = new C16102d(bArr, str, (f + s).getBytes());
            dVar.m24081a();
            return dVar;
        } catch (Exception e) {
            C16138j.m23900a("walle", "[stateless] build envelope, e is " + e.getMessage());
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public static C16102d m24076b(Context context, String str, byte[] bArr) {
        try {
            String s = C16113b.m23993s(context);
            String f = C16113b.m24007f(context);
            C16102d dVar = new C16102d(bArr, str, (f + s).getBytes());
            dVar.m24079a(true);
            dVar.m24081a();
            return dVar;
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: a */
    public void m24079a(boolean z) {
        this.f50102n = z;
    }

    /* renamed from: a */
    public void m24081a() {
        if (this.f50094f == null) {
            this.f50094f = m24075c();
        }
        if (this.f50102n) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.f50094f, 1, bArr, 0, 16);
                this.f50100l = C16108g.m24054a(this.f50100l, bArr);
            } catch (Exception unused) {
            }
        }
        this.f50095g = m24078a(this.f50094f, this.f50098j);
        this.f50096h = m24074d();
    }

    /* renamed from: a */
    private byte[] m24078a(byte[] bArr, int i) {
        byte[] b = C16108g.m24053b(this.f50101m);
        byte[] b2 = C16108g.m24053b(this.f50100l);
        int length = b.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr2[i3] = b2[i2];
            bArr2[i3 + 1] = b[i2];
        }
        for (int i4 = 0; i4 < 2; i4++) {
            bArr2[i4] = bArr[i4];
            bArr2[(bArr2.length - i4) - 1] = bArr[(bArr.length - i4) - 1];
        }
        byte[] bArr3 = {(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) (i >>> 24)};
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            bArr2[i5] = (byte) (bArr2[i5] ^ bArr3[i5 % 4]);
        }
        return bArr2;
    }

    /* renamed from: c */
    private byte[] m24075c() {
        return m24078a(this.f50089a, (int) (System.currentTimeMillis() / 1000));
    }

    /* renamed from: d */
    private byte[] m24074d() {
        return C16108g.m24053b((C16108g.m24052c(this.f50094f) + this.f50097i + this.f50098j + this.f50099k + C16108g.m24052c(this.f50095g)).getBytes());
    }

    /* renamed from: b */
    public byte[] m24077b() {
        C16094b bVar = new C16094b();
        bVar.m24136a(this.f50092d);
        bVar.m24130b(this.f50093e);
        bVar.m24126c(C16108g.m24052c(this.f50094f));
        bVar.m24139a(this.f50097i);
        bVar.m24131b(this.f50098j);
        bVar.m24127c(this.f50099k);
        bVar.m24133a(this.f50100l);
        bVar.m24123d(this.f50102n ? 1 : 0);
        bVar.m24122d(C16108g.m24052c(this.f50095g));
        bVar.m24118e(C16108g.m24052c(this.f50096h));
        try {
            return new C16057ba().m24342a(bVar);
        } catch (Exception unused) {
            return null;
        }
    }
}
