package com.huawei.hms.framework.network.grs.local;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.huawei.hms.framework.network.grs.local.e */
/* loaded from: classes.dex */
public class C3320e {

    /* renamed from: a */
    public static final Set<String> f15782a = Collections.unmodifiableSet(new HashSet<String>(16) { // from class: com.huawei.hms.framework.network.grs.local.e.1
        {
            add("ser_country");
            add("reg_country");
            add("issue_country");
        }
    });

    /* renamed from: b */
    private static final String f15783b = "e";

    /* renamed from: a */
    public static String m8778a(String str, GrsBaseInfo grsBaseInfo) {
        if (TextUtils.isEmpty(str)) {
            Logger.m8952w(f15783b, "routeBy must be not empty string or null.");
            return null;
        } else if (!"no_route".equals(str) && !"unconditional".equals(str)) {
            return m8777b(str, grsBaseInfo);
        } else {
            Logger.m8954v(f15783b, "routeBy equals NO_ROUTE_POLICY");
            return "no_route_country";
        }
    }

    /* renamed from: b */
    private static String m8777b(String str, GrsBaseInfo grsBaseInfo) {
        String[] split;
        String serCountry = grsBaseInfo.getSerCountry();
        String regCountry = grsBaseInfo.getRegCountry();
        String issueCountry = grsBaseInfo.getIssueCountry();
        for (String str2 : str.split(">")) {
            if (f15782a.contains(str2.trim())) {
                if ("ser_country".equals(str2.trim()) && !TextUtils.isEmpty(serCountry)) {
                    return serCountry;
                }
                if ("reg_country".equals(str2.trim()) && !TextUtils.isEmpty(regCountry)) {
                    return regCountry;
                }
                if ("issue_country".equals(str2.trim()) && !TextUtils.isEmpty(issueCountry)) {
                    return issueCountry;
                }
            }
        }
        return "";
    }
}
