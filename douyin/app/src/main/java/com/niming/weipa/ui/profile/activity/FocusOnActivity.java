package com.niming.weipa.ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.ui.profile.adapter.d;
import com.scwang.smartrefresh.layout.b.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class FocusOnActivity extends BaseActivity {
    public static final String A0 = "intent_form";
    public static final String B0 = "intent_form_me";
    public static final String C0 = "intent_form_person_page";
    private static final int D0 = 20;
    public static final String v0 = "data_type";
    public static final String w0 = "focus_on";
    public static final String x0 = "fans";
    public static final String y0 = "is_myself";
    public static final String z0 = "target_uid";
    private String p0;
    private boolean q0;
    private String r0;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    private String s0;
    private d t0;
    @BindView(R.id.titleView)
    TitleView titleView;
    private boolean o0 = false;
    private String u0 = B0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements com.scwang.smartrefresh.layout.c.d {
        a() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull j jVar) {
            ((BaseActivity) FocusOnActivity.this).currentPage = 1;
            FocusOnActivity focusOnActivity = FocusOnActivity.this;
            focusOnActivity.a(focusOnActivity.p0, ((BaseActivity) FocusOnActivity.this).currentPage);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull j jVar) {
            FocusOnActivity.d(FocusOnActivity.this);
            FocusOnActivity focusOnActivity = FocusOnActivity.this;
            focusOnActivity.a(focusOnActivity.p0, ((BaseActivity) FocusOnActivity.this).currentPage);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {
        public c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("list"), RelationListBean.class);
                if (a2 != null) {
                    if (a2.size() == 0 && ((BaseActivity) FocusOnActivity.this).currentPage == 1) {
                        FocusOnActivity.this.setStatusEmpty();
                        return;
                    }
                    if (((BaseActivity) FocusOnActivity.this).currentPage == 1) {
                        FocusOnActivity.this.t0.replaceAll(a2);
                    } else {
                        FocusOnActivity.this.t0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            FocusOnActivity.i(FocusOnActivity.this);
                        }
                    }
                    FocusOnActivity.this.setStatusComplete();
                } else {
                    return;
                }
            } else if (((BaseActivity) FocusOnActivity.this).currentPage == 1) {
                FocusOnActivity.this.setStatusNetworkError();
            } else {
                FocusOnActivity.this.setStatusComplete();
            }
            XRefreshLayout xRefreshLayout = FocusOnActivity.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                FocusOnActivity.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int d(FocusOnActivity focusOnActivity) {
        int i = ((BaseActivity) focusOnActivity).currentPage;
        ((BaseActivity) focusOnActivity).currentPage = i + 1;
        return i;
    }

    static /* synthetic */ int i(FocusOnActivity focusOnActivity) {
        int i = ((BaseActivity) focusOnActivity).currentPage;
        ((BaseActivity) focusOnActivity).currentPage = i - 1;
        return i;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_focus_on;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        Intent intent = getIntent();
        this.p0 = intent.getStringExtra(v0);
        this.q0 = intent.getBooleanExtra(y0, false);
        this.r0 = intent.getStringExtra(z0);
        this.s0 = getUserInfo2().getCode();
        this.u0 = intent.getStringExtra(A0);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        if (x0.equals(this.p0)) {
            this.o0 = true;
        } else if (w0.equals(this.p0)) {
            this.o0 = false;
        }
        h();
        g();
        setStatusLoading(this.refreshLayout);
        d();
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(View view) {
        ((BaseActivity) this).currentPage = 1;
        setStatusLoading(this.refreshLayout);
        a(this.p0, ((BaseActivity) this).currentPage);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        c();
    }

    private void c() {
        a(this.p0, ((BaseActivity) this).currentPage);
    }

    private void d() {
        this.t0 = new d(this.activity, this.o0);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.t0);
    }

    private void g() {
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.d) new a());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new b());
    }

    private void h() {
        String str;
        String str2;
        int fans = getUserInfo2().getFans();
        int flow = getUserInfo2().getFlow();
        if (fans == 0) {
            str = "粉丝";
        } else {
            str = "粉丝(" + fans + ")";
        }
        if (flow == 0) {
            str2 = "关注";
        } else {
            str2 = "关注(" + flow + ")";
        }
        if (x0.equals(this.p0)) {
            TitleView titleView = this.titleView;
            if (!this.q0) {
                str = "TA的粉丝";
            }
            initTitle(titleView, str);
        } else if (w0.equals(this.p0)) {
            TitleView titleView2 = this.titleView;
            if (!this.q0) {
                str2 = "TA的关注";
            }
            initTitle(titleView2, str2);
        }
    }

    public String b() {
        return this.u0;
    }

    private void b(int i) {
        com.niming.weipa.e.c.b().e(i, "favorite", new c());
    }

    public static void a(Context context, String str, String str2, boolean z, String str3) {
        Intent intent = new Intent(context, FocusOnActivity.class);
        intent.putExtra(v0, str2);
        intent.putExtra(y0, z);
        intent.putExtra(z0, str);
        intent.putExtra(A0, str3);
        if (B0.equals(str3)) {
            intent.setFlags(335544320);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i) {
        if (str.equals(w0)) {
            b(i);
        } else if (str.equals(x0)) {
            a(i);
        }
    }

    private void a(int i) {
        com.niming.weipa.e.c.b().e(i, x0, new c());
    }
}
