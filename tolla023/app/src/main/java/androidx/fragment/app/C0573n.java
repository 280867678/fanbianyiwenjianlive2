package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* renamed from: androidx.fragment.app.n */
/* loaded from: classes.dex */
public final class C0573n implements Parcelable {
    public static final Parcelable.Creator<C0573n> CREATOR = new C0574a();

    /* renamed from: a */
    final String f3152a;

    /* renamed from: b */
    final String f3153b;

    /* renamed from: c */
    final boolean f3154c;

    /* renamed from: d */
    final int f3155d;

    /* renamed from: e */
    final int f3156e;

    /* renamed from: f */
    final String f3157f;

    /* renamed from: g */
    final boolean f3158g;

    /* renamed from: h */
    final boolean f3159h;

    /* renamed from: i */
    final boolean f3160i;

    /* renamed from: j */
    final Bundle f3161j;

    /* renamed from: k */
    final boolean f3162k;

    /* renamed from: l */
    final int f3163l;

    /* renamed from: m */
    Bundle f3164m;

    /* renamed from: androidx.fragment.app.n$a */
    /* loaded from: classes.dex */
    static class C0574a implements Parcelable.Creator<C0573n> {
        C0574a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0573n createFromParcel(Parcel parcel) {
            return new C0573n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0573n[] newArray(int i) {
            return new C0573n[i];
        }
    }

    C0573n(Parcel parcel) {
        this.f3152a = parcel.readString();
        this.f3153b = parcel.readString();
        boolean z = true;
        this.f3154c = parcel.readInt() != 0;
        this.f3155d = parcel.readInt();
        this.f3156e = parcel.readInt();
        this.f3157f = parcel.readString();
        this.f3158g = parcel.readInt() != 0;
        this.f3159h = parcel.readInt() != 0;
        this.f3160i = parcel.readInt() != 0;
        this.f3161j = parcel.readBundle();
        this.f3162k = parcel.readInt() == 0 ? false : z;
        this.f3164m = parcel.readBundle();
        this.f3163l = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0573n(Fragment fragment) {
        this.f3152a = fragment.getClass().getName();
        this.f3153b = fragment.mWho;
        this.f3154c = fragment.mFromLayout;
        this.f3155d = fragment.mFragmentId;
        this.f3156e = fragment.mContainerId;
        this.f3157f = fragment.mTag;
        this.f3158g = fragment.mRetainInstance;
        this.f3159h = fragment.mRemoving;
        this.f3160i = fragment.mDetached;
        this.f3161j = fragment.mArguments;
        this.f3162k = fragment.mHidden;
        this.f3163l = fragment.mMaxState.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3152a);
        sb.append(" (");
        sb.append(this.f3153b);
        sb.append(")}:");
        if (this.f3154c) {
            sb.append(" fromLayout");
        }
        if (this.f3156e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3156e));
        }
        String str = this.f3157f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f3157f);
        }
        if (this.f3158g) {
            sb.append(" retainInstance");
        }
        if (this.f3159h) {
            sb.append(" removing");
        }
        if (this.f3160i) {
            sb.append(" detached");
        }
        if (this.f3162k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3152a);
        parcel.writeString(this.f3153b);
        parcel.writeInt(this.f3154c ? 1 : 0);
        parcel.writeInt(this.f3155d);
        parcel.writeInt(this.f3156e);
        parcel.writeString(this.f3157f);
        parcel.writeInt(this.f3158g ? 1 : 0);
        parcel.writeInt(this.f3159h ? 1 : 0);
        parcel.writeInt(this.f3160i ? 1 : 0);
        parcel.writeBundle(this.f3161j);
        parcel.writeInt(this.f3162k ? 1 : 0);
        parcel.writeBundle(this.f3164m);
        parcel.writeInt(this.f3163l);
    }
}
