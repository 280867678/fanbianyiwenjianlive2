package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.SearchView;
import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: com.jakewharton.rxbinding2.b.bb */
/* loaded from: classes4.dex */
public abstract class AbstractC7886bb {
    @AbstractC0208af
    /* renamed from: a */
    public abstract SearchView mo43725a();

    @AbstractC0208af
    /* renamed from: b */
    public abstract CharSequence mo43724b();

    /* renamed from: c */
    public abstract boolean mo43723c();

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7886bb m43781a(@AbstractC0208af SearchView searchView, @AbstractC0208af CharSequence charSequence, boolean z) {
        return new C7943v(searchView, charSequence, z);
    }
}
