package com.seven.movie.commonservice.ad.service;

import android.content.Context;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import java.util.List;

/* loaded from: classes10.dex */
public interface NoticeBizService {
    List<SessionNotice> fetchCommunityNotice();

    List<SessionNotice> fetchTopNotice();

    void funcPagePop(int i);

    void initPopData(Context context);

    List<SessionNotice> noticeDataForPageId(int i);

    void popNotice(Context context);

    void popNotice(Context context, OnNoticeCallBack onNoticeCallBack);

    void registerGuide(Context context);

    void touristRegisterGuide(Context context);

    void watchCountFinish(Context context);
}
