package pl.droidsonroids.gif;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k0;
import a.b.a.p;
import a.b.a.x;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Locale;

/* loaded from: classes.dex */
public class GifAnimationMetaData implements Serializable, Parcelable {
    public static final Parcelable.Creator<GifAnimationMetaData> CREATOR = new a();

    /* renamed from: h  reason: collision with root package name */
    private static final long f13137h = 5692363926580237325L;

    /* renamed from: a  reason: collision with root package name */
    private final int f13138a;

    /* renamed from: b  reason: collision with root package name */
    private final int f13139b;

    /* renamed from: c  reason: collision with root package name */
    private final int f13140c;

    /* renamed from: d  reason: collision with root package name */
    private final int f13141d;

    /* renamed from: e  reason: collision with root package name */
    private final int f13142e;

    /* renamed from: f  reason: collision with root package name */
    private final long f13143f;

    /* renamed from: g  reason: collision with root package name */
    private final long f13144g;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<GifAnimationMetaData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public GifAnimationMetaData createFromParcel(Parcel parcel) {
            return new GifAnimationMetaData(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        public GifAnimationMetaData[] newArray(int i2) {
            return new GifAnimationMetaData[i2];
        }
    }

    /* synthetic */ GifAnimationMetaData(Parcel parcel, a aVar) {
        this(parcel);
    }

    public long a() {
        return this.f13143f;
    }

    public int b() {
        return this.f13139b;
    }

    public int c() {
        return this.f13140c;
    }

    public int d() {
        return this.f13138a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        return this.f13144g;
    }

    public int f() {
        return this.f13142e;
    }

    public int g() {
        return this.f13141d;
    }

    public boolean h() {
        return this.f13142e > 1 && this.f13139b > 0;
    }

    public String toString() {
        int i2 = this.f13138a;
        String format = String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, loops: %s, duration: %d", Integer.valueOf(this.f13141d), Integer.valueOf(this.f13140c), Integer.valueOf(this.f13142e), i2 == 0 ? "Infinity" : Integer.toString(i2), Integer.valueOf(this.f13139b));
        if (!h()) {
            return format;
        }
        return "Animated " + format;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f13138a);
        parcel.writeInt(this.f13139b);
        parcel.writeInt(this.f13140c);
        parcel.writeInt(this.f13141d);
        parcel.writeInt(this.f13142e);
        parcel.writeLong(this.f13144g);
        parcel.writeLong(this.f13143f);
    }

    public GifAnimationMetaData(@g0 Resources resources, @p @k0 int i2) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i2));
    }

    @pl.droidsonroids.gif.u.a
    public long a(@h0 e eVar, @x(from = 1, to = 65535) int i2) {
        int i3;
        if (i2 < 1 || i2 > 65535) {
            throw new IllegalStateException("Sample size " + i2 + " out of range <1, \uffff>");
        }
        int i4 = i2 * i2;
        if (eVar == null || eVar.f13175f.isRecycled()) {
            i3 = ((this.f13141d * this.f13140c) * 4) / i4;
        } else if (Build.VERSION.SDK_INT >= 19) {
            i3 = eVar.f13175f.getAllocationByteCount();
        } else {
            i3 = eVar.i();
        }
        return (this.f13143f / i4) + i3;
    }

    public GifAnimationMetaData(@g0 AssetManager assetManager, @g0 String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public GifAnimationMetaData(@g0 String str) throws IOException {
        this(new GifInfoHandle(str));
    }

    public GifAnimationMetaData(@g0 File file) throws IOException {
        this(file.getPath());
    }

    public GifAnimationMetaData(@g0 InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream));
    }

    public GifAnimationMetaData(@g0 AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor));
    }

    public GifAnimationMetaData(@g0 FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor));
    }

    public GifAnimationMetaData(@g0 byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr));
    }

    public GifAnimationMetaData(@g0 ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer));
    }

    public GifAnimationMetaData(@h0 ContentResolver contentResolver, @g0 Uri uri) throws IOException {
        this(GifInfoHandle.a(contentResolver, uri));
    }

    private GifAnimationMetaData(GifInfoHandle gifInfoHandle) {
        this.f13138a = gifInfoHandle.h();
        this.f13139b = gifInfoHandle.f();
        this.f13141d = gifInfoHandle.n();
        this.f13140c = gifInfoHandle.g();
        this.f13142e = gifInfoHandle.k();
        this.f13144g = gifInfoHandle.i();
        this.f13143f = gifInfoHandle.a();
        gifInfoHandle.t();
    }

    private GifAnimationMetaData(Parcel parcel) {
        this.f13138a = parcel.readInt();
        this.f13139b = parcel.readInt();
        this.f13140c = parcel.readInt();
        this.f13141d = parcel.readInt();
        this.f13142e = parcel.readInt();
        this.f13144g = parcel.readLong();
        this.f13143f = parcel.readLong();
    }
}
