package tencent.p522q2;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Objects;
import tencent.p212g2.Option;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p336k2.BitmapPool;
import tencent.p583s1.outline;

/* renamed from: tencent.q2.d0 */
/* loaded from: classes.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {

    /* renamed from: d */
    public static final Option<Long> f17572d = new Option<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C4429a());

    /* renamed from: e */
    public static final Option<Integer> f17573e = new Option<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C4430b());

    /* renamed from: f */
    public static final C4433e f17574f = new C4433e();

    /* renamed from: a */
    public final AbstractC4434f<T> f17575a;

    /* renamed from: b */
    public final BitmapPool f17576b;

    /* renamed from: c */
    public final C4433e f17577c;

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$a */
    /* loaded from: classes.dex */
    public class C4429a implements Option.AbstractC2095b<Long> {

        /* renamed from: a */
        public final ByteBuffer f17578a = ByteBuffer.allocate(8);

        @Override // tencent.p212g2.Option.AbstractC2095b
        /* renamed from: a */
        public void mo4777a(byte[] bArr, Long l, MessageDigest messageDigest) {
            Long l2 = l;
            messageDigest.update(bArr);
            synchronized (this.f17578a) {
                this.f17578a.position(0);
                messageDigest.update(this.f17578a.putLong(l2.longValue()).array());
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$b */
    /* loaded from: classes.dex */
    public class C4430b implements Option.AbstractC2095b<Integer> {

        /* renamed from: a */
        public final ByteBuffer f17579a = ByteBuffer.allocate(4);

        @Override // tencent.p212g2.Option.AbstractC2095b
        /* renamed from: a */
        public void mo4777a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 != null) {
                messageDigest.update(bArr);
                synchronized (this.f17579a) {
                    this.f17579a.position(0);
                    messageDigest.update(this.f17579a.putInt(num2.intValue()).array());
                }
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$c */
    /* loaded from: classes.dex */
    public static final class C4431c implements AbstractC4434f<AssetFileDescriptor> {
        public C4431c(C4429a aVar) {
        }

        @Override // tencent.p522q2.VideoDecoder.AbstractC4434f
        /* renamed from: a */
        public void mo4776a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$d */
    /* loaded from: classes.dex */
    public static final class C4432d implements AbstractC4434f<ByteBuffer> {
        @Override // tencent.p522q2.VideoDecoder.AbstractC4434f
        /* renamed from: a */
        public void mo4776a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new C4437e0(this, byteBuffer));
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$e */
    /* loaded from: classes.dex */
    public static class C4433e {
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$f */
    /* loaded from: classes.dex */
    public interface AbstractC4434f<T> {
        /* renamed from: a */
        void mo4776a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$g */
    /* loaded from: classes.dex */
    public static final class C4435g implements AbstractC4434f<ParcelFileDescriptor> {
        @Override // tencent.p522q2.VideoDecoder.AbstractC4434f
        /* renamed from: a */
        public void mo4776a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: tencent.q2.d0$h */
    /* loaded from: classes.dex */
    public static final class C4436h extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public C4436h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public VideoDecoder(BitmapPool dVar, AbstractC4434f<T> fVar) {
        C4433e eVar = f17574f;
        this.f17576b = dVar;
        this.f17575a = fVar;
        this.f17577c = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m4778c(android.media.MediaMetadataRetriever r9, long r10, int r12, int r13, int r14, tencent.p522q2.DownsampleStrategy r15) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 27
            if (r0 < r1) goto L60
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r13 == r0) goto L60
            if (r14 == r0) goto L60
            tencent.q2.m r0 = tencent.p522q2.DownsampleStrategy.f17596d
            if (r15 == r0) goto L60
            r0 = 18
            java.lang.String r0 = r9.extractMetadata(r0)     // Catch: java.lang.Throwable -> L51
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L51
            r1 = 19
            java.lang.String r1 = r9.extractMetadata(r1)     // Catch: java.lang.Throwable -> L51
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L51
            r2 = 24
            java.lang.String r2 = r9.extractMetadata(r2)     // Catch: java.lang.Throwable -> L51
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L51
            r3 = 90
            if (r2 == r3) goto L36
            r3 = 270(0x10e, float:3.78E-43)
            if (r2 != r3) goto L39
        L36:
            r8 = r1
            r1 = r0
            r0 = r8
        L39:
            float r13 = r15.mo4765b(r0, r1, r13, r14)     // Catch: java.lang.Throwable -> L51
            float r14 = (float) r0     // Catch: java.lang.Throwable -> L51
            float r14 = r14 * r13
            int r6 = java.lang.Math.round(r14)     // Catch: java.lang.Throwable -> L51
            float r14 = (float) r1     // Catch: java.lang.Throwable -> L51
            float r13 = r13 * r14
            int r7 = java.lang.Math.round(r13)     // Catch: java.lang.Throwable -> L51
            r2 = r9
            r3 = r10
            r5 = r12
            android.graphics.Bitmap r13 = r2.getScaledFrameAtTime(r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L51
            goto L61
        L51:
            r13 = move-exception
            r14 = 3
            java.lang.String r15 = "VideoDecoder"
            boolean r14 = android.util.Log.isLoggable(r15, r14)
            if (r14 == 0) goto L60
            java.lang.String r14 = "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame"
            android.util.Log.d(r15, r14, r13)
        L60:
            r13 = 0
        L61:
            if (r13 != 0) goto L67
            android.graphics.Bitmap r13 = r9.getFrameAtTime(r10, r12)
        L67:
            if (r13 == 0) goto L6a
            return r13
        L6a:
            tencent.q2.d0$h r9 = new tencent.q2.d0$h
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p522q2.VideoDecoder.m4778c(android.media.MediaMetadataRetriever, long, int, int, int, tencent.q2.m):android.graphics.Bitmap");
    }

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(T t, int i, int i2, Options oVar) {
        long longValue = ((Long) oVar.m8492c(f17572d)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) oVar.m8492c(f17573e);
            if (num == null) {
                num = 2;
            }
            DownsampleStrategy mVar = (DownsampleStrategy) oVar.m8492c(DownsampleStrategy.f17598f);
            if (mVar == null) {
                mVar = DownsampleStrategy.f17597e;
            }
            DownsampleStrategy mVar2 = mVar;
            Objects.requireNonNull(this.f17577c);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                this.f17575a.mo4776a(mediaMetadataRetriever, t);
                Bitmap c = m4778c(mediaMetadataRetriever, longValue, num.intValue(), i, i2, mVar2);
                mediaMetadataRetriever.release();
                return BitmapResource.m4775d(c, this.f17576b);
            } catch (Throwable th) {
                mediaMetadataRetriever.release();
                throw th;
            }
        } else {
            throw new IllegalArgumentException(outline.m3665A("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", longValue));
        }
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(T t, Options oVar) {
        return true;
    }
}
