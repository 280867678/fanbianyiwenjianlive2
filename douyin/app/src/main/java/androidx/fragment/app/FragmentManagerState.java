package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();
    ArrayList<FragmentState> o0;
    ArrayList<String> p0;
    BackStackState[] q0;
    String r0;
    int s0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<FragmentManagerState> {
        a() {
        }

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
    }

    public FragmentManagerState() {
        this.r0 = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.o0);
        parcel.writeStringList(this.p0);
        parcel.writeTypedArray(this.q0, i);
        parcel.writeString(this.r0);
        parcel.writeInt(this.s0);
    }

    public FragmentManagerState(Parcel parcel) {
        this.r0 = null;
        this.o0 = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.p0 = parcel.createStringArrayList();
        this.q0 = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.r0 = parcel.readString();
        this.s0 = parcel.readInt();
    }
}
