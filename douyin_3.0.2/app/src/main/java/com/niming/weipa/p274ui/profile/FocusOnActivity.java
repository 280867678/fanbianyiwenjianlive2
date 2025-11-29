package com.niming.weipa.p274ui.profile;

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
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.profile.p281a.C5212c;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.FocusOnActivity */
/* loaded from: classes2.dex */
public class FocusOnActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f28181a = "data_type";

    /* renamed from: b */
    public static final String f28182b = "focus_on";

    /* renamed from: c */
    public static final String f28183c = "fans";

    /* renamed from: d */
    public static final String f28184d = "is_myself";

    /* renamed from: e */
    public static final String f28185e = "target_uid";

    /* renamed from: f */
    public static final String f28186f = "intent_form";

    /* renamed from: g */
    public static final String f28187g = "intent_form_me";

    /* renamed from: h */
    public static final String f28188h = "intent_form_person_page";

    /* renamed from: i */
    private static final int f28189i = 20;

    /* renamed from: j */
    private String f28190j;

    /* renamed from: k */
    private boolean f28191k;

    /* renamed from: l */
    private String f28192l;

    /* renamed from: m */
    private String f28193m;

    /* renamed from: n */
    private C5212c f28194n;

    /* renamed from: o */
    private String f28195o = f28187g;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.titleView)
    TitleView titleView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_focus_on;
    }

    /* renamed from: c */
    static /* synthetic */ int m7548c(FocusOnActivity focusOnActivity) {
        int i = focusOnActivity.currentPage;
        focusOnActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m7541h(FocusOnActivity focusOnActivity) {
        int i = focusOnActivity.currentPage;
        focusOnActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m7557a(Context context, String str, String str2, boolean z, String str3) {
        Intent intent = new Intent(context, FocusOnActivity.class);
        intent.putExtra(f28181a, str2);
        intent.putExtra(f28184d, z);
        intent.putExtra(f28185e, str);
        intent.putExtra(f28186f, str3);
        if (f28187g.equals(str3)) {
            intent.setFlags(335544320);
        }
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        Intent intent = getIntent();
        this.f28190j = intent.getStringExtra(f28181a);
        this.f28191k = intent.getBooleanExtra(f28184d, false);
        this.f28192l = intent.getStringExtra(f28185e);
        this.f28193m = getUserInfo2().getCode();
        this.f28195o = intent.getStringExtra(f28186f);
    }

    /* renamed from: a */
    public String m7559a() {
        return this.f28195o;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        m7552b();
        m7545e();
        setStatusLoading(this.refreshLayout);
        m7547d();
    }

    /* renamed from: b */
    private void m7552b() {
        if (f28183c.equals(this.f28190j)) {
            initTitle(this.titleView, this.f28191k ? "我的粉丝" : "TA的粉丝");
        } else if (f28182b.equals(this.f28190j)) {
            initTitle(this.titleView, this.f28191k ? "我的关注" : "TA的关注");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m7549c();
    }

    /* renamed from: c */
    private void m7549c() {
        m7553a(this.f28190j, this.currentPage);
    }

    /* renamed from: d */
    private void m7547d() {
        this.f28194n = new C5212c(this.activity);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.f28194n);
    }

    /* renamed from: e */
    private void m7545e() {
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.FocusOnActivity.1
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                FocusOnActivity.this.currentPage = 1;
                FocusOnActivity focusOnActivity = FocusOnActivity.this;
                focusOnActivity.m7553a(focusOnActivity.f28190j, FocusOnActivity.this.currentPage);
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.FocusOnActivity.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                FocusOnActivity.m7548c(FocusOnActivity.this);
                FocusOnActivity focusOnActivity = FocusOnActivity.this;
                focusOnActivity.m7553a(focusOnActivity.f28190j, FocusOnActivity.this.currentPage);
            }
        });
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        this.currentPage = 1;
        setStatusLoading(this.refreshLayout);
        m7553a(this.f28190j, this.currentPage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7553a(String str, int i) {
        if (str.equals(f28182b)) {
            m7551b(i);
        } else if (str.equals(f28183c)) {
            m7558a(i);
        }
    }

    /* renamed from: a */
    private void m7558a(int i) {
        HttpHelper2.m8877a().m8842d(i, f28183c, new C5202a());
    }

    /* renamed from: b */
    private void m7551b(int i) {
        HttpHelper2.m8877a().m8842d(i, "favorite", new C5202a());
    }

    /* renamed from: com.niming.weipa.ui.profile.FocusOnActivity$a */
    /* loaded from: classes2.dex */
    public class C5202a extends AbsHttpCallback {
        public C5202a() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("list"), RelationListBean.class);
                if (b != null) {
                    if (b.size() == 0 && FocusOnActivity.this.currentPage == 1) {
                        FocusOnActivity.this.setStatusEmpty();
                        return;
                    }
                    if (FocusOnActivity.this.currentPage == 1) {
                        FocusOnActivity.this.f28194n.replaceAll(b);
                    } else {
                        FocusOnActivity.this.f28194n.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            FocusOnActivity.m7541h(FocusOnActivity.this);
                        }
                    }
                    FocusOnActivity.this.setStatusComplete();
                } else {
                    return;
                }
            } else if (FocusOnActivity.this.currentPage == 1) {
                FocusOnActivity.this.setStatusNetworkError();
            } else {
                FocusOnActivity.this.setStatusComplete();
            }
            if (FocusOnActivity.this.refreshLayout != null) {
                FocusOnActivity.this.refreshLayout.mo5905q();
                FocusOnActivity.this.refreshLayout.mo5907p();
            }
        }
    }
}
