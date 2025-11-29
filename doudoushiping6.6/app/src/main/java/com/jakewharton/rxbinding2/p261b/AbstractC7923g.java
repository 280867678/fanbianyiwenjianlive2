package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.view.View;
import android.widget.AdapterView;
import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: com.jakewharton.rxbinding2.b.g */
/* loaded from: classes4.dex */
public abstract class AbstractC7923g {
    @AbstractC0208af
    /* renamed from: a */
    public abstract AdapterView<?> mo43736a();

    @AbstractC0208af
    /* renamed from: b */
    public abstract View mo43735b();

    /* renamed from: c */
    public abstract int mo43734c();

    /* renamed from: d */
    public abstract long mo43733d();

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7923g m43752a(@AbstractC0208af AdapterView<?> adapterView, @AbstractC0208af View view, int i, long j) {
        return new C7939r(adapterView, view, i, j);
    }
}
