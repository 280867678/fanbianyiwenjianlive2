package com.seven.movie.common.mvp.model.adapter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.LongVideoListView;
import com.seven.movie.commonres.widget.RoundCornerImageView;
import com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import org.simple.eventbus.EventBus;

public class BaseLongVideoAdapter extends HLWBaseAdapter<VideoDataBean, HLWBaseViewHolder> {
    private Activity activity;
    private boolean isActivity;
    private boolean isFromUpInfo;
    private int playType;

    public BaseLongVideoAdapter(int i) {
        super(R$layout.item_long_video);
        this.playType = 7;
        this.playType = i;
    }

    public BaseLongVideoAdapter(boolean z, Activity activity, int i) {
        super(R$layout.item_long_video);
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

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, final VideoDataBean videoDataBean) {
        LongVideoListView longVideoListView = (LongVideoListView) hLWBaseViewHolder.getView(R$id.lvlv);
        ImageView imageView = (RoundCornerImageView) hLWBaseViewHolder.getView(R$id.rciv_like_ad);
        final PBootADs bootADs = videoDataBean.getBootADs();
        if (bootADs != null) {
            longVideoListView.setVisibility(8);
            imageView.setVisibility(0);
            imageView.setRadiusDp(8.0f);
            hLWBaseViewHolder.setImageUrl(imageView, bootADs.getThumbnailUrl());
            imageView.setOnClickListener(new HOnClickListener() {
                public void onMultiClick(View view) {
                    bootADs.currentPageIsVideo();
                    EventBus.getDefault().post(bootADs, AD.CLICK_BOOT_ADS);
                }
            });
            return;
        }
        longVideoListView.setVisibility(0);
        imageView.setVisibility(8);
        longVideoListView.setData(videoDataBean, this.isFromUpInfo);
        longVideoListView.setOnClickListener(new BaseLongVideoAdapter$2(this, longVideoListView, videoDataBean));
        longVideoListView.setOnItemClick(new OnLabelClickListener() {
            public void onLabelClick(TextView textView, Object obj, int i) {
                BaseLongVideoAdapter.this.onClick(videoDataBean, i);
            }
        });
    }

    public void onClick(VideoDataBean videoDataBean, int i) {
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.SEARCH_TAG, (String) videoDataBean.getTypeNameList().get(i));
        bundle.putString(EventBusHub.SEARCH_TITLE, (String) videoDataBean.getTypeNameList().get(i));
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
        i = new PagerData(RouterHub.SEARCH_RESULT, bundle);
        boolean z = this.isActivity;
        if (!z) {
            if (z) {
                i.setPageType(5);
            } else {
                i.setPageType(-1);
            }
            String str = "key";
            if (videoDataBean != null) {
                SessionManager.getDefault().putCommonCache(str, videoDataBean.getType());
            } else {
                SessionManager.getDefault().putCommonCache(str, 0);
            }
            EventBus.getDefault().post(i, PLAYER_CONTAINER.INTO_ACTIVITY);
            if (this.isActivity != null) {
                this.activity.finish();
            }
        }
    }
}
