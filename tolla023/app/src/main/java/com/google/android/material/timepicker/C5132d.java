package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.timepicker.d */
/* loaded from: classes.dex */
public class C5132d implements Parcelable {
    public static final Parcelable.Creator<C5132d> CREATOR = new C5133a();

    /* renamed from: a */
    private final C5129b f19765a;

    /* renamed from: b */
    private final C5129b f19766b;

    /* renamed from: c */
    final int f19767c;

    /* renamed from: d */
    int f19768d;

    /* renamed from: e */
    int f19769e;

    /* renamed from: f */
    int f19770f;

    /* renamed from: g */
    int f19771g;

    /* renamed from: com.google.android.material.timepicker.d$a */
    /* loaded from: classes.dex */
    static class C5133a implements Parcelable.Creator<C5132d> {
        C5133a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C5132d createFromParcel(Parcel parcel) {
            return new C5132d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C5132d[] newArray(int i) {
            return new C5132d[i];
        }
    }

    public C5132d() {
        this(0);
    }

    public C5132d(int i) {
        this(0, 0, 10, i);
    }

    public C5132d(int i, int i2, int i3, int i4) {
        this.f19768d = i;
        this.f19769e = i2;
        this.f19770f = i3;
        this.f19767c = i4;
        this.f19771g = m9463G(i);
        this.f19765a = new C5129b(59);
        this.f19766b = new C5129b(i4 == 1 ? 24 : 12);
    }

    protected C5132d(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    /* renamed from: C */
    public static String m9467C(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    /* renamed from: G */
    private static int m9463G(int i) {
        return i >= 12 ? 1 : 0;
    }

    /* renamed from: n */
    public static String m9459n(Resources resources, CharSequence charSequence) {
        return m9467C(resources, charSequence, "%02d");
    }

    /* renamed from: D */
    public int m9466D() {
        if (this.f19767c == 1) {
            return this.f19768d % 24;
        }
        int i = this.f19768d;
        if (i % 12 == 0) {
            return 12;
        }
        return this.f19771g == 1 ? i - 12 : i;
    }

    /* renamed from: E */
    public C5129b m9465E() {
        return this.f19766b;
    }

    /* renamed from: F */
    public C5129b m9464F() {
        return this.f19765a;
    }

    /* renamed from: H */
    public void m9462H(int i) {
        if (this.f19767c == 1) {
            this.f19768d = i;
            return;
        }
        int i2 = 12;
        int i3 = i % 12;
        if (this.f19771g != 1) {
            i2 = 0;
        }
        this.f19768d = i3 + i2;
    }

    /* renamed from: I */
    public void m9461I(int i) {
        this.f19769e = i % 60;
    }

    /* renamed from: J */
    public void m9460J(int i) {
        int i2;
        if (i != this.f19771g) {
            this.f19771g = i;
            int i3 = this.f19768d;
            if (i3 < 12 && i == 1) {
                i2 = i3 + 12;
            } else if (i3 < 12 || i != 0) {
                return;
            } else {
                i2 = i3 - 12;
            }
            this.f19768d = i2;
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
        if (!(obj instanceof C5132d)) {
            return false;
        }
        C5132d c5132d = (C5132d) obj;
        return this.f19768d == c5132d.f19768d && this.f19769e == c5132d.f19769e && this.f19767c == c5132d.f19767c && this.f19770f == c5132d.f19770f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19767c), Integer.valueOf(this.f19768d), Integer.valueOf(this.f19769e), Integer.valueOf(this.f19770f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f19768d);
        parcel.writeInt(this.f19769e);
        parcel.writeInt(this.f19770f);
        parcel.writeInt(this.f19767c);
    }
}
