package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractC0579r;
import androidx.lifecycle.AbstractC0618e;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: androidx.fragment.app.b */
/* loaded from: classes.dex */
public final class C0541b implements Parcelable {
    public static final Parcelable.Creator<C0541b> CREATOR = new C0542a();

    /* renamed from: a */
    final int[] f3049a;

    /* renamed from: b */
    final ArrayList<String> f3050b;

    /* renamed from: c */
    final int[] f3051c;

    /* renamed from: d */
    final int[] f3052d;

    /* renamed from: e */
    final int f3053e;

    /* renamed from: f */
    final String f3054f;

    /* renamed from: g */
    final int f3055g;

    /* renamed from: h */
    final int f3056h;

    /* renamed from: i */
    final CharSequence f3057i;

    /* renamed from: j */
    final int f3058j;

    /* renamed from: k */
    final CharSequence f3059k;

    /* renamed from: l */
    final ArrayList<String> f3060l;

    /* renamed from: m */
    final ArrayList<String> f3061m;

    /* renamed from: n */
    final boolean f3062n;

    /* renamed from: androidx.fragment.app.b$a */
    /* loaded from: classes.dex */
    static class C0542a implements Parcelable.Creator<C0541b> {
        C0542a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0541b createFromParcel(Parcel parcel) {
            return new C0541b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0541b[] newArray(int i) {
            return new C0541b[i];
        }
    }

    public C0541b(Parcel parcel) {
        this.f3049a = parcel.createIntArray();
        this.f3050b = parcel.createStringArrayList();
        this.f3051c = parcel.createIntArray();
        this.f3052d = parcel.createIntArray();
        this.f3053e = parcel.readInt();
        this.f3054f = parcel.readString();
        this.f3055g = parcel.readInt();
        this.f3056h = parcel.readInt();
        this.f3057i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3058j = parcel.readInt();
        this.f3059k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3060l = parcel.createStringArrayList();
        this.f3061m = parcel.createStringArrayList();
        this.f3062n = parcel.readInt() != 0;
    }

    public C0541b(C0540a c0540a) {
        int size = c0540a.f3180c.size();
        this.f3049a = new int[size * 5];
        if (c0540a.f3186i) {
            this.f3050b = new ArrayList<>(size);
            this.f3051c = new int[size];
            this.f3052d = new int[size];
            int i = 0;
            int i2 = 0;
            while (i < size) {
                AbstractC0579r.C0580a c0580a = c0540a.f3180c.get(i);
                int i3 = i2 + 1;
                this.f3049a[i2] = c0580a.f3197a;
                ArrayList<String> arrayList = this.f3050b;
                Fragment fragment = c0580a.f3198b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f3049a;
                int i4 = i3 + 1;
                iArr[i3] = c0580a.f3199c;
                int i5 = i4 + 1;
                iArr[i4] = c0580a.f3200d;
                int i6 = i5 + 1;
                iArr[i5] = c0580a.f3201e;
                iArr[i6] = c0580a.f3202f;
                this.f3051c[i] = c0580a.f3203g.ordinal();
                this.f3052d[i] = c0580a.f3204h.ordinal();
                i++;
                i2 = i6 + 1;
            }
            this.f3053e = c0540a.f3185h;
            this.f3054f = c0540a.f3188k;
            this.f3055g = c0540a.f3048v;
            this.f3056h = c0540a.f3189l;
            this.f3057i = c0540a.f3190m;
            this.f3058j = c0540a.f3191n;
            this.f3059k = c0540a.f3192o;
            this.f3060l = c0540a.f3193p;
            this.f3061m = c0540a.f3194q;
            this.f3062n = c0540a.f3195r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    public C0540a m24298l(AbstractC0557j abstractC0557j) {
        C0540a c0540a = new C0540a(abstractC0557j);
        int i = 0;
        int i2 = 0;
        while (i < this.f3049a.length) {
            AbstractC0579r.C0580a c0580a = new AbstractC0579r.C0580a();
            int i3 = i + 1;
            c0580a.f3197a = this.f3049a[i];
            if (AbstractC0557j.m24144r0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0540a + " op #" + i2 + " base fragment #" + this.f3049a[i3]);
            }
            String str = this.f3050b.get(i2);
            c0580a.f3198b = str != null ? abstractC0557j.m24190W(str) : null;
            c0580a.f3203g = AbstractC0618e.EnumC0620b.values()[this.f3051c[i2]];
            c0580a.f3204h = AbstractC0618e.EnumC0620b.values()[this.f3052d[i2]];
            int[] iArr = this.f3049a;
            int i4 = i3 + 1;
            int i5 = iArr[i3];
            c0580a.f3199c = i5;
            int i6 = i4 + 1;
            int i7 = iArr[i4];
            c0580a.f3200d = i7;
            int i8 = i6 + 1;
            int i9 = iArr[i6];
            c0580a.f3201e = i9;
            int i10 = iArr[i8];
            c0580a.f3202f = i10;
            c0540a.f3181d = i5;
            c0540a.f3182e = i7;
            c0540a.f3183f = i9;
            c0540a.f3184g = i10;
            c0540a.m24060f(c0580a);
            i2++;
            i = i8 + 1;
        }
        c0540a.f3185h = this.f3053e;
        c0540a.f3188k = this.f3054f;
        c0540a.f3048v = this.f3055g;
        c0540a.f3186i = true;
        c0540a.f3189l = this.f3056h;
        c0540a.f3190m = this.f3057i;
        c0540a.f3191n = this.f3058j;
        c0540a.f3192o = this.f3059k;
        c0540a.f3193p = this.f3060l;
        c0540a.f3194q = this.f3061m;
        c0540a.f3195r = this.f3062n;
        c0540a.m24303v(1);
        return c0540a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f3049a);
        parcel.writeStringList(this.f3050b);
        parcel.writeIntArray(this.f3051c);
        parcel.writeIntArray(this.f3052d);
        parcel.writeInt(this.f3053e);
        parcel.writeString(this.f3054f);
        parcel.writeInt(this.f3055g);
        parcel.writeInt(this.f3056h);
        TextUtils.writeToParcel(this.f3057i, parcel, 0);
        parcel.writeInt(this.f3058j);
        TextUtils.writeToParcel(this.f3059k, parcel, 0);
        parcel.writeStringList(this.f3060l);
        parcel.writeStringList(this.f3061m);
        parcel.writeInt(this.f3062n ? 1 : 0);
    }
}
