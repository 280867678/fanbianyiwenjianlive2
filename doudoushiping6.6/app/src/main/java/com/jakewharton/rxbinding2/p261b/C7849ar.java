package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.ProgressBar;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.ar */
/* loaded from: classes4.dex */
public final class C7849ar {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC17773g<? super Integer> m43848a(@AbstractC0208af final ProgressBar progressBar) {
        C7951c.m43715a(progressBar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ar.1
            /* renamed from: a */
            public void accept(Integer num) {
                progressBar.incrementProgressBy(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC17773g<? super Integer> m43847b(@AbstractC0208af final ProgressBar progressBar) {
        C7951c.m43715a(progressBar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ar.2
            /* renamed from: a */
            public void accept(Integer num) {
                progressBar.incrementSecondaryProgressBy(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC17773g<? super Boolean> m43846c(@AbstractC0208af final ProgressBar progressBar) {
        C7951c.m43715a(progressBar, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.b.ar.3
            /* renamed from: a */
            public void accept(Boolean bool) {
                progressBar.setIndeterminate(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC17773g<? super Integer> m43845d(@AbstractC0208af final ProgressBar progressBar) {
        C7951c.m43715a(progressBar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ar.4
            /* renamed from: a */
            public void accept(Integer num) {
                progressBar.setMax(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static AbstractC17773g<? super Integer> m43844e(@AbstractC0208af final ProgressBar progressBar) {
        C7951c.m43715a(progressBar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ar.5
            /* renamed from: a */
            public void accept(Integer num) {
                progressBar.setProgress(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public static AbstractC17773g<? super Integer> m43843f(@AbstractC0208af final ProgressBar progressBar) {
        C7951c.m43715a(progressBar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ar.6
            /* renamed from: a */
            public void accept(Integer num) {
                progressBar.setSecondaryProgress(num.intValue());
            }
        };
    }

    private C7849ar() {
        throw new AssertionError("No instances.");
    }
}
