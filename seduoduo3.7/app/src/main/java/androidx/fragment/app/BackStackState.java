package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: androidx.fragment.app.BackStackState.1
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
    };

    /* renamed from: a */
    public final int[] f4123a;

    /* renamed from: b */
    public final ArrayList<String> f4124b;

    /* renamed from: c */
    public final int[] f4125c;

    /* renamed from: d */
    public final int[] f4126d;

    /* renamed from: e */
    public final int f4127e;

    /* renamed from: f */
    public final String f4128f;

    /* renamed from: g */
    public final int f4129g;

    /* renamed from: h */
    public final int f4130h;

    /* renamed from: i */
    public final CharSequence f4131i;

    /* renamed from: j */
    public final int f4132j;

    /* renamed from: k */
    public final CharSequence f4133k;

    /* renamed from: l */
    public final ArrayList<String> f4134l;

    /* renamed from: m */
    public final ArrayList<String> f4135m;

    /* renamed from: n */
    public final boolean f4136n;

    public BackStackState(BackStackRecord backStackRecord) {
        int size = backStackRecord.f4435c.size();
        this.f4123a = new int[size * 5];
        if (backStackRecord.f4441i) {
            this.f4124b = new ArrayList<>(size);
            this.f4125c = new int[size];
            this.f4126d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C0410Op op = backStackRecord.f4435c.get(i2);
                int i3 = i + 1;
                this.f4123a[i] = op.f4452a;
                ArrayList<String> arrayList = this.f4124b;
                Fragment fragment = op.f4453b;
                arrayList.add(fragment != null ? fragment.f4219g : null);
                int[] iArr = this.f4123a;
                int i4 = i3 + 1;
                iArr[i3] = op.f4454c;
                int i5 = i4 + 1;
                iArr[i4] = op.f4455d;
                int i6 = i5 + 1;
                iArr[i5] = op.f4456e;
                i = i6 + 1;
                iArr[i6] = op.f4457f;
                this.f4125c[i2] = op.f4458g.ordinal();
                this.f4126d[i2] = op.f4459h.ordinal();
            }
            this.f4127e = backStackRecord.f4440h;
            this.f4128f = backStackRecord.f4443k;
            this.f4129g = backStackRecord.f4122v;
            this.f4130h = backStackRecord.f4444l;
            this.f4131i = backStackRecord.f4445m;
            this.f4132j = backStackRecord.f4446n;
            this.f4133k = backStackRecord.f4447o;
            this.f4134l = backStackRecord.f4448p;
            this.f4135m = backStackRecord.f4449q;
            this.f4136n = backStackRecord.f4450r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    /* renamed from: a */
    public BackStackRecord m38852a(FragmentManager fragmentManager) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        int i = 0;
        int i2 = 0;
        while (i < this.f4123a.length) {
            FragmentTransaction.C0410Op op = new FragmentTransaction.C0410Op();
            int i3 = i + 1;
            op.f4452a = this.f4123a[i];
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Instantiate " + backStackRecord + " op #" + i2 + " base fragment #" + this.f4123a[i3]);
            }
            String str = this.f4124b.get(i2);
            if (str != null) {
                op.f4453b = fragmentManager.m38540b(str);
            } else {
                op.f4453b = null;
            }
            op.f4458g = Lifecycle.State.values()[this.f4125c[i2]];
            op.f4459h = Lifecycle.State.values()[this.f4126d[i2]];
            int[] iArr = this.f4123a;
            int i4 = i3 + 1;
            op.f4454c = iArr[i3];
            int i5 = i4 + 1;
            op.f4455d = iArr[i4];
            int i6 = i5 + 1;
            op.f4456e = iArr[i5];
            i = i6 + 1;
            op.f4457f = iArr[i6];
            backStackRecord.f4436d = op.f4454c;
            backStackRecord.f4437e = op.f4455d;
            backStackRecord.f4438f = op.f4456e;
            backStackRecord.f4439g = op.f4457f;
            backStackRecord.m38377a(op);
            i2++;
        }
        backStackRecord.f4440h = this.f4127e;
        backStackRecord.f4443k = this.f4128f;
        backStackRecord.f4122v = this.f4129g;
        backStackRecord.f4441i = true;
        backStackRecord.f4444l = this.f4130h;
        backStackRecord.f4445m = this.f4131i;
        backStackRecord.f4446n = this.f4132j;
        backStackRecord.f4447o = this.f4133k;
        backStackRecord.f4448p = this.f4134l;
        backStackRecord.f4449q = this.f4135m;
        backStackRecord.f4450r = this.f4136n;
        backStackRecord.m38867a(1);
        return backStackRecord;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f4123a);
        parcel.writeStringList(this.f4124b);
        parcel.writeIntArray(this.f4125c);
        parcel.writeIntArray(this.f4126d);
        parcel.writeInt(this.f4127e);
        parcel.writeString(this.f4128f);
        parcel.writeInt(this.f4129g);
        parcel.writeInt(this.f4130h);
        TextUtils.writeToParcel(this.f4131i, parcel, 0);
        parcel.writeInt(this.f4132j);
        TextUtils.writeToParcel(this.f4133k, parcel, 0);
        parcel.writeStringList(this.f4134l);
        parcel.writeStringList(this.f4135m);
        parcel.writeInt(this.f4136n ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f4123a = parcel.createIntArray();
        this.f4124b = parcel.createStringArrayList();
        this.f4125c = parcel.createIntArray();
        this.f4126d = parcel.createIntArray();
        this.f4127e = parcel.readInt();
        this.f4128f = parcel.readString();
        this.f4129g = parcel.readInt();
        this.f4130h = parcel.readInt();
        this.f4131i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4132j = parcel.readInt();
        this.f4133k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4134l = parcel.createStringArrayList();
        this.f4135m = parcel.createStringArrayList();
        this.f4136n = parcel.readInt() != 0;
    }
}
