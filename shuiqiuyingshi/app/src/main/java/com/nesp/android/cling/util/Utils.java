package com.nesp.android.cling.util;

import com.kwad.sdk.core.response.model.SdkConfigData;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes6.dex */
public class Utils {
    public static boolean isNull(Object obj) {
        return obj == null;
    }

    public static boolean isNotNull(Object obj) {
        return !isNull(obj);
    }

    public static String getStringTime(int i) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.getDefault());
        int i2 = i / 1000;
        int i3 = i2 % 60;
        int i4 = i2 / SdkConfigData.DEFAULT_REQUEST_INTERVAL;
        sb.setLength(0);
        return formatter.format("%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf((i2 / 60) % 60), Integer.valueOf(i3)).toString();
    }

    public static int getIntTime(String str) {
        if (isNull(str)) {
            return 0;
        }
        String[] split = str.split(":");
        if (split.length >= 3) {
            return ((Integer.valueOf(split[0]).intValue() * SdkConfigData.DEFAULT_REQUEST_INTERVAL) + (Integer.valueOf(split[1]).intValue() * 60) + Integer.valueOf(split[2]).intValue()) * 1000;
        }
        return 0;
    }
}
