package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.Adapter;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;

/* renamed from: com.jakewharton.rxbinding2.b.al */
/* loaded from: classes4.dex */
public final class C7837al {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static <T extends Adapter> AbstractC7743a<T> m43872a(@AbstractC0208af T t) {
        C7951c.m43715a(t, "adapter == null");
        return new C7915c(t);
    }

    private C7837al() {
        throw new AssertionError("No instances.");
    }
}
