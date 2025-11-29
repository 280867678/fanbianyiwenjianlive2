package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

@ShowFirstParty
@KeepForSdk
@SafeParcelable.Class(creator = "BitmapTeleporterCreator")
/* loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    @KeepForSdk
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new C2769m();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19280a;
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: b */
    private ParcelFileDescriptor f19281b;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: c */
    private final int f19282c;

    /* renamed from: d */
    private Bitmap f19283d;

    /* renamed from: e */
    private boolean f19284e;

    /* renamed from: f */
    private File f19285f;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public BitmapTeleporter(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) ParcelFileDescriptor parcelFileDescriptor, @SafeParcelable.Param(m18766id = 3) int i2) {
        this.f19280a = i;
        this.f19281b = parcelFileDescriptor;
        this.f19282c = i2;
        this.f19283d = null;
        this.f19284e = false;
    }

    @KeepForSdk
    public BitmapTeleporter(Bitmap bitmap) {
        this.f19280a = 1;
        this.f19281b = null;
        this.f19282c = 0;
        this.f19283d = bitmap;
        this.f19284e = true;
    }

    /* JADX WARN: Finally extract failed */
    @KeepForSdk
    /* renamed from: a */
    public Bitmap m19278a() {
        if (!this.f19284e) {
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.f19281b));
            try {
                try {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    int readInt = dataInputStream.readInt();
                    int readInt2 = dataInputStream.readInt();
                    Bitmap.Config valueOf = Bitmap.Config.valueOf(dataInputStream.readUTF());
                    dataInputStream.read(bArr);
                    m19277a(dataInputStream);
                    ByteBuffer wrap = ByteBuffer.wrap(bArr);
                    Bitmap createBitmap = Bitmap.createBitmap(readInt, readInt2, valueOf);
                    createBitmap.copyPixelsFromBuffer(wrap);
                    this.f19283d = createBitmap;
                    this.f19284e = true;
                } catch (IOException e) {
                    throw new IllegalStateException("Could not read from parcel file descriptor", e);
                }
            } catch (Throwable th) {
                m19277a(dataInputStream);
                throw th;
            }
        }
        return this.f19283d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.f19281b == null) {
            Bitmap bitmap = this.f19283d;
            ByteBuffer allocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(allocate);
            byte[] array = allocate.array();
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(m19274c()));
            try {
                try {
                    dataOutputStream.writeInt(array.length);
                    dataOutputStream.writeInt(bitmap.getWidth());
                    dataOutputStream.writeInt(bitmap.getHeight());
                    dataOutputStream.writeUTF(bitmap.getConfig().toString());
                    dataOutputStream.write(array);
                } catch (IOException e) {
                    throw new IllegalStateException("Could not write into unlinked file", e);
                }
            } finally {
                m19277a(dataOutputStream);
            }
        }
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19280a);
        C2890a.m18753a(parcel, 2, (Parcelable) this.f19281b, i | 1, false);
        C2890a.m18758a(parcel, 3, this.f19282c);
        C2890a.m18763a(parcel, a);
        this.f19281b = null;
    }

    @KeepForSdk
    /* renamed from: b */
    public void m19275b() {
        if (!this.f19284e) {
            try {
                this.f19281b.close();
            } catch (IOException e) {
                Log.w("BitmapTeleporter", "Could not close PFD", e);
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19276a(File file) {
        if (file != null) {
            this.f19285f = file;
            return;
        }
        throw new NullPointerException("Cannot set null temp directory");
    }

    /* renamed from: c */
    private final FileOutputStream m19274c() {
        File file = this.f19285f;
        if (file != null) {
            try {
                File createTempFile = File.createTempFile("teleporter", ".tmp", file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                    this.f19281b = ParcelFileDescriptor.open(createTempFile, 268435456);
                    createTempFile.delete();
                    return fileOutputStream;
                } catch (FileNotFoundException unused) {
                    throw new IllegalStateException("Temporary file is somehow already deleted");
                }
            } catch (IOException e) {
                throw new IllegalStateException("Could not create temporary file", e);
            }
        } else {
            throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
        }
    }

    /* renamed from: a */
    private static void m19277a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("BitmapTeleporter", "Could not close stream", e);
        }
    }
}
