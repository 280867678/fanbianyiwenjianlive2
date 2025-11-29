package com.bumptech.glide.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ContentLengthInputStream.java */
/* loaded from: classes.dex */
public final class c extends FilterInputStream {
    private static final String q0 = "ContentLengthStream";
    private static final int r0 = -1;
    private final long o0;
    private int p0;

    private c(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.o0 = j;
    }

    @NonNull
    public static InputStream a(@NonNull InputStream inputStream, @Nullable String str) {
        return a(inputStream, e(str));
    }

    private static int e(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                if (Log.isLoggable(q0, 3)) {
                    Log.d(q0, "failed to parse content length header: " + str, e);
                }
            }
        }
        return -1;
    }

    private int h(int i) throws IOException {
        if (i >= 0) {
            this.p0 += i;
        } else if (this.o0 - this.p0 > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.o0 + ", but read: " + this.p0);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.o0 - this.p0, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        h(read >= 0 ? 1 : -1);
        return read;
    }

    @NonNull
    public static InputStream a(@NonNull InputStream inputStream, long j) {
        return new c(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return h(super.read(bArr, i, i2));
    }
}
