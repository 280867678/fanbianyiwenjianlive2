package com.seven.movie.commonservice.p069ad.service;

import android.view.View;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import java.util.List;

/* renamed from: com.seven.movie.commonservice.ad.service.MarqueeService */
/* loaded from: classes10.dex */
public interface MarqueeService extends ModelService {
    List<SessionNotice> getMarqueeData();

    PBootADs getNoticeToAd(int i);

    void setMarqueeText(SessionNotice sessionNotice, View view);

    void topNoticeToAD(int i);
}
