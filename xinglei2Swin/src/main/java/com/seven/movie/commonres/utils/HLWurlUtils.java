package com.seven.movie.commonres.utils;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.net.URLEncoder;
import java.util.HashMap;

public class HLWurlUtils {
    public static HashMap<String, String> getParameterMap() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        HashMap<String, String> hashMap = new HashMap();
        hashMap.put("t", sessionUser.getInvitationCode());
        hashMap.put("a", ClientIdentity.getDefault().getChannel());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SessionManager.getDefault().getSessionBrand().getId());
        stringBuilder.append("");
        hashMap.put("b", stringBuilder.toString());
        return hashMap;
    }

    public static String getUrl(String str) {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        String str2 = "&time=";
        String str3 = "&b=";
        String str4 = "&a=";
        if (str.contains("?")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("&t=");
            stringBuilder.append(StringUtils.emptyString(sessionUser.getInvitationCode()));
            stringBuilder.append(str4);
            stringBuilder.append(StringUtils.emptyString(ClientIdentity.getDefault().getChannel()));
            stringBuilder.append(str3);
            stringBuilder.append(sessionBrand.getId());
            stringBuilder.append(str2);
            stringBuilder.append(System.currentTimeMillis());
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("?t=");
        stringBuilder.append(StringUtils.emptyString(sessionUser.getInvitationCode()));
        stringBuilder.append(str4);
        stringBuilder.append(StringUtils.emptyString(ClientIdentity.getDefault().getChannel()));
        stringBuilder.append(str3);
        stringBuilder.append(sessionBrand.getId());
        stringBuilder.append(str2);
        stringBuilder.append(System.currentTimeMillis());
        return stringBuilder.toString();
    }

    public static String getWebSiteUrl() {
        return getUrl(SessionManager.getDefault().getSessionBrand().getH5Url());
    }

    public static String getCommunityWebSiteUrl(int i) {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getUrl(sessionBrand.getH5Url()));
        stringBuilder.append("&c=10&p=");
        stringBuilder.append(Integer.toHexString(i));
        stringBuilder.append("&s=0");
        return stringBuilder.toString();
    }

    public static String getSmallGameUrl(String str) {
        try {
            String str2 = "UTF-8";
            String str3 = "/game.html";
            String str4 = "&downUrl=";
            StringBuilder stringBuilder;
            if (str.contains("?")) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append("&invitationCode=");
                stringBuilder.append(StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()));
                stringBuilder.append(str4);
                str = new StringBuilder();
                str.append(SessionManager.getDefault().getSessionBrand().getH5DownUrl());
                str.append(str3);
                stringBuilder.append(URLEncoder.encode(getUrl(str.toString()), str2));
                return stringBuilder.toString();
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("?invitationCode=");
            stringBuilder.append(StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()));
            stringBuilder.append(str4);
            str = new StringBuilder();
            str.append(SessionManager.getDefault().getSessionBrand().getH5DownUrl());
            str.append(str3);
            stringBuilder.append(URLEncoder.encode(getUrl(str.toString()), str2));
            return stringBuilder.toString();
        } catch (String str5) {
            str5.printStackTrace();
            return "";
        }
    }

    public static String getSmallGameUrlWithApplets(String str) {
        try {
            String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.APPLETS_TOKEN);
            String str2 = "UTF-8";
            String str3 = "/game.html";
            String str4 = "&downUrl=";
            StringBuilder stringBuilder;
            if (str.contains("?")) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append("&token=");
                stringBuilder.append(StringUtils.emptyString(commonCache));
                stringBuilder.append(str4);
                str = new StringBuilder();
                str.append(SessionManager.getDefault().getSessionBrand().getH5DownUrl());
                str.append(str3);
                stringBuilder.append(URLEncoder.encode(getUrl(str.toString()), str2));
                return stringBuilder.toString();
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("?token=");
            stringBuilder.append(StringUtils.emptyString(commonCache));
            stringBuilder.append(str4);
            str = new StringBuilder();
            str.append(SessionManager.getDefault().getSessionBrand().getH5DownUrl());
            str.append(str3);
            stringBuilder.append(URLEncoder.encode(getUrl(str.toString()), str2));
            return stringBuilder.toString();
        } catch (String str5) {
            str5.printStackTrace();
            return "";
        }
    }
}
