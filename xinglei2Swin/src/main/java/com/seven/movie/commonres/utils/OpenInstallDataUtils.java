package com.seven.movie.commonres.utils;

import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import com.common.use.util.StringUtils;
import org.json.JSONObject;

public class OpenInstallDataUtils {
    public static final String GAME = "game";

    public static String getInvitationNewCode(String str) {
        String str2 = "";
        if (str == null) {
            return str2;
        }
        try {
            return (String) new JSONObject(str).get("t");
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public static String getInvitationAppKey(String str) {
        String str2 = "";
        try {
            return !TextUtils.isEmpty(str) ? (String) new JSONObject(str).get("a") : str2;
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public static String getInvitationGameMode(String str) {
        String str2 = "";
        if (str == null) {
            return str2;
        }
        try {
            return (String) new JSONObject(str).get("mode");
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public static boolean isGame(String str) {
        return getInvitationGameMode(str).equals(GAME) != null ? true : null;
    }

    public static String getAppKey(String str) {
        return getValue(str, "a");
    }

    public static String getInvitationCode(String str) {
        return getValue(str, "t");
    }

    public static String getBandId(String str) {
        return getValue(str, "b");
    }

    public static String getValue(String str, String str2) {
        str = str.split(a.b);
        if (str != null && str.length > 0) {
            for (String split : str) {
                String[] split2 = split.split("=");
                if (split2 != null && split2.length > 1 && StringUtils.emptyString(split2[0]).equals(StringUtils.emptyString(str2))) {
                    return StringUtils.emptyString(split2[1]);
                }
            }
        }
        return "";
    }
}
