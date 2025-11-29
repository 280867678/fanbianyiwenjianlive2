package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.widget.AdapterView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.s */
/* loaded from: classes4.dex */
public final class C7940s extends AbstractC7928j {

    /* renamed from: a */
    private final AdapterView<?> f25960a;

    /* renamed from: b */
    private final View f25961b;

    /* renamed from: c */
    private final int f25962c;

    /* renamed from: d */
    private final long f25963d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7940s(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView != null) {
            this.f25960a = adapterView;
            if (view != null) {
                this.f25961b = view;
                this.f25962c = i;
                this.f25963d = j;
                return;
            }
            throw new NullPointerException("Null selectedView");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7932m
    @AbstractC0208af
    /* renamed from: d */
    public AdapterView<?> mo43729d() {
        return this.f25960a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7928j
    @AbstractC0208af
    /* renamed from: a */
    public View mo43732a() {
        return this.f25961b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7928j
    /* renamed from: b */
    public int mo43731b() {
        return this.f25962c;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7928j
    /* renamed from: c */
    public long mo43730c() {
        return this.f25963d;
    }

    public String toString() {
        return "AdapterViewItemSelectionEvent{view=" + this.f25960a + ", selectedView=" + this.f25961b + ", position=" + this.f25962c + ", id=" + this.f25963d + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7928j)) {
            return false;
        }
        AbstractC7928j jVar = (AbstractC7928j) obj;
        return this.f25960a.equals(jVar.mo43729d()) && this.f25961b.equals(jVar.mo43732a()) && this.f25962c == jVar.mo43731b() && this.f25963d == jVar.mo43730c();
    }

    public int hashCode() {
        long j = this.f25963d;
        return ((((((this.f25960a.hashCode() ^ 1000003) * 1000003) ^ this.f25961b.hashCode()) * 1000003) ^ this.f25962c) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }
}
