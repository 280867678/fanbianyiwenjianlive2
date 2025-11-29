package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new Parcelable.Creator<FragmentManagerState>() { // from class: androidx.fragment.app.FragmentManagerState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentManagerState[] newArray(int i) {
            return new FragmentManagerState[i];
        }
    };

    /* renamed from: a */
    public ArrayList<FragmentState> f4369a;

    /* renamed from: b */
    public ArrayList<String> f4370b;

    /* renamed from: c */
    public BackStackState[] f4371c;

    /* renamed from: d */
    public int f4372d;

    /* renamed from: e */
    public String f4373e;

    /* renamed from: f */
    public ArrayList<String> f4374f;

    /* renamed from: g */
    public ArrayList<Bundle> f4375g;

    /* renamed from: h */
    public ArrayList<FragmentManager.LaunchedFragmentInfo> f4376h;

    public FragmentManagerState() {
        this.f4373e = null;
        this.f4374f = new ArrayList<>();
        this.f4375g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f4369a);
        parcel.writeStringList(this.f4370b);
        parcel.writeTypedArray(this.f4371c, i);
        parcel.writeInt(this.f4372d);
        parcel.writeString(this.f4373e);
        parcel.writeStringList(this.f4374f);
        parcel.writeTypedList(this.f4375g);
        parcel.writeTypedList(this.f4376h);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f4373e = null;
        this.f4374f = new ArrayList<>();
        this.f4375g = new ArrayList<>();
        this.f4369a = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f4370b = parcel.createStringArrayList();
        this.f4371c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f4372d = parcel.readInt();
        this.f4373e = parcel.readString();
        this.f4374f = parcel.createStringArrayList();
        this.f4375g = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f4376h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
