package com.one.cucumber.p292ui.airborne;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.constraint.ConstraintLayout;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.FrameLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AirborneSessionBean;
import com.one.cucumber.entity.AirborneSessionInfoBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p281db.DataDB;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.airborne.fragment.SessionFragment;
import com.one.cucumber.p292ui.airborne.p295a.AbstractC9367a;
import com.one.cucumber.utils.C10708m;
import com.tomatolive.library.utils.GsonUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.airborne.AirborneActivity */
/* loaded from: classes4.dex */
public class AirborneActivity extends BaseCommonActivity implements AbstractC9367a {

    /* renamed from: a */
    private ViewPager f31118a;

    /* renamed from: b */
    private PageStatus f31119b;

    /* renamed from: c */
    private FrameLayout f31120c;

    /* renamed from: d */
    private List<AirborneSessionBean> f31121d;

    /* renamed from: e */
    private String f31122e;

    /* renamed from: f */
    private List<SessionFragment> f31123f = new ArrayList();

    /* renamed from: g */
    private ListFragmentPagerAdapter<SessionFragment> f31124g;

    /* renamed from: a */
    public static void m40272a(@AbstractC0208af Context context) {
        context.startActivity(new Intent(context, AirborneActivity.class));
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_airborne;
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    protected void mo38003b() {
        super.mo38003b();
        this.f31118a = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f31120c = (FrameLayout) findViewById(C8607R.C8610id.layout_container);
        this.f31124g = new ListFragmentPagerAdapter<>(getSupportFragmentManager());
        this.f31118a.setPageMargin(getResources().getDimensionPixelOffset(C8607R.dimen.dp_20));
        this.f31118a.setAdapter(this.f31124g);
        this.f31119b = PageStatus.with(this.f31120c).loadingViewBackgroundColor(0).statusViewBackgroundColor(0).retry(new Runnable() { // from class: com.one.cucumber.ui.airborne.-$$Lambda$AirborneActivity$fRsq58E7w-IOfM4EMR7qquy_WpI
            @Override // java.lang.Runnable
            public final void run() {
                AirborneActivity.this.m40259q();
            }
        });
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: d */
    protected void mo37999d() {
        super.mo37999d();
        m40259q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m40259q() {
        this.f31119b.showLoading();
        m40258r();
    }

    /* renamed from: r */
    private void m40258r() {
        C8940b.m41304b(C8915i.f29348ee, AirborneSessionInfoBean.class).m41253a(new RequestCallback<AirborneSessionInfoBean>() { // from class: com.one.cucumber.ui.airborne.AirborneActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AirborneSessionInfoBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    AirborneSessionInfoBean airborneSessionInfoBean = baseModel2.dataList.get(0);
                    AirborneActivity.this.f31121d = airborneSessionInfoBean.getList();
                    AirborneActivity.this.f31122e = airborneSessionInfoBean.getIntroduction();
                }
                if (C10708m.m36153a(AirborneActivity.this.f31121d)) {
                    AirborneActivity airborneActivity = AirborneActivity.this;
                    airborneActivity.m40268a(airborneActivity.f31121d);
                    AirborneActivity.this.f31119b.hide();
                    if (AirborneActivity.this.f31124g.m41860a()) {
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) AirborneActivity.this.f31120c.getLayoutParams();
                        if (AirborneActivity.this.f31121d.size() > 1) {
                            layoutParams.leftMargin = (int) (AirborneActivity.this.getResources().getDisplayMetrics().widthPixels * 0.15f);
                        } else {
                            layoutParams.leftMargin = (int) (AirborneActivity.this.getResources().getDisplayMetrics().widthPixels * 0.05f);
                        }
                        layoutParams.rightMargin = layoutParams.leftMargin;
                        AirborneActivity.this.f31120c.setLayoutParams(layoutParams);
                        for (int i = 0; i < AirborneActivity.this.f31121d.size(); i++) {
                            AirborneActivity.this.f31123f.add(SessionFragment.m40229a(i, (AirborneSessionBean) AirborneActivity.this.f31121d.get(i)));
                        }
                        AirborneActivity.this.f31124g.m41858b(AirborneActivity.this.f31123f);
                        AirborneActivity.this.f31118a.setOffscreenPageLimit(AirborneActivity.this.f31123f.size());
                        return;
                    }
                    for (SessionFragment sessionFragment : AirborneActivity.this.f31123f) {
                        sessionFragment.m40224a(AirborneActivity.this.f31121d);
                    }
                    return;
                }
                AirborneActivity.this.f31119b.showEmpty();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AirborneSessionInfoBean> baseModel2, Throwable th) {
                AirborneActivity.this.m41532a(baseModel2.msg);
                if (AirborneActivity.this.f31124g.m41860a()) {
                    AirborneActivity.this.f31119b.showLoadFailed();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40268a(List<AirborneSessionBean> list) {
        try {
            DataDB.m41330a().m41328a(DataDB.f29442b, GsonUtils.toJson(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.one.cucumber.p292ui.airborne.p295a.AbstractC9367a
    /* renamed from: n */
    public boolean mo40256n() {
        return m41520h();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: e */
    protected void mo40262e() {
        m40259q();
    }

    @Override // com.one.cucumber.p292ui.airborne.p295a.AbstractC9367a
    /* renamed from: o */
    public void mo40255o() {
        m41537a(new DialogC8835a(this).m41573a(C8607R.string.sure, (View.OnClickListener) null).m41562c(GravityCompat.START).m41574a(C8607R.string.how_to_play).m41564b(this.f31122e));
    }

    @Override // com.one.cucumber.p292ui.airborne.p295a.AbstractC9367a
    /* renamed from: p */
    public void mo40254p() {
        m40258r();
    }
}
