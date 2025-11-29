package com.seven.movie.commonsdk;

import timber.log.Timber;
import timber.log.Timber.DebugTree;

public class RunEnv {
    public static final String RUN_ENV_HLW = "hlw";
    public static final String RUN_ENV_HLW2 = "hlw2";
    public static final String RUN_ENV_KB = "kb";
    public static final String RUN_ENV_MD = "md";
    public static final String RUN_ENV_PAOMINA = "paomian";
    public static final String RUN_ENV_YT = "yt";
    private static RunEnv runEnv;
    private boolean isOpenLog = false;

    public boolean isHlw() {
        return true;
    }

    public boolean isHlw2() {
        return false;
    }

    public boolean isKb() {
        return false;
    }

    public boolean isMd() {
        return false;
    }

    public boolean isYt() {
        return false;
    }

    public static RunEnv getInstance() {
        if (runEnv == null) {
            runEnv = new RunEnv();
        }
        return runEnv;
    }

    public <T> T fetchMultiBrandCtl(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x001e }
        r0.<init>();	 Catch:{ Exception -> 0x001e }
        r0.append(r3);	 Catch:{ Exception -> 0x001e }
        r1 = ".mvp.model.api.HMultiBrandCtl";	 Catch:{ Exception -> 0x001e }
        r0.append(r1);	 Catch:{ Exception -> 0x001e }
        r0 = r0.toString();	 Catch:{ Exception -> 0x001e }
        r0 = com.seven.movie.commonsdk.utils.ReflectUtils.reflect(r0);	 Catch:{ Exception -> 0x001e }
        r0 = r0.newInstance();	 Catch:{ Exception -> 0x001e }
        r3 = r0.get();	 Catch:{ Exception -> 0x001e }
        goto L_0x003b;
    L_0x001e:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r3);
        r3 = ".mvp.model.api.MultiBrandCtl";
        r0.append(r3);
        r3 = r0.toString();
        r3 = com.seven.movie.commonsdk.utils.ReflectUtils.reflect(r3);
        r3 = r3.newInstance();
        r3 = r3.get();
    L_0x003b:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.RunEnv.fetchMultiBrandCtl(java.lang.String):T");
    }

    public boolean isOpenLog() {
        return this.isOpenLog;
    }

    public void setOpenLog(boolean z) {
        this.isOpenLog = z;
    }

    public void openLog() {
        if (!this.isOpenLog) {
            Timber.plant(new DebugTree());
            this.isOpenLog = true;
        }
    }
}
