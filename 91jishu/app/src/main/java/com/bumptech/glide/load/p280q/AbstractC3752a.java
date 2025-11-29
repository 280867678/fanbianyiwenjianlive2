package com.bumptech.glide.load.p280q;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3496b;
import com.bumptech.glide.load.EnumC3543k;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p280q.p281d.AbstractC3788m;
import com.bumptech.glide.load.p280q.p281d.C3796n;
import com.bumptech.glide.load.p280q.p281d.C3804s;

/* renamed from: com.bumptech.glide.load.q.a */
/* loaded from: classes.dex */
public abstract class AbstractC3752a<T> implements AbstractC3544l<ImageDecoder.Source, T> {

    /* renamed from: a */
    final C3804s f14527a = C3804s.m13450b();

    /* renamed from: com.bumptech.glide.load.q.a$a */
    /* loaded from: classes.dex */
    public class C3753a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a */
        final /* synthetic */ int f14528a;

        /* renamed from: b */
        final /* synthetic */ int f14529b;

        /* renamed from: c */
        final /* synthetic */ boolean f14530c;

        /* renamed from: d */
        final /* synthetic */ EnumC3496b f14531d;

        /* renamed from: e */
        final /* synthetic */ AbstractC3788m f14532e;

        /* renamed from: f */
        final /* synthetic */ EnumC3543k f14533f;

        /* renamed from: com.bumptech.glide.load.q.a$a$a */
        /* loaded from: classes.dex */
        class C3754a implements ImageDecoder.OnPartialImageListener {
            C3754a() {
                C3753a.this = r1;
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        C3753a(int i, int i2, boolean z, EnumC3496b enumC3496b, AbstractC3788m abstractC3788m, EnumC3543k enumC3543k) {
            AbstractC3752a.this = r1;
            this.f14528a = i;
            this.f14529b = i2;
            this.f14530c = z;
            this.f14531d = enumC3496b;
            this.f14532e = abstractC3788m;
            this.f14533f = enumC3543k;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z = false;
            if (AbstractC3752a.this.f14527a.m13447e(this.f14528a, this.f14529b, this.f14530c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f14531d == EnumC3496b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C3754a());
            Size size = imageInfo.getSize();
            int i = this.f14528a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.f14529b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float mo13487b = this.f14532e.mo13487b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(size.getWidth() * mo13487b);
            int round2 = Math.round(size.getHeight() * mo13487b);
            if (Log.isLoggable("ImageDecoder", 2)) {
                Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + mo13487b);
            }
            imageDecoder.setTargetSize(round, round2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (this.f14533f == EnumC3543k.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z = true;
                }
                if (z) {
                    named = ColorSpace.Named.DISPLAY_P3;
                    imageDecoder.setTargetColorSpace(ColorSpace.get(named));
                }
            } else if (i3 < 26) {
                return;
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }

    /* renamed from: c */
    protected abstract AbstractC3658v<T> mo13510c(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener);

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public final AbstractC3658v<T> mo13342b(ImageDecoder.Source source, int i, int i2, C3542j c3542j) {
        EnumC3496b enumC3496b = (EnumC3496b) c3542j.m13926b(C3796n.f14583a);
        AbstractC3788m abstractC3788m = (AbstractC3788m) c3542j.m13926b(AbstractC3788m.f14581h);
        C3539i<Boolean> c3539i = C3796n.f14587e;
        return mo13510c(source, i, i2, new C3753a(i, i2, c3542j.m13926b(c3539i) != null && ((Boolean) c3542j.m13926b(c3539i)).booleanValue(), enumC3496b, abstractC3788m, (EnumC3543k) c3542j.m13926b(C3796n.f14584b)));
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: e */
    public final boolean mo13343a(ImageDecoder.Source source, C3542j c3542j) {
        return true;
    }
}
