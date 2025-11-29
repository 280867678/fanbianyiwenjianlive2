package com.bumptech.glide.load.p285q.p286d;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.c0 */
/* loaded from: classes.dex */
public class C3837c0<T> implements AbstractC3617l<T, Bitmap> {

    /* renamed from: a */
    public static final C3612i<Long> f14724a = C3612i.m14844a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C3838a());

    /* renamed from: b */
    public static final C3612i<Integer> f14725b = C3612i.m14844a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C3839b());

    /* renamed from: c */
    private static final C3843e f14726c = new C3843e();

    /* renamed from: d */
    private final AbstractC3844f<T> f14727d;

    /* renamed from: e */
    private final AbstractC3632e f14728e;

    /* renamed from: f */
    private final C3843e f14729f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$a */
    /* loaded from: classes.dex */
    public class C3838a implements C3612i.AbstractC3614b<Long> {

        /* renamed from: a */
        private final ByteBuffer f14730a = ByteBuffer.allocate(8);

        C3838a() {
        }

        @Override // com.bumptech.glide.load.C3612i.AbstractC3614b
        /* renamed from: b */
        public void mo14428a(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f14730a) {
                this.f14730a.position(0);
                messageDigest.update(this.f14730a.putLong(l.longValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.c0$b */
    /* loaded from: classes.dex */
    class C3839b implements C3612i.AbstractC3614b<Integer> {

        /* renamed from: a */
        private final ByteBuffer f14731a = ByteBuffer.allocate(4);

        C3839b() {
        }

        @Override // com.bumptech.glide.load.C3612i.AbstractC3614b
        /* renamed from: b */
        public void mo14428a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f14731a) {
                this.f14731a.position(0);
                messageDigest.update(this.f14731a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$c */
    /* loaded from: classes.dex */
    public static final class C3840c implements AbstractC3844f<AssetFileDescriptor> {
        private C3840c() {
        }

        /* synthetic */ C3840c(C3838a c3838a) {
            this();
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3837c0.AbstractC3844f
        /* renamed from: b */
        public void mo14423a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$d */
    /* loaded from: classes.dex */
    public static final class C3841d implements AbstractC3844f<ByteBuffer> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.q.d.c0$d$a */
        /* loaded from: classes.dex */
        public class C3842a extends MediaDataSource {

            /* renamed from: a */
            final /* synthetic */ ByteBuffer f14732a;

            C3842a(ByteBuffer byteBuffer) {
                this.f14732a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f14732a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.f14732a.limit()) {
                    return -1;
                }
                this.f14732a.position((int) j);
                int min = Math.min(i2, this.f14732a.remaining());
                this.f14732a.get(bArr, i, min);
                return min;
            }
        }

        C3841d() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3837c0.AbstractC3844f
        /* renamed from: b */
        public void mo14423a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new C3842a(byteBuffer));
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.c0$e */
    /* loaded from: classes.dex */
    static class C3843e {
        C3843e() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever m14424a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$f */
    /* loaded from: classes.dex */
    public interface AbstractC3844f<T> {
        /* renamed from: a */
        void mo14423a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$g */
    /* loaded from: classes.dex */
    public static final class C3845g implements AbstractC3844f<ParcelFileDescriptor> {
        C3845g() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3837c0.AbstractC3844f
        /* renamed from: b */
        public void mo14423a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.c0$h */
    /* loaded from: classes.dex */
    public static final class C3846h extends RuntimeException {
        C3846h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    C3837c0(AbstractC3632e abstractC3632e, AbstractC3844f<T> abstractC3844f) {
        this(abstractC3632e, abstractC3844f, f14726c);
    }

    C3837c0(AbstractC3632e abstractC3632e, AbstractC3844f<T> abstractC3844f, C3843e c3843e) {
        this.f14728e = abstractC3632e;
        this.f14727d = abstractC3844f;
        this.f14729f = c3843e;
    }

    /* renamed from: c */
    public static AbstractC3617l<AssetFileDescriptor, Bitmap> m14435c(AbstractC3632e abstractC3632e) {
        return new C3837c0(abstractC3632e, new C3840c(null));
    }

    /* renamed from: d */
    public static AbstractC3617l<ByteBuffer, Bitmap> m14434d(AbstractC3632e abstractC3632e) {
        return new C3837c0(abstractC3632e, new C3841d());
    }

    /* renamed from: e */
    private static Bitmap m14433e(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3861m abstractC3861m) {
        Bitmap m14431g = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || abstractC3861m == AbstractC3861m.f14752f) ? null : m14431g(mediaMetadataRetriever, j, i, i2, i3, abstractC3861m);
        if (m14431g == null) {
            m14431g = m14432f(mediaMetadataRetriever, j, i);
        }
        if (m14431g != null) {
            return m14431g;
        }
        throw new C3846h();
    }

    /* renamed from: f */
    private static Bitmap m14432f(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    @TargetApi(27)
    /* renamed from: g */
    private static Bitmap m14431g(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC3861m abstractC3861m) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float mo14398b = abstractC3861m.mo14398b(parseInt, parseInt2, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * mo14398b), Math.round(mo14398b * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    /* renamed from: h */
    public static AbstractC3617l<ParcelFileDescriptor, Bitmap> m14430h(AbstractC3632e abstractC3632e) {
        return new C3837c0(abstractC3632e, new C3845g());
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: a */
    public boolean mo14254a(T t, C3615j c3615j) {
        return true;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: b */
    public AbstractC3731v<Bitmap> mo14253b(T t, int i, int i2, C3615j c3615j) {
        long longValue = ((Long) c3615j.m14837b(f14724a)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
        Integer num = (Integer) c3615j.m14837b(f14725b);
        if (num == null) {
            num = 2;
        }
        AbstractC3861m abstractC3861m = (AbstractC3861m) c3615j.m14837b(AbstractC3861m.f14754h);
        if (abstractC3861m == null) {
            abstractC3861m = AbstractC3861m.f14753g;
        }
        AbstractC3861m abstractC3861m2 = abstractC3861m;
        MediaMetadataRetriever m14424a = this.f14729f.m14424a();
        try {
            this.f14727d.mo14423a(m14424a, t);
            Bitmap m14433e = m14433e(m14424a, longValue, num.intValue(), i, i2, abstractC3861m2);
            m14424a.release();
            return C3848e.m14419d(m14433e, this.f14728e);
        } catch (Throwable th) {
            m14424a.release();
            throw th;
        }
    }
}
