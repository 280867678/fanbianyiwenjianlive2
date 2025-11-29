package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: androidx.fragment.app.BackStackState.1
        /* renamed from: a */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        /* renamed from: a */
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    };

    /* renamed from: a */
    final int[] f6383a;

    /* renamed from: b */
    final ArrayList<String> f6384b;

    /* renamed from: c */
    final int[] f6385c;

    /* renamed from: d */
    final int[] f6386d;

    /* renamed from: e */
    final int f6387e;

    /* renamed from: f */
    final int f6388f;

    /* renamed from: g */
    final String f6389g;

    /* renamed from: h */
    final int f6390h;

    /* renamed from: i */
    final int f6391i;

    /* renamed from: j */
    final CharSequence f6392j;

    /* renamed from: k */
    final int f6393k;

    /* renamed from: l */
    final CharSequence f6394l;

    /* renamed from: m */
    final ArrayList<String> f6395m;

    /* renamed from: n */
    final ArrayList<String> f6396n;

    /* renamed from: o */
    final boolean f6397o;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BackStackState(BackStackRecord aVar) {
        int size = aVar.f6605p.size();
        this.f6383a = new int[size * 5];
        if (aVar.f6612w) {
            this.f6384b = new ArrayList<>(size);
            this.f6385c = new int[size];
            this.f6386d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C0729a aVar2 = aVar.f6605p.get(i2);
                int i3 = i + 1;
                this.f6383a[i] = aVar2.f6616a;
                this.f6384b.add(aVar2.f6617b != null ? aVar2.f6617b.mWho : null);
                int i4 = i3 + 1;
                this.f6383a[i3] = aVar2.f6618c;
                int i5 = i4 + 1;
                this.f6383a[i4] = aVar2.f6619d;
                int i6 = i5 + 1;
                this.f6383a[i5] = aVar2.f6620e;
                i = i6 + 1;
                this.f6383a[i6] = aVar2.f6621f;
                this.f6385c[i2] = aVar2.f6622g.ordinal();
                this.f6386d[i2] = aVar2.f6623h.ordinal();
            }
            this.f6387e = aVar.f6610u;
            this.f6388f = aVar.f6611v;
            this.f6389g = aVar.f6614y;
            this.f6390h = aVar.f6459d;
            this.f6391i = aVar.f6615z;
            this.f6392j = aVar.f6598A;
            this.f6393k = aVar.f6599B;
            this.f6394l = aVar.f6600C;
            this.f6395m = aVar.f6601D;
            this.f6396n = aVar.f6602E;
            this.f6397o = aVar.f6603F;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public BackStackState(Parcel parcel) {
        this.f6383a = parcel.createIntArray();
        this.f6384b = parcel.createStringArrayList();
        this.f6385c = parcel.createIntArray();
        this.f6386d = parcel.createIntArray();
        this.f6387e = parcel.readInt();
        this.f6388f = parcel.readInt();
        this.f6389g = parcel.readString();
        this.f6390h = parcel.readInt();
        this.f6391i = parcel.readInt();
        this.f6392j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f6393k = parcel.readInt();
        this.f6394l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f6395m = parcel.createStringArrayList();
        this.f6396n = parcel.createStringArrayList();
        this.f6397o = parcel.readInt() != 0;
    }

    /* renamed from: a */
    public BackStackRecord m37801a(FragmentManagerImpl hVar) {
        BackStackRecord aVar = new BackStackRecord(hVar);
        int i = 0;
        int i2 = 0;
        while (i < this.f6383a.length) {
            FragmentTransaction.C0729a aVar2 = new FragmentTransaction.C0729a();
            int i3 = i + 1;
            aVar2.f6616a = this.f6383a[i];
            if (FragmentManagerImpl.f6480c) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + this.f6383a[i3]);
            }
            String str = this.f6384b.get(i2);
            if (str != null) {
                aVar2.f6617b = hVar.f6503m.get(str);
            } else {
                aVar2.f6617b = null;
            }
            aVar2.f6622g = Lifecycle.State.values()[this.f6385c[i2]];
            aVar2.f6623h = Lifecycle.State.values()[this.f6386d[i2]];
            int[] iArr = this.f6383a;
            int i4 = i3 + 1;
            aVar2.f6618c = iArr[i3];
            int i5 = i4 + 1;
            aVar2.f6619d = iArr[i4];
            int i6 = i5 + 1;
            aVar2.f6620e = iArr[i5];
            i = i6 + 1;
            aVar2.f6621f = iArr[i6];
            aVar.f6606q = aVar2.f6618c;
            aVar.f6607r = aVar2.f6619d;
            aVar.f6608s = aVar2.f6620e;
            aVar.f6609t = aVar2.f6621f;
            aVar.m37522a(aVar2);
            i2++;
        }
        aVar.f6610u = this.f6387e;
        aVar.f6611v = this.f6388f;
        aVar.f6614y = this.f6389g;
        aVar.f6459d = this.f6390h;
        aVar.f6612w = true;
        aVar.f6615z = this.f6391i;
        aVar.f6598A = this.f6392j;
        aVar.f6599B = this.f6393k;
        aVar.f6600C = this.f6394l;
        aVar.f6601D = this.f6395m;
        aVar.f6602E = this.f6396n;
        aVar.f6603F = this.f6397o;
        aVar.m37779a(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f6383a);
        parcel.writeStringList(this.f6384b);
        parcel.writeIntArray(this.f6385c);
        parcel.writeIntArray(this.f6386d);
        parcel.writeInt(this.f6387e);
        parcel.writeInt(this.f6388f);
        parcel.writeString(this.f6389g);
        parcel.writeInt(this.f6390h);
        parcel.writeInt(this.f6391i);
        TextUtils.writeToParcel(this.f6392j, parcel, 0);
        parcel.writeInt(this.f6393k);
        TextUtils.writeToParcel(this.f6394l, parcel, 0);
        parcel.writeStringList(this.f6395m);
        parcel.writeStringList(this.f6396n);
        parcel.writeInt(this.f6397o ? 1 : 0);
    }
}
