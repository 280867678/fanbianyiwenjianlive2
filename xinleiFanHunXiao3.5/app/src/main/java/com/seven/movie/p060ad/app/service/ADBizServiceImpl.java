package com.seven.movie.p060ad.app.service;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.common.use.util.RandomUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.p069ad.service.ADModelService;
import com.seven.movie.p060ad.link.AdLink;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Route(name = "广告服务", path = RouterHub.ADComponent.FETCH_AD_SERVICE)
/* renamed from: com.seven.movie.ad.app.service.ADBizServiceImpl */
/* loaded from: classes8.dex */
public class ADBizServiceImpl extends HBizService implements ADBizService {
    public static final String AD_DATA_KEY = "AD_DATA_KEY";
    private Map<String, Integer> adFetchMap = new HashMap();
    private ADModelService mADModelService;
    private TimerHandler mTimerHandler;

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public List<PBootADs> fetchADByKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return fetchADByKeyV2(str);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public List<PBootADs> fetchADByKeyV2(String str) {
        List<PBootADs> adForKey = AdLoader.getInstance().getAdForKey(str);
        String convertCommonKey = convertCommonKey(str);
        if (StringUtils.isEmpty(convertCommonKey)) {
            return adForKey;
        }
        List<PBootADs> adForKey2 = AdLoader.getInstance().getAdForKey(convertCommonKey);
        ArrayList arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(adForKey)) {
            arrayList.addAll(adForKey);
        }
        if (ArrayUtils.isNotEmpty(adForKey2)) {
            arrayList.addAll(adForKey2);
        }
        return arrayList;
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public PBootADs fetchOrderADByKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        List<PBootADs> fetchADByKey = fetchADByKey(str);
        if (ArrayUtils.isEmpty(fetchADByKey)) {
            return null;
        }
        sortBootAd(fetchADByKey);
        int fetchIndex = getFetchIndex(str);
        int size = fetchADByKey.size();
        int i = fetchIndex % size;
        Timber.Tree tag = Timber.tag("AD");
        tag.mo18i("key:" + str + " adCount:" + size + " fetchCount:" + fetchIndex + " curFetchIndex:" + i, new Object[0]);
        PBootADs pBootADs = fetchADByKey.get(i);
        putFetchIndex(str);
        return pBootADs;
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public PBootADs fetchRandomADByKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        List<PBootADs> fetchADByKey = fetchADByKey(str);
        if (ArrayUtils.isEmpty(fetchADByKey)) {
            return null;
        }
        return fetchADByKey.get(RandomUtils.nextInt(0, fetchADByKey.size()));
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public PBootADs fetchLocalSplashAD() {
        return new ShowSplashAd().showLoadAd();
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public String convertCommonKey(String str) {
        int lastIndexOf;
        if (StringUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf("_")) == 0) {
            return "";
        }
        int i = lastIndexOf + 1;
        return TextUtils.isDigitsOnly(str.substring(i)) ? str.substring(0, i) : "";
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public List<PBootADs> getHandleAd(List<PBootADs> list) {
        return AdLoader.getInstance().getHandleDataAd(list);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public void doAdsNavigation(Context context, PBootADs pBootADs) {
        new AdNavigation(context).adNavigation(pBootADs);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public void doAdRecord(UserWelfareByAd userWelfareByAd) {
        AdLink.userWelfareByAd(userWelfareByAd.getAdvertiseId(), userWelfareByAd.getAdType());
    }

    private int getFetchIndex(String str) {
        String str2 = str + AdLoader.getInstance().convertAdUserType();
        if (this.adFetchMap.containsKey(str2)) {
            return this.adFetchMap.get(str2).intValue();
        }
        this.adFetchMap.put(str2, 0);
        return 0;
    }

    private void putFetchIndex(String str) {
        String str2 = str + AdLoader.getInstance().convertAdUserType();
        this.adFetchMap.put(str2, Integer.valueOf((this.adFetchMap.containsKey(str2) ? this.adFetchMap.get(str2).intValue() : 0) + 1));
    }

    private void sortBootAd(List<PBootADs> list) {
        if (!ArrayUtils.isEmpty(list)) {
            Collections.sort(list, new Comparator<PBootADs>() { // from class: com.seven.movie.ad.app.service.ADBizServiceImpl.1
                public int compare(PBootADs pBootADs, PBootADs pBootADs2) {
                    int orderNum = pBootADs.getOrderNum() - pBootADs2.getOrderNum();
                    return orderNum == 0 ? -((int) (pBootADs.getShelfTime() - pBootADs2.getShelfTime())) : orderNum;
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.p069ad.service.ADBizService
    public void doRefreshNotice() {
        this.mADModelService = new ADModelServiceImpl();
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 1200000L);
        this.mTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.ad.app.service.ADBizServiceImpl.2
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                ADBizServiceImpl.this.mADModelService.loadSelectNotice(ADBizServiceImpl.this.composeNewIO(), new NetModelCallback() { // from class: com.seven.movie.ad.app.service.ADBizServiceImpl.2.1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str) {
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onSuccess(Object obj) {
                        EventBus.getDefault().post(1, EventBusHub.MAIN.REFRESH_TIMBER_NOTICE_DATA);
                    }
                });
            }
        });
        this.mTimerHandler.startTime(1200000);
    }
}
