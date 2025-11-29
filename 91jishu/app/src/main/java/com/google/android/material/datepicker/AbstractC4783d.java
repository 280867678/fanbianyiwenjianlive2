package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import p006b.p028g.p037k.C1077d;

/* renamed from: com.google.android.material.datepicker.d */
/* loaded from: classes.dex */
public interface AbstractC4783d<S> extends Parcelable {
    /* renamed from: A */
    void m9740A(long j);

    /* renamed from: b */
    String m9739b(Context context);

    /* renamed from: c */
    Collection<C1077d<Long, Long>> m9738c();

    /* renamed from: k */
    View m9737k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C4777a c4777a, AbstractC4795l<S> abstractC4795l);

    /* renamed from: p */
    int m9736p(Context context);

    /* renamed from: s */
    boolean m9735s();

    /* renamed from: t */
    Collection<Long> m9734t();

    /* renamed from: v */
    S m9733v();
}
