package com.slzhibo.library.utils;

import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.blankj.utilcode.util.CacheDiskUtils;
import com.blankj.utilcode.util.LogUtils;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.CacheApiRetrofit;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.cache.BannerCacheEntity;
import com.slzhibo.library.model.cache.ComponentsCacheEntity;
import com.slzhibo.library.model.cache.VersionCacheEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CacheUtils {
    private static String TAG = "CacheUtils";
    public static long lastCacheVersionTimeMillis;

    private CacheUtils() {
    }

    public static void updateCacheVersion() {
        long j = lastCacheVersionTimeMillis;
        Object obj = (j == 0 || ((System.currentTimeMillis() - j) % DateUtils.ONE_HOUR_MILLIONS) / 60000 >= 10) ? 1 : null;
        if (obj != null) {
            LogUtils.iTag(TAG, new Object[]{"重新请求缓存版本接口"});
            CacheApiRetrofit.getInstance().getApiService().getCacheVersionService(UserInfoManager.getInstance().getAppId()).map(new ServerResultFunction<VersionCacheEntity>() {
            }).onErrorResumeNext(new HttpResultFunction<VersionCacheEntity>() {
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<VersionCacheEntity>() {
                public void accept(VersionCacheEntity versionCacheEntity) {
                    CacheUtils.lastCacheVersionTimeMillis = System.currentTimeMillis();
                    CacheDiskUtils instance = CacheDiskUtils.getInstance();
                    Creator creator = VersionCacheEntity.CREATOR;
                    String str = ConstantUtils.CACHE_DISK_VERSION_KEY;
                    VersionCacheEntity versionCacheEntity2 = (VersionCacheEntity) instance.getParcelable(str, creator);
                    CacheDiskUtils.getInstance().put(str, versionCacheEntity);
                    LogUtils.iTag(CacheUtils.TAG, new Object[]{versionCacheEntity.toString()});
                    if (versionCacheEntity2 != null && versionCacheEntity != null && TextUtils.equals(versionCacheEntity2.getVersion(), versionCacheEntity.getVersion()) == null) {
                        CacheUtils.cleanCacheDisk(new String[]{ConstantUtils.CACHE_DISK_NOTICE_KEY, CacheUtils.getBannerTypeByCacheDisk("1"), CacheUtils.getBannerTypeByCacheDisk("5"), CacheUtils.getBannerTypeByCacheDisk("2"), CacheUtils.getBannerTypeByCacheDisk("3"), CacheUtils.getBannerTypeByCacheDisk("7")});
                    }
                }
            });
        }
    }

    public static void saveLocalComponentsCache(List<ComponentsEntity> list) {
        Parcelable componentsCacheEntity = new ComponentsCacheEntity();
        componentsCacheEntity.setComponentsList(list);
        CacheDiskUtils.getInstance().put(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, componentsCacheEntity);
    }

    public static boolean isLocalCacheComponents(String str) {
        return getLocalCacheComponentsByGameId(str) != null ? true : null;
    }

    public static ComponentsEntity getLocalCacheComponentsById(String str) {
        ComponentsEntity componentsEntity = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<ComponentsEntity> localCacheComponentsList = getLocalCacheComponentsList();
        if (localCacheComponentsList != null) {
            if (!localCacheComponentsList.isEmpty()) {
                for (ComponentsEntity componentsEntity2 : localCacheComponentsList) {
                    if (componentsEntity2 != null && TextUtils.equals(componentsEntity2.id, str)) {
                        componentsEntity = componentsEntity2;
                        break;
                    }
                }
            }
        }
        return componentsEntity;
    }

    public static ComponentsEntity getLocalCacheComponentsByGameId(String str) {
        ComponentsEntity componentsEntity = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<ComponentsEntity> localCacheComponentsList = getLocalCacheComponentsList();
        if (localCacheComponentsList != null) {
            if (!localCacheComponentsList.isEmpty()) {
                for (ComponentsEntity componentsEntity2 : localCacheComponentsList) {
                    if (componentsEntity2 != null && TextUtils.equals(componentsEntity2.gameId, str)) {
                        componentsEntity = componentsEntity2;
                        break;
                    }
                }
            }
        }
        return componentsEntity;
    }

    public static ComponentsEntity getLocalCacheRecommendComponents(String str) {
        str = getLocalCacheComponentsByGameId(str);
        if (str != null) {
            return str;
        }
        String<ComponentsEntity> localCacheComponentsList = getLocalCacheComponentsList();
        ComponentsEntity componentsEntity = null;
        if (localCacheComponentsList != null) {
            if (!localCacheComponentsList.isEmpty()) {
                for (ComponentsEntity componentsEntity2 : localCacheComponentsList) {
                    if (componentsEntity2 != null && componentsEntity2.isRecommendComponents()) {
                        componentsEntity = componentsEntity2;
                        break;
                    }
                }
            }
        }
        return componentsEntity;
    }

    public static List<ComponentsEntity> getLocalCacheComponentsList() {
        ComponentsCacheEntity componentsCacheEntity = (ComponentsCacheEntity) CacheDiskUtils.getInstance().getParcelable(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, ComponentsCacheEntity.CREATOR);
        if (componentsCacheEntity == null) {
            return null;
        }
        return componentsCacheEntity.getComponentsList();
    }

    public static String getBannerTypeByCacheDisk(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ConstantUtils.CACHE_DISK_BANNER_KEY);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static boolean isBannerListByCacheDisk(String str) {
        str = getBannerListByCacheDisk(str);
        return (SLLiveSDK.getSingleton().isLiveAdvChannel() && str != null && str.isEmpty() == null) ? true : null;
    }

    public static void saveBannerListByCacheDisk(String str, List<BannerEntity> list) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel() && list != null) {
            if (!list.isEmpty()) {
                Parcelable bannerCacheEntity = new BannerCacheEntity();
                bannerCacheEntity.setDataList(list);
                CacheDiskUtils.getInstance().put(getBannerTypeByCacheDisk(str), bannerCacheEntity);
            }
        }
    }

    public static List<BannerEntity> getBannerListByCacheDisk(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BannerCacheEntity bannerCacheEntity = (BannerCacheEntity) CacheDiskUtils.getInstance().getParcelable(getBannerTypeByCacheDisk(str), BannerCacheEntity.CREATOR);
        if (bannerCacheEntity == null) {
            return null;
        }
        return bannerCacheEntity.getDataList();
    }

    public static boolean isLiveNoticeByCacheDisk() {
        return SLLiveSDK.getSingleton().isLiveAdvChannel() && getLiveNoticeByCacheDisk() != null;
    }

    public static void saveLiveNoticeByCacheDisk(BannerEntity bannerEntity) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            CacheDiskUtils.getInstance().put(ConstantUtils.CACHE_DISK_NOTICE_KEY, bannerEntity);
        }
    }

    public static BannerEntity getLiveNoticeByCacheDisk() {
        return (BannerEntity) CacheDiskUtils.getInstance().getParcelable(ConstantUtils.CACHE_DISK_NOTICE_KEY, BannerEntity.CREATOR);
    }

    public static void saveOperateActivityList(ArrayList<ActivityListEntity> arrayList) {
        String str = ConstantUtils.GIFT_BAG_KEY;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                CacheDiskUtils.getInstance().put(str, arrayList);
                return;
            }
        }
        cleanCacheDisk(new String[]{str});
    }

    public static ArrayList<ActivityListEntity> getOperateActivityList() {
        Object serializable = CacheDiskUtils.getInstance().getSerializable(ConstantUtils.GIFT_BAG_KEY);
        if (serializable != null && (serializable instanceof ArrayList)) {
            return (ArrayList) serializable;
        }
        return null;
    }

    public static ArrayList<ActivityListEntity> getOperateActivityListByType(boolean z) {
        ArrayList operateActivityList = getOperateActivityList();
        if (operateActivityList != null) {
            if (!operateActivityList.isEmpty()) {
                DBUtils.deleteActivityBagInfo();
                ArrayList<ActivityListEntity> arrayList = new ArrayList();
                Iterator it = operateActivityList.iterator();
                while (it.hasNext()) {
                    ActivityListEntity activityListEntity = (ActivityListEntity) it.next();
                    if (z) {
                        if (activityListEntity.isLiveActivityAd()) {
                            arrayList.add(activityListEntity);
                        }
                    } else if (activityListEntity.isHomeActivityAd()) {
                        arrayList.add(activityListEntity);
                    }
                }
                return arrayList;
            }
        }
        return false;
    }

    public static void cleanCacheDisk(String... strArr) {
        for (Object obj : strArr) {
            if (!TextUtils.isEmpty(obj)) {
                CacheDiskUtils.getInstance().remove(obj);
            }
        }
    }

    public static void clearAllCacheDisk() {
        CacheDiskUtils.getInstance().clear();
    }
}
