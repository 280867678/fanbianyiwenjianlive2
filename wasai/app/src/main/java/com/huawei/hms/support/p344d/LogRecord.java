package com.huawei.hms.support.p344d;

import android.os.Process;
import android.util.Log;
import com.tencent.qcloud.core.util.IOUtils;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.huawei.hms.support.d.d */
/* loaded from: classes.dex */
public class LogRecord {

    /* renamed from: b */
    private String f16290b;

    /* renamed from: c */
    private String f16291c;

    /* renamed from: d */
    private int f16292d;

    /* renamed from: g */
    private String f16295g;

    /* renamed from: h */
    private int f16296h;

    /* renamed from: i */
    private int f16297i;

    /* renamed from: j */
    private int f16298j;

    /* renamed from: a */
    private final StringBuilder f16289a = new StringBuilder();

    /* renamed from: e */
    private long f16293e = 0;

    /* renamed from: f */
    private long f16294f = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LogRecord(int i, String str, int i2, String str2) {
        this.f16290b = null;
        this.f16291c = "HMS";
        this.f16292d = 0;
        this.f16298j = 0;
        this.f16298j = i;
        this.f16290b = str;
        this.f16292d = i2;
        if (str2 != null) {
            this.f16291c = str2;
        }
        m7958c();
    }

    /* renamed from: a */
    public static String m7964a(int i) {
        switch (i) {
            case 3:
                return "D";
            case 4:
                return "I";
            case 5:
                return "W";
            case 6:
                return "E";
            default:
                return String.valueOf(i);
        }
    }

    /* renamed from: c */
    private LogRecord m7958c() {
        this.f16293e = System.currentTimeMillis();
        Thread currentThread = Thread.currentThread();
        this.f16294f = currentThread.getId();
        this.f16296h = Process.myPid();
        StackTraceElement[] stackTrace = currentThread.getStackTrace();
        int length = stackTrace.length;
        int i = this.f16298j;
        if (length > i) {
            StackTraceElement stackTraceElement = stackTrace[i];
            this.f16295g = stackTraceElement.getFileName();
            this.f16297i = stackTraceElement.getLineNumber();
        }
        return this;
    }

    /* renamed from: a */
    public <T> LogRecord m7963a(T t) {
        this.f16289a.append(t);
        return this;
    }

    /* renamed from: a */
    public LogRecord m7961a(Throwable th) {
        m7963a((LogRecord) '\n').m7963a((LogRecord) Log.getStackTraceString(th));
        return this;
    }

    /* renamed from: a */
    public String m7965a() {
        StringBuilder sb = new StringBuilder();
        m7962a(sb);
        return sb.toString();
    }

    /* renamed from: a */
    private StringBuilder m7962a(StringBuilder sb) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb.append('[');
        sb.append(simpleDateFormat.format(Long.valueOf(this.f16293e)));
        String a = m7964a(this.f16292d);
        sb.append(' ');
        sb.append(a);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(this.f16291c);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(this.f16290b);
        sb.append(' ');
        sb.append(this.f16296h);
        sb.append(':');
        sb.append(this.f16294f);
        sb.append(' ');
        sb.append(this.f16295g);
        sb.append(':');
        sb.append(this.f16297i);
        sb.append(']');
        return sb;
    }

    /* renamed from: b */
    public String m7960b() {
        StringBuilder sb = new StringBuilder();
        m7959b(sb);
        return sb.toString();
    }

    /* renamed from: b */
    private StringBuilder m7959b(StringBuilder sb) {
        sb.append(' ');
        sb.append(this.f16289a.toString());
        return sb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        m7962a(sb);
        m7959b(sb);
        return sb.toString();
    }
}
