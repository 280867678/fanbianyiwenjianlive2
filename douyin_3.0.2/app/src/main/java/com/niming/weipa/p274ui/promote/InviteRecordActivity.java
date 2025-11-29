package com.niming.weipa.p274ui.promote;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.InviteListModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.promote.p282a.InviteRecordAdapter;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.promote.InviteRecordActivity */
/* loaded from: classes2.dex */
public class InviteRecordActivity extends BaseActivity {

    /* renamed from: a */
    private InviteRecordAdapter f28476a;
    @BindView(R.id.ll_container)
    LinearLayout llContainer;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_invite)
    TextView tvInvite;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.acticity_invite_record;
    }

    /* renamed from: b */
    static /* synthetic */ int m7137b(InviteRecordActivity inviteRecordActivity) {
        int i = inviteRecordActivity.currentPage;
        inviteRecordActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m7134e(InviteRecordActivity inviteRecordActivity) {
        int i = inviteRecordActivity.currentPage;
        inviteRecordActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m7140a(Context context) {
        context.startActivity(new Intent(context, InviteRecordActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "邀請記錄");
        this.titleView.m9349c();
        View findViewById = getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f28476a = new InviteRecordAdapter(this.activity, (rect.height() - ConvertUtils.m26054a(270.0f)) - BarUtils.m26436a());
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.recyclerView.setAdapter(this.f28476a);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity.1
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                InviteRecordActivity.this.currentPage = 1;
                InviteRecordActivity.this.m7141a();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                InviteRecordActivity.m7137b(InviteRecordActivity.this);
                InviteRecordActivity.this.m7141a();
            }
        });
        m7141a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7141a() {
        HttpHelper2.m8877a().m8859b(this.currentPage, new AbsHttpCallback() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getDataStr("data"), InviteListModel.DataBean.class);
                    if (InviteRecordActivity.this.currentPage == 1) {
                        InviteRecordActivity.this.f28476a.replaceAll(b);
                    } else {
                        InviteRecordActivity.this.f28476a.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            InviteRecordActivity.m7134e(InviteRecordActivity.this);
                        }
                    }
                    if (ObjectUtils.m27083a((Collection) b)) {
                        InviteRecordActivity.this.tvInvite.setText("立即邀请");
                    } else {
                        InviteRecordActivity.this.tvInvite.setText("继续邀请");
                    }
                }
                if (InviteRecordActivity.this.refreshLayout != null) {
                    InviteRecordActivity.this.refreshLayout.mo5905q();
                    InviteRecordActivity.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @OnClick({R.id.tv_invite})
    public void onViewClicked() {
        PromoteActivity.m7133a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }
}
