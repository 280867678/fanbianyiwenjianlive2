package android.support.p025v4.app;

import android.arch.lifecycle.ViewModelStore;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.app.o */
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new Parcelable.Creator<FragmentState>() { // from class: android.support.v4.app.o.1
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
    final String f1748a;

    /* renamed from: b */
    final int f1749b;

    /* renamed from: c */
    final boolean f1750c;

    /* renamed from: d */
    final int f1751d;

    /* renamed from: e */
    final int f1752e;

    /* renamed from: f */
    final String f1753f;

    /* renamed from: g */
    final boolean f1754g;

    /* renamed from: h */
    final boolean f1755h;

    /* renamed from: i */
    final Bundle f1756i;

    /* renamed from: j */
    final boolean f1757j;

    /* renamed from: k */
    Bundle f1758k;

    /* renamed from: l */
    Fragment f1759l;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentState(Fragment fVar) {
        this.f1748a = fVar.getClass().getName();
        this.f1749b = fVar.mIndex;
        this.f1750c = fVar.mFromLayout;
        this.f1751d = fVar.mFragmentId;
        this.f1752e = fVar.mContainerId;
        this.f1753f = fVar.mTag;
        this.f1754g = fVar.mRetainInstance;
        this.f1755h = fVar.mDetached;
        this.f1756i = fVar.mArguments;
        this.f1757j = fVar.mHidden;
    }

    FragmentState(Parcel parcel) {
        this.f1748a = parcel.readString();
        this.f1749b = parcel.readInt();
        boolean z = true;
        this.f1750c = parcel.readInt() != 0;
        this.f1751d = parcel.readInt();
        this.f1752e = parcel.readInt();
        this.f1753f = parcel.readString();
        this.f1754g = parcel.readInt() != 0;
        this.f1755h = parcel.readInt() != 0;
        this.f1756i = parcel.readBundle();
        this.f1757j = parcel.readInt() == 0 ? false : z;
        this.f1758k = parcel.readBundle();
    }

    /* renamed from: a */
    public Fragment m24608a(FragmentHostCallback iVar, FragmentContainer gVar, Fragment fVar, FragmentManagerNonConfig lVar, ViewModelStore oVar) {
        if (this.f1759l == null) {
            Context i = iVar.m24751i();
            Bundle bundle = this.f1756i;
            if (bundle != null) {
                bundle.setClassLoader(i.getClassLoader());
            }
            if (gVar != null) {
                this.f1759l = gVar.mo24793a(i, this.f1748a, this.f1756i);
            } else {
                this.f1759l = Fragment.instantiate(i, this.f1748a, this.f1756i);
            }
            Bundle bundle2 = this.f1758k;
            if (bundle2 != null) {
                bundle2.setClassLoader(i.getClassLoader());
                this.f1759l.mSavedFragmentState = this.f1758k;
            }
            this.f1759l.setIndex(this.f1749b, fVar);
            Fragment fVar2 = this.f1759l;
            fVar2.mFromLayout = this.f1750c;
            fVar2.mRestored = true;
            fVar2.mFragmentId = this.f1751d;
            fVar2.mContainerId = this.f1752e;
            fVar2.mTag = this.f1753f;
            fVar2.mRetainInstance = this.f1754g;
            fVar2.mDetached = this.f1755h;
            fVar2.mHidden = this.f1757j;
            fVar2.mFragmentManager = iVar.f1666b;
            if (LayoutInflater$Factory2C0264k.f1674a) {
                Log.v("FragmentManager", "Instantiated fragment " + this.f1759l);
            }
        }
        Fragment fVar3 = this.f1759l;
        fVar3.mChildNonConfig = lVar;
        fVar3.mViewModelStore = oVar;
        return fVar3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1748a);
        parcel.writeInt(this.f1749b);
        parcel.writeInt(this.f1750c ? 1 : 0);
        parcel.writeInt(this.f1751d);
        parcel.writeInt(this.f1752e);
        parcel.writeString(this.f1753f);
        parcel.writeInt(this.f1754g ? 1 : 0);
        parcel.writeInt(this.f1755h ? 1 : 0);
        parcel.writeBundle(this.f1756i);
        parcel.writeInt(this.f1757j ? 1 : 0);
        parcel.writeBundle(this.f1758k);
    }
}
