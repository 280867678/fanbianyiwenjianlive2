package me.majiajie.pagerbottomtabstrip;

import android.support.v4.view.ViewPager;

interface BottomLayoutController {
    void hideBottomLayout();

    void setupWithViewPager(ViewPager viewPager);

    void showBottomLayout();
}
