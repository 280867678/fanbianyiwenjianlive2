package com.danikula.videocache;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.danikula.videocache.f */
/* loaded from: classes.dex */
class GetRequest {

    /* renamed from: d */
    private static final Pattern f12746d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    private static final Pattern f12747e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f12748a;

    /* renamed from: b */
    public final long f12749b;

    /* renamed from: c */
    public final boolean f12750c;

    public GetRequest(String str) {
        C2032n.m23962a(str);
        long a = m24038a(str);
        this.f12749b = Math.max(0L, a);
        this.f12750c = a >= 0;
        this.f12748a = m24037b(str);
    }

    /* renamed from: a */
    public static GetRequest m24039a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                return new GetRequest(sb.toString());
            }
            sb.append(readLine);
            sb.append('\n');
        }
    }

    /* renamed from: a */
    private long m24038a(String str) {
        Matcher matcher = f12746d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    private String m24037b(String str) {
        Matcher matcher = f12747e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f12749b + ", partial=" + this.f12750c + ", uri='" + this.f12748a + "'}";
    }
}
