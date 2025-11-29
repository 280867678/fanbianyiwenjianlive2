package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVideoSingleVideoActivity_ViewBinding */
/* loaded from: classes14.dex */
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
        View findRequiredView = Utils.findRequiredView(view, C4721R.C4726id.img_back, "method 'onClick'");
        this.view7f0b0143 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.LVideoSingleVideoActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoSingleVideoActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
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
