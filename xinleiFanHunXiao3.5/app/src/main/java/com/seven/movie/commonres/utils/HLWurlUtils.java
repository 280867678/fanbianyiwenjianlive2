package com.seven.movie.commonres.utils;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class HLWurlUtils {
    public static HashMap<String, String> getParameterMap() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("t", sessionUser.getInvitationCode());
        hashMap.put("a", ClientIdentity.getDefault().getChannel());
        hashMap.put("b", SessionManager.getDefault().getSessionBrand().getId() + "");
        return hashMap;
    }

    public static String getUrl(String str) {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        if (str.contains("?")) {
            return str + "&t=" + StringUtils.emptyString(sessionUser.getInvitationCode()) + "&a=" + StringUtils.emptyString(ClientIdentity.getDefault().getChannel()) + "&b=" + sessionBrand.getId() + "&time=" + System.currentTimeMillis();
        }
        return str + "?t=" + StringUtils.emptyString(sessionUser.getInvitationCode()) + "&a=" + StringUtils.emptyString(ClientIdentity.getDefault().getChannel()) + "&b=" + sessionBrand.getId() + "&time=" + System.currentTimeMillis();
    }

    public static String getWebSiteUrl() {
        return getUrl(SessionManager.getDefault().getSessionBrand().getH5Url());
    }

    public static String getCommunityWebSiteUrl(int i) {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        return getUrl(sessionBrand.getH5Url()) + "&c=10&p=" + Integer.toHexString(i) + "&s=0";
    }

    public static String getSmallGameUrl(String str) {
        try {
            if (str.contains("?")) {
                return str + "&invitationCode=" + StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()) + "&downUrl=" + URLEncoder.encode(getUrl(SessionManager.getDefault().getSessionBrand().getH5DownUrl() + "/game.html"), "UTF-8");
            }
            return str + "?invitationCode=" + StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()) + "&downUrl=" + URLEncoder.encode(getUrl(SessionManager.getDefault().getSessionBrand().getH5DownUrl() + "/game.html"), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getSmallGameUrlWithApplets(String str) {
        try {
            String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.APPLETS_TOKEN);
            if (str.contains("?")) {
                return str + "&token=" + StringUtils.emptyString(commonCache) + "&downUrl=" + URLEncoder.encode(getUrl(SessionManager.getDefault().getSessionBrand().getH5DownUrl() + "/game.html"), "UTF-8");
            }
            return str + "?token=" + StringUtils.emptyString(commonCache) + "&downUrl=" + URLEncoder.encode(getUrl(SessionManager.getDefault().getSessionBrand().getH5DownUrl() + "/game.html"), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
