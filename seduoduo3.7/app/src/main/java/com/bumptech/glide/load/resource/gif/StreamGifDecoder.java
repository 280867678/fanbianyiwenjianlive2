package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {

    /* renamed from: a */
    public final List<ImageHeaderParser> f12105a;

    /* renamed from: b */
    public final ResourceDecoder<ByteBuffer, GifDrawable> f12106b;

    /* renamed from: c */
    public final ArrayPool f12107c;

    public StreamGifDecoder(List<ImageHeaderParser> list, ResourceDecoder<ByteBuffer, GifDrawable> resourceDecoder, ArrayPool arrayPool) {
        this.f12105a = list;
        this.f12106b = resourceDecoder;
        this.f12107c = arrayPool;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull InputStream inputStream, @NonNull Options options) throws IOException {
        return !((Boolean) options.m33019a(GifOptions.f12104b)).booleanValue() && ImageHeaderParserUtils.m33029b(this.f12105a, inputStream, this.f12107c) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<GifDrawable> mo32372a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options options) throws IOException {
        byte[] a = m32375a(inputStream);
        if (a == null) {
            return null;
        }
        return this.f12106b.mo32372a(ByteBuffer.wrap(a), i, i2, options);
    }

    /* renamed from: a */
    public static byte[] m32375a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(SKWinNTUtils.MEM_DECOMMIT);
        try {
            byte[] bArr = new byte[SKWinNTUtils.MEM_DECOMMIT];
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
