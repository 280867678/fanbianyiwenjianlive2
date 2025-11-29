package com.bumptech.glide.load.p280q.p285h;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3529f;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.h.j */
/* loaded from: classes.dex */
public class C3843j implements AbstractC3544l<InputStream, C3831c> {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14689a;

    /* renamed from: b */
    private final AbstractC3544l<ByteBuffer, C3831c> f14690b;

    /* renamed from: c */
    private final AbstractC3554b f14691c;

    public C3843j(List<ImageHeaderParser> list, AbstractC3544l<ByteBuffer, C3831c> abstractC3544l, AbstractC3554b abstractC3554b) {
        this.f14689a = list;
        this.f14690b = abstractC3544l;
        this.f14691c = abstractC3554b;
    }

    /* renamed from: e */
    private static byte[] m13339e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<C3831c> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        byte[] m13339e = m13339e(inputStream);
        if (m13339e == null) {
            return null;
        }
        return this.f14690b.mo13342b(ByteBuffer.wrap(m13339e), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        return !((Boolean) c3542j.m13926b(C3842i.f14688b)).booleanValue() && C3529f.m13938e(this.f14689a, inputStream, this.f14691c) == ImageHeaderParser.ImageType.GIF;
    }
}
