package d.b.a.q.r.c;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import d.b.a.q.j;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: VideoDecoder.java */
/* loaded from: classes.dex */
public class b0<T> implements l<T, Bitmap> {
    public static final long DEFAULT_FRAME = -1;

    /* renamed from: d  reason: collision with root package name */
    private static final String f6931d = "VideoDecoder";
    @w0

    /* renamed from: e  reason: collision with root package name */
    static final int f6932e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f6934a;

    /* renamed from: b  reason: collision with root package name */
    private final d.b.a.q.p.z.e f6935b;

    /* renamed from: c  reason: collision with root package name */
    private final d f6936c;
    public static final j<Long> TARGET_FRAME = j.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());
    public static final j<Integer> FRAME_OPTION = j.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* renamed from: f  reason: collision with root package name */
    private static final d f6933f = new d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    /* loaded from: classes.dex */
    public class a implements j.b<Long> {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f6937a = ByteBuffer.allocate(8);

        a() {
        }

        public void a(@g0 byte[] bArr, @g0 Long l, @g0 MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f6937a) {
                this.f6937a.position(0);
                messageDigest.update(this.f6937a.putLong(l.longValue()).array());
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    /* loaded from: classes.dex */
    class b implements j.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f6938a = ByteBuffer.allocate(4);

        b() {
        }

        public void a(@g0 byte[] bArr, @g0 Integer num, @g0 MessageDigest messageDigest) {
            if (num != null) {
                messageDigest.update(bArr);
                synchronized (this.f6938a) {
                    this.f6938a.position(0);
                    messageDigest.update(this.f6938a.putInt(num.intValue()).array());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoDecoder.java */
    /* loaded from: classes.dex */
    public static final class c implements e<AssetFileDescriptor> {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* compiled from: VideoDecoder.java */
    @w0
    /* loaded from: classes.dex */
    static class d {
        d() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    @w0
    /* loaded from: classes.dex */
    public interface e<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecoder.java */
    /* loaded from: classes.dex */
    public static final class f implements e<ParcelFileDescriptor> {
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(d.b.a.q.p.z.e eVar, e<T> eVar2) {
        this(eVar, eVar2, f6933f);
    }

    public static l<AssetFileDescriptor, Bitmap> a(d.b.a.q.p.z.e eVar) {
        return new b0(eVar, new c(null));
    }

    public static l<ParcelFileDescriptor, Bitmap> b(d.b.a.q.p.z.e eVar) {
        return new b0(eVar, new f());
    }

    @Override // d.b.a.q.l
    public boolean a(@g0 T t, @g0 k kVar) {
        return true;
    }

    @w0
    b0(d.b.a.q.p.z.e eVar, e<T> eVar2, d dVar) {
        this.f6935b = eVar;
        this.f6934a = eVar2;
        this.f6936c = dVar;
    }

    @TargetApi(27)
    private static Bitmap b(MediaMetadataRetriever mediaMetadataRetriever, long j2, int i2, int i3, int i4, n nVar) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float b2 = nVar.b(parseInt, parseInt2, i3, i4);
            return mediaMetadataRetriever.getScaledFrameAtTime(j2, i2, Math.round(parseInt * b2), Math.round(b2 * parseInt2));
        } catch (Throwable th) {
            if (!Log.isLoggable(f6931d, 3)) {
                return null;
            }
            Log.d(f6931d, "Exception trying to decode frame on oreo+", th);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // d.b.a.q.l
    public u<Bitmap> a(@g0 T t, int i2, int i3, @g0 k kVar) throws IOException {
        long longValue = ((Long) kVar.a(TARGET_FRAME)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) kVar.a(FRAME_OPTION);
            if (num == null) {
                num = 2;
            }
            n nVar = (n) kVar.a(n.OPTION);
            if (nVar == null) {
                nVar = n.DEFAULT;
            }
            MediaMetadataRetriever a2 = this.f6936c.a();
            try {
                try {
                    this.f6934a.a(a2, t);
                    Bitmap a3 = a(a2, longValue, num.intValue(), i2, i3, nVar);
                    a2.release();
                    return d.b.a.q.r.c.f.a(a3, this.f6935b);
                } catch (RuntimeException e2) {
                    throw new IOException(e2);
                }
            } catch (Throwable th) {
                a2.release();
                throw th;
            }
        } else {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
    }

    @h0
    private static Bitmap a(MediaMetadataRetriever mediaMetadataRetriever, long j2, int i2, int i3, int i4, n nVar) {
        Bitmap b2 = (Build.VERSION.SDK_INT < 27 || i3 == Integer.MIN_VALUE || i4 == Integer.MIN_VALUE || nVar == n.NONE) ? null : b(mediaMetadataRetriever, j2, i2, i3, i4, nVar);
        return b2 == null ? a(mediaMetadataRetriever, j2, i2) : b2;
    }

    private static Bitmap a(MediaMetadataRetriever mediaMetadataRetriever, long j2, int i2) {
        return mediaMetadataRetriever.getFrameAtTime(j2, i2);
    }
}
