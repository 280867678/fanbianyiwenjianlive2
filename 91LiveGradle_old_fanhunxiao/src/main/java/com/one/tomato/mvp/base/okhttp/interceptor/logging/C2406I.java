package com.one.tomato.mvp.base.okhttp.interceptor.logging;

import java.util.logging.Level;
import java.util.logging.Logger;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.base.okhttp.interceptor.logging.I */
public class C2406I {
    static void log(int i, String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (i != 4) {
            logger.log(Level.WARNING, str2);
        } else {
            logger.log(Level.INFO, str2);
        }
    }
}
