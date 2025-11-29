package com.seven.movie.commonservice.ad.service;

import android.view.View;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.common.ModelService;
import java.util.List;

/* loaded from: classes10.dex */
public interface MarqueeService extends ModelService {
    List<SessionNotice> getMarqueeData();

    PBootADs getNoticeToAd(int i);

    void setMarqueeText(SessionNotice sessionNotice, View view);

    void topNoticeToAD(int i);
}
