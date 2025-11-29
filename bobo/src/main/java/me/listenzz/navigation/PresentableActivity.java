package me.listenzz.navigation;

import android.support.annotation.NonNull;

public interface PresentableActivity {
    boolean activityHasFormerRoot();

    void dismissFragment(@NonNull AwesomeFragment awesomeFragment);

    AwesomeFragment getPresentedFragment(@NonNull AwesomeFragment awesomeFragment);

    AwesomeFragment getPresentingFragment(@NonNull AwesomeFragment awesomeFragment);

    @NonNull
    Style getStyle();

    boolean isStatusBarTranslucent();

    void presentFragment(@NonNull AwesomeFragment awesomeFragment);

    void setActivityRootFragment(AwesomeFragment awesomeFragment);

    void setStatusBarTranslucent(boolean z);
}
