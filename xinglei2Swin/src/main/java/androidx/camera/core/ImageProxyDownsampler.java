package androidx.camera.core;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.ImageProxy.PlaneProxy;
import java.nio.ByteBuffer;

final class ImageProxyDownsampler {

    /* renamed from: androidx.camera.core.ImageProxyDownsampler$1 */
    class AnonymousClass1 implements PlaneProxy {
        final ByteBuffer mBuffer = ByteBuffer.wrap(this.val$data);
        final /* synthetic */ byte[] val$data;
        final /* synthetic */ int val$pixelStride;
        final /* synthetic */ int val$rowStride;

        AnonymousClass1(byte[] bArr, int i, int i2) {
            this.val$data = bArr;
            this.val$rowStride = i;
            this.val$pixelStride = i2;
        }

        public int getRowStride() {
            return this.val$rowStride;
        }

        public int getPixelStride() {
            return this.val$pixelStride;
        }

        @NonNull
        public ByteBuffer getBuffer() {
            return this.mBuffer;
        }
    }

    /* renamed from: androidx.camera.core.ImageProxyDownsampler$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod = new int[DownsamplingMethod.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.camera.core.ImageProxyDownsampler.DownsamplingMethod.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod = r0;
            r0 = $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.core.ImageProxyDownsampler.DownsamplingMethod.NEAREST_NEIGHBOR;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.camera.core.ImageProxyDownsampler.DownsamplingMethod.AVERAGING;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageProxyDownsampler.2.<clinit>():void");
        }
    }

    enum DownsamplingMethod {
        NEAREST_NEIGHBOR,
        AVERAGING
    }

    private static final class ForwardingImageProxyImpl extends ForwardingImageProxy {
        private final int mDownsampledHeight;
        private final PlaneProxy[] mDownsampledPlanes;
        private final int mDownsampledWidth;

        ForwardingImageProxyImpl(ImageProxy imageProxy, PlaneProxy[] planeProxyArr, int i, int i2) {
            super(imageProxy);
            this.mDownsampledPlanes = planeProxyArr;
            this.mDownsampledWidth = i;
            this.mDownsampledHeight = i2;
        }

        public synchronized int getWidth() {
            return this.mDownsampledWidth;
        }

        public synchronized int getHeight() {
            return this.mDownsampledHeight;
        }

        @NonNull
        public synchronized PlaneProxy[] getPlanes() {
            return this.mDownsampledPlanes;
        }
    }

    private ImageProxyDownsampler() {
    }

    static ForwardingImageProxy downsample(ImageProxy imageProxy, int i, int i2, DownsamplingMethod downsamplingMethod) {
        ImageProxy imageProxy2 = imageProxy;
        int i3 = i;
        int i4 = i2;
        if (imageProxy.getFormat() != 35) {
            throw new UnsupportedOperationException("Only YUV_420_888 format is currently supported.");
        } else if (imageProxy.getWidth() < i3 || imageProxy.getHeight() < i4) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Downsampled dimension ");
            stringBuilder.append(new Size(i3, i4));
            stringBuilder.append(" is not <= original dimension ");
            stringBuilder.append(new Size(imageProxy.getWidth(), imageProxy.getHeight()));
            stringBuilder.append(".");
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (imageProxy.getWidth() == i3 && imageProxy.getHeight() == i4) {
            return new ForwardingImageProxyImpl(imageProxy2, imageProxy.getPlanes(), i3, i4);
        } else {
            r4 = new int[3];
            int i5 = 0;
            r4[0] = imageProxy.getWidth();
            r4[1] = imageProxy.getWidth() / 2;
            r4[2] = imageProxy.getWidth() / 2;
            int[] iArr = new int[]{imageProxy.getHeight(), imageProxy.getHeight() / 2, imageProxy.getHeight() / 2};
            r9 = new int[3];
            int i6 = i3 / 2;
            r9[1] = i6;
            r9[2] = i6;
            r10 = new int[3];
            int i7 = i4 / 2;
            r10[1] = i7;
            r10[2] = i7;
            PlaneProxy[] planeProxyArr = new PlaneProxy[3];
            while (i5 < 3) {
                byte[] bArr;
                PlaneProxy planeProxy = imageProxy.getPlanes()[i5];
                ByteBuffer buffer = planeProxy.getBuffer();
                byte[] bArr2 = new byte[(r9[i5] * r10[i5])];
                int i8 = AnonymousClass2.$SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod[downsamplingMethod.ordinal()];
                if (i8 == 1) {
                    bArr = bArr2;
                    resizeNearestNeighbor(buffer, r4[i5], planeProxy.getPixelStride(), planeProxy.getRowStride(), iArr[i5], bArr, r9[i5], r10[i5]);
                } else if (i8 != 2) {
                    bArr = bArr2;
                } else {
                    i8 = r4[i5];
                    int pixelStride = planeProxy.getPixelStride();
                    bArr = bArr2;
                    resizeAveraging(buffer, i8, pixelStride, planeProxy.getRowStride(), iArr[i5], bArr, r9[i5], r10[i5]);
                }
                planeProxyArr[i5] = createPlaneProxy(r9[i5], 1, bArr);
                i5++;
            }
            return new ForwardingImageProxyImpl(imageProxy2, planeProxyArr, i3, i4);
        }
    }

    private static void resizeNearestNeighbor(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        int i7;
        i = ((float) i) / ((float) i5);
        float f = ((float) i4) / ((float) i6);
        byte[] bArr2 = new byte[i3];
        int[] iArr = new int[i5];
        for (i7 = 0; i7 < i5; i7++) {
            iArr[i7] = ((int) (((float) i7) * i)) * i2;
        }
        synchronized (byteBuffer) {
            byteBuffer.rewind();
            for (i = 0; i < i6; i++) {
                i7 = i * i5;
                byteBuffer.position(Math.min((int) (((float) i) * f), i4 - 1) * i3);
                byteBuffer.get(bArr2, 0, Math.min(i3, byteBuffer.remaining()));
                for (i2 = 0; i2 < i5; i2++) {
                    bArr[i7 + i2] = bArr2[iArr[i2]];
                }
            }
        }
    }

    private static void resizeAveraging(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        int i7;
        ByteBuffer byteBuffer2 = byteBuffer;
        int i8 = i3;
        int i9 = i4;
        int i10 = i5;
        int i11 = i6;
        float f = ((float) i) / ((float) i10);
        float f2 = ((float) i9) / ((float) i11);
        byte[] bArr2 = new byte[i8];
        byte[] bArr3 = new byte[i8];
        int[] iArr = new int[i10];
        int i12 = 0;
        for (i7 = 0; i7 < i10; i7++) {
            iArr[i7] = ((int) (((float) i7) * f)) * i2;
        }
        synchronized (byteBuffer) {
            byteBuffer.rewind();
            int i13 = 0;
            while (i13 < i11) {
                i7 = (int) (((float) i13) * f2);
                int i14 = i9 - 1;
                int min = Math.min(i7, i14) * i8;
                i7 = Math.min(i7 + 1, i14) * i8;
                i14 = i13 * i10;
                byteBuffer2.position(min);
                byteBuffer2.get(bArr2, i12, Math.min(i8, byteBuffer.remaining()));
                byteBuffer2.position(i7);
                byteBuffer2.get(bArr3, i12, Math.min(i8, byteBuffer.remaining()));
                for (i7 = 0; i7 < i10; i7++) {
                    int i15 = bArr3[iArr[i7]] & 255;
                    bArr[i14 + i7] = (byte) ((((((bArr2[iArr[i7]] & 255) + (bArr2[iArr[i7] + i2] & 255)) + i15) + (bArr3[iArr[i7] + i2] & 255)) / 4) & 255);
                }
                i13++;
                i12 = 0;
            }
        }
    }

    private static PlaneProxy createPlaneProxy(int i, int i2, byte[] bArr) {
        return new AnonymousClass1(bArr, i, i2);
    }
}
