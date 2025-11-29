package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.core.d.b.a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class SafeParcelReader {

    /* loaded from: classes.dex */
    public static class ParseException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public ParseException(java.lang.String r4, android.os.Parcel r5) {
            /*
                r3 = this;
                int r0 = r5.dataPosition()
                int r5 = r5.dataSize()
                java.lang.String r1 = java.lang.String.valueOf(r4)
                int r1 = r1.length()
                int r1 = r1 + 41
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                r2.append(r4)
                java.lang.String r4 = " Parcel: pos="
                r2.append(r4)
                r2.append(r0)
                java.lang.String r4 = " size="
                r2.append(r4)
                r2.append(r5)
                java.lang.String r4 = r2.toString()
                r3.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.safeparcel.SafeParcelReader.ParseException.<init>(java.lang.String, android.os.Parcel):void");
        }
    }

    private SafeParcelReader() {
    }

    public static ArrayList<Parcel> A(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        ArrayList<Parcel> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < readInt; i2++) {
            int readInt2 = parcel.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = parcel.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt2);
                arrayList.add(obtain);
                parcel.setDataPosition(dataPosition2 + readInt2);
            } else {
                arrayList.add(null);
            }
        }
        parcel.setDataPosition(dataPosition + Y);
        return arrayList;
    }

    public static SparseArray<Parcel> B(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        SparseArray<Parcel> sparseArray = new SparseArray<>();
        for (int i2 = 0; i2 < readInt; i2++) {
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            if (readInt3 != 0) {
                int dataPosition2 = parcel.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt3);
                sparseArray.append(readInt2, obtain);
                parcel.setDataPosition(dataPosition2 + readInt3);
            } else {
                sparseArray.append(readInt2, null);
            }
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static SparseBooleanArray C(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        SparseBooleanArray readSparseBooleanArray = parcel.readSparseBooleanArray();
        parcel.setDataPosition(dataPosition + Y);
        return readSparseBooleanArray;
    }

    public static SparseIntArray D(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseIntArray.append(parcel.readInt(), parcel.readInt());
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseIntArray;
    }

    public static SparseLongArray E(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        SparseLongArray sparseLongArray = new SparseLongArray();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseLongArray.append(parcel.readInt(), parcel.readLong());
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseLongArray;
    }

    public static String F(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + Y);
        return readString;
    }

    public static String[] G(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + Y);
        return createStringArray;
    }

    public static ArrayList<String> H(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + Y);
        return createStringArrayList;
    }

    public static SparseArray<String> I(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        SparseArray<String> sparseArray = new SparseArray<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), parcel.readString());
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static void J(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Overread allowed size end=");
            sb.append(i);
            throw new ParseException(sb.toString(), parcel);
        }
    }

    public static boolean K(Parcel parcel, int i) {
        a(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean L(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        if (Y == 0) {
            return null;
        }
        a(parcel, i, Y, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static byte M(Parcel parcel, int i) {
        a(parcel, i, 4);
        return (byte) parcel.readInt();
    }

    public static char N(Parcel parcel, int i) {
        a(parcel, i, 4);
        return (char) parcel.readInt();
    }

    public static double O(Parcel parcel, int i) {
        a(parcel, i, 8);
        return parcel.readDouble();
    }

    public static Double P(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        if (Y == 0) {
            return null;
        }
        a(parcel, i, Y, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float Q(Parcel parcel, int i) {
        a(parcel, i, 4);
        return parcel.readFloat();
    }

    public static Float R(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        if (Y == 0) {
            return null;
        }
        a(parcel, i, Y, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder S(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + Y);
        return readStrongBinder;
    }

    public static int T(Parcel parcel, int i) {
        a(parcel, i, 4);
        return parcel.readInt();
    }

    public static Integer U(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        if (Y == 0) {
            return null;
        }
        a(parcel, i, Y, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long V(Parcel parcel, int i) {
        a(parcel, i, 8);
        return parcel.readLong();
    }

    public static Long W(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        if (Y == 0) {
            return null;
        }
        a(parcel, i, Y, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short X(Parcel parcel, int i) {
        a(parcel, i, 4);
        return (short) parcel.readInt();
    }

    public static int Y(Parcel parcel, int i) {
        return (i & a.f878c) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    public static void Z(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + Y(parcel, i));
    }

    public static int a(int i) {
        return i & 65535;
    }

    public static int a(Parcel parcel) {
        return parcel.readInt();
    }

    public static int b(Parcel parcel) {
        int a2 = a(parcel);
        int Y = Y(parcel, a2);
        int dataPosition = parcel.dataPosition();
        if (a(a2) != 20293) {
            String valueOf = String.valueOf(Integer.toHexString(a2));
            throw new ParseException(valueOf.length() != 0 ? "Expected object header. Got 0x".concat(valueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i = Y + dataPosition;
        if (i >= dataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    public static BigInteger c(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + Y);
        return new BigInteger(createByteArray);
    }

    public static BigInteger[] d(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            bigIntegerArr[i2] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + Y);
        return bigIntegerArr;
    }

    public static boolean[] e(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        boolean[] createBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(dataPosition + Y);
        return createBooleanArray;
    }

    public static ArrayList<Boolean> f(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<Boolean> arrayList = new ArrayList<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Boolean.valueOf(parcel.readInt() != 0));
        }
        parcel.setDataPosition(dataPosition + Y);
        return arrayList;
    }

    public static Bundle g(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + Y);
        return readBundle;
    }

    public static byte[] h(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + Y);
        return createByteArray;
    }

    public static byte[][] i(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            bArr[i2] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + Y);
        return bArr;
    }

    public static SparseArray<byte[]> j(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        SparseArray<byte[]> sparseArray = new SparseArray<>(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static char[] k(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        char[] createCharArray = parcel.createCharArray();
        parcel.setDataPosition(dataPosition + Y);
        return createCharArray;
    }

    public static double[] l(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        double[] createDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(dataPosition + Y);
        return createDoubleArray;
    }

    public static ArrayList<Double> m(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<Double> arrayList = new ArrayList<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Double.valueOf(parcel.readDouble()));
        }
        parcel.setDataPosition(dataPosition + Y);
        return arrayList;
    }

    public static SparseArray<Double> n(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        SparseArray<Double> sparseArray = new SparseArray<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), Double.valueOf(parcel.readDouble()));
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static float[] o(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        float[] createFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(dataPosition + Y);
        return createFloatArray;
    }

    public static ArrayList<Float> p(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<Float> arrayList = new ArrayList<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Float.valueOf(parcel.readFloat()));
        }
        parcel.setDataPosition(dataPosition + Y);
        return arrayList;
    }

    public static SparseArray<Float> q(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        SparseArray<Float> sparseArray = new SparseArray<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), Float.valueOf(parcel.readFloat()));
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static IBinder[] r(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        IBinder[] createBinderArray = parcel.createBinderArray();
        parcel.setDataPosition(dataPosition + Y);
        return createBinderArray;
    }

    public static ArrayList<IBinder> s(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<IBinder> createBinderArrayList = parcel.createBinderArrayList();
        parcel.setDataPosition(dataPosition + Y);
        return createBinderArrayList;
    }

    public static SparseArray<IBinder> t(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        SparseArray<IBinder> sparseArray = new SparseArray<>(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), parcel.readStrongBinder());
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static int[] u(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + Y);
        return createIntArray;
    }

    public static ArrayList<Integer> v(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(dataPosition + Y);
        return arrayList;
    }

    public static long[] w(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        long[] createLongArray = parcel.createLongArray();
        parcel.setDataPosition(dataPosition + Y);
        return createLongArray;
    }

    public static ArrayList<Long> x(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<Long> arrayList = new ArrayList<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Long.valueOf(parcel.readLong()));
        }
        parcel.setDataPosition(dataPosition + Y);
        return arrayList;
    }

    public static Parcel y(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.appendFrom(parcel, dataPosition, Y);
        parcel.setDataPosition(dataPosition + Y);
        return obtain;
    }

    public static Parcel[] z(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        Parcel[] parcelArr = new Parcel[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            int readInt2 = parcel.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = parcel.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt2);
                parcelArr[i2] = obtain;
                parcel.setDataPosition(dataPosition2 + readInt2);
            } else {
                parcelArr[i2] = null;
            }
        }
        parcel.setDataPosition(dataPosition + Y);
        return parcelArr;
    }

    private static void a(Parcel parcel, int i, int i2) {
        int Y = Y(parcel, i);
        if (Y != i2) {
            String hexString = Integer.toHexString(Y);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i2);
            sb.append(" got ");
            sb.append(Y);
            sb.append(" (0x");
            sb.append(hexString);
            sb.append(")");
            throw new ParseException(sb.toString(), parcel);
        }
    }

    private static void a(Parcel parcel, int i, int i2, int i3) {
        if (i2 != i3) {
            String hexString = Integer.toHexString(i2);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i3);
            sb.append(" got ");
            sb.append(i2);
            sb.append(" (0x");
            sb.append(hexString);
            sb.append(")");
            throw new ParseException(sb.toString(), parcel);
        }
    }

    public static <T> ArrayList<T> c(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        ArrayList<T> createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + Y);
        return createTypedArrayList;
    }

    public static BigDecimal a(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + Y);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static <T> SparseArray<T> d(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        SparseArray<T> sparseArray = new SparseArray<>();
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
        }
        parcel.setDataPosition(dataPosition + Y);
        return sparseArray;
    }

    public static BigDecimal[] b(Parcel parcel, int i) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            byte[] createByteArray = parcel.createByteArray();
            bigDecimalArr[i2] = new BigDecimal(new BigInteger(createByteArray), parcel.readInt());
        }
        parcel.setDataPosition(dataPosition + Y);
        return bigDecimalArr;
    }

    public static <T extends Parcelable> T a(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + Y);
        return createFromParcel;
    }

    public static <T> T[] b(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + Y);
        return tArr;
    }

    public static void a(Parcel parcel, int i, List list, ClassLoader classLoader) {
        int Y = Y(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Y != 0) {
            parcel.readList(list, classLoader);
            parcel.setDataPosition(dataPosition + Y);
        }
    }
}
