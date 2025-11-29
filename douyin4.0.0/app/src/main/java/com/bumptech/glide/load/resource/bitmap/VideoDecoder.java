package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ah */
/* loaded from: classes.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {

    /* renamed from: a */
    public static final long f13910a = -1;
    @VisibleForTesting

    /* renamed from: b */
    static final int f13911b = 2;

    /* renamed from: e */
    private static final String f13914e = "VideoDecoder";

    /* renamed from: g */
    private final AbstractC2225d<T> f13916g;

    /* renamed from: h */
    private final BitmapPool f13917h;

    /* renamed from: i */
    private final C2224c f13918i;

    /* renamed from: c */
    public static final Option<Long> f13912c = Option.m28273a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Option.AbstractC2121a<Long>() { // from class: com.bumptech.glide.load.resource.bitmap.ah.1

        /* renamed from: a */
        private final ByteBuffer f13919a = ByteBuffer.allocate(8);

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo27832a(@NonNull byte[] bArr, @NonNull Long l, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f13919a) {
                this.f13919a.position(0);
                messageDigest.update(this.f13919a.putLong(l.longValue()).array());
            }
        }
    });

    /* renamed from: d */
    public static final Option<Integer> f13913d = Option.m28273a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new Option.AbstractC2121a<Integer>() { // from class: com.bumptech.glide.load.resource.bitmap.ah.2

        /* renamed from: a */
        private final ByteBuffer f13920a = ByteBuffer.allocate(4);

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo27832a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num != null) {
                messageDigest.update(bArr);
                synchronized (this.f13920a) {
                    this.f13920a.position(0);
                    messageDigest.update(this.f13920a.putInt(num.intValue()).array());
                }
            }
        }
    });

    /* renamed from: f */
    private static final C2224c f13915f = new C2224c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$d */
    /* loaded from: classes.dex */
    public interface AbstractC2225d<T> {
        /* renamed from: a */
        void mo27827a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo27665a(@NonNull T t, @NonNull Options fVar) {
        return true;
    }

    /* renamed from: a */
    public static ResourceDecoder<AssetFileDescriptor, Bitmap> m27838a(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C2221a());
    }

    /* renamed from: b */
    public static ResourceDecoder<ParcelFileDescriptor, Bitmap> m27836b(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C2226e());
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public static ResourceDecoder<ByteBuffer, Bitmap> m27835c(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C2222b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoDecoder(BitmapPool eVar, AbstractC2225d<T> dVar) {
        this(eVar, dVar, f13915f);
    }

    @VisibleForTesting
    VideoDecoder(BitmapPool eVar, AbstractC2225d<T> dVar, C2224c cVar) {
        this.f13917h = eVar;
        this.f13916g = dVar;
        this.f13918i = cVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo27666a(@NonNull T t, int i, int i2, @NonNull Options fVar) throws IOException {
        long longValue = ((Long) fVar.m27924a(f13912c)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) fVar.m27924a(f13913d);
            if (num == null) {
                num = 2;
            }
            DownsampleStrategy downsampleStrategy = (DownsampleStrategy) fVar.m27924a(DownsampleStrategy.f13879h);
            DownsampleStrategy downsampleStrategy2 = downsampleStrategy == null ? DownsampleStrategy.f13878g : downsampleStrategy;
            MediaMetadataRetriever a = this.f13918i.m27829a();
            try {
                try {
                    this.f13916g.mo27827a(a, t);
                    Bitmap a2 = m27839a(a, longValue, num.intValue(), i, i2, downsampleStrategy2);
                    a.release();
                    return BitmapResource.m27820a(a2, this.f13917h);
                } catch (RuntimeException e) {
                    throw new IOException(e);
                }
            } catch (Throwable th) {
                a.release();
                throw th;
            }
        } else {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
    }

    @Nullable
    /* renamed from: a */
    private static Bitmap m27839a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        Bitmap b = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f13877f) ? null : m27837b(mediaMetadataRetriever, j, i, i2, i3, downsampleStrategy);
        return b == null ? m27840a(mediaMetadataRetriever, j, i) : b;
    }

    @TargetApi(27)
    /* renamed from: b */
    private static Bitmap m27837b(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float a = downsampleStrategy.mo27870a(parseInt, parseInt2, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * a), Math.round(a * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable(f13914e, 3)) {
                return null;
            }
            Log.d(f13914e, "Exception trying to decode frame on oreo+", th);
            return null;
        }
    }

    /* renamed from: a */
    private static Bitmap m27840a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    /* compiled from: VideoDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$c */
    /* loaded from: classes.dex */
    static class C2224c {
        C2224c() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever m27829a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$a */
    /* loaded from: classes.dex */
    public static final class C2221a implements AbstractC2225d<AssetFileDescriptor> {
        private C2221a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo27827a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$e */
    /* loaded from: classes.dex */
    public static final class C2226e implements AbstractC2225d<ParcelFileDescriptor> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo27827a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    @RequiresApi(23)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$b */
    /* loaded from: classes.dex */
    public static final class C2222b implements AbstractC2225d<ByteBuffer> {
        C2222b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo27827a(MediaMetadataRetriever mediaMetadataRetriever, final ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new MediaDataSource() { // from class: com.bumptech.glide.load.resource.bitmap.ah.b.1
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // android.media.MediaDataSource
                public int readAt(long j, byte[] bArr, int i, int i2) {
                    if (j >= byteBuffer.limit()) {
                        return -1;
                    }
                    byteBuffer.position((int) j);
                    int min = Math.min(i2, byteBuffer.remaining());
                    byteBuffer.get(bArr, i, min);
                    return min;
                }

                @Override // android.media.MediaDataSource
                public long getSize() {
                    return byteBuffer.limit();
                }
            });
        }
    }
}
