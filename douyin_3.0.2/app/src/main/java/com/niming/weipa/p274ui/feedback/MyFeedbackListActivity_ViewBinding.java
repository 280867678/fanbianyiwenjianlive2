package com.niming.weipa.p274ui.feedback;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.feedback.MyFeedbackListActivity_ViewBinding */
/* loaded from: classes2.dex */
public class MyFeedbackListActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private MyFeedbackListActivity f27316b;

    @UiThread
    public MyFeedbackListActivity_ViewBinding(MyFeedbackListActivity myFeedbackListActivity) {
        this(myFeedbackListActivity, myFeedbackListActivity.getWindow().getDecorView());
    }

    @UiThread
    public MyFeedbackListActivity_ViewBinding(MyFeedbackListActivity myFeedbackListActivity, View view) {
        this.f27316b = myFeedbackListActivity;
        myFeedbackListActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        myFeedbackListActivity.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        myFeedbackListActivity.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MyFeedbackListActivity myFeedbackListActivity = this.f27316b;
        if (myFeedbackListActivity != null) {
            this.f27316b = null;
            myFeedbackListActivity.titleView = null;
            myFeedbackListActivity.recyclerView = null;
            myFeedbackListActivity.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
