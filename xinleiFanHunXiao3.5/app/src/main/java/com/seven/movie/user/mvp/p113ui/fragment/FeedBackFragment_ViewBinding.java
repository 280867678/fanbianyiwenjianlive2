package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackFragment_ViewBinding */
/* loaded from: classes6.dex */
public class FeedBackFragment_ViewBinding implements Unbinder {
    private FeedBackFragment target;

    @UiThread
    public FeedBackFragment_ViewBinding(FeedBackFragment feedBackFragment, View view) {
        this.target = feedBackFragment;
        feedBackFragment.rvUserFeedback = (MyRecyclerView) Utils.findRequiredViewAsType(view, C5753R.C5758id.rv_user_feedback, "field 'rvUserFeedback'", MyRecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FeedBackFragment feedBackFragment = this.target;
        if (feedBackFragment != null) {
            this.target = null;
            feedBackFragment.rvUserFeedback = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
