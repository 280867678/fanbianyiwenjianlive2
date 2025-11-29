package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.m;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new a();
    final ArrayList<String> A0;
    final ArrayList<String> B0;
    final boolean C0;
    final int[] o0;
    final ArrayList<String> p0;
    final int[] q0;
    final int[] r0;
    final int s0;
    final int t0;
    final String u0;
    final int v0;
    final int w0;
    final CharSequence x0;
    final int y0;
    final CharSequence z0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<BackStackState> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    }

    public BackStackState(androidx.fragment.app.a aVar) {
        int size = aVar.f1302a.size();
        this.o0 = new int[size * 5];
        if (aVar.h) {
            this.p0 = new ArrayList<>(size);
            this.q0 = new int[size];
            this.r0 = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                m.a aVar2 = aVar.f1302a.get(i2);
                int i3 = i + 1;
                this.o0[i] = aVar2.f1306a;
                ArrayList<String> arrayList = this.p0;
                Fragment fragment = aVar2.f1307b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.o0;
                int i4 = i3 + 1;
                iArr[i3] = aVar2.f1308c;
                int i5 = i4 + 1;
                iArr[i4] = aVar2.f1309d;
                int i6 = i5 + 1;
                iArr[i5] = aVar2.e;
                i = i6 + 1;
                iArr[i6] = aVar2.f;
                this.q0[i2] = aVar2.g.ordinal();
                this.r0[i2] = aVar2.h.ordinal();
            }
            this.s0 = aVar.f;
            this.t0 = aVar.g;
            this.u0 = aVar.j;
            this.v0 = aVar.M;
            this.w0 = aVar.k;
            this.x0 = aVar.l;
            this.y0 = aVar.m;
            this.z0 = aVar.n;
            this.A0 = aVar.o;
            this.B0 = aVar.p;
            this.C0 = aVar.q;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public androidx.fragment.app.a a(h hVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(hVar);
        int i = 0;
        int i2 = 0;
        while (i < this.o0.length) {
            m.a aVar2 = new m.a();
            int i3 = i + 1;
            aVar2.f1306a = this.o0[i];
            if (h.W0) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + this.o0[i3]);
            }
            String str = this.p0.get(i2);
            if (str != null) {
                aVar2.f1307b = hVar.v0.get(str);
            } else {
                aVar2.f1307b = null;
            }
            aVar2.g = Lifecycle.State.values()[this.q0[i2]];
            aVar2.h = Lifecycle.State.values()[this.r0[i2]];
            int[] iArr = this.o0;
            int i4 = i3 + 1;
            aVar2.f1308c = iArr[i3];
            int i5 = i4 + 1;
            aVar2.f1309d = iArr[i4];
            int i6 = i5 + 1;
            aVar2.e = iArr[i5];
            i = i6 + 1;
            aVar2.f = iArr[i6];
            aVar.f1303b = aVar2.f1308c;
            aVar.f1304c = aVar2.f1309d;
            aVar.f1305d = aVar2.e;
            aVar.e = aVar2.f;
            aVar.a(aVar2);
            i2++;
        }
        aVar.f = this.s0;
        aVar.g = this.t0;
        aVar.j = this.u0;
        aVar.M = this.v0;
        aVar.h = true;
        aVar.k = this.w0;
        aVar.l = this.x0;
        aVar.m = this.y0;
        aVar.n = this.z0;
        aVar.o = this.A0;
        aVar.p = this.B0;
        aVar.q = this.C0;
        aVar.e(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.o0);
        parcel.writeStringList(this.p0);
        parcel.writeIntArray(this.q0);
        parcel.writeIntArray(this.r0);
        parcel.writeInt(this.s0);
        parcel.writeInt(this.t0);
        parcel.writeString(this.u0);
        parcel.writeInt(this.v0);
        parcel.writeInt(this.w0);
        TextUtils.writeToParcel(this.x0, parcel, 0);
        parcel.writeInt(this.y0);
        TextUtils.writeToParcel(this.z0, parcel, 0);
        parcel.writeStringList(this.A0);
        parcel.writeStringList(this.B0);
        parcel.writeInt(this.C0 ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.o0 = parcel.createIntArray();
        this.p0 = parcel.createStringArrayList();
        this.q0 = parcel.createIntArray();
        this.r0 = parcel.createIntArray();
        this.s0 = parcel.readInt();
        this.t0 = parcel.readInt();
        this.u0 = parcel.readString();
        this.v0 = parcel.readInt();
        this.w0 = parcel.readInt();
        this.x0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.y0 = parcel.readInt();
        this.z0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.A0 = parcel.createStringArrayList();
        this.B0 = parcel.createStringArrayList();
        this.C0 = parcel.readInt() != 0;
    }
}
