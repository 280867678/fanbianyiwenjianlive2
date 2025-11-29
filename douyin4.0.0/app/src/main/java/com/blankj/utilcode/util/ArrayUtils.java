package com.blankj.utilcode.util;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.d */
/* loaded from: classes.dex */
public class ArrayUtils {

    /* renamed from: a */
    public static final int f12815a = -1;

    /* compiled from: ArrayUtils.java */
    /* renamed from: com.blankj.utilcode.util.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC1986a<E> {
        /* renamed from: a */
        void m29551a(int i, E e);
    }

    /* renamed from: a */
    public static byte[] m29742a(byte... bArr) {
        return bArr;
    }

    /* renamed from: a */
    public static char[] m29734a(char... cArr) {
        return cArr;
    }

    /* renamed from: a */
    public static double[] m29726a(double... dArr) {
        return dArr;
    }

    /* renamed from: a */
    public static float[] m29716a(float... fArr) {
        return fArr;
    }

    /* renamed from: a */
    public static int[] m29708a(int... iArr) {
        return iArr;
    }

    /* renamed from: a */
    public static long[] m29703a(long... jArr) {
        return jArr;
    }

    @SafeVarargs
    /* renamed from: a */
    public static <T> T[] m29681a(T... tArr) {
        return tArr;
    }

    /* renamed from: a */
    public static short[] m29670a(short... sArr) {
        return sArr;
    }

    /* renamed from: a */
    public static boolean[] m29662a(boolean... zArr) {
        return zArr;
    }

    private ArrayUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m29750a(Object obj) {
        return m29654b(obj) == 0;
    }

    /* renamed from: b */
    public static int m29654b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    /* renamed from: a */
    public static boolean m29744a(Object obj, Object obj2) {
        return m29654b(obj) == m29654b(obj2);
    }

    /* renamed from: a */
    public static Object m29749a(Object obj, int i) {
        return m29747a(obj, i, (Object) null);
    }

    /* renamed from: a */
    public static Object m29747a(Object obj, int i, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        try {
            return Array.get(obj, i);
        } catch (Exception unused) {
            return obj2;
        }
    }

    /* renamed from: b */
    public static void m29652b(Object obj, int i, Object obj2) {
        if (obj != null) {
            Array.set(obj, i, obj2);
        }
    }

    /* renamed from: a */
    public static boolean m29673a(Object[] objArr, Object[] objArr2) {
        return Arrays.deepEquals(objArr, objArr2);
    }

    /* renamed from: a */
    public static boolean m29655a(boolean[] zArr, boolean[] zArr2) {
        return Arrays.equals(zArr, zArr2);
    }

    /* renamed from: a */
    public static boolean m29735a(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    /* renamed from: a */
    public static boolean m29727a(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    /* renamed from: a */
    public static boolean m29717a(double[] dArr, double[] dArr2) {
        return Arrays.equals(dArr, dArr2);
    }

    /* renamed from: a */
    public static boolean m29709a(float[] fArr, float[] fArr2) {
        return Arrays.equals(fArr, fArr2);
    }

    /* renamed from: a */
    public static boolean m29704a(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    /* renamed from: a */
    public static boolean m29663a(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    /* renamed from: b */
    public static <T> void m29624b(T[] tArr) {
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

    /* renamed from: b */
    public static void m29627b(long[] jArr) {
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

    /* renamed from: b */
    public static void m29631b(int[] iArr) {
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

    /* renamed from: b */
    public static void m29620b(short[] sArr) {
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

    /* renamed from: b */
    public static void m29645b(char[] cArr) {
        if (cArr != null) {
            int length = cArr.length - 1;
            for (int i = 0; length > i; i++) {
                char c = cArr[length];
                cArr[length] = cArr[i];
                cArr[i] = c;
                length--;
            }
        }
    }

    /* renamed from: b */
    public static void m29649b(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length - 1;
            for (int i = 0; length > i; i++) {
                byte b = bArr[length];
                bArr[length] = bArr[i];
                bArr[i] = b;
                length--;
            }
        }
    }

    /* renamed from: b */
    public static void m29641b(double[] dArr) {
        if (dArr != null) {
            int length = dArr.length - 1;
            for (int i = 0; length > i; i++) {
                double d = dArr[length];
                dArr[length] = dArr[i];
                dArr[i] = d;
                length--;
            }
        }
    }

    /* renamed from: b */
    public static void m29635b(float[] fArr) {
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

    /* renamed from: b */
    public static void m29616b(boolean[] zArr) {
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

    /* renamed from: c */
    public static <T> T[] m29597c(T[] tArr) {
        if (tArr == null) {
            return null;
        }
        return (T[]) m29679a((Object[]) tArr, 0, tArr.length);
    }

    /* renamed from: c */
    public static long[] m29599c(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return m29701a(jArr, 0, jArr.length);
    }

    /* renamed from: c */
    public static int[] m29602c(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return m29706a(iArr, 0, iArr.length);
    }

    /* renamed from: c */
    public static short[] m29595c(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return m29668a(sArr, 0, sArr.length);
    }

    /* renamed from: c */
    public static char[] m29609c(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return m29729a(cArr, 0, cArr.length);
    }

    /* renamed from: c */
    public static byte[] m29611c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return m29737a(bArr, 0, bArr.length);
    }

    /* renamed from: c */
    public static double[] m29607c(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        return m29719a(dArr, 0, dArr.length);
    }

    /* renamed from: c */
    public static float[] m29604c(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        return m29711a(fArr, 0, fArr.length);
    }

    /* renamed from: c */
    public static boolean[] m29593c(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        return m29660a(zArr, 0, zArr.length);
    }

    /* renamed from: d */
    private static Object m29591d(Object obj) {
        if (obj == null) {
            return null;
        }
        return m29748a(obj, 0, m29654b(obj));
    }

    /* renamed from: a */
    public static <T> T[] m29679a(T[] tArr, int i, int i2) {
        return (T[]) ((Object[]) m29748a((Object) tArr, i, i2));
    }

    /* renamed from: a */
    public static long[] m29701a(long[] jArr, int i, int i2) {
        return (long[]) m29748a((Object) jArr, i, i2);
    }

    /* renamed from: a */
    public static int[] m29706a(int[] iArr, int i, int i2) {
        return (int[]) m29748a((Object) iArr, i, i2);
    }

    /* renamed from: a */
    public static short[] m29668a(short[] sArr, int i, int i2) {
        return (short[]) m29748a((Object) sArr, i, i2);
    }

    /* renamed from: a */
    public static char[] m29729a(char[] cArr, int i, int i2) {
        return (char[]) m29748a((Object) cArr, i, i2);
    }

    /* renamed from: a */
    public static byte[] m29737a(byte[] bArr, int i, int i2) {
        return (byte[]) m29748a((Object) bArr, i, i2);
    }

    /* renamed from: a */
    public static double[] m29719a(double[] dArr, int i, int i2) {
        return (double[]) m29748a((Object) dArr, i, i2);
    }

    /* renamed from: a */
    public static float[] m29711a(float[] fArr, int i, int i2) {
        return (float[]) m29748a((Object) fArr, i, i2);
    }

    /* renamed from: a */
    public static boolean[] m29660a(boolean[] zArr, int i, int i2) {
        return (boolean[]) m29748a((Object) zArr, i, i2);
    }

    /* renamed from: a */
    private static Object m29748a(Object obj, int i, int i2) {
        if (obj == null) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        int b = m29654b(obj);
        if (i2 > b) {
            i2 = b;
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

    /* renamed from: a */
    public static <T> T[] m29676a(T[] tArr, T t) {
        Class cls;
        if (tArr != null) {
            cls = tArr.getClass();
        } else {
            cls = t != null ? t.getClass() : Object.class;
        }
        return (T[]) ((Object[]) m29743a(tArr, t, cls));
    }

    /* renamed from: a */
    public static boolean[] m29657a(boolean[] zArr, boolean z) {
        return (boolean[]) m29743a(zArr, Boolean.valueOf(z), Boolean.TYPE);
    }

    /* renamed from: a */
    public static byte[] m29741a(byte[] bArr, byte b) {
        return (byte[]) m29743a(bArr, Byte.valueOf(b), Byte.TYPE);
    }

    /* renamed from: a */
    public static char[] m29733a(char[] cArr, char c) {
        return (char[]) m29743a(cArr, Character.valueOf(c), Character.TYPE);
    }

    /* renamed from: a */
    public static double[] m29725a(double[] dArr, double d) {
        return (double[]) m29743a(dArr, Double.valueOf(d), Double.TYPE);
    }

    /* renamed from: a */
    public static float[] m29715a(float[] fArr, float f) {
        return (float[]) m29743a(fArr, Float.valueOf(f), Float.TYPE);
    }

    /* renamed from: a */
    public static int[] m29707a(int[] iArr, int i) {
        return (int[]) m29743a(iArr, Integer.valueOf(i), Integer.TYPE);
    }

    /* renamed from: a */
    public static long[] m29698a(long[] jArr, long j) {
        return (long[]) m29743a(jArr, Long.valueOf(j), Long.TYPE);
    }

    /* renamed from: a */
    public static short[] m29665a(short[] sArr, short s) {
        return (short[]) m29743a(sArr, Short.valueOf(s), Short.TYPE);
    }

    /* renamed from: a */
    private static Object m29743a(Object obj, Object obj2, Class cls) {
        int i;
        Object obj3;
        if (obj != null) {
            i = m29654b(obj);
            obj3 = Array.newInstance(obj.getClass().getComponentType(), i + 1);
            System.arraycopy(obj, 0, obj3, 0, i);
        } else {
            obj3 = Array.newInstance(cls, 1);
            i = 0;
        }
        Array.set(obj3, i, obj2);
        return obj3;
    }

    /* renamed from: b */
    public static <T> T[] m29621b(T[] tArr, T[] tArr2) {
        return (T[]) ((Object[]) m29650b((Object) tArr, (Object) tArr2));
    }

    /* renamed from: b */
    public static boolean[] m29613b(boolean[] zArr, boolean[] zArr2) {
        return (boolean[]) m29650b((Object) zArr, (Object) zArr2);
    }

    /* renamed from: b */
    public static char[] m29642b(char[] cArr, char[] cArr2) {
        return (char[]) m29650b((Object) cArr, (Object) cArr2);
    }

    /* renamed from: b */
    public static byte[] m29646b(byte[] bArr, byte[] bArr2) {
        return (byte[]) m29650b((Object) bArr, (Object) bArr2);
    }

    /* renamed from: b */
    public static short[] m29617b(short[] sArr, short[] sArr2) {
        return (short[]) m29650b((Object) sArr, (Object) sArr2);
    }

    /* renamed from: b */
    public static int[] m29628b(int[] iArr, int[] iArr2) {
        return (int[]) m29650b((Object) iArr, (Object) iArr2);
    }

    /* renamed from: a */
    public static long[] m29696a(long[] jArr, long[] jArr2) {
        return (long[]) m29650b((Object) jArr, (Object) jArr2);
    }

    /* renamed from: b */
    public static float[] m29632b(float[] fArr, float[] fArr2) {
        return (float[]) m29650b((Object) fArr, (Object) fArr2);
    }

    /* renamed from: b */
    public static double[] m29636b(double[] dArr, double[] dArr2) {
        return (double[]) m29650b((Object) dArr, (Object) dArr2);
    }

    /* renamed from: b */
    private static Object m29650b(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return null;
        }
        if (obj == null) {
            return m29591d(obj2);
        }
        if (obj2 == null) {
            return m29591d(obj);
        }
        int b = m29654b(obj);
        int b2 = m29654b(obj2);
        Object newInstance = Array.newInstance(obj.getClass().getComponentType(), b + b2);
        System.arraycopy(obj, 0, newInstance, 0, b);
        System.arraycopy(obj2, 0, newInstance, b, b2);
        return newInstance;
    }

    /* renamed from: a */
    public static <T> T[] m29677a(T[] tArr, int i, T[] tArr2) {
        Class<?> cls;
        if (tArr != null) {
            cls = tArr.getClass().getComponentType();
        } else if (tArr2 == null) {
            return (T[]) new Object[]{null};
        } else {
            cls = tArr2.getClass().getComponentType();
        }
        return (T[]) ((Object[]) m29746a(tArr, i, tArr2, cls));
    }

    /* renamed from: a */
    public static boolean[] m29658a(boolean[] zArr, int i, boolean[] zArr2) {
        return (boolean[]) m29746a(zArr, i, zArr2, Boolean.TYPE);
    }

    /* renamed from: a */
    public static char[] m29728a(char[] cArr, int i, char[] cArr2) {
        return (char[]) m29746a(cArr, i, cArr2, Character.TYPE);
    }

    /* renamed from: a */
    public static byte[] m29736a(byte[] bArr, int i, byte[] bArr2) {
        return (byte[]) m29746a(bArr, i, bArr2, Byte.TYPE);
    }

    /* renamed from: a */
    public static short[] m29666a(short[] sArr, int i, short[] sArr2) {
        return (short[]) m29746a(sArr, i, sArr2, Short.TYPE);
    }

    /* renamed from: a */
    public static int[] m29705a(int[] iArr, int i, int[] iArr2) {
        return (int[]) m29746a(iArr, i, iArr2, Integer.TYPE);
    }

    /* renamed from: a */
    public static long[] m29699a(long[] jArr, int i, long[] jArr2) {
        return (long[]) m29746a(jArr, i, jArr2, Long.TYPE);
    }

    /* renamed from: a */
    public static float[] m29710a(float[] fArr, int i, float[] fArr2) {
        return (float[]) m29746a(fArr, i, fArr2, Float.TYPE);
    }

    /* renamed from: a */
    public static double[] m29718a(double[] dArr, int i, double[] dArr2) {
        return (double[]) m29746a(dArr, i, dArr2, Double.TYPE);
    }

    /* renamed from: a */
    private static Object m29746a(Object obj, int i, Object obj2, Class cls) {
        if (obj == null && obj2 == null) {
            return null;
        }
        int b = m29654b(obj);
        int b2 = m29654b(obj2);
        if (b == 0) {
            if (i == 0) {
                return m29591d(obj2);
            }
            throw new IndexOutOfBoundsException("Index: " + i + ", array1 Length: 0");
        } else if (b2 == 0) {
            return m29591d(obj);
        } else {
            if (i > b || i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + ", array1 Length: " + b);
            }
            Object newInstance = Array.newInstance(obj.getClass().getComponentType(), b + b2);
            if (i == b) {
                System.arraycopy(obj, 0, newInstance, 0, b);
                System.arraycopy(obj2, 0, newInstance, b, b2);
            } else if (i == 0) {
                System.arraycopy(obj2, 0, newInstance, 0, b2);
                System.arraycopy(obj, 0, newInstance, b2, b);
            } else {
                System.arraycopy(obj, 0, newInstance, 0, i);
                System.arraycopy(obj2, 0, newInstance, i, b2);
                System.arraycopy(obj, i, newInstance, b2 + i, b - i);
            }
            return newInstance;
        }
    }

    /* renamed from: a */
    public static <T> T[] m29678a(T[] tArr, int i, T t) {
        Class<?> cls;
        if (tArr != null) {
            cls = tArr.getClass().getComponentType();
        } else if (t == null) {
            return (T[]) new Object[]{null};
        } else {
            cls = t.getClass();
        }
        return (T[]) ((Object[]) m29651b(tArr, i, t, cls));
    }

    /* renamed from: a */
    public static boolean[] m29659a(boolean[] zArr, int i, boolean z) {
        return (boolean[]) m29651b(zArr, i, Boolean.valueOf(z), Boolean.TYPE);
    }

    /* renamed from: a */
    public static char[] m29730a(char[] cArr, int i, char c) {
        return (char[]) m29651b(cArr, i, Character.valueOf(c), Character.TYPE);
    }

    /* renamed from: a */
    public static byte[] m29738a(byte[] bArr, int i, byte b) {
        return (byte[]) m29651b(bArr, i, Byte.valueOf(b), Byte.TYPE);
    }

    /* renamed from: a */
    public static short[] m29667a(short[] sArr, int i, short s) {
        return (short[]) m29651b(sArr, i, Short.valueOf(s), Short.TYPE);
    }

    /* renamed from: b */
    public static int[] m29629b(int[] iArr, int i, int i2) {
        return (int[]) m29651b(iArr, i, Integer.valueOf(i2), Integer.TYPE);
    }

    /* renamed from: a */
    public static long[] m29700a(long[] jArr, int i, long j) {
        return (long[]) m29651b(jArr, i, Long.valueOf(j), Long.TYPE);
    }

    /* renamed from: a */
    public static float[] m29712a(float[] fArr, int i, float f) {
        return (float[]) m29651b(fArr, i, Float.valueOf(f), Float.TYPE);
    }

    /* renamed from: a */
    public static double[] m29720a(double[] dArr, int i, double d) {
        return (double[]) m29651b(dArr, i, Double.valueOf(d), Double.TYPE);
    }

    /* renamed from: b */
    private static Object m29651b(Object obj, int i, Object obj2, Class cls) {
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
            return newInstance;
        } else if (i == 0) {
            Object newInstance2 = Array.newInstance(cls, 1);
            Array.set(newInstance2, 0, obj2);
            return newInstance2;
        } else {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: 0");
        }
    }

    /* renamed from: a */
    public static Object[] m29680a(Object[] objArr, int i) {
        return (Object[]) m29653b(objArr, i);
    }

    /* renamed from: b */
    public static Object[] m29623b(Object[] objArr, Object obj) {
        int c = m29596c(objArr, obj);
        if (c == -1) {
            return m29597c(objArr);
        }
        return m29680a(objArr, c);
    }

    /* renamed from: a */
    public static boolean[] m29661a(boolean[] zArr, int i) {
        return (boolean[]) m29653b(zArr, i);
    }

    /* renamed from: b */
    public static boolean[] m29615b(boolean[] zArr, boolean z) {
        int c = m29592c(zArr, z);
        if (c == -1) {
            return m29593c(zArr);
        }
        return m29661a(zArr, c);
    }

    /* renamed from: a */
    public static byte[] m29739a(byte[] bArr, int i) {
        return (byte[]) m29653b((Object) bArr, i);
    }

    /* renamed from: b */
    public static byte[] m29648b(byte[] bArr, byte b) {
        int c = m29610c(bArr, b);
        if (c == -1) {
            return m29611c(bArr);
        }
        return m29739a(bArr, c);
    }

    /* renamed from: a */
    public static char[] m29731a(char[] cArr, int i) {
        return (char[]) m29653b((Object) cArr, i);
    }

    /* renamed from: b */
    public static char[] m29644b(char[] cArr, char c) {
        int c2 = m29608c(cArr, c);
        if (c2 == -1) {
            return m29609c(cArr);
        }
        return m29731a(cArr, c2);
    }

    /* renamed from: a */
    public static double[] m29721a(double[] dArr, int i) {
        return (double[]) m29653b((Object) dArr, i);
    }

    /* renamed from: b */
    public static double[] m29640b(double[] dArr, double d) {
        int c = m29606c(dArr, d);
        if (c == -1) {
            return m29607c(dArr);
        }
        return m29721a(dArr, c);
    }

    /* renamed from: a */
    public static float[] m29713a(float[] fArr, int i) {
        return (float[]) m29653b((Object) fArr, i);
    }

    /* renamed from: b */
    public static float[] m29634b(float[] fArr, float f) {
        int c = m29603c(fArr, f);
        if (c == -1) {
            return m29604c(fArr);
        }
        return m29713a(fArr, c);
    }

    /* renamed from: b */
    public static int[] m29630b(int[] iArr, int i) {
        return (int[]) m29653b((Object) iArr, i);
    }

    /* renamed from: c */
    public static int[] m29601c(int[] iArr, int i) {
        int d = m29581d(iArr, i);
        if (d == -1) {
            return m29602c(iArr);
        }
        return m29630b(iArr, d);
    }

    /* renamed from: a */
    public static long[] m29702a(long[] jArr, int i) {
        return (long[]) m29653b((Object) jArr, i);
    }

    /* renamed from: b */
    public static long[] m29626b(long[] jArr, long j) {
        int c = m29598c(jArr, j);
        if (c == -1) {
            return m29599c(jArr);
        }
        return m29702a(jArr, c);
    }

    /* renamed from: a */
    public static short[] m29669a(short[] sArr, int i) {
        return (short[]) m29653b((Object) sArr, i);
    }

    /* renamed from: b */
    public static short[] m29619b(short[] sArr, short s) {
        int c = m29594c(sArr, s);
        if (c == -1) {
            return m29595c(sArr);
        }
        return m29669a(sArr, c);
    }

    /* renamed from: b */
    private static Object m29653b(Object obj, int i) {
        int b = m29654b(obj);
        if (i < 0 || i >= b) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Length: " + b);
        }
        int i2 = b - 1;
        Object newInstance = Array.newInstance(obj.getClass().getComponentType(), i2);
        System.arraycopy(obj, 0, newInstance, 0, i);
        if (i < i2) {
            System.arraycopy(obj, i + 1, newInstance, i, (b - i) - 1);
        }
        return newInstance;
    }

    /* renamed from: c */
    public static int m29596c(Object[] objArr, Object obj) {
        return m29675a(objArr, obj, 0);
    }

    /* renamed from: a */
    public static int m29675a(Object[] objArr, Object obj, int i) {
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

    /* renamed from: d */
    public static int m29576d(Object[] objArr, Object obj) {
        return m29622b(objArr, obj, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29622b(Object[] objArr, Object obj, int i) {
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

    /* renamed from: e */
    public static boolean m29558e(Object[] objArr, Object obj) {
        return m29596c(objArr, obj) != -1;
    }

    /* renamed from: c */
    public static int m29598c(long[] jArr, long j) {
        return m29697a(jArr, j, 0);
    }

    /* renamed from: a */
    public static int m29697a(long[] jArr, long j, int i) {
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

    /* renamed from: d */
    public static int m29578d(long[] jArr, long j) {
        return m29625b(jArr, j, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29625b(long[] jArr, long j, int i) {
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

    /* renamed from: e */
    public static boolean m29560e(long[] jArr, long j) {
        return m29598c(jArr, j) != -1;
    }

    /* renamed from: d */
    public static int m29581d(int[] iArr, int i) {
        return m29600c(iArr, i, 0);
    }

    /* renamed from: c */
    public static int m29600c(int[] iArr, int i, int i2) {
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

    /* renamed from: e */
    public static int m29562e(int[] iArr, int i) {
        return m29580d(iArr, i, Integer.MAX_VALUE);
    }

    /* renamed from: d */
    public static int m29580d(int[] iArr, int i, int i2) {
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

    /* renamed from: f */
    public static boolean m29554f(int[] iArr, int i) {
        return m29581d(iArr, i) != -1;
    }

    /* renamed from: c */
    public static int m29594c(short[] sArr, short s) {
        return m29664a(sArr, s, 0);
    }

    /* renamed from: a */
    public static int m29664a(short[] sArr, short s, int i) {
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

    /* renamed from: d */
    public static int m29574d(short[] sArr, short s) {
        return m29618b(sArr, s, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29618b(short[] sArr, short s, int i) {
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

    /* renamed from: e */
    public static boolean m29556e(short[] sArr, short s) {
        return m29594c(sArr, s) != -1;
    }

    /* renamed from: c */
    public static int m29608c(char[] cArr, char c) {
        return m29732a(cArr, c, 0);
    }

    /* renamed from: a */
    public static int m29732a(char[] cArr, char c, int i) {
        if (cArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < cArr.length) {
            if (c == cArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m29587d(char[] cArr, char c) {
        return m29643b(cArr, c, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29643b(char[] cArr, char c, int i) {
        if (cArr == null || i < 0) {
            return -1;
        }
        if (i >= cArr.length) {
            i = cArr.length - 1;
        }
        while (i >= 0) {
            if (c == cArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    /* renamed from: e */
    public static boolean m29568e(char[] cArr, char c) {
        return m29608c(cArr, c) != -1;
    }

    /* renamed from: c */
    public static int m29610c(byte[] bArr, byte b) {
        return m29740a(bArr, b, 0);
    }

    /* renamed from: a */
    public static int m29740a(byte[] bArr, byte b, int i) {
        if (bArr == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < bArr.length) {
            if (b == bArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m29589d(byte[] bArr, byte b) {
        return m29647b(bArr, b, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29647b(byte[] bArr, byte b, int i) {
        if (bArr == null || i < 0) {
            return -1;
        }
        if (i >= bArr.length) {
            i = bArr.length - 1;
        }
        while (i >= 0) {
            if (b == bArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    /* renamed from: e */
    public static boolean m29570e(byte[] bArr, byte b) {
        return m29610c(bArr, b) != -1;
    }

    /* renamed from: c */
    public static int m29606c(double[] dArr, double d) {
        return m29723a(dArr, d, 0);
    }

    /* renamed from: a */
    public static int m29724a(double[] dArr, double d, double d2) {
        return m29722a(dArr, d, 0, d2);
    }

    /* renamed from: a */
    public static int m29723a(double[] dArr, double d, int i) {
        if (m29750a((Object) dArr)) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < dArr.length) {
            if (d == dArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: a */
    public static int m29722a(double[] dArr, double d, int i, double d2) {
        if (m29750a((Object) dArr)) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        double d3 = d - d2;
        double d4 = d + d2;
        while (i < dArr.length) {
            if (dArr[i] >= d3 && dArr[i] <= d4) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m29585d(double[] dArr, double d) {
        return m29638b(dArr, d, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29639b(double[] dArr, double d, double d2) {
        return m29637b(dArr, d, Integer.MAX_VALUE, d2);
    }

    /* renamed from: b */
    public static int m29638b(double[] dArr, double d, int i) {
        if (m29750a((Object) dArr) || i < 0) {
            return -1;
        }
        if (i >= dArr.length) {
            i = dArr.length - 1;
        }
        while (i >= 0) {
            if (d == dArr[i]) {
                return i;
            }
            i--;
        }
        return -1;
    }

    /* renamed from: b */
    public static int m29637b(double[] dArr, double d, int i, double d2) {
        if (m29750a((Object) dArr) || i < 0) {
            return -1;
        }
        if (i >= dArr.length) {
            i = dArr.length - 1;
        }
        double d3 = d - d2;
        double d4 = d + d2;
        while (i >= 0) {
            if (dArr[i] >= d3 && dArr[i] <= d4) {
                return i;
            }
            i--;
        }
        return -1;
    }

    /* renamed from: e */
    public static boolean m29566e(double[] dArr, double d) {
        return m29606c(dArr, d) != -1;
    }

    /* renamed from: c */
    public static boolean m29605c(double[] dArr, double d, double d2) {
        return m29722a(dArr, d, 0, d2) != -1;
    }

    /* renamed from: c */
    public static int m29603c(float[] fArr, float f) {
        return m29714a(fArr, f, 0);
    }

    /* renamed from: a */
    public static int m29714a(float[] fArr, float f, int i) {
        if (m29750a((Object) fArr)) {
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

    /* renamed from: d */
    public static int m29583d(float[] fArr, float f) {
        return m29633b(fArr, f, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29633b(float[] fArr, float f, int i) {
        if (m29750a((Object) fArr) || i < 0) {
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

    /* renamed from: e */
    public static boolean m29564e(float[] fArr, float f) {
        return m29603c(fArr, f) != -1;
    }

    /* renamed from: c */
    public static int m29592c(boolean[] zArr, boolean z) {
        return m29656a(zArr, z, 0);
    }

    /* renamed from: a */
    public static int m29656a(boolean[] zArr, boolean z, int i) {
        if (m29750a((Object) zArr)) {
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

    /* renamed from: d */
    public static int m29572d(boolean[] zArr, boolean z) {
        return m29614b(zArr, z, Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m29614b(boolean[] zArr, boolean z, int i) {
        if (m29750a((Object) zArr) || i < 0) {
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

    /* renamed from: e */
    public static boolean m29555e(boolean[] zArr, boolean z) {
        return m29592c(zArr, z) != -1;
    }

    /* renamed from: a */
    public static char[] m29691a(Character[] chArr) {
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

    /* renamed from: a */
    public static char[] m29690a(Character[] chArr, char c) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return new char[0];
        }
        char[] cArr = new char[chArr.length];
        for (int i = 0; i < chArr.length; i++) {
            Character ch = chArr[i];
            cArr[i] = ch == null ? c : ch.charValue();
        }
        return cArr;
    }

    /* renamed from: d */
    public static Character[] m29588d(char[] cArr) {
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

    /* renamed from: a */
    public static long[] m29683a(Long[] lArr) {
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

    /* renamed from: a */
    public static long[] m29682a(Long[] lArr, long j) {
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

    /* renamed from: d */
    public static Long[] m29579d(long[] jArr) {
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

    /* renamed from: a */
    public static int[] m29685a(Integer[] numArr) {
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

    /* renamed from: a */
    public static int[] m29684a(Integer[] numArr, int i) {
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

    /* renamed from: d */
    public static Integer[] m29582d(int[] iArr) {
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

    /* renamed from: a */
    public static short[] m29672a(Short[] shArr) {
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

    /* renamed from: a */
    public static short[] m29671a(Short[] shArr, short s) {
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

    /* renamed from: d */
    public static Short[] m29575d(short[] sArr) {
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

    /* renamed from: a */
    public static byte[] m29693a(Byte[] bArr) {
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

    /* renamed from: a */
    public static byte[] m29692a(Byte[] bArr, byte b) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            Byte b2 = bArr[i];
            bArr2[i] = b2 == null ? b : b2.byteValue();
        }
        return bArr2;
    }

    /* renamed from: d */
    public static Byte[] m29590d(byte[] bArr) {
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

    /* renamed from: a */
    public static double[] m29689a(Double[] dArr) {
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

    /* renamed from: a */
    public static double[] m29688a(Double[] dArr, double d) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return new double[0];
        }
        double[] dArr2 = new double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            Double d2 = dArr[i];
            dArr2[i] = d2 == null ? d : d2.doubleValue();
        }
        return dArr2;
    }

    /* renamed from: d */
    public static Double[] m29586d(double[] dArr) {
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

    /* renamed from: a */
    public static float[] m29687a(Float[] fArr) {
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

    /* renamed from: a */
    public static float[] m29686a(Float[] fArr, float f) {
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

    /* renamed from: d */
    public static Float[] m29584d(float[] fArr) {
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

    /* renamed from: a */
    public static boolean[] m29695a(Boolean[] boolArr) {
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

    /* renamed from: a */
    public static boolean[] m29694a(Boolean[] boolArr, boolean z) {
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

    /* renamed from: d */
    public static Boolean[] m29573d(boolean[] zArr) {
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

    /* renamed from: d */
    public static <T> List<T> m29577d(T... tArr) {
        if (tArr == null || tArr.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(tArr);
    }

    /* renamed from: e */
    public static <T> List<T> m29559e(T... tArr) {
        return Collections.unmodifiableList(m29577d((Object[]) tArr));
    }

    /* renamed from: f */
    public static <T> List<T> m29553f(T... tArr) {
        ArrayList arrayList = new ArrayList();
        if (tArr == null || tArr.length == 0) {
            return arrayList;
        }
        arrayList.addAll(Arrays.asList(tArr));
        return arrayList;
    }

    /* renamed from: g */
    public static <T> List<T> m29552g(T... tArr) {
        LinkedList linkedList = new LinkedList();
        if (tArr == null || tArr.length == 0) {
            return linkedList;
        }
        linkedList.addAll(Arrays.asList(tArr));
        return linkedList;
    }

    /* renamed from: a */
    public static <T> void m29674a(T[] tArr, Comparator<? super T> comparator) {
        if (tArr != null && tArr.length >= 2) {
            Arrays.sort(tArr, comparator);
        }
    }

    /* renamed from: e */
    public static void m29571e(byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            Arrays.sort(bArr);
        }
    }

    /* renamed from: e */
    public static void m29569e(char[] cArr) {
        if (cArr != null && cArr.length >= 2) {
            Arrays.sort(cArr);
        }
    }

    /* renamed from: e */
    public static void m29567e(double[] dArr) {
        if (dArr != null && dArr.length >= 2) {
            Arrays.sort(dArr);
        }
    }

    /* renamed from: e */
    public static void m29565e(float[] fArr) {
        if (fArr != null && fArr.length >= 2) {
            Arrays.sort(fArr);
        }
    }

    /* renamed from: e */
    public static void m29563e(int[] iArr) {
        if (iArr != null && iArr.length >= 2) {
            Arrays.sort(iArr);
        }
    }

    /* renamed from: e */
    public static void m29561e(long[] jArr) {
        if (jArr != null && jArr.length >= 2) {
            Arrays.sort(jArr);
        }
    }

    /* renamed from: e */
    public static void m29557e(short[] sArr) {
        if (sArr != null && sArr.length >= 2) {
            Arrays.sort(sArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <E> void m29745a(Object obj, AbstractC1986a<E> aVar) {
        if (obj != null && aVar != 0) {
            int i = 0;
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                while (i < length) {
                    aVar.m29551a(i, objArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length2 = zArr.length;
                while (i < length2) {
                    aVar.m29551a(i, zArr[i] ? Boolean.TRUE : Boolean.FALSE);
                    i++;
                }
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                int length3 = bArr.length;
                while (i < length3) {
                    aVar.m29551a(i, Byte.valueOf(bArr[i]));
                    i++;
                }
            } else if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                int length4 = cArr.length;
                while (i < length4) {
                    aVar.m29551a(i, Character.valueOf(cArr[i]));
                    i++;
                }
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                int length5 = sArr.length;
                while (i < length5) {
                    aVar.m29551a(i, Short.valueOf(sArr[i]));
                    i++;
                }
            } else if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int length6 = iArr.length;
                while (i < length6) {
                    aVar.m29551a(i, Integer.valueOf(iArr[i]));
                    i++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length7 = jArr.length;
                while (i < length7) {
                    aVar.m29551a(i, Long.valueOf(jArr[i]));
                    i++;
                }
            } else if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                int length8 = fArr.length;
                while (i < length8) {
                    aVar.m29551a(i, Float.valueOf(fArr[i]));
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length9 = dArr.length;
                while (i < length9) {
                    aVar.m29551a(i, Double.valueOf(dArr[i]));
                    i++;
                }
            } else {
                throw new IllegalArgumentException("Not an array: " + obj.getClass());
            }
        }
    }

    /* renamed from: c */
    public static String m29612c(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof Object[]) {
            return Arrays.deepToString((Object[]) obj);
        }
        if (obj instanceof boolean[]) {
            return Arrays.toString((boolean[]) obj);
        }
        if (obj instanceof byte[]) {
            return Arrays.toString((byte[]) obj);
        }
        if (obj instanceof char[]) {
            return Arrays.toString((char[]) obj);
        }
        if (obj instanceof double[]) {
            return Arrays.toString((double[]) obj);
        }
        if (obj instanceof float[]) {
            return Arrays.toString((float[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.toString((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.toString((long[]) obj);
        }
        if (obj instanceof short[]) {
            return Arrays.toString((short[]) obj);
        }
        throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
    }
}
