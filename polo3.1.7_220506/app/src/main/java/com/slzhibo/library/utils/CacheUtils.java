package com.slzhibo.library.utils;

import android.os.Parcelable;
import android.text.TextUtils;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.cache.BannerCacheEntity;
import com.slzhibo.library.model.cache.ComponentsCacheEntity;
import com.slzhibo.library.model.cache.VersionCacheEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.blankj.utilcode.util.CacheDiskUtils;
import p067e.blankj.utilcode.util.LogUtils;
import p067e.slzhibo.library.http.CacheApiRetrofit;
import p067e.slzhibo.library.utils.DBUtils;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;

/* loaded from: classes2.dex */
public class CacheUtils {
    public static String TAG = "CacheUtils";
    public static long lastCacheVersionTimeMillis;

    /* renamed from: com.slzhibo.library.utils.CacheUtils$a */
    /* loaded from: classes2.dex */
    public static class C3074a extends SimpleRxObserver<VersionCacheEntity> {
        /* renamed from: a */
        public void accept(VersionCacheEntity versionCacheEntity) {
            CacheUtils.lastCacheVersionTimeMillis = System.currentTimeMillis();
            VersionCacheEntity versionCacheEntity2 = (VersionCacheEntity) CacheDiskUtils.m10387c().m10400a(ConstantUtils.CACHE_DISK_VERSION_KEY, (Parcelable.Creator<Object>) VersionCacheEntity.CREATOR);
            CacheDiskUtils.m10387c().m10398a(ConstantUtils.CACHE_DISK_VERSION_KEY, (Parcelable) versionCacheEntity);
            LogUtils.m10313a(CacheUtils.TAG, versionCacheEntity.toString());
            if (versionCacheEntity2 != null && versionCacheEntity != null && !TextUtils.equals(versionCacheEntity2.getVersion(), versionCacheEntity.getVersion())) {
                CacheUtils.cleanCacheDisk(ConstantUtils.CACHE_DISK_NOTICE_KEY, CacheUtils.getBannerTypeByCacheDisk("1"), CacheUtils.getBannerTypeByCacheDisk("5"), CacheUtils.getBannerTypeByCacheDisk("2"), CacheUtils.getBannerTypeByCacheDisk("3"), CacheUtils.getBannerTypeByCacheDisk("7"));
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.CacheUtils$b */
    /* loaded from: classes2.dex */
    public static class C3075b extends HttpResultFunction<VersionCacheEntity> {
    }

    /* renamed from: com.slzhibo.library.utils.CacheUtils$c */
    /* loaded from: classes2.dex */
    public static class C3076c extends ServerResultFunction<VersionCacheEntity> {
    }

    public static void cleanCacheDisk(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                CacheDiskUtils.m10387c().m10386c(str);
            }
        }
    }

    public static void clearAllCacheDisk() {
        CacheDiskUtils.m10387c().m10408a();
    }

    public static List<BannerEntity> getBannerListByCacheDisk(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BannerCacheEntity bannerCacheEntity = (BannerCacheEntity) CacheDiskUtils.m10387c().m10400a(getBannerTypeByCacheDisk(str), (Parcelable.Creator<Object>) BannerCacheEntity.CREATOR);
        if (bannerCacheEntity == null) {
            return null;
        }
        return bannerCacheEntity.getDataList();
    }

    public static String getBannerTypeByCacheDisk(String str) {
        return ConstantUtils.CACHE_DISK_BANNER_KEY + str;
    }

