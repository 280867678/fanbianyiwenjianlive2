package com.one.cucumber.p292ui.create;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CreativeRankAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CreativeCenterRankBean;
import com.one.cucumber.entity.CreativeCenterRankItemBean;
import com.one.cucumber.entity.CreativeCenterStatisticsBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.mine.ApplyForUploaderActivity;
import com.one.cucumber.p292ui.mine.MyVideoActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.CommonTitleBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.one.cucumber.ui.create.CreativeCenterActivity */
/* loaded from: classes4.dex */
public class CreativeCenterActivity extends BaseCommonActivity {

    /* renamed from: a */
    private TextView f31689a;

    /* renamed from: b */
    private TextView f31690b;

    /* renamed from: c */
    private TextView f31691c;

    /* renamed from: d */
    private CreativeRankAdapter f31692d = new CreativeRankAdapter();

    /* renamed from: e */
    private AtomicInteger f31693e = new AtomicInteger(0);

    /* renamed from: f */
    private ArrayList<CreativeCenterRankItemBean> f31694f;

    /* renamed from: g */
    private ArrayList<CreativeCenterRankItemBean> f31695g;

    /* renamed from: h */
    private ArrayList<CreativeCenterRankItemBean> f31696h;

    /* renamed from: i */
    private ArrayList<CreativeCenterRankItemBean> f31697i;

    /* renamed from: j */
    private PageStatus f31698j;

