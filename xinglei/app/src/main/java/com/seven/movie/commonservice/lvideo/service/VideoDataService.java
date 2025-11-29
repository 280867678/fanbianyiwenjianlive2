package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import java.util.List;

/* loaded from: classes10.dex */
public interface VideoDataService extends BizService {
    List<VideoDataBean> getPvideoPage(List<PVideoPage> list);

    List<VideoDataBean> getUpVideoPage(List<PUpVideoPage> list);
}
