package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.lvideo.R;

public class LVideoSingleVideoActivity_ViewBinding implements Unbinder {
    private LVideoSingleVideoActivity target;
    private View view7f0b0143;

    @UiThread
    public LVideoSingleVideoActivity_ViewBinding(LVideoSingleVideoActivity lVideoSingleVideoActivity) {
        this(lVideoSingleVideoActivity, lVideoSingleVideoActivity.getWindow().getDecorView());
    }

    @UiThread
    public LVideoSingleVideoActivity_ViewBinding(final LVideoSingleVideoActivity lVideoSingleVideoActivity, View view) {
        this.target = lVideoSingleVideoActivity;
        view = Utils.findRequiredView(view, R.id.img_back, "method 'onClick'");
        this.view7f0b0143 = view;
        view.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                lVideoSingleVideoActivity.onClick(view);
            }
        });
    }

    @CallSuper
    public void unbind() {
        if (this.target != null) {
            this.target = null;
            this.view7f0b0143.setOnClickListener(null);
            this.view7f0b0143 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
