package com.niming.weipa.ui.feedback;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.c;
import butterknife.internal.e;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FeedbackReplyActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private FeedbackReplyActivity f8530b;

    /* renamed from: c  reason: collision with root package name */
    private View f8531c;

    /* renamed from: d  reason: collision with root package name */
    private View f8532d;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ FeedbackReplyActivity o0;

        a(FeedbackReplyActivity feedbackReplyActivity) {
            this.o0 = feedbackReplyActivity;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c {
        final /* synthetic */ FeedbackReplyActivity o0;

        b(FeedbackReplyActivity feedbackReplyActivity) {
            this.o0 = feedbackReplyActivity;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    @UiThread
    public FeedbackReplyActivity_ViewBinding(FeedbackReplyActivity feedbackReplyActivity) {
        this(feedbackReplyActivity, feedbackReplyActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FeedbackReplyActivity feedbackReplyActivity = this.f8530b;
        if (feedbackReplyActivity != null) {
            this.f8530b = null;
            feedbackReplyActivity.titleView = null;
            feedbackReplyActivity.recyclerView = null;
            feedbackReplyActivity.refreshLayout = null;
            feedbackReplyActivity.ivPhoto = null;
            feedbackReplyActivity.tvSend = null;
            feedbackReplyActivity.etContent = null;
            feedbackReplyActivity.llContent = null;
            feedbackReplyActivity.clBottomContainer = null;
            this.f8531c.setOnClickListener(null);
            this.f8531c = null;
            this.f8532d.setOnClickListener(null);
            this.f8532d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public FeedbackReplyActivity_ViewBinding(FeedbackReplyActivity feedbackReplyActivity, View view) {
        this.f8530b = feedbackReplyActivity;
        feedbackReplyActivity.titleView = (TitleView) e.c(view, R.id.title_view, "field 'titleView'", TitleView.class);
        feedbackReplyActivity.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        feedbackReplyActivity.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        View a2 = e.a(view, (int) R.id.iv_photo, "field 'ivPhoto' and method 'onViewClicked'");
        feedbackReplyActivity.ivPhoto = (ImageView) e.a(a2, R.id.iv_photo, "field 'ivPhoto'", ImageView.class);
        this.f8531c = a2;
        a2.setOnClickListener(new a(feedbackReplyActivity));
        View a3 = e.a(view, (int) R.id.tv_send, "field 'tvSend' and method 'onViewClicked'");
        feedbackReplyActivity.tvSend = (TextView) e.a(a3, R.id.tv_send, "field 'tvSend'", TextView.class);
        this.f8532d = a3;
        a3.setOnClickListener(new b(feedbackReplyActivity));
        feedbackReplyActivity.etContent = (EditText) e.c(view, R.id.et_content, "field 'etContent'", EditText.class);
        feedbackReplyActivity.llContent = (LinearLayout) e.c(view, R.id.ll_content, "field 'llContent'", LinearLayout.class);
        feedbackReplyActivity.clBottomContainer = (ConstraintLayout) e.c(view, R.id.clBottomContainer, "field 'clBottomContainer'", ConstraintLayout.class);
    }
}
