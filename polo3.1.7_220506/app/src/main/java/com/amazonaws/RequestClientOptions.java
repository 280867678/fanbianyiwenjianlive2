package com.amazonaws;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class RequestClientOptions {

    /* renamed from: a */
    public final Map<Marker, String> f246a = new EnumMap(Marker.class);

    /* loaded from: classes.dex */
    public enum Marker {
        USER_AGENT
    }

    /* renamed from: a */
    public String m21449a(Marker marker) {
        return this.f246a.get(marker);
    }

    /* renamed from: a */
    public void m21448a(Marker marker, String str) {
        this.f246a.put(marker, str);
    }

    /* renamed from: a */
    public void m21447a(String str) {
        String str2 = this.f246a.get(Marker.USER_AGENT);
        if (str2 == null) {
            str2 = "";
        }
        m21448a(Marker.USER_AGENT, m21446a(str2, str));
    }

    /* renamed from: a */
    public final String m21446a(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str + ConstantUtils.PLACEHOLDER_STR_ONE + str2;
    }
}
