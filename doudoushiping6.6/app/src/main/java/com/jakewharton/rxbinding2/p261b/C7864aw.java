package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.TextSwitcher;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.aw */
/* loaded from: classes4.dex */
public final class C7864aw {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC17773g<? super CharSequence> m43819a(@AbstractC0208af final TextSwitcher textSwitcher) {
        C7951c.m43715a(textSwitcher, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.aw.1
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                textSwitcher.setText(charSequence);
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC17773g<? super CharSequence> m43818b(@AbstractC0208af final TextSwitcher textSwitcher) {
        C7951c.m43715a(textSwitcher, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.aw.2
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                textSwitcher.setCurrentText(charSequence);
            }
        };
    }

    private C7864aw() {
        throw new AssertionError("No instances.");
    }
}
