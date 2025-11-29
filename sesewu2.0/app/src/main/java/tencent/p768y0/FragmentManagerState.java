package tencent.p768y0;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import tencent.p768y0.FragmentManager;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: tencent.y0.d0 */
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new C6873a();

    /* renamed from: a */
    public ArrayList<FragmentState> f25891a;

    /* renamed from: b */
    public ArrayList<String> f25892b;

    /* renamed from: c */
    public BackStackState[] f25893c;

    /* renamed from: d */
    public int f25894d;

    /* renamed from: e */
    public String f25895e;

    /* renamed from: f */
    public ArrayList<String> f25896f;

    /* renamed from: g */
    public ArrayList<Bundle> f25897g;

    /* renamed from: h */
    public ArrayList<FragmentManager.C6863l> f25898h;

    /* compiled from: FragmentManagerState.java */
    /* renamed from: tencent.y0.d0$a */
    /* loaded from: classes.dex */
    public class C6873a implements Parcelable.Creator<FragmentManagerState> {
        @Override // android.os.Parcelable.Creator
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FragmentManagerState[] newArray(int i) {
            return new FragmentManagerState[i];
        }
    }

    public FragmentManagerState() {
        this.f25895e = null;
        this.f25896f = new ArrayList<>();
        this.f25897g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f25891a);
        parcel.writeStringList(this.f25892b);
        parcel.writeTypedArray(this.f25893c, i);
        parcel.writeInt(this.f25894d);
        parcel.writeString(this.f25895e);
        parcel.writeStringList(this.f25896f);
        parcel.writeTypedList(this.f25897g);
        parcel.writeTypedList(this.f25898h);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f25895e = null;
        this.f25896f = new ArrayList<>();
        this.f25897g = new ArrayList<>();
        this.f25891a = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f25892b = parcel.createStringArrayList();
        this.f25893c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f25894d = parcel.readInt();
        this.f25895e = parcel.readString();
        this.f25896f = parcel.createStringArrayList();
        this.f25897g = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f25898h = parcel.createTypedArrayList(FragmentManager.C6863l.CREATOR);
    }
}
