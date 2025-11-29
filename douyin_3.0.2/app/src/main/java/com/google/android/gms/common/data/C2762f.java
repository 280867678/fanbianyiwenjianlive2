package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2899y;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.f */
/* loaded from: classes.dex */
public class C2762f {
    @KeepForSdk

    /* renamed from: a */
    protected final DataHolder f19307a;
    @KeepForSdk

    /* renamed from: b */
    protected int f19308b;

    /* renamed from: c */
    private int f19309c;

    @KeepForSdk
    public C2762f(DataHolder dataHolder, int i) {
        this.f19307a = (DataHolder) C2793aa.m19050a(dataHolder);
        m19233a(i);
    }

    @KeepForSdk
    /* renamed from: a */
    protected int m19234a() {
        return this.f19308b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m19233a(int i) {
        C2793aa.m19046a(i >= 0 && i < this.f19307a.m19259d());
        this.f19308b = i;
        this.f19309c = this.f19307a.m19272a(this.f19308b);
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m19230b() {
        return !this.f19307a.m19257e();
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m19232a(String str) {
        return this.f19307a.m19269a(str);
    }

    @KeepForSdk
    /* renamed from: b */
    protected long m19229b(String str) {
        return this.f19307a.m19267a(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: c */
    protected int m19228c(String str) {
        return this.f19307a.m19262b(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: d */
    protected boolean m19227d(String str) {
        return this.f19307a.m19258d(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: e */
    protected String m19226e(String str) {
        return this.f19307a.m19260c(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: f */
    protected float m19225f(String str) {
        return this.f19307a.m19256e(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: g */
    protected double m19224g(String str) {
        return this.f19307a.m19255f(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: h */
    protected byte[] m19223h(String str) {
        return this.f19307a.m19254g(str, this.f19308b, this.f19309c);
    }

    @KeepForSdk
    /* renamed from: i */
    protected Uri m19222i(String str) {
        String c = this.f19307a.m19260c(str, this.f19308b, this.f19309c);
        if (c == null) {
            return null;
        }
        return Uri.parse(c);
    }

    @KeepForSdk
    /* renamed from: a */
    protected void m19231a(String str, CharArrayBuffer charArrayBuffer) {
        this.f19307a.m19266a(str, this.f19308b, this.f19309c, charArrayBuffer);
    }

    @KeepForSdk
    /* renamed from: j */
    protected boolean m19221j(String str) {
        return this.f19307a.m19253h(str, this.f19308b, this.f19309c);
    }

    public int hashCode() {
        return C2899y.m18675a(Integer.valueOf(this.f19308b), Integer.valueOf(this.f19309c), this.f19307a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2762f)) {
            return false;
        }
        C2762f fVar = (C2762f) obj;
        return C2899y.m18676a(Integer.valueOf(fVar.f19308b), Integer.valueOf(this.f19308b)) && C2899y.m18676a(Integer.valueOf(fVar.f19309c), Integer.valueOf(this.f19309c)) && fVar.f19307a == this.f19307a;
    }
}
