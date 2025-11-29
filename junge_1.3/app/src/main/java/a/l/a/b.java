package a.l.a;

import a.l.a.s;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final int[] f1000b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<String> f1001c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f1002d;

    /* renamed from: e  reason: collision with root package name */
    public final int[] f1003e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1004f;

    /* renamed from: g  reason: collision with root package name */
    public final int f1005g;
    public final String h;
    public final int i;
    public final int j;
    public final CharSequence k;
    public final int l;
    public final CharSequence m;
    public final ArrayList<String> n;
    public final ArrayList<String> o;
    public final boolean p;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    public b(a.l.a.a aVar) {
        int size = aVar.f1076a.size();
        this.f1000b = new int[size * 5];
        if (aVar.h) {
            this.f1001c = new ArrayList<>(size);
            this.f1002d = new int[size];
            this.f1003e = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                s.a aVar2 = aVar.f1076a.get(i2);
                int i3 = i + 1;
                this.f1000b[i] = aVar2.f1083a;
                ArrayList<String> arrayList = this.f1001c;
                Fragment fragment = aVar2.f1084b;
                arrayList.add(fragment != null ? fragment.f1757f : null);
                int[] iArr = this.f1000b;
                int i4 = i3 + 1;
                iArr[i3] = aVar2.f1085c;
                int i5 = i4 + 1;
                iArr[i4] = aVar2.f1086d;
                int i6 = i5 + 1;
                iArr[i5] = aVar2.f1087e;
                i = i6 + 1;
                iArr[i6] = aVar2.f1088f;
                this.f1002d[i2] = aVar2.f1089g.ordinal();
                this.f1003e[i2] = aVar2.h.ordinal();
            }
            this.f1004f = aVar.f1081f;
            this.f1005g = aVar.f1082g;
            this.h = aVar.j;
            this.i = aVar.t;
            this.j = aVar.k;
            this.k = aVar.l;
            this.l = aVar.m;
            this.m = aVar.n;
            this.n = aVar.o;
            this.o = aVar.p;
            this.p = aVar.q;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public b(Parcel parcel) {
        this.f1000b = parcel.createIntArray();
        this.f1001c = parcel.createStringArrayList();
        this.f1002d = parcel.createIntArray();
        this.f1003e = parcel.createIntArray();
        this.f1004f = parcel.readInt();
        this.f1005g = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.l = parcel.readInt();
        this.m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.n = parcel.createStringArrayList();
        this.o = parcel.createStringArrayList();
        this.p = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1000b);
        parcel.writeStringList(this.f1001c);
        parcel.writeIntArray(this.f1002d);
        parcel.writeIntArray(this.f1003e);
        parcel.writeInt(this.f1004f);
        parcel.writeInt(this.f1005g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeInt(this.l);
        TextUtils.writeToParcel(this.m, parcel, 0);
        parcel.writeStringList(this.n);
        parcel.writeStringList(this.o);
        parcel.writeInt(this.p ? 1 : 0);
    }
}
