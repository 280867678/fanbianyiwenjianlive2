package tencent.p773y5;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: tencent.y5.c */
/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new C6939a();

    /* renamed from: a */
    public final int f26272a;

    /* renamed from: b */
    public final int f26273b;

    /* renamed from: c */
    public final int f26274c;

    /* compiled from: StreamKey.java */
    /* renamed from: tencent.y5.c$a */
    /* loaded from: classes.dex */
    public class C6939a implements Parcelable.Creator<StreamKey> {
        @Override // android.os.Parcelable.Creator
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public StreamKey[] newArray(int i) {
            return new StreamKey[i];
        }
    }

    public StreamKey(int i, int i2, int i3) {
        this.f26272a = i;
        this.f26273b = i2;
        this.f26274c = i3;
    }

    @Override // java.lang.Comparable
    public int compareTo(StreamKey cVar) {
        StreamKey cVar2 = cVar;
        int i = this.f26272a - cVar2.f26272a;
        if (i != 0) {
            return i;
        }
        int i2 = this.f26273b - cVar2.f26273b;
        return i2 == 0 ? this.f26274c - cVar2.f26274c : i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey cVar = (StreamKey) obj;
        return this.f26272a == cVar.f26272a && this.f26273b == cVar.f26273b && this.f26274c == cVar.f26274c;
    }

    public int hashCode() {
        return (((this.f26272a * 31) + this.f26273b) * 31) + this.f26274c;
    }

    public String toString() {
        int i = this.f26272a;
        int i2 = this.f26273b;
        int i3 = this.f26274c;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        sb.append(".");
        sb.append(i3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f26272a);
        parcel.writeInt(this.f26273b);
        parcel.writeInt(this.f26274c);
    }

    public StreamKey(Parcel parcel) {
        this.f26272a = parcel.readInt();
        this.f26273b = parcel.readInt();
        this.f26274c = parcel.readInt();
    }
}
