package com.seven.movie.actress.mvp.ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.actress.R;

public class ActressDetailActivity_ViewBinding implements Unbinder {
    private ActressDetailActivity target;
    private View view7f0b02c2;
    private View view7f0b02dd;
    private View view7f0b0405;

    @UiThread
    public ActressDetailActivity_ViewBinding(ActressDetailActivity actressDetailActivity) {
        this(actressDetailActivity, actressDetailActivity.getWindow().getDecorView());
    }

    @UiThread
    public ActressDetailActivity_ViewBinding(final ActressDetailActivity actressDetailActivity, View view) {
        this.target = actressDetailActivity;
        String str = "method 'onClick'";
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_collection, str);
        this.view7f0b02c2 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                actressDetailActivity.onClick(view);
            }
        });
        findRequiredView = Utils.findRequiredView(view, R.id.tv_more, str);
        this.view7f0b0405 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                actressDetailActivity.onClick(view);
            }
        });
        view = Utils.findRequiredView(view, R.id.rl_search, str);
        this.view7f0b02dd = view;
        view.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                actressDetailActivity.onClick(view);
            }
        });
    }

    @CallSuper
    public void unbind() {
        if (this.target != null) {
            this.target = null;
            this.view7f0b02c2.setOnClickListener(null);
            this.view7f0b02c2 = null;
            this.view7f0b0405.setOnClickListener(null);
            this.view7f0b0405 = null;
            this.view7f0b02dd.setOnClickListener(null);
            this.view7f0b02dd = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
