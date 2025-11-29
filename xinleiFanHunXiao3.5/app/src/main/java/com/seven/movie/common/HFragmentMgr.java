package com.seven.movie.common;

import androidx.fragment.app.Fragment;
import com.common.use.util.StringUtils;

/* loaded from: classes10.dex */
public class HFragmentMgr {
    public static final String FRAGMENT_HOME_MENU = "HomeFragment";
    public static final String FRAGMENT_L_VIDEO_MENU = "LVideoFragment";
    private static HFragmentMgr instance;
    private String frontFragment = "";
    private String menuFragment = "";

    public static HFragmentMgr getInstance() {
        if (instance == null) {
            instance = new HFragmentMgr();
        }
        return instance;
    }

    public void changeMenuFragment(String str) {
        this.menuFragment = str;
    }

    public void changeMenuFragment(Fragment fragment) {
        this.menuFragment = fragment.getClass().getSimpleName();
    }

    public void changeFrontFragment(String str) {
        this.frontFragment = str;
    }

    public String getFrontFragment() {
        return this.frontFragment;
    }

    public String getMenuFragment() {
        return this.menuFragment;
    }

    public void clearFrontFragment() {
        this.frontFragment = "";
    }

    public boolean isLVideoPage() {
        return !StringUtils.isEmpty(this.menuFragment) && StringUtils.equals(this.menuFragment, FRAGMENT_L_VIDEO_MENU) && StringUtils.isEmpty(this.frontFragment);
    }

    public boolean isHomePage() {
        return !StringUtils.isEmpty(this.menuFragment) && StringUtils.equals(this.menuFragment, FRAGMENT_HOME_MENU);
    }
}
