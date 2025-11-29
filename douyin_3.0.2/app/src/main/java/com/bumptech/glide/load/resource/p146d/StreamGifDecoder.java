package com.bumptech.glide.load.resource.p146d;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.d.j */
/* loaded from: classes.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {

    /* renamed from: a */
    private static final String f12315a = "StreamGifDecoder";

    /* renamed from: b */
    private final List<ImageHeaderParser> f12316b;

    /* renamed from: c */
    private final ResourceDecoder<ByteBuffer, GifDrawable> f12317c;

    /* renamed from: d */
    private final ArrayPool f12318d;

    public StreamGifDecoder(List<ImageHeaderParser> list, ResourceDecoder<ByteBuffer, GifDrawable> gVar, ArrayPool bVar) {
        this.f12316b = list;
        this.f12317c = gVar;
        this.f12318d = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull InputStream inputStream, @NonNull Options fVar) throws IOException {
        return !((Boolean) fVar.m24791a(GifOptions.f12314b)).booleanValue() && ImageHeaderParserUtils.m25271a(this.f12316b, inputStream, this.f12318d) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<GifDrawable> mo24533a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options fVar) throws IOException {
        byte[] a = m24536a(inputStream);
        if (a == null) {
            return null;
        }
        return this.f12317c.mo24533a(ByteBuffer.wrap(a), i, i2, fVar);
    }

    /* renamed from: a */
    private static byte[] m24536a(InputStream inputStream) {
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
            if (!Log.isLoggable(f12315a, 5)) {
                return null;
            }
            Log.w(f12315a, "Error reading data from stream", e);
            return null;
        }
    }
}
