package com.gen.p031mh.webapps.server.worker;

import com.eclipsesource.p029v8.Releasable;
import com.gen.p031mh.webapps.utils.Logger;

/* renamed from: com.gen.mh.webapps.server.worker.Console */
/* loaded from: classes6.dex */
public class Console {
    public void log(Object obj) {
        Logger.m1660i("[INFO] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
    }

    public void error(Object obj) {
        Logger.m1662e("[ERROR] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
        throw new RuntimeException("");
    }

    public void error1(Object obj, Object obj2) {
        Logger.m1662e("[ERROR1] ", obj.toString());
        Logger.m1662e("[ERROR1] ", obj2.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
        throw new RuntimeException("");
    }

    public void warn(Object obj) {
        Logger.m1656w("[WARN] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
    }
}
