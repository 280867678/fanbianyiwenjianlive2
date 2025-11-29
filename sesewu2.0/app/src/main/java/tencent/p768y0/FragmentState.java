package tencent.p768y0;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: tencent.y0.g0 */
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new C6879a();

    /* renamed from: a */
    public final String f25913a;

    /* renamed from: b */
    public final String f25914b;

    /* renamed from: c */
    public final boolean f25915c;

    /* renamed from: d */
    public final int f25916d;

    /* renamed from: e */
    public final int f25917e;

    /* renamed from: f */
    public final String f25918f;

    /* renamed from: g */
    public final boolean f25919g;

    /* renamed from: h */
    public final boolean f25920h;

    /* renamed from: i */
    public final boolean f25921i;

    /* renamed from: j */
    public final Bundle f25922j;

    /* renamed from: k */
    public final boolean f25923k;

    /* renamed from: l */
    public final int f25924l;

    /* renamed from: m */
    public Bundle f25925m;

    /* compiled from: FragmentState.java */
    /* renamed from: tencent.y0.g0$a */
    /* loaded from: classes.dex */
    public class C6879a implements Parcelable.Creator<FragmentState> {
        @Override // android.os.Parcelable.Creator
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }
    }

    public FragmentState(Fragment mVar) {
        this.f25913a = mVar.getClass().getName();
        this.f25914b = mVar.f26012e;
        this.f25915c = mVar.f26020m;
        this.f25916d = mVar.f26029v;
        this.f25917e = mVar.f26030w;
        this.f25918f = mVar.f26031x;
        this.f25919g = mVar.f25989A;
        this.f25920h = mVar.f26019l;
        this.f25921i = mVar.f26033z;
        this.f25922j = mVar.f26013f;
        this.f25923k = mVar.f26032y;
        this.f25924l = mVar.f26002X.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        sb.append("FragmentState{");
        sb.append(this.f25913a);
        sb.append(" (");
        sb.append(this.f25914b);
        sb.append(")}:");
        if (this.f25915c) {
            sb.append(" fromLayout");
        }
        if (this.f25917e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f25917e));
        }
        String str = this.f25918f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f25918f);
        }
        if (this.f25919g) {
            sb.append(" retainInstance");
        }
        if (this.f25920h) {
            sb.append(" removing");
        }
        if (this.f25921i) {
            sb.append(" detached");
        }
        if (this.f25923k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f25913a);
        parcel.writeString(this.f25914b);
        parcel.writeInt(this.f25915c ? 1 : 0);
        parcel.writeInt(this.f25916d);
        parcel.writeInt(this.f25917e);
        parcel.writeString(this.f25918f);
        parcel.writeInt(this.f25919g ? 1 : 0);
        parcel.writeInt(this.f25920h ? 1 : 0);
        parcel.writeInt(this.f25921i ? 1 : 0);
        parcel.writeBundle(this.f25922j);
        parcel.writeInt(this.f25923k ? 1 : 0);
        parcel.writeBundle(this.f25925m);
        parcel.writeInt(this.f25924l);
    }

    public FragmentState(Parcel parcel) {
        this.f25913a = parcel.readString();
        this.f25914b = parcel.readString();
        boolean z = true;
        this.f25915c = parcel.readInt() != 0;
        this.f25916d = parcel.readInt();
        this.f25917e = parcel.readInt();
        this.f25918f = parcel.readString();
        this.f25919g = parcel.readInt() != 0;
        this.f25920h = parcel.readInt() != 0;
        this.f25921i = parcel.readInt() != 0;
        this.f25922j = parcel.readBundle();
        this.f25923k = parcel.readInt() == 0 ? false : z;
        this.f25925m = parcel.readBundle();
        this.f25924l = parcel.readInt();
    }
}
