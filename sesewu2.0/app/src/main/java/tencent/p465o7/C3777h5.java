package tencent.p465o7;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.h5 */
/* loaded from: classes.dex */
public final class C3777h5 {

    /* renamed from: f */
    public static HashMap f15681f;

    /* renamed from: k */
    public static Object f15686k;

    /* renamed from: a */
    public static final Uri f15676a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b */
    public static final Uri f15677b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: c */
    public static final Pattern f15678c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: d */
    public static final Pattern f15679d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* renamed from: e */
    public static final AtomicBoolean f15680e = new AtomicBoolean();

    /* renamed from: g */
    public static final HashMap f15682g = new HashMap();

    /* renamed from: h */
    public static final HashMap f15683h = new HashMap();

    /* renamed from: i */
    public static final HashMap f15684i = new HashMap();

    /* renamed from: j */
    public static final HashMap f15685j = new HashMap();

    /* renamed from: l */
    public static final String[] f15687l = new String[0];

    /* renamed from: a */
    public static void m6177a(Object obj, String str, String str2) {
        synchronized (C3777h5.class) {
            if (obj == f15686k) {
                f15681f.put(str, str2);
            }
        }
    }
}
