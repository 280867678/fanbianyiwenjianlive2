package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.fasterxml.jackson.annotation.AbstractC4765z;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.sensorsdata.analytics.android.sdk.AopConstants;

/* loaded from: classes3.dex */
public enum JsonValueFormat {
    COLOR(C6639b.f21530z),
    DATE("date"),
    DATE_TIME("date-time"),
    EMAIL("email"),
    HOST_NAME("host-name"),
    IP_ADDRESS("ip-address"),
    IPV6("ipv6"),
    PHONE("phone"),
    REGEX("regex"),
    STYLE(C6639b.f21512h),
    TIME(AopConstants.TIME_KEY),
    URI("uri"),
    UTC_MILLISEC("utc-millisec");
    
    private final String _desc;

    JsonValueFormat(String str) {
        this._desc = str;
    }

    @Override // java.lang.Enum
    @AbstractC4765z
    public String toString() {
        return this._desc;
    }
}
