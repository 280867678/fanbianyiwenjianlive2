package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.timepicker.d */
/* loaded from: classes.dex */
public class C5059d implements Parcelable {
    public static final Parcelable.Creator<C5059d> CREATOR = new C5060a();

    /* renamed from: a */
    private final C5056b f19592a;

    /* renamed from: b */
    private final C5056b f19593b;

    /* renamed from: c */
    final int f19594c;

    /* renamed from: d */
    int f19595d;

    /* renamed from: e */
    int f19596e;

    /* renamed from: f */
    int f19597f;

    /* renamed from: g */
    int f19598g;

    /* renamed from: com.google.android.material.timepicker.d$a */
    /* loaded from: classes.dex */
    static class C5060a implements Parcelable.Creator<C5059d> {
        C5060a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C5059d createFromParcel(Parcel parcel) {
            return new C5059d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C5059d[] newArray(int i) {
            return new C5059d[i];
        }
    }

    public C5059d() {
        this(0);
    }

    public C5059d(int i) {
        this(0, 0, 10, i);
    }

    public C5059d(int i, int i2, int i3, int i4) {
        this.f19595d = i;
        this.f19596e = i2;
        this.f19597f = i3;
        this.f19594c = i4;
        this.f19598g = m8553G(i);
        this.f19592a = new C5056b(59);
        this.f19593b = new C5056b(i4 == 1 ? 24 : 12);
    }

    protected C5059d(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    /* renamed from: C */
    public static String m8557C(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    /* renamed from: G */
    private static int m8553G(int i) {
        return i >= 12 ? 1 : 0;
    }

    /* renamed from: l */
    public static String m8549l(Resources resources, CharSequence charSequence) {
        return m8557C(resources, charSequence, "%02d");
    }

    /* renamed from: D */
    public int m8556D() {
        if (this.f19594c == 1) {
            return this.f19595d % 24;
        }
        int i = this.f19595d;
        if (i % 12 == 0) {
            return 12;
        }
        return this.f19598g == 1 ? i - 12 : i;
    }

    /* renamed from: E */
    public C5056b m8555E() {
        return this.f19593b;
    }

    /* renamed from: F */
    public C5056b m8554F() {
        return this.f19592a;
    }

    /* renamed from: H */
    public void m8552H(int i) {
        if (this.f19594c == 1) {
            this.f19595d = i;
            return;
        }
        int i2 = 12;
        int i3 = i % 12;
        if (this.f19598g != 1) {
            i2 = 0;
        }
        this.f19595d = i3 + i2;
    }

    /* renamed from: I */
    public void m8551I(int i) {
        this.f19596e = i % 60;
    }

    /* renamed from: J */
    public void m8550J(int i) {
        int i2;
        if (i != this.f19598g) {
            this.f19598g = i;
            int i3 = this.f19595d;
            if (i3 < 12 && i == 1) {
                i2 = i3 + 12;
            } else if (i3 < 12 || i != 0) {
                return;
            } else {
                i2 = i3 - 12;
            }
            this.f19595d = i2;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5059d)) {
            return false;
        }
        C5059d c5059d = (C5059d) obj;
        return this.f19595d == c5059d.f19595d && this.f19596e == c5059d.f19596e && this.f19594c == c5059d.f19594c && this.f19597f == c5059d.f19597f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19594c), Integer.valueOf(this.f19595d), Integer.valueOf(this.f19596e), Integer.valueOf(this.f19597f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f19595d);
        parcel.writeInt(this.f19596e);
        parcel.writeInt(this.f19597f);
        parcel.writeInt(this.f19594c);
    }
}
