package com.seven.movie.pay.mvp.model.api;

import com.eclipsesource.p029v8.Platform;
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

/* loaded from: classes2.dex */
public class ProxyDao extends BaseDao {
    public static final String SOURCE = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public ProxyDao(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public static String getOrderId() {
        Random random = new Random();
        int length = ((30 - Long.toString(SessionManager.getDefault().getSessionUser().getUserId()).length()) - 13) - 2;
        String str = "";
        for (int i = 0; i < length; i++) {
            int nextInt = random.nextInt(62);
            str = str + SOURCE.substring(nextInt, nextInt + 1);
        }
        return str + SessionManager.getDefault().getSessionUser().getUserId() + System.currentTimeMillis();
    }

    public Observable<CreateOrderResponse> createOrder(String str, int i, String str2) {
        HashMap hashMap = new HashMap();
        if (str.contains(Constants.PATH_VIP_PROXY)) {
            hashMap.put("merchant", ChannelInfoMgr.getMerchantId());
        } else if (str.contains(Constants.PATH_LIVE_PROXY)) {
            hashMap.put("merchant", SessionManager.getDefault().getAgentMerchantId());
        }
        hashMap.put("orderid", getOrderId());
        hashMap.put("money", Integer.valueOf(i));
        hashMap.put("methed", 1);
        hashMap.put("paytype", "alipay,bank,wx");
        hashMap.put("callback_url", "");
        hashMap.put("last_orderid", str2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("userid", Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        hashMap2.put("realname", SessionManager.getDefault().getSessionUser().getNickName());
        hashMap2.put("ip", "127.1.1.0");
        hashMap2.put("deviceid", SessionManager.getDefault().getUUId());
        hashMap2.put("platform", Platform.ANDROID);
        hashMap2.put("mobilephone", "");
        hashMap2.put("email", "");
        hashMap.put("info", hashMap2);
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
        if (str.contains(Constants.PATH_VIP_PROXY)) {
            hashMap.put("merchant", ChannelInfoMgr.getMerchantId());
        } else if (str.contains(Constants.PATH_LIVE_PROXY)) {
            hashMap.put("merchant", SessionManager.getDefault().getAgentMerchantId());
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
