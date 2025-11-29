package com.seven.movie.lvideo.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import java.util.ArrayList;
import java.util.List;

@Route(name = "视频数据转换", path = "/lvideo/service/VideoDataServiceImpl")
public class VideoDataServiceImpl extends HBizService implements VideoDataService {
    public List<VideoDataBean> getPvideoPage(List<PVideoPage> list) {
        List<VideoDataBean> arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                boolean isCreateFlag;
                VideoDataBean videoDataBean = new VideoDataBean();
                PVideoPage pVideoPage = (PVideoPage) list.get(i);
                videoDataBean.setId(pVideoPage.getId());
                videoDataBean.setImgUrl(pVideoPage.getHorizontalLargeUrl());
                videoDataBean.setDuration(pVideoPage.getDuration());
                videoDataBean.setLikeNum(pVideoPage.getFavoritesCount());
                videoDataBean.setName(pVideoPage.getName());
                videoDataBean.setPlayNum(pVideoPage.getPlayNum());
                videoDataBean.setPrice(pVideoPage.getPrice());
                videoDataBean.setUpName(pVideoPage.getUpName());
                videoDataBean.setVodIssuer(pVideoPage.getVodIssuer());
                videoDataBean.setVodNumber(pVideoPage.getVodNumber());
                videoDataBean.setTypeNameList(pVideoPage.getTypeNameList());
                videoDataBean.setLabelUrl(pVideoPage.getHorizontalLabelUrl());
                videoDataBean.setShowPrice(pVideoPage.isShowPrice());
                videoDataBean.setIsFree(pVideoPage.isIsFree());
                if (pVideoPage.getUpIdInfo() != null) {
                    isCreateFlag = pVideoPage.getUpIdInfo().isCreateFlag();
                } else {
                    isCreateFlag = pVideoPage.isCreateFlag();
                }
                videoDataBean.setCreateFlag(isCreateFlag);
                arrayList.add(videoDataBean);
            }
        }
        return arrayList;
    }

    public List<VideoDataBean> getUpVideoPage(List<PUpVideoPage> list) {
        List<VideoDataBean> arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                VideoDataBean videoDataBean = new VideoDataBean();
                PUpVideoPage pUpVideoPage = (PUpVideoPage) list.get(i);
                videoDataBean.setId(pUpVideoPage.getId());
                videoDataBean.setImgUrl(pUpVideoPage.getHorizontalLargeUrl());
                videoDataBean.setDuration(pUpVideoPage.getDuration());
                videoDataBean.setLikeNum(pUpVideoPage.getFavoritesCount());
                videoDataBean.setName(pUpVideoPage.getName());
                videoDataBean.setPlayNum(pUpVideoPage.getTotalPlayNum());
                videoDataBean.setPrice(pUpVideoPage.getPrice());
                videoDataBean.setUpName(pUpVideoPage.getUpName());
                videoDataBean.setVodIssuer(pUpVideoPage.getVodIssuer());
                videoDataBean.setVodNumber(pUpVideoPage.getVodNumber());
                videoDataBean.setTypeNameList(pUpVideoPage.getTypeNameList());
                videoDataBean.setLabelUrl(pUpVideoPage.getHorizontalLabelUrl());
                videoDataBean.setShowPrice(pUpVideoPage.isShowPrice());
                videoDataBean.setIsFree(pUpVideoPage.getIsFree());
                videoDataBean.setTop(pUpVideoPage.getIsTop());
                videoDataBean.setCreateFlag(pUpVideoPage.getUpIdInfo() != null ? pUpVideoPage.getUpIdInfo().isCreateFlag() : false);
                arrayList.add(videoDataBean);
            }
        }
        return arrayList;
    }
}
