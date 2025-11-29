package d.l.c;

import d.l.a.a.a.c;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes.dex */
public class l9 {

    /* renamed from: a  reason: collision with root package name */
    private static final HashMap<String, String> f10584a = new HashMap<>();

    static {
        f10584a.put("FFD8FF", "jpg");
        f10584a.put("89504E47", "png");
        f10584a.put("47494638", "gif");
        f10584a.put("474946", "gif");
        f10584a.put("424D", "bmp");
    }

    public static long a(File file) {
        long j2 = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i2 = 0; i2 < listFiles.length; i2++) {
                j2 += listFiles[i2].isDirectory() ? a(listFiles[i2]) : listFiles[i2].length();
            }
        } catch (Exception e2) {
            c.a(e2);
        }
        return j2;
    }
}
