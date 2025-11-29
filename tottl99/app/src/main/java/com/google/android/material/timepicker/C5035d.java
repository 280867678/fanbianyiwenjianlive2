package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.timepicker.d */
/* loaded from: classes.dex */
public class C5035d implements Parcelable {
    public static final Parcelable.Creator<C5035d> CREATOR = new C5036a();

    /* renamed from: a */
    private final C5032b f19579a;

    /* renamed from: b */
    private final C5032b f19580b;

    /* renamed from: c */
    final int f19581c;

    /* renamed from: d */
    int f19582d;

    /* renamed from: e */
    int f19583e;

    /* renamed from: f */
    int f19584f;

    /* renamed from: g */
    int f19585g;

    /* renamed from: com.google.android.material.timepicker.d$a */
    /* loaded from: classes.dex */
    static class C5036a implements Parcelable.Creator<C5035d> {
        C5036a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C5035d createFromParcel(Parcel parcel) {
            return new C5035d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C5035d[] newArray(int i) {
            return new C5035d[i];
        }
    }

    public C5035d() {
        this(0);
    }

    public C5035d(int i) {
        this(0, 0, 10, i);
    }

    public C5035d(int i, int i2, int i3, int i4) {
        this.f19582d = i;
        this.f19583e = i2;
        this.f19584f = i3;
        this.f19581c = i4;
        this.f19585g = m22539G(i);
        this.f19579a = new C5032b(59);
        this.f19580b = new C5032b(i4 == 1 ? 24 : 12);
    }

    protected C5035d(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    /* renamed from: C */
    public static String m22538C(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    /* renamed from: G */
    private static int m22539G(int i) {
        return i >= 12 ? 1 : 0;
    }

    /* renamed from: l */
    public static String m22540l(Resources resources, CharSequence charSequence) {
        return m22538C(resources, charSequence, "%02d");
    }

    /* renamed from: D */
    public int mo18360D() {
        if (this.f19581c == 1) {
            return this.f19582d % 24;
        }
        int i = this.f19582d;
        if (i % 12 == 0) {
            return 12;
        }
        return this.f19585g == 1 ? i - 12 : i;
    }

    /* renamed from: E */
    public C5032b mo18361E() {
        return this.f19580b;
    }

    /* renamed from: F */
    public C5032b mo18362F() {
        return this.f19579a;
    }

    /* renamed from: H */
    public void mo18363H(int i) {
        if (this.f19581c == 1) {
            this.f19582d = i;
            return;
        }
        int i2 = 12;
        int i3 = i % 12;
        if (this.f19585g != 1) {
            i2 = 0;
        }
        this.f19582d = i3 + i2;
    }

    /* renamed from: I */
    public void mo18364I(int i) {
        this.f19583e = i % 60;
    }

    /* renamed from: J */
    public void mo18365J(int i) {
        int i2;
        if (i != this.f19585g) {
            this.f19585g = i;
            int i3 = this.f19582d;
            if (i3 < 12 && i == 1) {
                i2 = i3 + 12;
            } else if (i3 < 12 || i != 0) {
                return;
            } else {
                i2 = i3 - 12;
            }
            this.f19582d = i2;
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
        if (!(obj instanceof C5035d)) {
            return false;
        }
        C5035d c5035d = (C5035d) obj;
        return this.f19582d == c5035d.f19582d && this.f19583e == c5035d.f19583e && this.f19581c == c5035d.f19581c && this.f19584f == c5035d.f19584f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19581c), Integer.valueOf(this.f19582d), Integer.valueOf(this.f19583e), Integer.valueOf(this.f19584f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f19582d);
        parcel.writeInt(this.f19583e);
        parcel.writeInt(this.f19584f);
        parcel.writeInt(this.f19581c);
    }
}
