package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.y;

@KeepForSdk
/* loaded from: classes.dex */
public class f {
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    protected final DataHolder f5939a;
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    protected int f5940b;

    /* renamed from: c  reason: collision with root package name */
    private int f5941c;

    @KeepForSdk
    public f(DataHolder dataHolder, int i) {
        this.f5939a = (DataHolder) a0.a(dataHolder);
        a(i);
    }

    @KeepForSdk
    protected int a() {
        return this.f5940b;
    }

    @KeepForSdk
    public boolean b() {
        return !this.f5939a.isClosed();
    }

    @KeepForSdk
    protected double c(String str) {
        return this.f5939a.i(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    protected float d(String str) {
        return this.f5939a.h(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    protected int e(String str) {
        return this.f5939a.d(str, this.f5940b, this.f5941c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (y.a(Integer.valueOf(fVar.f5940b), Integer.valueOf(this.f5940b)) && y.a(Integer.valueOf(fVar.f5941c), Integer.valueOf(this.f5941c)) && fVar.f5939a == this.f5939a) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    protected long f(String str) {
        return this.f5939a.e(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    protected String g(String str) {
        return this.f5939a.f(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    public boolean h(String str) {
        return this.f5939a.e(str);
    }

    public int hashCode() {
        return y.a(Integer.valueOf(this.f5940b), Integer.valueOf(this.f5941c), this.f5939a);
    }

    @KeepForSdk
    protected boolean i(String str) {
        return this.f5939a.g(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    protected Uri j(String str) {
        String f = this.f5939a.f(str, this.f5940b, this.f5941c);
        if (f == null) {
            return null;
        }
        return Uri.parse(f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i) {
        a0.b(i >= 0 && i < this.f5939a.getCount());
        this.f5940b = i;
        this.f5941c = this.f5939a.j(this.f5940b);
    }

    @KeepForSdk
    protected byte[] b(String str) {
        return this.f5939a.c(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    protected boolean a(String str) {
        return this.f5939a.b(str, this.f5940b, this.f5941c);
    }

    @KeepForSdk
    protected void a(String str, CharArrayBuffer charArrayBuffer) {
        this.f5939a.a(str, this.f5940b, this.f5941c, charArrayBuffer);
    }
}
