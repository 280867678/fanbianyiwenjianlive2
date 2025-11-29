package p063c.p099g.p100a;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: c.g.a.d */
/* loaded from: classes.dex */
class C1507d {

    /* renamed from: a */
    private static final Pattern f6918a = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: b */
    private static final Pattern f6919b = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: c */
    public final String f6920c;

    /* renamed from: d */
    public final long f6921d;

    /* renamed from: e */
    public final boolean f6922e;

    public C1507d(String str) {
        C1523m.m21532d(str);
        long m21607a = m21607a(str);
        this.f6921d = Math.max(0L, m21607a);
        this.f6922e = m21607a >= 0;
        this.f6920c = m21606b(str);
    }

    /* renamed from: a */
    private long m21607a(String str) {
        Matcher matcher = f6918a.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    private String m21606b(String str) {
        Matcher matcher = f6919b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    /* renamed from: c */
    public static C1507d m21605c(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (!TextUtils.isEmpty(readLine)) {
                sb.append(readLine);
                sb.append('\n');
            } else {
                return new C1507d(sb.toString());
            }
        }
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f6921d + ", partial=" + this.f6922e + ", uri='" + this.f6920c + "'}";
    }
}
