package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.widget.AdapterView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.q */
/* loaded from: classes4.dex */
public final class C7938q extends AbstractC7918d {

    /* renamed from: a */
    private final AdapterView<?> f25952a;

    /* renamed from: b */
    private final View f25953b;

    /* renamed from: c */
    private final int f25954c;

    /* renamed from: d */
    private final long f25955d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7938q(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView != null) {
            this.f25952a = adapterView;
            if (view != null) {
                this.f25953b = view;
                this.f25954c = i;
                this.f25955d = j;
                return;
            }
            throw new NullPointerException("Null clickedView");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7918d
    @AbstractC0208af
    /* renamed from: a */
    public AdapterView<?> mo43740a() {
        return this.f25952a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7918d
    @AbstractC0208af
    /* renamed from: b */
    public View mo43739b() {
        return this.f25953b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7918d
    /* renamed from: c */
    public int mo43738c() {
        return this.f25954c;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7918d
    /* renamed from: d */
    public long mo43737d() {
        return this.f25955d;
    }

    public String toString() {
        return "AdapterViewItemClickEvent{view=" + this.f25952a + ", clickedView=" + this.f25953b + ", position=" + this.f25954c + ", id=" + this.f25955d + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7918d)) {
            return false;
        }
        AbstractC7918d dVar = (AbstractC7918d) obj;
        return this.f25952a.equals(dVar.mo43740a()) && this.f25953b.equals(dVar.mo43739b()) && this.f25954c == dVar.mo43738c() && this.f25955d == dVar.mo43737d();
    }

    public int hashCode() {
        long j = this.f25955d;
        return ((((((this.f25952a.hashCode() ^ 1000003) * 1000003) ^ this.f25953b.hashCode()) * 1000003) ^ this.f25954c) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }
}
