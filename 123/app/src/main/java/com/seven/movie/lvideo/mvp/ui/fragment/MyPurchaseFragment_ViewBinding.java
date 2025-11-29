package com.seven.movie.lvideo.mvp.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.R;

/* loaded from: classes14.dex */
public class MyPurchaseFragment_ViewBinding implements Unbinder {
    private MyPurchaseFragment target;

    @UiThread
    public MyPurchaseFragment_ViewBinding(MyPurchaseFragment myPurchaseFragment, View view) {
        this.target = myPurchaseFragment;
        myPurchaseFragment.stWorks = (SmartTabLayout) Utils.findRequiredViewAsType(view, R.id.st_works, "field 'stWorks'", SmartTabLayout.class);
        myPurchaseFragment.vpWorks = (ViewPager) Utils.findRequiredViewAsType(view, R.id.vp_works, "field 'vpWorks'", ViewPager.class);
        myPurchaseFragment.llLayout = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_layout, "field 'llLayout'", LinearLayout.class);
        myPurchaseFragment.llFragment = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_fragment, "field 'llFragment'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MyPurchaseFragment myPurchaseFragment = this.target;
        if (myPurchaseFragment != null) {
            this.target = null;
            myPurchaseFragment.stWorks = null;
            myPurchaseFragment.vpWorks = null;
            myPurchaseFragment.llLayout = null;
            myPurchaseFragment.llFragment = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
