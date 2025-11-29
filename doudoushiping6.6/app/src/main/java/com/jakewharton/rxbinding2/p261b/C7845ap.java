package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.CompoundButton;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.ap */
/* loaded from: classes4.dex */
public final class C7845ap {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7743a<Boolean> m43854a(@AbstractC0208af CompoundButton compoundButton) {
        C7951c.m43715a(compoundButton, "view == null");
        return new C7823ad(compoundButton);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC17773g<? super Boolean> m43853b(@AbstractC0208af final CompoundButton compoundButton) {
        C7951c.m43715a(compoundButton, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.b.ap.1
            /* renamed from: a */
            public void accept(Boolean bool) throws Exception {
                compoundButton.setChecked(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC17773g<? super Object> m43852c(@AbstractC0208af final CompoundButton compoundButton) {
        C7951c.m43715a(compoundButton, "view == null");
        return new AbstractC17773g<Object>() { // from class: com.jakewharton.rxbinding2.b.ap.2
            @Override // io.reactivex.p468c.AbstractC17773g
            public void accept(Object obj) {
                compoundButton.toggle();
            }
        };
    }

    private C7845ap() {
        throw new AssertionError("No instances.");
    }
}
