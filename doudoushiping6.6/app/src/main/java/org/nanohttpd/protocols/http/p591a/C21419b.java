package org.nanohttpd.protocols.http.p591a;

import com.amazonaws.util.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: org.nanohttpd.protocols.http.a.b */
/* loaded from: classes.dex */
public class C21419b {

    /* renamed from: a */
    private final String f66192a;

    /* renamed from: b */
    private final String f66193b;

    /* renamed from: c */
    private final String f66194c;

    /* renamed from: a */
    public static String m1605a(int i) {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.f9164c, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        calendar.add(5, i);
        return simpleDateFormat.format(calendar.getTime());
    }

    public C21419b(String str, String str2) {
        this(str, str2, 30);
    }

    public C21419b(String str, String str2, int i) {
        this.f66192a = str;
        this.f66193b = str2;
        this.f66194c = m1605a(i);
    }

    public C21419b(String str, String str2, String str3) {
        this.f66192a = str;
        this.f66193b = str2;
        this.f66194c = str3;
    }

    /* renamed from: a */
    public String m1606a() {
        return String.format("%s=%s; expires=%s", this.f66192a, this.f66193b, this.f66194c);
    }
}
