package com.amazonaws;

import java.util.Map;

/* loaded from: classes2.dex */
public class ResponseMetadata {

    /* renamed from: a */
    public static final String f5930a = "AWS_REQUEST_ID";

    /* renamed from: b */
    protected final Map<String, String> f5931b;

    public ResponseMetadata(Map<String, String> map) {
        this.f5931b = map;
    }

    public ResponseMetadata(ResponseMetadata responseMetadata) {
        this(responseMetadata.f5931b);
    }

    /* renamed from: a */
    public String m66304a() {
        return this.f5931b.get(f5930a);
    }

    public String toString() {
        Map<String, String> map = this.f5931b;
        return map == null ? "{}" : map.toString();
    }
}
