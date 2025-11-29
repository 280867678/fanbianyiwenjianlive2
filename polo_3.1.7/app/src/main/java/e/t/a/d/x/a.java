package e.t.a.d.x;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: DateFormatUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, ThreadLocal<SimpleDateFormat>> f11807a = new HashMap();

    /* compiled from: DateFormatUtils.java */
    /* renamed from: e.t.a.d.x.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0126a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Locale f11808a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f11809b;

        public C0126a(Locale locale, String str) {
            this.f11808a = locale;
            this.f11809b = str;
        }

        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat;
            try {
                if (this.f11808a == null) {
                    simpleDateFormat = new SimpleDateFormat(this.f11809b, Locale.getDefault());
                } else {
                    simpleDateFormat = new SimpleDateFormat(this.f11809b, this.f11808a);
                }
                return simpleDateFormat;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static synchronized SimpleDateFormat a(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat;
        synchronized (a.class) {
            ThreadLocal<SimpleDateFormat> threadLocal = f11807a.get(str);
            if (threadLocal == null) {
                threadLocal = new C0126a(locale, str);
                if (threadLocal.get() != null) {
                    f11807a.put(str, threadLocal);
                }
            }
            simpleDateFormat = threadLocal.get();
        }
        return simpleDateFormat;
    }

    public static String a(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss.SSS";
        }
        SimpleDateFormat a2 = a(str, Locale.getDefault());
        if (a2 == null) {
            return "";
        }
        try {
            return a2.format(Long.valueOf(j));
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static String a(Date date, Locale locale) {
        return a(date, "yyyy-MM-dd HH:mm:ss.SSS", locale);
    }

    public static String a(Date date, String str, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss.SSS";
        }
        SimpleDateFormat a2 = a(str, locale);
        if (a2 == null) {
            return "";
        }
        try {
            return a2.format(date);
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }
}
