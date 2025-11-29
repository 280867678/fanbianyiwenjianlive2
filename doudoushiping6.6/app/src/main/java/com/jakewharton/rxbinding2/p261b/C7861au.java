package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.widget.SearchView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: com.jakewharton.rxbinding2.b.au */
/* loaded from: classes4.dex */
public final class C7861au {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC7743a<AbstractC7886bb> m43827a(@AbstractC0208af SearchView searchView) {
        C7951c.m43715a(searchView, "view == null");
        return new C7880az(searchView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC7743a<CharSequence> m43825b(@AbstractC0208af SearchView searchView) {
        C7951c.m43715a(searchView, "view == null");
        return new C7884ba(searchView);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC17773g<? super CharSequence> m43826a(@AbstractC0208af final SearchView searchView, final boolean z) {
        C7951c.m43715a(searchView, "view == null");
        return new AbstractC17773g<CharSequence>() { // from class: com.jakewharton.rxbinding2.b.au.1
            /* renamed from: a */
            public void accept(CharSequence charSequence) {
                searchView.setQuery(charSequence, z);
            }
        };
    }

    private C7861au() {
        throw new AssertionError("No instances.");
    }
}
