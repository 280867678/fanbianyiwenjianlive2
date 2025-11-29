package com.alibaba.android.arouter.utils;

import java.util.Map;

public class MapUtils {
    public static boolean isNotEmpty(Map<?, ?> map) {
        return isEmpty(map) ^ 1;
    }

    public static boolean isEmpty(Map<?, ?> map) {
        if (map != null) {
            if (map.isEmpty() == null) {
                return null;
            }
        }
        return true;
    }
}
