package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.view.ViewGroup;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.f */
/* loaded from: classes4.dex */
public final class C7776f extends AbstractC7747ab {

    /* renamed from: a */
    private final ViewGroup f25746a;

    /* renamed from: b */
    private final View f25747b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7776f(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            this.f25746a = viewGroup;
            if (view != null) {
                this.f25747b = view;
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
        return this.f25746a;
    }

    @Override // com.jakewharton.rxbinding2.p260a.AbstractC7815y
    @AbstractC0208af
    /* renamed from: b */
    public View mo43880b() {
        return this.f25747b;
    }

    public String toString() {
        return "ViewGroupHierarchyChildViewRemoveEvent{view=" + this.f25746a + ", child=" + this.f25747b + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7747ab)) {
            return false;
        }
        AbstractC7747ab abVar = (AbstractC7747ab) obj;
        return this.f25746a.equals(abVar.mo43881a()) && this.f25747b.equals(abVar.mo43880b());
    }

    public int hashCode() {
        return ((this.f25746a.hashCode() ^ 1000003) * 1000003) ^ this.f25747b.hashCode();
    }
}
