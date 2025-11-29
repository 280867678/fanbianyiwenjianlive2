package com.niming.weipa.p298ui.promote;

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
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.InviteListModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.promote.p308a.InviteRecordAdapter;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.promote.InviteRecordActivity */
/* loaded from: classes2.dex */
public class InviteRecordActivity extends BaseActivity {

    /* renamed from: a */
    private InviteRecordAdapter f31656a;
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
    static /* synthetic */ int m7815b(InviteRecordActivity inviteRecordActivity) {
        int i = inviteRecordActivity.currentPage;
        inviteRecordActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m7812e(InviteRecordActivity inviteRecordActivity) {
        int i = inviteRecordActivity.currentPage;
        inviteRecordActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m7818a(Context context) {
        context.startActivity(new Intent(context, InviteRecordActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "邀請記錄");
        this.titleView.m11729c();
        View findViewById = getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f31656a = new InviteRecordAdapter(this.activity, (rect.height() - ConvertUtils.m29091a(270.0f)) - BarUtils.m29550a());
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.recyclerView.setAdapter(this.f31656a);
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity.1
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                InviteRecordActivity.this.currentPage = 1;
                InviteRecordActivity.this.m7819a();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity.2
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                InviteRecordActivity.m7815b(InviteRecordActivity.this);
                InviteRecordActivity.this.m7819a();
            }
        });
        m7819a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7819a() {
        HttpHelper2.m11293a().m11214f(this.currentPage, new AbsHttpCallback() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity.3
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getDataStr("data"), InviteListModel.DataBean.class);
                    if (InviteRecordActivity.this.currentPage == 1) {
                        InviteRecordActivity.this.f31656a.replaceAll(b);
                    } else {
                        InviteRecordActivity.this.f31656a.addAll(b);
                        if (ObjectUtils.m30709a((Collection) b)) {
                            InviteRecordActivity.m7812e(InviteRecordActivity.this);
                        }
                    }
                    if (ObjectUtils.m30709a((Collection) b)) {
                        InviteRecordActivity.this.tvInvite.setText("立即邀请");
                    } else {
                        InviteRecordActivity.this.tvInvite.setText("继续邀请");
                    }
                }
                if (InviteRecordActivity.this.refreshLayout != null) {
                    InviteRecordActivity.this.refreshLayout.mo5826q();
                    InviteRecordActivity.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @OnClick({R.id.tv_invite})
    public void onViewClicked() {
        PromoteActivity.m7811a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }
}
