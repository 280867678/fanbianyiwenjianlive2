package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.SeekBar;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;

/* renamed from: com.jakewharton.rxbinding2.b.av */
/* loaded from: classes4.dex */
public final class C7863av {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7743a<Integer> m43823a(@AbstractC0208af SeekBar seekBar) {
        C7951c.m43715a(seekBar, "view == null");
        return new C7890be(seekBar, null);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC7743a<Integer> m43822b(@AbstractC0208af SeekBar seekBar) {
        C7951c.m43715a(seekBar, "view == null");
        return new C7890be(seekBar, true);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC7743a<Integer> m43821c(@AbstractC0208af SeekBar seekBar) {
        C7951c.m43715a(seekBar, "view == null");
        return new C7890be(seekBar, false);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC7743a<AbstractC7887bc> m43820d(@AbstractC0208af SeekBar seekBar) {
        C7951c.m43715a(seekBar, "view == null");
        return new C7888bd(seekBar);
    }

    private C7863av() {
        throw new AssertionError("No instances.");
    }
}
