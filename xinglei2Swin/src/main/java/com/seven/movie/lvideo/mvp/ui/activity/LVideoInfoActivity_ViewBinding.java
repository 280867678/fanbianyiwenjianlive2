package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.lvideo.R;

public class LVideoInfoActivity_ViewBinding implements Unbinder {
    private LVideoInfoActivity target;
    private View view7f0b0143;

    @UiThread
    public LVideoInfoActivity_ViewBinding(LVideoInfoActivity lVideoInfoActivity) {
        this(lVideoInfoActivity, lVideoInfoActivity.getWindow().getDecorView());
    }

    @UiThread
    public LVideoInfoActivity_ViewBinding(final LVideoInfoActivity lVideoInfoActivity, View view) {
        this.target = lVideoInfoActivity;
        lVideoInfoActivity.content = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.content, "field 'content'", LinearLayout.class);
        view = Utils.findRequiredView(view, R.id.img_back, "field 'imgBack' and method 'onClick'");
        lVideoInfoActivity.imgBack = (ImageView) Utils.castView(view, R.id.img_back, "field 'imgBack'", ImageView.class);
        this.view7f0b0143 = view;
        view.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                lVideoInfoActivity.onClick(view);
            }
        });
    }

    @CallSuper
    public void unbind() {
        LVideoInfoActivity lVideoInfoActivity = this.target;
        if (lVideoInfoActivity != null) {
            this.target = null;
            lVideoInfoActivity.content = null;
            lVideoInfoActivity.imgBack = null;
            this.view7f0b0143.setOnClickListener(null);
            this.view7f0b0143 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
