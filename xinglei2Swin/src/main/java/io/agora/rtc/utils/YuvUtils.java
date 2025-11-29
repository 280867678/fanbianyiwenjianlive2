package io.agora.rtc.utils;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import io.agora.rtc.gl.JavaI420Buffer;
import io.agora.rtc.gl.VideoFrame.I420Buffer;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;

@TargetApi(21)
public class YuvUtils {
    public static final int I420 = 35;
    public static final int NV21 = 17;
    private static final String TAG = "YuvUtils";

    static class Plane {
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

    public static boolean supportedImageFormat(Image image) {
        image = image.getFormat();
        return (image == 17 || image == 35 || image == 842094169) ? true : null;
    }

    public static byte[] getImageData(Image image, int i) {
        int i2 = i;
        int i3 = 17;
        int i4 = 35;
        if (i2 != 35) {
            if (i2 != 17) {
                throw new IllegalArgumentException("only support COLOR_FormatI420 and COLOR_FormatNV21");
            }
        }
        if (supportedImageFormat(image)) {
            Rect cropRect = image.getCropRect();
            int format = image.getFormat();
            int width = cropRect.width();
            int height = cropRect.height();
            android.media.Image.Plane[] planes = image.getPlanes();
            int i5 = width * height;
            byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(format) * i5) / 8)];
            byte[] bArr2 = new byte[planes[0].getRowStride()];
            int i6 = 1;
            int i7 = 0;
            int i8 = 0;
            int i9 = 1;
            while (i7 < planes.length) {
                ByteBuffer buffer;
                int rowStride;
                int i10;
                int i11;
                Rect rect;
                int i12;
                int i13;
                if (i7 != 0) {
                    if (i7 != i6) {
                        if (i7 == 2) {
                            if (i2 == i4) {
                                double d = (double) i5;
                                Double.isNaN(d);
                                i8 = (int) (d * 1.25d);
                            } else if (i2 == i3) {
                                i8 = i5;
                            }
                        }
                        buffer = planes[i7].getBuffer();
                        rowStride = planes[i7].getRowStride();
                        i3 = planes[i7].getPixelStride();
                        i10 = i7 != 0 ? 0 : 1;
                        i4 = width >> i10;
                        i11 = height >> i10;
                        buffer.position(((cropRect.top >> i10) * rowStride) + ((cropRect.left >> i10) * i3));
                        i2 = 0;
                        while (i2 < i11) {
                            if (i3 == 1 || i9 != 1) {
                                rect = cropRect;
                                i12 = ((i4 - 1) * i3) + 1;
                                buffer.get(bArr2, 0, i12);
                                i13 = i8;
                                for (i8 = 0; i8 < i4; i8++) {
                                    bArr[i13] = bArr2[i8 * i3];
                                    i13 += i9;
                                }
                                i8 = i13;
                            } else {
                                buffer.get(bArr, i8, i4);
                                i8 += i4;
                                rect = cropRect;
                                i12 = i4;
                            }
                            if (i2 >= i11 - 1) {
                                buffer.position((buffer.position() + rowStride) - i12);
                            }
                            i2++;
                            cropRect = rect;
                        }
                        rect = cropRect;
                        i7++;
                        i2 = i;
                        i3 = 17;
                        i4 = 35;
                        i6 = 1;
                    } else if (i2 == i4) {
                        i8 = i5;
                    } else {
                        if (i2 == i3) {
                            i8 = i5 + 1;
                        }
                        buffer = planes[i7].getBuffer();
                        rowStride = planes[i7].getRowStride();
                        i3 = planes[i7].getPixelStride();
                        if (i7 != 0) {
                        }
                        i4 = width >> i10;
                        i11 = height >> i10;
                        buffer.position(((cropRect.top >> i10) * rowStride) + ((cropRect.left >> i10) * i3));
                        i2 = 0;
                        while (i2 < i11) {
                            if (i3 == 1) {
                            }
                            rect = cropRect;
                            i12 = ((i4 - 1) * i3) + 1;
                            buffer.get(bArr2, 0, i12);
                            i13 = i8;
                            for (i8 = 0; i8 < i4; i8++) {
                                bArr[i13] = bArr2[i8 * i3];
                                i13 += i9;
                            }
                            i8 = i13;
                            if (i2 >= i11 - 1) {
                                buffer.position((buffer.position() + rowStride) - i12);
                            }
                            i2++;
                            cropRect = rect;
                        }
                        rect = cropRect;
                        i7++;
                        i2 = i;
                        i3 = 17;
                        i4 = 35;
                        i6 = 1;
                    }
                    i9 = 2;
                    buffer = planes[i7].getBuffer();
                    rowStride = planes[i7].getRowStride();
                    i3 = planes[i7].getPixelStride();
                    if (i7 != 0) {
                    }
                    i4 = width >> i10;
                    i11 = height >> i10;
                    buffer.position(((cropRect.top >> i10) * rowStride) + ((cropRect.left >> i10) * i3));
                    i2 = 0;
                    while (i2 < i11) {
                        if (i3 == 1) {
                        }
                        rect = cropRect;
                        i12 = ((i4 - 1) * i3) + 1;
                        buffer.get(bArr2, 0, i12);
                        i13 = i8;
                        for (i8 = 0; i8 < i4; i8++) {
                            bArr[i13] = bArr2[i8 * i3];
                            i13 += i9;
                        }
                        i8 = i13;
                        if (i2 >= i11 - 1) {
                            buffer.position((buffer.position() + rowStride) - i12);
                        }
                        i2++;
                        cropRect = rect;
                    }
                    rect = cropRect;
                    i7++;
                    i2 = i;
                    i3 = 17;
                    i4 = 35;
                    i6 = 1;
                } else {
                    i8 = 0;
                }
                i9 = 1;
                buffer = planes[i7].getBuffer();
                rowStride = planes[i7].getRowStride();
                i3 = planes[i7].getPixelStride();
                if (i7 != 0) {
                }
                i4 = width >> i10;
                i11 = height >> i10;
                buffer.position(((cropRect.top >> i10) * rowStride) + ((cropRect.left >> i10) * i3));
                i2 = 0;
                while (i2 < i11) {
                    if (i3 == 1) {
                    }
                    rect = cropRect;
                    i12 = ((i4 - 1) * i3) + 1;
                    buffer.get(bArr2, 0, i12);
                    i13 = i8;
                    for (i8 = 0; i8 < i4; i8++) {
                        bArr[i13] = bArr2[i8 * i3];
                        i13 += i9;
                    }
                    i8 = i13;
                    if (i2 >= i11 - 1) {
                        buffer.position((buffer.position() + rowStride) - i12);
                    }
                    i2++;
                    cropRect = rect;
                }
                rect = cropRect;
                i7++;
                i2 = i;
                i3 = 17;
                i4 = 35;
                i6 = 1;
            }
            return bArr;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("can't convert Image to byte array, format ");
        stringBuilder.append(image.getFormat());
        throw new RuntimeException(stringBuilder.toString());
    }

    public static boolean writeNV21ToFile(byte[] bArr, int i, int i2, String str) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        bArr = new Rect(0, 0, i, i2);
        try {
            i = new File(str);
            i.createNewFile();
            i2 = new FileOutputStream(i);
            yuvImage.compressToJpeg(bArr, 100, i2);
            i2.flush();
            i2.close();
            return 1;
        } catch (byte[] bArr2) {
            Log.e(TAG, bArr2.toString());
            return false;
        }
    }

    public static void writeRawData(byte[] bArr, String str) {
        if (bArr != null) {
            if (bArr.length != 0) {
                try {
                    File file = new File(str);
                    file.createNewFile();
                    str = new BufferedOutputStream(new FileOutputStream(file));
                    str.write(bArr);
                    str.flush();
                    str.close();
                } catch (byte[] bArr2) {
                    Log.e(TAG, bArr2.toString());
                }
                return;
            }
        }
        return;
    }

    public static void write420ImageToFile(Image image, String str) {
        if (image != null) {
            try {
                YuvImage yuvImage = new YuvImage(yuv420toNV21(image), 17, image.getWidth(), image.getHeight(), null);
                OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                yuvImage.compressToJpeg(new Rect(0, 0, image.getWidth(), image.getHeight()), 100, byteArrayOutputStream);
                image = new File(str);
                image.createNewFile();
                str = new FileOutputStream(image);
                str.write(byteArrayOutputStream.toByteArray());
                str.flush();
                str.close();
            } catch (Image image2) {
                Log.e(TAG, image2.toString());
            }
            return;
        }
        return;
    }

    public static byte[] yuv420toNV21(Image image) {
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int width = cropRect.width();
        int height = cropRect.height();
        android.media.Image.Plane[] planes = image.getPlanes();
        int i = width * height;
        byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(format) * i) / 8)];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < planes.length) {
            if (i3 != 0) {
                if (i3 == i2) {
                    i4 = i + 1;
                } else if (i3 == 2) {
                    i4 = i;
                }
                i5 = 2;
            } else {
                i4 = 0;
                i5 = 1;
            }
            ByteBuffer buffer = planes[i3].getBuffer();
            int rowStride = planes[i3].getRowStride();
            int pixelStride = planes[i3].getPixelStride();
            int i6 = i3 == 0 ? 0 : 1;
            int i7 = width >> i6;
            i2 = height >> i6;
            int i8 = width;
            int i9 = height;
            buffer.position(((cropRect.top >> i6) * rowStride) + ((cropRect.left >> i6) * pixelStride));
            for (width = 0; width < i2; width++) {
                if (pixelStride == 1 && i5 == 1) {
                    buffer.get(bArr, i4, i7);
                    i4 += i7;
                    i6 = i7;
                } else {
                    i6 = ((i7 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i6);
                    int i10 = i4;
                    for (i4 = 0; i4 < i7; i4++) {
                        bArr[i10] = bArr2[i4 * pixelStride];
                        i10 += i5;
                    }
                    i4 = i10;
                }
                if (width < i2 - 1) {
                    buffer.position((buffer.position() + rowStride) - i6);
                }
            }
            i3++;
            width = i8;
            height = i9;
            i2 = 1;
        }
        return bArr;
    }

    public static byte[] yuv420toNV21(byte[] bArr, int i, int i2) {
        return yuv420toNV21(JavaI420Buffer.createYUV(bArr, i, i2), i, i2);
    }

    public static byte[] yuv420toNV21(I420Buffer i420Buffer, int i, int i2) {
        int i3 = i;
        int i4 = i2;
        Rect rect = new Rect(0, 0, i3, i4);
        Plane[] planeArr = new Plane[3];
        int i5 = 1;
        Plane plane = new Plane(i420Buffer.getDataY(), i420Buffer.getStrideY(), 1);
        Plane plane2 = new Plane(i420Buffer.getDataU(), i420Buffer.getStrideU(), 1);
        Plane plane3 = new Plane(i420Buffer.getDataV(), i420Buffer.getStrideV(), 1);
        planeArr[0] = plane;
        planeArr[1] = plane2;
        int i6 = 2;
        planeArr[2] = plane3;
        int i7 = i3 * i4;
        byte[] bArr = new byte[((ImageFormat.getBitsPerPixel(35) * i7) / 8)];
        byte[] bArr2 = new byte[planeArr[0].getRowStride()];
        int i8 = 0;
        int i9 = 0;
        int i10 = 1;
        while (i8 < planeArr.length) {
            if (i8 != 0) {
                if (i8 == i5) {
                    i9 = i7 + 1;
                } else if (i8 == i6) {
                    i9 = i7;
                }
                i10 = 2;
            } else {
                i9 = 0;
                i10 = 1;
            }
            ByteBuffer buffer = planeArr[i8].getBuffer();
            int rowStride = planeArr[i8].getRowStride();
            int pixelStride = planeArr[i8].getPixelStride();
            int i11 = i8 == 0 ? 0 : 1;
            i6 = i3 >> i11;
            int i12 = i4 >> i11;
            buffer.position(((rect.top >> i11) * rowStride) + ((rect.left >> i11) * pixelStride));
            i3 = 0;
            while (i3 < i12) {
                if (pixelStride == 1 && i10 == 1) {
                    buffer.get(bArr, i9, i6);
                    i9 += i6;
                    i4 = i6;
                } else {
                    i4 = ((i6 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i4);
                    i11 = i9;
                    for (i9 = 0; i9 < i6; i9++) {
                        bArr[i11] = bArr2[i9 * pixelStride];
                        i11 += i10;
                    }
                    i9 = i11;
                }
                if (i3 < i12 - 1) {
                    buffer.position((buffer.position() + rowStride) - i4);
                }
                i3++;
                i4 = i2;
            }
            i8++;
            i3 = i;
            i4 = i2;
            i6 = 2;
            i5 = 1;
        }
        return bArr;
    }

    public static void writeRgbaToFile(Buffer buffer, int i, int i2, String str) {
        try {
            File file = new File(str);
            file.createNewFile();
            str = new FileOutputStream(file);
            i = Bitmap.createBitmap(i, i2, Config.ARGB_8888);
            i.copyPixelsFromBuffer(buffer);
            i.compress(CompressFormat.JPEG, 50, str);
            str.flush();
            str.close();
        } catch (Buffer buffer2) {
            Log.e(TAG, buffer2.toString());
        }
    }
}
