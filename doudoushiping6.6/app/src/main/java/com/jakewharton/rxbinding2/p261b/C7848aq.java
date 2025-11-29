package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0236j;
import android.view.MenuItem;
import android.widget.PopupMenu;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;

/* renamed from: com.jakewharton.rxbinding2.b.aq */
/* loaded from: classes4.dex */
public final class C7848aq {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<MenuItem> m43850a(@AbstractC0208af PopupMenu popupMenu) {
        C7951c.m43715a(popupMenu, "view == null");
        return new C7827af(popupMenu);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<Object> m43849b(@AbstractC0208af PopupMenu popupMenu) {
        C7951c.m43715a(popupMenu, "view == null");
        return new C7825ae(popupMenu);
    }

    private C7848aq() {
        throw new AssertionError("No instances.");
    }
}
