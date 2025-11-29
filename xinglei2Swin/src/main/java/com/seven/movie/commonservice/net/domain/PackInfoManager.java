package com.seven.movie.commonservice.net.domain;

import android.util.Log;
import com.common.use.util.StringUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;

public class PackInfoManager {
    private static String domain;

    public static String getDomain() {
        return domain;
    }

    public static void setDomain(String str) {
        domain = str;
    }

    public static String getLastDomain() {
        return SessionManager.getDefault().getApiUrl();
    }

    public static void initDomain() {
        Object apiUrl = SessionManager.getDefault().getApiUrl();
        if (StringUtils.isEmpty(apiUrl)) {
            Domain domainFromNative = getDomainFromNative();
            if (domainFromNative != null) {
                setGlobalDomain((String) domainFromNative.getAPI_URL().get(0));
            } else {
                return;
            }
        }
        try {
            RetrofitUrlManager.getInstance().setGlobalDomain(apiUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setGlobalDomain(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("----初始化获取全局domain---->");
        stringBuilder.append(str);
        Log.e("---", stringBuilder.toString());
        try {
            if (CheckDomainUtils.needCheckDomain()) {
                SessionManager.getDefault().setApiUrl(str);
                RetrofitUrlManager.getInstance().setGlobalDomain(str);
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public static Domain getDomainFromNative() {
        try {
            String domainStr = SessionManager.getDefault().getDomainStr();
            if (StringUtils.isEmpty(domainStr)) {
                domainStr = domain;
            }
            return convert2Domain(domainStr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Domain convert2Domain(String str) {
        return (Domain) new Gson().fromJson(str, new TypeToken<Domain>() {
        }.getType());
    }
}
