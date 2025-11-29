package com.slzhibo.library.p018ui.activity.noble;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.activity.noble.NobilityPrivilegeActivity;
import com.slzhibo.library.p018ui.adapter.NobilityPrivilegeAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.p018ui.view.headview.NobilityPrivilegeHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p316h.p327e.NobilityPrivilegePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.INobilityPrivilegeView;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity */
/* loaded from: classes2.dex */
public class NobilityPrivilegeActivity extends BaseActivity<NobilityPrivilegePresenter> implements INobilityPrivilegeView {

    /* renamed from: n */
    public LinearLayout f5468n;

    /* renamed from: o */
    public BGATitleBar f5469o;

    /* renamed from: p */
    public RecyclerView f5470p;

    /* renamed from: q */
    public NobilityPrivilegeHeadView f5471q;

    /* renamed from: r */
    public NobilityPrivilegeAdapter f5472r;

    /* renamed from: s */
    public int f5473s = -1;

    /* renamed from: t */
    public int f5474t;

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity$a */
    /* loaded from: classes2.dex */
    public class C2174a implements BGATitleBar.AbstractC3071e {
        public C2174a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: a */
        public void mo13194a() {
            NobilityPrivilegeActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: b */
        public void mo13193b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: c */
        public void mo13192c() {
            Intent intent = new Intent(NobilityPrivilegeActivity.this.f4601c, WebViewActivity.class);
            intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
            intent.putExtra("url", ConstantUtils.APP_PARAM_NOBLE_DESC);
            intent.putExtra("title", NobilityPrivilegeActivity.this.getString(R$string.fq_nobility_desc_faq));
            NobilityPrivilegeActivity.this.startActivity(intent);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.titlebar.BGATitleBar.AbstractC3071e
        /* renamed from: d */
        public void mo13191d() {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity$b */
    /* loaded from: classes2.dex */
    public class C2175b extends RecyclerView.OnScrollListener {

        /* renamed from: a */
        public int f5476a = 0;

        public C2175b() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            this.f5476a += i2;
            if (this.f5476a < 0) {
                this.f5476a = 0;
            }
            if (this.f5476a < NobilityPrivilegeActivity.this.f5474t) {
                NobilityPrivilegeActivity.this.f5468n.setBackgroundColor(Color.argb((int) ((this.f5476a / NobilityPrivilegeActivity.this.f5474t) * 255.0f), 255, 255, 255));
                NobilityPrivilegeActivity.this.f5469o.m13209c(R$drawable.fq_ic_title_back_white);
                NobilityPrivilegeActivity.this.f5469o.m13201e(R$drawable.fq_ic_my_live_car_help_white);
                NobilityPrivilegeActivity.this.f5469o.m13203d("");
                NobilityPrivilegeActivity.this.f4603e.statusBarDarkFont(false).init();
                return;
            }
            NobilityPrivilegeActivity.this.f5468n.setBackgroundColor(Color.argb(255, 255, 255, 255));
            NobilityPrivilegeActivity.this.f5469o.m13209c(R$drawable.fq_ic_title_back);
            NobilityPrivilegeActivity.this.f5469o.m13201e(R$drawable.fq_ic_my_live_car_help);
            NobilityPrivilegeActivity.this.f5469o.m13203d(NobilityPrivilegeActivity.this.getString(R$string.fq_nobility_my));
            NobilityPrivilegeActivity.this.f4603e.statusBarDarkFont(true).init();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity$c */
    /* loaded from: classes2.dex */
    public class C2176c implements BaseQuickAdapter.OnItemClickListener {
        public C2176c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
            if (menuEntity != null) {
                Intent intent = new Intent(NobilityPrivilegeActivity.this.f4601c, WebViewActivity.class);
                intent.putExtra("url", NobilityPrivilegeActivity.this.m17280k(i));
                intent.putExtra("title", menuEntity.menuTitle);
                NobilityPrivilegeActivity.this.f4601c.startActivity(intent);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_privilege;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        super.mo17295C();
        this.f4603e.statusBarDarkFont(false).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.d.g
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                NobilityPrivilegeActivity.this.m17281j0();
            }
        });
        this.f5469o.m13219a(new C2174a());
        this.f5470p.addOnScrollListener(new C2175b());
        this.f5472r.setOnItemClickListener(new C2176c());
        this.f5471q.setOnEnterHideListener(new NobilityPrivilegeHeadView.AbstractC2818a() { // from class: e.t.a.h.a.d.h
            @Override // com.slzhibo.library.p018ui.view.headview.NobilityPrivilegeHeadView.AbstractC2818a
            /* renamed from: a */
            public final void mo4305a(boolean z) {
                NobilityPrivilegeActivity.this.m17286f(z);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityPrivilegeView
    /* renamed from: f */
    public void mo3082f() {
    }

    /* renamed from: h0 */
    public final List<MenuEntity> m17283h0() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R$array.fq_nobility_privilege_tips);
        int[] iArr = {R$drawable.fq_ic_nobility_privilege_label_1, R$drawable.fq_ic_nobility_privilege_label_2, R$drawable.fq_ic_nobility_privilege_label_3, R$drawable.fq_ic_nobility_privilege_label_4, R$drawable.fq_ic_nobility_privilege_label_5, R$drawable.fq_ic_nobility_privilege_label_6, R$drawable.fq_ic_nobility_privilege_label_7, R$drawable.fq_ic_nobility_privilege_label_8, R$drawable.fq_ic_nobility_privilege_label_9, R$drawable.fq_ic_nobility_privilege_label_10, R$drawable.fq_ic_nobility_privilege_label_11};
        for (int i = 0; i < m17292a(iArr); i++) {
            arrayList.add(new MenuEntity(stringArray[i], iArr[i]));
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public final void m17282i0() {
        this.f5471q = new NobilityPrivilegeHeadView(this.f4601c);
        this.f5472r = new NobilityPrivilegeAdapter(R$layout.fq_item_list_nobility_privilege);
        this.f5470p.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5470p.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5470p.setAdapter(this.f5472r);
        this.f5472r.bindToRecyclerView(this.f5470p);
        this.f5472r.addHeaderView(this.f5471q);
        this.f5472r.addFooterView(new NobilityPrivilegeFooterView(this.f4601c));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5468n = (LinearLayout) findViewById(R$id.ll_title_bar_bg);
        this.f5469o = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        this.f5470p = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5474t = ConvertUtils.m10356a(50.0f);
        this.f5469o.m13209c(R$drawable.fq_ic_title_back_white);
        this.f5469o.m13201e(R$drawable.fq_ic_my_live_car_help_white);
        m17282i0();
        ((NobilityPrivilegePresenter) this.f4602d).m3667a(this.f4604f);
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17281j0() {
        ((NobilityPrivilegePresenter) this.f4602d).m3667a(this.f4604f);
    }

    /* renamed from: k */
    public final String m17280k(int i) {
        String str = getResources().getStringArray(R$array.fq_nobility_h5_url)[i];
        return AppUtils.getUploadUrl() + "html/" + str + "?" + System.currentTimeMillis();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                m18394i(nobilityOpenEvent.toastTips);
            }
            ((NobilityPrivilegePresenter) this.f4602d).m3667a(this.f4604f);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityPrivilegeView
    /* renamed from: b */
    public void mo3084b(MyNobilityEntity myNobilityEntity) {
        this.f5473s = NumberUtils.string2int(myNobilityEntity.nobilityType);
        this.f5471q.m14498a(myNobilityEntity);
        this.f5472r.setNewData(m17283h0());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityPrivilegeView
    /* renamed from: c */
    public void mo3083c(boolean z) {
        UserInfoManager.getInstance().setEnterHide(z);
    }

    /* renamed from: f */
    public /* synthetic */ void m17286f(boolean z) {
        if (this.f5473s > 4) {
            ((NobilityPrivilegePresenter) this.f4602d).m3665a(z);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public NobilityPrivilegePresenter mo17085z() {
        return new NobilityPrivilegePresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final int m17292a(int[] iArr) {
        switch (this.f5473s) {
            case 1:
                return 5;
            case 2:
            case 3:
                return 6;
            case 4:
            case 5:
            case 6:
                return 8;
            case 7:
                return iArr.length;
            default:
                return 5;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityPrivilegeView
    /* renamed from: f */
    public void mo3081f(String str) {
        m18394i(str);
        this.f5471q.m14492d();
        UserInfoManager.getInstance().setEnterHide(this.f5471q.m14494c());
    }
}
