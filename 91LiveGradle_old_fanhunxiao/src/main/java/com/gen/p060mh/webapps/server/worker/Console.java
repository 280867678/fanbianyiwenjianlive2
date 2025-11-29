package com.gen.p060mh.webapps.server.worker;

import com.eclipsesource.p057v8.Releasable;
import com.gen.p060mh.webapps.utils.Logger;

/* renamed from: com.gen.mh.webapps.server.worker.Console */
public class Console {
    public void log(Object obj) {
        Logger.m1712i("[INFO] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
    }

    public void error(Object obj) {
        Logger.m1710e("[ERROR] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
        throw new RuntimeException("");
    }

    public void error1(Object obj, Object obj2) {
        Logger.m1710e("[ERROR1] ", obj.toString());
        Logger.m1710e("[ERROR1] ", obj2.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
        throw new RuntimeException("");
    }

    public void warn(Object obj) {
        Logger.m1716w("[WARN] ", obj.toString());
        if (obj instanceof Releasable) {
            ((Releasable) obj).release();
        }
    }
}
