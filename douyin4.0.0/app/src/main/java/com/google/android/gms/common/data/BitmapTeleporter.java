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
import com.google.android.gms.common.internal.safeparcel.C3253a;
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
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new C3132m();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21306a;
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: b */
    private ParcelFileDescriptor f21307b;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: c */
    private final int f21308c;

    /* renamed from: d */
    private Bitmap f21309d;

    /* renamed from: e */
    private boolean f21310e;

    /* renamed from: f */
    private File f21311f;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public BitmapTeleporter(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) ParcelFileDescriptor parcelFileDescriptor, @SafeParcelable.Param(m21351id = 3) int i2) {
        this.f21306a = i;
        this.f21307b = parcelFileDescriptor;
        this.f21308c = i2;
        this.f21309d = null;
        this.f21310e = false;
    }

    @KeepForSdk
    public BitmapTeleporter(Bitmap bitmap) {
        this.f21306a = 1;
        this.f21307b = null;
        this.f21308c = 0;
        this.f21309d = bitmap;
        this.f21310e = true;
    }

    /* JADX WARN: Finally extract failed */
    @KeepForSdk
    /* renamed from: a */
    public Bitmap m21863a() {
        if (!this.f21310e) {
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.f21307b));
            try {
                try {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    int readInt = dataInputStream.readInt();
                    int readInt2 = dataInputStream.readInt();
                    Bitmap.Config valueOf = Bitmap.Config.valueOf(dataInputStream.readUTF());
                    dataInputStream.read(bArr);
                    m21862a(dataInputStream);
                    ByteBuffer wrap = ByteBuffer.wrap(bArr);
                    Bitmap createBitmap = Bitmap.createBitmap(readInt, readInt2, valueOf);
                    createBitmap.copyPixelsFromBuffer(wrap);
                    this.f21309d = createBitmap;
                    this.f21310e = true;
                } catch (IOException e) {
                    throw new IllegalStateException("Could not read from parcel file descriptor", e);
                }
            } catch (Throwable th) {
                m21862a(dataInputStream);
                throw th;
            }
        }
        return this.f21309d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.f21307b == null) {
            Bitmap bitmap = this.f21309d;
            ByteBuffer allocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(allocate);
            byte[] array = allocate.array();
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(m21859c()));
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
                m21862a(dataOutputStream);
            }
        }
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21306a);
        C3253a.m21338a(parcel, 2, (Parcelable) this.f21307b, i | 1, false);
        C3253a.m21343a(parcel, 3, this.f21308c);
        C3253a.m21348a(parcel, a);
        this.f21307b = null;
    }

    @KeepForSdk
    /* renamed from: b */
    public void m21860b() {
        if (!this.f21310e) {
            try {
                this.f21307b.close();
            } catch (IOException e) {
                Log.w("BitmapTeleporter", "Could not close PFD", e);
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21861a(File file) {
        if (file != null) {
            this.f21311f = file;
            return;
        }
        throw new NullPointerException("Cannot set null temp directory");
    }

    /* renamed from: c */
    private final FileOutputStream m21859c() {
        File file = this.f21311f;
        if (file != null) {
            try {
                File createTempFile = File.createTempFile("teleporter", ".tmp", file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                    this.f21307b = ParcelFileDescriptor.open(createTempFile, 268435456);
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
    private static void m21862a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("BitmapTeleporter", "Could not close stream", e);
        }
    }
}
