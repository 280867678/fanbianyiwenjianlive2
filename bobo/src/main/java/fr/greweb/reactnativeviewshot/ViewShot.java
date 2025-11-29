package fr.greweb.reactnativeviewshot;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.util.Base64;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.NativeViewHierarchyManager;
import com.facebook.react.uimanager.UIBlock;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.zip.Deflater;
import javax.annotation.Nullable;

public class ViewShot implements UIBlock {
    private static final int ARGB_SIZE = 4;
    static final String ERROR_UNABLE_TO_SNAPSHOT = "E_UNABLE_TO_SNAPSHOT";
    private static final int PREALLOCATE_SIZE = 65536;
    private static final Object guardBitmaps = new Object();
    private static byte[] outputBuffer = new byte[65536];
    private static final Set<Bitmap> weakBitmaps = Collections.newSetFromMap(new WeakHashMap());
    private final Activity currentActivity;
    private final String extension;
    @Formats
    private final int format;
    private final Integer height;
    private final File output;
    private final Promise promise;
    private final double quality;
    private final ReactApplicationContext reactContext;
    @Results
    private final String result;
    private final Boolean snapshotContentContainer;
    private final int tag;
    private final Integer width;

    public @interface Formats {
        public static final int JPEG = 0;
        public static final int PNG = 1;
        public static final int RAW = -1;
        public static final int WEBP = 2;
        public static final Bitmap.CompressFormat[] mapping = {Bitmap.CompressFormat.JPEG, Bitmap.CompressFormat.PNG, Bitmap.CompressFormat.WEBP};
    }

    public @interface Results {
        public static final String BASE_64 = "base64";
        public static final String DATA_URI = "data-uri";
        public static final String TEMP_FILE = "tmpfile";
        public static final String ZIP_BASE_64 = "zip-base64";
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    private static <T extends A, A> T cast(A a) {
        return a;
    }

    public ViewShot(int i, String str, @Formats int i2, double d, @Nullable Integer num, @Nullable Integer num2, File file, @Results String str2, Boolean bool, ReactApplicationContext reactApplicationContext, Activity activity, Promise promise2) {
        this.tag = i;
        this.extension = str;
        this.format = i2;
        this.quality = d;
        this.width = num;
        this.height = num2;
        this.output = file;
        this.result = str2;
        this.snapshotContentContainer = bool;
        this.reactContext = reactApplicationContext;
        this.currentActivity = activity;
        this.promise = promise2;
    }

    @Override // com.facebook.react.uimanager.UIBlock
    public void execute(NativeViewHierarchyManager nativeViewHierarchyManager) {
        View view;
        int i = this.tag;
        if (i == -1) {
            view = this.currentActivity.getWindow().getDecorView().findViewById(16908290);
        } else {
            view = nativeViewHierarchyManager.resolveView(i);
        }
        if (view == null) {
            Promise promise2 = this.promise;
            promise2.reject(ERROR_UNABLE_TO_SNAPSHOT, "No view found with reactTag: " + this.tag);
            return;
        }
        try {
            ReusableByteArrayOutputStream reusableByteArrayOutputStream = new ReusableByteArrayOutputStream(outputBuffer);
            reusableByteArrayOutputStream.setSize(proposeSize(view));
            outputBuffer = reusableByteArrayOutputStream.innerBuffer();
            if (Results.TEMP_FILE.equals(this.result) && -1 == this.format) {
                saveToRawFileOnDevice(view);
            } else if (!Results.TEMP_FILE.equals(this.result) || -1 == this.format) {
                if (!"base64".equals(this.result)) {
                    if (!Results.ZIP_BASE_64.equals(this.result)) {
                        if (Results.DATA_URI.equals(this.result)) {
                            saveToDataUriString(view);
                            return;
                        }
                        return;
                    }
                }
                saveToBase64String(view);
            } else {
                saveToTempFileOnDevice(view);
            }
        } catch (Throwable unused) {
            this.promise.reject(ERROR_UNABLE_TO_SNAPSHOT, "Failed to capture view snapshot");
        }
    }

    private void saveToTempFileOnDevice(@NonNull View view) throws IOException {
        captureView(view, new FileOutputStream(this.output));
        this.promise.resolve(Uri.fromFile(this.output).toString());
    }

