package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.MyPurchaseFragment_ViewBinding */
/* loaded from: classes14.dex */
public class MyPurchaseFragment_ViewBinding implements Unbinder {
    private MyPurchaseFragment target;

    @UiThread
    public MyPurchaseFragment_ViewBinding(MyPurchaseFragment myPurchaseFragment, View view) {
        this.target = myPurchaseFragment;
        myPurchaseFragment.stWorks = (SmartTabLayout) Utils.findRequiredViewAsType(view, C4721R.C4726id.st_works, "field 'stWorks'", SmartTabLayout.class);
        myPurchaseFragment.vpWorks = (ViewPager) Utils.findRequiredViewAsType(view, C4721R.C4726id.vp_works, "field 'vpWorks'", ViewPager.class);
        myPurchaseFragment.llLayout = (LinearLayout) Utils.findRequiredViewAsType(view, C4721R.C4726id.ll_layout, "field 'llLayout'", LinearLayout.class);
        myPurchaseFragment.llFragment = (LinearLayout) Utils.findRequiredViewAsType(view, C4721R.C4726id.ll_fragment, "field 'llFragment'", LinearLayout.class);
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
