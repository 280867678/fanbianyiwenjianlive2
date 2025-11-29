package com.common.use.delayclick;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class AntiShake {
    private static LimitQueue<OneClick> queue = new LimitQueue<>(10);

    public static boolean check(Object obj) {
        String str;
        if (obj == null) {
            str = Thread.currentThread().getStackTrace()[2].getMethodName();
        } else {
            str = obj.toString();
        }
        Iterator<OneClick> it2 = queue.getArrayList().iterator();
        while (it2.hasNext()) {
            OneClick next = it2.next();
            if (next.getMethodName().equals(str)) {
                return next.check();
            }
        }
        OneClick oneClick = new OneClick(str);
        queue.offer(oneClick);
        return oneClick.check();
    }
}
