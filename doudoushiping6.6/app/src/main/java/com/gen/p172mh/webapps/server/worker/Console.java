package com.gen.p172mh.webapps.server.worker;

import com.eclipsesource.p157v8.Releasable;
import com.gen.p172mh.webapps.utils.Logger;

/* renamed from: com.gen.mh.webapps.server.worker.Console */
/* loaded from: classes4.dex */
public class Console {
    public void log(Object obj) {
        Logger.m51440i("[INFO] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
    }

    public void error(Object obj) {
        Logger.m51442e("[ERROR] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
        throw new RuntimeException("");
    }

    public void error1(Object obj, Object obj2) {
        Logger.m51442e("[ERROR1] ", obj.toString());
        Logger.m51442e("[ERROR1] ", obj2.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
        throw new RuntimeException("");
    }

    public void warn(Object obj) {
        Logger.m51436w("[WARN] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
    }
}
