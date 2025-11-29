package com.seven.movie.p060ad.app.service;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import java.util.List;

/* renamed from: com.seven.movie.ad.app.service.ShowSplashAd */
/* loaded from: classes8.dex */
public class ShowSplashAd {
    private static final String AD_SPLASH_AD_SHOW_INDEX = "AD_SPLASH_AD_SHOW_INDEX";

    private int showIndex(int i, int i2) {
        int i3;
        if (i >= i2 || (i3 = i + 1) == i2) {
            return 0;
        }
        return i3;
    }

    private List<PBootADs> getADData() {
        return AdLoader.getInstance().getAdForKey(ADBizService.AD_TYPE_KEY_START_UP);
    }

    private int getADShowIndex() {
        String commonCache = SessionManager.getDefault().getCommonCache(AD_SPLASH_AD_SHOW_INDEX);
        if (StringUtils.isEmpty(commonCache)) {
            return 0;
        }
        try {
            return Integer.valueOf(commonCache).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public PBootADs showAd() {
        List<PBootADs> aDData = getADData();
        if (aDData == null || aDData.size() == 0) {
            return null;
        }
        return aDData.get(0);
    }

    public PBootADs showLoadAd() {
        List<PBootADs> aDData = getADData();
        if (aDData == null || aDData.size() == 0) {
            return null;
        }
        int showIndex = showIndex(getADShowIndex(), aDData.size());
        SessionManager.getDefault().putCommonCache(AD_SPLASH_AD_SHOW_INDEX, String.valueOf(showIndex));
        return aDData.get(showIndex);
    }
}
