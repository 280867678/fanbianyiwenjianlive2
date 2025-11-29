package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.MenuItem;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.a */
/* loaded from: classes4.dex */
public final class C7745a extends AbstractC7779i {

    /* renamed from: a */
    private final MenuItem f25697a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7745a(MenuItem menuItem) {
        if (menuItem != null) {
            this.f25697a = menuItem;
            return;
        }
        throw new NullPointerException("Null menuItem");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7780j
    @AbstractC0208af
    /* renamed from: a */
    public MenuItem mo43942a() {
        return this.f25697a;
    }

    public String toString() {
        return "MenuItemActionViewCollapseEvent{menuItem=" + this.f25697a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7779i) {
            return this.f25697a.equals(((AbstractC7779i) obj).mo43942a());
        }
        return false;
    }

    public int hashCode() {
        return this.f25697a.hashCode() ^ 1000003;
    }
}
