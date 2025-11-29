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
    public static final Parcelable.Creator<FragmentState> CREATOR = new Parcelable.Creator<FragmentState>() { // from class: androidx.fragment.app.FragmentState.1
        /* renamed from: a */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        /* renamed from: a */
        public FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }
    };

    /* renamed from: a */
    final String f6428a;

    /* renamed from: b */
    final String f6429b;

    /* renamed from: c */
    final boolean f6430c;

    /* renamed from: d */
    final int f6431d;

    /* renamed from: e */
    final int f6432e;

    /* renamed from: f */
    final String f6433f;

    /* renamed from: g */
    final boolean f6434g;

    /* renamed from: h */
    final boolean f6435h;

    /* renamed from: i */
    final boolean f6436i;

    /* renamed from: j */
    final Bundle f6437j;

    /* renamed from: k */
    final boolean f6438k;

    /* renamed from: l */
    final int f6439l;

    /* renamed from: m */
    Bundle f6440m;

    /* renamed from: n */
    Fragment f6441n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentState(Fragment fragment) {
        this.f6428a = fragment.getClass().getName();
        this.f6429b = fragment.mWho;
        this.f6430c = fragment.mFromLayout;
        this.f6431d = fragment.mFragmentId;
        this.f6432e = fragment.mContainerId;
        this.f6433f = fragment.mTag;
        this.f6434g = fragment.mRetainInstance;
        this.f6435h = fragment.mRemoving;
        this.f6436i = fragment.mDetached;
        this.f6437j = fragment.mArguments;
        this.f6438k = fragment.mHidden;
        this.f6439l = fragment.mMaxState.ordinal();
    }

    FragmentState(Parcel parcel) {
        this.f6428a = parcel.readString();
        this.f6429b = parcel.readString();
        boolean z = true;
        this.f6430c = parcel.readInt() != 0;
        this.f6431d = parcel.readInt();
        this.f6432e = parcel.readInt();
        this.f6433f = parcel.readString();
        this.f6434g = parcel.readInt() != 0;
        this.f6435h = parcel.readInt() != 0;
        this.f6436i = parcel.readInt() != 0;
        this.f6437j = parcel.readBundle();
        this.f6438k = parcel.readInt() == 0 ? false : z;
        this.f6440m = parcel.readBundle();
        this.f6439l = parcel.readInt();
    }

    /* renamed from: a */
    public Fragment m37792a(@NonNull ClassLoader classLoader, @NonNull FragmentFactory eVar) {
        if (this.f6441n == null) {
            Bundle bundle = this.f6437j;
            if (bundle != null) {
                bundle.setClassLoader(classLoader);
            }
            this.f6441n = eVar.mo37556c(classLoader, this.f6428a);
            this.f6441n.setArguments(this.f6437j);
            Bundle bundle2 = this.f6440m;
            if (bundle2 != null) {
                bundle2.setClassLoader(classLoader);
                this.f6441n.mSavedFragmentState = this.f6440m;
            } else {
                this.f6441n.mSavedFragmentState = new Bundle();
            }
            Fragment fragment = this.f6441n;
            fragment.mWho = this.f6429b;
            fragment.mFromLayout = this.f6430c;
            fragment.mRestored = true;
            fragment.mFragmentId = this.f6431d;
            fragment.mContainerId = this.f6432e;
            fragment.mTag = this.f6433f;
            fragment.mRetainInstance = this.f6434g;
            fragment.mRemoving = this.f6435h;
            fragment.mDetached = this.f6436i;
            fragment.mHidden = this.f6438k;
            fragment.mMaxState = Lifecycle.State.values()[this.f6439l];
            if (FragmentManagerImpl.f6480c) {
                Log.v("FragmentManager", "Instantiated fragment " + this.f6441n);
            }
        }
        return this.f6441n;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f6428a);
        sb.append(" (");
        sb.append(this.f6429b);
        sb.append(")}:");
        if (this.f6430c) {
            sb.append(" fromLayout");
        }
        if (this.f6432e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6432e));
        }
        String str = this.f6433f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f6433f);
        }
        if (this.f6434g) {
            sb.append(" retainInstance");
        }
        if (this.f6435h) {
            sb.append(" removing");
        }
        if (this.f6436i) {
            sb.append(" detached");
        }
        if (this.f6438k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6428a);
        parcel.writeString(this.f6429b);
        parcel.writeInt(this.f6430c ? 1 : 0);
        parcel.writeInt(this.f6431d);
        parcel.writeInt(this.f6432e);
        parcel.writeString(this.f6433f);
        parcel.writeInt(this.f6434g ? 1 : 0);
        parcel.writeInt(this.f6435h ? 1 : 0);
        parcel.writeInt(this.f6436i ? 1 : 0);
        parcel.writeBundle(this.f6437j);
        parcel.writeInt(this.f6438k ? 1 : 0);
        parcel.writeBundle(this.f6440m);
        parcel.writeInt(this.f6439l);
    }
}
