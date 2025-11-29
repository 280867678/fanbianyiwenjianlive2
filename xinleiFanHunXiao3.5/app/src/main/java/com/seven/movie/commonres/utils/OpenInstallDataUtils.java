package com.seven.movie.commonres.utils;

import android.text.TextUtils;
import com.alipay.sdk.sys.C1031a;
import com.common.use.util.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class OpenInstallDataUtils {
    public static final String GAME = "game";

    public static String getInvitationNewCode(String str) {
        if (str == null) {
            return "";
        }
        try {
            return (String) new JSONObject(str).get("t");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getInvitationAppKey(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return (String) new JSONObject(str).get("a");
            }
            return "";
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getInvitationGameMode(String str) {
        if (str == null) {
            return "";
        }
        try {
            return (String) new JSONObject(str).get("mode");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean isGame(String str) {
        return getInvitationGameMode(str).equals(GAME);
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
        String[] split = str.split(C1031a.f565b);
        if (split == null || split.length <= 0) {
            return "";
        }
        for (String str3 : split) {
            String[] split2 = str3.split("=");
            if (split2 != null && split2.length > 1 && StringUtils.emptyString(split2[0]).equals(StringUtils.emptyString(str2))) {
                return StringUtils.emptyString(split2[1]);
            }
        }
        return "";
    }
}
