package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.SelectPicOrVideoView;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackDetailFragment_ViewBinding */
/* loaded from: classes6.dex */
public class FeedBackDetailFragment_ViewBinding implements Unbinder {
    private FeedBackDetailFragment target;
    private View view7f0b05a2;

    @UiThread
    public FeedBackDetailFragment_ViewBinding(final FeedBackDetailFragment feedBackDetailFragment, View view) {
        this.target = feedBackDetailFragment;
        feedBackDetailFragment.rvUserProblem = (RecyclerView) Utils.findRequiredViewAsType(view, C5749R.C5754id.rv_user_problem, "field 'rvUserProblem'", RecyclerView.class);
        feedBackDetailFragment.etUserFeedBack = (EditText) Utils.findRequiredViewAsType(view, C5749R.C5754id.et_user_feed_back, "field 'etUserFeedBack'", EditText.class);
        feedBackDetailFragment.tvUserSize = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_size, "field 'tvUserSize'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.tv_submit, "field 'tvSubmit' and method 'onClick'");
        feedBackDetailFragment.tvSubmit = (TextView) Utils.castView(findRequiredView, C5749R.C5754id.tv_submit, "field 'tvSubmit'", TextView.class);
        this.view7f0b05a2 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.FeedBackDetailFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                feedBackDetailFragment.onClick(view2);
            }
        });
        feedBackDetailFragment.svSelect = (SelectPicOrVideoView) Utils.findRequiredViewAsType(view, C5749R.C5754id.sv_select, "field 'svSelect'", SelectPicOrVideoView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FeedBackDetailFragment feedBackDetailFragment = this.target;
        if (feedBackDetailFragment != null) {
            this.target = null;
            feedBackDetailFragment.rvUserProblem = null;
            feedBackDetailFragment.etUserFeedBack = null;
            feedBackDetailFragment.tvUserSize = null;
            feedBackDetailFragment.tvSubmit = null;
            feedBackDetailFragment.svSelect = null;
            this.view7f0b05a2.setOnClickListener(null);
            this.view7f0b05a2 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
