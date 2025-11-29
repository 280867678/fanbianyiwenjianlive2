package defpackage;

/* renamed from: y8  reason: default package */
/* loaded from: classes.dex */
public class y8 {
    public static long a(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1039745817) {
            if (str.equals("normal")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 3732) {
            if (hashCode == 3165170 && str.equals("game")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("ui")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            return 20L;
        }
        if (c == 1) {
            return 60L;
        }
        if (c == 2) {
            return 200L;
        }
        throw new RuntimeException("非法频率参数：" + str);
    }
}
