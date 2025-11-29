package com.bumptech.glide.load.p285q.p290h;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3602f;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.h.j */
/* loaded from: classes.dex */
public class C3916j implements AbstractC3617l<InputStream, C3904c> {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14862a;

    /* renamed from: b */
    private final AbstractC3617l<ByteBuffer, C3904c> f14863b;

    /* renamed from: c */
    private final AbstractC3627b f14864c;

    public C3916j(List<ImageHeaderParser> list, AbstractC3617l<ByteBuffer, C3904c> abstractC3617l, AbstractC3627b abstractC3627b) {
        this.f14862a = list;
        this.f14863b = abstractC3617l;
        this.f14864c = abstractC3627b;
    }

    /* renamed from: e */
    private static byte[] m14250e(InputStream inputStream) {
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

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<C3904c> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        byte[] m14250e = m14250e(inputStream);
        if (m14250e == null) {
            return null;
        }
        return this.f14863b.mo14253b(ByteBuffer.wrap(m14250e), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        return !((Boolean) c3615j.m14837b(C3915i.f14861b)).booleanValue() && C3602f.m14849e(this.f14862a, inputStream, this.f14864c) == ImageHeaderParser.ImageType.GIF;
    }
}
