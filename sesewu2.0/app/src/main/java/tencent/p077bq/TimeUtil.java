package tencent.p077bq;

import java.text.SimpleDateFormat;
import tencent.p703vs.C5964j;

/* renamed from: tencent.bq.e */
/* loaded from: classes.dex */
public final class TimeUtil {

    /* renamed from: a */
    public static final TimeUtil f6192a = null;

    /* renamed from: b */
    public static final SimpleDateFormat f6193b = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    /* renamed from: a */
    public static final String m9643a(int i) {
        String format = f6193b.format(Long.valueOf(i * 1000));
        C5964j.m2154d(format, "minFormat.format(seconds * 1000L)");
        return format;
    }
}
