package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.g */
/* loaded from: classes4.dex */
public final class C7777g extends AbstractC7752ae {

    /* renamed from: a */
    private final View f25748a;

    /* renamed from: b */
    private final int f25749b;

    /* renamed from: c */
    private final int f25750c;

    /* renamed from: d */
    private final int f25751d;

    /* renamed from: e */
    private final int f25752e;

    /* renamed from: f */
    private final int f25753f;

    /* renamed from: g */
    private final int f25754g;

    /* renamed from: h */
    private final int f25755h;

    /* renamed from: i */
    private final int f25756i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7777g(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (view != null) {
            this.f25748a = view;
            this.f25749b = i;
            this.f25750c = i2;
            this.f25751d = i3;
            this.f25752e = i4;
            this.f25753f = i5;
            this.f25754g = i6;
            this.f25755h = i7;
            this.f25756i = i8;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    @AbstractC0208af
    /* renamed from: a */
    public View mo43957a() {
        return this.f25748a;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: b */
    public int mo43956b() {
        return this.f25749b;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: c */
    public int mo43955c() {
        return this.f25750c;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: d */
    public int mo43954d() {
        return this.f25751d;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: e */
    public int mo43953e() {
        return this.f25752e;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: f */
    public int mo43952f() {
        return this.f25753f;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: g */
    public int mo43951g() {
        return this.f25754g;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: h */
    public int mo43950h() {
        return this.f25755h;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7752ae
    /* renamed from: i */
    public int mo43949i() {
        return this.f25756i;
    }

    public String toString() {
        return "ViewLayoutChangeEvent{view=" + this.f25748a + ", left=" + this.f25749b + ", top=" + this.f25750c + ", right=" + this.f25751d + ", bottom=" + this.f25752e + ", oldLeft=" + this.f25753f + ", oldTop=" + this.f25754g + ", oldRight=" + this.f25755h + ", oldBottom=" + this.f25756i + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7752ae)) {
            return false;
        }
        AbstractC7752ae aeVar = (AbstractC7752ae) obj;
        return this.f25748a.equals(aeVar.mo43957a()) && this.f25749b == aeVar.mo43956b() && this.f25750c == aeVar.mo43955c() && this.f25751d == aeVar.mo43954d() && this.f25752e == aeVar.mo43953e() && this.f25753f == aeVar.mo43952f() && this.f25754g == aeVar.mo43951g() && this.f25755h == aeVar.mo43950h() && this.f25756i == aeVar.mo43949i();
    }

    public int hashCode() {
        return ((((((((((((((((this.f25748a.hashCode() ^ 1000003) * 1000003) ^ this.f25749b) * 1000003) ^ this.f25750c) * 1000003) ^ this.f25751d) * 1000003) ^ this.f25752e) * 1000003) ^ this.f25753f) * 1000003) ^ this.f25754g) * 1000003) ^ this.f25755h) * 1000003) ^ this.f25756i;
    }
}
