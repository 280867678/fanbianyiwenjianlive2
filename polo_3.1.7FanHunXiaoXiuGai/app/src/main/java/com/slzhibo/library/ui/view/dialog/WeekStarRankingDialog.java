package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.ui.adapter.GiftTagAdapter;
import com.slzhibo.library.ui.fragment.RankingWeekStarLiveFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.p325d.OnUserCardCallback;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5903c;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p067e.slzhibo.library.utils.C5970b0;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog */
/* loaded from: classes2.dex */
public class WeekStarRankingDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public MagicIndicator f7570f;

    /* renamed from: g */
    public ViewPager f7571g;

    /* renamed from: j */
    public CommonNavigator f7574j;

    /* renamed from: k */
    public CommonNavigatorAdapter f7575k;

    /* renamed from: l */
    public GiftTagAdapter f7576l;

    /* renamed from: m */
    public AnchorEntity f7577m;

    /* renamed from: h */
    public List<BaseFragment> f7572h = new ArrayList();

    /* renamed from: i */
    public List<GiftDownloadItemEntity> f7573i = new ArrayList();

    /* renamed from: n */
    public OnUserCardCallback f7578n = null;

    /* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog$a */
    /* loaded from: classes2.dex */
    public class C2744a implements Observer<List<GiftDownloadItemEntity>> {
        public C2744a() {
        }

        /* renamed from: a */
        public void onNext(List<GiftDownloadItemEntity> list) {
            WeekStarRankingDialog.this.initFragmentLabelList(list);
            WeekStarRankingDialog.this.notifyDataSetChangedViewPager();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog$b */
    /* loaded from: classes2.dex */
    public class C2745b implements Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>> {
        public C2745b() {
        }

        /* renamed from: a */
        public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            return Observable.m503a(AppUtils.formatWeekStarGiftList(WeekStarRankingDialog.this.mContext, list));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog$c */
    /* loaded from: classes2.dex */
    public class C2746c extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public C2746c(WeekStarRankingDialog weekStarRankingDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog$d */
    /* loaded from: classes2.dex */
    public class C2747d extends CommonNavigatorAdapter {

        /* renamed from: b */
        public final /* synthetic */ ViewPager f7581b;

        /* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog$d$a */
        /* loaded from: classes2.dex */
        public class C2748a implements CommonPagerTitleView.AbstractC2912b {

            /* renamed from: a */
            public final /* synthetic */ TextView f7583a;

            /* renamed from: b */
            public final /* synthetic */ View f7584b;

            public C2748a(TextView textView, View view) {
                this.f7583a = textView;
                this.f7584b = view;
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: a */
            public void mo13821a(int i, int i2) {
                this.f7583a.setTextColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_text_black));
                this.f7584b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_week_star_gift_tab_normal));
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: a */
            public void mo13820a(int i, int i2, float f, boolean z) {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: b */
            public void mo13819b(int i, int i2) {
                this.f7583a.setTextColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_tab_menu_text_select_color));
                this.f7584b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_week_star_gift_tab_selected));
            }

            @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC2912b
            /* renamed from: b */
            public void mo13818b(int i, int i2, float f, boolean z) {
            }
        }

        /* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog$d$b */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2749b implements View.OnClickListener {

            /* renamed from: b */
            public final /* synthetic */ int f7586b;

            public View$OnClickListenerC2749b(int i) {
                this.f7586b = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2747d.this.f7581b.setCurrentItem(this.f7586b);
            }
        }

        public C2747d(ViewPager viewPager) {
            this.f7581b = viewPager;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo2074a() {
            if (WeekStarRankingDialog.this.f7572h == null) {
                return 0;
            }
            return WeekStarRankingDialog.this.f7572h.size();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo2073a(Context context) {
            return null;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo2072a(Context context, int i) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) WeekStarRankingDialog.this.f7573i.get(i);
            if (giftDownloadItemEntity == null) {
                return null;
            }
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R$layout.fq_layout_gift_tab_label_view, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R$id.tv_gift_name);
            textView.setText(C5970b0.m1622a(giftDownloadItemEntity.name, 3));
            GlideUtils.loadImage(WeekStarRankingDialog.this.mContext, (ImageView) inflate.findViewById(R$id.iv_gift_img), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnPagerTitleChangeListener(new C2748a(textView, inflate));
            commonPagerTitleView.setOnClickListener(new View$OnClickListenerC2749b(i));
            return commonPagerTitleView;
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7577m = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.56d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_week_star_ranking;
    }

    public final void initFragmentLabelList(List<GiftDownloadItemEntity> list) {
        List<BaseFragment> list2 = this.f7572h;
        if (list2 != null) {
            list2.clear();
        }
        List<GiftDownloadItemEntity> list3 = this.f7573i;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                m14797a(RankingWeekStarLiveFragment.m16687a(this.f7577m, giftDownloadItemEntity.markId, this.f7578n), giftDownloadItemEntity.name, giftDownloadItemEntity.imgurl);
            }
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7570f = (MagicIndicator) view.findViewById(R$id.magic_indicator_rank);
        this.f7571g = (ViewPager) view.findViewById(R$id.view_pager_rank);
        m14793a(this.f7570f, this.f7571g);
        m14783r();
    }

    public final void notifyDataSetChangedViewPager() {
        this.f7575k.m2070b();
        this.f7576l.notifyDataSetChanged();
        this.f7571g.setOffscreenPageLimit(this.f7572h.size());
        this.f7571g.setCurrentItem(0, false);
    }

    /* renamed from: r */
    public final void m14783r() {
        ApiRetrofit.getInstance().getApiService().getStarGifListService(new RequestParams().getAppIdParams()).m484c(new C2746c(this)).m522a(new C2745b()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2744a());
    }

    /* renamed from: a */
    public static WeekStarRankingDialog m14796a(AnchorEntity anchorEntity, OnUserCardCallback mVar) {
        Bundle bundle = new Bundle();
        WeekStarRankingDialog weekStarRankingDialog = new WeekStarRankingDialog();
        weekStarRankingDialog.setArguments(bundle);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        weekStarRankingDialog.m14792a(mVar);
        return weekStarRankingDialog;
    }

    /* renamed from: a */
    public void m14792a(OnUserCardCallback mVar) {
        this.f7578n = mVar;
    }

    /* renamed from: a */
    public final void m14793a(MagicIndicator magicIndicator, ViewPager viewPager) {
        this.f7576l = new GiftTagAdapter(this.f7572h, this.f7573i, getChildFragmentManager());
        this.f7574j = new CommonNavigator(this.mContext);
        this.f7575k = new C2747d(viewPager);
        this.f7574j.setAdapter(this.f7575k);
        magicIndicator.setNavigator(this.f7574j);
        C5903c.m2079a(magicIndicator, viewPager);
        viewPager.setAdapter(this.f7576l);
    }

    /* renamed from: a */
    public final void m14797a(BaseFragment baseFragment, String str, String str2) {
        if (this.f7572h == null) {
            this.f7572h = new ArrayList();
        }
        if (this.f7573i == null) {
            this.f7573i = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f7572h.add(baseFragment);
            GiftItemEntity giftItemEntity = new GiftItemEntity();
            giftItemEntity.name = str;
            giftItemEntity.imgurl = str2;
            this.f7573i.add(giftItemEntity);
        }
    }
}
