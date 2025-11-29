package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.ui.adapter.MyRankBannerAdapter;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomeHotHeadView extends LinearLayout {
    private List<BannerEntity> bannerList;
    private BGABanner bannerTop;
    private BGABanner bannerView;
    private ImageView ivDefaultCover;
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
        LinearLayout.inflate(getContext(), R.layout.fq_layout_head_view_home_hot, this);
        this.mContext = context;
        this.rlBannerViewBg = (RoundRelativeLayout) findViewById(R.id.rl_banner_view_bg);
        this.bannerView = (BGABanner) findViewById(R.id.banner);
        this.bannerTop = (BGABanner) findViewById(R.id.banner_top);
        this.ivDefaultCover = (ImageView) findViewById(R.id.iv_default_cover);
    }

    public void initBannerImages(List<BannerEntity> list) {
        boolean z = false;
        if (list != null) {
            if (!list.isEmpty()) {
                this.bannerView.setVisibility(0);
                this.ivDefaultCover.setVisibility(4);
                this.bannerList = AppUtils.getImgBannerItem(list);
                list = this.bannerList;
                if (list != null) {
                    if (list.size() != null) {
                        this.bannerView.setAdapter(new -$$Lambda$HomeHotHeadView$nh5KongnKafyahBQl-Q37vxUvzQ());
                        list = this.bannerView;
                        if (this.bannerList.size() > 1) {
                            z = true;
                        }
                        list.setAutoPlayAble(z);
                        this.bannerView.setData(this.bannerList, null);
                        this.bannerView.setDelegate(new -$$Lambda$HomeHotHeadView$0EQNBwxLskHrJfu0IfNOWq_7W00());
                    }
                }
                return;
            }
        }
        this.bannerView.setVisibility(4);
        this.ivDefaultCover.setVisibility(0);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDefaultCover, R.drawable.fq_shape_default_banner_cover_bg, 6, CornerType.ALL);
    }

    public /* synthetic */ void lambda$initBannerImages$0$HomeHotHeadView(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        GlideUtils.loadImageForAllFormat(this.mContext, imageView, bannerEntity.img, R.drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ void lambda$initBannerImages$1$HomeHotHeadView(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
    }

    public void initTopList(List<IndexRankEntity> list) {
        List arrayList = new ArrayList();
        Observable.just(list).map(new -$$Lambda$HomeHotHeadView$DaE5-jOxvmos_Zl-VHR2a9v-JZE(this, arrayList)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new -$$Lambda$HomeHotHeadView$A1FecNs0-FTGKbD273i1EMGc3uY(this, arrayList));
    }

    public /* synthetic */ List lambda$initTopList$2$HomeHotHeadView(List list, List list2) throws Exception {
        int size = list2.size();
        for (int i = 0; i < size; i += 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("index:");
            stringBuilder.append(i);
            list.add(stringBuilder.toString());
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
        this.bannerTop.setData(R.layout.fq_layout_head_view_rank_enter, list, null);
        this.bannerTop.setAdapter(new MyRankBannerAdapter(list2, getContext()));
    }

    private List<IndexRankEntity> dealAvatarList(List<IndexRankEntity> list) {
        for (IndexRankEntity indexRankEntity : list) {
            List avatars;
            if (TextUtils.equals(indexRankEntity.getType(), ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                avatars = indexRankEntity.getAvatars();
                if (avatars.size() > 5) {
                    avatars = avatars.subList(0, 4);
                }
                Collections.reverse(avatars);
                indexRankEntity.setAvatars(avatars);
            } else {
                avatars = indexRankEntity.getAvatars();
                if (avatars.size() > 3) {
                    avatars = avatars.subList(0, 2);
                }
                Collections.reverse(avatars);
                indexRankEntity.setAvatars(avatars);
            }
        }
        return list;
    }
}
