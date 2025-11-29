package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.AutoCompleteTextView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.an */
/* loaded from: classes4.dex */
public final class C7840an {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<AbstractC7918d> m43861a(@AbstractC0208af AutoCompleteTextView autoCompleteTextView) {
        C7951c.m43715a(autoCompleteTextView, "view == null");
        return new C7935o(autoCompleteTextView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC17773g<? super CharSequence> m43860b(@AbstractC0208af final AutoCompleteTextView autoCompleteTextView) {
        C7951c.m43715a(autoCompleteTextView, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.an.1
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                autoCompleteTextView.setCompletionHint(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC17773g<? super Integer> m43859c(@AbstractC0208af final AutoCompleteTextView autoCompleteTextView) {
        C7951c.m43715a(autoCompleteTextView, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.an.2
            /* renamed from: a */
            public void accept(Integer num) {
                autoCompleteTextView.setThreshold(num.intValue());
            }
        };
    }

    private C7840an() {
        throw new AssertionError("No instances.");
    }
}
