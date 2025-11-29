package com.niming.weipa.p274ui.feedback;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.feedback.FeedbackReplyActivity_ViewBinding */
/* loaded from: classes2.dex */
public class FeedbackReplyActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private FeedbackReplyActivity f27304b;

    /* renamed from: c */
    private View f27305c;

    /* renamed from: d */
    private View f27306d;

    @UiThread
    public FeedbackReplyActivity_ViewBinding(FeedbackReplyActivity feedbackReplyActivity) {
        this(feedbackReplyActivity, feedbackReplyActivity.getWindow().getDecorView());
    }

    @UiThread
    public FeedbackReplyActivity_ViewBinding(final FeedbackReplyActivity feedbackReplyActivity, View view) {
        this.f27304b = feedbackReplyActivity;
        feedbackReplyActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        feedbackReplyActivity.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        feedbackReplyActivity.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        View a = Utils.m30447a(view, (int) R.id.iv_photo, "field 'ivPhoto' and method 'onViewClicked'");
        feedbackReplyActivity.ivPhoto = (ImageView) Utils.m30441c(a, R.id.iv_photo, "field 'ivPhoto'", ImageView.class);
        this.f27305c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                feedbackReplyActivity.onViewClicked(view2);
            }
        });
        View a2 = Utils.m30447a(view, (int) R.id.tv_send, "field 'tvSend' and method 'onViewClicked'");
        feedbackReplyActivity.tvSend = (TextView) Utils.m30441c(a2, R.id.tv_send, "field 'tvSend'", TextView.class);
        this.f27306d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                feedbackReplyActivity.onViewClicked(view2);
            }
        });
        feedbackReplyActivity.etContent = (EditText) Utils.m30443b(view, R.id.et_content, "field 'etContent'", EditText.class);
        feedbackReplyActivity.llContent = (LinearLayout) Utils.m30443b(view, R.id.ll_content, "field 'llContent'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FeedbackReplyActivity feedbackReplyActivity = this.f27304b;
        if (feedbackReplyActivity != null) {
            this.f27304b = null;
            feedbackReplyActivity.titleView = null;
            feedbackReplyActivity.recyclerView = null;
            feedbackReplyActivity.refreshLayout = null;
            feedbackReplyActivity.ivPhoto = null;
            feedbackReplyActivity.tvSend = null;
            feedbackReplyActivity.etContent = null;
            feedbackReplyActivity.llContent = null;
            this.f27305c.setOnClickListener(null);
            this.f27305c = null;
            this.f27306d.setOnClickListener(null);
            this.f27306d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
