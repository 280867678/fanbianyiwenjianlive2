package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0236j;
import android.text.Editable;
import android.widget.TextView;
import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: com.jakewharton.rxbinding2.b.bi */
/* loaded from: classes4.dex */
public abstract class AbstractC7895bi {
    @AbstractC0208af
    /* renamed from: a */
    public abstract TextView mo43719a();

    @AbstractC0209ag
    /* renamed from: b */
    public abstract Editable mo43718b();

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7895bi m43775a(@AbstractC0208af TextView textView, @AbstractC0209ag Editable editable) {
        return new C7947z(textView, editable);
    }
}
