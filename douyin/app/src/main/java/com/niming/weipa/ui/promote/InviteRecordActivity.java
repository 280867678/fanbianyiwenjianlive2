package com.niming.weipa.ui.promote;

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
import com.blankj.utilcode.util.e;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.InviteListModel;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.c.d;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class InviteRecordActivity extends BaseActivity {
    @BindView(R.id.ll_container)
    LinearLayout llContainer;
    private com.niming.weipa.ui.promote.a.a o0;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_invite)
    TextView tvInvite;

    /* loaded from: classes2.dex */
    class a implements d {
        a() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull j jVar) {
            ((BaseActivity) InviteRecordActivity.this).currentPage = 1;
            InviteRecordActivity.this.b();
        }
    }

    /* loaded from: classes2.dex */
    class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull j jVar) {
            InviteRecordActivity.b(InviteRecordActivity.this);
            InviteRecordActivity.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), InviteListModel.DataBean.class);
                if (((BaseActivity) InviteRecordActivity.this).currentPage == 1) {
                    InviteRecordActivity.this.o0.replaceAll(a2);
                } else {
                    InviteRecordActivity.this.o0.addAll(a2);
                    if (k0.a((Collection) a2)) {
                        InviteRecordActivity.e(InviteRecordActivity.this);
                    }
                }
                if (k0.a((Collection) a2)) {
                    InviteRecordActivity.this.tvInvite.setText("立即邀请");
                } else {
                    InviteRecordActivity.this.tvInvite.setText("继续邀请");
                }
            }
            XRefreshLayout xRefreshLayout = InviteRecordActivity.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                InviteRecordActivity.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int b(InviteRecordActivity inviteRecordActivity) {
        int i = ((BaseActivity) inviteRecordActivity).currentPage;
        ((BaseActivity) inviteRecordActivity).currentPage = i + 1;
        return i;
    }

    static /* synthetic */ int e(InviteRecordActivity inviteRecordActivity) {
        int i = ((BaseActivity) inviteRecordActivity).currentPage;
        ((BaseActivity) inviteRecordActivity).currentPage = i - 1;
        return i;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.acticity_invite_record;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "邀請記錄");
        this.titleView.a();
        View findViewById = getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.o0 = new com.niming.weipa.ui.promote.a.a(this.activity, (rect.height() - t.a(270.0f)) - e.c());
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.recyclerView.setAdapter(this.o0);
        this.refreshLayout.a((d) new a());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new b());
        b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @OnClick({R.id.tv_invite})
    public void onViewClicked() {
        PromoteActivity.a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.niming.weipa.e.c.b().l(((BaseActivity) this).currentPage, new c());
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, InviteRecordActivity.class));
    }
}
