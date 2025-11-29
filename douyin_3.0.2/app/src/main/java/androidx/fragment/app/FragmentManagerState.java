package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new Parcelable.Creator<FragmentManagerState>() { // from class: androidx.fragment.app.FragmentManagerState.1
        /* renamed from: a */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        /* renamed from: a */
        public FragmentManagerState[] newArray(int i) {
            return new FragmentManagerState[i];
        }
    };

    /* renamed from: a */
    ArrayList<FragmentState> f4976a;

    /* renamed from: b */
    ArrayList<String> f4977b;

    /* renamed from: c */
    BackStackState[] f4978c;

    /* renamed from: d */
    String f4979d;

    /* renamed from: e */
    int f4980e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FragmentManagerState() {
        this.f4979d = null;
    }

    public FragmentManagerState(Parcel parcel) {
        this.f4979d = null;
        this.f4976a = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f4977b = parcel.createStringArrayList();
        this.f4978c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f4979d = parcel.readString();
        this.f4980e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f4976a);
        parcel.writeStringList(this.f4977b);
        parcel.writeTypedArray(this.f4978c, i);
        parcel.writeString(this.f4979d);
        parcel.writeInt(this.f4980e);
    }
}
