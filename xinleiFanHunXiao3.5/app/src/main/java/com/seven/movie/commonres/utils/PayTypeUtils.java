package com.seven.movie.commonres.utils;

import java.util.List;

/* loaded from: classes10.dex */
public class PayTypeUtils {
    public static boolean isPay(List<String> list) {
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equals("ALIPAY") || list.get(i).equals("WECHAT")) {
                    return true;
                }
            }
        }
        return false;
    }
}
