package com.fanchen.imovie.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public abstract class BaseToolbarActivity extends BaseActivity {
    public ImageView mBackView;
    public TextView mTitleView;
    public Toolbar mToolbar;

    /* renamed from: x */
    public View.OnClickListener f12800x = new View.OnClickListener() { // from class: com.fanchen.imovie.base.BaseToolbarActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!BaseToolbarActivity.this.isFinishing()) {
                BaseToolbarActivity.this.finish();
            }
        }
    };

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: a */
    public void mo10678a(Bundle bundle, LayoutInflater layoutInflater) {
        super.mo10678a(bundle, layoutInflater);
        if (!checkToolbarViewNull()) {
            setSupportActionBar(this.mToolbar);
            this.mTitleView.setText(getActivityTitle());
        }
    }

    public boolean checkToolbarViewNull() {
        return this.mBackView == null || this.mTitleView == null || this.mToolbar == null;
    }

    public abstract String getActivityTitle();

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: j */
    public void mo31586j() {
        super.mo31586j();
        if (!checkToolbarViewNull()) {
            this.mBackView.setOnClickListener(this.f12800x);
        }
    }
}
