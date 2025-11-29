package tencent.p711w5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p525q5.Metadata;

/* renamed from: tencent.w5.d */
/* loaded from: classes.dex */
public final class SmtaMetadataEntry implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new C6117a();

    /* renamed from: a */
    public final float f23417a;

    /* renamed from: b */
    public final int f23418b;

    /* compiled from: SmtaMetadataEntry.java */
    /* renamed from: tencent.w5.d$a */
    /* loaded from: classes.dex */
    public class C6117a implements Parcelable.Creator<SmtaMetadataEntry> {
        @Override // android.os.Parcelable.Creator
        public SmtaMetadataEntry createFromParcel(Parcel parcel) {
            return new SmtaMetadataEntry(parcel, (C6117a) null);
        }

        @Override // android.os.Parcelable.Creator
        public SmtaMetadataEntry[] newArray(int i) {
            return new SmtaMetadataEntry[i];
        }
    }

    public SmtaMetadataEntry(float f, int i) {
        this.f23417a = f;
        this.f23418b = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SmtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        SmtaMetadataEntry dVar = (SmtaMetadataEntry) obj;
        return this.f23417a == dVar.f23417a && this.f23418b == dVar.f23418b;
    }

    public int hashCode() {
        return ((527 + Float.valueOf(this.f23417a).hashCode()) * 31) + this.f23418b;
    }

    public String toString() {
        float f = this.f23417a;
        int i = this.f23418b;
        StringBuilder sb = new StringBuilder(73);
        sb.append("smta: captureFrameRate=");
        sb.append(f);
        sb.append(", svcTemporalLayerCount=");
        sb.append(i);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f23417a);
        parcel.writeInt(this.f23418b);
    }

    public SmtaMetadataEntry(Parcel parcel, C6117a aVar) {
        this.f23417a = parcel.readFloat();
        this.f23418b = parcel.readInt();
    }
}
