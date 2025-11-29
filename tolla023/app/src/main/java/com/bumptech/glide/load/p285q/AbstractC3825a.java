package com.bumptech.glide.load.p285q;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3569b;
import com.bumptech.glide.load.EnumC3616k;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p285q.p286d.AbstractC3861m;
import com.bumptech.glide.load.p285q.p286d.C3869n;
import com.bumptech.glide.load.p285q.p286d.C3877s;

/* renamed from: com.bumptech.glide.load.q.a */
/* loaded from: classes.dex */
public abstract class AbstractC3825a<T> implements AbstractC3617l<ImageDecoder.Source, T> {

    /* renamed from: a */
    final C3877s f14700a = C3877s.m14361b();

    /* renamed from: com.bumptech.glide.load.q.a$a */
    /* loaded from: classes.dex */
    public class C3826a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a */
        final /* synthetic */ int f14701a;

        /* renamed from: b */
        final /* synthetic */ int f14702b;

        /* renamed from: c */
        final /* synthetic */ boolean f14703c;

        /* renamed from: d */
        final /* synthetic */ EnumC3569b f14704d;

        /* renamed from: e */
        final /* synthetic */ AbstractC3861m f14705e;

        /* renamed from: f */
        final /* synthetic */ EnumC3616k f14706f;

        /* renamed from: com.bumptech.glide.load.q.a$a$a */
        /* loaded from: classes.dex */
        class C3827a implements ImageDecoder.OnPartialImageListener {
            C3827a() {
                C3826a.this = r1;
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        C3826a(int i, int i2, boolean z, EnumC3569b enumC3569b, AbstractC3861m abstractC3861m, EnumC3616k enumC3616k) {
            AbstractC3825a.this = r1;
            this.f14701a = i;
            this.f14702b = i2;
            this.f14703c = z;
            this.f14704d = enumC3569b;
            this.f14705e = abstractC3861m;
            this.f14706f = enumC3616k;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z = false;
            if (AbstractC3825a.this.f14700a.m14358e(this.f14701a, this.f14702b, this.f14703c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f14704d == EnumC3569b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C3827a());
            Size size = imageInfo.getSize();
            int i = this.f14701a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.f14702b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float mo14398b = this.f14705e.mo14398b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(size.getWidth() * mo14398b);
            int round2 = Math.round(size.getHeight() * mo14398b);
            if (Log.isLoggable("ImageDecoder", 2)) {
                Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + mo14398b);
            }
            imageDecoder.setTargetSize(round, round2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (this.f14706f == EnumC3616k.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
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
    protected abstract AbstractC3731v<T> mo14421c(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener);

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public final AbstractC3731v<T> mo14253b(ImageDecoder.Source source, int i, int i2, C3615j c3615j) {
        EnumC3569b enumC3569b = (EnumC3569b) c3615j.m14837b(C3869n.f14756a);
        AbstractC3861m abstractC3861m = (AbstractC3861m) c3615j.m14837b(AbstractC3861m.f14754h);
        C3612i<Boolean> c3612i = C3869n.f14760e;
        return mo14421c(source, i, i2, new C3826a(i, i2, c3615j.m14837b(c3612i) != null && ((Boolean) c3615j.m14837b(c3612i)).booleanValue(), enumC3569b, abstractC3861m, (EnumC3616k) c3615j.m14837b(C3869n.f14757b)));
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: e */
    public final boolean mo14254a(ImageDecoder.Source source, C3615j c3615j) {
        return true;
    }
}
