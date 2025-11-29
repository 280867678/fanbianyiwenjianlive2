package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.core.p026d.p027a.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* renamed from: com.google.android.gms.common.internal.safeparcel.a */
/* loaded from: classes.dex */
public class C3253a {
    private C3253a() {
    }

    /* renamed from: b */
    private static void m21306b(Parcel parcel, int i, int i2) {
        if (i2 >= 65535) {
            parcel.writeInt(i | SupportMenu.f4723f);
            parcel.writeInt(i2);
            return;
        }
        parcel.writeInt(i | (i2 << 16));
    }

    /* renamed from: b */
    private static int m21307b(Parcel parcel, int i) {
        parcel.writeInt(i | SupportMenu.f4723f);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: c */
    private static void m21303c(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: a */
    public static int m21349a(Parcel parcel) {
        return m21307b(parcel, 20293);
    }

    /* renamed from: a */
    public static void m21348a(Parcel parcel, int i) {
        m21303c(parcel, i);
    }

    /* renamed from: a */
    public static void m21323a(Parcel parcel, int i, boolean z) {
        m21306b(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: a */
    public static void m21333a(Parcel parcel, int i, Boolean bool, boolean z) {
        if (bool != null) {
            m21306b(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21347a(Parcel parcel, int i, byte b) {
        m21306b(parcel, i, 4);
        parcel.writeInt(b);
    }

    /* renamed from: a */
    public static void m21346a(Parcel parcel, int i, char c) {
        m21306b(parcel, i, 4);
        parcel.writeInt(c);
    }

    /* renamed from: a */
    public static void m21324a(Parcel parcel, int i, short s) {
        m21306b(parcel, i, 4);
        parcel.writeInt(s);
    }

    /* renamed from: a */
    public static void m21343a(Parcel parcel, int i, int i2) {
        m21306b(parcel, i, 4);
        parcel.writeInt(i2);
    }

    /* renamed from: a */
    public static void m21330a(Parcel parcel, int i, Integer num, boolean z) {
        if (num != null) {
            m21306b(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21342a(Parcel parcel, int i, long j) {
        m21306b(parcel, i, 8);
        parcel.writeLong(j);
    }

    /* renamed from: a */
    public static void m21329a(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            m21306b(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21326a(Parcel parcel, int i, BigInteger bigInteger, boolean z) {
        if (bigInteger != null) {
            int b = m21307b(parcel, i);
            parcel.writeByteArray(bigInteger.toByteArray());
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21344a(Parcel parcel, int i, float f) {
        m21306b(parcel, i, 4);
        parcel.writeFloat(f);
    }

    /* renamed from: a */
    public static void m21331a(Parcel parcel, int i, Float f, boolean z) {
        if (f != null) {
            m21306b(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21345a(Parcel parcel, int i, double d) {
        m21306b(parcel, i, 8);
        parcel.writeDouble(d);
    }

    /* renamed from: a */
    public static void m21332a(Parcel parcel, int i, Double d, boolean z) {
        if (d != null) {
            m21306b(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21327a(Parcel parcel, int i, BigDecimal bigDecimal, boolean z) {
        if (bigDecimal != null) {
            int b = m21307b(parcel, i);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21328a(Parcel parcel, int i, String str, boolean z) {
        if (str != null) {
            int b = m21307b(parcel, i);
            parcel.writeString(str);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21340a(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder != null) {
            int b = m21307b(parcel, i);
            parcel.writeStrongBinder(iBinder);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21338a(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable != null) {
            int b = m21307b(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21341a(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle != null) {
            int b = m21307b(parcel, i);
            parcel.writeBundle(bundle);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21322a(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeByteArray(bArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21309a(Parcel parcel, int i, byte[][] bArr, boolean z) {
        if (bArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21310a(Parcel parcel, int i, boolean[] zArr, boolean z) {
        if (zArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeBooleanArray(zArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21321a(Parcel parcel, int i, char[] cArr, boolean z) {
        if (cArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeCharArray(cArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21318a(Parcel parcel, int i, int[] iArr, boolean z) {
        if (iArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeIntArray(iArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21317a(Parcel parcel, int i, long[] jArr, boolean z) {
        if (jArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeLongArray(jArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21311a(Parcel parcel, int i, BigInteger[] bigIntegerArr, boolean z) {
        if (bigIntegerArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeInt(bigIntegerArr.length);
            for (BigInteger bigInteger : bigIntegerArr) {
                parcel.writeByteArray(bigInteger.toByteArray());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21319a(Parcel parcel, int i, float[] fArr, boolean z) {
        if (fArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeFloatArray(fArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21320a(Parcel parcel, int i, double[] dArr, boolean z) {
        if (dArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeDoubleArray(dArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21312a(Parcel parcel, int i, BigDecimal[] bigDecimalArr, boolean z) {
        if (bigDecimalArr != null) {
            int b = m21307b(parcel, i);
            int length = bigDecimalArr.length;
            parcel.writeInt(length);
            for (int i2 = 0; i2 < length; i2++) {
                parcel.writeByteArray(bigDecimalArr[i2].unscaledValue().toByteArray());
                parcel.writeInt(bigDecimalArr[i2].scale());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21313a(Parcel parcel, int i, String[] strArr, boolean z) {
        if (strArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeStringArray(strArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21316a(Parcel parcel, int i, IBinder[] iBinderArr, boolean z) {
        if (iBinderArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeBinderArray(iBinderArr);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21325a(Parcel parcel, int i, List<Boolean> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(list.get(i2).booleanValue() ? 1 : 0);
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: b */
    public static void m21304b(Parcel parcel, int i, List<Integer> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(list.get(i2).intValue());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: c */
    public static void m21301c(Parcel parcel, int i, List<Long> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeLong(list.get(i2).longValue());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: d */
    public static void m21299d(Parcel parcel, int i, List<Float> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeFloat(list.get(i2).floatValue());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: e */
    public static void m21297e(Parcel parcel, int i, List<Double> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeDouble(list.get(i2).doubleValue());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: f */
    public static void m21295f(Parcel parcel, int i, List<String> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            parcel.writeStringList(list);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: g */
    public static void m21293g(Parcel parcel, int i, List<IBinder> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            parcel.writeBinderList(list);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static <T extends Parcelable> void m21314a(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeInt(tArr.length);
            for (T t : tArr) {
                if (t == null) {
                    parcel.writeInt(0);
                } else {
                    m21308a(parcel, t, i2);
                }
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: h */
    public static <T extends Parcelable> void m21292h(Parcel parcel, int i, List<T> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                T t = list.get(i2);
                if (t == null) {
                    parcel.writeInt(0);
                } else {
                    m21308a(parcel, t, 0);
                }
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    private static <T extends Parcelable> void m21308a(Parcel parcel, T t, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        t.writeToParcel(parcel, i);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    /* renamed from: a */
    public static void m21339a(Parcel parcel, int i, Parcel parcel2, boolean z) {
        if (parcel2 != null) {
            int b = m21307b(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21315a(Parcel parcel, int i, Parcel[] parcelArr, boolean z) {
        if (parcelArr != null) {
            int b = m21307b(parcel, i);
            parcel.writeInt(parcelArr.length);
            for (Parcel parcel2 : parcelArr) {
                if (parcel2 != null) {
                    parcel.writeInt(parcel2.dataSize());
                    parcel.appendFrom(parcel2, 0, parcel2.dataSize());
                } else {
                    parcel.writeInt(0);
                }
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: i */
    public static void m21291i(Parcel parcel, int i, List<Parcel> list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                Parcel parcel2 = list.get(i2);
                if (parcel2 != null) {
                    parcel.writeInt(parcel2.dataSize());
                    parcel.appendFrom(parcel2, 0, parcel2.dataSize());
                } else {
                    parcel.writeInt(0);
                }
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: j */
    public static void m21290j(Parcel parcel, int i, List list, boolean z) {
        if (list != null) {
            int b = m21307b(parcel, i);
            parcel.writeList(list);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21336a(Parcel parcel, int i, SparseBooleanArray sparseBooleanArray, boolean z) {
        if (sparseBooleanArray != null) {
            int b = m21307b(parcel, i);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21337a(Parcel parcel, int i, SparseArray<Double> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeDouble(sparseArray.valueAt(i2).doubleValue());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: b */
    public static void m21305b(Parcel parcel, int i, SparseArray<Float> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeFloat(sparseArray.valueAt(i2).floatValue());
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21335a(Parcel parcel, int i, SparseIntArray sparseIntArray, boolean z) {
        if (sparseIntArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseIntArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseIntArray.keyAt(i2));
                parcel.writeInt(sparseIntArray.valueAt(i2));
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m21334a(Parcel parcel, int i, SparseLongArray sparseLongArray, boolean z) {
        if (sparseLongArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseLongArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseLongArray.keyAt(i2));
                parcel.writeLong(sparseLongArray.valueAt(i2));
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: c */
    public static void m21302c(Parcel parcel, int i, SparseArray<String> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeString(sparseArray.valueAt(i2));
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: d */
    public static void m21300d(Parcel parcel, int i, SparseArray<Parcel> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                Parcel valueAt = sparseArray.valueAt(i2);
                if (valueAt != null) {
                    parcel.writeInt(valueAt.dataSize());
                    parcel.appendFrom(valueAt, 0, valueAt.dataSize());
                } else {
                    parcel.writeInt(0);
                }
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: e */
    public static <T extends Parcelable> void m21298e(Parcel parcel, int i, SparseArray<T> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                T valueAt = sparseArray.valueAt(i2);
                if (valueAt == null) {
                    parcel.writeInt(0);
                } else {
                    m21308a(parcel, valueAt, 0);
                }
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: f */
    public static void m21296f(Parcel parcel, int i, SparseArray<IBinder> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeStrongBinder(sparseArray.valueAt(i2));
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }

    /* renamed from: g */
    public static void m21294g(Parcel parcel, int i, SparseArray<byte[]> sparseArray, boolean z) {
        if (sparseArray != null) {
            int b = m21307b(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeByteArray(sparseArray.valueAt(i2));
            }
            m21303c(parcel, b);
        } else if (z) {
            m21306b(parcel, i, 0);
        }
    }
}
