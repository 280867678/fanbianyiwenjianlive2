package com.scwang.smart.refresh.layout.api;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.listener.OnStateChangedListener;

/* loaded from: classes2.dex */
public interface RefreshComponent extends OnStateChangedListener {
    /* renamed from: a */
    int mo8497a(@NonNull RefreshLayout refreshLayout, boolean z);

    /* renamed from: a */
    void mo8500a(float f, int i, int i2);

    /* renamed from: a */
    void mo8499a(@NonNull RefreshKernel refreshKernel, int i, int i2);

    /* renamed from: a */
    void mo8498a(@NonNull RefreshLayout refreshLayout, int i, int i2);

    /* renamed from: a */
    void mo8495a(boolean z, float f, int i, int i2, int i3);

    /* renamed from: a */
    boolean mo8501a();

    /* renamed from: b */
    void mo8494b(@NonNull RefreshLayout refreshLayout, int i, int i2);

    @NonNull
    SpinnerStyle getSpinnerStyle();

    @NonNull
    View getView();

    void setPrimaryColors(@ColorInt int... iArr);
}
