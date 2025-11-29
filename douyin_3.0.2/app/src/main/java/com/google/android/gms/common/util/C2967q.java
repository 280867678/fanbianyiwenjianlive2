package com.google.android.gms.common.util;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

@ShowFirstParty
@KeepForSdk
@Deprecated
/* renamed from: com.google.android.gms.common.util.q */
/* loaded from: classes.dex */
public final class C2967q {
    private C2967q() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m18423a(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m18424a(@Nullable ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18417a(byte[] bArr) {
        if (bArr.length > 1) {
            if ((((bArr[1] & 255) << 8) | (bArr[0] & 255)) == 35615) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static long m18421a(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m18420a(inputStream, outputStream, false);
    }

    @Deprecated
    /* renamed from: a */
    private static long m18420a(InputStream inputStream, OutputStream outputStream, boolean z) throws IOException {
        return m18419a(inputStream, outputStream, z, 1024);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static long m18419a(InputStream inputStream, OutputStream outputStream, boolean z, int i) throws IOException {
        byte[] bArr = new byte[i];
        long j = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr, 0, i);
                if (read == -1) {
                    break;
                }
                j += read;
                outputStream.write(bArr, 0, read);
            } finally {
                if (z) {
                    m18423a((Closeable) inputStream);
                    m18423a(outputStream);
                }
            }
        }
        return j;
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static byte[] m18422a(InputStream inputStream) throws IOException {
        return m18418a(inputStream, true);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static byte[] m18418a(InputStream inputStream, boolean z) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m18420a(inputStream, byteArrayOutputStream, z);
        return byteArrayOutputStream.toByteArray();
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: b */
    public static byte[] m18416b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C2793aa.m19050a(inputStream);
        C2793aa.m19050a(byteArrayOutputStream);
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
