package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.ui.fragment.RankingWeekStarAnchorFragment;
import com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.ui.view.divider.RVDividerWeekStarReward;
import com.slzhibo.library.ui.view.widget.WrapContentHeightViewPager;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter */
/* loaded from: classes2.dex */
public class WeekStarRankingAdapter extends BaseMultiItemQuickAdapter<WeekStarRankingEntity, BaseViewHolder> {

    /* renamed from: a */
    public FragmentManager f5711a;

    /* renamed from: b */
    public RVDividerHorizontalLinear f5712b;

    /* renamed from: c */
    public RVDividerWeekStarReward f5713c;

    /* renamed from: d */
    public RVDividerWeekStarReward f5714d;

    /* renamed from: g */
    public CommonNavigator f5717g;

    /* renamed from: h */
    public CommonNavigatorAdapter f5718h;

    /* renamed from: i */
    public GiftTagAdapter f5719i;

    /* renamed from: k */
    public AbstractC2255c f5721k;

    /* renamed from: e */
    public List<BaseFragment> f5715e = new ArrayList();

    /* renamed from: f */
    public List<GiftDownloadItemEntity> f5716f = new ArrayList();

    /* renamed from: j */
    public int f5720j = 0;

    /* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter$a */
    /* loaded from: classes2.dex */
    public class C2251a extends CommonNavigatorAdapter {

        /* renamed from: b */
        public final /* synthetic */ WrapContentHeightViewPager f5722b;

        /* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter$a$a */
        /* loaded from: classes2.dex */
        public class C2252a implements CommonPagerTitleView.AbstractC2912b {

            /* renamed from: a */
            public final /* synthetic */ TextView f5724a;

            /* renamed from: b */
            public final /* synthetic */ View f5725b;

