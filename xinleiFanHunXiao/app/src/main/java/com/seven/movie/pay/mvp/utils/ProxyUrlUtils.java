package com.seven.movie.pay.mvp.utils;

import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.api.Constants;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;

/* loaded from: classes2.dex */
public class ProxyUrlUtils {
    public static int PROXY_LIVE = 2;
    public static String PROXY_LIVE_S = "1";
    public static int PROXY_VIP = 1;
    public static String PROXY_VIP_S = "2";

    public static String getOrderUrl(int i) {
        return i == 1 ? "ordervip_flag_proxy" : i == 2 ? "orderlive_flag_proxy" : "";
    }

    public static String getPathFlag(int i) {
        return i == 1 ? Constants.PATH_VIP_PROXY : i == 2 ? Constants.PATH_LIVE_PROXY : "";
    }

    public static String getPayUrl(int i) {
        return i == 1 ? "payvip_flag_proxy" : i == 2 ? "paylive_flag_proxy" : "";
    }

    public static void setPayDomain(String str) {
        if (PROXY_LIVE_S.equals(str)) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_PAY", LiveConfig.getLiveConfig().getAgentApiDomain());
        } else if (PROXY_VIP_S.equals(str)) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_PAY", ChannelInfoMgr.getProxyCustomerUrl());
        }
    }

    public static String getPayUrl(String str) {
        return PROXY_LIVE_S.equals(str) ? "paylive_flag_proxy" : PROXY_VIP_S.equals(str) ? "payvip_flag_proxy" : "";
    }

    public static String getOrderUrl(String str) {
        return PROXY_LIVE_S.equals(str) ? "orderlive_flag_proxy" : PROXY_VIP_S.equals(str) ? "ordervip_flag_proxy" : "";
    }

    public static String getPathFlag(String str) {
        return PROXY_LIVE_S.equals(str) ? Constants.PATH_LIVE_PROXY : PROXY_VIP_S.equals(str) ? Constants.PATH_VIP_PROXY : "";
    }

    public static int changeType(String str) {
        return str.equals("1") ? 2 : 1;
    }

    public static void setPayDomain(int i) {
        if (i == 1) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_PAY", ChannelInfoMgr.getProxyCustomerUrl());
        } else if (i == 2) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_PAY", LiveConfig.getLiveConfig().getAgentApiDomain());
        }
    }

    public static void setOrderDomain(int i) {
        if (i == 1) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_ORDER", ChannelInfoMgr.getProxyCustomerUrl());
        } else if (i == 2) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_ORDER", LiveConfig.getLiveConfig().getAgentApiDomain());
        }
    }

    public static void setMatchDomain(int i, String str) {
        if (i == 1) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_MATCH", str);
        } else if (i == 2) {
            RetrofitUrlManager.getInstance().putDomain("PROXY_MATCH", str);
        }
    }
}
