package p013c.p017b.p018a.p019a.p054o;

import android.text.TextUtils;
import com.google.common.base.Ascii;

/* renamed from: c.b.a.a.o.g */
/* loaded from: classes.dex */
public final /* synthetic */ class HttpDataSource {
    /* renamed from: a */
    public static /* synthetic */ boolean m35928a(String str) {
        if (str == null) {
            return false;
        }
        String a = Ascii.m19140a(str);
        if (!TextUtils.isEmpty(a)) {
            return (!a.contains("text") || a.contains("text/vtt")) && !a.contains("html") && !a.contains("xml");
        }
        return false;
    }
}
