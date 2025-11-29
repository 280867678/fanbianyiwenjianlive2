package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.view.ViewGroup;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.e */
/* loaded from: classes4.dex */
public final class C7775e extends AbstractC7746aa {

    /* renamed from: a */
    private final ViewGroup f25744a;

    /* renamed from: b */
    private final View f25745b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7775e(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            this.f25744a = viewGroup;
            if (view != null) {
                this.f25745b = view;
                return;
            }
            throw new NullPointerException("Null child");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7815y
    @AbstractC0208af
    /* renamed from: a */
    public ViewGroup mo43881a() {
        return this.f25744a;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7815y
    @AbstractC0208af
    /* renamed from: b */
    public View mo43880b() {
        return this.f25745b;
    }

    public String toString() {
        return "ViewGroupHierarchyChildViewAddEvent{view=" + this.f25744a + ", child=" + this.f25745b + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7746aa)) {
            return false;
        }
        AbstractC7746aa aaVar = (AbstractC7746aa) obj;
        return this.f25744a.equals(aaVar.mo43881a()) && this.f25745b.equals(aaVar.mo43880b());
    }

    public int hashCode() {
        return ((this.f25744a.hashCode() ^ 1000003) * 1000003) ^ this.f25745b.hashCode();
    }
}
