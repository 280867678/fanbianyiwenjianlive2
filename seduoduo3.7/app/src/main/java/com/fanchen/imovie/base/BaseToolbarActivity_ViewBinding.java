package com.fanchen.imovie.base;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* loaded from: classes.dex */
public class BaseToolbarActivity_ViewBinding implements Unbinder {

    /* renamed from: a */
    public BaseToolbarActivity f12801a;

    @UiThread
    public BaseToolbarActivity_ViewBinding(BaseToolbarActivity baseToolbarActivity, View view) {
        this.f12801a = baseToolbarActivity;
        baseToolbarActivity.mBackView = (ImageView) Utils.m36106b(view, R.id.iv_top_back, "field 'mBackView'", ImageView.class);
        baseToolbarActivity.mTitleView = (TextView) Utils.m36106b(view, R.id.tv_top_title, "field 'mTitleView'", TextView.class);
        baseToolbarActivity.mToolbar = (Toolbar) Utils.m36106b(view, R.id.toolbar_top, "field 'mToolbar'", Toolbar.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        BaseToolbarActivity baseToolbarActivity = this.f12801a;
        if (baseToolbarActivity != null) {
            this.f12801a = null;
            baseToolbarActivity.mBackView = null;
            baseToolbarActivity.mTitleView = null;
            baseToolbarActivity.mToolbar = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
