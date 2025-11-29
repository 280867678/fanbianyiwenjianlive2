package com.seven.movie.mvp.p094ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.C3623R;
import com.seven.movie.commonres.widget.bottomnavigationviewex.BottomNavigationViewEx;

/* renamed from: com.seven.movie.mvp.ui.activity.MainActivity_ViewBinding */
/* loaded from: classes14.dex */
public class MainActivity_ViewBinding implements Unbinder {
    private MainActivity target;

    @UiThread
    public MainActivity_ViewBinding(MainActivity mainActivity) {
        this(mainActivity, mainActivity.getWindow().getDecorView());
    }

    @UiThread
    public MainActivity_ViewBinding(MainActivity mainActivity, View view) {
        this.target = mainActivity;
        mainActivity.bottomNavigationViewEx = (BottomNavigationViewEx) Utils.findRequiredViewAsType(view, C3623R.C3628id.bnve_bottom, "field 'bottomNavigationViewEx'", BottomNavigationViewEx.class);
        mainActivity.viewTopLine = Utils.findRequiredView(view, C3623R.C3628id.view_top_line, "field 'viewTopLine'");
        mainActivity.mLlFragment = (LinearLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_fragment_container, "field 'mLlFragment'", LinearLayout.class);
        mainActivity.viewBottomContainer = Utils.findRequiredView(view, C3623R.C3628id.view_bottom_container, "field 'viewBottomContainer'");
        mainActivity.rlHomeAdContainer = (RelativeLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.rl_main_ad_container, "field 'rlHomeAdContainer'", RelativeLayout.class);
        mainActivity.ivHomeAd = (ImageView) Utils.findRequiredViewAsType(view, C3623R.C3628id.iv_main_ad, "field 'ivHomeAd'", ImageView.class);
        mainActivity.ivHomeAdClose = (ImageView) Utils.findRequiredViewAsType(view, C3623R.C3628id.iv_main_ad_close, "field 'ivHomeAdClose'", ImageView.class);
        mainActivity.llHomeNavSecond = (RelativeLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_home_nav_second, "field 'llHomeNavSecond'", RelativeLayout.class);
        mainActivity.ivHomeNavThird = (RelativeLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_home_nav_third, "field 'ivHomeNavThird'", RelativeLayout.class);
        mainActivity.ivHomeNavFourth = (RelativeLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_home_nav_fourth, "field 'ivHomeNavFourth'", RelativeLayout.class);
        mainActivity.ivMyRed = (ImageView) Utils.findRequiredViewAsType(view, C3623R.C3628id.iv_home_nav_second_red, "field 'ivMyRed'", ImageView.class);
        mainActivity.llFloatADContainer = (LinearLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_float_ad_container, "field 'llFloatADContainer'", LinearLayout.class);
        mainActivity.ivFloatAD = (ImageView) Utils.findRequiredViewAsType(view, C3623R.C3628id.iv_float_ad, "field 'ivFloatAD'", ImageView.class);
        mainActivity.ivFloatADClose = (ImageView) Utils.findRequiredViewAsType(view, C3623R.C3628id.iv_float_ad_close, "field 'ivFloatADClose'", ImageView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MainActivity mainActivity = this.target;
        if (mainActivity != null) {
            this.target = null;
            mainActivity.bottomNavigationViewEx = null;
            mainActivity.viewTopLine = null;
            mainActivity.mLlFragment = null;
            mainActivity.viewBottomContainer = null;
            mainActivity.rlHomeAdContainer = null;
            mainActivity.ivHomeAd = null;
            mainActivity.ivHomeAdClose = null;
            mainActivity.llHomeNavSecond = null;
            mainActivity.ivHomeNavThird = null;
            mainActivity.ivHomeNavFourth = null;
            mainActivity.ivMyRed = null;
            mainActivity.llFloatADContainer = null;
            mainActivity.ivFloatAD = null;
            mainActivity.ivFloatADClose = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
