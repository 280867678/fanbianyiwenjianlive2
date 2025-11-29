package androidx.camera.core;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Log;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageProxy.PlaneProxy;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

final class ImageUtil {
    private static final String TAG = "ImageUtil";

    public static final class CodecFailedException extends Exception {
        private FailureType mFailureType;

        enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(String str) {
            super(str);
            this.mFailureType = FailureType.UNKNOWN;
        }

        CodecFailedException(String str, FailureType failureType) {
            super(str);
            this.mFailureType = failureType;
        }

        @NonNull
        public FailureType getFailureType() {
            return this.mFailureType;
        }
    }

    private ImageUtil() {
    }

    @Nullable
    public static byte[] imageToJpegByteArray(@NonNull ImageProxy imageProxy) throws CodecFailedException {
        if (imageProxy.getFormat() == 256) {
            return jpegImageToJpegByteArray(imageProxy);
        }
        if (imageProxy.getFormat() == 35) {
            return yuvImageToJpegByteArray(imageProxy);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unrecognized image format: ");
        stringBuilder.append(imageProxy.getFormat());
        Log.w(TAG, stringBuilder.toString());
        return null;
    }

    @androidx.annotation.NonNull
    public static byte[] cropByteArray(@androidx.annotation.NonNull byte[] r3, @androidx.annotation.Nullable android.graphics.Rect r4) throws androidx.camera.core.ImageUtil.CodecFailedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "Decode byte array failed.";
        if (r4 != 0) goto L_0x0005;
    L_0x0004:
        return r3;
    L_0x0005:
        r1 = r3.length;	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        r2 = 0;	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        r3 = android.graphics.BitmapRegionDecoder.newInstance(r3, r2, r1, r2);	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        r1 = new android.graphics.BitmapFactory$Options;	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        r1.<init>();	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        r4 = r3.decodeRegion(r4, r1);	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        r3.recycle();	 Catch:{ IllegalArgumentException -> 0x004a, IOException -> 0x0042 }
        if (r4 == 0) goto L_0x003a;
    L_0x0019:
        r3 = new java.io.ByteArrayOutputStream;
        r3.<init>();
        r0 = android.graphics.Bitmap.CompressFormat.JPEG;
        r1 = 100;
        r0 = r4.compress(r0, r1, r3);
        if (r0 == 0) goto L_0x0030;
    L_0x0028:
        r4.recycle();
        r3 = r3.toByteArray();
        return r3;
    L_0x0030:
        r3 = new androidx.camera.core.ImageUtil$CodecFailedException;
        r4 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED;
        r0 = "Encode bitmap failed.";
        r3.<init>(r0, r4);
        throw r3;
    L_0x003a:
        r3 = new androidx.camera.core.ImageUtil$CodecFailedException;
        r4 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.DECODE_FAILED;
        r3.<init>(r0, r4);
        throw r3;
    L_0x0042:
        r3 = new androidx.camera.core.ImageUtil$CodecFailedException;
        r4 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.DECODE_FAILED;
        r3.<init>(r0, r4);
        throw r3;
    L_0x004a:
        r3 = move-exception;
        r4 = new androidx.camera.core.ImageUtil$CodecFailedException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Decode byte array failed with illegal argument.";
        r0.append(r1);
        r0.append(r3);
        r3 = r0.toString();
        r0 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.DECODE_FAILED;
        r4.<init>(r3, r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageUtil.cropByteArray(byte[], android.graphics.Rect):byte[]");
    }

    public static boolean isAspectRatioValid(@Nullable Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN() != null) ? null : true;
    }

