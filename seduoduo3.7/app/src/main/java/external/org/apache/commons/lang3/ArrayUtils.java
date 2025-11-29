package external.org.apache.commons.lang3;

/* loaded from: classes2.dex */
public class ArrayUtils {

    /* renamed from: a */
    public static final Object[] f35173a = new Object[0];

    /* renamed from: b */
    public static final Class<?>[] f35174b = new Class[0];

    /* renamed from: c */
    public static final String[] f35175c = new String[0];

    /* renamed from: d */
    public static final long[] f35176d = new long[0];

    /* renamed from: e */
    public static final Long[] f35177e = new Long[0];

    /* renamed from: f */
    public static final int[] f35178f = new int[0];

    /* renamed from: g */
    public static final Integer[] f35179g = new Integer[0];

    /* renamed from: h */
    public static final short[] f35180h = new short[0];

    /* renamed from: i */
    public static final Short[] f35181i = new Short[0];

    /* renamed from: j */
    public static final byte[] f35182j = new byte[0];

    /* renamed from: k */
    public static final Byte[] f35183k = new Byte[0];

    /* renamed from: l */
    public static final double[] f35184l = new double[0];

    /* renamed from: m */
    public static final Double[] f35185m = new Double[0];

    /* renamed from: n */
    public static final float[] f35186n = new float[0];

    /* renamed from: o */
    public static final Float[] f35187o = new Float[0];

    /* renamed from: p */
    public static final boolean[] f35188p = new boolean[0];

    /* renamed from: q */
    public static final Boolean[] f35189q = new Boolean[0];

    /* renamed from: r */
    public static final char[] f35190r = new char[0];

    /* renamed from: s */
    public static final Character[] f35191s = new Character[0];

    /* renamed from: a */
    public static boolean m6063a(Object[] objArr, Object[] objArr2) {
        if (objArr == null && objArr2 != null && objArr2.length > 0) {
            return false;
        }
        if (objArr2 != null || objArr == null || objArr.length <= 0) {
            return objArr == null || objArr2 == null || objArr.length == objArr2.length;
        }
        return false;
    }
}
