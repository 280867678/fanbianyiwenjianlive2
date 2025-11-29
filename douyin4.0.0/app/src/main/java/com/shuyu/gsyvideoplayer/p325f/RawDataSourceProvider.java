package com.shuyu.gsyvideoplayer.p325f;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import tv.danmaku.ijk.media.player.p359a.IMediaDataSource;

/* renamed from: com.shuyu.gsyvideoplayer.f.o */
/* loaded from: classes2.dex */
public class RawDataSourceProvider implements IMediaDataSource {

    /* renamed from: a */
    private AssetFileDescriptor f33962a;

    /* renamed from: b */
    private byte[] f33963b;

    public RawDataSourceProvider(AssetFileDescriptor assetFileDescriptor) {
        this.f33962a = assetFileDescriptor;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.IMediaDataSource
    /* renamed from: a */
    public int mo215a(long j, byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2 = this.f33963b;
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
        System.arraycopy(this.f33963b, (int) j, bArr, i, i2);
        return i2;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.IMediaDataSource
    /* renamed from: a */
    public long mo216a() throws IOException {
        long length = this.f33962a.getLength();
        if (this.f33963b == null) {
            this.f33963b = m5218a(this.f33962a.createInputStream());
        }
        return length;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.IMediaDataSource
    /* renamed from: b */
    public void mo214b() throws IOException {
        AssetFileDescriptor assetFileDescriptor = this.f33962a;
        if (assetFileDescriptor != null) {
            assetFileDescriptor.close();
        }
        this.f33962a = null;
        this.f33963b = null;
    }

    /* renamed from: a */
    private byte[] m5218a(InputStream inputStream) throws IOException {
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

    /* renamed from: a */
    public static RawDataSourceProvider m5219a(Context context, Uri uri) {
        try {
            return new RawDataSourceProvider(context.getApplicationContext().getContentResolver().openAssetFileDescriptor(uri, "r"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
