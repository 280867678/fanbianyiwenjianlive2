package org.eclipse.jetty.util;

import com.fasterxml.jackson.core.C4781d;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.v */
/* loaded from: classes.dex */
public class C20976v {

    /* renamed from: c */
    private static final AbstractC20904e f65405c = C20902d.m3444a(C20976v.class);

    /* renamed from: a */
    public static int f65403a = 13;

    /* renamed from: b */
    public static int f65404b = 10;

    /* renamed from: d */
    private static final HashMap<String, Class<?>> f65406d = new HashMap<>();

    /* renamed from: e */
    private static final HashMap<Class<?>, String> f65407e = new HashMap<>();

    /* renamed from: f */
    private static final HashMap<Class<?>, Method> f65408f = new HashMap<>();

    static {
        f65406d.put("boolean", Boolean.TYPE);
        f65406d.put("byte", Byte.TYPE);
        f65406d.put("char", Character.TYPE);
        f65406d.put("double", Double.TYPE);
        f65406d.put("float", Float.TYPE);
        f65406d.put("int", Integer.TYPE);
        f65406d.put("long", Long.TYPE);
        f65406d.put("short", Short.TYPE);
        f65406d.put("void", Void.TYPE);
        f65406d.put("java.lang.Boolean.TYPE", Boolean.TYPE);
        f65406d.put("java.lang.Byte.TYPE", Byte.TYPE);
        f65406d.put("java.lang.Character.TYPE", Character.TYPE);
        f65406d.put("java.lang.Double.TYPE", Double.TYPE);
        f65406d.put("java.lang.Float.TYPE", Float.TYPE);
        f65406d.put("java.lang.Integer.TYPE", Integer.TYPE);
        f65406d.put("java.lang.Long.TYPE", Long.TYPE);
        f65406d.put("java.lang.Short.TYPE", Short.TYPE);
        f65406d.put("java.lang.Void.TYPE", Void.TYPE);
        f65406d.put("java.lang.Boolean", Boolean.class);
        f65406d.put("java.lang.Byte", Byte.class);
        f65406d.put("java.lang.Character", Character.class);
        f65406d.put("java.lang.Double", Double.class);
        f65406d.put("java.lang.Float", Float.class);
        f65406d.put("java.lang.Integer", Integer.class);
        f65406d.put("java.lang.Long", Long.class);
        f65406d.put("java.lang.Short", Short.class);
        f65406d.put("Boolean", Boolean.class);
        f65406d.put("Byte", Byte.class);
        f65406d.put("Character", Character.class);
        f65406d.put("Double", Double.class);
        f65406d.put("Float", Float.class);
        f65406d.put("Integer", Integer.class);
        f65406d.put("Long", Long.class);
        f65406d.put("Short", Short.class);
        f65406d.put(null, Void.TYPE);
        f65406d.put("string", String.class);
        f65406d.put("String", String.class);
        f65406d.put("java.lang.String", String.class);
        f65407e.put(Boolean.TYPE, "boolean");
        f65407e.put(Byte.TYPE, "byte");
        f65407e.put(Character.TYPE, "char");
        f65407e.put(Double.TYPE, "double");
        f65407e.put(Float.TYPE, "float");
        f65407e.put(Integer.TYPE, "int");
        f65407e.put(Long.TYPE, "long");
        f65407e.put(Short.TYPE, "short");
        f65407e.put(Void.TYPE, "void");
        f65407e.put(Boolean.class, "java.lang.Boolean");
        f65407e.put(Byte.class, "java.lang.Byte");
        f65407e.put(Character.class, "java.lang.Character");
        f65407e.put(Double.class, "java.lang.Double");
        f65407e.put(Float.class, "java.lang.Float");
        f65407e.put(Integer.class, "java.lang.Integer");
        f65407e.put(Long.class, "java.lang.Long");
        f65407e.put(Short.class, "java.lang.Short");
        f65407e.put(null, "void");
        f65407e.put(String.class, "java.lang.String");
        try {
            Class[] clsArr = {String.class};
            f65408f.put(Boolean.TYPE, Boolean.class.getMethod("valueOf", clsArr));
            f65408f.put(Byte.TYPE, Byte.class.getMethod("valueOf", clsArr));
            f65408f.put(Double.TYPE, Double.class.getMethod("valueOf", clsArr));
            f65408f.put(Float.TYPE, Float.class.getMethod("valueOf", clsArr));
            f65408f.put(Integer.TYPE, Integer.class.getMethod("valueOf", clsArr));
            f65408f.put(Long.TYPE, Long.class.getMethod("valueOf", clsArr));
            f65408f.put(Short.TYPE, Short.class.getMethod("valueOf", clsArr));
            f65408f.put(Boolean.class, Boolean.class.getMethod("valueOf", clsArr));
            f65408f.put(Byte.class, Byte.class.getMethod("valueOf", clsArr));
            f65408f.put(Double.class, Double.class.getMethod("valueOf", clsArr));
            f65408f.put(Float.class, Float.class.getMethod("valueOf", clsArr));
            f65408f.put(Integer.class, Integer.class.getMethod("valueOf", clsArr));
            f65408f.put(Long.class, Long.class.getMethod("valueOf", clsArr));
            f65408f.put(Short.class, Short.class.getMethod("valueOf", clsArr));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    /* renamed from: a */
    public static <T> List<T> m2934a(T[] tArr) {
        if (tArr == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(tArr);
    }

    /* renamed from: a */
    public static Class<?> m2942a(String str) {
        return f65406d.get(str);
    }

    /* renamed from: a */
    public static String m2946a(Class<?> cls) {
        return f65407e.get(cls);
    }

    /* renamed from: a */
    public static Object m2945a(Class<?> cls, String str) {
        try {
            if (cls.equals(String.class)) {
                return str;
            }
            Method method = f65408f.get(cls);
            if (method != null) {
                return method.invoke(null, str);
            }
            if (!cls.equals(Character.TYPE) && !cls.equals(Character.class)) {
                return cls.getConstructor(String.class).newInstance(str);
            }
            return new Character(str.charAt(0));
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            if (e.getTargetException() instanceof Error) {
                throw ((Error) e.getTargetException());
            }
            return null;
        }
    }

    /* renamed from: a */
    public static Object m2939a(String str, String str2) {
        return m2945a(m2942a(str), str2);
    }

    /* renamed from: a */
    public static int m2940a(String str, int i, int i2, int i3) throws NumberFormatException {
        if (i2 < 0) {
            i2 = str.length() - i;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int a = m2950a(str.charAt(i + i5));
            if (a < 0 || a >= i3) {
                throw new NumberFormatException(str.substring(i, i2 + i));
            }
            i4 = (i4 * i3) + a;
        }
        return i4;
    }

    /* renamed from: a */
    public static int m2935a(byte[] bArr, int i, int i2, int i3) throws NumberFormatException {
        char c;
        int i4;
        if (i2 < 0) {
            i2 = bArr.length - i;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = ((char) (bArr[i + i6] & 255)) - '0';
            if ((i7 < 0 || i7 >= i3 || i7 >= 10) && ((i4 = c + '\n') - 65 < 10 || i7 >= i3)) {
                i7 = i4 - 97;
            }
            if (i7 < 0 || i7 >= i3) {
                throw new NumberFormatException(new String(bArr, i, i2));
            }
            i5 = (i5 * i3) + i7;
        }
        return i5;
    }

    /* renamed from: a */
    public static byte[] m2941a(String str, int i) {
        byte[] bArr = new byte[str.length() / 2];
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            bArr[i2 / 2] = (byte) m2940a(str, i2, 2, i);
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m2937a(byte[] bArr, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 : bArr) {
            int i3 = i2 & 255;
            int i4 = ((i3 / i) % i) + 48;
            if (i4 > 57) {
                i4 = ((i4 - 48) - 10) + 97;
            }
            sb.append((char) i4);
            int i5 = (i3 % i) + 48;
            if (i5 > 57) {
                i5 = ((i5 - 48) - 10) + 97;
            }
            sb.append((char) i5);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static byte m2952a(byte b) {
        byte b2 = (byte) (((b & 31) + ((b >> 6) * 25)) - 16);
        if (b2 >= 0 && b2 <= 15) {
            return b2;
        }
        throw new IllegalArgumentException("!hex " + ((int) b));
    }

    /* renamed from: a */
    public static int m2950a(int i) {
        int i2 = ((i & 31) + ((i >> 6) * 25)) - 16;
        if (i2 >= 0 && i2 <= 15) {
            return i2;
        }
        throw new NumberFormatException("!hex " + i);
    }

    /* renamed from: a */
    public static void m2951a(byte b, Appendable appendable) {
        int i = ((b & 240) >> 4) & 15;
        int i2 = 55;
        try {
            appendable.append((char) ((i > 9 ? 55 : 48) + i));
            int i3 = b & C16075n.f50006m;
            if (i3 <= 9) {
                i2 = 48;
            }
            appendable.append((char) (i2 + i3));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static void m2949a(int i, Appendable appendable) throws IOException {
        int i2 = (((-268435456) & i) >> 28) & 15;
        int i3 = 55;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        int i4 = ((251658240 & i) >> 24) & 15;
        appendable.append((char) ((i4 > 9 ? 55 : 48) + i4));
        int i5 = ((15728640 & i) >> 20) & 15;
        appendable.append((char) ((i5 > 9 ? 55 : 48) + i5));
        int i6 = ((983040 & i) >> 16) & 15;
        appendable.append((char) ((i6 > 9 ? 55 : 48) + i6));
        int i7 = ((61440 & i) >> 12) & 15;
        appendable.append((char) ((i7 > 9 ? 55 : 48) + i7));
        int i8 = ((i & 3840) >> 8) & 15;
        appendable.append((char) ((i8 > 9 ? 55 : 48) + i8));
        int i9 = ((i & 240) >> 4) & 15;
        appendable.append((char) ((i9 > 9 ? 55 : 48) + i9));
        int i10 = i & 15;
        if (i10 <= 9) {
            i3 = 48;
        }
        appendable.append((char) (i3 + i10));
        Integer.toString(0, 36);
    }

    /* renamed from: a */
    public static void m2948a(long j, Appendable appendable) throws IOException {
        m2949a((int) (j >> 32), appendable);
        m2949a((int) j, appendable);
    }

    /* renamed from: b */
    public static String m2933b(byte b) {
        return m2936a(new byte[]{b}, 0, 1);
    }

    /* renamed from: a */
    public static String m2938a(byte[] bArr) {
        return m2936a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static String m2936a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = i; i3 < i + i2; i3++) {
            int i4 = bArr[i3] & 255;
            int i5 = ((i4 / 16) % 16) + 48;
            if (i5 > 57) {
                i5 = ((i5 - 48) - 10) + 65;
            }
            sb.append((char) i5);
            int i6 = (i4 % 16) + 48;
            if (i6 > 57) {
                i6 = ((i6 - 48) - 10) + 97;
            }
            sb.append((char) i6);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static byte[] m2931b(String str) {
        if (str.length() % 2 == 0) {
            byte[] bArr = new byte[str.length() / 2];
            for (int i = 0; i < bArr.length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) & 255);
            }
            return bArr;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: b */
    public static void m2932b(Class<?> cls) {
        PrintStream printStream = System.err;
        printStream.println("Dump: " + cls);
        m2943a(cls.getClassLoader());
    }

    /* renamed from: a */
    public static void m2943a(ClassLoader classLoader) {
        System.err.println("Dump Loaders:");
        while (classLoader != null) {
            PrintStream printStream = System.err;
            printStream.println("  loader " + classLoader);
            classLoader = classLoader.getParent();
        }
    }

    /* renamed from: a */
    public static byte[] m2947a(InputStream inputStream) throws IOException {
        int read;
        byte[] bArr = new byte[256];
        int i = 0;
        int i2 = 0;
        while (true) {
            read = inputStream.read();
            if (read < 0) {
                break;
            }
            i++;
            if (i != 1 || read != f65404b) {
                if (read == f65403a || read == f65404b) {
                    break;
                }
                if (i2 >= bArr.length) {
                    byte[] bArr2 = new byte[bArr.length + 256];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    bArr = bArr2;
                }
                i2++;
                bArr[i2] = (byte) read;
            }
        }
        if (read == -1 && i2 == 0) {
            return null;
        }
        if (read == f65403a && inputStream.available() >= 1 && inputStream.markSupported()) {
            inputStream.mark(1);
            if (inputStream.read() != f65404b) {
                inputStream.reset();
            }
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr, 0, bArr3, 0, i2);
        return bArr3;
    }

    /* renamed from: c */
    public static URL m2930c(String str) {
        try {
            String url = C20958m.m3063a(null, str.replace('.', C4781d.f14060a) + ".class", false).toString();
            if (url.startsWith("jar:file:")) {
                return new URL(url.substring(4, url.indexOf("!/")));
            }
        } catch (Exception e) {
            f65405c.mo3390d(e);
        }
        return null;
    }

    /* renamed from: a */
    public static Object m2944a(Class<?> cls, String str, Object obj, Object[] objArr) throws InvocationTargetException, NoSuchMethodException {
        Method[] methods = cls.getMethods();
        for (int i = 0; methods != null && i < methods.length; i++) {
            if (methods[i].getName().equals(str) && methods[i].getParameterTypes().length == objArr.length) {
                if (Modifier.isStatic(methods[i].getModifiers()) == (obj == null) && (obj != null || methods[i].getDeclaringClass() == cls)) {
                    try {
                        return methods[i].invoke(obj, objArr);
                    } catch (IllegalAccessException e) {
                        f65405c.mo3390d(e);
                    } catch (IllegalArgumentException e2) {
                        f65405c.mo3390d(e2);
                    }
                }
            }
        }
        throw new NoSuchMethodException(str);
    }
}
