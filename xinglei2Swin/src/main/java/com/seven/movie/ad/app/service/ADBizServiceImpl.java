package com.seven.movie.ad.app.service;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.common.use.util.RandomUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.common.use.util.TimerHandler.ExecTimerListener.-CC;
import com.seven.movie.ad.link.AdLink;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.ad.service.ADModelService;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Route(name = "广告服务", path = "/ad/service/ADService")
public class ADBizServiceImpl extends HBizService implements ADBizService {
    public static final String AD_DATA_KEY = "AD_DATA_KEY";
    private Map<String, Integer> adFetchMap = new HashMap();
    private ADModelService mADModelService;
    private TimerHandler mTimerHandler;

    public List<PBootADs> fetchADByKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return fetchADByKeyV2(str);
    }

    public List<PBootADs> fetchADByKeyV2(String str) {
        Collection adForKey = AdLoader.getInstance().getAdForKey(str);
        str = convertCommonKey(str);
        if (StringUtils.isEmpty(str)) {
            return adForKey;
        }
        str = AdLoader.getInstance().getAdForKey(str);
        List<PBootADs> arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(adForKey)) {
            arrayList.addAll(adForKey);
        }
        if (ArrayUtils.isNotEmpty(str)) {
            arrayList.addAll(str);
        }
        return arrayList;
    }

    public PBootADs fetchOrderADByKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        List fetchADByKey = fetchADByKey(str);
        if (ArrayUtils.isEmpty(fetchADByKey)) {
            return null;
        }
        sortBootAd(fetchADByKey);
        int fetchIndex = getFetchIndex(str);
        int size = fetchADByKey.size();
        int i = fetchIndex % size;
        Tree tag = Timber.tag("AD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("key:");
        stringBuilder.append(str);
        stringBuilder.append(" adCount:");
        stringBuilder.append(size);
        stringBuilder.append(" fetchCount:");
        stringBuilder.append(fetchIndex);
        stringBuilder.append(" curFetchIndex:");
        stringBuilder.append(i);
        tag.i(stringBuilder.toString(), new Object[0]);
        PBootADs pBootADs = (PBootADs) fetchADByKey.get(i);
        putFetchIndex(str);
        return pBootADs;
    }

    public PBootADs fetchRandomADByKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        str = fetchADByKey(str);
        if (ArrayUtils.isEmpty(str)) {
            return null;
        }
        return (PBootADs) str.get(RandomUtils.nextInt(0, str.size()));
    }

    public PBootADs fetchLocalSplashAD() {
        return new ShowSplashAd().showLoadAd();
    }

    public String convertCommonKey(String str) {
        String str2 = "";
        if (StringUtils.isEmpty(str)) {
            return str2;
        }
        int lastIndexOf = str.lastIndexOf("_");
        if (lastIndexOf == 0) {
            return str2;
        }
        lastIndexOf++;
        return TextUtils.isDigitsOnly(str.substring(lastIndexOf)) ? str.substring(0, lastIndexOf) : str2;
    }

    public List<PBootADs> getHandleAd(List<PBootADs> list) {
        return AdLoader.getInstance().getHandleDataAd(list);
    }

    public void doAdsNavigation(Context context, PBootADs pBootADs) {
        new AdNavigation(context).adNavigation(pBootADs);
    }

    public void doAdRecord(UserWelfareByAd userWelfareByAd) {
        AdLink.userWelfareByAd(userWelfareByAd.getAdvertiseId(), userWelfareByAd.getAdType());
    }

    private int getFetchIndex(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(AdLoader.getInstance().convertAdUserType());
        str = stringBuilder.toString();
        if (this.adFetchMap.containsKey(str)) {
            return ((Integer) this.adFetchMap.get(str)).intValue();
        }
        this.adFetchMap.put(str, Integer.valueOf(0));
        return 0;
    }

    private void putFetchIndex(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(AdLoader.getInstance().convertAdUserType());
        str = stringBuilder.toString();
        this.adFetchMap.put(str, Integer.valueOf((this.adFetchMap.containsKey(str) ? ((Integer) this.adFetchMap.get(str)).intValue() : 0) + 1));
    }

    private void sortBootAd(List<PBootADs> list) {
        if (!ArrayUtils.isEmpty(list)) {
            Collections.sort(list, new Comparator<PBootADs>() {
                public int compare(PBootADs pBootADs, PBootADs pBootADs2) {
                    int orderNum = pBootADs.getOrderNum() - pBootADs2.getOrderNum();
                    return orderNum == 0 ? -((int) (pBootADs.getShelfTime() - pBootADs2.getShelfTime())) : orderNum;
                }
            });
        }
    }

    public void doRefreshNotice() {
        this.mADModelService = new ADModelServiceImpl();
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 1200000);
        this.mTimerHandler.setExecTimerListener(new ExecTimerListener() {
            public /* synthetic */ void autoFinish() {
                -CC.$default$autoFinish(this);
            }

            public void execInterval(int i) {
                ADBizServiceImpl.this.mADModelService.loadSelectNotice(ADBizServiceImpl.this.composeNewIO(), new NetModelCallback() {
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.-CC.$default$onError(this, th);
                    }

                    public void onFail(String str) {
                    }

                    public void onSuccess(Object obj) {
                        EventBus.getDefault().post(Integer.valueOf(1), MAIN.REFRESH_TIMBER_NOTICE_DATA);
                    }
                });
            }
        });
        this.mTimerHandler.startTime(1200000);
    }
}
