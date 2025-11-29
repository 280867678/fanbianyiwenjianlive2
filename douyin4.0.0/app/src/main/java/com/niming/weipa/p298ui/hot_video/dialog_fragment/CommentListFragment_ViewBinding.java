package com.niming.weipa.p298ui.hot_video.dialog_fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment_ViewBinding */
/* loaded from: classes2.dex */
public class CommentListFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private CommentListFragment f30782b;

    /* renamed from: c */
    private View f30783c;

    @UiThread
    public CommentListFragment_ViewBinding(final CommentListFragment commentListFragment, View view) {
        this.f30782b = commentListFragment;
        commentListFragment.rlTitle = (RelativeLayout) Utils.m34300b(view, R.id.rl_title, "field 'rlTitle'", RelativeLayout.class);
        commentListFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View a = Utils.m34304a(view, (int) R.id.rl_bottom, "field 'rlBottom' and method 'onViewClicked'");
        commentListFragment.rlBottom = (RelativeLayout) Utils.m34298c(a, R.id.rl_bottom, "field 'rlBottom'", RelativeLayout.class);
        this.f30783c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                commentListFragment.onViewClicked();
            }
        });
        commentListFragment.tvTitle = (TextView) Utils.m34300b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CommentListFragment commentListFragment = this.f30782b;
        if (commentListFragment != null) {
            this.f30782b = null;
            commentListFragment.rlTitle = null;
            commentListFragment.recyclerView = null;
            commentListFragment.rlBottom = null;
            commentListFragment.tvTitle = null;
            this.f30783c.setOnClickListener(null);
            this.f30783c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
