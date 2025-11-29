package e.u.c.a.b;

import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* compiled from: FileLogItem.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f14140a;

    /* renamed from: b  reason: collision with root package name */
    public String f14141b;

    /* renamed from: c  reason: collision with root package name */
    public Throwable f14142c;

    /* renamed from: d  reason: collision with root package name */
    public int f14143d;

    /* renamed from: e  reason: collision with root package name */
    public long f14144e = System.currentTimeMillis();

    /* renamed from: f  reason: collision with root package name */
    public long f14145f = Thread.currentThread().getId();

    /* renamed from: g  reason: collision with root package name */
    public String f14146g;

    public a(String str, int i2, String str2, Throwable th) {
        this.f14140a = null;
        this.f14141b = null;
        this.f14142c = null;
        this.f14143d = 0;
        this.f14146g = null;
        this.f14143d = i2;
        this.f14140a = str;
        this.f14141b = str2;
        this.f14142c = th;
        this.f14146g = Thread.currentThread().getName();
    }

    public static String a(int i2) {
        return i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? i2 != 6 ? NetInfoModule.CONNECTION_TYPE_UNKNOWN : "ERROR" : "WARN" : "INFO" : "DEBUG" : "VERBOSE";
    }

    public static String a(long j, String str) {
        Date date = new Date(j);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return new SimpleDateFormat(str, Locale.CHINA).format(gregorianCalendar.getTime());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(a(this.f14143d));
        sb.append("/");
        sb.append(a(this.f14144e, "yyyy-MM-dd HH:mm:ss"));
        sb.append("[");
        sb.append(this.f14146g);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f14145f);
        sb.append("]");
        sb.append("[");
        sb.append(this.f14140a);
        sb.append("]");
        sb.append("[");
        sb.append(this.f14141b);
        sb.append("]");
        if (this.f14142c != null) {
            sb.append(" * Exception :\n");
            sb.append(Log.getStackTraceString(this.f14142c));
        }
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }

    public long a() {
        String str = this.f14141b;
        return (str != null ? str.length() : 0) + 40;
    }
}
