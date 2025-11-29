package tencent.p050au;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import java.io.Serializable;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* renamed from: tencent.au.f */
/* loaded from: classes.dex */
public final class MediaFile implements Parcelable {
    public static final C0978a CREATOR = new C0978a(null);

    /* renamed from: a */
    public final Uri f5676a;

    /* renamed from: b */
    public final File f5677b;

    /* compiled from: MediaFile.kt */
    /* renamed from: tencent.au.f$a */
    /* loaded from: classes.dex */
    public static final class C0978a implements Parcelable.Creator<MediaFile> {
        public C0978a(DefaultConstructorMarker fVar) {
        }

        @Override // android.os.Parcelable.Creator
        public MediaFile createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            C5964j.m2153e(parcel, "parcel");
            Parcelable readParcelable = parcel.readParcelable(Uri.class.getClassLoader());
            C5964j.m2155c(readParcelable);
            Serializable readSerializable = parcel.readSerializable();
            Objects.requireNonNull(readSerializable, "null cannot be cast to non-null type java.io.File");
            return new MediaFile((Uri) readParcelable, (File) readSerializable);
        }

        @Override // android.os.Parcelable.Creator
        public MediaFile[] newArray(int i) {
            return new MediaFile[i];
        }
    }

    public MediaFile(Uri uri, File file) {
        C5964j.m2153e(uri, "uri");
        C5964j.m2153e(file, "file");
        this.f5676a = uri;
        this.f5677b = file;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaFile)) {
            return false;
        }
        MediaFile fVar = (MediaFile) obj;
        return C5964j.m2157a(this.f5676a, fVar.f5676a) && C5964j.m2157a(this.f5677b, fVar.f5677b);
    }

    public int hashCode() {
        Uri uri = this.f5676a;
        int i = 0;
        int hashCode = (uri != null ? uri.hashCode() : 0) * 31;
        File file = this.f5677b;
        if (file != null) {
            i = file.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MediaFile(uri=");
        T.append(this.f5676a);
        T.append(", file=");
        T.append(this.f5677b);
        T.append(")");
        return T.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeParcelable(this.f5676a, i);
        parcel.writeSerializable(this.f5677b);
    }
}
