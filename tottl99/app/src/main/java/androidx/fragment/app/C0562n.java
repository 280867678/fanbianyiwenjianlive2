package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* renamed from: androidx.fragment.app.n */
/* loaded from: classes.dex */
public final class C0562n implements Parcelable {
    public static final Parcelable.Creator<C0562n> CREATOR = new C0563a();

    /* renamed from: a */
    final String f3151a;

    /* renamed from: b */
    final String f3152b;

    /* renamed from: c */
    final boolean f3153c;

    /* renamed from: d */
    final int f3154d;

    /* renamed from: e */
    final int f3155e;

    /* renamed from: f */
    final String f3156f;

    /* renamed from: g */
    final boolean f3157g;

    /* renamed from: h */
    final boolean f3158h;

    /* renamed from: i */
    final boolean f3159i;

    /* renamed from: j */
    final Bundle f3160j;

    /* renamed from: k */
    final boolean f3161k;

    /* renamed from: l */
    final int f3162l;

    /* renamed from: m */
    Bundle f3163m;

    /* renamed from: androidx.fragment.app.n$a */
    /* loaded from: classes.dex */
    static class C0563a implements Parcelable.Creator<C0562n> {
        C0563a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0562n createFromParcel(Parcel parcel) {
            return new C0562n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0562n[] newArray(int i) {
            return new C0562n[i];
        }
    }

    C0562n(Parcel parcel) {
        this.f3151a = parcel.readString();
        this.f3152b = parcel.readString();
        boolean z = true;
        this.f3153c = parcel.readInt() != 0;
        this.f3154d = parcel.readInt();
        this.f3155e = parcel.readInt();
        this.f3156f = parcel.readString();
        this.f3157g = parcel.readInt() != 0;
        this.f3158h = parcel.readInt() != 0;
        this.f3159i = parcel.readInt() != 0;
        this.f3160j = parcel.readBundle();
        this.f3161k = parcel.readInt() == 0 ? false : z;
        this.f3163m = parcel.readBundle();
        this.f3162l = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0562n(Fragment fragment) {
        this.f3151a = fragment.getClass().getName();
        this.f3152b = fragment.mWho;
        this.f3153c = fragment.mFromLayout;
        this.f3154d = fragment.mFragmentId;
        this.f3155e = fragment.mContainerId;
        this.f3156f = fragment.mTag;
        this.f3157g = fragment.mRetainInstance;
        this.f3158h = fragment.mRemoving;
        this.f3159i = fragment.mDetached;
        this.f3160j = fragment.mArguments;
        this.f3161k = fragment.mHidden;
        this.f3162l = fragment.mMaxState.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3151a);
        sb.append(" (");
        sb.append(this.f3152b);
        sb.append(")}:");
        if (this.f3153c) {
            sb.append(" fromLayout");
        }
        if (this.f3155e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3155e));
        }
        String str = this.f3156f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f3156f);
        }
        if (this.f3157g) {
            sb.append(" retainInstance");
        }
        if (this.f3158h) {
            sb.append(" removing");
        }
        if (this.f3159i) {
            sb.append(" detached");
        }
        if (this.f3161k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3151a);
        parcel.writeString(this.f3152b);
        parcel.writeInt(this.f3153c ? 1 : 0);
        parcel.writeInt(this.f3154d);
        parcel.writeInt(this.f3155e);
        parcel.writeString(this.f3156f);
        parcel.writeInt(this.f3157g ? 1 : 0);
        parcel.writeInt(this.f3158h ? 1 : 0);
        parcel.writeInt(this.f3159i ? 1 : 0);
        parcel.writeBundle(this.f3160j);
        parcel.writeInt(this.f3161k ? 1 : 0);
        parcel.writeBundle(this.f3163m);
        parcel.writeInt(this.f3162l);
    }
}
