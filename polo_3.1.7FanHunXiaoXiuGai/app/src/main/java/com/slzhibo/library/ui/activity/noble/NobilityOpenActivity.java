package com.slzhibo.library.ui.activity.noble;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.NobilityOpenFragment;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.ui.presenter.NobilityOpenPresenter;
import p067e.slzhibo.library.ui.view.iview.INobilityOpenView;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobilityOpenActivity */
/* loaded from: classes2.dex */
public class NobilityOpenActivity extends BaseActivity<NobilityOpenPresenter> implements INobilityOpenView {

    /* renamed from: n */
    public MagicIndicator f5444n;

    /* renamed from: o */
    public ViewPager f5445o;

    /* renamed from: p */
    public CommonNavigator f5446p;

    /* renamed from: s */
    public CommonNavigatorAdapter f5449s;

    /* renamed from: t */
    public HomeMenuTagAdapter f5450t;

    /* renamed from: q */
    public List<BaseFragment> f5447q = new ArrayList();

    /* renamed from: r */
    public List<LabelEntity> f5448r = new ArrayList();

    /* renamed from: u */
    public AnchorEntity f5451u = null;

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityOpenActivity$a */
    /* loaded from: classes2.dex */
    public class C2171a extends CommonNavigatorAdapter {
        public C2171a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            if (NobilityOpenActivity.this.f5447q == null) {
                return 0;
            }
            return NobilityOpenActivity.this.f5447q.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText(((LabelEntity) NobilityOpenActivity.this.f5448r.get(i)).name);
            simplePagerTitleView.setTextSize(14.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_nobility_tab_normal));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, NobilityOpenActivity.this.f5447q.size() == 1 ? R$color.fq_nobility_tab_normal : R$color.fq_nobility_tab_selected));
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NobilityOpenActivity.C2171a.this.m17321a(i, view);
                }
            });
            return simplePagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m17321a(int i, View view) {
            NobilityOpenActivity.this.f5445o.setCurrentItem(i, false);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(NobilityOpenActivity.this.f4601c, R$color.fq_nobility_tab_selected)));
            linePagerIndicator.setLineHeight(ConvertUtils.m10356a(2.0f));
            linePagerIndicator.setLineWidth(ConvertUtils.m10356a(30.0f));
            linePagerIndicator.setRoundRadius(ConvertUtils.m10356a(3.0f));
            linePagerIndicator.setMode(2);
            if (NobilityOpenActivity.this.f5447q.size() <= 1) {
                i = 4;
            }
            linePagerIndicator.setVisibility(i);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_open;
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
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.d.b
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                NobilityOpenActivity.this.m17323i0();
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenView
    /* renamed from: O */
    public void mo3087O() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17324h0() {
        this.f5450t = new HomeMenuTagAdapter(this.f5447q, this.f5448r, getSupportFragmentManager());
        this.f5446p = new CommonNavigator(this.f4601c);
        this.f5446p.setAdjustMode(true);
        this.f5449s = new C2171a();
        this.f5446p.setAdapter(this.f5449s);
        this.f5444n.setNavigator(this.f5446p);
        C5903c.m2079a(this.f5444n, this.f5445o);
        this.f5445o.setAdapter(this.f5450t);
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17323i0() {
        ((NobilityOpenPresenter) this.f4602d).m3695a(this.f4604f);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5451u = (AnchorEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        m18415a(R$drawable.fq_ic_title_back_white, getString(R$string.fq_nobility));
        this.f5444n = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.f5445o = (ViewPager) findViewById(R$id.view_pager);
        m17324h0();
        ((NobilityOpenPresenter) this.f4602d).m3695a(this.f4604f);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenView
    /* renamed from: j */
    public void mo3086j(List<NobilityEntity> list) {
        try {
            m17326c(list);
            m17322j0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: j0 */
    public final void m17322j0() {
        this.f5449s.m2070b();
        this.f5450t.notifyDataSetChanged();
        this.f5445o.setOffscreenPageLimit(this.f5447q.size());
        this.f5445o.setCurrentItem(0, false);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof NobilityOpenEvent) && ((NobilityOpenEvent) baseEvent).isOpenSuccess) {
            finish();
        }
    }

    /* renamed from: a */
    public final void m17330a(BaseFragment baseFragment, String str) {
        if (this.f5447q == null) {
            this.f5447q = new ArrayList();
        }
        if (this.f5448r == null) {
            this.f5448r = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f5447q.add(baseFragment);
            this.f5448r.add(new LabelEntity(str));
        }
    }

    /* renamed from: c */
    public final void m17326c(List<NobilityEntity> list) {
        List<BaseFragment> list2 = this.f5447q;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.f5448r;
        if (list3 != null) {
            list3.clear();
        }
        for (NobilityEntity nobilityEntity : list) {
            AnchorEntity anchorEntity = this.f5451u;
            if (anchorEntity != null) {
                nobilityEntity.anchorInfoItem = anchorEntity;
            }
            m17330a(NobilityOpenFragment.m16755a(nobilityEntity), nobilityEntity.name);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public NobilityOpenPresenter mo17085z() {
        return new NobilityOpenPresenter(this.f4601c, this);
    }
}
