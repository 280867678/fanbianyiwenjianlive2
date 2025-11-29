package external.org.apache.commons.lang3;

import java.lang.reflect.Method;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class StringUtils {

    /* renamed from: a */
    public static final Pattern f35212a = Pattern.compile("\\s+");

    /* loaded from: classes2.dex */
    private static class InitStripAccents {

        /* renamed from: a */
        public static final Throwable f35213a;

        /* renamed from: b */
        public static final Method f35214b;

        /* renamed from: d */
        public static final Throwable f35216d;

        /* renamed from: e */
        public static final Method f35217e;

        /* renamed from: f */
        public static final Object f35218f;

        /* renamed from: c */
        public static final Pattern f35215c = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

        /* renamed from: g */
        public static final Pattern f35219g = f35215c;

        static {
            Object obj;
            Exception e;
            Method method;
            Class<?> loadClass;
            Method method2 = null;
            try {
                loadClass = Thread.currentThread().getContextClassLoader().loadClass("java.text.Normalizer$Form");
                obj = loadClass.getField("NFD").get(null);
            } catch (Exception e2) {
                e = e2;
                obj = null;
            }
            try {
                method2 = Thread.currentThread().getContextClassLoader().loadClass("java.text.Normalizer").getMethod("normalize", CharSequence.class, loadClass);
                method = null;
                e = null;
                e = null;
            } catch (Exception e3) {
                e = e3;
                try {
                    method = Thread.currentThread().getContextClassLoader().loadClass("sun.text.Normalizer").getMethod("decompose", String.class, Boolean.TYPE, Integer.TYPE);
                    e = null;
                } catch (Exception e4) {
                    e = e4;
                    method = null;
                }
                f35216d = e;
                f35218f = obj;
                f35217e = method2;
                f35213a = e;
                f35214b = method;
            }
            f35216d = e;
            f35218f = obj;
            f35217e = method2;
            f35213a = e;
            f35214b = method;
        }
    }

    /* renamed from: a */
    public static boolean m6048a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: a */
    public static String m6047a(String str) {
        if (m6048a((CharSequence) str)) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                i++;
                cArr[i] = str.charAt(i2);
            }
        }
        return i == length ? str : new String(cArr, 0, i);
    }
}
