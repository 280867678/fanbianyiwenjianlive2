package com.seven.movie.commonres.helper;

import com.seven.movie.commonservice.content.bean.VideoListBean;
import java.util.List;

public class CommonInterface {

    public interface EpisodeClick {
        void onEpisodeClick(VideoListBean videoListBean, int i);

        void onTabClick(int i, TabClickCallBack tabClickCallBack);
    }

    public interface TabClickCallBack {
        void success(List<VideoListBean> list);
    }
}
