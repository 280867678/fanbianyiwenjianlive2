package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.ui.view.widget.DrawableTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.WearCenterActivity */
/* loaded from: classes2.dex */
public class WearCenterActivity extends BaseActivity {

    /* renamed from: n */
    public int f5439n = 0;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.WearCenterActivity$a */
    /* loaded from: classes2.dex */
    public class C2170a extends CommonNavigatorAdapter {

        /* renamed from: b */
        public final /* synthetic */ List f5440b;

        /* renamed from: c */
        public final /* synthetic */ List f5441c;

        /* renamed from: d */
        public final /* synthetic */ ViewPager f5442d;

        public C2170a(List list, List list2, ViewPager viewPager) {
            this.f5440b = list;
            this.f5441c = list2;
            this.f5442d = viewPager;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            List list = this.f5440b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, final int i) {
            DrawableTransitionPagerTitleView drawableTransitionPagerTitleView = new DrawableTransitionPagerTitleView(context);
            drawableTransitionPagerTitleView.setText(((LabelEntity) this.f5441c.get(i)).name);
            drawableTransitionPagerTitleView.setTextSize(2, 14.0f);
            drawableTransitionPagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            drawableTransitionPagerTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.image_color_white));
            final ViewPager viewPager = this.f5442d;
            drawableTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.u2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i, false);
                }
            });
            return drawableTransitionPagerTitleView;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(WearCenterActivity.this.f4601c, R$color.fq_color_transparent)));
            linePagerIndicator.setMode(1);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_wear_center;
    }

    /* renamed from: h0 */
    public final List<BaseFragment> m17333h0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WearCenterSpeakMedalFragment.newInstance());
        return arrayList;
    }

    /* renamed from: i0 */
    public final List<LabelEntity> m17332i0() {
        ArrayList arrayList = new ArrayList();
        for (String str : getResources().getStringArray(R$array.fq_achieve_wear_center_menu)) {
            arrayList.add(new LabelEntity(str));
        }
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_achieve_wear_center);
        m17335a(this.f4601c, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), m17333h0(), m17332i0(), this.f5439n);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }

    /* renamed from: a */
    public final void m17335a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new C2170a(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        C5903c.m2079a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i, false);
    }
}
