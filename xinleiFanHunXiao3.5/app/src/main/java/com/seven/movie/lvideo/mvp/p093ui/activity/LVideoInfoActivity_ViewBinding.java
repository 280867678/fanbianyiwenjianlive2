package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.lvideo.C4717R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVideoInfoActivity_ViewBinding */
/* loaded from: classes14.dex */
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
        lVideoInfoActivity.content = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.content, "field 'content'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, C4717R.C4722id.img_back, "field 'imgBack' and method 'onClick'");
        lVideoInfoActivity.imgBack = (ImageView) Utils.castView(findRequiredView, C4717R.C4722id.img_back, "field 'imgBack'", ImageView.class);
        this.view7f0b0143 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.LVideoInfoActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoInfoActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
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
