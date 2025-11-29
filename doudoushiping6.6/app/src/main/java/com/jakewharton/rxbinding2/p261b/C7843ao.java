package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.CheckedTextView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.ao */
/* loaded from: classes4.dex */
public final class C7843ao {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC17773g<? super Boolean> m43856a(@AbstractC0208af final CheckedTextView checkedTextView) {
        C7951c.m43715a(checkedTextView, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.b.ao.1
            /* renamed from: a */
            public void accept(Boolean bool) {
                checkedTextView.setChecked(bool.booleanValue());
            }
        };
    }

    private C7843ao() {
        throw new AssertionError("No instances.");
    }
}
