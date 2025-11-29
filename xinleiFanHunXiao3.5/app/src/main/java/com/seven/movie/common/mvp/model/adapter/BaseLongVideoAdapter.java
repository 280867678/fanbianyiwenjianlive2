package com.seven.movie.common.mvp.model.adapter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.LongVideoListView;
import com.seven.movie.commonres.widget.RoundCornerImageView;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import org.simple.eventbus.EventBus;

/* loaded from: classes10.dex */
public class BaseLongVideoAdapter extends HLWBaseAdapter<VideoDataBean, HLWBaseViewHolder> {
    private Activity activity;
    private boolean isActivity;
    private boolean isFromUpInfo;
    private int playType;

    public BaseLongVideoAdapter(int i) {
        super(C4053R.C4060layout.item_long_video);
        this.playType = 7;
        this.playType = i;
    }

    public BaseLongVideoAdapter(boolean z, Activity activity, int i) {
        super(C4053R.C4060layout.item_long_video);
        this.playType = 7;
        this.isActivity = z;
        this.activity = activity;
        this.playType = i;
    }

    public BaseLongVideoAdapter(boolean z, Activity activity, boolean z2, int i) {
        this(z, activity, i);
        this.isFromUpInfo = z2;
        this.playType = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final VideoDataBean videoDataBean) {
        final LongVideoListView longVideoListView = (LongVideoListView) hLWBaseViewHolder.getView(C4053R.C4058id.lvlv);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) hLWBaseViewHolder.getView(C4053R.C4058id.rciv_like_ad);
        final PBootADs bootADs = videoDataBean.getBootADs();
        if (bootADs != null) {
            longVideoListView.setVisibility(8);
            roundCornerImageView.setVisibility(0);
            roundCornerImageView.setRadiusDp(8.0f);
            hLWBaseViewHolder.setImageUrl((ImageView) roundCornerImageView, bootADs.getThumbnailUrl());
            roundCornerImageView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    bootADs.currentPageIsVideo();
                    EventBus.getDefault().post(bootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                }
            });
            return;
        }
        longVideoListView.setVisibility(0);
        roundCornerImageView.setVisibility(8);
        longVideoListView.setData(videoDataBean, this.isFromUpInfo);
        longVideoListView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BaseLongVideoAdapter.this.isActivity) {
                    longVideoListView.openVideoPlayActivity(videoDataBean.getId(), BaseLongVideoAdapter.this.playType);
                } else {
                    longVideoListView.openVideoPlayFragment(videoDataBean.getId(), BaseLongVideoAdapter.this.playType);
                }
            }
        });
        longVideoListView.setOnItemClick(new TagView.OnLabelClickListener() { // from class: com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter.3
            @Override // com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener
            public void onLabelClick(TextView textView, Object obj, int i) {
                BaseLongVideoAdapter.this.onClick(videoDataBean, i);
            }
        });
    }

    public void onClick(VideoDataBean videoDataBean, int i) {
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.SEARCH_TAG, videoDataBean.getTypeNameList().get(i));
        bundle.putString(EventBusHub.SEARCH_TITLE, videoDataBean.getTypeNameList().get(i));
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
        PagerData pagerData = new PagerData(RouterHub.SEARCH_RESULT, bundle);
        boolean z = this.isActivity;
        if (!z) {
            if (z) {
                pagerData.setPageType(5);
            } else {
                pagerData.setPageType(-1);
            }
            if (videoDataBean != null) {
                SessionManager.getDefault().putCommonCache("key", videoDataBean.getType());
            } else {
                SessionManager.getDefault().putCommonCache("key", 0);
            }
            EventBus.getDefault().post(pagerData, EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
            if (this.isActivity) {
                this.activity.finish();
            }
        }
    }
}
