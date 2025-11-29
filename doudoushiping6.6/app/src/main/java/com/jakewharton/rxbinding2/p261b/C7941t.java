package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.AdapterView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.t */
/* loaded from: classes4.dex */
public final class C7941t extends AbstractC7931l {

    /* renamed from: a */
    private final AdapterView<?> f25964a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7941t(AdapterView<?> adapterView) {
        if (adapterView != null) {
            this.f25964a = adapterView;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7932m
    @AbstractC0208af
    /* renamed from: d */
    public AdapterView<?> mo43729d() {
        return this.f25964a;
    }

    public String toString() {
        return "AdapterViewNothingSelectionEvent{view=" + this.f25964a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7931l) {
            return this.f25964a.equals(((AbstractC7931l) obj).mo43729d());
        }
        return false;
    }

    public int hashCode() {
        return this.f25964a.hashCode() ^ 1000003;
    }
}
