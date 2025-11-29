package com.bumptech.glide.load.p281q.p282d;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.c0 */
/* loaded from: classes.dex */
public class C3746c0<T> implements AbstractC3526l<T, Bitmap> {

    /* renamed from: a */
    public static final C3521i<Long> f14545a = C3521i.m16022a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C3747a());

    /* renamed from: b */
    public static final C3521i<Integer> f14546b = C3521i.m16022a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C3748b());

    /* renamed from: c */
    private static final C3752e f14547c = new C3752e();

    /* renamed from: d */
    private final AbstractC3753f<T> f14548d;

    /* renamed from: e */
    private final AbstractC3541e f14549e;

    /* renamed from: f */
    private final C3752e f14550f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$a */
    /* loaded from: classes.dex */
    public class C3747a implements C3521i.AbstractC3523b<Long> {

        /* renamed from: a */
        private final ByteBuffer f14551a = ByteBuffer.allocate(8);

        C3747a() {
        }

        @Override // com.bumptech.glide.load.C3521i.AbstractC3523b
        /* renamed from: b */
        public void mo13001a(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f14551a) {
                this.f14551a.position(0);
                messageDigest.update(this.f14551a.putLong(l.longValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.c0$b */
    /* loaded from: classes.dex */
    class C3748b implements C3521i.AbstractC3523b<Integer> {

        /* renamed from: a */
        private final ByteBuffer f14552a = ByteBuffer.allocate(4);

        C3748b() {
        }

        @Override // com.bumptech.glide.load.C3521i.AbstractC3523b
        /* renamed from: b */
        public void mo13001a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f14552a) {
                this.f14552a.position(0);
                messageDigest.update(this.f14552a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$c */
    /* loaded from: classes.dex */
    public static final class C3749c implements AbstractC3753f<AssetFileDescriptor> {
        private C3749c() {
        }

        /* synthetic */ C3749c(C3747a c3747a) {
            this();
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3746c0.AbstractC3753f
        /* renamed from: b */
        public void mo13361a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$d */
    /* loaded from: classes.dex */
    public static final class C3750d implements AbstractC3753f<ByteBuffer> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.q.d.c0$d$a */
        /* loaded from: classes.dex */
        public class C3751a extends MediaDataSource {

            /* renamed from: a */
            final /* synthetic */ ByteBuffer f14553a;

            C3751a(ByteBuffer byteBuffer) {
                this.f14553a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f14553a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.f14553a.limit()) {
                    return -1;
                }
                this.f14553a.position((int) j);
                int min = Math.min(i2, this.f14553a.remaining());
                this.f14553a.get(bArr, i, min);
                return min;
            }
        }

        C3750d() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3746c0.AbstractC3753f
        /* renamed from: b */
        public void mo13361a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new C3751a(byteBuffer));
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.c0$e */
    /* loaded from: classes.dex */
    static class C3752e {
        C3752e() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever mo13367a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$f */
    /* loaded from: classes.dex */
    public interface AbstractC3753f<T> {
        /* renamed from: a */
        void mo13361a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$g */
    /* loaded from: classes.dex */
    public static final class C3754g implements AbstractC3753f<ParcelFileDescriptor> {
        C3754g() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3746c0.AbstractC3753f
        /* renamed from: b */
        public void mo13361a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$h */
    /* loaded from: classes.dex */
    public static final class C3755h extends RuntimeException {
        C3755h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    C3746c0(AbstractC3541e abstractC3541e, AbstractC3753f<T> abstractC3753f) {
        this(abstractC3541e, abstractC3753f, f14547c);
    }

    C3746c0(AbstractC3541e abstractC3541e, AbstractC3753f<T> abstractC3753f, C3752e c3752e) {
        this.f14549e = abstractC3541e;
        this.f14548d = abstractC3753f;
        this.f14550f = c3752e;
    }

    /* renamed from: c */
    public static AbstractC3526l<AssetFileDescriptor, Bitmap> m16672c(AbstractC3541e abstractC3541e) {
        return new C3746c0(abstractC3541e, new C3749c(null));
    }

    /* renamed from: d */
    public static AbstractC3526l<ByteBuffer, Bitmap> m16673d(AbstractC3541e abstractC3541e) {
        return new C3746c0(abstractC3541e, new C3750d());
    }

    /* renamed from: e */
    private static Bitmap m16674e(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3770m abstractC3770m) {
        Bitmap m16676g = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || abstractC3770m == AbstractC3770m.f14573f) ? null : m16676g(mediaMetadataRetriever, j, i, i2, i3, abstractC3770m);
        if (m16676g == null) {
            m16676g = m16675f(mediaMetadataRetriever, j, i);
        }
        if (m16676g != null) {
            return m16676g;
        }
        throw new C3755h();
    }

    /* renamed from: f */
    private static Bitmap m16675f(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    @TargetApi(27)
    /* renamed from: g */
    private static Bitmap m16676g(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3770m abstractC3770m) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float mo13384b = abstractC3770m.mo13384b(parseInt, parseInt2, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * mo13384b), Math.round(mo13384b * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    /* renamed from: h */
    public static AbstractC3526l<ParcelFileDescriptor, Bitmap> m16677h(AbstractC3541e abstractC3541e) {
        return new C3746c0(abstractC3541e, new C3754g());
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: a */
    public boolean mo6924a(T t, C3524j c3524j) {
        return true;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: b */
    public AbstractC3640v<Bitmap> mo6925b(T t, int i, int i2, C3524j c3524j) {
        long longValue = ((Long) c3524j.mo13002b(f14545a)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
        Integer num = (Integer) c3524j.mo13002b(f14546b);
        if (num == null) {
            num = 2;
        }
        AbstractC3770m abstractC3770m = (AbstractC3770m) c3524j.mo13002b(AbstractC3770m.f14575h);
        if (abstractC3770m == null) {
            abstractC3770m = AbstractC3770m.f14574g;
        }
        AbstractC3770m abstractC3770m2 = abstractC3770m;
        MediaMetadataRetriever mo13367a = this.f14550f.mo13367a();
        try {
            this.f14548d.mo13361a(mo13367a, t);
            Bitmap m16674e = m16674e(mo13367a, longValue, num.intValue(), i, i2, abstractC3770m2);
            mo13367a.release();
            return C3757e.m16693d(m16674e, this.f14549e);
        } catch (Throwable th) {
            mo13367a.release();
            throw th;
        }
    }
}
