package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractC0568r;
import androidx.lifecycle.AbstractC0605e;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: androidx.fragment.app.b */
/* loaded from: classes.dex */
public final class C0530b implements Parcelable {
    public static final Parcelable.Creator<C0530b> CREATOR = new C0531a();

    /* renamed from: a */
    final int[] f3048a;

    /* renamed from: b */
    final ArrayList<String> f3049b;

    /* renamed from: c */
    final int[] f3050c;

    /* renamed from: d */
    final int[] f3051d;

    /* renamed from: e */
    final int f3052e;

    /* renamed from: f */
    final String f3053f;

    /* renamed from: g */
    final int f3054g;

    /* renamed from: h */
    final int f3055h;

    /* renamed from: i */
    final CharSequence f3056i;

    /* renamed from: j */
    final int f3057j;

    /* renamed from: k */
    final CharSequence f3058k;

    /* renamed from: l */
    final ArrayList<String> f3059l;

    /* renamed from: m */
    final ArrayList<String> f3060m;

    /* renamed from: n */
    final boolean f3061n;

    /* renamed from: androidx.fragment.app.b$a */
    /* loaded from: classes.dex */
    static class C0531a implements Parcelable.Creator<C0530b> {
        C0531a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0530b createFromParcel(Parcel parcel) {
            return new C0530b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0530b[] newArray(int i) {
            return new C0530b[i];
        }
    }

    public C0530b(Parcel parcel) {
        this.f3048a = parcel.createIntArray();
        this.f3049b = parcel.createStringArrayList();
        this.f3050c = parcel.createIntArray();
        this.f3051d = parcel.createIntArray();
        this.f3052e = parcel.readInt();
        this.f3053f = parcel.readString();
        this.f3054g = parcel.readInt();
        this.f3055h = parcel.readInt();
        this.f3056i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3057j = parcel.readInt();
        this.f3058k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3059l = parcel.createStringArrayList();
        this.f3060m = parcel.createStringArrayList();
        this.f3061n = parcel.readInt() != 0;
    }

    public C0530b(C0529a c0529a) {
        int size = c0529a.f3179c.size();
        this.f3048a = new int[size * 5];
        if (c0529a.f3185i) {
            this.f3049b = new ArrayList<>(size);
            this.f3050c = new int[size];
            this.f3051d = new int[size];
            int i = 0;
            int i2 = 0;
            while (i < size) {
                AbstractC0568r.C0569a c0569a = c0529a.f3179c.get(i);
                int i3 = i2 + 1;
                this.f3048a[i2] = c0569a.f3196a;
                ArrayList<String> arrayList = this.f3049b;
                Fragment fragment = c0569a.f3197b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f3048a;
                int i4 = i3 + 1;
                iArr[i3] = c0569a.f3198c;
                int i5 = i4 + 1;
                iArr[i4] = c0569a.f3199d;
                int i6 = i5 + 1;
                iArr[i5] = c0569a.f3200e;
                iArr[i6] = c0569a.f3201f;
                this.f3050c[i] = c0569a.f3202g.ordinal();
                this.f3051d[i] = c0569a.f3203h.ordinal();
                i++;
                i2 = i6 + 1;
            }
            this.f3052e = c0529a.f3184h;
            this.f3053f = c0529a.f3187k;
            this.f3054g = c0529a.f3047v;
            this.f3055h = c0529a.f3188l;
            this.f3056i = c0529a.f3189m;
            this.f3057j = c0529a.f3190n;
            this.f3058k = c0529a.f3191o;
            this.f3059l = c0529a.f3192p;
            this.f3060m = c0529a.f3193q;
            this.f3061n = c0529a.f3194r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    public C0529a mo3250l(AbstractC0546j abstractC0546j) {
        C0529a c0529a = new C0529a(abstractC0546j);
        int i = 0;
        int i2 = 0;
        while (i < this.f3048a.length) {
            AbstractC0568r.C0569a c0569a = new AbstractC0568r.C0569a();
            int i3 = i + 1;
            c0569a.f3196a = this.f3048a[i];
            if (AbstractC0546j.m2962r0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0529a + " op #" + i2 + " base fragment #" + this.f3048a[i3]);
            }
            String str = this.f3049b.get(i2);
            c0569a.f3197b = str != null ? abstractC0546j.mo3341W(str) : null;
            c0569a.f3202g = AbstractC0605e.EnumC0607b.values()[this.f3050c[i2]];
            c0569a.f3203h = AbstractC0605e.EnumC0607b.values()[this.f3051d[i2]];
            int[] iArr = this.f3048a;
            int i4 = i3 + 1;
            int i5 = iArr[i3];
            c0569a.f3198c = i5;
            int i6 = i4 + 1;
            int i7 = iArr[i4];
            c0569a.f3199d = i7;
            int i8 = i6 + 1;
            int i9 = iArr[i6];
            c0569a.f3200e = i9;
            int i10 = iArr[i8];
            c0569a.f3201f = i10;
            c0529a.f3180d = i5;
            c0529a.f3181e = i7;
            c0529a.f3182f = i9;
            c0529a.f3183g = i10;
            c0529a.mo3473f(c0569a);
            i2++;
            i = i8 + 1;
        }
        c0529a.f3184h = this.f3052e;
        c0529a.f3187k = this.f3053f;
        c0529a.f3047v = this.f3054g;
        c0529a.f3185i = true;
        c0529a.f3188l = this.f3055h;
        c0529a.f3189m = this.f3056i;
        c0529a.f3190n = this.f3057j;
        c0529a.f3191o = this.f3058k;
        c0529a.f3192p = this.f3059l;
        c0529a.f3193q = this.f3060m;
        c0529a.f3194r = this.f3061n;
        c0529a.mo3244v(1);
        return c0529a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f3048a);
        parcel.writeStringList(this.f3049b);
        parcel.writeIntArray(this.f3050c);
        parcel.writeIntArray(this.f3051d);
        parcel.writeInt(this.f3052e);
        parcel.writeString(this.f3053f);
        parcel.writeInt(this.f3054g);
        parcel.writeInt(this.f3055h);
        TextUtils.writeToParcel(this.f3056i, parcel, 0);
        parcel.writeInt(this.f3057j);
        TextUtils.writeToParcel(this.f3058k, parcel, 0);
        parcel.writeStringList(this.f3059l);
        parcel.writeStringList(this.f3060m);
        parcel.writeInt(this.f3061n ? 1 : 0);
    }
}
