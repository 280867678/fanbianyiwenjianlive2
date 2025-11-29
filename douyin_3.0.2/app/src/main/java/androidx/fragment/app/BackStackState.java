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
    final int[] f4936a;

    /* renamed from: b */
    final ArrayList<String> f4937b;

    /* renamed from: c */
    final int[] f4938c;

    /* renamed from: d */
    final int[] f4939d;

    /* renamed from: e */
    final int f4940e;

    /* renamed from: f */
    final int f4941f;

    /* renamed from: g */
    final String f4942g;

    /* renamed from: h */
    final int f4943h;

    /* renamed from: i */
    final int f4944i;

    /* renamed from: j */
    final CharSequence f4945j;

    /* renamed from: k */
    final int f4946k;

    /* renamed from: l */
    final CharSequence f4947l;

    /* renamed from: m */
    final ArrayList<String> f4948m;

    /* renamed from: n */
    final ArrayList<String> f4949n;

    /* renamed from: o */
    final boolean f4950o;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BackStackState(BackStackRecord aVar) {
        int size = aVar.f5158p.size();
        this.f4936a = new int[size * 5];
        if (aVar.f5165w) {
            this.f4937b = new ArrayList<>(size);
            this.f4938c = new int[size];
            this.f4939d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C0594a aVar2 = aVar.f5158p.get(i2);
                int i3 = i + 1;
                this.f4936a[i] = aVar2.f5169a;
                this.f4937b.add(aVar2.f5170b != null ? aVar2.f5170b.mWho : null);
                int i4 = i3 + 1;
                this.f4936a[i3] = aVar2.f5171c;
                int i5 = i4 + 1;
                this.f4936a[i4] = aVar2.f5172d;
                int i6 = i5 + 1;
                this.f4936a[i5] = aVar2.f5173e;
                i = i6 + 1;
                this.f4936a[i6] = aVar2.f5174f;
                this.f4938c[i2] = aVar2.f5175g.ordinal();
                this.f4939d[i2] = aVar2.f5176h.ordinal();
            }
            this.f4940e = aVar.f5163u;
            this.f4941f = aVar.f5164v;
            this.f4942g = aVar.f5167y;
            this.f4943h = aVar.f5012d;
            this.f4944i = aVar.f5168z;
            this.f4945j = aVar.f5151A;
            this.f4946k = aVar.f5152B;
            this.f4947l = aVar.f5153C;
            this.f4948m = aVar.f5154D;
            this.f4949n = aVar.f5155E;
            this.f4950o = aVar.f5156F;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public BackStackState(Parcel parcel) {
        this.f4936a = parcel.createIntArray();
        this.f4937b = parcel.createStringArrayList();
        this.f4938c = parcel.createIntArray();
        this.f4939d = parcel.createIntArray();
        this.f4940e = parcel.readInt();
        this.f4941f = parcel.readInt();
        this.f4942g = parcel.readString();
        this.f4943h = parcel.readInt();
        this.f4944i = parcel.readInt();
        this.f4945j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4946k = parcel.readInt();
        this.f4947l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4948m = parcel.createStringArrayList();
        this.f4949n = parcel.createStringArrayList();
        this.f4950o = parcel.readInt() != 0;
    }

    /* renamed from: a */
    public BackStackRecord m34123a(FragmentManagerImpl hVar) {
        BackStackRecord aVar = new BackStackRecord(hVar);
        int i = 0;
        int i2 = 0;
        while (i < this.f4936a.length) {
            FragmentTransaction.C0594a aVar2 = new FragmentTransaction.C0594a();
            int i3 = i + 1;
            aVar2.f5169a = this.f4936a[i];
            if (FragmentManagerImpl.f5033c) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + this.f4936a[i3]);
            }
            String str = this.f4937b.get(i2);
            if (str != null) {
                aVar2.f5170b = hVar.f5056m.get(str);
            } else {
                aVar2.f5170b = null;
            }
            aVar2.f5175g = Lifecycle.State.values()[this.f4938c[i2]];
            aVar2.f5176h = Lifecycle.State.values()[this.f4939d[i2]];
            int[] iArr = this.f4936a;
            int i4 = i3 + 1;
            aVar2.f5171c = iArr[i3];
            int i5 = i4 + 1;
            aVar2.f5172d = iArr[i4];
            int i6 = i5 + 1;
            aVar2.f5173e = iArr[i5];
            i = i6 + 1;
            aVar2.f5174f = iArr[i6];
            aVar.f5159q = aVar2.f5171c;
            aVar.f5160r = aVar2.f5172d;
            aVar.f5161s = aVar2.f5173e;
            aVar.f5162t = aVar2.f5174f;
            aVar.m33844a(aVar2);
            i2++;
        }
        aVar.f5163u = this.f4940e;
        aVar.f5164v = this.f4941f;
        aVar.f5167y = this.f4942g;
        aVar.f5012d = this.f4943h;
        aVar.f5165w = true;
        aVar.f5168z = this.f4944i;
        aVar.f5151A = this.f4945j;
        aVar.f5152B = this.f4946k;
        aVar.f5153C = this.f4947l;
        aVar.f5154D = this.f4948m;
        aVar.f5155E = this.f4949n;
        aVar.f5156F = this.f4950o;
        aVar.m34101a(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f4936a);
        parcel.writeStringList(this.f4937b);
        parcel.writeIntArray(this.f4938c);
        parcel.writeIntArray(this.f4939d);
        parcel.writeInt(this.f4940e);
        parcel.writeInt(this.f4941f);
        parcel.writeString(this.f4942g);
        parcel.writeInt(this.f4943h);
        parcel.writeInt(this.f4944i);
        TextUtils.writeToParcel(this.f4945j, parcel, 0);
        parcel.writeInt(this.f4946k);
        TextUtils.writeToParcel(this.f4947l, parcel, 0);
        parcel.writeStringList(this.f4948m);
        parcel.writeStringList(this.f4949n);
        parcel.writeInt(this.f4950o ? 1 : 0);
    }
}
