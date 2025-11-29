package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.IntRange;
import java.util.Arrays;

/* loaded from: classes.dex */
public class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new Parcelable.Creator<TimeModel>() { // from class: com.google.android.material.timepicker.TimeModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeModel[] newArray(int i) {
            return new TimeModel[i];
        }
    };

    /* renamed from: a */
    public final MaxInputValidator f23947a;

    /* renamed from: b */
    public final MaxInputValidator f23948b;

    /* renamed from: c */
    public final int f23949c;

    /* renamed from: d */
    public int f23950d;

    /* renamed from: e */
    public int f23951e;

    /* renamed from: f */
    public int f23952f;

    /* renamed from: g */
    public int f23953g;

    public TimeModel() {
        this(0);
    }

    /* renamed from: a */
    public static int m19469a(int i) {
        return i >= 12 ? 1 : 0;
    }

    /* renamed from: a */
    public int m19470a() {
        if (this.f23949c == 1) {
            return this.f23950d % 24;
        }
        int i = this.f23950d;
        if (i % 12 == 0) {
            return 12;
        }
        return this.f23953g == 1 ? i - 12 : i;
    }

    /* renamed from: b */
    public void m19465b(int i) {
        if (this.f23949c == 1) {
            this.f23950d = i;
            return;
        }
        int i2 = 12;
        int i3 = i % 12;
        if (this.f23953g != 1) {
            i2 = 0;
        }
        this.f23950d = i3 + i2;
    }

    /* renamed from: c */
    public void m19464c(@IntRange(from = 0, to = 60) int i) {
        this.f23951e = i % 60;
    }

    /* renamed from: d */
    public void m19463d(int i) {
        if (i != this.f23953g) {
            this.f23953g = i;
            int i2 = this.f23950d;
            if (i2 >= 12 || i != 1) {
                int i3 = this.f23950d;
                if (i3 >= 12 && i == 0) {
                    this.f23950d = i3 - 12;
                    return;
                }
                return;
            }
            this.f23950d = i2 + 12;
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
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f23950d == timeModel.f23950d && this.f23951e == timeModel.f23951e && this.f23949c == timeModel.f23949c && this.f23952f == timeModel.f23952f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f23949c), Integer.valueOf(this.f23950d), Integer.valueOf(this.f23951e), Integer.valueOf(this.f23952f)});
    }

    /* renamed from: k */
    public MaxInputValidator m19462k() {
        return this.f23947a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f23950d);
        parcel.writeInt(this.f23951e);
        parcel.writeInt(this.f23952f);
        parcel.writeInt(this.f23949c);
    }

    public TimeModel(int i) {
        this(0, 0, 10, i);
    }

    public TimeModel(int i, int i2, int i3, int i4) {
        this.f23950d = i;
        this.f23951e = i2;
        this.f23952f = i3;
        this.f23949c = i4;
        this.f23953g = m19469a(i);
        this.f23947a = new MaxInputValidator(59);
        this.f23948b = new MaxInputValidator(i4 == 1 ? 24 : 12);
    }

    /* renamed from: b */
    public MaxInputValidator m19466b() {
        return this.f23948b;
    }

    /* renamed from: a */
    public static String m19468a(Resources resources, CharSequence charSequence) {
        return m19467a(resources, charSequence, "%02d");
    }

    /* renamed from: a */
    public static String m19467a(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    public TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
