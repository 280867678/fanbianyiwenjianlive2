package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.ReportActivity_ViewBinding */
/* loaded from: classes14.dex */
public class ReportActivity_ViewBinding implements Unbinder {
    private ReportActivity target;

    @UiThread
    public ReportActivity_ViewBinding(ReportActivity reportActivity) {
        this(reportActivity, reportActivity.getWindow().getDecorView());
    }

    @UiThread
    public ReportActivity_ViewBinding(ReportActivity reportActivity, View view) {
        this.target = reportActivity;
        reportActivity.rvContentProblem = (RecyclerView) Utils.findRequiredViewAsType(view, C4721R.C4726id.rv_content_problem, "field 'rvContentProblem'", RecyclerView.class);
        reportActivity.rvAccountProblem = (RecyclerView) Utils.findRequiredViewAsType(view, C4721R.C4726id.rv_account_problem, "field 'rvAccountProblem'", RecyclerView.class);
        reportActivity.etUserFeedBack = (EditText) Utils.findRequiredViewAsType(view, C4721R.C4726id.et_user_feed_back, "field 'etUserFeedBack'", EditText.class);
        reportActivity.tvUserSize = (TextView) Utils.findRequiredViewAsType(view, C4721R.C4726id.tv_user_size, "field 'tvUserSize'", TextView.class);
        reportActivity.tvSubmit = (TextView) Utils.findRequiredViewAsType(view, C4721R.C4726id.tv_submit, "field 'tvSubmit'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ReportActivity reportActivity = this.target;
        if (reportActivity != null) {
            this.target = null;
            reportActivity.rvContentProblem = null;
            reportActivity.rvAccountProblem = null;
            reportActivity.etUserFeedBack = null;
            reportActivity.tvUserSize = null;
            reportActivity.tvSubmit = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
