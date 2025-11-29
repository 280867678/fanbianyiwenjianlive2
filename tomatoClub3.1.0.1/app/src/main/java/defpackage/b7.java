package defpackage;

import java.io.File;

/* renamed from: b7  reason: default package */
/* loaded from: classes.dex */
public class b7 {
    public static boolean a() {
        for (String str : c7.a()) {
            if (new File(str).exists()) {
                return true;
            }
        }
        File file = new File(c7.d());
        String[] b = c7.b();
        File file2 = new File(b[0]);
        File file3 = new File(b[1]);
        if (file2.exists() && file3.exists() && !file.exists()) {
            return true;
        }
        for (String str2 : c7.c()) {
            if (new File(str2).exists() && !file.exists()) {
                return true;
            }
        }
        return false;
    }
}
