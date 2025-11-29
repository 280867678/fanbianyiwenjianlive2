package com.shuyu.gsyvideoplayer.k;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import tv.danmaku.ijk.media.player.n.d;

/* compiled from: RawDataSourceProvider.java */
/* loaded from: classes2.dex */
public class o implements d {

    /* renamed from: a  reason: collision with root package name */
    private AssetFileDescriptor f9566a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f9567b;

    public o(AssetFileDescriptor assetFileDescriptor) {
        this.f9566a = assetFileDescriptor;
    }

    @Override // tv.danmaku.ijk.media.player.n.d
    public int a(long j, byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2 = this.f9567b;
        if (1 + j >= bArr2.length) {
            return -1;
        }
        if (i2 + j >= bArr2.length) {
            int length = (int) (bArr2.length - j);
            if (length > bArr.length) {
                length = bArr.length;
            }
            i2 = length - 1;
        }
        System.arraycopy(this.f9567b, (int) j, bArr, i, i2);
        return i2;
    }

    @Override // tv.danmaku.ijk.media.player.n.d
    public void close() throws IOException {
        AssetFileDescriptor assetFileDescriptor = this.f9566a;
        if (assetFileDescriptor != null) {
            assetFileDescriptor.close();
        }
        this.f9566a = null;
        this.f9567b = null;
    }

    @Override // tv.danmaku.ijk.media.player.n.d
    public long a() throws IOException {
        long length = this.f9566a.getLength();
        if (this.f9567b == null) {
            this.f9567b = a(this.f9566a.createInputStream());
        }
        return length;
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public static o a(Context context, Uri uri) {
        try {
            return new o(context.getApplicationContext().getContentResolver().openAssetFileDescriptor(uri, "r"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
