package com.seven.movie.commonres.helper;

import com.seven.movie.commonservice.content.bean.VideoListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class CommonInterface {

    /* loaded from: classes10.dex */
    public interface EpisodeClick {
        void onEpisodeClick(VideoListBean videoListBean, int i);

        void onTabClick(int i, TabClickCallBack tabClickCallBack);
    }

    /* loaded from: classes10.dex */
    public interface TabClickCallBack {
        void success(List<VideoListBean> list);
    }
}
