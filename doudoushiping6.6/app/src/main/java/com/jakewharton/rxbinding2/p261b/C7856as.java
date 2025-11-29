package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.RadioGroup;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.as */
/* loaded from: classes4.dex */
public final class C7856as {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7743a<Integer> m43836a(@AbstractC0208af RadioGroup radioGroup) {
        C7951c.m43715a(radioGroup, "view == null");
        return new C7829ag(radioGroup);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC17773g<? super Integer> m43835b(@AbstractC0208af final RadioGroup radioGroup) {
        C7951c.m43715a(radioGroup, "view == null");
        return new AbstractC17773g<Integer>() { // from class: com.jakewharton.rxbinding2.b.as.1
            /* renamed from: a */
            public void accept(Integer num) {
                if (num.intValue() == -1) {
                    radioGroup.clearCheck();
                } else {
                    radioGroup.check(num.intValue());
                }
            }
        };
    }

    private C7856as() {
        throw new AssertionError("No instances.");
    }
}
