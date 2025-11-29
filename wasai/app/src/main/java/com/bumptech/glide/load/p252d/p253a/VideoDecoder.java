package com.bumptech.glide.load.p252d.p253a;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.a.y */
/* loaded from: classes.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {

    /* renamed from: a */
    public static final Option<Long> f14265a = Option.m10483a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Option.AbstractC2901a<Long>() { // from class: com.bumptech.glide.load.d.a.y.1

        /* renamed from: a */
        private final ByteBuffer f14271a = ByteBuffer.allocate(8);

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo10480a(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f14271a) {
                this.f14271a.position(0);
                messageDigest.update(this.f14271a.putLong(l.longValue()).array());
            }
        }
    });

    /* renamed from: b */
    public static final Option<Integer> f14266b = Option.m10483a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new Option.AbstractC2901a<Integer>() { // from class: com.bumptech.glide.load.d.a.y.2

        /* renamed from: a */
        private final ByteBuffer f14272a = ByteBuffer.allocate(4);

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo10480a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num != null) {
                messageDigest.update(bArr);
                synchronized (this.f14272a) {
                    this.f14272a.position(0);
                    messageDigest.update(this.f14272a.putInt(num.intValue()).array());
                }
            }
        }
    });

    /* renamed from: c */
    private static final C2888b f14267c = new C2888b();

    /* renamed from: d */
    private final AbstractC2889c<T> f14268d;

    /* renamed from: e */
    private final BitmapPool f14269e;

    /* renamed from: f */
    private final C2888b f14270f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.a.y$c */
    /* loaded from: classes.dex */
    public interface AbstractC2889c<T> {
        /* renamed from: a */
        void mo10590a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public boolean mo10474a(T t, Options jVar) {
        return true;
    }

    /* renamed from: a */
    public static ResourceDecoder<AssetFileDescriptor, Bitmap> m10598a(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C2887a());
    }

    /* renamed from: b */
    public static ResourceDecoder<ParcelFileDescriptor, Bitmap> m10596b(BitmapPool eVar) {
        return new VideoDecoder(eVar, new C2890d());
    }

    VideoDecoder(BitmapPool eVar, AbstractC2889c<T> cVar) {
        this(eVar, cVar, f14267c);
    }

    VideoDecoder(BitmapPool eVar, AbstractC2889c<T> cVar, C2888b bVar) {
        this.f14269e = eVar;
        this.f14268d = cVar;
        this.f14270f = bVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo10475a(T t, int i, int i2, Options jVar) throws IOException {
        long longValue = ((Long) jVar.m10479a(f14265a)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) jVar.m10479a(f14266b);
            if (num == null) {
                num = 2;
            }
            DownsampleStrategy kVar = (DownsampleStrategy) jVar.m10479a(DownsampleStrategy.f14218h);
            DownsampleStrategy kVar2 = kVar == null ? DownsampleStrategy.f14217g : kVar;
            MediaMetadataRetriever a = this.f14270f.m10592a();
            try {
                try {
                    this.f14268d.mo10590a(a, t);
                    Bitmap a2 = m10599a(a, longValue, num.intValue(), i, i2, kVar2);
                    a.release();
                    return BitmapResource.m10688a(a2, this.f14269e);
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

    /* renamed from: a */
    private static Bitmap m10599a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy kVar) {
        Bitmap b = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || kVar == DownsampleStrategy.f14216f) ? null : m10597b(mediaMetadataRetriever, j, i, i2, i3, kVar);
        return b == null ? m10600a(mediaMetadataRetriever, j, i) : b;
    }

    @TargetApi(27)
    /* renamed from: b */
    private static Bitmap m10597b(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy kVar) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float a = kVar.mo10666a(parseInt, parseInt2, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(parseInt * a), Math.round(a * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode frame on oreo+", th);
            return null;
        }
    }

    /* renamed from: a */
    private static Bitmap m10600a(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.a.y$b */
    /* loaded from: classes.dex */
    static class C2888b {
        C2888b() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever m10592a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.a.y$a */
    /* loaded from: classes.dex */
    public static final class C2887a implements AbstractC2889c<AssetFileDescriptor> {
        private C2887a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo10590a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.a.y$d */
    /* loaded from: classes.dex */
    public static final class C2890d implements AbstractC2889c<ParcelFileDescriptor> {
        C2890d() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo10590a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }
}
