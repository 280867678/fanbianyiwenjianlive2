package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0236j;
import android.view.MenuItem;
import android.widget.Toolbar;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17773g;

@AbstractC0213ak(m72229a = 21)
/* renamed from: com.jakewharton.rxbinding2.b.ay */
/* loaded from: classes4.dex */
public final class C7875ay {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<MenuItem> m43793a(@AbstractC0208af Toolbar toolbar) {
        C7951c.m43715a(toolbar, "view == null");
        return new C7911bs(toolbar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<Object> m43792b(@AbstractC0208af Toolbar toolbar) {
        C7951c.m43715a(toolbar, "view == null");
        return new C7913bt(toolbar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC17773g<? super CharSequence> m43791c(@AbstractC0208af final Toolbar toolbar) {
        C7951c.m43715a(toolbar, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.ay.1
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                toolbar.setTitle(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC17773g<? super Integer> m43790d(@AbstractC0208af final Toolbar toolbar) {
        C7951c.m43715a(toolbar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ay.2
            /* renamed from: a */
            public void accept(Integer num) {
                toolbar.setTitle(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static AbstractC17773g<? super CharSequence> m43789e(@AbstractC0208af final Toolbar toolbar) {
        C7951c.m43715a(toolbar, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.ay.3
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                toolbar.setSubtitle(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public static AbstractC17773g<? super Integer> m43788f(@AbstractC0208af final Toolbar toolbar) {
        C7951c.m43715a(toolbar, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ay.4
            /* renamed from: a */
            public void accept(Integer num) {
                toolbar.setSubtitle(num.intValue());
            }
        };
    }

    private C7875ay() {
        throw new AssertionError("No instances.");
    }
}
