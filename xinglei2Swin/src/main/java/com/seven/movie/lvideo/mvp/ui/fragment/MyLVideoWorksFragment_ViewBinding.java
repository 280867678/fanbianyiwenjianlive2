package com.seven.movie.lvideo.mvp.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.R;

public class MyLVideoWorksFragment_ViewBinding implements Unbinder {
    private MyLVideoWorksFragment target;

    @UiThread
    public MyLVideoWorksFragment_ViewBinding(MyLVideoWorksFragment myLVideoWorksFragment, View view) {
        this.target = myLVideoWorksFragment;
        myLVideoWorksFragment.stWorks = (SmartTabLayout) Utils.findRequiredViewAsType(view, R.id.st_works, "field 'stWorks'", SmartTabLayout.class);
        myLVideoWorksFragment.vpWorks = (ViewPager) Utils.findRequiredViewAsType(view, R.id.vp_works, "field 'vpWorks'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        MyLVideoWorksFragment myLVideoWorksFragment = this.target;
        if (myLVideoWorksFragment != null) {
            this.target = null;
            myLVideoWorksFragment.stWorks = null;
            myLVideoWorksFragment.vpWorks = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
