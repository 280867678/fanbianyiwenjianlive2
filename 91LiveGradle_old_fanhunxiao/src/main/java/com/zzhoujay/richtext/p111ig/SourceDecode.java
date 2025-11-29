package com.zzhoujay.richtext.p111ig;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Movie;
import com.zzhoujay.richtext.ImageHolder;
import com.zzhoujay.richtext.drawable.GifDrawable;
import com.zzhoujay.richtext.ext.ImageKit;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* access modifiers changed from: package-private */
/* renamed from: com.zzhoujay.richtext.ig.SourceDecode */
public abstract class SourceDecode<T> {
    static SourceDecode<byte[]> BASE64_SOURCE_DECODE = new SourceDecode<byte[]>() {
        /* class com.zzhoujay.richtext.p111ig.SourceDecode.C48701 */

        /* access modifiers changed from: package-private */
        public void decodeSize(byte[] bArr, BitmapFactory.Options options) {
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }

        public ImageWrapper decodeAsBitmap(byte[] bArr, BitmapFactory.Options options) {
            return ImageWrapper.createAsBitmap(BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options));
        }

        /* access modifiers changed from: package-private */
        public ImageWrapper decodeAsGif(byte[] bArr, BitmapFactory.Options options) {
            return ImageWrapper.createAsGif(new GifDrawable(Movie.decodeByteArray(bArr, 0, bArr.length), options.outHeight, options.outWidth));
        }

        /* access modifiers changed from: package-private */
        public boolean isGif(byte[] bArr, BitmapFactory.Options options) {
            return ImageKit.isGif(bArr);
        }
    };
    static SourceDecode<InputStream> INPUT_STREAM_DECODE = new SourceDecode<InputStream>() {
        /* class com.zzhoujay.richtext.p111ig.SourceDecode.C48723 */

        /* access modifiers changed from: package-private */
        public void decodeSize(InputStream inputStream, BitmapFactory.Options options) {
            BufferedInputStream bufferedInputStream;
            if (inputStream instanceof BufferedInputStream) {
                bufferedInputStream = (BufferedInputStream) inputStream;
            } else {
                bufferedInputStream = new BufferedInputStream(inputStream);
            }
            if (options.inJustDecodeBounds) {
                bufferedInputStream.mark(1048576);
            }
            BitmapFactory.decodeStream(bufferedInputStream, null, options);
            if (options.inJustDecodeBounds) {
                try {
                    bufferedInputStream.reset();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        public ImageWrapper decodeAsBitmap(InputStream inputStream, BitmapFactory.Options options) {
            BufferedInputStream bufferedInputStream;
            if (inputStream instanceof BufferedInputStream) {
                bufferedInputStream = (BufferedInputStream) inputStream;
            } else {
                bufferedInputStream = new BufferedInputStream(inputStream);
            }
            if (options.inJustDecodeBounds) {
                bufferedInputStream.mark(1048576);
            }
            Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
            if (options.inJustDecodeBounds) {
                try {
                    bufferedInputStream.reset();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return ImageWrapper.createAsBitmap(decodeStream);
        }

        /* access modifiers changed from: package-private */
        public ImageWrapper decodeAsGif(InputStream inputStream, BitmapFactory.Options options) {
            return ImageWrapper.createAsGif(new GifDrawable(Movie.decodeStream(inputStream), options.outHeight, options.outWidth));
        }

        /* access modifiers changed from: package-private */
        public boolean isGif(InputStream inputStream, BitmapFactory.Options options) {
            return ImageKit.isGif(inputStream);
        }
    };
    static SourceDecode<String> LOCAL_FILE_SOURCE_DECODE = new SourceDecode<String>() {
        /* class com.zzhoujay.richtext.p111ig.SourceDecode.C48712 */

        /* access modifiers changed from: package-private */
        public void decodeSize(String str, BitmapFactory.Options options) {
            BitmapFactory.decodeFile(str, options);
        }

        public ImageWrapper decodeAsBitmap(String str, BitmapFactory.Options options) {
            return ImageWrapper.createAsBitmap(BitmapFactory.decodeFile(str, options));
        }

        /* access modifiers changed from: package-private */
        public ImageWrapper decodeAsGif(String str, BitmapFactory.Options options) {
            return ImageWrapper.createAsGif(new GifDrawable(Movie.decodeFile(str), options.outHeight, options.outWidth));
        }

        /* access modifiers changed from: package-private */
        public boolean isGif(String str, BitmapFactory.Options options) {
            return ImageKit.isGif(str);
        }
    };

    /* access modifiers changed from: package-private */
    public abstract ImageWrapper decodeAsBitmap(T t, BitmapFactory.Options options);

    /* access modifiers changed from: package-private */
    public abstract ImageWrapper decodeAsGif(T t, BitmapFactory.Options options);

    /* access modifiers changed from: package-private */
    public abstract void decodeSize(T t, BitmapFactory.Options options);

    /* access modifiers changed from: package-private */
    public abstract boolean isGif(T t, BitmapFactory.Options options);

    SourceDecode() {
    }

    /* access modifiers changed from: package-private */
    public ImageWrapper decode(ImageHolder imageHolder, T t, BitmapFactory.Options options) {
        if (!imageHolder.isAutoPlay() || (!imageHolder.isGif() && !isGif(t, options))) {
            return decodeAsBitmap(t, options);
        }
        imageHolder.setIsGif(true);
        return decodeAsGif(t, options);
    }
}
