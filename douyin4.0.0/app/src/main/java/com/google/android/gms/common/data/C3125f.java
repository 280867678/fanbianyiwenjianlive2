package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3262y;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.f */
/* loaded from: classes.dex */
public class C3125f {
    @KeepForSdk

    /* renamed from: a */
    protected final DataHolder f21333a;
    @KeepForSdk

    /* renamed from: b */
    protected int f21334b;

    /* renamed from: c */
    private int f21335c;

    @KeepForSdk
    public C3125f(DataHolder dataHolder, int i) {
        this.f21333a = (DataHolder) C3156aa.m21635a(dataHolder);
        m21818a(i);
    }

    @KeepForSdk
    /* renamed from: a */
    protected int m21819a() {
        return this.f21334b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m21818a(int i) {
        C3156aa.m21631a(i >= 0 && i < this.f21333a.m21844d());
        this.f21334b = i;
        this.f21335c = this.f21333a.m21857a(this.f21334b);
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m21815b() {
        return !this.f21333a.m21842e();
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21817a(String str) {
        return this.f21333a.m21854a(str);
    }

    @KeepForSdk
    /* renamed from: b */
    protected long m21814b(String str) {
        return this.f21333a.m21852a(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: c */
    protected int m21813c(String str) {
        return this.f21333a.m21847b(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: d */
    protected boolean m21812d(String str) {
        return this.f21333a.m21843d(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: e */
    protected String m21811e(String str) {
        return this.f21333a.m21845c(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: f */
    protected float m21810f(String str) {
        return this.f21333a.m21841e(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: g */
    protected double m21809g(String str) {
        return this.f21333a.m21840f(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: h */
    protected byte[] m21808h(String str) {
        return this.f21333a.m21839g(str, this.f21334b, this.f21335c);
    }

    @KeepForSdk
    /* renamed from: i */
    protected Uri m21807i(String str) {
        String c = this.f21333a.m21845c(str, this.f21334b, this.f21335c);
        if (c == null) {
            return null;
        }
        return Uri.parse(c);
    }

    @KeepForSdk
    /* renamed from: a */
    protected void m21816a(String str, CharArrayBuffer charArrayBuffer) {
        this.f21333a.m21851a(str, this.f21334b, this.f21335c, charArrayBuffer);
    }

    @KeepForSdk
    /* renamed from: j */
    protected boolean m21806j(String str) {
        return this.f21333a.m21838h(str, this.f21334b, this.f21335c);
    }

    public int hashCode() {
        return C3262y.m21260a(Integer.valueOf(this.f21334b), Integer.valueOf(this.f21335c), this.f21333a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3125f)) {
            return false;
        }
        C3125f fVar = (C3125f) obj;
        return C3262y.m21261a(Integer.valueOf(fVar.f21334b), Integer.valueOf(this.f21334b)) && C3262y.m21261a(Integer.valueOf(fVar.f21335c), Integer.valueOf(this.f21335c)) && fVar.f21333a == this.f21333a;
    }
}
