package tencent.p306j3;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p583s1.outline;

/* renamed from: tencent.j3.d */
/* loaded from: classes.dex */
public class GetRequest {

    /* renamed from: d */
    public static final Pattern f11370d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    public static final Pattern f11371e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f11372a;

    /* renamed from: b */
    public final long f11373b;

    /* renamed from: c */
    public final boolean f11374c;

    public GetRequest(String str) {
        Objects.requireNonNull(str);
        Matcher matcher = f11370d.matcher(str);
        long parseLong = matcher.find() ? Long.parseLong(matcher.group(1)) : -1L;
        this.f11373b = Math.max(0L, parseLong);
        this.f11374c = parseLong >= 0;
        Matcher matcher2 = f11371e.matcher(str);
        if (matcher2.find()) {
            this.f11372a = matcher2.group(1);
            return;
        }
        throw new IllegalArgumentException(outline.m3661E("Invalid request `", str, "`: url not found!"));
    }

    /* renamed from: a */
    public static GetRequest m7888a(InputStream inputStream) {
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

    public String toString() {
        StringBuilder T = outline.m3646T("GetRequest{rangeOffset=");
        T.append(this.f11373b);
        T.append(", partial=");
        T.append(this.f11374c);
        T.append(", uri='");
        T.append(this.f11372a);
        T.append('\'');
        T.append('}');
        return T.toString();
    }
}
