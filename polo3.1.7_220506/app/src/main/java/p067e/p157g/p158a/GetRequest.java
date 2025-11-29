package p067e.p157g.p158a;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: e.g.a.d */
/* loaded from: classes.dex */
public class GetRequest {

    /* renamed from: d */
    public static final Pattern f13269d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    public static final Pattern f13270e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f13271a;

    /* renamed from: b */
    public final long f13272b;

    /* renamed from: c */
    public final boolean f13273c;

    public GetRequest(String str) {
        Preconditions.m8905a(str);
        long a = m8970a(str);
        this.f13272b = Math.max(0L, a);
        this.f13273c = a >= 0;
        this.f13271a = m8969b(str);
    }

    /* renamed from: a */
    public static GetRequest m8971a(InputStream inputStream) throws IOException {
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

    /* renamed from: b */
    public final String m8969b(String str) {
        Matcher matcher = f13270e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f13272b + ", partial=" + this.f13273c + ", uri='" + this.f13271a + "'}";
    }

    /* renamed from: a */
    public final long m8970a(String str) {
        Matcher matcher = f13269d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }
}
