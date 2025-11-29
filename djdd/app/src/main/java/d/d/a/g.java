package d.d.a;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: GetRequest.java */
/* loaded from: classes.dex */
class g {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f7670d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f7671e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a  reason: collision with root package name */
    public final String f7672a;

    /* renamed from: b  reason: collision with root package name */
    public final long f7673b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7674c;

    public g(String str) {
        o.a(str);
        long a2 = a(str);
        this.f7673b = Math.max(0L, a2);
        this.f7674c = a2 >= 0;
        this.f7672a = b(str);
    }

    public static g a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                return new g(sb.toString());
            }
            sb.append(readLine);
            sb.append('\n');
        }
    }

    private String b(String str) {
        Matcher matcher = f7671e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f7673b + ", partial=" + this.f7674c + ", uri='" + this.f7672a + "'}";
    }

    private long a(String str) {
        Matcher matcher = f7670d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }
}