    private void saveToRawFileOnDevice(@NonNull View view) throws IOException {
        String uri = Uri.fromFile(this.output).toString();
        FileOutputStream fileOutputStream = new FileOutputStream(this.output);
        ReusableByteArrayOutputStream reusableByteArrayOutputStream = new ReusableByteArrayOutputStream(outputBuffer);
        Point captureView = captureView(view, reusableByteArrayOutputStream);
        outputBuffer = reusableByteArrayOutputStream.innerBuffer();
        int size = reusableByteArrayOutputStream.size();
        fileOutputStream.write(String.format(Locale.US, "%d:%d|", Integer.valueOf(captureView.x), Integer.valueOf(captureView.y)).getBytes(Charset.forName(C.ASCII_NAME)));
        fileOutputStream.write(outputBuffer, 0, size);
        fileOutputStream.close();
        this.promise.resolve(uri);
    }

    private void saveToDataUriString(@NonNull View view) throws IOException {
        ReusableByteArrayOutputStream reusableByteArrayOutputStream = new ReusableByteArrayOutputStream(outputBuffer);
        captureView(view, reusableByteArrayOutputStream);
        outputBuffer = reusableByteArrayOutputStream.innerBuffer();
        String encodeToString = Base64.encodeToString(outputBuffer, 0, reusableByteArrayOutputStream.size(), 2);
        String str = "jpg".equals(this.extension) ? "jpeg" : this.extension;
        Promise promise2 = this.promise;
        promise2.resolve("data:image/" + str + ";base64," + encodeToString);
    }

    private void saveToBase64String(@NonNull View view) throws IOException {
        String str;
        boolean z = -1 == this.format;
        boolean equals = Results.ZIP_BASE_64.equals(this.result);
        ReusableByteArrayOutputStream reusableByteArrayOutputStream = new ReusableByteArrayOutputStream(outputBuffer);
        Point captureView = captureView(view, reusableByteArrayOutputStream);
        outputBuffer = reusableByteArrayOutputStream.innerBuffer();
        int size = reusableByteArrayOutputStream.size();
        String format2 = String.format(Locale.US, "%d:%d|", Integer.valueOf(captureView.x), Integer.valueOf(captureView.y));
        if (!z) {
            format2 = "";
        }
        if (equals) {
            Deflater deflater = new Deflater();
            deflater.setInput(outputBuffer, 0, size);
            deflater.finish();
            ReusableByteArrayOutputStream reusableByteArrayOutputStream2 = new ReusableByteArrayOutputStream(new byte[32]);
            byte[] bArr = new byte[1024];
            while (!deflater.finished()) {
                reusableByteArrayOutputStream2.write(bArr, 0, deflater.deflate(bArr));
            }
            str = format2 + Base64.encodeToString(reusableByteArrayOutputStream2.innerBuffer(), 0, reusableByteArrayOutputStream2.size(), 2);
        } else {
            str = format2 + Base64.encodeToString(outputBuffer, 0, size, 2);
        }
        this.promise.resolve(str);
    }

    @NonNull
    private List<View> getAllChildren(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            arrayList2.addAll(getAllChildren(viewGroup.getChildAt(i)));
        }
        return arrayList2;
    }