            public C2252a(TextView textView, View view) {
                this.f5724a = textView;
                this.f5725b = view;
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: a */
            public void mo13821a(int i, int i2) {
                this.f5724a.setTextColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_text_black));
                this.f5725b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_week_star_gift_tab_normal));
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: a */
            public void mo13820a(int i, int i2, float f, boolean z) {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: b */
            public void mo13819b(int i, int i2) {
                this.f5724a.setTextColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_tab_menu_text_select_color));
                this.f5725b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_week_star_gift_tab_selected));
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: b */
            public void mo13818b(int i, int i2, float f, boolean z) {
            }
        }

        /* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter$a$b */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2253b implements View.OnClickListener {

            /* renamed from: b */
            public final /* synthetic */ int f5727b;

            public View$OnClickListenerC2253b(int i) {
                this.f5727b = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WeekStarRankingAdapter.this.f5720j = this.f5727b;
                C2251a.this.f5722b.setCurrentItem(this.f5727b, false);
            }
        }

        public C2251a(WrapContentHeightViewPager wrapContentHeightViewPager) {
            this.f5722b = wrapContentHeightViewPager;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            if (WeekStarRankingAdapter.this.f5715e == null) {
                return 0;
            }
            return WeekStarRankingAdapter.this.f5715e.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            return null;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, int i) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) WeekStarRankingAdapter.this.f5716f.get(i);
            if (giftDownloadItemEntity == null) {
                return null;
            }
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R$layout.fq_layout_gift_tab_label_view, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R$id.tv_gift_name);
            textView.setText(C5970b0.m1622a(giftDownloadItemEntity.name, 3));
            GlideUtils.loadImage(WeekStarRankingAdapter.this.mContext, (ImageView) inflate.findViewById(R$id.iv_gift_img), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnPagerTitleChangeListener(new C2252a(textView, inflate));
            commonPagerTitleView.setOnClickListener(new View$OnClickListenerC2253b(i));
            return commonPagerTitleView;
        }
    }

    /* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter$b */
    /* loaded from: classes2.dex */
    public class C2254b implements ViewPager.OnPageChangeListener {

        /* renamed from: b */
        public final /* synthetic */ MagicIndicator f5729b;

        /* renamed from: c */
        public final /* synthetic */ WrapContentHeightViewPager f5730c;

        public C2254b(MagicIndicator magicIndicator, WrapContentHeightViewPager wrapContentHeightViewPager) {
            this.f5729b = magicIndicator;
            this.f5730c = wrapContentHeightViewPager;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.f5729b.m13847a(i);
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            this.f5729b.m13846a(i, f, i2);
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            WeekStarRankingAdapter.this.f5720j = i;
            this.f5729b.m13845b(i);
            this.f5730c.m14241a(i);
        }
    }

    /* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2255c {
        /* renamed from: a */
        void mo16688a();

        void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i);
    }

    public WeekStarRankingAdapter(FragmentManager fragmentManager, List<WeekStarRankingEntity> list) {
        super(list);
        this.f5711a = fragmentManager;
        m16877a();
    }

    public void setListener(AbstractC2255c cVar) {
        this.f5721k = cVar;
    }

    /* renamed from: b */
    public String m16868b() {
        List<GiftDownloadItemEntity> list = this.f5716f;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f5716f.get(this.f5720j).markId;
    }

    /* renamed from: a */
    public final void m16877a() {
        addItemType(1, R$layout.fq_layout_week_star_shine);
        addItemType(2, R$layout.fq_layout_week_star_contest);
        addItemType(3, R$layout.fq_layout_week_star_reward);
        addItemType(4, R$layout.fq_layout_week_star_reward);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, WeekStarRankingEntity weekStarRankingEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                List<GiftDownloadItemEntity> list = weekStarRankingEntity.giftLabelList;
                if (list != null) {
                    MagicIndicator magicIndicator = (MagicIndicator) baseViewHolder.getView(R$id.magic_indicator_contest);
                    WrapContentHeightViewPager wrapContentHeightViewPager = (WrapContentHeightViewPager) baseViewHolder.getView(R$id.view_pager_contest);
                    if (this.f5718h == null || this.f5719i == null) {
                        m16872a(magicIndicator, wrapContentHeightViewPager);
                    }
                    m16869a(list, wrapContentHeightViewPager);
                    this.f5718h.m2070b();
                    this.f5719i.notifyDataSetChanged();
                    wrapContentHeightViewPager.setOffscreenPageLimit(this.f5715e.size());
                    wrapContentHeightViewPager.setCurrentItem(this.f5720j, false);
                    baseViewHolder.getView(R$id.tv_week_star_rule_tip).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.b.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WeekStarRankingAdapter.this.m16876a(view);
                        }
                    });
                }
            } else if (itemViewType == 3) {
                baseViewHolder.setText(R$id.tv_reward_title, R$string.fq_week_star_anchor_reward);
                if (weekStarRankingEntity.anchorRewardList != null) {
                    if (this.f5714d == null) {
                        this.f5714d = new RVDividerWeekStarReward(this.mContext, R$color.fq_colorWhite);
                    }
                    RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recycler_view_reward);
                    WeekStarRewardAdapter weekStarRewardAdapter = new WeekStarRewardAdapter(R$layout.fq_item_list_week_star_reward);
                    recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
                    recyclerView.setHasFixedSize(true);
                    if (recyclerView.getItemDecorationCount() > 0) {
                        recyclerView.removeItemDecoration(this.f5714d);
                    }
                    recyclerView.addItemDecoration(this.f5714d);
                    recyclerView.setAdapter(weekStarRewardAdapter);
                    weekStarRewardAdapter.bindToRecyclerView(recyclerView);
                    weekStarRewardAdapter.setNewData(weekStarRankingEntity.anchorRewardList);
                }
            } else if (itemViewType == 4) {
                baseViewHolder.setText(R$id.tv_reward_title, R$string.fq_week_star_user_reward);
                if (weekStarRankingEntity.userRewardList != null) {
                    if (this.f5713c == null) {
                        this.f5713c = new RVDividerWeekStarReward(this.mContext, R$color.fq_colorWhite);
                    }
                    RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(R$id.recycler_view_reward);
                    WeekStarRewardAdapter weekStarRewardAdapter2 = new WeekStarRewardAdapter(R$layout.fq_item_list_week_star_reward);
                    recyclerView2.setLayoutManager(new GridLayoutManager(this.mContext, 2));
                    recyclerView2.setHasFixedSize(true);
                    if (recyclerView2.getItemDecorationCount() > 0) {
                        recyclerView2.removeItemDecoration(this.f5713c);
                    }
                    recyclerView2.addItemDecoration(this.f5713c);
                    recyclerView2.setAdapter(weekStarRewardAdapter2);
                    weekStarRewardAdapter2.bindToRecyclerView(recyclerView2);
                    weekStarRewardAdapter2.setNewData(weekStarRankingEntity.userRewardList);
                }
            }
        } else if (weekStarRankingEntity.shineList != null) {
            if (this.f5712b == null) {
                this.f5712b = new RVDividerHorizontalLinear(this.mContext, R$color.fq_color_transparent, 10.0f);
            }
            RecyclerView recyclerView3 = (RecyclerView) baseViewHolder.getView(R$id.recycler_view_shine);
            WeekStarShineAdapter weekStarShineAdapter = new WeekStarShineAdapter(R$layout.fq_item_list_week_star_shine);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            if (recyclerView3.getItemDecorationCount() > 0) {
                recyclerView3.removeItemDecoration(this.f5712b);
            }
            recyclerView3.addItemDecoration(this.f5712b);
            recyclerView3.setAdapter(weekStarShineAdapter);
            recyclerView3.setLayoutManager(linearLayoutManager);
            weekStarShineAdapter.bindToRecyclerView(recyclerView3);
            weekStarShineAdapter.setNewData(weekStarRankingEntity.shineList);
            weekStarShineAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.b.g
                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    WeekStarRankingAdapter.this.m16871a(baseQuickAdapter, view, i);
                }
            });
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16871a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AbstractC2255c cVar = this.f5721k;
        if (cVar != null) {
            cVar.onItemClick(baseQuickAdapter, view, i);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16876a(View view) {
        AbstractC2255c cVar = this.f5721k;
        if (cVar != null) {
            cVar.mo16688a();
        }
    }

    /* renamed from: a */
    public final void m16872a(MagicIndicator magicIndicator, WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.f5719i = new GiftTagAdapter(this.f5715e, this.f5716f, this.f5711a);
        this.f5717g = new CommonNavigator(this.mContext);
        this.f5718h = new C2251a(wrapContentHeightViewPager);
        this.f5717g.setAdapter(this.f5718h);
        magicIndicator.setNavigator(this.f5717g);
        wrapContentHeightViewPager.addOnPageChangeListener(new C2254b(magicIndicator, wrapContentHeightViewPager));
        wrapContentHeightViewPager.setAdapter(this.f5719i);
        wrapContentHeightViewPager.m14241a(0);
    }

    /* renamed from: a */
    public final void m16869a(List<GiftDownloadItemEntity> list, WrapContentHeightViewPager wrapContentHeightViewPager) {
        List<BaseFragment> list2 = this.f5715e;
        if (list2 != null) {
            list2.clear();
        }
        List<GiftDownloadItemEntity> list3 = this.f5716f;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                GiftDownloadItemEntity giftDownloadItemEntity = list.get(i);
                m16875a(RankingWeekStarAnchorFragment.m16707a(giftDownloadItemEntity.markId, false, i, wrapContentHeightViewPager), giftDownloadItemEntity.name, giftDownloadItemEntity.imgurl, giftDownloadItemEntity.markId);
            }
        }
    }

    /* renamed from: a */
    public final void m16875a(BaseFragment baseFragment, String str, String str2, String str3) {
        if (this.f5715e == null) {
            this.f5715e = new ArrayList();
        }
        if (this.f5716f == null) {
            this.f5716f = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f5715e.add(baseFragment);
            GiftItemEntity giftItemEntity = new GiftItemEntity();
            giftItemEntity.name = str;
            giftItemEntity.imgurl = str2;
            giftItemEntity.markId = str3;
            this.f5716f.add(giftItemEntity);
        }
    }
}
