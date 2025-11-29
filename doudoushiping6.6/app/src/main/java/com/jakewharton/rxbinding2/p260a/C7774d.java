package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.d */
/* loaded from: classes4.dex */
public final class C7774d extends AbstractC7803r {

    /* renamed from: a */
    private final View f25743a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7774d(View view) {
        if (view != null) {
            this.f25743a = view;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7804s
    @AbstractC0208af
    /* renamed from: a */
    public View mo43883a() {
        return this.f25743a;
    }

    public String toString() {
        return "ViewAttachDetachedEvent{view=" + this.f25743a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7803r) {
            return this.f25743a.equals(((AbstractC7803r) obj).mo43883a());
        }
        return false;
    }

    public int hashCode() {
        return this.f25743a.hashCode() ^ 1000003;
    }
}
