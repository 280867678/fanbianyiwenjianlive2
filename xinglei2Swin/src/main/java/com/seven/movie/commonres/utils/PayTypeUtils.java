package com.seven.movie.commonres.utils;

import java.util.List;

public class PayTypeUtils {
    public static boolean isPay(List<String> list) {
        if (list != null) {
            if (list.size() != 0) {
                int i = 0;
                while (i < list.size()) {
                    if (!((String) list.get(i)).equals("ALIPAY")) {
                        if (!((String) list.get(i)).equals("WECHAT")) {
                            i++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
