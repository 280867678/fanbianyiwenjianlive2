package p067e.p452u.p462c.p463a.p465b;

import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* renamed from: e.u.c.a.b.a */
/* loaded from: classes2.dex */
public class FileLogItem {

    /* renamed from: a */
    public String f20401a;

    /* renamed from: b */
    public String f20402b;

    /* renamed from: c */
    public Throwable f20403c;

    /* renamed from: d */
    public int f20404d;

    /* renamed from: e */
    public long f20405e = System.currentTimeMillis();

    /* renamed from: f */
    public long f20406f = Thread.currentThread().getId();

    /* renamed from: g */
    public String f20407g;

    public FileLogItem(String str, int i, String str2, Throwable th) {
        this.f20401a = null;
        this.f20402b = null;
        this.f20403c = null;
        this.f20404d = 0;
        this.f20407g = null;
        this.f20404d = i;
        this.f20401a = str;
        this.f20402b = str2;
        this.f20403c = th;
        this.f20407g = Thread.currentThread().getName();
    }

    /* renamed from: a */
    public static String m942a(int i) {
        return i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? NetInfoModule.CONNECTION_TYPE_UNKNOWN : "ERROR" : "WARN" : "INFO" : "DEBUG" : "VERBOSE";
    }

    /* renamed from: a */
    public static String m941a(long j, String str) {
        Date date = new Date(j);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return new SimpleDateFormat(str, Locale.CHINA).format(gregorianCalendar.getTime());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m942a(this.f20404d));
        sb.append("/");
        sb.append(m941a(this.f20405e, "yyyy-MM-dd HH:mm:ss"));
        sb.append("[");
        sb.append(this.f20407g);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f20406f);
        sb.append("]");
        sb.append("[");
        sb.append(this.f20401a);
        sb.append("]");
        sb.append("[");
        sb.append(this.f20402b);
        sb.append("]");
        if (this.f20403c != null) {
            sb.append(" * Exception :\n");
            sb.append(Log.getStackTraceString(this.f20403c));
        }
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }

    /* renamed from: a */
    public long m943a() {
        String str = this.f20402b;
        return (str != null ? str.length() : 0) + 40;
    }
}
