package com.seven.movie.pay.mvp.model.api;

import com.eclipsesource.v8.Platform;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.model.BaseDao;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.Constants;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.pay.mvp.model.entity.proxy.CreateOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.MatchOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.OrderInfoResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.ProxyRechargeBase;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Random;

public class ProxyDao extends BaseDao {
    public static final String SOURCE = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public ProxyDao(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public static String getOrderId() {
        Random random = new Random();
        int length = ((30 - Long.toString((long) SessionManager.getDefault().getSessionUser().getUserId()).length()) - 13) - 2;
        String str = "";
        for (int i = 0; i < length; i++) {
            int nextInt = random.nextInt(62);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(SOURCE.substring(nextInt, nextInt + 1));
            str = stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(SessionManager.getDefault().getSessionUser().getUserId());
        stringBuilder2.append(System.currentTimeMillis());
        return stringBuilder2.toString();
    }

    public Observable<CreateOrderResponse> createOrder(String str, int i, String str2) {
        HashMap hashMap = new HashMap();
        String str3 = "merchant";
        if (str.contains(Constants.PATH_VIP_PROXY)) {
            hashMap.put(str3, ChannelInfoMgr.getMerchantId());
        } else if (str.contains(Constants.PATH_LIVE_PROXY)) {
            hashMap.put(str3, SessionManager.getDefault().getAgentMerchantId());
        }
        hashMap.put("orderid", getOrderId());
        hashMap.put("money", Integer.valueOf(i));
        hashMap.put("methed", Integer.valueOf(1));
        hashMap.put("paytype", "alipay,bank,wx");
        i = "";
        hashMap.put("callback_url", i);
        hashMap.put("last_orderid", str2);
        str2 = new HashMap();
        str2.put("userid", Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        str2.put("realname", SessionManager.getDefault().getSessionUser().getNickName());
        str2.put("ip", "127.1.1.0");
        str2.put("deviceid", SessionManager.getDefault().getUUId());
        str2.put("platform", Platform.ANDROID);
        str2.put("mobilephone", i);
        str2.put("email", i);
        hashMap.put("info", str2);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).createOrder(str, hashMap);
    }

    public Observable<ProxyRechargeBase> isOrderNewInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("merchant", ChannelInfoMgr.getMerchantId());
        hashMap.put("userid", Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).isOrderNewInfo(hashMap);
    }

    public Observable<OrderInfoResponse> orderList(String str) {
        HashMap hashMap = new HashMap();
        String str2 = "merchant";
        if (str.contains(Constants.PATH_VIP_PROXY)) {
            hashMap.put(str2, ChannelInfoMgr.getMerchantId());
        } else if (str.contains(Constants.PATH_LIVE_PROXY)) {
            hashMap.put(str2, SessionManager.getDefault().getAgentMerchantId());
        }
        hashMap.put("userid", Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).orderList(str, hashMap);
    }

    public Observable<MatchOrderResponse> matchOrderResult(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).matchOrderResult(str);
    }

    public Observable<String> cancelOrder(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).cancelOrder(str);
    }

    public Observable<BaseRep<VIPListInfop>> getVIPInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getVipInfo(new BaseReq());
    }
}
