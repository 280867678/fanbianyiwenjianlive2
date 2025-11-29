package com.jakewharton.rxbinding2.p260a;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.view.MenuItem;
import com.jakewharton.rxbinding2.internal.C7948a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.n */
/* loaded from: classes4.dex */
public final class C7786n {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<Object> m43939a(@AbstractC0208af MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new C7784m(menuItem, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<Object> m43938a(@AbstractC0208af MenuItem menuItem, @AbstractC0208af AbstractC17784r<? super MenuItem> rVar) {
        C7951c.m43715a(menuItem, "menuItem == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7784m(menuItem, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<AbstractC7780j> m43937b(@AbstractC0208af MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new C7781k(menuItem, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<AbstractC7780j> m43936b(@AbstractC0208af MenuItem menuItem, @AbstractC0208af AbstractC17784r<? super AbstractC7780j> rVar) {
        C7951c.m43715a(menuItem, "menuItem == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7781k(menuItem, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: c */
    public static AbstractC17773g<? super Boolean> m43935c(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.n.1
            /* renamed from: a */
            public void accept(Boolean bool) {
                menuItem.setChecked(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: d */
    public static AbstractC17773g<? super Boolean> m43934d(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.n.2
            /* renamed from: a */
            public void accept(Boolean bool) {
                menuItem.setEnabled(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: e */
    public static AbstractC17773g<? super Drawable> m43933e(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<Drawable>() { // from class: com.jakewharton.rxbinding2.a.n.3
            /* renamed from: a */
            public void accept(Drawable drawable) {
                menuItem.setIcon(drawable);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: f */
    public static AbstractC17773g<? super Integer> m43932f(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.a.n.4
            /* renamed from: a */
            public void accept(Integer num) {
                menuItem.setIcon(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: g */
    public static AbstractC17773g<? super CharSequence> m43931g(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.a.n.5
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                menuItem.setTitle(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: h */
    public static AbstractC17773g<? super Integer> m43930h(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.a.n.6
            /* renamed from: a */
            public void accept(Integer num) {
                menuItem.setTitle(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: i */
    public static AbstractC17773g<? super Boolean> m43929i(@AbstractC0208af final MenuItem menuItem) {
        C7951c.m43715a(menuItem, "menuItem == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.n.7
            /* renamed from: a */
            public void accept(Boolean bool) {
                menuItem.setVisible(bool.booleanValue());
            }
        };
    }

    private C7786n() {
        throw new AssertionError("No instances.");
    }
}
