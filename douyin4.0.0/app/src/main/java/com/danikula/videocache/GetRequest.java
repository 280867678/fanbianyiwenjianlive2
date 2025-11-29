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
    private static final Pattern f14684d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    private static final Pattern f14685e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f14686a;

    /* renamed from: b */
    public final long f14687b;

    /* renamed from: c */
    public final boolean f14688c;

    public GetRequest(String str) {
        C2380n.m26645a(str);
        long a = m26721a(str);
        this.f14687b = Math.max(0L, a);
        this.f14688c = a >= 0;
        this.f14686a = m26720b(str);
    }

    /* renamed from: a */
    public static GetRequest m26722a(InputStream inputStream) throws IOException {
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
    private long m26721a(String str) {
        Matcher matcher = f14684d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    private String m26720b(String str) {
        Matcher matcher = f14685e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f14687b + ", partial=" + this.f14688c + ", uri='" + this.f14686a + "'}";
    }
}
