package com.bumptech.glide.load.p280q.p281d;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.c0 */
/* loaded from: classes.dex */
public class C3764c0<T> implements AbstractC3544l<T, Bitmap> {

    /* renamed from: a */
    public static final C3539i<Long> f14551a = C3539i.m13933a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C3765a());

    /* renamed from: b */
    public static final C3539i<Integer> f14552b = C3539i.m13933a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C3766b());

    /* renamed from: c */
    private static final C3770e f14553c = new C3770e();

    /* renamed from: d */
    private final AbstractC3771f<T> f14554d;

    /* renamed from: e */
    private final AbstractC3559e f14555e;

    /* renamed from: f */
    private final C3770e f14556f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$a */
    /* loaded from: classes.dex */
    public class C3765a implements C3539i.AbstractC3541b<Long> {

        /* renamed from: a */
        private final ByteBuffer f14557a = ByteBuffer.allocate(8);

        C3765a() {
        }

        @Override // com.bumptech.glide.load.C3539i.AbstractC3541b
        /* renamed from: b */
        public void mo13517a(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f14557a) {
                this.f14557a.position(0);
                messageDigest.update(this.f14557a.putLong(l.longValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.c0$b */
    /* loaded from: classes.dex */
    class C3766b implements C3539i.AbstractC3541b<Integer> {

        /* renamed from: a */
        private final ByteBuffer f14558a = ByteBuffer.allocate(4);

        C3766b() {
        }

        @Override // com.bumptech.glide.load.C3539i.AbstractC3541b
        /* renamed from: b */
        public void mo13517a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f14558a) {
                this.f14558a.position(0);
                messageDigest.update(this.f14558a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$c */
    /* loaded from: classes.dex */
    public static final class C3767c implements AbstractC3771f<AssetFileDescriptor> {
        private C3767c() {
        }

        /* synthetic */ C3767c(C3765a c3765a) {
            this();
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3764c0.AbstractC3771f
        /* renamed from: b */
        public void mo13512a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$d */
    /* loaded from: classes.dex */
    public static final class C3768d implements AbstractC3771f<ByteBuffer> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.q.d.c0$d$a */
        /* loaded from: classes.dex */
        public class C3769a extends MediaDataSource {

            /* renamed from: a */
            final /* synthetic */ ByteBuffer f14559a;

            C3769a(ByteBuffer byteBuffer) {
                this.f14559a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f14559a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.f14559a.limit()) {
                    return -1;
                }
                this.f14559a.position((int) j);
                int min = Math.min(i2, this.f14559a.remaining());
                this.f14559a.get(bArr, i, min);
                return min;
            }
        }

        C3768d() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3764c0.AbstractC3771f
        /* renamed from: b */
        public void mo13512a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new C3769a(byteBuffer));
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.c0$e */
    /* loaded from: classes.dex */
    static class C3770e {
        C3770e() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever m13513a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$f */
    /* loaded from: classes.dex */
    public interface AbstractC3771f<T> {
        /* renamed from: a */
        void mo13512a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$g */
    /* loaded from: classes.dex */
    public static final class C3772g implements AbstractC3771f<ParcelFileDescriptor> {
        C3772g() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3764c0.AbstractC3771f
        /* renamed from: b */
        public void mo13512a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$h */
    /* loaded from: classes.dex */
    public static final class C3773h extends RuntimeException {
        C3773h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    C3764c0(AbstractC3559e abstractC3559e, AbstractC3771f<T> abstractC3771f) {
        this(abstractC3559e, abstractC3771f, f14553c);
    }

    C3764c0(AbstractC3559e abstractC3559e, AbstractC3771f<T> abstractC3771f, C3770e c3770e) {
        this.f14555e = abstractC3559e;
        this.f14554d = abstractC3771f;
        this.f14556f = c3770e;
    }

    /* renamed from: c */
    public static AbstractC3544l<AssetFileDescriptor, Bitmap> m13524c(AbstractC3559e abstractC3559e) {
        return new C3764c0(abstractC3559e, new C3767c(null));
    }

    /* renamed from: d */
    public static AbstractC3544l<ByteBuffer, Bitmap> m13523d(AbstractC3559e abstractC3559e) {
        return new C3764c0(abstractC3559e, new C3768d());
    }

    /* renamed from: e */
    private static Bitmap m13522e(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3788m abstractC3788m) {
        Bitmap m13520g = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || abstractC3788m == AbstractC3788m.f14579f) ? null : m13520g(mediaMetadataRetriever, j, i, i2, i3, abstractC3788m);
        if (m13520g == null) {
            m13520g = m13521f(mediaMetadataRetriever, j, i);
        }
        if (m13520g != null) {
            return m13520g;
        }
        throw new C3773h();
    }

    /* renamed from: f */
    private static Bitmap m13521f(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    @TargetApi(27)
    /* renamed from: g */
    private static Bitmap m13520g(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3788m abstractC3788m) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float mo13487b = abstractC3788m.mo13487b(parseInt, parseInt2, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * mo13487b), Math.round(mo13487b * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    /* renamed from: h */
    public static AbstractC3544l<ParcelFileDescriptor, Bitmap> m13519h(AbstractC3559e abstractC3559e) {
        return new C3764c0(abstractC3559e, new C3772g());
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: a */
    public boolean mo13343a(T t, C3542j c3542j) {
        return true;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: b */
    public AbstractC3658v<Bitmap> mo13342b(T t, int i, int i2, C3542j c3542j) {
        long longValue = ((Long) c3542j.m13926b(f14551a)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
        Integer num = (Integer) c3542j.m13926b(f14552b);
        if (num == null) {
            num = 2;
        }
        AbstractC3788m abstractC3788m = (AbstractC3788m) c3542j.m13926b(AbstractC3788m.f14581h);
        if (abstractC3788m == null) {
            abstractC3788m = AbstractC3788m.f14580g;
        }
        AbstractC3788m abstractC3788m2 = abstractC3788m;
        MediaMetadataRetriever m13513a = this.f14556f.m13513a();
        try {
            this.f14554d.mo13512a(m13513a, t);
            Bitmap m13522e = m13522e(m13513a, longValue, num.intValue(), i, i2, abstractC3788m2);
            m13513a.release();
            return C3775e.m13508d(m13522e, this.f14555e);
        } catch (Throwable th) {
            m13513a.release();
            throw th;
        }
    }
}
