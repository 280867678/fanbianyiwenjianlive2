package com.seven.movie.actress.mvp.p059ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.actress.C3635R;

/* renamed from: com.seven.movie.actress.mvp.ui.activity.ActressDetailActivity_ViewBinding */
/* loaded from: classes8.dex */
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
        View findRequiredView = Utils.findRequiredView(view, C3635R.C3640id.rl_collection, "method 'onClick'");
        this.view7f0b02c2 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.activity.ActressDetailActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                actressDetailActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C3635R.C3640id.tv_more, "method 'onClick'");
        this.view7f0b0405 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.activity.ActressDetailActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                actressDetailActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C3635R.C3640id.rl_search, "method 'onClick'");
        this.view7f0b02dd = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.activity.ActressDetailActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                actressDetailActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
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
