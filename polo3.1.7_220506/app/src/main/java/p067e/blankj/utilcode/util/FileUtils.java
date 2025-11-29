package p067e.blankj.utilcode.util;

import java.io.File;

/* renamed from: e.b.a.b.f */
/* loaded from: classes.dex */
public final class FileUtils {
    static {
        System.getProperty("line.separator");
    }

    /* renamed from: a */
    public static boolean m10348a(String str) {
        return m10349a(m10347b(str));
    }

    /* renamed from: b */
    public static File m10347b(String str) {
        if (m10345d(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: c */
    public static String m10346c(String str) {
        if (m10345d(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(File.separator);
        if (lastIndexOf2 == -1) {
            return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
        }
        if (lastIndexOf == -1 || lastIndexOf2 > lastIndexOf) {
            return str.substring(lastIndexOf2 + 1);
        }
        return str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    /* renamed from: d */
    public static boolean m10345d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m10349a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }
}
