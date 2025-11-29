package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.h */
/* loaded from: classes4.dex */
public final class C7778h extends AbstractC7759ai {

    /* renamed from: a */
    private final View f25757a;

    /* renamed from: b */
    private final int f25758b;

    /* renamed from: c */
    private final int f25759c;

    /* renamed from: d */
    private final int f25760d;

    /* renamed from: e */
    private final int f25761e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7778h(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            this.f25757a = view;
            this.f25758b = i;
            this.f25759c = i2;
            this.f25760d = i3;
            this.f25761e = i4;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7759ai
    @AbstractC0208af
    /* renamed from: a */
    public View mo43948a() {
        return this.f25757a;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7759ai
    /* renamed from: b */
    public int mo43947b() {
        return this.f25758b;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7759ai
    /* renamed from: c */
    public int mo43946c() {
        return this.f25759c;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7759ai
    /* renamed from: d */
    public int mo43945d() {
        return this.f25760d;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7759ai
    /* renamed from: e */
    public int mo43944e() {
        return this.f25761e;
    }

    public String toString() {
        return "ViewScrollChangeEvent{view=" + this.f25757a + ", scrollX=" + this.f25758b + ", scrollY=" + this.f25759c + ", oldScrollX=" + this.f25760d + ", oldScrollY=" + this.f25761e + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7759ai)) {
            return false;
        }
        AbstractC7759ai aiVar = (AbstractC7759ai) obj;
        return this.f25757a.equals(aiVar.mo43948a()) && this.f25758b == aiVar.mo43947b() && this.f25759c == aiVar.mo43946c() && this.f25760d == aiVar.mo43945d() && this.f25761e == aiVar.mo43944e();
    }

    public int hashCode() {
        return ((((((((this.f25757a.hashCode() ^ 1000003) * 1000003) ^ this.f25758b) * 1000003) ^ this.f25759c) * 1000003) ^ this.f25760d) * 1000003) ^ this.f25761e;
    }
}
