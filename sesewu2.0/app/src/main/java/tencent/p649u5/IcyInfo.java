package tencent.p649u5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import tencent.p525q5.Metadata;
import tencent.p679v4.MediaMetadata;

/* renamed from: tencent.u5.c */
/* loaded from: classes.dex */
public final class IcyInfo implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new C5560a();

    /* renamed from: a */
    public final byte[] f21050a;

    /* renamed from: b */
    public final String f21051b;

    /* renamed from: c */
    public final String f21052c;

    /* compiled from: IcyInfo.java */
    /* renamed from: tencent.u5.c$a */
    /* loaded from: classes.dex */
    public class C5560a implements Parcelable.Creator<IcyInfo> {
        @Override // android.os.Parcelable.Creator
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public IcyInfo[] newArray(int i) {
            return new IcyInfo[i];
        }
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f21050a = bArr;
        this.f21051b = str;
        this.f21052c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f21050a, ((IcyInfo) obj).f21050a);
    }

    @Override // tencent.p525q5.Metadata.AbstractC4477b
    /* renamed from: f */
    public void mo2532f(MediaMetadata.C5728b bVar) {
        String str = this.f21051b;
        if (str != null) {
            bVar.f21803a = str;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(this.f21050a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f21051b, this.f21052c, Integer.valueOf(this.f21050a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f21050a);
        parcel.writeString(this.f21051b);
        parcel.writeString(this.f21052c);
    }

    public IcyInfo(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        Objects.requireNonNull(createByteArray);
        this.f21050a = createByteArray;
        this.f21051b = parcel.readString();
        this.f21052c = parcel.readString();
    }
}
