package d.d.a.w;

import android.text.TextUtils;
import d.d.a.r;

/* compiled from: Md5FileNameGenerator.java */
/* loaded from: classes.dex */
public class f implements c {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7751a = 4;

    private String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // d.d.a.w.c
    public String a(String str) {
        String b2 = b(str);
        String a2 = r.a(str);
        if (TextUtils.isEmpty(b2)) {
            return a2;
        }
        return a2 + "." + b2;
    }
}
