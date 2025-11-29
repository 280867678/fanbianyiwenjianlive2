package tencent.p465o7;

import android.net.Uri;
import tencent.p643u.ArrayMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.t5 */
/* loaded from: classes.dex */
public final class C3957t5 {

    /* renamed from: a */
    public static final ArrayMap f16087a = new ArrayMap();

    /* renamed from: a */
    public static synchronized Uri m5687a(String str) {
        synchronized (C3957t5.class) {
            ArrayMap aVar = f16087a;
            Uri uri = (Uri) aVar.getOrDefault("com.google.android.gms.measurement", null);
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            aVar.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
