package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.RatingBar;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.at */
/* loaded from: classes4.dex */
public final class C7858at {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7743a<Float> m43833a(@AbstractC0208af RatingBar ratingBar) {
        C7951c.m43715a(ratingBar, "view == null");
        return new C7834aj(ratingBar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC7743a<AbstractC7831ah> m43832b(@AbstractC0208af RatingBar ratingBar) {
        C7951c.m43715a(ratingBar, "view == null");
        return new C7832ai(ratingBar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC17773g<? super Float> m43831c(@AbstractC0208af final RatingBar ratingBar) {
        C7951c.m43715a(ratingBar, "view == null");
        return new AbstractC17773g<Float>() { // from class: com.jakewharton.rxbinding2.b.at.1
            /* renamed from: a */
            public void accept(Float f) {
                ratingBar.setRating(f.floatValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC17773g<? super Boolean> m43830d(@AbstractC0208af final RatingBar ratingBar) {
        C7951c.m43715a(ratingBar, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.b.at.2
            /* renamed from: a */
            public void accept(Boolean bool) {
                ratingBar.setIsIndicator(bool.booleanValue());
            }
        };
    }

    private C7858at() {
        throw new AssertionError("No instances.");
    }
}
