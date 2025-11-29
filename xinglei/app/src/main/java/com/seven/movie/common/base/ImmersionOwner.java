package com.seven.movie.common.base;

/* loaded from: classes.dex */
public interface ImmersionOwner {
    boolean immersionBarEnabled();

    void initImmersionBar();

    void onLazyAfterView();

    void onLazyBeforeView();

    void onPagePause();

    void onPageResume();
}
