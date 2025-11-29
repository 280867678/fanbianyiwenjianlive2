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

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment_ViewBinding */
/* loaded from: classes2.dex */
public class CommentListFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private CommentListFragment f27829b;

    /* renamed from: c */
    private View f27830c;

    @UiThread
    public CommentListFragment_ViewBinding(final CommentListFragment commentListFragment, View view) {
        this.f27829b = commentListFragment;
        commentListFragment.rlTitle = (RelativeLayout) Utils.m30443b(view, R.id.rl_title, "field 'rlTitle'", RelativeLayout.class);
        commentListFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View a = Utils.m30447a(view, (int) R.id.rl_bottom, "field 'rlBottom' and method 'onViewClicked'");
        commentListFragment.rlBottom = (RelativeLayout) Utils.m30441c(a, R.id.rl_bottom, "field 'rlBottom'", RelativeLayout.class);
        this.f27830c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                commentListFragment.onViewClicked();
            }
        });
        commentListFragment.tvTitle = (TextView) Utils.m30443b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CommentListFragment commentListFragment = this.f27829b;
        if (commentListFragment != null) {
            this.f27829b = null;
            commentListFragment.rlTitle = null;
            commentListFragment.recyclerView = null;
            commentListFragment.rlBottom = null;
            commentListFragment.tvTitle = null;
            this.f27830c.setOnClickListener(null);
            this.f27830c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
