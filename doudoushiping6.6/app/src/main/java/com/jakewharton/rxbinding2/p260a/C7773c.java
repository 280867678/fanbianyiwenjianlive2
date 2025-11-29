package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.c */
/* loaded from: classes4.dex */
public final class C7773c extends AbstractC7802q {

    /* renamed from: a */
    private final View f25742a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7773c(View view) {
        if (view != null) {
            this.f25742a = view;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7804s
    @AbstractC0208af
    /* renamed from: a */
    public View mo43883a() {
        return this.f25742a;
    }

    public String toString() {
        return "ViewAttachAttachedEvent{view=" + this.f25742a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7802q) {
            return this.f25742a.equals(((AbstractC7802q) obj).mo43883a());
        }
        return false;
    }

    public int hashCode() {
        return this.f25742a.hashCode() ^ 1000003;
    }
}
