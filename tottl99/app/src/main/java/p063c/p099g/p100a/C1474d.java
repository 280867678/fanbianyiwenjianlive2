package p063c.p099g.p100a;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: c.g.a.d */
/* loaded from: classes.dex */
class C1474d {

    /* renamed from: a */
    private static final Pattern f6907a = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: b */
    private static final Pattern f6908b = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: c */
    public final String f6909c;

    /* renamed from: d */
    public final long f6910d;

    /* renamed from: e */
    public final boolean f6911e;

    public C1474d(String str) {
        C1490m.m7552d(str);
        long m7473a = m7473a(str);
        this.f6910d = Math.max(0L, m7473a);
        this.f6911e = m7473a >= 0;
        this.f6909c = m7474b(str);
    }

    /* renamed from: a */
    private long m7473a(String str) {
        Matcher matcher = f6907a.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    private String m7474b(String str) {
        Matcher matcher = f6908b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    /* renamed from: c */
    public static C1474d m7475c(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (!TextUtils.isEmpty(readLine)) {
                sb.append(readLine);
                sb.append('\n');
            } else {
                return new C1474d(sb.toString());
            }
        }
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f6910d + ", partial=" + this.f6911e + ", uri='" + this.f6909c + "'}";
    }
}