    /* renamed from: a */
    public static void m39977a(@AbstractC0208af Context context) {
        context.startActivity(new Intent(context, CreativeCenterActivity.class));
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_creative_center;
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    protected void mo38003b() {
        super.mo38003b();
        ((CommonTitleBar) findViewById(C8607R.C8610id.title_bar)).setTitle("创作中心");
        this.f31689a = (TextView) findViewById(C8607R.C8610id.tv_works_num);
        this.f31690b = (TextView) findViewById(C8607R.C8610id.tv_originate_num);
        this.f31691c = (TextView) findViewById(C8607R.C8610id.tv_uper_num);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.recycler_rank);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        recyclerView.setAdapter(this.f31692d);
        ((TextView) findViewById(C8607R.C8610id.tv_app_name)).setText(getString(C8607R.string.f_products, new Object[]{getString(C8607R.string.application_simple_name)}));
        this.f31698j = PageStatus.with((ViewGroup) findViewById(C8607R.C8610id.layout_status_container)).retry(new Runnable() { // from class: com.one.cucumber.ui.create.-$$Lambda$CreativeCenterActivity$_DYlZuYO5aVy7gXxpkWhmfC6O1E
            @Override // java.lang.Runnable
            public final void run() {
                CreativeCenterActivity.this.m39968n();
            }
        }).backgroundColor(0);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: c */
    protected void mo38320c() {
        super.mo38320c();
        m41529a(C8607R.C8610id.layout_works_manage, C8607R.C8610id.layout_apply_uper, C8607R.C8610id.iv_skill, C8607R.C8610id.iv_tools, C8607R.C8610id.iv_profit, C8607R.C8610id.iv_creative, C8607R.C8610id.iv_uper, C8607R.C8610id.iv_pt);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: d */
    protected void mo37999d() {
        super.mo37999d();
        m39968n();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38328a(View view) {
        super.mo38328a(view);
        int id = view.getId();
        if (id == C8607R.C8610id.layout_works_manage) {
            if (C10537c.m36867b(this)) {
                MyVideoActivity.m38865a(this);
            }
        } else if (id == C8607R.C8610id.layout_apply_uper) {
            if (C10537c.m36867b(this)) {
                ApplyForUploaderActivity.m39107a(this);
            }
        } else if (id == C8607R.C8610id.iv_skill) {
            ApplyForUploaderActivity.m39106a(this, "#/pages/User/Ups/CreativeSkills/index?isHiddenTopBar=1&from=android");
        } else if (id == C8607R.C8610id.iv_tools) {
            ApplyForUploaderActivity.m39106a(this, "#/pages/User/Ups/EditingTools/index?isHiddenTopBar=1&from=android");
        } else if (id == C8607R.C8610id.iv_profit) {
            ApplyForUploaderActivity.m39106a(this, "#/pages/User/Ups/VideoProfit/index?isHiddenTopBar=1&from=android");
        } else if (id == C8607R.C8610id.iv_creative) {
            ApplyForUploaderActivity.m39106a(this, "#/pages/User/Ups/CreateVideo/index?isHiddenTopBar=1&from=android");
        } else if (id == C8607R.C8610id.iv_uper) {
            ApplyForUploaderActivity.m39106a(this, "#/pages/User/Ups/MonthlyIncome/index?isHiddenTopBar=1&from=android");
        } else if (id == C8607R.C8610id.iv_pt) {
            ApplyForUploaderActivity.m39106a(this, "#/pages/User/Ups/JoinUPGroupChat/index?isHiddenTopBar=1&from=android");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m39968n() {
        this.f31693e.set(5);
        this.f31698j.showLoading();
        m39966p();
        m39965q();
        m39964r();
        m39963s();
        m39962t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m39967o() {
        if (this.f31693e.decrementAndGet() == 0) {
            this.f31698j.hide();
            ArrayList arrayList = new ArrayList();
            if (C10708m.m36153a(this.f31694f)) {
                arrayList.add(new CreativeCenterRankBean(0, this.f31694f));
            }
            if (C10708m.m36153a(this.f31695g)) {
                arrayList.add(new CreativeCenterRankBean(1, this.f31695g));
            }
            if (C10708m.m36153a(this.f31696h)) {
                arrayList.add(new CreativeCenterRankBean(2, this.f31696h));
            }
            if (C10708m.m36153a(this.f31697i)) {
                arrayList.add(new CreativeCenterRankBean(3, this.f31697i));
            }
            this.f31692d.mo40618a((Collection) arrayList);
        }
    }

    /* renamed from: p */
    private void m39966p() {
        C8940b.m41304b(C8915i.f29352ei, CreativeCenterStatisticsBean.class).m41253a(new RequestCallback<CreativeCenterStatisticsBean>() { // from class: com.one.cucumber.ui.create.CreativeCenterActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CreativeCenterStatisticsBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    CreativeCenterStatisticsBean creativeCenterStatisticsBean = baseModel2.dataList.get(0);
                    CreativeCenterActivity.this.f31691c.setText(C10724x.m36001a(creativeCenterStatisticsBean.getUpersCnt()));
                    if (C10537c.m36891a()) {
                        CreativeCenterActivity.this.f31690b.setText(C10724x.m36001a(creativeCenterStatisticsBean.getOriginalWorksCnt()));
                        CreativeCenterActivity.this.f31689a.setText(C10724x.m36001a(creativeCenterStatisticsBean.getWorksCnt()));
                        return;
                    }
                    CreativeCenterActivity.this.f31690b.setText("0");
                    CreativeCenterActivity.this.f31689a.setText("0");
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                CreativeCenterActivity.this.m39967o();
            }
        });
    }

    /* renamed from: q */
    private void m39965q() {
        C8940b.m41304b(C8915i.f29353ej, CreativeCenterRankItemBean.class).m41253a(new RequestCallback<CreativeCenterRankItemBean>() { // from class: com.one.cucumber.ui.create.CreativeCenterActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CreativeCenterRankItemBean> baseModel2, boolean z) {
                CreativeCenterActivity.this.f31694f = baseModel2.dataList;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                CreativeCenterActivity.this.m39967o();
            }
        });
    }

    /* renamed from: r */
    private void m39964r() {
        C8940b.m41304b(C8915i.f29354ek, CreativeCenterRankItemBean.class).m41253a(new RequestCallback<CreativeCenterRankItemBean>() { // from class: com.one.cucumber.ui.create.CreativeCenterActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CreativeCenterRankItemBean> baseModel2, boolean z) {
                CreativeCenterActivity.this.f31695g = baseModel2.dataList;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                CreativeCenterActivity.this.m39967o();
            }
        });
    }

    /* renamed from: s */
    private void m39963s() {
        C8940b.m41304b(C8915i.f29355el, CreativeCenterRankItemBean.class).m41253a(new RequestCallback<CreativeCenterRankItemBean>() { // from class: com.one.cucumber.ui.create.CreativeCenterActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CreativeCenterRankItemBean> baseModel2, boolean z) {
                CreativeCenterActivity.this.f31696h = baseModel2.dataList;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                CreativeCenterActivity.this.m39967o();
            }
        });
    }

    /* renamed from: t */
    private void m39962t() {
        C8940b.m41304b(C8915i.f29356em, CreativeCenterRankItemBean.class).m41253a(new RequestCallback<CreativeCenterRankItemBean>() { // from class: com.one.cucumber.ui.create.CreativeCenterActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CreativeCenterRankItemBean> baseModel2, boolean z) {
                CreativeCenterActivity.this.f31697i = baseModel2.dataList;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                CreativeCenterActivity.this.m39967o();
            }
        });
    }
}
