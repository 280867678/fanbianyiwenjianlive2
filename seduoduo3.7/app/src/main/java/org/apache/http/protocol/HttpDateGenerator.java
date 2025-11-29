package org.apache.http.protocol;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class HttpDateGenerator {

    /* renamed from: a */
    public static final TimeZone f44177a = TimeZone.getTimeZone("GMT");

    /* renamed from: c */
    public long f44179c = 0;

    /* renamed from: d */
    public String f44180d = null;

    /* renamed from: b */
    public final DateFormat f44178b = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);

    public HttpDateGenerator() {
        this.f44178b.setTimeZone(f44177a);
    }

    /* renamed from: a */
    public synchronized String m516a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f44179c > 1000) {
            this.f44180d = this.f44178b.format(new Date(currentTimeMillis));
            this.f44179c = currentTimeMillis;
        }
        return this.f44180d;
    }
}
