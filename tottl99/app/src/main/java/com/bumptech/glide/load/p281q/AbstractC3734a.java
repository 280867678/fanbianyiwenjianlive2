package com.bumptech.glide.load.p281q;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3478b;
import com.bumptech.glide.load.EnumC3525k;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p281q.p282d.AbstractC3770m;
import com.bumptech.glide.load.p281q.p282d.C3778n;
import com.bumptech.glide.load.p281q.p282d.C3786s;

/* renamed from: com.bumptech.glide.load.q.a */
/* loaded from: classes.dex */
public abstract class AbstractC3734a<T> implements AbstractC3526l<ImageDecoder.Source, T> {

    /* renamed from: a */
    final C3786s f14521a = C3786s.m16787b();

    /* renamed from: com.bumptech.glide.load.q.a$a */
    /* loaded from: classes.dex */
    public class C3735a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a */
        final /* synthetic */ int f14522a;

        /* renamed from: b */
        final /* synthetic */ int f14523b;

        /* renamed from: c */
        final /* synthetic */ boolean f14524c;

        /* renamed from: d */
        final /* synthetic */ EnumC3478b f14525d;

        /* renamed from: e */
        final /* synthetic */ AbstractC3770m f14526e;

        /* renamed from: f */
        final /* synthetic */ EnumC3525k f14527f;

        /* renamed from: com.bumptech.glide.load.q.a$a$a */
        /* loaded from: classes.dex */
        class C3736a implements ImageDecoder.OnPartialImageListener {
            C3736a() {
                C3735a.this = r1;
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        C3735a(int i, int i2, boolean z, EnumC3478b enumC3478b, AbstractC3770m abstractC3770m, EnumC3525k enumC3525k) {
            AbstractC3734a.this = r1;
            this.f14522a = i;
            this.f14523b = i2;
            this.f14524c = z;
            this.f14525d = enumC3478b;
            this.f14526e = abstractC3770m;
            this.f14527f = enumC3525k;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z = false;
            if (AbstractC3734a.this.f14521a.mo13392e(this.f14522a, this.f14523b, this.f14524c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f14525d == EnumC3478b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C3736a());
            Size size = imageInfo.getSize();
            int i = this.f14522a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.f14523b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float mo13384b = this.f14526e.mo13384b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(size.getWidth() * mo13384b);
            int round2 = Math.round(size.getHeight() * mo13384b);
            if (Log.isLoggable("ImageDecoder", 2)) {
                Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + mo13384b);
            }
            imageDecoder.setTargetSize(round, round2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (this.f14527f == EnumC3525k.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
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
    protected abstract AbstractC3640v<T> mo13343c(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener);

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public final AbstractC3640v<T> mo6925b(ImageDecoder.Source source, int i, int i2, C3524j c3524j) {
        EnumC3478b enumC3478b = (EnumC3478b) c3524j.mo13002b(C3778n.f14577a);
        AbstractC3770m abstractC3770m = (AbstractC3770m) c3524j.mo13002b(AbstractC3770m.f14575h);
        C3521i<Boolean> c3521i = C3778n.f14581e;
        return mo13343c(source, i, i2, new C3735a(i, i2, c3524j.mo13002b(c3521i) != null && ((Boolean) c3524j.mo13002b(c3521i)).booleanValue(), enumC3478b, abstractC3770m, (EnumC3525k) c3524j.mo13002b(C3778n.f14578b)));
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: e */
    public final boolean mo6924a(ImageDecoder.Source source, C3524j c3524j) {
        return true;
    }
}
