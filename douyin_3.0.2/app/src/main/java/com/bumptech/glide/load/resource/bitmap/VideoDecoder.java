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
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ah */
/* loaded from: classes.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {

    /* renamed from: a */
    public static final long f12166a = -1;
    @VisibleForTesting

    /* renamed from: b */
    static final int f12167b = 2;

    /* renamed from: e */
    private static final String f12170e = "VideoDecoder";

    /* renamed from: g */
    private final AbstractC1940d<T> f12172g;

    /* renamed from: h */
    private final BitmapPool f12173h;

    /* renamed from: i */
    private final C1939c f12174i;

    /* renamed from: c */
    public static final Option<Long> f12168c = Option.m25140a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Option.AbstractC1836a<Long>() { // from class: com.bumptech.glide.load.resource.bitmap.ah.1

        /* renamed from: a */
        private final ByteBuffer f12175a = ByteBuffer.allocate(8);

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo24699a(@NonNull byte[] bArr, @NonNull Long l, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f12175a) {
                this.f12175a.position(0);
                messageDigest.update(this.f12175a.putLong(l.longValue()).array());
            }
        }
    });

    /* renamed from: d */
    public static final Option<Integer> f12169d = Option.m25140a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new Option.AbstractC1836a<Integer>() { // from class: com.bumptech.glide.load.resource.bitmap.ah.2

        /* renamed from: a */
        private final ByteBuffer f12176a = ByteBuffer.allocate(4);

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo24699a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num != null) {
                messageDigest.update(bArr);
                synchronized (this.f12176a) {
                    this.f12176a.position(0);
                    messageDigest.update(this.f12176a.putInt(num.intValue()).array());
                }
            }
        }
    });

    /* renamed from: f */
    private static final C1939c f12171f = new C1939c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$d */
    /* loaded from: classes.dex */
    public interface AbstractC1940d<T> {
        /* renamed from: a */
        void mo24694a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo24532a(@NonNull T t, @NonNull Options fVar) {
        return true;
    }

    /* renamed from: a */
    public static ResourceDecoder<AssetFileDescriptor, Bitmap> m24705a(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C1936a());
    }

    /* renamed from: b */
    public static ResourceDecoder<ParcelFileDescriptor, Bitmap> m24703b(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C1941e());
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public static ResourceDecoder<ByteBuffer, Bitmap> m24702c(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C1937b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoDecoder(BitmapPool eVar, AbstractC1940d<T> dVar) {
        this(eVar, dVar, f12171f);
    }

    @VisibleForTesting
    VideoDecoder(BitmapPool eVar, AbstractC1940d<T> dVar, C1939c cVar) {
        this.f12173h = eVar;
        this.f12172g = dVar;
        this.f12174i = cVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo24533a(@NonNull T t, int i, int i2, @NonNull Options fVar) throws IOException {
        long longValue = ((Long) fVar.m24791a(f12168c)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) fVar.m24791a(f12169d);
            if (num == null) {
                num = 2;
            }
            DownsampleStrategy downsampleStrategy = (DownsampleStrategy) fVar.m24791a(DownsampleStrategy.f12135h);
            DownsampleStrategy downsampleStrategy2 = downsampleStrategy == null ? DownsampleStrategy.f12134g : downsampleStrategy;
            MediaMetadataRetriever a = this.f12174i.m24696a();
            try {
                try {
                    this.f12172g.mo24694a(a, t);
                    Bitmap a2 = m24706a(a, longValue, num.intValue(), i, i2, downsampleStrategy2);
                    a.release();
                    return BitmapResource.m24687a(a2, this.f12173h);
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
    private static Bitmap m24706a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        Bitmap b = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f12133f) ? null : m24704b(mediaMetadataRetriever, j, i, i2, i3, downsampleStrategy);
        return b == null ? m24707a(mediaMetadataRetriever, j, i) : b;
    }

    @TargetApi(27)
    /* renamed from: b */
    private static Bitmap m24704b(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float a = downsampleStrategy.mo24737a(parseInt, parseInt2, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * a), Math.round(a * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable(f12170e, 3)) {
                return null;
            }
            Log.d(f12170e, "Exception trying to decode frame on oreo+", th);
            return null;
        }
    }

    /* renamed from: a */
    private static Bitmap m24707a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    /* compiled from: VideoDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$c */
    /* loaded from: classes.dex */
    static class C1939c {
        C1939c() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever m24696a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$a */
    /* loaded from: classes.dex */
    public static final class C1936a implements AbstractC1940d<AssetFileDescriptor> {
        private C1936a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo24694a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$e */
    /* loaded from: classes.dex */
    public static final class C1941e implements AbstractC1940d<ParcelFileDescriptor> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo24694a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    @RequiresApi(23)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ah$b */
    /* loaded from: classes.dex */
    public static final class C1937b implements AbstractC1940d<ByteBuffer> {
        C1937b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo24694a(MediaMetadataRetriever mediaMetadataRetriever, final ByteBuffer byteBuffer) {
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
