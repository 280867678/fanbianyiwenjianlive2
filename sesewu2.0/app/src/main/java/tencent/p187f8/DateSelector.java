package tencent.p187f8;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import tencent.p427n0.C3329b;

/* renamed from: tencent.f8.d */
/* loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    /* renamed from: g */
    String m8645g(Context context);

    /* renamed from: h */
    int m8644h(Context context);

    /* renamed from: i */
    Collection<C3329b<Long, Long>> m8643i();

    /* renamed from: l */
    boolean m8642l();

    /* renamed from: o */
    Collection<Long> m8641o();

    /* renamed from: p */
    S m8640p();

    /* renamed from: s */
    void m8639s(long j);

    /* renamed from: v */
    View m8638v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints aVar, OnSelectionChangedListener<S> wVar);
}
