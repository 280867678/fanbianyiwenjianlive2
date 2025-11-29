package mtopsdk.network.domain;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class ParcelableRequestBodyImpl extends f implements Parcelable {
    public static final Parcelable.Creator<ParcelableRequestBodyImpl> CREATOR = new b();

    /* renamed from: a  reason: collision with root package name */
    private String f12920a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f12921b;

    public ParcelableRequestBodyImpl(String str, byte[] bArr) {
        this.f12921b = bArr;
        this.f12920a = str;
    }

    @Override // mtopsdk.network.domain.f
    public long a() {
        byte[] bArr = this.f12921b;
        return bArr != null ? bArr.length : super.a();
    }

    @Override // mtopsdk.network.domain.f
    public String b() {
        return this.f12920a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f12920a);
        parcel.writeByteArray(this.f12921b);
    }

    @Override // mtopsdk.network.domain.f
    public void a(OutputStream outputStream) throws IOException {
        outputStream.write(this.f12921b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ParcelableRequestBodyImpl(Parcel parcel) {
        this.f12920a = parcel.readString();
        this.f12921b = parcel.createByteArray();
    }
}
