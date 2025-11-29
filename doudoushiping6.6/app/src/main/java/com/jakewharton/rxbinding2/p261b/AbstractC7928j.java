package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.view.View;
import android.widget.AdapterView;
import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: com.jakewharton.rxbinding2.b.j */
/* loaded from: classes4.dex */
public abstract class AbstractC7928j extends AbstractC7932m {
    @AbstractC0208af
    /* renamed from: a */
    public abstract View mo43732a();

    /* renamed from: b */
    public abstract int mo43731b();

    /* renamed from: c */
    public abstract long mo43730c();

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7932m m43751a(@AbstractC0208af AdapterView<?> adapterView, @AbstractC0208af View view, int i, long j) {
        return new C7940s(adapterView, view, i, j);
    }
}
