package com.flyco.tablayout.listener;

import androidx.annotation.DrawableRes;

/* loaded from: classes6.dex */
public interface CustomTabEntity {
    @DrawableRes
    int getTabSelectedIcon();

    String getTabTitle();

    @DrawableRes
    int getTabUnselectedIcon();
}
