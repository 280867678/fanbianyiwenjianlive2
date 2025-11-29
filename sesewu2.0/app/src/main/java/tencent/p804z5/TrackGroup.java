package tencent.p804z5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.Log;

/* renamed from: tencent.z5.q0 */
/* loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new C7165a();

    /* renamed from: a */
    public final int f27205a;

    /* renamed from: b */
    public final Format[] f27206b;

    /* renamed from: c */
    public int f27207c;

    /* compiled from: TrackGroup.java */
    /* renamed from: tencent.z5.q0$a */
    /* loaded from: classes.dex */
    public class C7165a implements Parcelable.Creator<TrackGroup> {
        @Override // android.os.Parcelable.Creator
        public TrackGroup createFromParcel(Parcel parcel) {
            return new TrackGroup(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public TrackGroup[] newArray(int i) {
            return new TrackGroup[i];
        }
    }

    public TrackGroup(Format... y0VarArr) {
        int i = 1;
        C5817h0.m2426r(y0VarArr.length > 0);
        this.f27206b = y0VarArr;
        this.f27205a = y0VarArr.length;
        String str = y0VarArr[0].f22196c;
        str = (str == null || str.equals("und")) ? "" : str;
        int i2 = y0VarArr[0].f22198e | 16384;
        while (true) {
            Format[] y0VarArr2 = this.f27206b;
            if (i < y0VarArr2.length) {
                String str2 = y0VarArr2[i].f22196c;
                if (!str.equals((str2 == null || str2.equals("und")) ? "" : str2)) {
                    Format[] y0VarArr3 = this.f27206b;
                    m237b("languages", y0VarArr3[0].f22196c, y0VarArr3[i].f22196c, i);
                    return;
                }
                Format[] y0VarArr4 = this.f27206b;
                if (i2 != (y0VarArr4[i].f22198e | 16384)) {
                    m237b("role flags", Integer.toBinaryString(y0VarArr4[0].f22198e), Integer.toBinaryString(this.f27206b[i].f22198e), i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m237b(String str, String str2, String str3, int i) {
        StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, str.length() + 78)), "Different ", str, " combined in one TrackGroup: '", str2);
        R.append("' (track 0) and '");
        R.append(str3);
        R.append("' (track ");
        R.append(i);
        R.append(")");
        Log.m585b("TrackGroup", "", new IllegalStateException(R.toString()));
    }

    /* renamed from: a */
    public int m238a(Format y0Var) {
        int i = 0;
        while (true) {
            Format[] y0VarArr = this.f27206b;
            if (i >= y0VarArr.length) {
                return -1;
            }
            if (y0Var == y0VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroup.class != obj.getClass()) {
            return false;
        }
        TrackGroup q0Var = (TrackGroup) obj;
        return this.f27205a == q0Var.f27205a && Arrays.equals(this.f27206b, q0Var.f27206b);
    }

    public int hashCode() {
        if (this.f27207c == 0) {
            this.f27207c = 527 + Arrays.hashCode(this.f27206b);
        }
        return this.f27207c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f27205a);
        for (int i2 = 0; i2 < this.f27205a; i2++) {
            parcel.writeParcelable(this.f27206b[i2], 0);
        }
    }

    public TrackGroup(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f27205a = readInt;
        this.f27206b = new Format[readInt];
        for (int i = 0; i < this.f27205a; i++) {
            this.f27206b[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }
}
