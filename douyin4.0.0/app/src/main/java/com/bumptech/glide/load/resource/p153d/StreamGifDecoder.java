package com.bumptech.glide.load.resource.p153d;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.d.j */
/* loaded from: classes.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {

    /* renamed from: a */
    private static final String f14059a = "StreamGifDecoder";

    /* renamed from: b */
    private final List<ImageHeaderParser> f14060b;

    /* renamed from: c */
    private final ResourceDecoder<ByteBuffer, GifDrawable> f14061c;

    /* renamed from: d */
    private final ArrayPool f14062d;

    public StreamGifDecoder(List<ImageHeaderParser> list, ResourceDecoder<ByteBuffer, GifDrawable> gVar, ArrayPool bVar) {
        this.f14060b = list;
        this.f14061c = gVar;
        this.f14062d = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull InputStream inputStream, @NonNull Options fVar) throws IOException {
        return !((Boolean) fVar.m27924a(GifOptions.f14058b)).booleanValue() && ImageHeaderParserUtils.m28404a(this.f14060b, inputStream, this.f14062d) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<GifDrawable> mo27666a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options fVar) throws IOException {
        byte[] a = m27669a(inputStream);
        if (a == null) {
            return null;
        }
        return this.f14061c.mo27666a(ByteBuffer.wrap(a), i, i2, fVar);
    }

    /* renamed from: a */
    private static byte[] m27669a(InputStream inputStream) {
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
            if (!Log.isLoggable(f14059a, 5)) {
                return null;
            }
            Log.w(f14059a, "Error reading data from stream", e);
            return null;
        }
    }
}
