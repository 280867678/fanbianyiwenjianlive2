package com.tomatolive.library.utils;

import android.os.Parcelable;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3616af;
import com.blankj.utilcode.util.C3674g;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.http.CacheApiRetrofit;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.ActivityListEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.ComponentsEntity;
import com.tomatolive.library.model.cache.BannerCacheEntity;
import com.tomatolive.library.model.cache.ComponentsCacheEntity;
import com.tomatolive.library.model.cache.VersionCacheEntity;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.p471f.C17800b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class CacheUtils {
    private static String TAG = "CacheUtils";
    public static long lastCacheVersionTimeMillis;

    private CacheUtils() {
    }

    public static void updateCacheVersion() {
        long j = lastCacheVersionTimeMillis;
        if (j == 0 || ((System.currentTimeMillis() - j) % DateUtils.ONE_HOUR_MILLIONS) / 60000 >= 10) {
            C3616af.m59415c(TAG, "重新请求缓存版本接口");
            CacheApiRetrofit.getInstance().getApiService().getCacheVersionService(UserInfoManager.getInstance().getAppId()).m15073u(new ServerResultFunction<VersionCacheEntity>() { // from class: com.tomatolive.library.utils.CacheUtils.3
            }).m15070v(new HttpResultFunction<VersionCacheEntity>() { // from class: com.tomatolive.library.utils.CacheUtils.2
            }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<VersionCacheEntity>() { // from class: com.tomatolive.library.utils.CacheUtils.1
                public void accept(VersionCacheEntity versionCacheEntity) {
                    CacheUtils.lastCacheVersionTimeMillis = System.currentTimeMillis();
                    VersionCacheEntity versionCacheEntity2 = (VersionCacheEntity) C3674g.m58591a().m58576a(ConstantUtils.CACHE_DISK_VERSION_KEY, (Parcelable.Creator<Object>) VersionCacheEntity.CREATOR);
                    C3674g.m58591a().m58574a(ConstantUtils.CACHE_DISK_VERSION_KEY, (Parcelable) versionCacheEntity);
                    C3616af.m59415c(CacheUtils.TAG, versionCacheEntity.toString());
                    if (versionCacheEntity2 != null && versionCacheEntity != null && !TextUtils.equals(versionCacheEntity2.getVersion(), versionCacheEntity.getVersion())) {
                        CacheUtils.cleanCacheDisk(ConstantUtils.CACHE_DISK_NOTICE_KEY, CacheUtils.getBannerTypeByCacheDisk("1"), CacheUtils.getBannerTypeByCacheDisk("5"), CacheUtils.getBannerTypeByCacheDisk("2"), CacheUtils.getBannerTypeByCacheDisk("3"), CacheUtils.getBannerTypeByCacheDisk("7"));
                    }
                }
            });
        }
    }

    public static void saveLocalComponentsCache(List<ComponentsEntity> list) {
        ComponentsCacheEntity componentsCacheEntity = new ComponentsCacheEntity();
        componentsCacheEntity.setComponentsList(list);
        C3674g.m58591a().m58574a(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, (Parcelable) componentsCacheEntity);
    }

    public static boolean isLocalCacheComponents(String str) {
        return getLocalCacheComponentsByGameId(str) != null;
    }

    public static ComponentsEntity getLocalCacheComponentsById(String str) {
        List<ComponentsEntity> localCacheComponentsList;
        if (TextUtils.isEmpty(str) || (localCacheComponentsList = getLocalCacheComponentsList()) == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && TextUtils.equals(componentsEntity.f48990id, str)) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static ComponentsEntity getLocalCacheComponentsByGameId(String str) {
        List<ComponentsEntity> localCacheComponentsList;
        if (TextUtils.isEmpty(str) || (localCacheComponentsList = getLocalCacheComponentsList()) == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && TextUtils.equals(componentsEntity.gameId, str)) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static ComponentsEntity getLocalCacheRecommendComponents(String str) {
        ComponentsEntity localCacheComponentsByGameId = getLocalCacheComponentsByGameId(str);
        if (localCacheComponentsByGameId != null) {
            return localCacheComponentsByGameId;
        }
        List<ComponentsEntity> localCacheComponentsList = getLocalCacheComponentsList();
        if (localCacheComponentsList == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && componentsEntity.isRecommendComponents()) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static List<ComponentsEntity> getLocalCacheComponentsList() {
        ComponentsCacheEntity componentsCacheEntity = (ComponentsCacheEntity) C3674g.m58591a().m58576a(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, (Parcelable.Creator<Object>) ComponentsCacheEntity.CREATOR);
        if (componentsCacheEntity == null) {
            return null;
        }
        return componentsCacheEntity.getComponentsList();
    }

    public static String getBannerTypeByCacheDisk(String str) {
        return ConstantUtils.CACHE_DISK_BANNER_KEY + str;
    }

    public static boolean isBannerListByCacheDisk(String str) {
        List<BannerEntity> bannerListByCacheDisk = getBannerListByCacheDisk(str);
        return TomatoLiveSDK.getSingleton().isLiveAdvChannel() && bannerListByCacheDisk != null && !bannerListByCacheDisk.isEmpty();
    }

    public static void saveBannerListByCacheDisk(String str, List<BannerEntity> list) {
        if (TomatoLiveSDK.getSingleton().isLiveAdvChannel() && list != null && !list.isEmpty()) {
            BannerCacheEntity bannerCacheEntity = new BannerCacheEntity();
            bannerCacheEntity.setDataList(list);
            C3674g.m58591a().m58574a(getBannerTypeByCacheDisk(str), (Parcelable) bannerCacheEntity);
        }
    }

    public static List<BannerEntity> getBannerListByCacheDisk(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BannerCacheEntity bannerCacheEntity = (BannerCacheEntity) C3674g.m58591a().m58576a(getBannerTypeByCacheDisk(str), (Parcelable.Creator<Object>) BannerCacheEntity.CREATOR);
        if (bannerCacheEntity == null) {
            return null;
        }
        return bannerCacheEntity.getDataList();
    }

    public static boolean isLiveNoticeByCacheDisk() {
        return TomatoLiveSDK.getSingleton().isLiveAdvChannel() && getLiveNoticeByCacheDisk() != null;
    }

    public static void saveLiveNoticeByCacheDisk(BannerEntity bannerEntity) {
        if (TomatoLiveSDK.getSingleton().isLiveAdvChannel()) {
            C3674g.m58591a().m58574a(ConstantUtils.CACHE_DISK_NOTICE_KEY, (Parcelable) bannerEntity);
        }
    }

    public static BannerEntity getLiveNoticeByCacheDisk() {
        return (BannerEntity) C3674g.m58591a().m58576a(ConstantUtils.CACHE_DISK_NOTICE_KEY, (Parcelable.Creator<Object>) BannerEntity.CREATOR);
    }

    public static void saveOperateActivityList(ArrayList<ActivityListEntity> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            cleanCacheDisk(ConstantUtils.GIFT_BAG_KEY);
        } else {
            C3674g.m58591a().m58572a(ConstantUtils.GIFT_BAG_KEY, (Serializable) arrayList);
        }
    }

    public static ArrayList<ActivityListEntity> getOperateActivityList() {
        Object h = C3674g.m58591a().m58531h(ConstantUtils.GIFT_BAG_KEY);
        if (h != null && (h instanceof ArrayList)) {
            return (ArrayList) h;
        }
        return null;
    }

    public static ArrayList<ActivityListEntity> getOperateActivityListByType(boolean z) {
        ArrayList<ActivityListEntity> operateActivityList = getOperateActivityList();
        if (operateActivityList == null || operateActivityList.isEmpty()) {
            return null;
        }
        DBUtils.deleteActivityBagInfo();
        ArrayList<ActivityListEntity> arrayList = new ArrayList<>();
        Iterator<ActivityListEntity> it2 = operateActivityList.iterator();
        while (it2.hasNext()) {
            ActivityListEntity next = it2.next();
            if (z) {
                if (next.isLiveActivityAd()) {
                    arrayList.add(next);
                }
            } else if (next.isHomeActivityAd()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static void cleanCacheDisk(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                C3674g.m58591a().m58530i(str);
            }
        }
    }

    public static void clearAllCacheDisk() {
        C3674g.m58591a().m58540d();
    }
}
