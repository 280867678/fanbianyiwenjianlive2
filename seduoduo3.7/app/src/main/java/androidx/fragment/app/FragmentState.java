package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new Parcelable.Creator<FragmentState>() { // from class: androidx.fragment.app.FragmentState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }
    };

    /* renamed from: a */
    public final String f4390a;

    /* renamed from: b */
    public final String f4391b;

    /* renamed from: c */
    public final boolean f4392c;

    /* renamed from: d */
    public final int f4393d;

    /* renamed from: e */
    public final int f4394e;

    /* renamed from: f */
    public final String f4395f;

    /* renamed from: g */
    public final boolean f4396g;

    /* renamed from: h */
    public final boolean f4397h;

    /* renamed from: i */
    public final boolean f4398i;

    /* renamed from: j */
    public final Bundle f4399j;

    /* renamed from: k */
    public final boolean f4400k;

    /* renamed from: l */
    public final int f4401l;

    /* renamed from: m */
    public Bundle f4402m;

    public FragmentState(Fragment fragment) {
        this.f4390a = fragment.getClass().getName();
        this.f4391b = fragment.f4219g;
        this.f4392c = fragment.f4227o;
        this.f4393d = fragment.f4236x;
        this.f4394e = fragment.f4237y;
        this.f4395f = fragment.f4238z;
        this.f4396g = fragment.f4189C;
        this.f4397h = fragment.f4226n;
        this.f4398i = fragment.f4188B;
        this.f4399j = fragment.f4220h;
        this.f4400k = fragment.f4187A;
        this.f4401l = fragment.f4205S.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f4390a);
        sb.append(" (");
        sb.append(this.f4391b);
        sb.append(")}:");
        if (this.f4392c) {
            sb.append(" fromLayout");
        }
        if (this.f4394e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f4394e));
        }
        String str = this.f4395f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f4395f);
        }
        if (this.f4396g) {
            sb.append(" retainInstance");
        }
        if (this.f4397h) {
            sb.append(" removing");
        }
        if (this.f4398i) {
            sb.append(" detached");
        }
        if (this.f4400k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4390a);
        parcel.writeString(this.f4391b);
        parcel.writeInt(this.f4392c ? 1 : 0);
        parcel.writeInt(this.f4393d);
        parcel.writeInt(this.f4394e);
        parcel.writeString(this.f4395f);
        parcel.writeInt(this.f4396g ? 1 : 0);
        parcel.writeInt(this.f4397h ? 1 : 0);
        parcel.writeInt(this.f4398i ? 1 : 0);
        parcel.writeBundle(this.f4399j);
        parcel.writeInt(this.f4400k ? 1 : 0);
        parcel.writeBundle(this.f4402m);
        parcel.writeInt(this.f4401l);
    }

    public FragmentState(Parcel parcel) {
        this.f4390a = parcel.readString();
        this.f4391b = parcel.readString();
        boolean z = true;
        this.f4392c = parcel.readInt() != 0;
        this.f4393d = parcel.readInt();
        this.f4394e = parcel.readInt();
        this.f4395f = parcel.readString();
        this.f4396g = parcel.readInt() != 0;
        this.f4397h = parcel.readInt() != 0;
        this.f4398i = parcel.readInt() != 0;
        this.f4399j = parcel.readBundle();
        this.f4400k = parcel.readInt() == 0 ? false : z;
        this.f4402m = parcel.readBundle();
        this.f4401l = parcel.readInt();
    }
}
