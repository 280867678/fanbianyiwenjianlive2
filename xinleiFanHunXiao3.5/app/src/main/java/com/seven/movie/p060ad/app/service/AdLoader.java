package com.seven.movie.p060ad.app.service;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.p060ad.mvp.model.api.Api;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import timber.log.Timber;

/* renamed from: com.seven.movie.ad.app.service.AdLoader */
/* loaded from: classes8.dex */
public class AdLoader {
    public static final String AD_ALL_DATA_KEY = "AD_ALL_DATA_KEY";
    public static final String AD_DATA_KEY = "AD_KEY_";
    public static final String AD_VERSION_KEY = "ad_version_key";
    private static AdLoader instance;
    private AtomicInteger adClientCount = new AtomicInteger(0);
    private Set<String> apiSet = new HashSet();

    private AdLoader() {
        initApiFilter();
    }

    public static AdLoader getInstance() {
        if (instance == null) {
            instance = new AdLoader();
        }
        return instance;
    }

    private void initApiFilter() {
        this.apiSet.add("queryApiAddr");
        this.apiSet.add("startup");
        this.apiSet.add("fetchToken");
        this.apiSet.add("phoneSignUp");
        this.apiSet.add("queryUserMessage");
        this.apiSet.add("getCaptchaCode");
        this.apiSet.add("addUserWelfareByAd");
        this.apiSet.add("queryBrand");
        this.apiSet.add("recommendType");
        this.apiSet.add("queryChannel");
        this.apiSet.add("selectNotice");
        this.apiSet.add("queryDomain");
    }

    public boolean apiFilter(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : this.apiSet) {
            if (str.contains(str2)) {
                return false;
            }
        }
        return true;
    }

    private int[] hasUpdateAd(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        if (!hasADData()) {
            return new int[0];
        }
        String commonCache = SessionManager.getDefault().getCommonCache(AD_VERSION_KEY);
        if (StringUtils.isEmpty(commonCache)) {
            putAdVersion(str);
            commonCache = "";
        }
        if (commonCache.equals(str)) {
            return null;
        }
        return new int[0];
    }

    public boolean hasADData() {
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(AD_DATA_KEY);
        return fetchCommonKey != null && fetchCommonKey.size() >= 1;
    }

    public void loadAdData(String str, String str2) {
        int[] hasUpdateAd;
        if (this.adClientCount.get() < 1 && apiFilter(str2) && (hasUpdateAd = hasUpdateAd(str)) != null) {
            Timber.tag("HHH").mo18i("note: ad update ! ", new Object[0]);
            loadAdData(hasUpdateAd, str);
        }
    }

    public void loadAdData(int[] iArr, final String str) {
        this.adClientCount.incrementAndGet();
        AppComponent obtainAppComponentFromContext = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp());
        BaseReq baseReq = new BaseReq();
        baseReq.setData(iArr);
        ((Api) obtainAppComponentFromContext.repositoryManager().obtainRetrofitService(Api.class)).queryAllAd(baseReq).subscribe(new ResultHandleSubscriber<Map<String, List<PBootADs>>>() { // from class: com.seven.movie.ad.app.service.AdLoader.1
            public void onSuccessHandler(Map<String, List<PBootADs>> map) {
                AdLoader.this.putAdVersion(str);
                AdLoader.this.putAdData(map);
                AdLoader.this.adClientCount.decrementAndGet();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str2) {
                super.onErrorHandlerCode(str2);
                AdLoader.this.adClientCount.decrementAndGet();
            }
        });
    }

    public void putAdVersion(String str) {
        SessionManager.getDefault().putCommonCache(AD_VERSION_KEY, str);
    }

    public void putAdData(Map<String, List<PBootADs>> map) {
        if (map == null || map.size() == 0) {
            clearCacheAD();
            SessionManager.getDefault().putCommonCache("AD_KEY_SIGN", "");
            return;
        }
        Set<String> keySet = map.keySet();
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(AD_DATA_KEY);
        for (String str : keySet) {
            Timber.tag("AD").mo18i("ad_key:" + str, new Object[0]);
            List<PBootADs> list = map.get(str);
            String str2 = AD_DATA_KEY + str;
            if (fetchCommonKey.contains(str2)) {
                fetchCommonKey.remove(str2);
            }
            if (list == null || list.size() == 0) {
                SessionManager.getDefault().putCommonCache(str2, "");
            } else {
                SessionManager.getDefault().putCommonCache(str2, GsonUtils.toJson(list));
            }
        }
        for (String str3 : fetchCommonKey) {
            SessionManager.getDefault().clearCommonKey(str3);
        }
    }

    private void clearCacheAD() {
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(AD_DATA_KEY);
        if (fetchCommonKey != null) {
            for (String str : fetchCommonKey) {
                SessionManager.getDefault().clearCommonKey(str);
            }
        }
    }

    public List<PBootADs> getAdForKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        Timber.Tree tag = Timber.tag("AD");
        tag.mo18i("fetch ad key:" + str, new Object[0]);
        String commonCache = SessionManager.getDefault().getCommonCache(AD_DATA_KEY + str);
        if (StringUtils.isEmpty(commonCache)) {
            return null;
        }
        return getHandleDataAd((List) GsonUtils.fromJson(commonCache, new TypeToken<List<PBootADs>>() { // from class: com.seven.movie.ad.app.service.AdLoader.2
        }.getType()));
    }

    public List<PBootADs> getHandleDataAd(List<PBootADs> list) {
        String convertAdUserType = convertAdUserType();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (isTypeUser(list.get(i), convertAdUserType)) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public String convertAdUserType() {
        return SessionManager.getDefault().isNormalTouristUser() ? "0" : SessionManager.getDefault().isNomalUser() ? "1" : SessionManager.getDefault().isPromotion() ? "2" : SessionManager.getDefault().isFreePlayPermissions() ? "3" : "0";
    }

    public boolean isTypeUser(PBootADs pBootADs, String str) {
        if (!"2".equals(str) || !StringUtils.emptyString(pBootADs.getShowRule()).contains("3")) {
            return StringUtils.emptyString(pBootADs.getShowRule()).contains(str);
        }
        return true;
    }
}
