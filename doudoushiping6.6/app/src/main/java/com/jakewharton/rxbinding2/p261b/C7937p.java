package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.AbsListView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.p */
/* loaded from: classes4.dex */
public final class C7937p extends AbstractC7819a {

    /* renamed from: a */
    private final AbsListView f25947a;

    /* renamed from: b */
    private final int f25948b;

    /* renamed from: c */
    private final int f25949c;

    /* renamed from: d */
    private final int f25950d;

    /* renamed from: e */
    private final int f25951e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7937p(AbsListView absListView, int i, int i2, int i3, int i4) {
        if (absListView != null) {
            this.f25947a = absListView;
            this.f25948b = i;
            this.f25949c = i2;
            this.f25950d = i3;
            this.f25951e = i4;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7819a
    @AbstractC0208af
    /* renamed from: a */
    public AbsListView mo43745a() {
        return this.f25947a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7819a
    /* renamed from: b */
    public int mo43744b() {
        return this.f25948b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7819a
    /* renamed from: c */
    public int mo43743c() {
        return this.f25949c;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7819a
    /* renamed from: d */
    public int mo43742d() {
        return this.f25950d;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7819a
    /* renamed from: e */
    public int mo43741e() {
        return this.f25951e;
    }

    public String toString() {
        return "AbsListViewScrollEvent{view=" + this.f25947a + ", scrollState=" + this.f25948b + ", firstVisibleItem=" + this.f25949c + ", visibleItemCount=" + this.f25950d + ", totalItemCount=" + this.f25951e + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7819a)) {
            return false;
        }
        AbstractC7819a aVar = (AbstractC7819a) obj;
        return this.f25947a.equals(aVar.mo43745a()) && this.f25948b == aVar.mo43744b() && this.f25949c == aVar.mo43743c() && this.f25950d == aVar.mo43742d() && this.f25951e == aVar.mo43741e();
    }

    public int hashCode() {
        return ((((((((this.f25947a.hashCode() ^ 1000003) * 1000003) ^ this.f25948b) * 1000003) ^ this.f25949c) * 1000003) ^ this.f25950d) * 1000003) ^ this.f25951e;
    }
}
