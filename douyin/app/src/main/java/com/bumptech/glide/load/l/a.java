package com.bumptech.glide.load.l;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.u;
import java.io.IOException;

/* compiled from: ImageDecoderResourceDecoder.java */
@RequiresApi(api = 28)
/* loaded from: classes.dex */
public abstract class a<T> implements g<ImageDecoder.Source, T> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4018b = "ImageDecoder";

    /* renamed from: a  reason: collision with root package name */
    final u f4019a = u.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageDecoderResourceDecoder.java */
    /* renamed from: com.bumptech.glide.load.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0153a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4020a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4021b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f4022c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DecodeFormat f4023d;
        final /* synthetic */ DownsampleStrategy e;
        final /* synthetic */ PreferredColorSpace f;

        /* compiled from: ImageDecoderResourceDecoder.java */
        /* renamed from: com.bumptech.glide.load.l.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0154a implements ImageDecoder.OnPartialImageListener {
            C0154a() {
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        C0153a(int i, int i2, boolean z, DecodeFormat decodeFormat, DownsampleStrategy downsampleStrategy, PreferredColorSpace preferredColorSpace) {
            this.f4020a = i;
            this.f4021b = i2;
            this.f4022c = z;
            this.f4023d = decodeFormat;
            this.e = downsampleStrategy;
            this.f = preferredColorSpace;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            boolean z = true;
            if (a.this.f4019a.a(this.f4020a, this.f4021b, this.f4022c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f4023d == DecodeFormat.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C0154a());
            Size size = imageInfo.getSize();
            int i = this.f4020a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.f4021b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float b2 = this.e.b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(size.getWidth() * b2);
            int round2 = Math.round(size.getHeight() * b2);
            if (Log.isLoggable(a.f4018b, 2)) {
                Log.v(a.f4018b, "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + b2);
            }
            imageDecoder.setTargetSize(round, round2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (this.f != PreferredColorSpace.DISPLAY_P3 || imageInfo.getColorSpace() == null || !imageInfo.getColorSpace().isWideGamut()) {
                    z = false;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(z ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i3 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    protected abstract com.bumptech.glide.load.engine.u<T> a(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) throws IOException;

    public final boolean a(@NonNull ImageDecoder.Source source, @NonNull f fVar) {
        return true;
    }

    @Nullable
    public final com.bumptech.glide.load.engine.u<T> a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull f fVar) throws IOException {
        return a(source, i, i2, new C0153a(i, i2, fVar.a(o.k) != null && ((Boolean) fVar.a(o.k)).booleanValue(), (DecodeFormat) fVar.a(o.g), (DownsampleStrategy) fVar.a(DownsampleStrategy.h), (PreferredColorSpace) fVar.a(o.h)));
    }
}
