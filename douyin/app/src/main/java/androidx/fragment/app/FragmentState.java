package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();
    Bundle A0;
    Fragment B0;
    final String o0;
    final String p0;
    final boolean q0;
    final int r0;
    final int s0;
    final String t0;
    final boolean u0;
    final boolean v0;
    final boolean w0;
    final Bundle x0;
    final boolean y0;
    final int z0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<FragmentState> {
        a() {
        }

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
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentState(Fragment fragment) {
        this.o0 = fragment.getClass().getName();
        this.p0 = fragment.mWho;
        this.q0 = fragment.mFromLayout;
        this.r0 = fragment.mFragmentId;
        this.s0 = fragment.mContainerId;
        this.t0 = fragment.mTag;
        this.u0 = fragment.mRetainInstance;
        this.v0 = fragment.mRemoving;
        this.w0 = fragment.mDetached;
        this.x0 = fragment.mArguments;
        this.y0 = fragment.mHidden;
        this.z0 = fragment.mMaxState.ordinal();
    }

    public Fragment a(@NonNull ClassLoader classLoader, @NonNull e eVar) {
        if (this.B0 == null) {
            Bundle bundle = this.x0;
            if (bundle != null) {
                bundle.setClassLoader(classLoader);
            }
            this.B0 = eVar.a(classLoader, this.o0);
            this.B0.setArguments(this.x0);
            Bundle bundle2 = this.A0;
            if (bundle2 != null) {
                bundle2.setClassLoader(classLoader);
                this.B0.mSavedFragmentState = this.A0;
            } else {
                this.B0.mSavedFragmentState = new Bundle();
            }
            Fragment fragment = this.B0;
            fragment.mWho = this.p0;
            fragment.mFromLayout = this.q0;
            fragment.mRestored = true;
            fragment.mFragmentId = this.r0;
            fragment.mContainerId = this.s0;
            fragment.mTag = this.t0;
            fragment.mRetainInstance = this.u0;
            fragment.mRemoving = this.v0;
            fragment.mDetached = this.w0;
            fragment.mHidden = this.y0;
            fragment.mMaxState = Lifecycle.State.values()[this.z0];
            if (h.W0) {
                Log.v("FragmentManager", "Instantiated fragment " + this.B0);
            }
        }
        return this.B0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.o0);
        sb.append(" (");
        sb.append(this.p0);
        sb.append(")}:");
        if (this.q0) {
            sb.append(" fromLayout");
        }
        if (this.s0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.s0));
        }
        String str = this.t0;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.t0);
        }
        if (this.u0) {
            sb.append(" retainInstance");
        }
        if (this.v0) {
            sb.append(" removing");
        }
        if (this.w0) {
            sb.append(" detached");
        }
        if (this.y0) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0);
        parcel.writeString(this.p0);
        parcel.writeInt(this.q0 ? 1 : 0);
        parcel.writeInt(this.r0);
        parcel.writeInt(this.s0);
        parcel.writeString(this.t0);
        parcel.writeInt(this.u0 ? 1 : 0);
        parcel.writeInt(this.v0 ? 1 : 0);
        parcel.writeInt(this.w0 ? 1 : 0);
        parcel.writeBundle(this.x0);
        parcel.writeInt(this.y0 ? 1 : 0);
        parcel.writeBundle(this.A0);
        parcel.writeInt(this.z0);
    }

    FragmentState(Parcel parcel) {
        this.o0 = parcel.readString();
        this.p0 = parcel.readString();
        boolean z = true;
        this.q0 = parcel.readInt() != 0;
        this.r0 = parcel.readInt();
        this.s0 = parcel.readInt();
        this.t0 = parcel.readString();
        this.u0 = parcel.readInt() != 0;
        this.v0 = parcel.readInt() != 0;
        this.w0 = parcel.readInt() != 0;
        this.x0 = parcel.readBundle();
        this.y0 = parcel.readInt() == 0 ? false : z;
        this.A0 = parcel.readBundle();
        this.z0 = parcel.readInt();
    }
}
