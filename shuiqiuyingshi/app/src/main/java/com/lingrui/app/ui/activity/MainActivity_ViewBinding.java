package com.lingrui.app.ui.activity;

import android.view.View;
import butterknife.internal.Utils;
import com.lingrui.app.base.BaseActivity_ViewBinding;
import com.next.easynavigation.view.EasyNavigationBar;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class MainActivity_ViewBinding extends BaseActivity_ViewBinding {
    private MainActivity target;

    public MainActivity_ViewBinding(MainActivity mainActivity) {
        this(mainActivity, mainActivity.getWindow().getDecorView());
    }

    public MainActivity_ViewBinding(MainActivity mainActivity, View view) {
        super(mainActivity, view);
        this.target = mainActivity;
        mainActivity.easyNavigationBar = (EasyNavigationBar) Utils.findRequiredViewAsType(view, R.id.easy_navigation_bar, "field 'easyNavigationBar'", EasyNavigationBar.class);
    }

    @Override // com.lingrui.app.base.BaseActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        MainActivity mainActivity = this.target;
        if (mainActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        mainActivity.easyNavigationBar = null;
        super.unbind();
    }
}
