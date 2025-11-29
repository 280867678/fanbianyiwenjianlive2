package com.niming.weipa.p298ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.adapter.C6040d;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.activity.FocusOnActivity */
/* loaded from: classes2.dex */
public class FocusOnActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31216a = "data_type";

    /* renamed from: b */
    public static final String f31217b = "focus_on";

    /* renamed from: c */
    public static final String f31218c = "fans";

    /* renamed from: d */
    public static final String f31219d = "is_myself";

    /* renamed from: e */
    public static final String f31220e = "target_uid";

    /* renamed from: f */
    public static final String f31221f = "intent_form";

    /* renamed from: g */
    public static final String f31222g = "intent_form_me";

    /* renamed from: h */
    public static final String f31223h = "intent_form_person_page";

    /* renamed from: i */
    private static final int f31224i = 20;

    /* renamed from: k */
    private String f31226k;

    /* renamed from: l */
    private boolean f31227l;

    /* renamed from: m */
    private String f31228m;

    /* renamed from: n */
    private String f31229n;

    /* renamed from: o */
    private C6040d f31230o;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.titleView)
    TitleView titleView;

    /* renamed from: j */
    private boolean f31225j = false;

    /* renamed from: p */
    private String f31231p = f31222g;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_focus_on;
    }

    /* renamed from: c */
    static /* synthetic */ int m8519c(FocusOnActivity focusOnActivity) {
        int i = focusOnActivity.currentPage;
        focusOnActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m8512h(FocusOnActivity focusOnActivity) {
        int i = focusOnActivity.currentPage;
        focusOnActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m8528a(Context context, String str, String str2, boolean z, String str3) {
        Intent intent = new Intent(context, FocusOnActivity.class);
        intent.putExtra(f31216a, str2);
        intent.putExtra(f31219d, z);
        intent.putExtra(f31220e, str);
        intent.putExtra(f31221f, str3);
        if (f31222g.equals(str3)) {
            intent.setFlags(335544320);
        }
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        Intent intent = getIntent();
        this.f31226k = intent.getStringExtra(f31216a);
        this.f31227l = intent.getBooleanExtra(f31219d, false);
        this.f31228m = intent.getStringExtra(f31220e);
        this.f31229n = getUserInfo2().getCode();
        this.f31231p = intent.getStringExtra(f31221f);
    }

    /* renamed from: a */
    public String m8530a() {
        return this.f31231p;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        if (f31218c.equals(this.f31226k)) {
            this.f31225j = true;
        } else if (f31217b.equals(this.f31226k)) {
            this.f31225j = false;
        }
        m8523b();
        m8516e();
        setStatusLoading(this.refreshLayout);
        m8518d();
    }

    /* renamed from: b */
    private void m8523b() {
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
        if (f31218c.equals(this.f31226k)) {
            TitleView titleView = this.titleView;
            if (!this.f31227l) {
                str = "TA的粉丝";
            }
            initTitle(titleView, str);
        } else if (f31217b.equals(this.f31226k)) {
            TitleView titleView2 = this.titleView;
            if (!this.f31227l) {
                str2 = "TA的关注";
            }
            initTitle(titleView2, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m8520c();
    }

    /* renamed from: c */
    private void m8520c() {
        m8524a(this.f31226k, this.currentPage);
    }

    /* renamed from: d */
    private void m8518d() {
        this.f31230o = new C6040d(this.activity, this.f31225j);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.f31230o);
    }

    /* renamed from: e */
    private void m8516e() {
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.activity.FocusOnActivity.1
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                FocusOnActivity.this.currentPage = 1;
                FocusOnActivity focusOnActivity = FocusOnActivity.this;
                focusOnActivity.m8524a(focusOnActivity.f31226k, FocusOnActivity.this.currentPage);
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.profile.activity.FocusOnActivity.2
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                FocusOnActivity.m8519c(FocusOnActivity.this);
                FocusOnActivity focusOnActivity = FocusOnActivity.this;
                focusOnActivity.m8524a(focusOnActivity.f31226k, FocusOnActivity.this.currentPage);
            }
        });
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        this.currentPage = 1;
        setStatusLoading(this.refreshLayout);
        m8524a(this.f31226k, this.currentPage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8524a(String str, int i) {
        if (str.equals(f31217b)) {
            m8522b(i);
        } else if (str.equals(f31218c)) {
            m8529a(i);
        }
    }

    /* renamed from: a */
    private void m8529a(int i) {
        HttpHelper2.m11293a().m11229d(i, f31218c, new C5986a());
    }

    /* renamed from: b */
    private void m8522b(int i) {
        HttpHelper2.m11293a().m11229d(i, "favorite", new C5986a());
    }

    /* renamed from: com.niming.weipa.ui.profile.activity.FocusOnActivity$a */
    /* loaded from: classes2.dex */
    public class C5986a extends AbsHttpCallback {
        public C5986a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("list"), RelationListBean.class);
                if (b != null) {
                    if (b.size() == 0 && FocusOnActivity.this.currentPage == 1) {
                        FocusOnActivity.this.setStatusEmpty();
                        return;
                    }
                    if (FocusOnActivity.this.currentPage == 1) {
                        FocusOnActivity.this.f31230o.replaceAll(b);
                    } else {
                        FocusOnActivity.this.f31230o.addAll(b);
                        if (ObjectUtils.m30709a((Collection) b)) {
                            FocusOnActivity.m8512h(FocusOnActivity.this);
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
                FocusOnActivity.this.refreshLayout.mo5826q();
                FocusOnActivity.this.refreshLayout.mo5828p();
            }
        }
    }
}
