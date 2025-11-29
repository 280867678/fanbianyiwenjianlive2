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
    final String f4981a;

    /* renamed from: b */
    final String f4982b;

    /* renamed from: c */
    final boolean f4983c;

    /* renamed from: d */
    final int f4984d;

    /* renamed from: e */
    final int f4985e;

    /* renamed from: f */
    final String f4986f;

    /* renamed from: g */
    final boolean f4987g;

    /* renamed from: h */
    final boolean f4988h;

    /* renamed from: i */
    final boolean f4989i;

    /* renamed from: j */
    final Bundle f4990j;

    /* renamed from: k */
    final boolean f4991k;

    /* renamed from: l */
    final int f4992l;

    /* renamed from: m */
    Bundle f4993m;

    /* renamed from: n */
    Fragment f4994n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentState(Fragment fragment) {
        this.f4981a = fragment.getClass().getName();
        this.f4982b = fragment.mWho;
        this.f4983c = fragment.mFromLayout;
        this.f4984d = fragment.mFragmentId;
        this.f4985e = fragment.mContainerId;
        this.f4986f = fragment.mTag;
        this.f4987g = fragment.mRetainInstance;
        this.f4988h = fragment.mRemoving;
        this.f4989i = fragment.mDetached;
        this.f4990j = fragment.mArguments;
        this.f4991k = fragment.mHidden;
        this.f4992l = fragment.mMaxState.ordinal();
    }

    FragmentState(Parcel parcel) {
        this.f4981a = parcel.readString();
        this.f4982b = parcel.readString();
        boolean z = true;
        this.f4983c = parcel.readInt() != 0;
        this.f4984d = parcel.readInt();
        this.f4985e = parcel.readInt();
        this.f4986f = parcel.readString();
        this.f4987g = parcel.readInt() != 0;
        this.f4988h = parcel.readInt() != 0;
        this.f4989i = parcel.readInt() != 0;
        this.f4990j = parcel.readBundle();
        this.f4991k = parcel.readInt() == 0 ? false : z;
        this.f4993m = parcel.readBundle();
        this.f4992l = parcel.readInt();
    }

    /* renamed from: a */
    public Fragment m34114a(@NonNull ClassLoader classLoader, @NonNull FragmentFactory eVar) {
        if (this.f4994n == null) {
            Bundle bundle = this.f4990j;
            if (bundle != null) {
                bundle.setClassLoader(classLoader);
            }
            this.f4994n = eVar.mo33878c(classLoader, this.f4981a);
            this.f4994n.setArguments(this.f4990j);
            Bundle bundle2 = this.f4993m;
            if (bundle2 != null) {
                bundle2.setClassLoader(classLoader);
                this.f4994n.mSavedFragmentState = this.f4993m;
            } else {
                this.f4994n.mSavedFragmentState = new Bundle();
            }
            Fragment fragment = this.f4994n;
            fragment.mWho = this.f4982b;
            fragment.mFromLayout = this.f4983c;
            fragment.mRestored = true;
            fragment.mFragmentId = this.f4984d;
            fragment.mContainerId = this.f4985e;
            fragment.mTag = this.f4986f;
            fragment.mRetainInstance = this.f4987g;
            fragment.mRemoving = this.f4988h;
            fragment.mDetached = this.f4989i;
            fragment.mHidden = this.f4991k;
            fragment.mMaxState = Lifecycle.State.values()[this.f4992l];
            if (FragmentManagerImpl.f5033c) {
                Log.v("FragmentManager", "Instantiated fragment " + this.f4994n);
            }
        }
        return this.f4994n;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f4981a);
        sb.append(" (");
        sb.append(this.f4982b);
        sb.append(")}:");
        if (this.f4983c) {
            sb.append(" fromLayout");
        }
        if (this.f4985e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f4985e));
        }
        String str = this.f4986f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f4986f);
        }
        if (this.f4987g) {
            sb.append(" retainInstance");
        }
        if (this.f4988h) {
            sb.append(" removing");
        }
        if (this.f4989i) {
            sb.append(" detached");
        }
        if (this.f4991k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4981a);
        parcel.writeString(this.f4982b);
        parcel.writeInt(this.f4983c ? 1 : 0);
        parcel.writeInt(this.f4984d);
        parcel.writeInt(this.f4985e);
        parcel.writeString(this.f4986f);
        parcel.writeInt(this.f4987g ? 1 : 0);
        parcel.writeInt(this.f4988h ? 1 : 0);
        parcel.writeInt(this.f4989i ? 1 : 0);
        parcel.writeBundle(this.f4990j);
        parcel.writeInt(this.f4991k ? 1 : 0);
        parcel.writeBundle(this.f4993m);
        parcel.writeInt(this.f4992l);
    }
}
