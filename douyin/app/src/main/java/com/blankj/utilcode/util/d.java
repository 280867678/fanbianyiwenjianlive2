package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: ArrayUtils.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3558a = -1;

    /* compiled from: ArrayUtils.java */
    /* loaded from: classes.dex */
    public interface a<E> {
        void a(int i, E e);
    }

    private d() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int a(@Nullable Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    @NonNull
    public static long[] b(long... jArr) {
        if (jArr != null) {
            return jArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newLongArray() marked by @androidx.annotation.NonNull");
    }

    public static void c(long[] jArr) {
        if (jArr != null) {
            int length = jArr.length - 1;
            for (int i = 0; length > i; i++) {
                long j = jArr[length];
                jArr[length] = jArr[i];
                jArr[i] = j;
                length--;
            }
        }
    }

    @Nullable
    public static int[] d(@Nullable int[] iArr, int i, int i2) {
        return (int[]) a((Object) iArr, i, i2);
    }

    @Nullable
    public static <T> T[] e(@Nullable T[] tArr) {
        if (tArr == null) {
            return null;
        }
        return (T[]) a((Object[]) tArr, 0, tArr.length);
    }

    @NonNull
    public static <T> T[] f(T... tArr) {
        if (tArr != null) {
            return tArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newArray() marked by @androidx.annotation.NonNull");
    }

    public static <T> void g(T[] tArr) {
        if (tArr != null) {
            int length = tArr.length - 1;
            for (int i = 0; length > i; i++) {
                T t = tArr[length];
                tArr[length] = tArr[i];
                tArr[i] = t;
                length--;
            }
        }
    }

    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        return a(obj) == a(obj2);
    }

    @NonNull
    public static int[] b(int... iArr) {
        if (iArr != null) {
            return iArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newIntArray() marked by @androidx.annotation.NonNull");
    }

    public static int d(@Nullable Object[] objArr, @Nullable Object obj) {
        return b(objArr, obj, Integer.MAX_VALUE);
    }

    @Nullable
    public static Object[] e(@Nullable Object[] objArr, @Nullable Object obj) {
        int c2 = c(objArr, obj);
        if (c2 == -1) {
            return e(objArr);
        }
        return a(objArr, c2);
    }

    @Nullable
    public static int[] f(@Nullable int[] iArr, int i) {
        int c2 = c(iArr, i);
        if (c2 == -1) {
            return a(iArr);
        }
        return e(iArr, c2);
    }

    @Nullable
    public static Object a(@Nullable Object obj, int i) {
        return a(obj, i, (Object) null);
    }

    @NonNull
    public static short[] b(short... sArr) {
        if (sArr != null) {
            return sArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newShortArray() marked by @androidx.annotation.NonNull");
    }

    public static int d(@Nullable long[] jArr, long j) {
        return b(jArr, j, Integer.MAX_VALUE);
    }

    @Nullable
    public static Object a(@Nullable Object obj, int i, @Nullable Object obj2) {
        if (obj == null) {
            return obj2;
        }
        try {
            return Array.get(obj, i);
        } catch (Exception unused) {
            return obj2;
        }
    }

    @NonNull
    public static char[] b(char... cArr) {
        if (cArr != null) {
            return cArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newCharArray() marked by @androidx.annotation.NonNull");
    }

    public static int d(@Nullable int[] iArr, int i) {
        return c(iArr, i, Integer.MAX_VALUE);
    }

    @Nullable
    public static long[] a(@Nullable long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return a(jArr, 0, jArr.length);
    }

    @NonNull
    public static byte[] b(byte... bArr) {
        if (bArr != null) {
            return bArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newByteArray() marked by @androidx.annotation.NonNull");
    }

    public static void c(int[] iArr) {
        if (iArr != null) {
            int length = iArr.length - 1;
            for (int i = 0; length > i; i++) {
                int i2 = iArr[length];
                iArr[length] = iArr[i];
                iArr[i] = i2;
                length--;
            }
        }
    }

    public static int d(@Nullable short[] sArr, short s) {
        return b(sArr, s, Integer.MAX_VALUE);
    }

    @Nullable
    public static boolean[] e(@Nullable boolean[] zArr, boolean z) {
        int c2 = c(zArr, z);
        if (c2 == -1) {
            return a(zArr);
        }
        return a(zArr, c2);
    }

    @Nullable
    public static int[] a(@Nullable int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return d(iArr, 0, iArr.length);
    }

    @NonNull
    public static double[] b(double... dArr) {
        if (dArr != null) {
            return dArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newDoubleArray() marked by @androidx.annotation.NonNull");
    }

    public static int d(@Nullable char[] cArr, char c2) {
        return b(cArr, c2, Integer.MAX_VALUE);
    }

    @Nullable
    public static short[] a(@Nullable short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return a(sArr, 0, sArr.length);
    }

    @NonNull
    public static float[] b(float... fArr) {
        if (fArr != null) {
            return fArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newFloatArray() marked by @androidx.annotation.NonNull");
    }

    public static int d(@Nullable byte[] bArr, byte b2) {
        return b(bArr, b2, Integer.MAX_VALUE);
    }

    @Nullable
    public static char[] a(@Nullable char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return a(cArr, 0, cArr.length);
    }

    @NonNull
    public static boolean[] b(boolean... zArr) {
        if (zArr != null) {
            return zArr;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.newBooleanArray() marked by @androidx.annotation.NonNull");
    }

    public static int d(@Nullable double[] dArr, double d2) {
        return b(dArr, d2, Integer.MAX_VALUE);
    }

    @Nullable
    public static byte[] e(@Nullable byte[] bArr, byte b2) {
        int c2 = c(bArr, b2);
        if (c2 == -1) {
            return a(bArr);
        }
        return a(bArr, c2);
    }

    @Nullable
    public static byte[] a(@Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return a(bArr, 0, bArr.length);
    }

    public static boolean b(@Nullable Object obj) {
        return a(obj) == 0;
    }

    public static void c(short[] sArr) {
        if (sArr != null) {
            int length = sArr.length - 1;
            for (int i = 0; length > i; i++) {
                short s = sArr[length];
                sArr[length] = sArr[i];
                sArr[i] = s;
                length--;
            }
        }
    }

    public static int d(@Nullable float[] fArr, float f) {
        return b(fArr, f, Integer.MAX_VALUE);
    }

    @Nullable
    public static double[] a(@Nullable double[] dArr) {
        if (dArr == null) {
            return null;
        }
        return a(dArr, 0, dArr.length);
    }

    public static void b(@Nullable Object obj, int i, @Nullable Object obj2) {
        if (obj != null) {
            Array.set(obj, i, obj2);
        }
    }

    public static int d(@Nullable boolean[] zArr, boolean z) {
        return b(zArr, z, Integer.MAX_VALUE);
    }

    @Nullable
    public static float[] a(@Nullable float[] fArr) {
        if (fArr == null) {
            return null;
        }
        return a(fArr, 0, fArr.length);
    }

    public static boolean b(@Nullable Object[] objArr, @Nullable Object[] objArr2) {
        return Arrays.deepEquals(objArr, objArr2);
    }

    @Nullable
    public static Boolean[] d(@Nullable boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        if (zArr.length == 0) {
            return new Boolean[0];
        }
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            boolArr[i] = zArr[i] ? Boolean.TRUE : Boolean.FALSE;
        }
        return boolArr;
    }

    @Nullable
    public static char[] e(@Nullable char[] cArr, char c2) {
        int c3 = c(cArr, c2);
        if (c3 == -1) {
            return a(cArr);
        }
        return a(cArr, c3);
    }

    @Nullable
    public static boolean[] a(@Nullable boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        return a(zArr, 0, zArr.length);
    }

    public static boolean b(boolean[] zArr, boolean[] zArr2) {
        return Arrays.equals(zArr, zArr2);
    }

    @Nullable
    public static <T> T[] a(@Nullable T[] tArr, int i, int i2) {
        return (T[]) ((Object[]) a((Object) tArr, i, i2));
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static void c(char[] cArr) {
        if (cArr != null) {
            int length = cArr.length - 1;
            for (int i = 0; length > i; i++) {
                char c2 = cArr[length];
                cArr[length] = cArr[i];
                cArr[i] = c2;
                length--;
            }
        }
    }

    @Nullable
    public static long[] a(@Nullable long[] jArr, int i, int i2) {
        return (long[]) a((Object) jArr, i, i2);
    }

    public static boolean b(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    @Nullable
    public static double[] e(@Nullable double[] dArr, double d2) {
        int c2 = c(dArr, d2);
        if (c2 == -1) {
            return a(dArr);
        }
        return a(dArr, c2);
    }

    @Nullable
    public static short[] a(@Nullable short[] sArr, int i, int i2) {
        return (short[]) a((Object) sArr, i, i2);
    }

    public static boolean b(double[] dArr, double[] dArr2) {
        return Arrays.equals(dArr, dArr2);
    }

    @NonNull
    public static <T> List<T> d(@Nullable T... tArr) {
        List<T> unmodifiableList = Collections.unmodifiableList(c((Object[]) tArr));
        if (unmodifiableList != null) {
            return unmodifiableList;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.asUnmodifiableList() marked by @androidx.annotation.NonNull");
    }

    @Nullable
    public static char[] a(@Nullable char[] cArr, int i, int i2) {
        return (char[]) a((Object) cArr, i, i2);
    }

    public static boolean b(float[] fArr, float[] fArr2) {
        return Arrays.equals(fArr, fArr2);
    }

    public static void d(@Nullable byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            Arrays.sort(bArr);
        }
    }

    @Nullable
    public static byte[] a(@Nullable byte[] bArr, int i, int i2) {
        return (byte[]) a((Object) bArr, i, i2);
    }

    public static boolean b(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    public static void c(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length - 1;
            for (int i = 0; length > i; i++) {
                byte b2 = bArr[length];
                bArr[length] = bArr[i];
                bArr[i] = b2;
                length--;
            }
        }
    }

    @Nullable
    public static float[] e(@Nullable float[] fArr, float f) {
        int c2 = c(fArr, f);
        if (c2 == -1) {
            return a(fArr);
        }
        return a(fArr, c2);
    }

    @Nullable
    public static double[] a(@Nullable double[] dArr, int i, int i2) {
        return (double[]) a((Object) dArr, i, i2);
    }

    public static boolean b(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    public static void d(@Nullable char[] cArr) {
        if (cArr != null && cArr.length >= 2) {
            Arrays.sort(cArr);
        }
    }

    @Nullable
    public static float[] a(@Nullable float[] fArr, int i, int i2) {
        return (float[]) a((Object) fArr, i, i2);
    }

    private static Object b(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null && obj2 == null) {
            return null;
        }
        if (obj == null) {
            return c(obj2);
        }
        if (obj2 == null) {
            return c(obj);
        }
        int a2 = a(obj);
        int a3 = a(obj2);
        Object newInstance = Array.newInstance(obj.getClass().getComponentType(), a2 + a3);
        System.arraycopy(obj, 0, newInstance, 0, a2);
        System.arraycopy(obj2, 0, newInstance, a2, a3);
        return newInstance;
    }

    @Nullable
    public static boolean[] a(@Nullable boolean[] zArr, int i, int i2) {
        return (boolean[]) a((Object) zArr, i, i2);
    }

    public static void d(@Nullable double[] dArr) {
        if (dArr != null && dArr.length >= 2) {
            Arrays.sort(dArr);
        }
    }

    @Nullable
    public static int[] e(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return null;
        }
        return (int[]) b((Object) iArr, i);
    }

    @Nullable
    private static Object a(@Nullable Object obj, int i, int i2) {
        if (obj == null) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        int a2 = a(obj);
        if (i2 > a2) {
            i2 = a2;
        }
        int i3 = i2 - i;
        Class<?> componentType = obj.getClass().getComponentType();
        if (i3 <= 0) {
            return Array.newInstance(componentType, 0);
        }
        Object newInstance = Array.newInstance(componentType, i3);
        System.arraycopy(obj, i, newInstance, 0, i3);
        return newInstance;
    }

    public static void c(double[] dArr) {
        if (dArr != null) {
            int length = dArr.length - 1;
            for (int i = 0; length > i; i++) {
                double d2 = dArr[length];
                dArr[length] = dArr[i];
                dArr[i] = d2;
                length--;
            }
        }
    }

    @Nullable
    public static long[] e(@Nullable long[] jArr, long j) {
        int c2 = c(jArr, j);
        if (c2 == -1) {
            return a(jArr);
        }
        return a(jArr, c2);
    }

    public static void d(@Nullable float[] fArr) {
        if (fArr != null && fArr.length >= 2) {
            Arrays.sort(fArr);
        }
    }

    public static void d(@Nullable int[] iArr) {
        if (iArr != null && iArr.length >= 2) {
            Arrays.sort(iArr);
        }
    }

    @Nullable
    public static short[] e(@Nullable short[] sArr, short s) {
        int c2 = c(sArr, s);
        if (c2 == -1) {
            return a(sArr);
        }
        return a(sArr, c2);
    }

    public static void c(float[] fArr) {
        if (fArr != null) {
            int length = fArr.length - 1;
            for (int i = 0; length > i; i++) {
                float f = fArr[length];
                fArr[length] = fArr[i];
                fArr[i] = f;
                length--;
            }
        }
    }

    @NonNull
    public static <T> T[] a(@Nullable T[] tArr, @Nullable T t) {
        Class cls;
        if (tArr != null) {
            cls = tArr.getClass();
        } else {
            cls = t != null ? t.getClass() : Object.class;
        }
        T[] tArr2 = (T[]) ((Object[]) a(tArr, t, cls));
        if (tArr2 != null) {
            return tArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @Nullable
    private static Object b(@Nullable Object obj, int i, @Nullable Object obj2, Class cls) {
        if (obj == null && obj2 == null) {
            return null;
        }
        int a2 = a(obj);
        int a3 = a(obj2);
        if (a2 == 0) {
            if (i == 0) {
                return c(obj2);
            }
            throw new IndexOutOfBoundsException("Index: " + i + ", array1 Length: 0");
        } else if (a3 == 0) {
            return c(obj);
        } else {
            if (i > a2 || i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + ", array1 Length: " + a2);
            }
            Object newInstance = Array.newInstance(obj.getClass().getComponentType(), a2 + a3);
            if (i == a2) {
                System.arraycopy(obj, 0, newInstance, 0, a2);
                System.arraycopy(obj2, 0, newInstance, a2, a3);
            } else if (i == 0) {
                System.arraycopy(obj2, 0, newInstance, 0, a3);
                System.arraycopy(obj, 0, newInstance, a3, a2);
            } else {
                System.arraycopy(obj, 0, newInstance, 0, i);
                System.arraycopy(obj2, 0, newInstance, i, a3);
                System.arraycopy(obj, i, newInstance, a3 + i, a2 - i);
            }
            return newInstance;
        }
    }

    public static void d(@Nullable long[] jArr) {
        if (jArr != null && jArr.length >= 2) {
            Arrays.sort(jArr);
        }
    }

    @Nullable
    public static Character[] e(@Nullable char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length == 0) {
            return new Character[0];
        }
        Character[] chArr = new Character[cArr.length];
        for (int i = 0; i < cArr.length; i++) {
            chArr[i] = new Character(cArr[i]);
        }
        return chArr;
    }

    @NonNull
    public static boolean[] a(@Nullable boolean[] zArr, boolean z) {
        boolean[] zArr2 = (boolean[]) a(zArr, Boolean.valueOf(z), Boolean.TYPE);
        if (zArr2 != null) {
            return zArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static void d(@Nullable short[] sArr) {
        if (sArr != null && sArr.length >= 2) {
            Arrays.sort(sArr);
        }
    }

    @NonNull
    public static byte[] a(@Nullable byte[] bArr, byte b2) {
        byte[] bArr2 = (byte[]) a(bArr, Byte.valueOf(b2), Byte.TYPE);
        if (bArr2 != null) {
            return bArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static void c(boolean[] zArr) {
        if (zArr != null) {
            int length = zArr.length - 1;
            for (int i = 0; length > i; i++) {
                boolean z = zArr[length];
                zArr[length] = zArr[i];
                zArr[i] = z;
                length--;
            }
        }
    }

    @NonNull
    public static char[] a(@Nullable char[] cArr, char c2) {
        char[] cArr2 = (char[]) a(cArr, Character.valueOf(c2), Character.TYPE);
        if (cArr2 != null) {
            return cArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static String d(@Nullable Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof Object[]) {
            String deepToString = Arrays.deepToString((Object[]) obj);
            if (deepToString != null) {
                return deepToString;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof boolean[]) {
            String arrays = Arrays.toString((boolean[]) obj);
            if (arrays != null) {
                return arrays;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof byte[]) {
            String arrays2 = Arrays.toString((byte[]) obj);
            if (arrays2 != null) {
                return arrays2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof char[]) {
            String arrays3 = Arrays.toString((char[]) obj);
            if (arrays3 != null) {
                return arrays3;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof double[]) {
            String arrays4 = Arrays.toString((double[]) obj);
            if (arrays4 != null) {
                return arrays4;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof float[]) {
            String arrays5 = Arrays.toString((float[]) obj);
            if (arrays5 != null) {
                return arrays5;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof int[]) {
            String arrays6 = Arrays.toString((int[]) obj);
            if (arrays6 != null) {
                return arrays6;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof long[]) {
            String arrays7 = Arrays.toString((long[]) obj);
            if (arrays7 != null) {
                return arrays7;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else if (obj instanceof short[]) {
            String arrays8 = Arrays.toString((short[]) obj);
            if (arrays8 != null) {
                return arrays8;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.toString() marked by @androidx.annotation.NonNull");
        } else {
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }
    }

    @NonNull
    public static double[] a(@Nullable double[] dArr, double d2) {
        double[] dArr2 = (double[]) a(dArr, Double.valueOf(d2), Double.TYPE);
        if (dArr2 != null) {
            return dArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @Nullable
    public static Long[] e(@Nullable long[] jArr) {
        if (jArr == null) {
            return null;
        }
        if (jArr.length == 0) {
            return new Long[0];
        }
        Long[] lArr = new Long[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            lArr[i] = new Long(jArr[i]);
        }
        return lArr;
    }

    @NonNull
    public static float[] a(@Nullable float[] fArr, float f) {
        float[] fArr2 = (float[]) a(fArr, Float.valueOf(f), Float.TYPE);
        if (fArr2 != null) {
            return fArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static int[] a(@Nullable int[] iArr, int i) {
        int[] iArr2 = (int[]) a(iArr, Integer.valueOf(i), Integer.TYPE);
        if (iArr2 != null) {
            return iArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @Nullable
    private static Object c(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return a(obj, 0, a(obj));
    }

    @NonNull
    public static long[] a(@Nullable long[] jArr, long j) {
        long[] jArr2 = (long[]) a(jArr, Long.valueOf(j), Long.TYPE);
        if (jArr2 != null) {
            return jArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static int c(@Nullable Object[] objArr, @Nullable Object obj) {
        return a(objArr, obj, 0);
    }

    @NonNull
    public static short[] a(@Nullable short[] sArr, short s) {
        short[] sArr2 = (short[]) a(sArr, Short.valueOf(s), Short.TYPE);
        if (sArr2 != null) {
            return sArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static int c(@Nullable long[] jArr, long j) {
        return a(jArr, j, 0);
    }

    @Nullable
    public static Integer[] e(@Nullable int[] iArr) {
        if (iArr == null) {
            return null;
        }
        if (iArr.length == 0) {
            return new Integer[0];
        }
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = new Integer(iArr[i]);
        }
        return numArr;
    }

    @NonNull
    private static Object a(@Nullable Object obj, @Nullable Object obj2, Class cls) {
        int i;
        Object obj3;
        if (obj != null) {
            i = a(obj);
            obj3 = Array.newInstance(obj.getClass().getComponentType(), i + 1);
            System.arraycopy(obj, 0, obj3, 0, i);
        } else {
            obj3 = Array.newInstance(cls, 1);
            i = 0;
        }
        Array.set(obj3, i, obj2);
        if (obj3 != null) {
            return obj3;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.realAddOne() marked by @androidx.annotation.NonNull");
    }

    public static int c(@Nullable int[] iArr, int i) {
        return b(iArr, i, 0);
    }

    public static int c(@Nullable int[] iArr, int i, int i2) {
        if (iArr == null || i2 < 0) {
            return -1;
        }
        if (i2 >= iArr.length) {
            i2 = iArr.length - 1;
        }
        while (i2 >= 0) {
            if (i == iArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    @Nullable
    public static Short[] e(@Nullable short[] sArr) {
        if (sArr == null) {
            return null;
        }
        if (sArr.length == 0) {
            return new Short[0];
        }
        Short[] shArr = new Short[sArr.length];
        for (int i = 0; i < sArr.length; i++) {
            shArr[i] = new Short(sArr[i]);
        }
        return shArr;
    }

    @NonNull
    private static Object b(@NonNull Object obj, int i) {
        if (obj != null) {
            int a2 = a(obj);
            if (i < 0 || i >= a2) {
                throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + a2);
            }
            int i2 = a2 - 1;
            Object newInstance = Array.newInstance(obj.getClass().getComponentType(), i2);
            System.arraycopy(obj, 0, newInstance, 0, i);
            if (i < i2) {
                System.arraycopy(obj, i + 1, newInstance, i, (a2 - i) - 1);
            }
            if (newInstance != null) {
                return newInstance;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.remove() marked by @androidx.annotation.NonNull");
        }
        throw new NullPointerException("Argument 'array' of type Object (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static int c(@Nullable short[] sArr, short s) {
        return a(sArr, s, 0);
    }

    public static int c(@Nullable char[] cArr, char c2) {
        return a(cArr, c2, 0);
    }

    @Nullable
    public static <T> T[] a(@Nullable T[] tArr, @Nullable T[] tArr2) {
        return (T[]) ((Object[]) b((Object) tArr, (Object) tArr2));
    }

    public static int c(@Nullable byte[] bArr, byte b2) {
        return a(bArr, b2, 0);
    }

    @Nullable
    public static boolean[] a(@Nullable boolean[] zArr, @Nullable boolean[] zArr2) {
        return (boolean[]) b((Object) zArr, (Object) zArr2);
    }

    public static int c(@Nullable double[] dArr, double d2) {
        return a(dArr, d2, 0);
    }

    @Nullable
    public static Byte[] e(@Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return new Byte[0];
        }
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = new Byte(bArr[i]);
        }
        return bArr2;
    }

    @Nullable
    public static char[] a(@Nullable char[] cArr, @Nullable char[] cArr2) {
        return (char[]) b((Object) cArr, (Object) cArr2);
    }

    public static int c(@Nullable double[] dArr, double d2, double d3) {
        return b(dArr, d2, Integer.MAX_VALUE, d3);
    }

    @Nullable
    public static byte[] a(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        return (byte[]) b((Object) bArr, (Object) bArr2);
    }

    public static int c(@Nullable float[] fArr, float f) {
        return a(fArr, f, 0);
    }

    @Nullable
    public static short[] a(@Nullable short[] sArr, @Nullable short[] sArr2) {
        return (short[]) b((Object) sArr, (Object) sArr2);
    }

    public static int c(@Nullable boolean[] zArr, boolean z) {
        return a(zArr, z, 0);
    }

    @Nullable
    public static int[] a(@Nullable int[] iArr, @Nullable int[] iArr2) {
        return (int[]) b((Object) iArr, (Object) iArr2);
    }

    public static int b(@Nullable Object[] objArr, @Nullable Object obj, int i) {
        if (objArr == null || i < 0) {
            return -1;
        }
        if (i >= objArr.length) {
            i = objArr.length - 1;
        }
        if (obj == null) {
            while (i >= 0) {
                if (objArr[i] == null) {
                    return i;
                }
                i--;
            }
        } else {
            while (i >= 0) {
                if (obj.equals(objArr[i])) {
                    return i;
                }
                i--;
            }
        }
        return -1;
    }

    @NonNull
    public static <T> List<T> c(@Nullable T... tArr) {
        if (tArr == null || tArr.length == 0) {
            List<T> emptyList = Collections.emptyList();
            if (emptyList != null) {
                return emptyList;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.asList() marked by @androidx.annotation.NonNull");
        }
        List<T> asList = Arrays.asList(tArr);
        if (asList != null) {
            return asList;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.asList() marked by @androidx.annotation.NonNull");
    }

    @Nullable
    public static Double[] e(@Nullable double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return new Double[0];
        }
        Double[] dArr2 = new Double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = new Double(dArr[i]);
        }
        return dArr2;
    }

    @Nullable
    public static long[] a(@Nullable long[] jArr, @Nullable long[] jArr2) {
        return (long[]) b((Object) jArr, (Object) jArr2);
    }

    @Nullable
    public static float[] a(@Nullable float[] fArr, @Nullable float[] fArr2) {
        return (float[]) b((Object) fArr, (Object) fArr2);
    }

    @Nullable
    public static double[] a(@Nullable double[] dArr, @Nullable double[] dArr2) {
        return (double[]) b((Object) dArr, (Object) dArr2);
    }

    @Nullable
    public static <T> T[] a(@Nullable T[] tArr, int i, @Nullable T[] tArr2) {
        Class<?> cls;
        if (tArr != null) {
            cls = tArr.getClass().getComponentType();
        } else if (tArr2 == null) {
            return null;
        } else {
            cls = tArr2.getClass().getComponentType();
        }
        return (T[]) ((Object[]) b(tArr, i, tArr2, cls));
    }

    public static boolean b(@Nullable Object[] objArr, @Nullable Object obj) {
        return c(objArr, obj) != -1;
    }

    @Nullable
    public static Float[] e(@Nullable float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return new Float[0];
        }
        Float[] fArr2 = new Float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = new Float(fArr[i]);
        }
        return fArr2;
    }

    public static int b(@Nullable long[] jArr, long j, int i) {
        if (jArr == null || i < 0) {
            return -1;
        }
        if (i >= jArr.length) {
            i = jArr.length - 1;
        }
        while (i >= 0) {
            if (j == jArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @Nullable
    public static boolean[] a(@Nullable boolean[] zArr, int i, @Nullable boolean[] zArr2) {
        Object b2 = b(zArr, i, zArr2, Boolean.TYPE);
        if (b2 == null) {
            return null;
        }
        return (boolean[]) b2;
    }

    public static boolean b(@Nullable long[] jArr, long j) {
        return c(jArr, j) != -1;
    }

    public static char[] a(@Nullable char[] cArr, int i, @Nullable char[] cArr2) {
        Object b2 = b(cArr, i, cArr2, Character.TYPE);
        if (b2 == null) {
            return null;
        }
        return (char[]) b2;
    }

    public static int b(@Nullable int[] iArr, int i, int i2) {
        if (iArr == null) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < iArr.length) {
            if (i == iArr[i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Nullable
    public static byte[] a(@Nullable byte[] bArr, int i, @Nullable byte[] bArr2) {
        Object b2 = b(bArr, i, bArr2, Byte.TYPE);
        if (b2 == null) {
            return null;
        }
        return (byte[]) b2;
    }

    public static boolean b(@Nullable int[] iArr, int i) {
        return c(iArr, i) != -1;
    }

    public static int b(@Nullable short[] sArr, short s, int i) {
        if (sArr == null || i < 0) {
            return -1;
        }
        if (i >= sArr.length) {
            i = sArr.length - 1;
        }
        while (i >= 0) {
            if (s == sArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @Nullable
    public static short[] a(@Nullable short[] sArr, int i, @Nullable short[] sArr2) {
        Object b2 = b(sArr, i, sArr2, Short.TYPE);
        if (b2 == null) {
            return null;
        }
        return (short[]) b2;
    }

    @Nullable
    public static int[] a(@Nullable int[] iArr, int i, @Nullable int[] iArr2) {
        Object b2 = b(iArr, i, iArr2, Integer.TYPE);
        if (b2 == null) {
            return null;
        }
        return (int[]) b2;
    }

    public static boolean b(@Nullable short[] sArr, short s) {
        return c(sArr, s) != -1;
    }

    public static int b(@Nullable char[] cArr, char c2, int i) {
        if (cArr == null || i < 0) {
            return -1;
        }
        if (i >= cArr.length) {
            i = cArr.length - 1;
        }
        while (i >= 0) {
            if (c2 == cArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @Nullable
    public static long[] a(@Nullable long[] jArr, int i, @Nullable long[] jArr2) {
        Object b2 = b(jArr, i, jArr2, Long.TYPE);
        if (b2 == null) {
            return null;
        }
        return (long[]) b2;
    }

    @Nullable
    public static float[] a(@Nullable float[] fArr, int i, @Nullable float[] fArr2) {
        Object b2 = b(fArr, i, fArr2, Float.TYPE);
        if (b2 == null) {
            return null;
        }
        return (float[]) b2;
    }

    public static boolean b(@Nullable char[] cArr, char c2) {
        return c(cArr, c2) != -1;
    }

    public static int b(@Nullable byte[] bArr, byte b2, int i) {
        if (bArr == null || i < 0) {
            return -1;
        }
        if (i >= bArr.length) {
            i = bArr.length - 1;
        }
        while (i >= 0) {
            if (b2 == bArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @Nullable
    public static double[] a(@Nullable double[] dArr, int i, @Nullable double[] dArr2) {
        Object b2 = b(dArr, i, dArr2, Double.TYPE);
        if (b2 == null) {
            return null;
        }
        return (double[]) b2;
    }

    @NonNull
    public static <T> T[] a(@Nullable T[] tArr, int i, @Nullable T t) {
        Class<?> cls;
        if (tArr != null) {
            cls = tArr.getClass().getComponentType();
        } else if (t != null) {
            cls = t.getClass();
        } else {
            T[] tArr2 = (T[]) new Object[1];
            tArr2[0] = null;
            return tArr2;
        }
        T[] tArr3 = (T[]) ((Object[]) a(tArr, i, t, cls));
        if (tArr3 != null) {
            return tArr3;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static boolean b(@Nullable byte[] bArr, byte b2) {
        return c(bArr, b2) != -1;
    }

    public static int b(@Nullable double[] dArr, double d2, double d3) {
        return a(dArr, d2, 0, d3);
    }

    public static int b(@Nullable double[] dArr, double d2, int i) {
        if (b((Object) dArr) || i < 0) {
            return -1;
        }
        if (i >= dArr.length) {
            i = dArr.length - 1;
        }
        while (i >= 0) {
            if (d2 == dArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @NonNull
    public static boolean[] a(@Nullable boolean[] zArr, int i, boolean z) {
        boolean[] zArr2 = (boolean[]) a(zArr, i, Boolean.valueOf(z), Boolean.TYPE);
        if (zArr2 != null) {
            return zArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static char[] a(@Nullable char[] cArr, int i, char c2) {
        char[] cArr2 = (char[]) a(cArr, i, Character.valueOf(c2), Character.TYPE);
        if (cArr2 != null) {
            return cArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static byte[] a(@Nullable byte[] bArr, int i, byte b2) {
        byte[] bArr2 = (byte[]) a(bArr, i, Byte.valueOf(b2), Byte.TYPE);
        if (bArr2 != null) {
            return bArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static short[] a(@Nullable short[] sArr, int i, short s) {
        short[] sArr2 = (short[]) a(sArr, i, Short.valueOf(s), Short.TYPE);
        if (sArr2 != null) {
            return sArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static int b(@Nullable double[] dArr, double d2, int i, double d3) {
        if (b((Object) dArr) || i < 0) {
            return -1;
        }
        if (i >= dArr.length) {
            i = dArr.length - 1;
        }
        double d4 = d2 - d3;
        double d5 = d2 + d3;
        while (i >= 0) {
            if (dArr[i] >= d4 && dArr[i] <= d5) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @NonNull
    public static int[] a(@Nullable int[] iArr, int i, int i2) {
        int[] iArr2 = (int[]) a(iArr, i, Integer.valueOf(i2), Integer.TYPE);
        if (iArr2 != null) {
            return iArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static long[] a(@Nullable long[] jArr, int i, long j) {
        long[] jArr2 = (long[]) a(jArr, i, Long.valueOf(j), Long.TYPE);
        if (jArr2 != null) {
            return jArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static float[] a(@Nullable float[] fArr, int i, float f) {
        float[] fArr2 = (float[]) a(fArr, i, Float.valueOf(f), Float.TYPE);
        if (fArr2 != null) {
            return fArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static double[] a(@Nullable double[] dArr, int i, double d2) {
        double[] dArr2 = (double[]) a(dArr, i, Double.valueOf(d2), Double.TYPE);
        if (dArr2 != null) {
            return dArr2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.add() marked by @androidx.annotation.NonNull");
    }

    public static boolean b(@Nullable double[] dArr, double d2) {
        return c(dArr, d2) != -1;
    }

    @NonNull
    private static Object a(@Nullable Object obj, int i, @Nullable Object obj2, Class cls) {
        if (obj != null) {
            int length = Array.getLength(obj);
            if (i > length || i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + length);
            }
            Object newInstance = Array.newInstance(cls, length + 1);
            System.arraycopy(obj, 0, newInstance, 0, i);
            Array.set(newInstance, i, obj2);
            if (i < length) {
                System.arraycopy(obj, i, newInstance, i + 1, length - i);
            }
            if (newInstance != null) {
                return newInstance;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.realAdd() marked by @androidx.annotation.NonNull");
        } else if (i == 0) {
            Object newInstance2 = Array.newInstance(cls, 1);
            Array.set(newInstance2, 0, obj2);
            if (newInstance2 != null) {
                return newInstance2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ArrayUtils.realAdd() marked by @androidx.annotation.NonNull");
        } else {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: 0");
        }
    }

    public static int b(@Nullable float[] fArr, float f, int i) {
        if (b((Object) fArr) || i < 0) {
            return -1;
        }
        if (i >= fArr.length) {
            i = fArr.length - 1;
        }
        while (i >= 0) {
            if (f == fArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static boolean b(@Nullable float[] fArr, float f) {
        return c(fArr, f) != -1;
    }

    public static int b(@Nullable boolean[] zArr, boolean z, int i) {
        if (b((Object) zArr) || i < 0) {
            return -1;
        }
        if (i >= zArr.length) {
            i = zArr.length - 1;
        }
        while (i >= 0) {
            if (z == zArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static boolean b(@Nullable boolean[] zArr, boolean z) {
        return c(zArr, z) != -1;
    }

    @NonNull
    public static <T> List<T> b(@Nullable T... tArr) {
        LinkedList linkedList = new LinkedList();
        if (!(tArr == null || tArr.length == 0)) {
            linkedList.addAll(Arrays.asList(tArr));
        }
        return linkedList;
    }

    @Nullable
    public static Object[] a(@Nullable Object[] objArr, int i) {
        if (objArr == null) {
            return null;
        }
        return (Object[]) b(objArr, i);
    }

    @Nullable
    public static boolean[] a(@Nullable boolean[] zArr, int i) {
        if (zArr == null) {
            return null;
        }
        return (boolean[]) b(zArr, i);
    }

    @Nullable
    public static byte[] a(@Nullable byte[] bArr, int i) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) b((Object) bArr, i);
    }

    @Nullable
    public static char[] a(@Nullable char[] cArr, int i) {
        if (cArr == null) {
            return null;
        }
        return (char[]) b((Object) cArr, i);
    }

    @Nullable
    public static double[] a(@Nullable double[] dArr, int i) {
        if (dArr == null) {
            return null;
        }
        return (double[]) b((Object) dArr, i);
    }

    @Nullable
    public static float[] a(@Nullable float[] fArr, int i) {
        if (fArr == null) {
            return null;
        }
        return (float[]) b((Object) fArr, i);
    }

    @Nullable
    public static long[] a(@Nullable long[] jArr, int i) {
        if (jArr == null) {
            return null;
        }
        return (long[]) b((Object) jArr, i);
    }

    @Nullable
    public static short[] a(@Nullable short[] sArr, int i) {
        if (sArr == null) {
            return null;
        }
        return (short[]) b((Object) sArr, i);
    }

    public static int a(@Nullable Object[] objArr, @Nullable Object obj, int i) {
        if (objArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        if (obj == null) {
            while (i < objArr.length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
        } else {
            while (i < objArr.length) {
                if (obj.equals(objArr[i])) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public static int a(@Nullable long[] jArr, long j, int i) {
        if (jArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < jArr.length) {
            if (j == jArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int a(@Nullable short[] sArr, short s, int i) {
        if (sArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < sArr.length) {
            if (s == sArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int a(@Nullable char[] cArr, char c2, int i) {
        if (cArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < cArr.length) {
            if (c2 == cArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int a(@Nullable byte[] bArr, byte b2, int i) {
        if (bArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < bArr.length) {
            if (b2 == bArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int a(@Nullable double[] dArr, double d2, int i) {
        if (b((Object) dArr)) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < dArr.length) {
            if (d2 == dArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int a(@Nullable double[] dArr, double d2, int i, double d3) {
        if (b((Object) dArr)) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        double d4 = d2 - d3;
        double d5 = d2 + d3;
        while (i < dArr.length) {
            if (dArr[i] >= d4 && dArr[i] <= d5) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static boolean a(@Nullable double[] dArr, double d2, double d3) {
        return a(dArr, d2, 0, d3) != -1;
    }

    public static int a(@Nullable float[] fArr, float f, int i) {
        if (b((Object) fArr)) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < fArr.length) {
            if (f == fArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int a(@Nullable boolean[] zArr, boolean z, int i) {
        if (b((Object) zArr)) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < zArr.length) {
            if (z == zArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Nullable
    public static char[] a(@Nullable Character[] chArr) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return new char[0];
        }
        char[] cArr = new char[chArr.length];
        for (int i = 0; i < chArr.length; i++) {
            cArr[i] = chArr[i].charValue();
        }
        return cArr;
    }

    @Nullable
    public static char[] a(@Nullable Character[] chArr, char c2) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return new char[0];
        }
        char[] cArr = new char[chArr.length];
        for (int i = 0; i < chArr.length; i++) {
            Character ch = chArr[i];
            cArr[i] = ch == null ? c2 : ch.charValue();
        }
        return cArr;
    }

    @Nullable
    public static long[] a(@Nullable Long[] lArr) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return new long[0];
        }
        long[] jArr = new long[lArr.length];
        for (int i = 0; i < lArr.length; i++) {
            jArr[i] = lArr[i].longValue();
        }
        return jArr;
    }

    @Nullable
    public static long[] a(@Nullable Long[] lArr, long j) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return new long[0];
        }
        long[] jArr = new long[lArr.length];
        for (int i = 0; i < lArr.length; i++) {
            Long l = lArr[i];
            jArr[i] = l == null ? j : l.longValue();
        }
        return jArr;
    }

    @Nullable
    public static int[] a(@Nullable Integer[] numArr) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return new int[0];
        }
        int[] iArr = new int[numArr.length];
        for (int i = 0; i < numArr.length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    @Nullable
    public static int[] a(@Nullable Integer[] numArr, int i) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return new int[0];
        }
        int[] iArr = new int[numArr.length];
        for (int i2 = 0; i2 < numArr.length; i2++) {
            Integer num = numArr[i2];
            iArr[i2] = num == null ? i : num.intValue();
        }
        return iArr;
    }

    @Nullable
    public static short[] a(@Nullable Short[] shArr) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return new short[0];
        }
        short[] sArr = new short[shArr.length];
        for (int i = 0; i < shArr.length; i++) {
            sArr[i] = shArr[i].shortValue();
        }
        return sArr;
    }

    @Nullable
    public static short[] a(@Nullable Short[] shArr, short s) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return new short[0];
        }
        short[] sArr = new short[shArr.length];
        for (int i = 0; i < shArr.length; i++) {
            Short sh = shArr[i];
            sArr[i] = sh == null ? s : sh.shortValue();
        }
        return sArr;
    }

    @Nullable
    public static byte[] a(@Nullable Byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = bArr[i].byteValue();
        }
        return bArr2;
    }

    @Nullable
    public static byte[] a(@Nullable Byte[] bArr, byte b2) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            Byte b3 = bArr[i];
            bArr2[i] = b3 == null ? b2 : b3.byteValue();
        }
        return bArr2;
    }

    @Nullable
    public static double[] a(@Nullable Double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return new double[0];
        }
        double[] dArr2 = new double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            dArr2[i] = dArr[i].doubleValue();
        }
        return dArr2;
    }

    @Nullable
    public static double[] a(@Nullable Double[] dArr, double d2) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return new double[0];
        }
        double[] dArr2 = new double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            Double d3 = dArr[i];
            dArr2[i] = d3 == null ? d2 : d3.doubleValue();
        }
        return dArr2;
    }

    @Nullable
    public static float[] a(@Nullable Float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return new float[0];
        }
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = fArr[i].floatValue();
        }
        return fArr2;
    }

    @Nullable
    public static float[] a(@Nullable Float[] fArr, float f) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return new float[0];
        }
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            Float f2 = fArr[i];
            fArr2[i] = f2 == null ? f : f2.floatValue();
        }
        return fArr2;
    }

    @Nullable
    public static boolean[] a(@Nullable Boolean[] boolArr) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return new boolean[0];
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i = 0; i < boolArr.length; i++) {
            zArr[i] = boolArr[i].booleanValue();
        }
        return zArr;
    }

    @Nullable
    public static boolean[] a(@Nullable Boolean[] boolArr, boolean z) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return new boolean[0];
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i = 0; i < boolArr.length; i++) {
            Boolean bool = boolArr[i];
            zArr[i] = bool == null ? z : bool.booleanValue();
        }
        return zArr;
    }

    @NonNull
    public static <T> List<T> a(@Nullable T... tArr) {
        ArrayList arrayList = new ArrayList();
        if (!(tArr == null || tArr.length == 0)) {
            arrayList.addAll(Arrays.asList(tArr));
        }
        return arrayList;
    }

    public static <T> void a(@Nullable T[] tArr, Comparator<? super T> comparator) {
        if (tArr != null && tArr.length >= 2) {
            Arrays.sort(tArr, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> void a(@Nullable Object obj, @Nullable a<E> aVar) {
        if (obj != null && aVar != 0) {
            int i = 0;
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                while (i < length) {
                    aVar.a(i, objArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length2 = zArr.length;
                while (i < length2) {
                    aVar.a(i, zArr[i] ? Boolean.TRUE : Boolean.FALSE);
                    i++;
                }
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                int length3 = bArr.length;
                while (i < length3) {
                    aVar.a(i, Byte.valueOf(bArr[i]));
                    i++;
                }
            } else if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                int length4 = cArr.length;
                while (i < length4) {
                    aVar.a(i, Character.valueOf(cArr[i]));
                    i++;
                }
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                int length5 = sArr.length;
                while (i < length5) {
                    aVar.a(i, Short.valueOf(sArr[i]));
                    i++;
                }
            } else if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int length6 = iArr.length;
                while (i < length6) {
                    aVar.a(i, Integer.valueOf(iArr[i]));
                    i++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length7 = jArr.length;
                while (i < length7) {
                    aVar.a(i, Long.valueOf(jArr[i]));
                    i++;
                }
            } else if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                int length8 = fArr.length;
                while (i < length8) {
                    aVar.a(i, Float.valueOf(fArr[i]));
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length9 = dArr.length;
                while (i < length9) {
                    aVar.a(i, Double.valueOf(dArr[i]));
                    i++;
                }
            } else {
                throw new IllegalArgumentException("Not an array: " + obj.getClass());
            }
        }
    }
}
