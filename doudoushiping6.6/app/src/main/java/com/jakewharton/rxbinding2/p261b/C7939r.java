package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.widget.AdapterView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.r */
/* loaded from: classes4.dex */
public final class C7939r extends AbstractC7923g {

    /* renamed from: a */
    private final AdapterView<?> f25956a;

    /* renamed from: b */
    private final View f25957b;

    /* renamed from: c */
    private final int f25958c;

    /* renamed from: d */
    private final long f25959d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7939r(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView != null) {
            this.f25956a = adapterView;
            if (view != null) {
                this.f25957b = view;
                this.f25958c = i;
                this.f25959d = j;
                return;
            }
            throw new NullPointerException("Null clickedView");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7923g
    @AbstractC0208af
    /* renamed from: a */
    public AdapterView<?> mo43736a() {
        return this.f25956a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7923g
    @AbstractC0208af
    /* renamed from: b */
    public View mo43735b() {
        return this.f25957b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7923g
    /* renamed from: c */
    public int mo43734c() {
        return this.f25958c;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7923g
    /* renamed from: d */
    public long mo43733d() {
        return this.f25959d;
    }

    public String toString() {
        return "AdapterViewItemLongClickEvent{view=" + this.f25956a + ", clickedView=" + this.f25957b + ", position=" + this.f25958c + ", id=" + this.f25959d + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7923g)) {
            return false;
        }
        AbstractC7923g gVar = (AbstractC7923g) obj;
        return this.f25956a.equals(gVar.mo43736a()) && this.f25957b.equals(gVar.mo43735b()) && this.f25958c == gVar.mo43734c() && this.f25959d == gVar.mo43733d();
    }

    public int hashCode() {
        long j = this.f25959d;
        return ((((((this.f25956a.hashCode() ^ 1000003) * 1000003) ^ this.f25957b.hashCode()) * 1000003) ^ this.f25958c) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }
}
