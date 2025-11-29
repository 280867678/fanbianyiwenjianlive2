package com.lxj.xpopup.impl;

import android.content.Context;
import android.os.Build.VERSION;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.CenterPopupView;

public class LoadingPopupView extends CenterPopupView {
    private CharSequence title;
    private TextView tv_title;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    protected int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i != 0 ? i : R.layout._xpopup_center_impl_loading;
    }

    public LoadingPopupView bindLayout(int i) {
        this.bindLayoutId = i;
        return this;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.tv_title = (TextView) findViewById(R.id.tv_title);
        if (VERSION.SDK_INT >= 21) {
            getPopupImplView().setElevation(10.0f);
        }
        setup();
    }

    protected void setup() {
        CharSequence charSequence = this.title;
        if (charSequence != null && charSequence.length() != 0 && this.tv_title != null) {
            post(new LoadingPopupView$1(this));
        }
    }

    public LoadingPopupView setTitle(CharSequence charSequence) {
        this.title = charSequence;
        setup();
        return this;
    }
}
