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
    ArrayList<FragmentState> f6423a;

    /* renamed from: b */
    ArrayList<String> f6424b;

    /* renamed from: c */
    BackStackState[] f6425c;

    /* renamed from: d */
    String f6426d;

    /* renamed from: e */
    int f6427e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FragmentManagerState() {
        this.f6426d = null;
    }

    public FragmentManagerState(Parcel parcel) {
        this.f6426d = null;
        this.f6423a = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f6424b = parcel.createStringArrayList();
        this.f6425c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f6426d = parcel.readString();
        this.f6427e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f6423a);
        parcel.writeStringList(this.f6424b);
        parcel.writeTypedArray(this.f6425c, i);
        parcel.writeString(this.f6426d);
        parcel.writeInt(this.f6427e);
    }
}
