package com.fanchen.imovie.activity;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.base.BaseToolbarActivity_ViewBinding;

/* loaded from: classes.dex */
public class AboutActivity_ViewBinding extends BaseToolbarActivity_ViewBinding {

    /* renamed from: b */
    public AboutActivity f12669b;

    @UiThread
    public AboutActivity_ViewBinding(AboutActivity aboutActivity, View view) {
        super(aboutActivity, view);
        this.f12669b = aboutActivity;
        aboutActivity.mVersionTextView = (TextView) Utils.m36106b(view, R.id.tv_version, "field 'mVersionTextView'", TextView.class);
        aboutActivity.mMsRelativeLayout = (RelativeLayout) Utils.m36106b(view, R.id.rl_btn_web, "field 'mMsRelativeLayout'", RelativeLayout.class);
        aboutActivity.mQQRelativeLayout = (RelativeLayout) Utils.m36106b(view, R.id.rl_btn_qqnum, "field 'mQQRelativeLayout'", RelativeLayout.class);
        aboutActivity.mKfRelativeLayout = (RelativeLayout) Utils.m36106b(view, R.id.rl_btn_phonenum, "field 'mKfRelativeLayout'", RelativeLayout.class);
        aboutActivity.mEmailRelativeLayout = (RelativeLayout) Utils.m36106b(view, R.id.rl_btn_emailadress, "field 'mEmailRelativeLayout'", RelativeLayout.class);
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity_ViewBinding, butterknife.Unbinder
    /* renamed from: a */
    public void mo8934a() {
        AboutActivity aboutActivity = this.f12669b;
        if (aboutActivity != null) {
            this.f12669b = null;
            aboutActivity.mVersionTextView = null;
            aboutActivity.mMsRelativeLayout = null;
            aboutActivity.mQQRelativeLayout = null;
            aboutActivity.mKfRelativeLayout = null;
            aboutActivity.mEmailRelativeLayout = null;
            super.mo8934a();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
