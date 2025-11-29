package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class CommentListDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private CommentListDialogFragment f27823b;

    /* renamed from: c */
    private View f27824c;

    @UiThread
    public CommentListDialogFragment_ViewBinding(final CommentListDialogFragment commentListDialogFragment, View view) {
        this.f27823b = commentListDialogFragment;
        commentListDialogFragment.rlTitle = (RelativeLayout) Utils.m30443b(view, R.id.rl_title, "field 'rlTitle'", RelativeLayout.class);
        commentListDialogFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        commentListDialogFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        View a = Utils.m30447a(view, (int) R.id.rl_bottom, "field 'rlBottom' and method 'onViewClicked'");
        commentListDialogFragment.rlBottom = (RelativeLayout) Utils.m30441c(a, R.id.rl_bottom, "field 'rlBottom'", RelativeLayout.class);
        this.f27824c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                commentListDialogFragment.onViewClicked();
            }
        });
        commentListDialogFragment.tvTitle = (TextView) Utils.m30443b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CommentListDialogFragment commentListDialogFragment = this.f27823b;
        if (commentListDialogFragment != null) {
            this.f27823b = null;
            commentListDialogFragment.rlTitle = null;
            commentListDialogFragment.recyclerView = null;
            commentListDialogFragment.refreshLayout = null;
            commentListDialogFragment.rlBottom = null;
            commentListDialogFragment.tvTitle = null;
            this.f27824c.setOnClickListener(null);
            this.f27824c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
