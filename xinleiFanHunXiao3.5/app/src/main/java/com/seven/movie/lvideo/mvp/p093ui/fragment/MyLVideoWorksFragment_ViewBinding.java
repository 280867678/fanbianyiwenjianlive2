package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.C4717R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment_ViewBinding */
/* loaded from: classes14.dex */
public class MyLVideoWorksFragment_ViewBinding implements Unbinder {
    private MyLVideoWorksFragment target;

    @UiThread
    public MyLVideoWorksFragment_ViewBinding(MyLVideoWorksFragment myLVideoWorksFragment, View view) {
        this.target = myLVideoWorksFragment;
        myLVideoWorksFragment.stWorks = (SmartTabLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.st_works, "field 'stWorks'", SmartTabLayout.class);
        myLVideoWorksFragment.vpWorks = (ViewPager) Utils.findRequiredViewAsType(view, C4717R.C4722id.vp_works, "field 'vpWorks'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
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