    private Point captureView(@NonNull View view, @NonNull OutputStream outputStream) throws IOException {
        try {
            return captureViewImpl(view, outputStream);
        } finally {
            outputStream.close();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x004c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x004c */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: android.view.TextureView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARNING: Unknown variable types count: 1 */
    private Point captureViewImpl(@NonNull View view, @NonNull OutputStream outputStream) {
        Bitmap bitmap;
        OutputStream outputStream2;
        int width2 = view.getWidth();
        int height2 = view.getHeight();
        if (width2 <= 0 || height2 <= 0) {
            throw new RuntimeException("Impossible to snapshot the view: view is invalid");
        }
        ?? r6 = 0;
        if (this.snapshotContentContainer.booleanValue()) {
            ScrollView scrollView = (ScrollView) view;
            int i = 0;
            for (int i2 = 0; i2 < scrollView.getChildCount(); i2++) {
                i += scrollView.getChildAt(i2).getHeight();
            }
            height2 = i;
        }
        Point point = new Point(width2, height2);
        Bitmap bitmapForScreenshot = getBitmapForScreenshot(width2, height2);
        Canvas canvas = new Canvas(bitmapForScreenshot);
        view.draw(canvas);
        Iterator<View> it2 = getAllChildren(view).iterator();
        while (it2.hasNext()) {
            View next = it2.next();
            if ((next instanceof TextureView) && next.getVisibility() == 0) {
                TextureView textureView = (TextureView) next;
                textureView.setOpaque(r6);
                Point parentOffsets = getParentOffsets(view, next);
                int left = next.getLeft() + next.getPaddingLeft() + parentOffsets.x;
                int top = next.getTop() + next.getPaddingTop() + parentOffsets.y;
                int width3 = next.getWidth();
                int height3 = next.getHeight();
                int i3 = r6 == true ? 1 : 0;
                int i4 = r6 == true ? 1 : 0;
                int i5 = r6 == true ? 1 : 0;
                int i6 = r6 == true ? 1 : 0;
                Rect rect = new Rect(i3, r6, width3, height3);
                RectF rectF = new RectF((float) left, (float) top, (float) (left + width3), (float) (top + height3));
                Bitmap bitmap2 = textureView.getBitmap(getBitmapForScreenshot(next.getWidth(), next.getHeight()));
                canvas.save();
                canvas.setMatrix(concatMatrix(view, next));
                canvas.drawBitmap(bitmap2, rect, rectF, (Paint) null);
                canvas.restore();
                recycleBitmap(bitmap2);
                it2 = it2;
                point = point;
                r6 = 0;
            }
        }
        Integer num = this.width;
        if (num == null || this.height == null || (num.intValue() == width2 && this.height.intValue() == height2)) {
            bitmap = bitmapForScreenshot;
        } else {
            bitmap = Bitmap.createScaledBitmap(bitmapForScreenshot, this.width.intValue(), this.height.intValue(), true);
            recycleBitmap(bitmapForScreenshot);
        }
        if (-1 == this.format) {
            outputStream2 = outputStream;
            if (outputStream2 instanceof ReusableByteArrayOutputStream) {
                int i7 = width2 * height2 * 4;
                ReusableByteArrayOutputStream reusableByteArrayOutputStream = (ReusableByteArrayOutputStream) cast(outputStream);
                bitmap.copyPixelsToBuffer(reusableByteArrayOutputStream.asBuffer(i7));
                reusableByteArrayOutputStream.setSize(i7);
                recycleBitmap(bitmap);
                return point;
            }
        } else {
            outputStream2 = outputStream;
        }
        bitmap.compress(Formats.mapping[this.format], (int) (this.quality * 100.0d), outputStream2);
        recycleBitmap(bitmap);
        return point;
    }

    @NonNull
    private Matrix concatMatrix(@NonNull View view, @NonNull View view2) {
        Matrix matrix = new Matrix();
        do {
            matrix.preConcat(view2.getMatrix());
            view2 = (View) view2.getParent();
        } while (view2 != view);
        return matrix;
    }

    @NonNull
    private Point getParentOffsets(@NonNull View view, @NonNull View view2) {
        View view3 = (View) view2.getParent();
        int i = 0;
        int i2 = 0;
        while (view3 != null && view3 != view) {
            i += view3.getLeft();
            i2 += view3.getTop();
            view3 = (View) view3.getParent();
        }
        return new Point(i, i2);
    }

    private static int proposeSize(@NonNull View view) {
        return Math.min(view.getWidth() * view.getHeight() * 4, 32);
    }

    private static void recycleBitmap(@NonNull Bitmap bitmap) {
        synchronized (guardBitmaps) {
            weakBitmaps.add(bitmap);
        }
    }

    @NonNull
    private static Bitmap getBitmapForScreenshot(int i, int i2) {
        synchronized (guardBitmaps) {
            for (Bitmap bitmap : weakBitmaps) {
                if (bitmap.getWidth() * bitmap.getHeight() <= i * i2) {
                    weakBitmaps.remove(bitmap);
                    bitmap.eraseColor(0);
                    return bitmap;
                }
            }
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
    }

    public static class ReusableByteArrayOutputStream extends ByteArrayOutputStream {
        private static final int MAX_ARRAY_SIZE = 2147483639;

        public ReusableByteArrayOutputStream(@NonNull byte[] bArr) {
            super(0);
            this.buf = bArr;
        }

        public byte[] innerBuffer() {
            return this.buf;
        }

        @NonNull
        public ByteBuffer asBuffer(int i) {
            if (this.buf.length < i) {
                grow(i);
            }
            return ByteBuffer.wrap(this.buf);
        }

        public void setSize(int i) {
            this.count = i;
        }

        /* access modifiers changed from: protected */
        public void grow(int i) {
            int length = this.buf.length << 1;
            if (length - i < 0) {
                length = i;
            }
            if (length - MAX_ARRAY_SIZE > 0) {
                length = hugeCapacity(i);
            }
            this.buf = Arrays.copyOf(this.buf, length);
        }

        protected static int hugeCapacity(int i) {
            if (i < 0) {
                throw new OutOfMemoryError();
            } else if (i > MAX_ARRAY_SIZE) {
                return Integer.MAX_VALUE;
            } else {
                return MAX_ARRAY_SIZE;
            }
        }
    }
}
