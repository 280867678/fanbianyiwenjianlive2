package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.svideo.C5614R;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment_ViewBinding */
/* loaded from: classes4.dex */
public class SVideoSearchFilterFragment_ViewBinding implements Unbinder {
    private SVideoSearchFilterFragment target;
    private View view7f0b0393;

    @UiThread
    public SVideoSearchFilterFragment_ViewBinding(final SVideoSearchFilterFragment sVideoSearchFilterFragment, View view) {
        this.target = sVideoSearchFilterFragment;
        View findRequiredView = Utils.findRequiredView(view, C5614R.C5619id.tv_filter, "field 'mTvFilter' and method 'onClick'");
        sVideoSearchFilterFragment.mTvFilter = (TextView) Utils.castView(findRequiredView, C5614R.C5619id.tv_filter, "field 'mTvFilter'", TextView.class);
        this.view7f0b0393 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                sVideoSearchFilterFragment.onClick(view2);
            }
        });
        sVideoSearchFilterFragment.mLlFilter = (LinearLayout) Utils.findRequiredViewAsType(view, C5614R.C5619id.ll_filter, "field 'mLlFilter'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SVideoSearchFilterFragment sVideoSearchFilterFragment = this.target;
        if (sVideoSearchFilterFragment != null) {
            this.target = null;
            sVideoSearchFilterFragment.mTvFilter = null;
            sVideoSearchFilterFragment.mLlFilter = null;
            this.view7f0b0393.setOnClickListener(null);
            this.view7f0b0393 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
