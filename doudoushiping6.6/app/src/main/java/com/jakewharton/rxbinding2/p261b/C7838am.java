package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.Adapter;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7948a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17784r;
import java.util.concurrent.Callable;

/* renamed from: com.jakewharton.rxbinding2.b.am */
/* loaded from: classes4.dex */
public final class C7838am {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static <T extends Adapter> AbstractC7743a<Integer> m43871a(@AbstractC0208af AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return new C7929k(adapterView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static <T extends Adapter> AbstractC7743a<AbstractC7932m> m43868b(@AbstractC0208af AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return new C7933n(adapterView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static <T extends Adapter> AbstractC18590z<Integer> m43867c(@AbstractC0208af AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return new C7921f(adapterView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static <T extends Adapter> AbstractC18590z<AbstractC7918d> m43866d(@AbstractC0208af AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return new C7919e(adapterView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static <T extends Adapter> AbstractC18590z<Integer> m43865e(@AbstractC0208af AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return m43869a(adapterView, C7948a.f25979a);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static <T extends Adapter> AbstractC18590z<Integer> m43869a(@AbstractC0208af AdapterView<T> adapterView, @AbstractC0208af Callable<Boolean> callable) {
        C7951c.m43715a(adapterView, "view == null");
        C7951c.m43715a(callable, "handled == null");
        return new C7926i(adapterView, callable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public static <T extends Adapter> AbstractC18590z<AbstractC7923g> m43864f(@AbstractC0208af AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return m43870a(adapterView, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static <T extends Adapter> AbstractC18590z<AbstractC7923g> m43870a(@AbstractC0208af AdapterView<T> adapterView, @AbstractC0208af AbstractC17784r<? super AbstractC7923g> rVar) {
        C7951c.m43715a(adapterView, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7924h(adapterView, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: g */
    public static <T extends Adapter> AbstractC17773g<? super Integer> m43863g(@AbstractC0208af final AdapterView<T> adapterView) {
        C7951c.m43715a(adapterView, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.am.1
            /* renamed from: a */
            public void accept(Integer num) {
                adapterView.setSelection(num.intValue());
            }
        };
    }

    private C7838am() {
        throw new AssertionError("No instances.");
    }
}
