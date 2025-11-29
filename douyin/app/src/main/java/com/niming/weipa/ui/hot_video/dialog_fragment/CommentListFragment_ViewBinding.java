package com.niming.weipa.ui.hot_video.dialog_fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.c;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class CommentListFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private CommentListFragment f8812b;

    /* renamed from: c  reason: collision with root package name */
    private View f8813c;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ CommentListFragment o0;

        a(CommentListFragment commentListFragment) {
            this.o0 = commentListFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked();
        }
    }

    @UiThread
    public CommentListFragment_ViewBinding(CommentListFragment commentListFragment, View view) {
        this.f8812b = commentListFragment;
        commentListFragment.rlTitle = (RelativeLayout) e.c(view, R.id.rl_title, "field 'rlTitle'", RelativeLayout.class);
        commentListFragment.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View a2 = e.a(view, (int) R.id.rl_bottom, "field 'rlBottom' and method 'onViewClicked'");
        commentListFragment.rlBottom = (RelativeLayout) e.a(a2, R.id.rl_bottom, "field 'rlBottom'", RelativeLayout.class);
        this.f8813c = a2;
        a2.setOnClickListener(new a(commentListFragment));
        commentListFragment.tvTitle = (TextView) e.c(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CommentListFragment commentListFragment = this.f8812b;
        if (commentListFragment != null) {
            this.f8812b = null;
            commentListFragment.rlTitle = null;
            commentListFragment.recyclerView = null;
            commentListFragment.rlBottom = null;
            commentListFragment.tvTitle = null;
            this.f8813c.setOnClickListener(null);
            this.f8813c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
