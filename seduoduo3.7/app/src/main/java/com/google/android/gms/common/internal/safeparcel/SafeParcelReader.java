package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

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

    /* renamed from: a */
    public static int m24846a(int i) {
        return i & 65535;
    }

    /* renamed from: a */
    public static int m24845a(Parcel parcel) {
        return parcel.readInt();
    }

    /* renamed from: b */
    public static int m24840b(Parcel parcel) {
        int a = m24845a(parcel);
        int n = m24826n(parcel, a);
        int dataPosition = parcel.dataPosition();
        if (m24846a(a) != 20293) {
            String valueOf = String.valueOf(Integer.toHexString(a));
            throw new ParseException(valueOf.length() != 0 ? "Expected object header. Got 0x".concat(valueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i = n + dataPosition;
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

    /* renamed from: c */
    public static ArrayList<String> m24837c(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (n == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + n);
        return createStringArrayList;
    }

    /* renamed from: d */
    public static void m24836d(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Overread allowed size end=");
            sb.append(i);
            throw new ParseException(sb.toString(), parcel);
        }
    }

    /* renamed from: e */
    public static boolean m24835e(Parcel parcel, int i) {
        m24843a(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    /* renamed from: f */
    public static Boolean m24834f(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        if (n == 0) {
            return null;
        }
        m24842a(parcel, i, n, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* renamed from: g */
    public static Double m24833g(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        if (n == 0) {
            return null;
        }
        m24842a(parcel, i, n, 8);
        return Double.valueOf(parcel.readDouble());
    }

    /* renamed from: h */
    public static float m24832h(Parcel parcel, int i) {
        m24843a(parcel, i, 4);
        return parcel.readFloat();
    }

    /* renamed from: i */
    public static Float m24831i(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        if (n == 0) {
            return null;
        }
        m24842a(parcel, i, n, 4);
        return Float.valueOf(parcel.readFloat());
    }

    /* renamed from: j */
    public static IBinder m24830j(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (n == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + n);
        return readStrongBinder;
    }

    /* renamed from: k */
    public static int m24829k(Parcel parcel, int i) {
        m24843a(parcel, i, 4);
        return parcel.readInt();
    }

    /* renamed from: l */
    public static long m24828l(Parcel parcel, int i) {
        m24843a(parcel, i, 8);
        return parcel.readLong();
    }

    /* renamed from: m */
    public static Long m24827m(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        if (n == 0) {
            return null;
        }
        m24842a(parcel, i, n, 8);
        return Long.valueOf(parcel.readLong());
    }

    /* renamed from: n */
    public static int m24826n(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* renamed from: o */
    public static void m24825o(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m24826n(parcel, i));
    }

    /* renamed from: a */
    public static void m24843a(Parcel parcel, int i, int i2) {
        int n = m24826n(parcel, i);
        if (n != i2) {
            String hexString = Integer.toHexString(n);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i2);
            sb.append(" got ");
            sb.append(n);
            sb.append(" (0x");
            sb.append(hexString);
            sb.append(")");
            throw new ParseException(sb.toString(), parcel);
        }
    }

    /* renamed from: a */
    public static void m24842a(Parcel parcel, int i, int i2, int i3) {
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

    /* renamed from: a */
    public static <T extends Parcelable> T m24841a(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int n = m24826n(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (n == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + n);
        return createFromParcel;
    }

    /* renamed from: b */
    public static String m24839b(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (n == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + n);
        return readString;
    }

    /* renamed from: a */
    public static Bundle m24844a(Parcel parcel, int i) {
        int n = m24826n(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (n == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + n);
        return readBundle;
    }

    /* renamed from: b */
    public static <T> T[] m24838b(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int n = m24826n(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (n == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + n);
        return tArr;
    }
}