    public static BannerEntity getLiveNoticeByCacheDisk() {
        return (BannerEntity) CacheDiskUtils.m10387c().m10400a(ConstantUtils.CACHE_DISK_NOTICE_KEY, (Parcelable.Creator<Object>) BannerEntity.CREATOR);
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

    public static ComponentsEntity getLocalCacheComponentsById(String str) {
        List<ComponentsEntity> localCacheComponentsList;
        if (TextUtils.isEmpty(str) || (localCacheComponentsList = getLocalCacheComponentsList()) == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && TextUtils.equals(componentsEntity.f4633id, str)) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static List<ComponentsEntity> getLocalCacheComponentsList() {
        ComponentsCacheEntity componentsCacheEntity = (ComponentsCacheEntity) CacheDiskUtils.m10387c().m10400a(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, (Parcelable.Creator<Object>) ComponentsCacheEntity.CREATOR);
        if (componentsCacheEntity == null) {
            return null;
        }
        return componentsCacheEntity.getComponentsList();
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

    public static ArrayList<ActivityListEntity> getOperateActivityList() {
        Object a = CacheDiskUtils.m10387c().m10402a(ConstantUtils.GIFT_BAG_KEY);
        if (a != null && (a instanceof ArrayList)) {
            return (ArrayList) a;
        }
        return null;
    }

    public static ArrayList<ActivityListEntity> getOperateActivityListByType(boolean z) {
        ArrayList<ActivityListEntity> operateActivityList = getOperateActivityList();
        if (operateActivityList == null || operateActivityList.isEmpty()) {
            return null;
        }
        DBUtils.m1576a();
        ArrayList<ActivityListEntity> arrayList = new ArrayList<>();
        Iterator<ActivityListEntity> it = operateActivityList.iterator();
        while (it.hasNext()) {
            ActivityListEntity next = it.next();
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

    public static boolean isBannerListByCacheDisk(String str) {
        List<BannerEntity> bannerListByCacheDisk = getBannerListByCacheDisk(str);
        return SLLiveSDK.getSingleton().isLiveAdvChannel() && bannerListByCacheDisk != null && !bannerListByCacheDisk.isEmpty();
    }

    public static boolean isLiveNoticeByCacheDisk() {
        return SLLiveSDK.getSingleton().isLiveAdvChannel() && getLiveNoticeByCacheDisk() != null;
    }

    public static boolean isLocalCacheComponents(String str) {
        return getLocalCacheComponentsByGameId(str) != null;
    }

    public static void saveBannerListByCacheDisk(String str, List<BannerEntity> list) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel() && list != null && !list.isEmpty()) {
            BannerCacheEntity bannerCacheEntity = new BannerCacheEntity();
            bannerCacheEntity.setDataList(list);
            CacheDiskUtils.m10387c().m10398a(getBannerTypeByCacheDisk(str), (Parcelable) bannerCacheEntity);
        }
    }

    public static void saveLiveNoticeByCacheDisk(BannerEntity bannerEntity) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            CacheDiskUtils.m10387c().m10398a(ConstantUtils.CACHE_DISK_NOTICE_KEY, (Parcelable) bannerEntity);
        }
    }

    public static void saveLocalComponentsCache(List<ComponentsEntity> list) {
        ComponentsCacheEntity componentsCacheEntity = new ComponentsCacheEntity();
        componentsCacheEntity.setComponentsList(list);
        CacheDiskUtils.m10387c().m10398a(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, (Parcelable) componentsCacheEntity);
    }

    public static void saveOperateActivityList(ArrayList<ActivityListEntity> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            cleanCacheDisk(ConstantUtils.GIFT_BAG_KEY);
        } else {
            CacheDiskUtils.m10387c().m10396a(ConstantUtils.GIFT_BAG_KEY, (Serializable) arrayList);
        }
    }

    public static void updateCacheVersion() {
        long j = lastCacheVersionTimeMillis;
        if (j == 0 || ((System.currentTimeMillis() - j) % 3600000) / 60000 >= 10) {
            LogUtils.m10313a(TAG, "重新请求缓存版本接口");
            CacheApiRetrofit.m4336b().m4338a().getCacheVersionService(UserInfoManager.getInstance().getAppId()).m484c(new C3076c()).m479d(new C3075b()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C3074a());
        }
    }
}
