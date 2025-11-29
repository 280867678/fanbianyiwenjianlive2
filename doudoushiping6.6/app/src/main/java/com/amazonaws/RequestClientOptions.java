package com.amazonaws;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class RequestClientOptions {

    /* renamed from: a */
    public static final int f5924a = 131073;

    /* renamed from: b */
    private static final int f5925b = 17;

    /* renamed from: c */
    private final Map<Marker, String> f5926c = new EnumMap(Marker.class);

    /* loaded from: classes2.dex */
    public enum Marker {
        USER_AGENT
    }

    @Deprecated
    /* renamed from: a */
    public String m66312a() {
        return m66311a(Marker.USER_AGENT);
    }

    /* renamed from: a */
    public String m66311a(Marker marker) {
        return this.f5926c.get(marker);
    }

    /* renamed from: a */
    public void m66310a(Marker marker, String str) {
        this.f5926c.put(marker, str);
    }

    @Deprecated
    /* renamed from: a */
    public void m66309a(String str) {
        m66307b(str);
    }

    /* renamed from: b */
    public void m66307b(String str) {
        String str2 = this.f5926c.get(Marker.USER_AGENT);
        if (str2 == null) {
            str2 = "";
        }
        m66310a(Marker.USER_AGENT, m66308a(str2, str));
    }

    /* renamed from: a */
    private String m66308a(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str + ConstantUtils.PLACEHOLDER_STR_ONE + str2;
    }
}
