package com.slzhibo.library.utils.litepal.util;

import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.LitePalApplication;
import com.slzhibo.library.utils.litepal.util.Const.Config;

public class SharedUtil {
    private static final String LITEPAL_PREPS = "local_litepal_prefs";
    private static final String VERSION = "litepal_version";

    public static void updateVersion(String str, int i) {
        Editor edit = LitePalApplication.getContext().getSharedPreferences(LITEPAL_PREPS, 0).edit();
        if (TextUtils.isEmpty(str)) {
            edit.putInt(VERSION, i);
        } else {
            CharSequence charSequence = Config.DB_NAME_SUFFIX;
            if (str.endsWith(charSequence)) {
                str = str.replace(charSequence, "");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("litepal_version_");
            stringBuilder.append(str);
            edit.putInt(stringBuilder.toString(), i);
        }
        edit.apply();
    }

    public static int getLastVersion(String str) {
        SharedPreferences sharedPreferences = LitePalApplication.getContext().getSharedPreferences(LITEPAL_PREPS, 0);
        if (TextUtils.isEmpty(str)) {
            return sharedPreferences.getInt(VERSION, 0);
        }
        CharSequence charSequence = Config.DB_NAME_SUFFIX;
        if (str.endsWith(charSequence)) {
            str = str.replace(charSequence, "");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("litepal_version_");
        stringBuilder.append(str);
        return sharedPreferences.getInt(stringBuilder.toString(), 0);
    }

    public static void removeVersion(String str) {
        Editor edit = LitePalApplication.getContext().getSharedPreferences(LITEPAL_PREPS, 0).edit();
        if (TextUtils.isEmpty(str)) {
            edit.remove(VERSION);
        } else {
            CharSequence charSequence = Config.DB_NAME_SUFFIX;
            if (str.endsWith(charSequence)) {
                str = str.replace(charSequence, "");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("litepal_version_");
            stringBuilder.append(str);
            edit.remove(stringBuilder.toString());
        }
        edit.apply();
    }
}
