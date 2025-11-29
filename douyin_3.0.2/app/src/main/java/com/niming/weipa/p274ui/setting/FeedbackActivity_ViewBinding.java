package com.niming.weipa.p274ui.setting;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.setting.FeedbackActivity_ViewBinding */
/* loaded from: classes2.dex */
public class FeedbackActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private FeedbackActivity f28697b;

    /* renamed from: c */
    private View f28698c;

    @UiThread
    public FeedbackActivity_ViewBinding(FeedbackActivity feedbackActivity) {
        this(feedbackActivity, feedbackActivity.getWindow().getDecorView());
    }

    @UiThread
    public FeedbackActivity_ViewBinding(final FeedbackActivity feedbackActivity, View view) {
        this.f28697b = feedbackActivity;
        feedbackActivity.etFeedbackContent = (EditText) Utils.m30443b(view, R.id.et_feedback_content, "field 'etFeedbackContent'", EditText.class);
        View a = Utils.m30447a(view, (int) R.id.tv_commit, "field 'tvCommit' and method 'onViewClicked'");
        feedbackActivity.tvCommit = (TextView) Utils.m30441c(a, R.id.tv_commit, "field 'tvCommit'", TextView.class);
        this.f28698c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.FeedbackActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                feedbackActivity.onViewClicked();
            }
        });
        feedbackActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FeedbackActivity feedbackActivity = this.f28697b;
        if (feedbackActivity != null) {
            this.f28697b = null;
            feedbackActivity.etFeedbackContent = null;
            feedbackActivity.tvCommit = null;
            feedbackActivity.titleView = null;
            this.f28698c.setOnClickListener(null);
            this.f28698c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
