package com.seven.movie.mvp.p094ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.C3623R;

/* renamed from: com.seven.movie.mvp.ui.activity.Main2Activity_ViewBinding */
/* loaded from: classes14.dex */
public class Main2Activity_ViewBinding implements Unbinder {
    private Main2Activity target;

    @UiThread
    public Main2Activity_ViewBinding(Main2Activity main2Activity) {
        this(main2Activity, main2Activity.getWindow().getDecorView());
    }

    @UiThread
    public Main2Activity_ViewBinding(Main2Activity main2Activity, View view) {
        this.target = main2Activity;
        main2Activity.bottomNavContainer = Utils.findRequiredView(view, C3623R.C3628id.view_bottom_container, "field 'bottomNavContainer'");
        main2Activity.fragmentContainer = (LinearLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_fragment_container, "field 'fragmentContainer'", LinearLayout.class);
        main2Activity.rlHomeAdContainer = (RelativeLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.rl_main_ad_container, "field 'rlHomeAdContainer'", RelativeLayout.class);
        main2Activity.llFloatADContainer = (LinearLayout) Utils.findRequiredViewAsType(view, C3623R.C3628id.ll_float_ad_container, "field 'llFloatADContainer'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        Main2Activity main2Activity = this.target;
        if (main2Activity != null) {
            this.target = null;
            main2Activity.bottomNavContainer = null;
            main2Activity.fragmentContainer = null;
            main2Activity.rlHomeAdContainer = null;
            main2Activity.llFloatADContainer = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
