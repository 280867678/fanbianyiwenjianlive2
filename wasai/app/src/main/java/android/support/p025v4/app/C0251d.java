package android.support.p025v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.app.BackStackRecord;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BackStackRecord.java */
/* renamed from: android.support.v4.app.d */
/* loaded from: classes.dex */
public final class C0251d implements Parcelable {
    public static final Parcelable.Creator<C0251d> CREATOR = new Parcelable.Creator<C0251d>() { // from class: android.support.v4.app.d.1
        /* renamed from: a */
        public C0251d createFromParcel(Parcel parcel) {
            return new C0251d(parcel);
        }

        /* renamed from: a */
        public C0251d[] newArray(int i) {
            return new C0251d[i];
        }
    };

    /* renamed from: a */
    final int[] f1625a;

    /* renamed from: b */
    final int f1626b;

    /* renamed from: c */
    final int f1627c;

    /* renamed from: d */
    final String f1628d;

    /* renamed from: e */
    final int f1629e;

    /* renamed from: f */
    final int f1630f;

    /* renamed from: g */
    final CharSequence f1631g;

    /* renamed from: h */
    final int f1632h;

    /* renamed from: i */
    final CharSequence f1633i;

    /* renamed from: j */
    final ArrayList<String> f1634j;

    /* renamed from: k */
    final ArrayList<String> f1635k;

    /* renamed from: l */
    final boolean f1636l;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C0251d(BackStackRecord cVar) {
        int size = cVar.f1599b.size();
        this.f1625a = new int[size * 6];
        if (cVar.f1606i) {
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                BackStackRecord.C0250a aVar = cVar.f1599b.get(i2);
                int i3 = i + 1;
                this.f1625a[i] = aVar.f1619a;
                int i4 = i3 + 1;
                this.f1625a[i3] = aVar.f1620b != null ? aVar.f1620b.mIndex : -1;
                int i5 = i4 + 1;
                this.f1625a[i4] = aVar.f1621c;
                int i6 = i5 + 1;
                this.f1625a[i5] = aVar.f1622d;
                int i7 = i6 + 1;
                this.f1625a[i6] = aVar.f1623e;
                i = i7 + 1;
                this.f1625a[i7] = aVar.f1624f;
            }
            this.f1626b = cVar.f1604g;
            this.f1627c = cVar.f1605h;
            this.f1628d = cVar.f1608k;
            this.f1629e = cVar.f1610m;
            this.f1630f = cVar.f1611n;
            this.f1631g = cVar.f1612o;
            this.f1632h = cVar.f1613p;
            this.f1633i = cVar.f1614q;
            this.f1634j = cVar.f1615r;
            this.f1635k = cVar.f1616s;
            this.f1636l = cVar.f1617t;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public C0251d(Parcel parcel) {
        this.f1625a = parcel.createIntArray();
        this.f1626b = parcel.readInt();
        this.f1627c = parcel.readInt();
        this.f1628d = parcel.readString();
        this.f1629e = parcel.readInt();
        this.f1630f = parcel.readInt();
        this.f1631g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1632h = parcel.readInt();
        this.f1633i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1634j = parcel.createStringArrayList();
        this.f1635k = parcel.createStringArrayList();
        this.f1636l = parcel.readInt() != 0;
    }

    /* renamed from: a */
    public BackStackRecord m24803a(LayoutInflater$Factory2C0264k kVar) {
        BackStackRecord cVar = new BackStackRecord(kVar);
        int i = 0;
        int i2 = 0;
        while (i < this.f1625a.length) {
            BackStackRecord.C0250a aVar = new BackStackRecord.C0250a();
            int i3 = i + 1;
            aVar.f1619a = this.f1625a[i];
            if (LayoutInflater$Factory2C0264k.f1674a) {
                Log.v("FragmentManager", "Instantiate " + cVar + " op #" + i2 + " base fragment #" + this.f1625a[i3]);
            }
            int i4 = i3 + 1;
            int i5 = this.f1625a[i3];
            if (i5 >= 0) {
                aVar.f1620b = kVar.f1686f.get(i5);
            } else {
                aVar.f1620b = null;
            }
            int[] iArr = this.f1625a;
            int i6 = i4 + 1;
            aVar.f1621c = iArr[i4];
            int i7 = i6 + 1;
            aVar.f1622d = iArr[i6];
            int i8 = i7 + 1;
            aVar.f1623e = iArr[i7];
            i = i8 + 1;
            aVar.f1624f = iArr[i8];
            cVar.f1600c = aVar.f1621c;
            cVar.f1601d = aVar.f1622d;
            cVar.f1602e = aVar.f1623e;
            cVar.f1603f = aVar.f1624f;
            cVar.m24818a(aVar);
            i2++;
        }
        cVar.f1604g = this.f1626b;
        cVar.f1605h = this.f1627c;
        cVar.f1608k = this.f1628d;
        cVar.f1610m = this.f1629e;
        cVar.f1606i = true;
        cVar.f1611n = this.f1630f;
        cVar.f1612o = this.f1631g;
        cVar.f1613p = this.f1632h;
        cVar.f1614q = this.f1633i;
        cVar.f1615r = this.f1634j;
        cVar.f1616s = this.f1635k;
        cVar.f1617t = this.f1636l;
        cVar.m24820a(1);
        return cVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1625a);
        parcel.writeInt(this.f1626b);
        parcel.writeInt(this.f1627c);
        parcel.writeString(this.f1628d);
        parcel.writeInt(this.f1629e);
        parcel.writeInt(this.f1630f);
        TextUtils.writeToParcel(this.f1631g, parcel, 0);
        parcel.writeInt(this.f1632h);
        TextUtils.writeToParcel(this.f1633i, parcel, 0);
        parcel.writeStringList(this.f1634j);
        parcel.writeStringList(this.f1635k);
        parcel.writeInt(this.f1636l ? 1 : 0);
    }
}
