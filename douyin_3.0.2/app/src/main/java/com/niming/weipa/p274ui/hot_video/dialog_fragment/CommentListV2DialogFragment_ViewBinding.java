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

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class CommentListV2DialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private CommentListV2DialogFragment f27847b;

    /* renamed from: c */
    private View f27848c;

    @UiThread
    public CommentListV2DialogFragment_ViewBinding(final CommentListV2DialogFragment commentListV2DialogFragment, View view) {
        this.f27847b = commentListV2DialogFragment;
        commentListV2DialogFragment.rlTitle = (RelativeLayout) Utils.m30443b(view, R.id.rl_title, "field 'rlTitle'", RelativeLayout.class);
        commentListV2DialogFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        commentListV2DialogFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        View a = Utils.m30447a(view, (int) R.id.rl_bottom, "field 'rlBottom' and method 'onViewClicked'");
        commentListV2DialogFragment.rlBottom = (RelativeLayout) Utils.m30441c(a, R.id.rl_bottom, "field 'rlBottom'", RelativeLayout.class);
        this.f27848c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                commentListV2DialogFragment.onViewClicked();
            }
        });
        commentListV2DialogFragment.tvTitle = (TextView) Utils.m30443b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CommentListV2DialogFragment commentListV2DialogFragment = this.f27847b;
        if (commentListV2DialogFragment != null) {
            this.f27847b = null;
            commentListV2DialogFragment.rlTitle = null;
            commentListV2DialogFragment.recyclerView = null;
            commentListV2DialogFragment.refreshLayout = null;
            commentListV2DialogFragment.rlBottom = null;
            commentListV2DialogFragment.tvTitle = null;
            this.f27848c.setOnClickListener(null);
            this.f27848c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
