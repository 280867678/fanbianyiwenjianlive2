package tencent.p646u2;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p336k2.ArrayPool;
import tencent.p676v1.C5708a;

/* renamed from: tencent.u2.j */
/* loaded from: classes.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {

    /* renamed from: a */
    public final List<ImageHeaderParser> f21024a;

    /* renamed from: b */
    public final ResourceDecoder<ByteBuffer, GifDrawable> f21025b;

    /* renamed from: c */
    public final ArrayPool f21026c;

    public StreamGifDecoder(List<ImageHeaderParser> list, ResourceDecoder<ByteBuffer, GifDrawable> qVar, ArrayPool bVar) {
        this.f21024a = list;
        this.f21025b = qVar;
        this.f21026c = bVar;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<GifDrawable> mo3134a(InputStream inputStream, int i, int i2, Options oVar) {
        byte[] bArr;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream2.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f21025b.mo3134a(ByteBuffer.wrap(bArr), i, i2, oVar);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(InputStream inputStream, Options oVar) {
        return !((Boolean) oVar.m8492c(GifOptions.f21023b)).booleanValue() && C5708a.m2908Z(this.f21024a, inputStream, this.f21026c) == ImageHeaderParser.ImageType.GIF;
    }
}
