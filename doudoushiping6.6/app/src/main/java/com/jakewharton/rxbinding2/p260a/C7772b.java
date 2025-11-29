package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.MenuItem;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.b */
/* loaded from: classes4.dex */
public final class C7772b extends AbstractC7783l {

    /* renamed from: a */
    private final MenuItem f25741a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7772b(MenuItem menuItem) {
        if (menuItem != null) {
            this.f25741a = menuItem;
            return;
        }
        throw new NullPointerException("Null menuItem");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7780j
    @AbstractC0208af
    /* renamed from: a */
    public MenuItem mo43942a() {
        return this.f25741a;
    }

    public String toString() {
        return "MenuItemActionViewExpandEvent{menuItem=" + this.f25741a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7783l) {
            return this.f25741a.equals(((AbstractC7783l) obj).mo43942a());
        }
        return false;
    }

    public int hashCode() {
        return this.f25741a.hashCode() ^ 1000003;
    }
}
