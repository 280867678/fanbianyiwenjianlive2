package tencent.p491p2;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import tencent.p212g2.DecodeFormat;
import tencent.p212g2.Option;
import tencent.p212g2.Options;
import tencent.p212g2.PreferredColorSpace;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p522q2.BitmapImageDecoderResourceDecoder;
import tencent.p522q2.BitmapResource;
import tencent.p522q2.DownsampleStrategy;
import tencent.p522q2.Downsampler;
import tencent.p522q2.HardwareConfigState;
import tencent.p583s1.outline;

/* renamed from: tencent.p2.a */
/* loaded from: classes.dex */
public abstract class ImageDecoderResourceDecoder<T> implements ResourceDecoder<ImageDecoder.Source, T> {

    /* renamed from: a */
    public final HardwareConfigState f16876a = HardwareConfigState.m4746a();

    /* compiled from: ImageDecoderResourceDecoder.java */
    /* renamed from: tencent.p2.a$a */
    /* loaded from: classes.dex */
    public class C4265a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a */
        public final /* synthetic */ int f16877a;

        /* renamed from: b */
        public final /* synthetic */ int f16878b;

        /* renamed from: c */
        public final /* synthetic */ boolean f16879c;

        /* renamed from: d */
        public final /* synthetic */ DecodeFormat f16880d;

        /* renamed from: e */
        public final /* synthetic */ DownsampleStrategy f16881e;

        /* renamed from: f */
        public final /* synthetic */ PreferredColorSpace f16882f;

        /* compiled from: ImageDecoderResourceDecoder.java */
        /* renamed from: tencent.p2.a$a$a */
        /* loaded from: classes.dex */
        public class C4266a implements ImageDecoder.OnPartialImageListener {
            public C4266a(C4265a aVar) {
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        public C4265a(int i, int i2, boolean z, DecodeFormat bVar, DownsampleStrategy mVar, PreferredColorSpace pVar) {
            this.f16877a = i;
            this.f16878b = i2;
            this.f16879c = z;
            this.f16880d = bVar;
            this.f16881e = mVar;
            this.f16882f = pVar;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            boolean z = false;
            if (ImageDecoderResourceDecoder.this.f16876a.m4745b(this.f16877a, this.f16878b, this.f16879c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f16880d == DecodeFormat.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C4266a(this));
            Size size = imageInfo.getSize();
            int i = this.f16877a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.f16878b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float b = this.f16881e.mo4765b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(size.getWidth() * b);
            int round2 = Math.round(size.getHeight() * b);
            if (Log.isLoggable("ImageDecoder", 2)) {
                StringBuilder T = outline.m3646T("Resizing from [");
                T.append(size.getWidth());
                T.append("x");
                T.append(size.getHeight());
                T.append("] to [");
                T.append(round);
                T.append("x");
                T.append(round2);
                T.append("] scaleFactor: ");
                T.append(b);
                Log.v("ImageDecoder", T.toString());
            }
            imageDecoder.setTargetSize(round, round2);
            if (Build.VERSION.SDK_INT >= 28) {
                if (this.f16882f == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z = true;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(z ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
                return;
            }
            imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        }
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(ImageDecoder.Source source, Options oVar) {
        return true;
    }

    /* renamed from: c */
    public final Resource<T> mo3134a(ImageDecoder.Source source, int i, int i2, Options oVar) {
        DecodeFormat bVar = (DecodeFormat) oVar.m8492c(Downsampler.f17603f);
        DownsampleStrategy mVar = (DownsampleStrategy) oVar.m8492c(DownsampleStrategy.f17598f);
        Option<Boolean> nVar = Downsampler.f17606i;
        boolean z = oVar.m8492c(nVar) != null && ((Boolean) oVar.m8492c(nVar)).booleanValue();
        BitmapImageDecoderResourceDecoder dVar = (BitmapImageDecoderResourceDecoder) this;
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new C4265a(i, i2, z, bVar, mVar, (PreferredColorSpace) oVar.m8492c(Downsampler.f17604g)));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            StringBuilder T = outline.m3646T("Decoded [");
            T.append(decodeBitmap.getWidth());
            T.append("x");
            T.append(decodeBitmap.getHeight());
            T.append("] for [");
            T.append(i);
            T.append("x");
            T.append(i2);
            T.append("]");
            Log.v("BitmapImageDecoder", T.toString());
        }
        return new BitmapResource(decodeBitmap, dVar.f17571b);
    }
}
