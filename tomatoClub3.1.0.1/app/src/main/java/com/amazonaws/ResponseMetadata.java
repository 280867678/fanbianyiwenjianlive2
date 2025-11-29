package com.amazonaws;

import java.util.Map;

/* loaded from: classes.dex */
public class ResponseMetadata {
    protected final Map<String, String> a;

    public ResponseMetadata(Map<String, String> map) {
        this.a = map;
    }

    public String a() {
        return this.a.get("AWS_REQUEST_ID");
    }

    public String toString() {
        Map<String, String> map = this.a;
        return map == null ? "{}" : map.toString();
    }
}
