package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0236j;
import android.view.KeyEvent;
import android.widget.TextView;
import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: com.jakewharton.rxbinding2.b.bm */
/* loaded from: classes4.dex */
public abstract class AbstractC7901bm {
    @AbstractC0208af
    /* renamed from: a */
    public abstract TextView mo43766a();

    /* renamed from: b */
    public abstract int mo43764b();

    @AbstractC0209ag
    /* renamed from: c */
    public abstract KeyEvent mo43763c();

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7901bm m43765a(@AbstractC0208af TextView textView, int i, @AbstractC0209ag KeyEvent keyEvent) {
        return new C7821ab(textView, i, keyEvent);
    }
}
