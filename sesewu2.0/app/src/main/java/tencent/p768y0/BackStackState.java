package tencent.p768y0;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import tencent.p768y0.FragmentTransaction;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: tencent.y0.b */
/* loaded from: classes.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new C6851a();

    /* renamed from: a */
    public final int[] f25817a;

    /* renamed from: b */
    public final ArrayList<String> f25818b;

    /* renamed from: c */
    public final int[] f25819c;

    /* renamed from: d */
    public final int[] f25820d;

    /* renamed from: e */
    public final int f25821e;

    /* renamed from: f */
    public final String f25822f;

    /* renamed from: g */
    public final int f25823g;

    /* renamed from: h */
    public final int f25824h;

    /* renamed from: i */
    public final CharSequence f25825i;

    /* renamed from: j */
    public final int f25826j;

    /* renamed from: k */
    public final CharSequence f25827k;

    /* renamed from: l */
    public final ArrayList<String> f25828l;

    /* renamed from: m */
    public final ArrayList<String> f25829m;

    /* renamed from: n */
    public final boolean f25830n;

    /* compiled from: BackStackState.java */
    /* renamed from: tencent.y0.b$a */
    /* loaded from: classes.dex */
    public class C6851a implements Parcelable.Creator<BackStackState> {
        @Override // android.os.Parcelable.Creator
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    }

    public BackStackState(BackStackRecord aVar) {
        int size = aVar.f25943a.size();
        this.f25817a = new int[size * 5];
        if (aVar.f25949g) {
            this.f25818b = new ArrayList<>(size);
            this.f25819c = new int[size];
            this.f25820d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.C6884a aVar2 = aVar.f25943a.get(i2);
                int i3 = i + 1;
                this.f25817a[i] = aVar2.f25958a;
                ArrayList<String> arrayList = this.f25818b;
                Fragment mVar = aVar2.f25959b;
                arrayList.add(mVar != null ? mVar.f26012e : null);
                int[] iArr = this.f25817a;
                int i4 = i3 + 1;
                iArr[i3] = aVar2.f25960c;
                int i5 = i4 + 1;
                iArr[i4] = aVar2.f25961d;
                int i6 = i5 + 1;
                iArr[i5] = aVar2.f25962e;
                i = i6 + 1;
                iArr[i6] = aVar2.f25963f;
                this.f25819c[i2] = aVar2.f25964g.ordinal();
                this.f25820d[i2] = aVar2.f25965h.ordinal();
            }
            this.f25821e = aVar.f25948f;
            this.f25822f = aVar.f25950h;
            this.f25823g = aVar.f25812r;
            this.f25824h = aVar.f25951i;
            this.f25825i = aVar.f25952j;
            this.f25826j = aVar.f25953k;
            this.f25827k = aVar.f25954l;
            this.f25828l = aVar.f25955m;
            this.f25829m = aVar.f25956n;
            this.f25830n = aVar.f25957o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f25817a);
        parcel.writeStringList(this.f25818b);
        parcel.writeIntArray(this.f25819c);
        parcel.writeIntArray(this.f25820d);
        parcel.writeInt(this.f25821e);
        parcel.writeString(this.f25822f);
        parcel.writeInt(this.f25823g);
        parcel.writeInt(this.f25824h);
        TextUtils.writeToParcel(this.f25825i, parcel, 0);
        parcel.writeInt(this.f25826j);
        TextUtils.writeToParcel(this.f25827k, parcel, 0);
        parcel.writeStringList(this.f25828l);
        parcel.writeStringList(this.f25829m);
        parcel.writeInt(this.f25830n ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f25817a = parcel.createIntArray();
        this.f25818b = parcel.createStringArrayList();
        this.f25819c = parcel.createIntArray();
        this.f25820d = parcel.createIntArray();
        this.f25821e = parcel.readInt();
        this.f25822f = parcel.readString();
        this.f25823g = parcel.readInt();
        this.f25824h = parcel.readInt();
        this.f25825i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f25826j = parcel.readInt();
        this.f25827k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f25828l = parcel.createStringArrayList();
        this.f25829m = parcel.createStringArrayList();
        this.f25830n = parcel.readInt() != 0;
    }
}
