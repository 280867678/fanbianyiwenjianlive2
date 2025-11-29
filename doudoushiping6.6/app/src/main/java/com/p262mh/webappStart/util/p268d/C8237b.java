package com.p262mh.webappStart.util.p268d;

import com.alipay.sdk.util.C2794j;
import com.gen.p172mh.webapps.utils.Logger;

/* renamed from: com.mh.webappStart.util.d.b */
/* loaded from: classes4.dex */
public class C8237b {
    /* renamed from: a */
    public static int m43374a(String str) {
        Logger.m51440i("SensorUtil", "getSensorDelayValue: " + str);
        if (str == null) {
            return 3;
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -1039745817) {
            if (hashCode != 3732) {
                if (hashCode == 3165170 && str.equals("game")) {
                    c = 1;
                }
            } else if (str.equals("ui")) {
                c = 0;
            }
        } else if (str.equals("normal")) {
            c = 2;
        }
        if (c == 0) {
            return 2;
        }
        if (c == 1) {
            return 1;
        }
        if (c != 2) {
        }
        return 3;
    }

    /* renamed from: a */
    public static String m43375a(int i) {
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
        return "unknow ${" + i + C2794j.f5766d;
    }
}
