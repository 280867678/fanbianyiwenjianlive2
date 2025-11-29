package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import p006b.p028g.p037k.C1085d;

/* renamed from: com.google.android.material.datepicker.d */
/* loaded from: classes.dex */
public interface AbstractC4856d<S> extends Parcelable {
    /* renamed from: A */
    void m10650A(long j);

    /* renamed from: b */
    String m10649b(Context context);

    /* renamed from: c */
    Collection<C1085d<Long, Long>> m10648c();

    /* renamed from: k */
    View m10647k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C4850a c4850a, AbstractC4868l<S> abstractC4868l);

    /* renamed from: p */
    int m10646p(Context context);

    /* renamed from: s */
    boolean m10645s();

    /* renamed from: t */
    Collection<Long> m10644t();

    /* renamed from: v */
    S m10643v();
}
