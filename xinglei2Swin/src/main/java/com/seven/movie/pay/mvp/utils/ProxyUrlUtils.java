package com.seven.movie.pay.mvp.utils;

import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.api.Constants;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;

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
        String str2 = "PROXY_PAY";
        if (PROXY_LIVE_S.equals(str)) {
            RetrofitUrlManager.getInstance().putDomain(str2, LiveConfig.getLiveConfig().getAgentApiDomain());
        } else if (PROXY_VIP_S.equals(str) != null) {
            RetrofitUrlManager.getInstance().putDomain(str2, ChannelInfoMgr.getProxyCustomerUrl());
        }
    }

    public static String getPayUrl(String str) {
        if (PROXY_LIVE_S.equals(str)) {
            return "paylive_flag_proxy";
        }
        return PROXY_VIP_S.equals(str) != null ? "payvip_flag_proxy" : "";
    }

    public static String getOrderUrl(String str) {
        if (PROXY_LIVE_S.equals(str)) {
            return "orderlive_flag_proxy";
        }
        return PROXY_VIP_S.equals(str) != null ? "ordervip_flag_proxy" : "";
    }

    public static String getPathFlag(String str) {
        if (PROXY_LIVE_S.equals(str)) {
            return Constants.PATH_LIVE_PROXY;
        }
        return PROXY_VIP_S.equals(str) != null ? Constants.PATH_VIP_PROXY : "";
    }

    public static int changeType(String str) {
        return str.equals("1") != null ? 2 : 1;
    }

    public static void setPayDomain(int i) {
        String str = "PROXY_PAY";
        if (i == 1) {
            RetrofitUrlManager.getInstance().putDomain(str, ChannelInfoMgr.getProxyCustomerUrl());
        } else if (i == 2) {
            RetrofitUrlManager.getInstance().putDomain(str, LiveConfig.getLiveConfig().getAgentApiDomain());
        }
    }

    public static void setOrderDomain(int i) {
        String str = "PROXY_ORDER";
        if (i == 1) {
            RetrofitUrlManager.getInstance().putDomain(str, ChannelInfoMgr.getProxyCustomerUrl());
        } else if (i == 2) {
            RetrofitUrlManager.getInstance().putDomain(str, LiveConfig.getLiveConfig().getAgentApiDomain());
        }
    }

    public static void setMatchDomain(int i, String str) {
        String str2 = "PROXY_MATCH";
        if (i == 1) {
            RetrofitUrlManager.getInstance().putDomain(str2, str);
        } else if (i == 2) {
            RetrofitUrlManager.getInstance().putDomain(str2, str);
        }
    }
}
