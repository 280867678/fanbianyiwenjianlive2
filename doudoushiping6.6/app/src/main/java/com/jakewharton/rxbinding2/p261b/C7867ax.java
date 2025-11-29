package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.TextView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7948a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.b.ax */
/* loaded from: classes4.dex */
public final class C7867ax {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<Integer> m43815a(@AbstractC0208af TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return m43814a(textView, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<Integer> m43814a(@AbstractC0208af TextView textView, @AbstractC0208af AbstractC17784r<? super Integer> rVar) {
        C7951c.m43715a(textView, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7904bo(textView, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<AbstractC7901bm> m43813b(@AbstractC0208af TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return m43812b(textView, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<AbstractC7901bm> m43812b(@AbstractC0208af TextView textView, @AbstractC0208af AbstractC17784r<? super AbstractC7901bm> rVar) {
        C7951c.m43715a(textView, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7902bn(textView, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC7743a<CharSequence> m43811c(@AbstractC0208af TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new C7909br(textView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC7743a<AbstractC7906bp> m43810d(@AbstractC0208af TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new C7907bq(textView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static AbstractC7743a<AbstractC7898bk> m43809e(@AbstractC0208af TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new C7899bl(textView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public static AbstractC7743a<AbstractC7895bi> m43808f(@AbstractC0208af TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new C7896bj(textView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: g */
    public static AbstractC17773g<? super CharSequence> m43807g(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.ax.1
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                textView.setText(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: h */
    public static AbstractC17773g<? super Integer> m43806h(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ax.2
            /* renamed from: a */
            public void accept(Integer num) {
                textView.setText(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: i */
    public static AbstractC17773g<? super CharSequence> m43805i(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.ax.3
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                textView.setError(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: j */
    public static AbstractC17773g<? super Integer> m43804j(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ax.4
            /* renamed from: a */
            public void accept(Integer num) {
                TextView textView2 = textView;
                textView2.setError(textView2.getContext().getResources().getText(num.intValue()));
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: k */
    public static AbstractC17773g<? super CharSequence> m43803k(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.ax.5
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                textView.setHint(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: l */
    public static AbstractC17773g<? super Integer> m43802l(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ax.6
            /* renamed from: a */
            public void accept(Integer num) {
                textView.setHint(num.intValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: m */
    public static AbstractC17773g<? super Integer> m43801m(@AbstractC0208af final TextView textView) {
        C7951c.m43715a(textView, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.ax.7
            /* renamed from: a */
            public void accept(Integer num) throws Exception {
                textView.setTextColor(num.intValue());
            }
        };
    }

    private C7867ax() {
        throw new AssertionError("No instances.");
    }
}
