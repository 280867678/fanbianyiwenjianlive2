package com.bumptech.glide.load.p252d.p257e;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.d.e.j */
/* loaded from: classes.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14326a;

    /* renamed from: b */
    private final ResourceDecoder<ByteBuffer, GifDrawable> f14327b;

    /* renamed from: c */
    private final ArrayPool f14328c;

    public StreamGifDecoder(List<ImageHeaderParser> list, ResourceDecoder<ByteBuffer, GifDrawable> kVar, ArrayPool bVar) {
        this.f14326a = list;
        this.f14327b = kVar;
        this.f14328c = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(InputStream inputStream, Options jVar) throws IOException {
        return !((Boolean) jVar.m10479a(GifOptions.f14325b)).booleanValue() && ImageHeaderParserUtils.m10490a(this.f14326a, inputStream, this.f14328c) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<GifDrawable> mo10475a(InputStream inputStream, int i, int i2, Options jVar) throws IOException {
        byte[] a = m10500a(inputStream);
        if (a == null) {
            return null;
        }
        return this.f14327b.mo10475a(ByteBuffer.wrap(a), i, i2, jVar);
    }

    /* renamed from: a */
    private static byte[] m10500a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e);
            return null;
        }
    }
}
