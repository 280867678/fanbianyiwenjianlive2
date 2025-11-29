package org.eclipse.jetty.util;

import com.seven.movie.common.utils.IOUtils;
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
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class TypeUtil {
    public static int CR = 13;
    public static int LF = 10;
    private static final Logger LOG = Log.getLogger(TypeUtil.class);
    private static final HashMap<Class<?>, String> class2Name = new HashMap();
    private static final HashMap<Class<?>, Method> class2Value = new HashMap();
    private static final HashMap<String, Class<?>> name2Class = new HashMap();

    static {
        String str = "boolean";
        name2Class.put(str, Boolean.TYPE);
        String str2 = "byte";
        name2Class.put(str2, Byte.TYPE);
        String str3 = "char";
        name2Class.put(str3, Character.TYPE);
        String str4 = "double";
        name2Class.put(str4, Double.TYPE);
        String str5 = "float";
        name2Class.put(str5, Float.TYPE);
        String str6 = "int";
        name2Class.put(str6, Integer.TYPE);
        String str7 = "long";
        name2Class.put(str7, Long.TYPE);
        String str8 = "short";
        name2Class.put(str8, Short.TYPE);
        String str9 = "void";
        name2Class.put(str9, Void.TYPE);
        name2Class.put("java.lang.Boolean.TYPE", Boolean.TYPE);
        name2Class.put("java.lang.Byte.TYPE", Byte.TYPE);
        name2Class.put("java.lang.Character.TYPE", Character.TYPE);
        name2Class.put("java.lang.Double.TYPE", Double.TYPE);
        name2Class.put("java.lang.Float.TYPE", Float.TYPE);
        name2Class.put("java.lang.Integer.TYPE", Integer.TYPE);
        name2Class.put("java.lang.Long.TYPE", Long.TYPE);
        name2Class.put("java.lang.Short.TYPE", Short.TYPE);
        name2Class.put("java.lang.Void.TYPE", Void.TYPE);
        String str10 = "java.lang.Boolean";
        name2Class.put(str10, Boolean.class);
        String str11 = "java.lang.Byte";
        name2Class.put(str11, Byte.class);
        String str12 = "java.lang.Character";
        name2Class.put(str12, Character.class);
        String str13 = "java.lang.Double";
        name2Class.put(str13, Double.class);
        String str14 = "valueOf";
        String str15 = "java.lang.Float";
        name2Class.put(str15, Float.class);
        String str16 = str15;
        name2Class.put("java.lang.Integer", Integer.class);
        name2Class.put("java.lang.Long", Long.class);
        name2Class.put("java.lang.Short", Short.class);
        name2Class.put("Boolean", Boolean.class);
        name2Class.put("Byte", Byte.class);
        name2Class.put("Character", Character.class);
        name2Class.put("Double", Double.class);
        name2Class.put("Float", Float.class);
        name2Class.put("Integer", Integer.class);
        name2Class.put("Long", Long.class);
        name2Class.put("Short", Short.class);
        name2Class.put(null, Void.TYPE);
        name2Class.put("string", String.class);
        name2Class.put("String", String.class);
        name2Class.put("java.lang.String", String.class);
        class2Name.put(Boolean.TYPE, str);
        class2Name.put(Byte.TYPE, str2);
        class2Name.put(Character.TYPE, str3);
        class2Name.put(Double.TYPE, str4);
        class2Name.put(Float.TYPE, str5);
        class2Name.put(Integer.TYPE, str6);
        class2Name.put(Long.TYPE, str7);
        class2Name.put(Short.TYPE, str8);
        class2Name.put(Void.TYPE, str9);
        class2Name.put(Boolean.class, str10);
        class2Name.put(Byte.class, str11);
        class2Name.put(Character.class, str12);
        class2Name.put(Double.class, str13);
        class2Name.put(Float.class, str16);
        class2Name.put(Integer.class, "java.lang.Integer");
        class2Name.put(Long.class, "java.lang.Long");
        class2Name.put(Short.class, "java.lang.Short");
        class2Name.put(null, str9);
        class2Name.put(String.class, "java.lang.String");
        try {
            Class[] clsArr = new Class[]{String.class};
            str2 = str14;
            class2Value.put(Boolean.TYPE, Boolean.class.getMethod(str2, clsArr));
            class2Value.put(Byte.TYPE, Byte.class.getMethod(str2, clsArr));
            class2Value.put(Double.TYPE, Double.class.getMethod(str2, clsArr));
            class2Value.put(Float.TYPE, Float.class.getMethod(str2, clsArr));
            class2Value.put(Integer.TYPE, Integer.class.getMethod(str2, clsArr));
            class2Value.put(Long.TYPE, Long.class.getMethod(str2, clsArr));
            class2Value.put(Short.TYPE, Short.class.getMethod(str2, clsArr));
            class2Value.put(Boolean.class, Boolean.class.getMethod(str2, clsArr));
            class2Value.put(Byte.class, Byte.class.getMethod(str2, clsArr));
            class2Value.put(Double.class, Double.class.getMethod(str2, clsArr));
            class2Value.put(Float.class, Float.class.getMethod(str2, clsArr));
            class2Value.put(Integer.class, Integer.class.getMethod(str2, clsArr));
            class2Value.put(Long.class, Long.class.getMethod(str2, clsArr));
            class2Value.put(Short.class, Short.class.getMethod(str2, clsArr));
        } catch (Throwable e) {
            throw new Error(e);
        }
    }

    public static <T> List<T> asList(T[] tArr) {
        if (tArr == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(tArr);
    }

    public static Class<?> fromName(String str) {
        return (Class) name2Class.get(str);
    }

    public static String toName(Class<?> cls) {
        return (String) class2Name.get(cls);
    }

    public static java.lang.Object valueOf(java.lang.Class<?> r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = java.lang.String.class;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1 = r5.equals(r1);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        if (r1 == 0) goto L_0x000a;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x0009:
        return r6;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x000a:
        r1 = class2Value;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1 = r1.get(r5);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1 = (java.lang.reflect.Method) r1;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r2 = 1;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r3 = 0;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        if (r1 == 0) goto L_0x001f;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x0016:
        r5 = new java.lang.Object[r2];	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r5[r3] = r6;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r5 = r1.invoke(r0, r5);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        return r5;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x001f:
        r1 = java.lang.Character.TYPE;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1 = r5.equals(r1);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        if (r1 != 0) goto L_0x0043;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x0027:
        r1 = java.lang.Character.class;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1 = r5.equals(r1);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        if (r1 == 0) goto L_0x0030;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x002f:
        goto L_0x0043;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x0030:
        r1 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r4 = java.lang.String.class;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1[r3] = r4;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r5 = r5.getConstructor(r1);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1 = new java.lang.Object[r2];	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r1[r3] = r6;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r5 = r5.newInstance(r1);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        return r5;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
    L_0x0043:
        r5 = new java.lang.Character;	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r6 = r6.charAt(r3);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        r5.<init>(r6);	 Catch:{ NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, NoSuchMethodException -> 0x005e, InvocationTargetException -> 0x004d }
        return r5;
    L_0x004d:
        r5 = move-exception;
        r6 = r5.getTargetException();
        r6 = r6 instanceof java.lang.Error;
        if (r6 != 0) goto L_0x0057;
    L_0x0056:
        goto L_0x005e;
    L_0x0057:
        r5 = r5.getTargetException();
        r5 = (java.lang.Error) r5;
        throw r5;
    L_0x005e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.TypeUtil.valueOf(java.lang.Class, java.lang.String):java.lang.Object");
    }

    public static Object valueOf(String str, String str2) {
        return valueOf(fromName(str), str2);
    }

    public static int parseInt(String str, int i, int i2, int i3) throws NumberFormatException {
        if (i2 < 0) {
            i2 = str.length() - i;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int convertHexDigit = convertHexDigit(str.charAt(i + i5));
            if (convertHexDigit < 0 || convertHexDigit >= i3) {
                throw new NumberFormatException(str.substring(i, i2 + i));
            }
            i4 = (i4 * i3) + convertHexDigit;
        }
        return i4;
    }

    public static int parseInt(byte[] bArr, int i, int i2, int i3) throws NumberFormatException {
        if (i2 < 0) {
            i2 = bArr.length - i;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            char c = (char) (bArr[i + i5] & 255);
            int i6 = c - 48;
            if (i6 < 0 || i6 >= i3 || i6 >= 10) {
                int i7 = c + 10;
                i6 = i7 - 65;
                if (i6 < 10 || i6 >= i3) {
                    i6 = i7 - 97;
                }
            }
            if (i6 < 0 || i6 >= i3) {
                throw new NumberFormatException(new String(bArr, i, i2));
            }
            i4 = (i4 * i3) + i6;
        }
        return i4;
    }

    public static byte[] parseBytes(String str, int i) {
        byte[] bArr = new byte[(str.length() / 2)];
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            bArr[i2 / 2] = (byte) parseInt(str, i2, 2, i);
        }
        return bArr;
    }

    public static String toString(byte[] bArr, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        for (byte b : bArr) {
            int i2 = b & 255;
            int i3 = ((i2 / i) % i) + 48;
            if (i3 > 57) {
                i3 = ((i3 - 48) - 10) + 97;
            }
            stringBuilder.append((char) i3);
            i2 = (i2 % i) + 48;
            if (i2 > 57) {
                i2 = ((i2 - 48) - 10) + 97;
            }
            stringBuilder.append((char) i2);
        }
        return stringBuilder.toString();
    }

    public static byte convertHexDigit(byte b) {
        byte b2 = (byte) (((b & 31) + ((b >> 6) * 25)) - 16);
        if (b2 >= (byte) 0 && b2 <= (byte) 15) {
            return b2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("!hex ");
        stringBuilder.append(b);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static int convertHexDigit(int i) {
        int i2 = ((i & 31) + ((i >> 6) * 25)) - 16;
        if (i2 >= 0 && i2 <= 15) {
            return i2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("!hex ");
        stringBuilder.append(i);
        throw new NumberFormatException(stringBuilder.toString());
    }

    public static void toHex(byte b, Appendable appendable) {
        int i = ((b & 240) >> 4) & 15;
        int i2 = 55;
        try {
            appendable.append((char) ((i > 9 ? 55 : 48) + i));
            b &= 15;
            if (b <= (byte) 9) {
                i2 = 48;
            }
            appendable.append((char) (i2 + b));
        } catch (byte b2) {
            throw new RuntimeException(b2);
        }
    }

    public static void toHex(int i, Appendable appendable) throws IOException {
        int i2 = ((-268435456 & i) >> 28) & 15;
        int i3 = 55;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i2 = ((251658240 & i) >> 24) & 15;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i2 = ((15728640 & i) >> 20) & 15;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i2 = ((983040 & i) >> 16) & 15;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i2 = ((CpioConstants.S_IFMT & i) >> 12) & 15;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i2 = ((i & 3840) >> 8) & 15;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i2 = ((i & 240) >> 4) & 15;
        appendable.append((char) ((i2 > 9 ? 55 : 48) + i2));
        i &= 15;
        if (i <= 9) {
            i3 = 48;
        }
        appendable.append((char) (i3 + i));
        Integer.toString(0, 36);
    }

    public static void toHex(long j, Appendable appendable) throws IOException {
        toHex((int) (j >> 32), appendable);
        toHex((int) j, appendable);
    }

    public static String toHexString(byte b) {
        return toHexString(new byte[]{b}, 0, 1);
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length);
    }

    public static String toHexString(byte[] bArr, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i3 = i; i3 < i + i2; i3++) {
            int i4 = bArr[i3] & 255;
            int i5 = ((i4 / 16) % 16) + 48;
            if (i5 > 57) {
                i5 = ((i5 - 48) - 10) + 65;
            }
            stringBuilder.append((char) i5);
            i4 = (i4 % 16) + 48;
            if (i4 > 57) {
                i4 = ((i4 - 48) - 10) + 97;
            }
            stringBuilder.append((char) i4);
        }
        return stringBuilder.toString();
    }

    public static byte[] fromHexString(String str) {
        if (str.length() % 2 == 0) {
            byte[] bArr = new byte[(str.length() / 2)];
            for (int i = 0; i < bArr.length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) & 255);
            }
            return bArr;
        }
        throw new IllegalArgumentException(str);
    }

    public static void dump(Class<?> cls) {
        PrintStream printStream = System.err;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Dump: ");
        stringBuilder.append(cls);
        printStream.println(stringBuilder.toString());
        dump(cls.getClassLoader());
    }

    public static void dump(ClassLoader classLoader) {
        System.err.println("Dump Loaders:");
        while (classLoader != null) {
            PrintStream printStream = System.err;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("  loader ");
            stringBuilder.append(classLoader);
            printStream.println(stringBuilder.toString());
            classLoader = classLoader.getParent();
        }
    }

    public static byte[] readLine(InputStream inputStream) throws IOException {
        Object obj = new byte[256];
        int i = 0;
        int i2 = 0;
        while (true) {
            int read = inputStream.read();
            if (read < 0) {
                break;
            }
            i++;
            if (i != 1 || read != LF) {
                if (read == CR) {
                    break;
                } else if (read == LF) {
                    break;
                } else {
                    if (i2 >= obj.length) {
                        Object obj2 = new byte[(obj.length + 256)];
                        System.arraycopy(obj, 0, obj2, 0, obj.length);
                        obj = obj2;
                    }
                    int i3 = i2 + 1;
                    obj[i2] = (byte) read;
                    i2 = i3;
                }
            }
        }
        if (read == -1 && i2 == 0) {
            return null;
        }
        if (read == CR && inputStream.available() >= 1 && inputStream.markSupported()) {
            inputStream.mark(1);
            if (inputStream.read() != LF) {
                inputStream.reset();
            }
        }
        inputStream = new byte[i2];
        System.arraycopy(obj, 0, inputStream, 0, i2);
        return inputStream;
    }

    public static URL jarFor(String str) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.replace('.', IOUtils.DIR_SEPARATOR_UNIX));
            stringBuilder.append(".class");
            str = Loader.getResource(null, stringBuilder.toString(), false).toString();
            if (str.startsWith("jar:file:")) {
                return new URL(str.substring(4, str.indexOf("!/")));
            }
        } catch (String str2) {
            LOG.ignore(str2);
        }
        return null;
    }

    public static Object call(Class<?> cls, String str, Object obj, Object[] objArr) throws InvocationTargetException, NoSuchMethodException {
        Method[] methods = cls.getMethods();
        int i = 0;
        while (methods != null && i < methods.length) {
            if (methods[i].getName().equals(str)) {
                if (methods[i].getParameterTypes().length == objArr.length) {
                    if (Modifier.isStatic(methods[i].getModifiers()) == (obj == null)) {
                        if (obj != null || methods[i].getDeclaringClass() == r5) {
                            try {
                                cls = methods[i].invoke(obj, objArr);
                                return cls;
                            } catch (Throwable e) {
                                LOG.ignore(e);
                            } catch (Throwable e2) {
                                LOG.ignore(e2);
                            }
                        }
                    }
                }
            }
            i++;
        }
        throw new NoSuchMethodException(str);
    }
}
