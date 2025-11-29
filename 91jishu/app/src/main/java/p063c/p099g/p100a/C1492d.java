package p063c.p099g.p100a;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: c.g.a.d */
/* loaded from: classes.dex */
class C1492d {

    /* renamed from: a */
    private static final Pattern f6913a = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: b */
    private static final Pattern f6914b = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: c */
    public final String f6915c;

    /* renamed from: d */
    public final long f6916d;

    /* renamed from: e */
    public final boolean f6917e;

    public C1492d(String str) {
        C1508m.m20502d(str);
        long m20577a = m20577a(str);
        this.f6916d = Math.max(0L, m20577a);
        this.f6917e = m20577a >= 0;
        this.f6915c = m20576b(str);
    }

    /* renamed from: a */
    private long m20577a(String str) {
        Matcher matcher = f6913a.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    private String m20576b(String str) {
        Matcher matcher = f6914b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    /* renamed from: c */
    public static C1492d m20575c(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (!TextUtils.isEmpty(readLine)) {
                sb.append(readLine);
                sb.append('\n');
            } else {
                return new C1492d(sb.toString());
            }
        }
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f6916d + ", partial=" + this.f6917e + ", uri='" + this.f6915c + "'}";
    }
}
