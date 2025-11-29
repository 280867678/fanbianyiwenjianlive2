package com.mh.webappStart.util.sensor;

import com.alipay.sdk.util.i;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;

public class SensorUtil {
    public static int getSensorDelayValue(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getSensorDelayValue: ");
        stringBuilder.append(str);
        Logger.i("SensorUtil", stringBuilder.toString());
        if (str == null) {
            return 3;
        }
        Object obj = -1;
        int hashCode = str.hashCode();
        if (hashCode != -1039745817) {
            if (hashCode != 3732) {
                if (hashCode == 3165170) {
                    if (str.equals(OpenInstallDataUtils.GAME) != null) {
                        obj = 1;
                    }
                }
            } else if (str.equals("ui") != null) {
                obj = null;
            }
        } else if (str.equals("normal") != null) {
            obj = 2;
        }
        if (obj == null) {
            return 2;
        }
        if (obj != 1) {
            return obj != 2 ? 3 : 3;
        } else {
            return 1;
        }
    }

    public static String getAccuracyEnumString(int i) {
        if (i == -1) {
            return "no-contact";
        }
        if (i == 0) {
            return "unreliable";
        }
        if (i == 1) {
            return "low";
        }
        if (i == 2) {
            return "medium";
        }
        if (i == 3) {
            return "high";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknow ${");
        stringBuilder.append(i);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }
}
