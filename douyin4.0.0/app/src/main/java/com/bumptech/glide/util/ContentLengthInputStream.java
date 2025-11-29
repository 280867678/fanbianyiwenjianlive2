package com.bumptech.glide.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.util.c */
/* loaded from: classes.dex */
public final class ContentLengthInputStream extends FilterInputStream {

    /* renamed from: a */
    private static final String f14343a = "ContentLengthStream";

    /* renamed from: b */
    private static final int f14344b = -1;

    /* renamed from: c */
    private final long f14345c;

    /* renamed from: d */
    private int f14346d;

    @NonNull
    /* renamed from: a */
    public static InputStream m27351a(@NonNull InputStream inputStream, @Nullable String str) {
        return m27352a(inputStream, m27350a(str));
    }

    @NonNull
    /* renamed from: a */
    public static InputStream m27352a(@NonNull InputStream inputStream, long j) {
        return new ContentLengthInputStream(inputStream, j);
    }

    /* renamed from: a */
    private static int m27350a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                if (Log.isLoggable(f14343a, 3)) {
                    Log.d(f14343a, "failed to parse content length header: " + str, e);
                }
            }
        }
        return -1;
    }

    private ContentLengthInputStream(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.f14345c = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f14345c - this.f14346d, this.in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        m27353a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return m27353a(super.read(bArr, i, i2));
    }

    /* renamed from: a */
    private int m27353a(int i) throws IOException {
        if (i >= 0) {
            this.f14346d += i;
        } else if (this.f14345c - this.f14346d > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f14345c + ", but read: " + this.f14346d);
        }
        return i;
    }
}
