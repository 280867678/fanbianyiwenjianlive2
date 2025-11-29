package com.seven.movie.commonservice.p069ad.service;

import android.content.Context;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.UserWelfareByAd;
import java.util.List;

/* renamed from: com.seven.movie.commonservice.ad.service.ADBizService */
/* loaded from: classes10.dex */
public interface ADBizService extends BizService {
    public static final String AD_TYPE_KEY_DISCOVERY_COLUMN = "DISCOVERY_COLUMN";
    public static final String AD_TYPE_KEY_FLOW_SHORT_FILM_ = "FLOW_SHORT_FILM";
    public static final String AD_TYPE_KEY_GAME_ACTIVITY = "WELFARE";
    public static final String AD_TYPE_KEY_HOME_FLOAT = "HOME_FLOAT";
    public static final String AD_TYPE_KEY_HOME_ROUND_FLOAT = "ROUND_FLOAT";
    public static final String AD_TYPE_KEY_MY_PAGE = "MY_PAGE";
    public static final String AD_TYPE_KEY_PLATE_BANNER_ = "PLATE_BANNER_";
    public static final String AD_TYPE_KEY_PLATE_FLOW_AV_ = "PLATE_FLOW_AV_";
    public static final String AD_TYPE_KEY_PLATE_MODULE_ = "PLATE_MODULE_";
    public static final String AD_TYPE_KEY_PLATE_TOP_ = "PLATE_TOP_";
    public static final String AD_TYPE_KEY_PLAY_DETAIL_ = "PLAY_DETAIL";
    public static final String AD_TYPE_KEY_PLAY_PAUSE_ = "PLAY_PAUSE";
    public static final String AD_TYPE_KEY_START_UP = "START_UP";
    public static final String AD_TYPE_KEY_WELFARE = "WELFARE";

    String convertCommonKey(String str);

    void doAdRecord(UserWelfareByAd userWelfareByAd);

    void doAdsNavigation(Context context, PBootADs pBootADs);

    void doRefreshNotice();

    List<PBootADs> fetchADByKey(String str);

    List<PBootADs> fetchADByKeyV2(String str);

    PBootADs fetchLocalSplashAD();

    PBootADs fetchOrderADByKey(String str);

    PBootADs fetchRandomADByKey(String str);

    List<PBootADs> getHandleAd(List<PBootADs> list);
}
