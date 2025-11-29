package com;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* compiled from: ۖۢۖۢۢۖۢۢۢۖۖۢۖۖۖۖۢۢۢۢۢۖۖۖۖۢۢۢۖۖ */
/* renamed from: com.kS */
/* loaded from: classes6.dex */
public class C7996kS implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a */
    public final /* synthetic */ int f26098a;

    /* renamed from: b */
    public final /* synthetic */ int f26099b;

    /* renamed from: c */
    public final /* synthetic */ boolean f26100c;

    /* renamed from: d */
    public final /* synthetic */ EnumC4592ej f26101d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC2388aH f26102e;

    /* renamed from: f */
    public final /* synthetic */ EnumC7967jq f26103f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC7997kT f26104g;

    public C7996kS(AbstractC7997kT kTVar, int i, int i2, boolean z, EnumC4592ej ejVar, AbstractC2388aH aHVar, EnumC7967jq jqVar) {
        this.f26104g = kTVar;
        this.f26098a = i;
        this.f26099b = i2;
        this.f26100c = z;
        this.f26101d = ejVar;
        this.f26102e = aHVar;
        this.f26103f = jqVar;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    @SuppressLint({"Override"})
    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ColorSpace.Named named;
        boolean z = false;
        if (this.f26104g.f26105a.m55171a(this.f26098a, this.f26099b, this.f26100c, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f26101d == EnumC4592ej.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C7995kR(this));
        Size size = imageInfo.getSize();
        int i = this.f26098a;
        if (i == Integer.MIN_VALUE) {
            i = size.getWidth();
        }
        int i2 = this.f26099b;
        if (i2 == Integer.MIN_VALUE) {
            i2 = size.getHeight();
        }
        float b = this.f26102e.mo67804b(size.getWidth(), size.getHeight(), i, i2);
        int round = Math.round(size.getWidth() * b);
        int round2 = Math.round(b * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(round, round2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            if (this.f26103f == EnumC7967jq.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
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
