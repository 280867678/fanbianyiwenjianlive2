package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.UncheckedCallable;
import com.facebook.stetho.common.Util;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;

public abstract class Descriptor<E> implements NodeDescriptor<E> {
    private Descriptor$Host mHost;

    protected Descriptor() {
    }

    final void initialize(Descriptor$Host descriptor$Host) {
        Util.throwIfNull(descriptor$Host);
        Util.throwIfNotNull(this.mHost);
        this.mHost = descriptor$Host;
    }

    final boolean isInitialized() {
        return this.mHost != null;
    }

    protected final Descriptor$Host getHost() {
        return this.mHost;
    }

    public final boolean checkThreadAccess() {
        return getHost().checkThreadAccess();
    }

    public final void verifyThreadAccess() {
        getHost().verifyThreadAccess();
    }

    public final <V> V postAndWait(UncheckedCallable<V> uncheckedCallable) {
        return getHost().postAndWait(uncheckedCallable);
    }

    public final void postAndWait(Runnable runnable) {
        getHost().postAndWait(runnable);
    }

    public final void postDelayed(Runnable runnable, long j) {
        getHost().postDelayed(runnable, j);
    }

    public final void removeCallbacks(Runnable runnable) {
        getHost().removeCallbacks(runnable);
    }

    protected static Map<String, String> parseSetAttributesAsTextArg(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        Map<String, String> hashMap = new HashMap();
        int length = str.length();
        String str2 = "";
        String str3 = str2;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '=') {
                str2 = stringBuilder.toString();
                stringBuilder.setLength(0);
            } else if (charAt == Typography.quote) {
                if (i != 0) {
                    str3 = stringBuilder.toString();
                    stringBuilder.setLength(0);
                }
                i ^= 1;
            } else if (charAt == ' ' && i == 0) {
                hashMap.put(str2, str3);
            } else {
                stringBuilder.append(charAt);
            }
        }
        if (str2.isEmpty() == null && str3.isEmpty() == null) {
            hashMap.put(str2, str3);
        }
        return hashMap;
    }
}
