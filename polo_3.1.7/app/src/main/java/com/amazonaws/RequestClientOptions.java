package com.amazonaws;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class RequestClientOptions {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Marker, String> f102a = new EnumMap(Marker.class);

    /* loaded from: classes.dex */
    public enum Marker {
        USER_AGENT
    }

    public String a(Marker marker) {
        return this.f102a.get(marker);
    }

    public void a(Marker marker, String str) {
        this.f102a.put(marker, str);
    }

    public void a(String str) {
        String str2 = this.f102a.get(Marker.USER_AGENT);
        if (str2 == null) {
            str2 = "";
        }
        a(Marker.USER_AGENT, a(str2, str));
    }

    public final String a(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str + ConstantUtils.PLACEHOLDER_STR_ONE + str2;
    }
}
