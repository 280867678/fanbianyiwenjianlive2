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
    private static final String f12599a = "ContentLengthStream";

    /* renamed from: b */
    private static final int f12600b = -1;

    /* renamed from: c */
    private final long f12601c;

    /* renamed from: d */
    private int f12602d;

    @NonNull
    /* renamed from: a */
    public static InputStream m24218a(@NonNull InputStream inputStream, @Nullable String str) {
        return m24219a(inputStream, m24217a(str));
    }

    @NonNull
    /* renamed from: a */
    public static InputStream m24219a(@NonNull InputStream inputStream, long j) {
        return new ContentLengthInputStream(inputStream, j);
    }

    /* renamed from: a */
    private static int m24217a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                if (Log.isLoggable(f12599a, 3)) {
                    Log.d(f12599a, "failed to parse content length header: " + str, e);
                }
            }
        }
        return -1;
    }

    private ContentLengthInputStream(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.f12601c = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f12601c - this.f12602d, this.in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        m24220a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return m24220a(super.read(bArr, i, i2));
    }

    /* renamed from: a */
    private int m24220a(int i) throws IOException {
        if (i >= 0) {
            this.f12602d += i;
        } else if (this.f12601c - this.f12602d > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f12601c + ", but read: " + this.f12602d);
        }
        return i;
    }
}
