package org.slf4j;

import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMDCBinder;
import org.slf4j.spi.MDCAdapter;

/* loaded from: classes3.dex */
public class MDC {

    /* renamed from: a */
    public static MDCAdapter f44425a;

    static {
        try {
            f44425a = StaticMDCBinder.SINGLETON.getMDCA();
        } catch (Exception e) {
            Util.m264a("MDC binding unsuccessful.", e);
        } catch (NoClassDefFoundError e2) {
            f44425a = new NOPMDCAdapter();
            String message = e2.getMessage();
            if (message == null || message.indexOf("StaticMDCBinder") == -1) {
                throw e2;
            }
            Util.m265a("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            Util.m265a("Defaulting to no-operation MDCAdapter implementation.");
            Util.m265a("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        }
    }
}
