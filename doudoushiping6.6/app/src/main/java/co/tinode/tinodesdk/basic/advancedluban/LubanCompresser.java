package co.tinode.tinodesdk.basic.advancedluban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p014f.C0460a;
import com.one.cucumber.utils.C10678bc;
import com.one.cucumber.utils.C10723w;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class LubanCompresser {
    private static final String TAG = "Luban Compress";
    private ByteArrayOutputStream mByteArrayOutputStream;
    private final LubanBuilder mLuban;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LubanCompresser(LubanBuilder lubanBuilder) {
        this.mLuban = lubanBuilder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC18590z<File> singleAction(final File file) {
        return AbstractC18590z.m15236c((Callable) new Callable<File>() { // from class: co.tinode.tinodesdk.basic.advancedluban.LubanCompresser.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public File call() throws Exception {
                LubanCompresser lubanCompresser = LubanCompresser.this;
                return lubanCompresser.compressImage(lubanCompresser.mLuban.gear, file);
            }
        }).m15250c(C17800b.m17022a()).m15425a(C17730a.m17310a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC18590z<List<File>> multiAction(List<File> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (final File file : list) {
            arrayList.add(AbstractC18590z.m15236c((Callable) new Callable<File>() { // from class: co.tinode.tinodesdk.basic.advancedluban.LubanCompresser.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public File call() throws Exception {
                    LubanCompresser lubanCompresser = LubanCompresser.this;
                    return lubanCompresser.compressImage(lubanCompresser.mLuban.gear, file);
                }
            }));
        }
        return AbstractC18590z.m15238c(arrayList, new AbstractC17774h<Object[], List<File>>() { // from class: co.tinode.tinodesdk.basic.advancedluban.LubanCompresser.3
            public List<File> apply(Object[] objArr) throws Exception {
                ArrayList arrayList2 = new ArrayList(objArr.length);
                for (Object obj : objArr) {
                    arrayList2.add((File) obj);
                }
                return arrayList2;
            }
        }).m15250c(C17800b.m17022a()).m15425a(C17730a.m17310a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File compressImage(int i, File file) throws IOException {
        if (i == 1) {
            return firstCompress(file);
        }
        if (i != 3) {
            return i != 4 ? file : customCompress(file);
        }
        return thirdCompress(file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
        if (r6 < 60.0d) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        r6 = 60.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
        if (r6 < 60.0d) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
        if (r6 < 100.0d) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0116, code lost:
        if (r6 < 100.0d) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
        if (r6 < 100.0d) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013e, code lost:
        r6 = 100.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0140, code lost:
        r0 = r4;
        r4 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File thirdCompress(@android.support.annotation.AbstractC0208af java.io.File r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tinodesdk.basic.advancedluban.LubanCompresser.thirdCompress(java.io.File):java.io.File");
    }

    private File firstCompress(@AbstractC0208af File file) throws IOException {
        long j;
        int i;
        int i2;
        int i3;
        char c;
        int i4;
        int i5;
        String cacheFilePath = getCacheFilePath();
        String absolutePath = file.getAbsolutePath();
        long length = file.length() / 5;
        int imageSpinAngle = getImageSpinAngle(absolutePath);
        int[] imageSize = getImageSize(absolutePath);
        int i6 = imageSize[0];
        int i7 = imageSize[1];
        int i8 = C10678bc.f36266a;
        if (i6 <= i7) {
            double d = imageSize[0];
            double d2 = imageSize[1];
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            if (d3 <= 1.0d && d3 > 0.5625d) {
                int i9 = imageSize[0] > 1280 ? C10678bc.f36266a : imageSize[0];
                i4 = (imageSize[1] * i9) / imageSize[0];
                length = 60;
                i5 = i9;
            } else if (d3 <= 0.5625d) {
                i4 = imageSize[1] > 720 ? 720 : imageSize[1];
                i5 = (imageSize[0] * i4) / imageSize[1];
            } else {
                length = 0;
                i5 = 0;
                i4 = 0;
            }
            j = length;
            i2 = i5;
            i = i4;
        } else {
            double d4 = imageSize[1];
            double d5 = imageSize[0];
            Double.isNaN(d4);
            Double.isNaN(d5);
            double d6 = d4 / d5;
            if (d6 <= 1.0d && d6 > 0.5625d) {
                if (imageSize[1] <= 1280) {
                    i8 = imageSize[1];
                }
                i2 = (imageSize[0] * i8) / imageSize[1];
                j = 60;
                i = i8;
            } else if (d6 <= 0.5625d) {
                if (imageSize[0] > 720) {
                    c = 1;
                    i3 = 720;
                } else {
                    i3 = imageSize[0];
                    c = 1;
                }
                i = (imageSize[c] * i3) / imageSize[0];
                j = length;
                i2 = i3;
            } else {
                j = 0;
                i2 = 0;
                i = 0;
            }
        }
        return compress(absolutePath, cacheFilePath, i2, i, imageSpinAngle, j);
    }

    private File customCompress(@AbstractC0208af File file) throws IOException {
        String cacheFilePath = getCacheFilePath();
        String absolutePath = file.getAbsolutePath();
        int imageSpinAngle = getImageSpinAngle(absolutePath);
        long length = (this.mLuban.maxSize <= 0 || ((long) this.mLuban.maxSize) >= file.length() / 1024) ? file.length() / 1024 : this.mLuban.maxSize;
        int[] imageSize = getImageSize(absolutePath);
        int i = imageSize[0];
        int i2 = imageSize[1];
        if (this.mLuban.maxSize > 0 && this.mLuban.maxSize < ((float) file.length()) / 1024.0f) {
            float sqrt = (float) Math.sqrt((((float) file.length()) / 1024.0f) / this.mLuban.maxSize);
            i = (int) (i / sqrt);
            i2 = (int) (i2 / sqrt);
        }
        if (this.mLuban.maxWidth > 0) {
            i = Math.min(i, this.mLuban.maxWidth);
        }
        if (this.mLuban.maxHeight > 0) {
            i2 = Math.min(i2, this.mLuban.maxHeight);
        }
        float min = Math.min(i / imageSize[0], i2 / imageSize[1]);
        return (((float) this.mLuban.maxSize) <= ((float) file.length()) / 1024.0f || min != 1.0f) ? compress(absolutePath, cacheFilePath, (int) (imageSize[0] * min), (int) (imageSize[1] * min), imageSpinAngle, length) : file;
    }

    private String getCacheFilePath() {
        StringBuilder sb = new StringBuilder("Luban_" + System.currentTimeMillis());
        if (this.mLuban.compressFormat == Bitmap.CompressFormat.WEBP) {
            sb.append(".webp");
        } else {
            sb.append(C10723w.f36402a);
        }
        return this.mLuban.cacheDir.getAbsolutePath() + File.separator + ((Object) sb);
    }

    public static int[] getImageSize(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeFile(str, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    private Bitmap compress(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        while (true) {
            if (i4 / i3 > i2 || i5 / i3 > i) {
                i3 *= 2;
            } else {
                options.inSampleSize = i3;
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeFile(str, options);
            }
        }
    }

    private int getImageSpinAngle(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(C0460a.f1921f, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException unused) {
            return 0;
        }
    }

    private File compress(String str, String str2, int i, int i2, int i3, long j) throws IOException {
        return saveImage(str2, rotatingImage(i3, compress(str, i, i2)), j);
    }

    private static Bitmap rotatingImage(int i, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private File saveImage(String str, Bitmap bitmap, long j) throws IOException {
        checkNotNull(bitmap, "Luban Compressbitmap cannot be null");
        File file = new File(str.substring(0, str.lastIndexOf("/")));
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = this.mByteArrayOutputStream;
        if (byteArrayOutputStream == null) {
            this.mByteArrayOutputStream = new ByteArrayOutputStream(bitmap.getWidth() * bitmap.getHeight());
        } else {
            byteArrayOutputStream.reset();
        }
        int i = 100;
        bitmap.compress(this.mLuban.compressFormat, 100, this.mByteArrayOutputStream);
        while (this.mByteArrayOutputStream.size() / 1024 > j && i > 6) {
            this.mByteArrayOutputStream.reset();
            i -= 6;
            bitmap.compress(this.mLuban.compressFormat, i, this.mByteArrayOutputStream);
        }
        bitmap.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        this.mByteArrayOutputStream.writeTo(fileOutputStream);
        fileOutputStream.close();
        return new File(str);
    }

    public static <T> T checkNotNull(T t, @AbstractC0209ag Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }
}
