package com.hex.wanshiwu.v2.nidongde.videolist.fragment;

import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListAdapterV2 */
/* loaded from: classes2.dex */
public class VideoListAdapterV2 extends BaseQuickAdapter<Video, VideoListViewHolder> implements LoadMoreModule {

    /* renamed from: F */
    public ImageLoaderHelper f31564F;

    public VideoListAdapterV2(ImageLoaderHelper imageLoaderHelper) {
        super(R.layout.yabo_video_item);
        this.f31564F = imageLoaderHelper;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull VideoListViewHolder videoListViewHolder, Video video) {
        videoListViewHolder.onBind(this.f31564F, m31954i(), video);
    }
}
