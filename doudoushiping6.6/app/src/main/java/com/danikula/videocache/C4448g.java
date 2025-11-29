package com.danikula.videocache;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.g */
/* loaded from: classes2.dex */
class C4448g {

    /* renamed from: d */
    private static final Pattern f12968d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    private static final Pattern f12969e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f12970a;

    /* renamed from: b */
    public final long f12971b;

    /* renamed from: c */
    public final boolean f12972c;

    public C4448g(String str) {
        C4475o.m55617a(str);
        long a = m55747a(str);
        this.f12971b = Math.max(0L, a);
        this.f12972c = a >= 0;
        this.f12970a = m55745b(str);
    }

    /* renamed from: a */
    public static C4448g m55748a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                return new C4448g(sb.toString());
            }
            sb.append(readLine);
            sb.append('\n');
        }
    }

    /* renamed from: b */
    public static void m55746b(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (!TextUtils.isEmpty(readLine)) {
                sb.append(readLine);
                sb.append('\n');
            } else {
                C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
                a.mo70352c("TTT", "socket header:" + sb.toString());
                return;
            }
        }
    }

    /* renamed from: a */
    private long m55747a(String str) {
        Matcher matcher = f12968d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    private String m55745b(String str) {
        Log.i("test", "findUri request:" + str);
        Matcher matcher = f12969e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f12971b + ", partial=" + this.f12972c + ", uri='" + this.f12970a + "'}";
    }
}
