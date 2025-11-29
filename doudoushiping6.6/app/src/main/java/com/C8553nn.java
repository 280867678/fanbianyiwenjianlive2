package com;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import arm.f9;
import arm.k7;
import arm.l7;
import arm.n7;
import arm.o9;
import arm.rc;
import java.io.IOException;

/* compiled from: ۢۖۢۢۢۖۖۢۢۢۖۖۖۖۢۖۢۖۖۢۖۢۢۢۢۖۢۢۢۢ */
/* renamed from: com.nn */
/* loaded from: classes6.dex */
public class C8553nn<T> implements n7<T, Bitmap> {

    /* renamed from: d */
    public static final k7<Long> f27592d = new C7568hT("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C8546ng());

    /* renamed from: e */
    public static final k7<Integer> f27593e = new C7568hT("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C8547nh());

    /* renamed from: f */
    public static final C8551nl f27594f = new C8551nl();

    /* renamed from: a */
    public final rc.f<T> f27595a;

    /* renamed from: b */
    public final AbstractC3942cI f27596b;

    /* renamed from: c */
    public final C8551nl f27597c;

    public C8553nn(o9 o9Var, rc.f<T> fVar) {
        C8551nl nlVar = f27594f;
        this.f27596b = o9Var;
        this.f27595a = fVar;
        this.f27597c = nlVar;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public f9<Bitmap> m42152a(T t, int i, int i2, l7 l7Var) {
        long longValue = ((Long) l7Var.m44261a(f27592d)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) l7Var.m44261a(f27593e);
            if (num == null) {
                num = 2;
            }
            AbstractC2388aH aHVar = (AbstractC2388aH) l7Var.m44261a(AbstractC2388aH.f4496f);
            if (aHVar == null) {
                aHVar = AbstractC2388aH.f4495e;
            }
            AbstractC2388aH aHVar2 = aHVar;
            if (this.f27597c != null) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        this.f27595a.m42157a(mediaMetadataRetriever, t);
                        Bitmap a = m42153a(mediaMetadataRetriever, longValue, num.intValue(), i, i2, aHVar2);
                        mediaMetadataRetriever.release();
                        return C11209pF.m34235a(a, this.f27596b);
                    } catch (RuntimeException e) {
                        throw new IOException(e);
                    }
                } catch (Throwable th) {
                    mediaMetadataRetriever.release();
                    throw th;
                }
            } else {
                throw null;
            }
        } else {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
    }

    /* renamed from: a */
    public boolean m42151a(T t, l7 l7Var) {
        return true;
    }

    /* renamed from: a */
    public static Bitmap m42153a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC2388aH aHVar) {
        Bitmap bitmap = null;
        if (!(Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || aHVar == AbstractC2388aH.f4494d)) {
            try {
                int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (parseInt3 == 90 || parseInt3 == 270) {
                    parseInt2 = parseInt;
                    parseInt = parseInt2;
                }
                float b = aHVar.mo67804b(parseInt, parseInt2, i2, i3);
                bitmap = mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * b), Math.round(b * parseInt2));
            } catch (Throwable unused) {
                Log.isLoggable("VideoDecoder", 3);
            }
        }
        return bitmap == null ? mediaMetadataRetriever.getFrameAtTime(j, i) : bitmap;
    }
}
