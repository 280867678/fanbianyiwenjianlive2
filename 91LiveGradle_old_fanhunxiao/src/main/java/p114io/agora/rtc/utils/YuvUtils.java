package p114io.agora.rtc.utils;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import p114io.agora.rtc.p115gl.JavaI420Buffer;
import p114io.agora.rtc.p115gl.VideoFrame;

@TargetApi(21)
/* renamed from: io.agora.rtc.utils.YuvUtils */
public class YuvUtils {
    public static final int I420 = 35;
    public static final int NV21 = 17;
    private static final String TAG = "YuvUtils";

    public static boolean supportedImageFormat(Image image) {
        int format = image.getFormat();
        return format == 17 || format == 35 || format == 842094169;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009a  */
    public static byte[] getImageData(Image image, int i) {
        int i2;
        int i3;
        Rect rect;
        int i4;
        int i5 = i;
        int i6 = 17;
        int i7 = 35;
        if (i5 != 35 && i5 != 17) {
            throw new IllegalArgumentException("only support COLOR_FormatI420 and COLOR_FormatNV21");
        } else if (supportedImageFormat(image)) {
            Rect cropRect = image.getCropRect();
            int format = image.getFormat();
            int width = cropRect.width();
            int height = cropRect.height();
            Image.Plane[] planes = image.getPlanes();
            int i8 = width * height;
            byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(format) * i8) / 8)];
            byte[] bArr2 = new byte[planes[0].getRowStride()];
            int i9 = 1;
            int i10 = 0;
            int i11 = 0;
            int i12 = 1;
            while (i10 < planes.length) {
                if (i10 != 0) {
                    if (i10 != i9) {
                        if (i10 == 2) {
                            if (i5 == i7) {
                                i11 = (int) (((double) i8) * 1.25d);
                            } else if (i5 == i6) {
                                i11 = i8;
                            }
                        }
                        ByteBuffer buffer = planes[i10].getBuffer();
                        int rowStride = planes[i10].getRowStride();
                        int pixelStride = planes[i10].getPixelStride();
                        int i13 = i10 != 0 ? 0 : 1;
                        int i14 = width >> i13;
                        i2 = height >> i13;
                        buffer.position(((cropRect.top >> i13) * rowStride) + ((cropRect.left >> i13) * pixelStride));
                        i3 = 0;
                        while (i3 < i2) {
                            if (pixelStride == 1 && i12 == 1) {
                                buffer.get(bArr, i11, i14);
                                i11 += i14;
                                rect = cropRect;
                                i4 = i14;
                            } else {
                                rect = cropRect;
                                i4 = ((i14 - 1) * pixelStride) + 1;
                                buffer.get(bArr2, 0, i4);
                                int i15 = i11;
                                for (int i16 = 0; i16 < i14; i16++) {
                                    bArr[i15] = bArr2[i16 * pixelStride];
                                    i15 += i12;
                                }
                                i11 = i15;
                            }
                            if (i3 < i2 - 1) {
                                buffer.position((buffer.position() + rowStride) - i4);
                            }
                            i3++;
                            cropRect = rect;
                        }
                        i10++;
                        i5 = i;
                        i6 = 17;
                        i7 = 35;
                        i9 = 1;
                    } else if (i5 == i7) {
                        i11 = i8;
                    } else {
                        if (i5 == i6) {
                            i11 = i8 + 1;
                        }
                        ByteBuffer buffer2 = planes[i10].getBuffer();
                        int rowStride2 = planes[i10].getRowStride();
                        int pixelStride2 = planes[i10].getPixelStride();
                        if (i10 != 0) {
                        }
                        int i142 = width >> i13;
                        i2 = height >> i13;
                        buffer2.position(((cropRect.top >> i13) * rowStride2) + ((cropRect.left >> i13) * pixelStride2));
                        i3 = 0;
                        while (i3 < i2) {
                        }
                        i10++;
                        i5 = i;
                        i6 = 17;
                        i7 = 35;
                        i9 = 1;
                    }
                    i12 = 2;
                    ByteBuffer buffer22 = planes[i10].getBuffer();
                    int rowStride22 = planes[i10].getRowStride();
                    int pixelStride22 = planes[i10].getPixelStride();
                    if (i10 != 0) {
                    }
                    int i1422 = width >> i13;
                    i2 = height >> i13;
                    buffer22.position(((cropRect.top >> i13) * rowStride22) + ((cropRect.left >> i13) * pixelStride22));
                    i3 = 0;
                    while (i3 < i2) {
                    }
                    i10++;
                    i5 = i;
                    i6 = 17;
                    i7 = 35;
                    i9 = 1;
                } else {
                    i11 = 0;
                }
                i12 = 1;
                ByteBuffer buffer222 = planes[i10].getBuffer();
                int rowStride222 = planes[i10].getRowStride();
                int pixelStride222 = planes[i10].getPixelStride();
                if (i10 != 0) {
                }
                int i14222 = width >> i13;
                i2 = height >> i13;
                buffer222.position(((cropRect.top >> i13) * rowStride222) + ((cropRect.left >> i13) * pixelStride222));
                i3 = 0;
                while (i3 < i2) {
                }
                i10++;
                i5 = i;
                i6 = 17;
                i7 = 35;
                i9 = 1;
            }
            return bArr;
        } else {
            throw new RuntimeException("can't convert Image to byte array, format " + image.getFormat());
        }
    }

    public static boolean writeNV21ToFile(byte[] bArr, int i, int i2, String str) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        Rect rect = new Rect(0, 0, i, i2);
        try {
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            yuvImage.compressToJpeg(rect, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (IOException e) {
            Log.e(TAG, e.toString());
            return false;
        }
    }

    public static void writeRawData(byte[] bArr, String str) {
        if (bArr != null && bArr.length != 0) {
            try {
                File file = new File(str);
                file.createNewFile();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            } catch (IOException e) {
                Log.e(TAG, e.toString());
            }
        }
    }

    public static void write420ImageToFile(Image image, String str) {
        if (image != null) {
            try {
                YuvImage yuvImage = new YuvImage(yuv420toNV21(image), 17, image.getWidth(), image.getHeight(), null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                yuvImage.compressToJpeg(new Rect(0, 0, image.getWidth(), image.getHeight()), 100, byteArrayOutputStream);
                File file = new File(str);
                file.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e) {
                Log.e(TAG, e.toString());
            }
        }
    }

    public static byte[] yuv420toNV21(Image image) {
        int i;
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int width = cropRect.width();
        int height = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i2 = width * height;
        byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(format) * i2) / 8)];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        while (i4 < planes.length) {
            if (i4 != 0) {
                if (i4 == i3) {
                    i5 = i2 + 1;
                } else if (i4 == 2) {
                    i5 = i2;
                }
                i6 = 2;
            } else {
                i5 = 0;
                i6 = 1;
            }
            ByteBuffer buffer = planes[i4].getBuffer();
            int rowStride = planes[i4].getRowStride();
            int pixelStride = planes[i4].getPixelStride();
            int i7 = i4 == 0 ? 0 : 1;
            int i8 = width >> i7;
            int i9 = height >> i7;
            buffer.position(((cropRect.top >> i7) * rowStride) + ((cropRect.left >> i7) * pixelStride));
            for (int i10 = 0; i10 < i9; i10++) {
                if (pixelStride == 1 && i6 == 1) {
                    buffer.get(bArr, i5, i8);
                    i5 += i8;
                    i = i8;
                } else {
                    i = ((i8 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i);
                    int i11 = i5;
                    for (int i12 = 0; i12 < i8; i12++) {
                        bArr[i11] = bArr2[i12 * pixelStride];
                        i11 += i6;
                    }
                    i5 = i11;
                }
                if (i10 < i9 - 1) {
                    buffer.position((buffer.position() + rowStride) - i);
                }
            }
            i4++;
            width = width;
            height = height;
            i3 = 1;
        }
        return bArr;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: io.agora.rtc.utils.YuvUtils$Plane */
    public static class Plane {
        private ByteBuffer buffer;
        private int pixelStride;
        private int rowStride;

        public Plane(ByteBuffer byteBuffer, int i, int i2) {
            this.buffer = byteBuffer;
            this.rowStride = i;
            this.pixelStride = i2;
        }

        public ByteBuffer getBuffer() {
            return this.buffer;
        }

        public int getRowStride() {
            return this.rowStride;
        }

        public int getPixelStride() {
            return this.pixelStride;
        }
    }

    public static byte[] yuv420toNV21(byte[] bArr, int i, int i2) {
        return yuv420toNV21(JavaI420Buffer.createYUV(bArr, i, i2), i, i2);
    }

    public static byte[] yuv420toNV21(VideoFrame.I420Buffer i420Buffer, int i, int i2) {
        int i3;
        int i4 = i;
        int i5 = i2;
        Rect rect = new Rect(0, 0, i4, i5);
        int i6 = 1;
        int i7 = 2;
        Plane[] planeArr = {new Plane(i420Buffer.getDataY(), i420Buffer.getStrideY(), 1), new Plane(i420Buffer.getDataU(), i420Buffer.getStrideU(), 1), new Plane(i420Buffer.getDataV(), i420Buffer.getStrideV(), 1)};
        int i8 = i4 * i5;
        byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(35) * i8) / 8)];
        byte[] bArr2 = new byte[planeArr[0].getRowStride()];
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i9 < planeArr.length) {
            if (i9 != 0) {
                if (i9 == i6) {
                    i10 = i8 + 1;
                } else if (i9 == i7) {
                    i10 = i8;
                }
                i11 = 2;
            } else {
                i10 = 0;
                i11 = 1;
            }
            ByteBuffer buffer = planeArr[i9].getBuffer();
            int rowStride = planeArr[i9].getRowStride();
            int pixelStride = planeArr[i9].getPixelStride();
            int i12 = i9 == 0 ? 0 : 1;
            int i13 = i4 >> i12;
            int i14 = i5 >> i12;
            buffer.position(((rect.top >> i12) * rowStride) + ((rect.left >> i12) * pixelStride));
            for (int i15 = 0; i15 < i14; i15++) {
                if (pixelStride == 1 && i11 == 1) {
                    buffer.get(bArr, i10, i13);
                    i10 += i13;
                    i3 = i13;
                } else {
                    i3 = ((i13 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i3);
                    int i16 = i10;
                    for (int i17 = 0; i17 < i13; i17++) {
                        bArr[i16] = bArr2[i17 * pixelStride];
                        i16 += i11;
                    }
                    i10 = i16;
                }
                if (i15 < i14 - 1) {
                    buffer.position((buffer.position() + rowStride) - i3);
                }
            }
            i9++;
            i4 = i;
            i5 = i2;
            i7 = 2;
            i6 = 1;
        }
        return bArr;
    }

    public static void writeRgbaToFile(Buffer buffer, int i, int i2, String str) {
        try {
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(buffer);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e(TAG, e.toString());
        }
    }
}