    public static boolean isAspectRatioValid(@NonNull Size size, @Nullable Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || isCropAspectRatioHasEffect(size, rational) == null || rational.isNaN() != null) ? null : true;
    }

    @Nullable
    public static Rect computeCropRectFromAspectRatio(@NonNull Size size, @NonNull Rational rational) {
        if (isAspectRatioValid(rational)) {
            int i;
            int width = size.getWidth();
            size = size.getHeight();
            float f = (float) width;
            float f2 = (float) size;
            float f3 = f / f2;
            int numerator = rational.getNumerator();
            int denominator = rational.getDenominator();
            if (rational.floatValue() > f3) {
                rational = Math.round((f / ((float) numerator)) * ((float) denominator));
                size = (size - rational) / 2;
                i = rational;
                rational = width;
                width = 0;
            } else {
                rational = Math.round((f2 / ((float) denominator)) * ((float) numerator));
                width = (width - rational) / 2;
                i = size;
                size = null;
            }
            return new Rect(width, size, rational + width, i + size);
        }
        Log.w(TAG, "Invalid view ratio.");
        return null;
    }

    @NonNull
    public static Rational rotate(@NonNull Rational rational, int i) {
        if (i != 90) {
            if (i != 270) {
                return rational;
            }
        }
        return inverseRational(rational);
    }

    private static byte[] nv21ToJpeg(byte[] bArr, int i, int i2, @Nullable Rect rect) throws CodecFailedException {
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        if (rect == null) {
            rect = new Rect(0, 0, i, i2);
        }
        if (yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream) != null) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", FailureType.ENCODE_FAILED);
    }

    private static byte[] yuv_420_888toNv21(ImageProxy imageProxy) {
        PlaneProxy planeProxy = imageProxy.getPlanes()[0];
        PlaneProxy planeProxy2 = imageProxy.getPlanes()[1];
        PlaneProxy planeProxy3 = imageProxy.getPlanes()[2];
        ByteBuffer buffer = planeProxy.getBuffer();
        ByteBuffer buffer2 = planeProxy2.getBuffer();
        ByteBuffer buffer3 = planeProxy3.getBuffer();
        buffer.rewind();
        buffer2.rewind();
        buffer3.rewind();
        int remaining = buffer.remaining();
        byte[] bArr = new byte[(((imageProxy.getWidth() * imageProxy.getHeight()) / 2) + remaining)];
        int i = 0;
        for (int i2 = 0; i2 < imageProxy.getHeight(); i2++) {
            buffer.get(bArr, i, imageProxy.getWidth());
            i += imageProxy.getWidth();
            buffer.position(Math.min(remaining, (buffer.position() - imageProxy.getWidth()) + planeProxy.getRowStride()));
        }
        int height = imageProxy.getHeight() / 2;
        int width = imageProxy.getWidth() / 2;
        int rowStride = planeProxy3.getRowStride();
        remaining = planeProxy2.getRowStride();
        int pixelStride = planeProxy3.getPixelStride();
        int pixelStride2 = planeProxy2.getPixelStride();
        byte[] bArr2 = new byte[rowStride];
        byte[] bArr3 = new byte[remaining];
        int i3 = i;
        i = 0;
        while (i < height) {
            buffer3.get(bArr2, 0, Math.min(rowStride, buffer3.remaining()));
            buffer2.get(bArr3, 0, Math.min(remaining, buffer2.remaining()));
            int i4 = i3;
            int i5 = 0;
            int i6 = 0;
            for (i3 = 0; i3 < width; i3++) {
                int i7 = i4 + 1;
                bArr[i4] = bArr2[i5];
                i4 = i7 + 1;
                bArr[i7] = bArr3[i6];
                i5 += pixelStride;
                i6 += pixelStride2;
            }
            i++;
            i3 = i4;
        }
        return bArr;
    }

    private static boolean isCropAspectRatioHasEffect(Size size, Rational rational) {
        int width = size.getWidth();
        size = size.getHeight();
        float numerator = (float) rational.getNumerator();
        rational = (float) rational.getDenominator();
        if (size == Math.round((((float) width) / numerator) * rational)) {
            if (width == Math.round((((float) size) / rational) * numerator)) {
                return null;
            }
        }
        return true;
    }

    private static Rational inverseRational(Rational rational) {
        if (rational == null) {
            return rational;
        }
        return new Rational(rational.getDenominator(), rational.getNumerator());
    }

    private static boolean shouldCropImage(ImageProxy imageProxy) {
        return new Size(imageProxy.getCropRect().width(), imageProxy.getCropRect().height()).equals(new Size(imageProxy.getWidth(), imageProxy.getHeight())) ^ 1;
    }

    private static byte[] jpegImageToJpegByteArray(ImageProxy imageProxy) throws CodecFailedException {
        ByteBuffer buffer = imageProxy.getPlanes()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return shouldCropImage(imageProxy) ? cropByteArray(bArr, imageProxy.getCropRect()) : bArr;
    }

    private static byte[] yuvImageToJpegByteArray(ImageProxy imageProxy) throws CodecFailedException {
        return nv21ToJpeg(yuv_420_888toNv21(imageProxy), imageProxy.getWidth(), imageProxy.getHeight(), shouldCropImage(imageProxy) ? imageProxy.getCropRect() : null);
    }
}
