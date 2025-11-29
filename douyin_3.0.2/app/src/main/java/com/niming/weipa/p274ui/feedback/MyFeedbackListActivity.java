package com.niming.weipa.p274ui.feedback;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Feedback;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.feedback.p277a.MyFeedbackAdapter;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.MyFeedbackListActivity */
/* loaded from: classes2.dex */
public class MyFeedbackListActivity extends BaseActivity {

    /* renamed from: a */
    private MyFeedbackAdapter f27311a;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_my_feedback_list;
    }

    /* renamed from: c */
    static /* synthetic */ int m8564c(MyFeedbackListActivity myFeedbackListActivity) {
        int i = myFeedbackListActivity.currentPage;
        myFeedbackListActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: f */
    static /* synthetic */ int m8561f(MyFeedbackListActivity myFeedbackListActivity) {
        int i = myFeedbackListActivity.currentPage;
        myFeedbackListActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m8568a(Context context) {
        context.startActivity(new Intent(context, MyFeedbackListActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "我的反馈");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.f27311a = new MyFeedbackAdapter(this.activity);
        this.f27311a.m8555a(new MyFeedbackAdapter.AbstractC4946a() { // from class: com.niming.weipa.ui.feedback.MyFeedbackListActivity.1
            @Override // com.niming.weipa.p274ui.feedback.p277a.MyFeedbackAdapter.AbstractC4946a
            /* renamed from: a */
            public void mo8554a(Feedback feedback, int i) {
                FeedbackReplyActivity.m8584a(MyFeedbackListActivity.this.activity, feedback);
            }
        });
        this.recyclerView.setAdapter(this.f27311a);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.feedback.MyFeedbackListActivity.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                MyFeedbackListActivity.this.currentPage = 1;
                MyFeedbackListActivity.this.m8569a();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.feedback.MyFeedbackListActivity.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                MyFeedbackListActivity.m8564c(MyFeedbackListActivity.this);
                MyFeedbackListActivity.this.m8569a();
            }
        });
        setStatusLoading(this.refreshLayout);
        m8569a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8569a() {
        HttpHelper.m9008a().m9006a(this.currentPage, new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.MyFeedbackListActivity.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getResultStr("data"), Feedback.class);
                    if (MyFeedbackListActivity.this.currentPage == 1) {
                        MyFeedbackListActivity.this.f27311a.replaceAll(b);
                    } else {
                        MyFeedbackListActivity.this.f27311a.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            MyFeedbackListActivity.m8561f(MyFeedbackListActivity.this);
                        }
                    }
                    MyFeedbackListActivity.this.setStatusComplete();
                } else if (MyFeedbackListActivity.this.currentPage == 1) {
                    MyFeedbackListActivity.this.setStatusNetworkError();
                } else {
                    MyFeedbackListActivity.this.setStatusComplete();
                }
                if (MyFeedbackListActivity.this.refreshLayout != null) {
                    MyFeedbackListActivity.this.refreshLayout.mo5905q();
                    MyFeedbackListActivity.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        this.currentPage = 1;
        setStatusLoading(this.refreshLayout);
        m8569a();
    }
}
