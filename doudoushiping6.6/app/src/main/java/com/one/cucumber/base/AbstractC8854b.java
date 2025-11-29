package com.one.cucumber.base;

import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0248v;
import android.view.View;

/* renamed from: com.one.cucumber.base.b */
/* loaded from: classes3.dex */
public interface AbstractC8854b {
    AbstractC8854b addClickListener(int... iArr);

    AbstractC8854b addClickListener(View... viewArr);

    void bindView();

    <T extends View> T findViewById(@AbstractC0248v int i);

    @AbstractC0203aa
    int getLayout();

    void initEvent();

    void initExtras();

    void initView();

    void onClick(View view);
}
