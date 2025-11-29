package com.danikula.videocache;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class GetRequest {

    /* renamed from: a */
    public static final Pattern f12548a = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: b */
    public static final Pattern f12549b = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: c */
    public final String f12550c;

    /* renamed from: d */
    public final long f12551d;

    /* renamed from: e */
    public final boolean f12552e;

    public GetRequest(String str) {
        Preconditions.m31714a(str);
        long a = m31784a(str);
        this.f12551d = Math.max(0L, a);
        this.f12552e = a >= 0;
        this.f12550c = m31783b(str);
    }

    /* renamed from: a */
    public static GetRequest m31785a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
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

    /* renamed from: b */
    public final String m31783b(String str) {
        Matcher matcher = f12549b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    @NonNull
    public String toString() {
        return "GetRequest{rangeOffset=" + this.f12551d + ", partial=" + this.f12552e + ", uri='" + this.f12550c + "'}";
    }

    /* renamed from: a */
    public final long m31784a(String str) {
        Matcher matcher = f12548a.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }
}
