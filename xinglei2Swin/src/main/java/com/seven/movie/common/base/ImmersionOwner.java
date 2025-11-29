package com.seven.movie.common.base;

public interface ImmersionOwner {
    boolean immersionBarEnabled();

    void initImmersionBar();

    void onLazyAfterView();

    void onLazyBeforeView();

    void onPagePause();

    void onPageResume();
}
