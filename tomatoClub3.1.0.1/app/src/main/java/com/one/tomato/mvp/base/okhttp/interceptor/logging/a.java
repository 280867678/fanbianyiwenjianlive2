package com.one.tomato.mvp.base.okhttp.interceptor.logging;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: I.java */
/* loaded from: classes.dex */
class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i, String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (i != 4) {
            logger.log(Level.WARNING, str2);
        } else {
            logger.log(Level.INFO, str2);
        }
    }
}
