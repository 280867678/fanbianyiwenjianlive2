package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import p006b.p028g.p037k.C1059d;

/* renamed from: com.google.android.material.datepicker.d */
/* loaded from: classes.dex */
public interface AbstractC4760d<S> extends Parcelable {
    /* renamed from: A */
    void mo17095A(long j);

    /* renamed from: b */
    String mo17096b(Context context);

    /* renamed from: c */
    Collection<C1059d<Long, Long>> mo17097c();

    /* renamed from: k */
    View mo17098k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C4754a c4754a, AbstractC4772l<S> abstractC4772l);

    /* renamed from: p */
    int mo17099p(Context context);

    /* renamed from: s */
    boolean mo17100s();

    /* renamed from: t */
    Collection<Long> mo17101t();

    /* renamed from: v */
    S mo17102v();
}
