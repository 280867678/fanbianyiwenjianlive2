package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.util.Pair;
import java.util.Collection;

/* loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    @StyleRes
    /* renamed from: a */
    int mo20917a(Context context);

    @NonNull
    /* renamed from: a */
    View mo20916a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, @NonNull CalendarConstraints calendarConstraints, @NonNull OnSelectionChangedListener<S> onSelectionChangedListener);

    @NonNull
    /* renamed from: b */
    String mo20912b(Context context);

    /* renamed from: b */
    void mo20913b(long j);

    @NonNull
    /* renamed from: e */
    Collection<Pair<Long, Long>> mo20911e();

    /* renamed from: f */
    boolean mo20910f();

    @NonNull
    /* renamed from: g */
    Collection<Long> mo20909g();

    @Nullable
    /* renamed from: h */
    S mo20908h();
}
