package e.f.a.d;

/* compiled from: ApiUrlUtil.java */
/* loaded from: classes.dex */
public class c {
    public static String a(String str) {
        if (str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }
}
