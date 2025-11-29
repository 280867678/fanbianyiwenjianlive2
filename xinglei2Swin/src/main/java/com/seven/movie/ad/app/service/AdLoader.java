package com.seven.movie.ad.app.service;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.ad.mvp.model.api.Api;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import timber.log.Timber;
import timber.log.Timber.Tree;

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
        for (String contains : this.apiSet) {
            if (str.contains(contains)) {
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
        if (commonCache.equals(str) != null) {
            return null;
        }
        return new int[0];
    }

    public boolean hasADData() {
        Set fetchCommonKey = SessionManager.getDefault().fetchCommonKey(AD_DATA_KEY);
        if (fetchCommonKey != null) {
            if (fetchCommonKey.size() >= 1) {
                return true;
            }
        }
        return false;
    }

    public void loadAdData(String str, String str2) {
        if (this.adClientCount.get() < 1 && apiFilter(str2) != null) {
            int[] hasUpdateAd = hasUpdateAd(str);
            if (hasUpdateAd != null) {
                Timber.tag("HHH").i("note: ad update ! ", new Object[0]);
                loadAdData(hasUpdateAd, str);
            }
        }
    }

    public void loadAdData(int[] iArr, final String str) {
        this.adClientCount.incrementAndGet();
        AppComponent obtainAppComponentFromContext = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp());
        BaseReq baseReq = new BaseReq();
        baseReq.setData(iArr);
        ((Api) obtainAppComponentFromContext.repositoryManager().obtainRetrofitService(Api.class)).queryAllAd(baseReq).subscribe(new ResultHandleSubscriber<Map<String, List<PBootADs>>>() {
            public void onSuccessHandler(Map<String, List<PBootADs>> map) {
                AdLoader.this.putAdVersion(str);
                AdLoader.this.putAdData(map);
                AdLoader.this.adClientCount.decrementAndGet();
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                AdLoader.this.adClientCount.decrementAndGet();
            }
        });
    }

    public void putAdVersion(String str) {
        SessionManager.getDefault().putCommonCache(AD_VERSION_KEY, str);
    }

    public void putAdData(Map<String, List<PBootADs>> map) {
        String str = "";
        if (map != null) {
            if (map.size() != 0) {
                Set<String> keySet = map.keySet();
                ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
                String str2 = AD_DATA_KEY;
                Set<String> fetchCommonKey = iSessionSysConfig.fetchCommonKey(str2);
                for (String str3 : keySet) {
                    Tree tag = Timber.tag("AD");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ad_key:");
                    stringBuilder.append(str3);
                    tag.i(stringBuilder.toString(), new Object[0]);
                    List list = (List) map.get(str3);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(str3);
                    String str32 = stringBuilder.toString();
                    if (fetchCommonKey.contains(str32)) {
                        fetchCommonKey.remove(str32);
                    }
                    if (list != null) {
                        if (list.size() != 0) {
                            SessionManager.getDefault().putCommonCache(str32, GsonUtils.toJson(list));
                        }
                    }
                    SessionManager.getDefault().putCommonCache(str32, str);
                }
                for (String str4 : fetchCommonKey) {
                    SessionManager.getDefault().clearCommonKey(str4);
                }
                return;
            }
        }
        clearCacheAD();
        SessionManager.getDefault().putCommonCache("AD_KEY_SIGN", str4);
    }

    private void clearCacheAD() {
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(AD_DATA_KEY);
        if (fetchCommonKey != null) {
            for (String clearCommonKey : fetchCommonKey) {
                SessionManager.getDefault().clearCommonKey(clearCommonKey);
            }
        }
    }

    public List<PBootADs> getAdForKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        Tree tag = Timber.tag("AD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetch ad key:");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(AD_DATA_KEY);
        stringBuilder2.append(str);
        str = SessionManager.getDefault().getCommonCache(stringBuilder2.toString());
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return getHandleDataAd((List) GsonUtils.fromJson(str, new TypeToken<List<PBootADs>>() {
        }.getType()));
    }

    public List<PBootADs> getHandleDataAd(List<PBootADs> list) {
        String convertAdUserType = convertAdUserType();
        List<PBootADs> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (isTypeUser((PBootADs) list.get(i), convertAdUserType)) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public String convertAdUserType() {
        String str = "0";
        if (SessionManager.getDefault().isTouristUser()) {
            return str;
        }
        if (SessionManager.getDefault().isNomalUser()) {
            return "1";
        }
        if (SessionManager.getDefault().isPromotion()) {
            return "2";
        }
        return SessionManager.getDefault().isFreePlayPermissions() ? "3" : str;
    }

    public boolean isTypeUser(PBootADs pBootADs, String str) {
        if ("2".equals(str) && StringUtils.emptyString(pBootADs.getShowRule()).contains("3")) {
            return true;
        }
        return StringUtils.emptyString(pBootADs.getShowRule()).contains(str);
    }
}
