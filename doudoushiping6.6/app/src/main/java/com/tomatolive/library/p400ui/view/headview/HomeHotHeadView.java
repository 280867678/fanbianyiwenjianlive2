package com.tomatolive.library.p400ui.view.headview;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.IndexRankEntity;
import com.tomatolive.library.p400ui.adapter.MyRankBannerAdapter;
import com.tomatolive.library.p400ui.view.widget.RoundRelativeLayout;
import com.tomatolive.library.p400ui.view.widget.bgabanner.BGABanner;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* renamed from: com.tomatolive.library.ui.view.headview.HomeHotHeadView */
/* loaded from: classes5.dex */
public class HomeHotHeadView extends LinearLayout {
    private List<BannerEntity> bannerList;
    private BGABanner bannerTop;
    private BGABanner bannerView;
    private ImageView ivDefaultCover;
    private ImageView ivSkinBannerFrame;
    private Context mContext;
    private RoundRelativeLayout rlBannerViewBg;

    public HomeHotHeadView(Context context) {
        this(context, null);
    }

    public HomeHotHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeHotHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    private void initView(Context context) {
        inflate(getContext(), C14375R.C14379layout.fq_layout_head_view_home_hot, this);
        this.mContext = context;
        this.rlBannerViewBg = (RoundRelativeLayout) findViewById(C14375R.C14378id.rl_banner_view_bg);
        this.bannerView = (BGABanner) findViewById(C14375R.C14378id.banner);
        this.bannerTop = (BGABanner) findViewById(C14375R.C14378id.banner_top);
        this.ivDefaultCover = (ImageView) findViewById(C14375R.C14378id.iv_default_cover);
        this.ivSkinBannerFrame = (ImageView) findViewById(C14375R.C14378id.iv_skin_banner_frame);
        initNewYearSkinView();
    }

    public void initBannerImages(List<BannerEntity> list) {
        boolean z = false;
        if (list == null || list.isEmpty()) {
            this.bannerView.setVisibility(4);
            this.ivDefaultCover.setVisibility(0);
            GlideUtils.loadRoundCornersImage(this.mContext, this.ivDefaultCover, C14375R.C14377drawable.fq_shape_default_banner_cover_bg, 6, RoundedCornersTransformation.CornerType.ALL);
            return;
        }
        this.bannerView.setVisibility(0);
        this.ivDefaultCover.setVisibility(4);
        this.bannerList = AppUtils.getImgBannerItem(list);
        List<BannerEntity> list2 = this.bannerList;
        if (list2 != null && list2.size() != 0) {
            this.bannerView.setAdapter(new BGABanner.Adapter() { // from class: com.tomatolive.library.ui.view.headview.-$$Lambda$HomeHotHeadView$rPnuDmj3VSILNXokFH0KFNcOgl8
                @Override // com.tomatolive.library.p400ui.view.widget.bgabanner.BGABanner.Adapter
                public final void fillBannerItem(BGABanner bGABanner, View view, Object obj, int i) {
                    HomeHotHeadView.this.lambda$initBannerImages$0$HomeHotHeadView(bGABanner, (ImageView) view, (BannerEntity) obj, i);
                }
            });
            BGABanner bGABanner = this.bannerView;
            if (this.bannerList.size() > 1) {
                z = true;
            }
            bGABanner.setAutoPlayAble(z);
            this.bannerView.setData(this.bannerList, null);
            this.bannerView.setDelegate(new BGABanner.Delegate() { // from class: com.tomatolive.library.ui.view.headview.-$$Lambda$HomeHotHeadView$K-1jWfLpoD3Y2qUozM0ibgHooqQ
                @Override // com.tomatolive.library.p400ui.view.widget.bgabanner.BGABanner.Delegate
                public final void onBannerItemClick(BGABanner bGABanner2, View view, Object obj, int i) {
                    HomeHotHeadView.this.lambda$initBannerImages$1$HomeHotHeadView(bGABanner2, (ImageView) view, (BannerEntity) obj, i);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initBannerImages$0$HomeHotHeadView(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        GlideUtils.loadAdBannerImageForRoundView(this.mContext, imageView, bannerEntity.img, C14375R.C14377drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ void lambda$initBannerImages$1$HomeHotHeadView(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
    }

    public void initTopList(List<IndexRankEntity> list) {
        final ArrayList arrayList = new ArrayList();
        AbstractC18590z.m15369a(list).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.headview.-$$Lambda$HomeHotHeadView$-b0JFMfPqY8FW1uWFwptUk4JCFc
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return HomeHotHeadView.this.lambda$initTopList$2$HomeHotHeadView(arrayList, (List) obj);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.ui.view.headview.-$$Lambda$HomeHotHeadView$-ooJaU5wRbRALNDjNG3IsK4SWBs
            @Override // io.reactivex.p468c.AbstractC17773g
            public final void accept(Object obj) {
                HomeHotHeadView.this.lambda$initTopList$3$HomeHotHeadView(arrayList, (List) obj);
            }
        });
    }

    public /* synthetic */ List lambda$initTopList$2$HomeHotHeadView(List list, List list2) throws Exception {
        int size = list2.size();
        for (int i = 0; i < size; i += 2) {
            list.add("index:" + i);
        }
        return dealAvatarList(list2);
    }

    public /* synthetic */ void lambda$initTopList$3$HomeHotHeadView(List list, List list2) throws Exception {
        BGABanner bGABanner = this.bannerTop;
        boolean z = true;
        if (list.size() <= 1) {
            z = false;
        }
        bGABanner.setAutoPlayAble(z);
        this.bannerTop.setData(C14375R.C14379layout.fq_layout_head_view_rank_enter, list, (List<String>) null);
        this.bannerTop.setAdapter(new MyRankBannerAdapter(list2, getContext()));
    }

    private List<IndexRankEntity> dealAvatarList(List<IndexRankEntity> list) {
        for (IndexRankEntity indexRankEntity : list) {
            if (TextUtils.equals(indexRankEntity.getType(), ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                List<String> avatars = indexRankEntity.getAvatars();
                if (avatars.size() > 5) {
                    avatars = avatars.subList(0, 4);
                }
                Collections.reverse(avatars);
                indexRankEntity.setAvatars(avatars);
            } else {
                List<String> avatars2 = indexRankEntity.getAvatars();
                if (avatars2.size() > 3) {
                    avatars2 = avatars2.subList(0, 2);
                }
                Collections.reverse(avatars2);
                indexRankEntity.setAvatars(avatars2);
            }
        }
        return list;
    }

    private void initNewYearSkinView() {
        boolean isEnableNewYearSkin = AppUtils.isEnableNewYearSkin();
        if (isEnableNewYearSkin) {
            this.rlBannerViewBg.setRadius(this.mContext.getResources().getDimension(C14375R.dimen.fq_dialog_bg_round_corners));
            this.ivSkinBannerFrame.setVisibility(0);
        } else {
            this.rlBannerViewBg.setRadius(this.mContext.getResources().getDimension(C14375R.dimen.fq_live_item_round_corners));
            this.ivSkinBannerFrame.setVisibility(8);
        }
        this.bannerTop.setBackgroundColor(ContextCompat.getColor(this.mContext, isEnableNewYearSkin ? C14375R.color.fq_year_skin_primary : C14375R.color.fq_week_star_gift_tab_normal));
        this.bannerTop.setPointDrawable(isEnableNewYearSkin ? C14375R.C14377drawable.fq_shape_banner_indicator_home_top_selector_year_skin : C14375R.C14377drawable.fq_shape_banner_indicator_home_top_selector);
    }
}
