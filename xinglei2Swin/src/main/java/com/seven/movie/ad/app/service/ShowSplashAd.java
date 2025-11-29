package com.seven.movie.ad.app.service;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.List;

public class ShowSplashAd {
    private static final String AD_SPLASH_AD_SHOW_INDEX = "AD_SPLASH_AD_SHOW_INDEX";

    private int showIndex(int i, int i2) {
        if (i >= i2) {
            return 0;
        }
        i++;
        return i == i2 ? 0 : i;
    }

    private List<PBootADs> getADData() {
        return AdLoader.getInstance().getAdForKey(ADBizService.AD_TYPE_KEY_START_UP);
    }

    private int getADShowIndex() {
        Object commonCache = SessionManager.getDefault().getCommonCache(AD_SPLASH_AD_SHOW_INDEX);
        int i = 0;
        if (StringUtils.isEmpty(commonCache)) {
            return 0;
        }
        try {
            i = Integer.valueOf(commonCache).intValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    public PBootADs showAd() {
        List aDData = getADData();
        if (aDData != null) {
            if (aDData.size() != 0) {
                return (PBootADs) aDData.get(0);
            }
        }
        return null;
    }

    public PBootADs showLoadAd() {
        List aDData = getADData();
        if (aDData != null) {
            if (aDData.size() != 0) {
                int showIndex = showIndex(getADShowIndex(), aDData.size());
                SessionManager.getDefault().putCommonCache(AD_SPLASH_AD_SHOW_INDEX, String.valueOf(showIndex));
                return (PBootADs) aDData.get(showIndex);
            }
        }
        return null;
    }
}
