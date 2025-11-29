package external.org.apache.commons.lang3;

/* loaded from: classes2.dex */
public class CharUtils {

    /* renamed from: a */
    public static final String[] f35192a = new String[128];

    static {
        char c = 0;
        while (true) {
            String[] strArr = f35192a;
            if (c < strArr.length) {
                strArr[c] = String.valueOf(c);
                c = (char) (c + 1);
            } else {
                return;
            }
        }
    }
}
