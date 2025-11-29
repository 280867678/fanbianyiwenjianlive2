package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.RankingTabFragment;
import com.slzhibo.library.ui.fragment.RankingWeekStarFragment;
import com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* renamed from: com.slzhibo.library.ui.activity.home.RankingNewActivity */
/* loaded from: classes2.dex */
public class RankingNewActivity extends BaseActivity {

    /* renamed from: n */
    public ImageView f4729n;

    /* renamed from: o */
    public int f4730o = 0;

    /* renamed from: p */
    public ArrayList<String> f4731p = null;

    /* renamed from: com.slzhibo.library.ui.activity.home.RankingNewActivity$a */
    /* loaded from: classes2.dex */
    public class C1993a extends CommonNavigatorAdapter {

        /* renamed from: b */
        public final /* synthetic */ List f4732b;

        /* renamed from: c */
        public final /* synthetic */ List f4733c;

        /* renamed from: d */
        public final /* synthetic */ ViewPager f4734d;

        public C1993a(List list, List list2, ViewPager viewPager) {
            this.f4732b = list;
            this.f4733c = list2;
            this.f4734d = viewPager;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            List list = this.f4732b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(((LabelEntity) this.f4733c.get(i)).name);
            scaleTransitionPagerTitleView.setTextSize(20.0f);
            scaleTransitionPagerTitleView.setNormalColor(RankingNewActivity.this.m18288j0());
            scaleTransitionPagerTitleView.setSelectedColor(RankingNewActivity.this.m18287k(this.f4732b.size()));
            final ViewPager viewPager = this.f4734d;
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i, false);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(RankingNewActivity.this.f4601c, R$color.fq_color_transparent)));
            linePagerIndicator.setLineHeight(ConvertUtils.m10356a(0.0f));
            linePagerIndicator.setLineWidth(ConvertUtils.m10356a(30.0f));
            linePagerIndicator.setRoundRadius(ConvertUtils.m10356a(3.0f));
            linePagerIndicator.setMode(2);
            if (this.f4732b.size() <= 1) {
                i = 4;
            }
            linePagerIndicator.setVisibility(i);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_ranking_new;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        super.mo17295C();
        this.f4603e.statusBarDarkFont(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4729n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingNewActivity.this.m18294a(view);
            }
        });
    }

    /* renamed from: h0 */
    public final List<BaseFragment> m18290h0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RankingTabFragment.m16721a(4));
        arrayList.add(RankingTabFragment.m16721a(5));
        ArrayList<String> arrayList2 = this.f4731p;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            String next = it.next();
            char c = 65535;
            if (next.hashCode() == -622460826 && next.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c = 0;
            }
            if (c == 0) {
                arrayList.add(RankingWeekStarFragment.newInstance());
            }
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public final List<LabelEntity> m18289i0() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R$array.fq_home_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        ArrayList<String> arrayList2 = this.f4731p;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            String next = it.next();
            char c = 65535;
            if (next.hashCode() == -622460826 && next.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c = 0;
            }
            if (c == 0) {
                arrayList.add(new LabelEntity(stringArray[2]));
            }
        }
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(R$string.fq_home_top);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(false);
        this.f4730o = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        this.f4731p = getIntent().getStringArrayListExtra(ConstantUtils.RESULT_ITEM);
        this.f4729n = (ImageView) findViewById(R$id.ctv_back);
        m18295a(this.f4601c, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), m18290h0(), m18289i0(), this.f4730o);
    }

    /* renamed from: j0 */
    public final int m18288j0() {
        return ContextCompat.getColor(this.f4601c, R$color.fq_tab_menu_text_color);
    }

    /* renamed from: k */
    public final int m18287k(int i) {
        return ContextCompat.getColor(this.f4601c, i == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }

    /* renamed from: a */
    public /* synthetic */ void m18294a(View view) {
        onBackPressed();
    }

    /* renamed from: a */
    public final void m18295a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new C1993a(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        C5903c.m2079a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }
}
