package com.seven.movie.lvideo.mvp.ui.widget;

public interface LVidePageLifecycle {
    void onCreate();

    void onDestroy();

    void onPageDestroy();

    void onPageResume();

    void onPause();

    void onResume();
}
