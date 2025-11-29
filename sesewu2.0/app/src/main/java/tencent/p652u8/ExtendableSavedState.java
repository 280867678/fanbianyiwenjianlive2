package tencent.p652u8;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p613t0.AbsSavedState;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.u8.a */
/* loaded from: classes.dex */
public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator<ExtendableSavedState> CREATOR = new C5583a();

    /* renamed from: c */
    public final SimpleArrayMap<String, Bundle> f21265c;

    /* compiled from: ExtendableSavedState.java */
    /* renamed from: tencent.u8.a$a */
    /* loaded from: classes.dex */
    public static class C5583a implements Parcelable.ClassLoaderCreator<ExtendableSavedState> {
        @Override // android.os.Parcelable.ClassLoaderCreator
        public ExtendableSavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new ExtendableSavedState(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new ExtendableSavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new ExtendableSavedState(parcel, null, null);
        }
    }

    public ExtendableSavedState(Parcelable parcelable) {
        super(parcelable);
        this.f21265c = new SimpleArrayMap<>();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ExtendableSavedState{");
        T.append(Integer.toHexString(System.identityHashCode(this)));
        T.append(" states=");
        T.append(this.f21265c);
        T.append("}");
        return T.toString();
    }

    @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f20428a, i);
        int i2 = this.f21265c.f20933c;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = this.f21265c.m3230h(i3);
            bundleArr[i3] = this.f21265c.m3226l(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public ExtendableSavedState(Parcel parcel, ClassLoader classLoader, C5583a aVar) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f21265c = new SimpleArrayMap<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f21265c.put(strArr[i], bundleArr[i]);
        }
    }
}
