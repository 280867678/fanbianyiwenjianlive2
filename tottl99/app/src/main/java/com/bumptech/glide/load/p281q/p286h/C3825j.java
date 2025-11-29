package com.bumptech.glide.load.p281q.p286h;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3511f;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.h.j */
/* loaded from: classes.dex */
public class C3825j implements AbstractC3526l<InputStream, C3813c> {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14683a;

    /* renamed from: b */
    private final AbstractC3526l<ByteBuffer, C3813c> f14684b;

    /* renamed from: c */
    private final AbstractC3536b f14685c;

    public C3825j(List<ImageHeaderParser> list, AbstractC3526l<ByteBuffer, C3813c> abstractC3526l, AbstractC3536b abstractC3536b) {
        this.f14683a = list;
        this.f14684b = abstractC3526l;
        this.f14685c = abstractC3536b;
    }

    /* renamed from: e */
    private static byte[] m16935e(InputStream inputStream) {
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

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<C3813c> mo6925b(InputStream inputStream, int i, int i2, C3524j c3524j) {
        byte[] m16935e = m16935e(inputStream);
        if (m16935e == null) {
            return null;
        }
        return this.f14684b.mo6925b(ByteBuffer.wrap(m16935e), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(InputStream inputStream, C3524j c3524j) {
        return !((Boolean) c3524j.mo13002b(C3824i.f14682b)).booleanValue() && C3511f.m16011e(this.f14683a, inputStream, this.f14685c) == ImageHeaderParser.ImageType.GIF;
    }
}
