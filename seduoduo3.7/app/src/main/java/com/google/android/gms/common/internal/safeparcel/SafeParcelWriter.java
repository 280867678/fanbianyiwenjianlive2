package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class SafeParcelWriter {
    /* renamed from: a */
    public static int m24824a(Parcel parcel) {
        return m24807b(parcel, 20293);
    }

    /* renamed from: b */
    public static void m24806b(Parcel parcel, int i, int i2) {
        if (i2 >= 65535) {
            parcel.writeInt(i | (-65536));
            parcel.writeInt(i2);
            return;
        }
        parcel.writeInt(i | (i2 << 16));
    }

    /* renamed from: c */
    public static void m24805c(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: a */
    public static void m24823a(Parcel parcel, int i) {
        m24805c(parcel, i);
    }

    /* renamed from: a */
    public static void m24810a(Parcel parcel, int i, boolean z) {
        m24806b(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: b */
    public static int m24807b(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: a */
    public static void m24816a(Parcel parcel, int i, Boolean bool, boolean z) {
        if (bool != null) {
            m24806b(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24821a(Parcel parcel, int i, int i2) {
        m24806b(parcel, i, 4);
        parcel.writeInt(i2);
    }

    /* renamed from: a */
    public static void m24820a(Parcel parcel, int i, long j) {
        m24806b(parcel, i, 8);
        parcel.writeLong(j);
    }

    /* renamed from: a */
    public static void m24813a(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            m24806b(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24822a(Parcel parcel, int i, float f) {
        m24806b(parcel, i, 4);
        parcel.writeFloat(f);
    }

    /* renamed from: a */
    public static void m24814a(Parcel parcel, int i, Float f, boolean z) {
        if (f != null) {
            m24806b(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24815a(Parcel parcel, int i, Double d, boolean z) {
        if (d != null) {
            m24806b(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24812a(Parcel parcel, int i, String str, boolean z) {
        if (str != null) {
            int b = m24807b(parcel, i);
            parcel.writeString(str);
            m24805c(parcel, b);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24818a(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder != null) {
            int b = m24807b(parcel, i);
            parcel.writeStrongBinder(iBinder);
            m24805c(parcel, b);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24817a(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable != null) {
            int b = m24807b(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            m24805c(parcel, b);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24819a(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle != null) {
            int b = m24807b(parcel, i);
            parcel.writeBundle(bundle);
            m24805c(parcel, b);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static void m24811a(Parcel parcel, int i, List<String> list, boolean z) {
        if (list != null) {
            int b = m24807b(parcel, i);
            parcel.writeStringList(list);
            m24805c(parcel, b);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static <T extends Parcelable> void m24809a(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr != null) {
            int b = m24807b(parcel, i);
            parcel.writeInt(tArr.length);
            for (T t : tArr) {
                if (t == null) {
                    parcel.writeInt(0);
                } else {
                    m24808a(parcel, t, i2);
                }
            }
            m24805c(parcel, b);
        } else if (z) {
            m24806b(parcel, i, 0);
        }
    }

    /* renamed from: a */
    public static <T extends Parcelable> void m24808a(Parcel parcel, T t, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        t.writeToParcel(parcel, i);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }
}
