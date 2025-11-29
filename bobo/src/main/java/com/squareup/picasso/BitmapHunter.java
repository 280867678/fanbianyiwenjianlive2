package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import android.os.Build;
import com.squareup.picasso.NetworkRequestHandler;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* access modifiers changed from: package-private */
public class BitmapHunter implements Runnable {
    private static final Object DECODE_LOCK = new Object();
    private static final RequestHandler ERRORING_HANDLER = new RequestHandler() {
        /* class com.squareup.picasso.BitmapHunter.AnonymousClass2 */

        @Override // com.squareup.picasso.RequestHandler
        public boolean canHandleRequest(Request request) {
            return true;
        }

        @Override // com.squareup.picasso.RequestHandler
        public RequestHandler.Result load(Request request, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + request);
        }
    };
    private static final ThreadLocal<StringBuilder> NAME_BUILDER = new ThreadLocal<StringBuilder>() {
        /* class com.squareup.picasso.BitmapHunter.AnonymousClass1 */

        /* access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };
    private static final AtomicInteger SEQUENCE_GENERATOR = new AtomicInteger();
    Action action;
    List<Action> actions;
    final Cache cache;
    final Request data;
    final Dispatcher dispatcher;
    Exception exception;
    int exifOrientation;
    Future<?> future;
    final String key;
    Picasso.LoadedFrom loadedFrom;
    final int memoryPolicy;
    int networkPolicy;
    final Picasso picasso;
    Picasso.Priority priority;
    final RequestHandler requestHandler;
    Bitmap result;
    int retryCount;
    final int sequence = SEQUENCE_GENERATOR.incrementAndGet();
    final Stats stats;

    static int getExifRotation(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    static int getExifTranslation(int i) {
        return (i == 2 || i == 7 || i == 4 || i == 5) ? -1 : 1;
    }

    private static boolean shouldResize(boolean z, int i, int i2, int i3, int i4) {
        return !z || (i3 != 0 && i > i3) || (i4 != 0 && i2 > i4);
    }

    BitmapHunter(Picasso picasso2, Dispatcher dispatcher2, Cache cache2, Stats stats2, Action action2, RequestHandler requestHandler2) {
        this.picasso = picasso2;
        this.dispatcher = dispatcher2;
        this.cache = cache2;
        this.stats = stats2;
        this.action = action2;
        this.key = action2.getKey();
        this.data = action2.getRequest();
        this.priority = action2.getPriority();
        this.memoryPolicy = action2.getMemoryPolicy();
        this.networkPolicy = action2.getNetworkPolicy();
        this.requestHandler = requestHandler2;
        this.retryCount = requestHandler2.getRetryCount();
    }

    static Bitmap decodeStream(Source source, Request request) throws IOException {
        BufferedSource buffer = Okio.buffer(source);
        boolean isWebPFile = Utils.isWebPFile(buffer);
        boolean z = request.purgeable && Build.VERSION.SDK_INT < 21;
        BitmapFactory.Options createBitmapOptions = RequestHandler.createBitmapOptions(request);
        boolean requiresInSampleSize = RequestHandler.requiresInSampleSize(createBitmapOptions);
        if (isWebPFile || z) {
            byte[] readByteArray = buffer.readByteArray();
            if (requiresInSampleSize) {
                BitmapFactory.decodeByteArray(readByteArray, 0, readByteArray.length, createBitmapOptions);
                RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, createBitmapOptions, request);
            }
            return BitmapFactory.decodeByteArray(readByteArray, 0, readByteArray.length, createBitmapOptions);
        }
        InputStream inputStream = buffer.inputStream();
        if (requiresInSampleSize) {
            MarkableInputStream markableInputStream = new MarkableInputStream(inputStream);
            markableInputStream.allowMarksToExpire(false);
            long savePosition = markableInputStream.savePosition(1024);
            BitmapFactory.decodeStream(markableInputStream, null, createBitmapOptions);
            RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, createBitmapOptions, request);
            markableInputStream.reset(savePosition);
            markableInputStream.allowMarksToExpire(true);
            inputStream = markableInputStream;
        }
        Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, createBitmapOptions);
        if (decodeStream != null) {
            return decodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    public void run() {
        try {
            updateThreadName(this.data);
            if (this.picasso.loggingEnabled) {
                Utils.log("Hunter", "executing", Utils.getLogIdsForHunter(this));
            }
            this.result = hunt();
            if (this.result == null) {
                this.dispatcher.dispatchFailed(this);
            } else {
                this.dispatcher.dispatchComplete(this);
            }
        } catch (NetworkRequestHandler.ResponseException e) {
            if (!NetworkPolicy.isOfflineOnly(e.networkPolicy) || e.code != 504) {
                this.exception = e;
            }
            this.dispatcher.dispatchFailed(this);
        } catch (IOException e2) {
            this.exception = e2;
            this.dispatcher.dispatchRetry(this);
        } catch (OutOfMemoryError e3) {
            StringWriter stringWriter = new StringWriter();
            this.stats.createSnapshot().dump(new PrintWriter(stringWriter));
            this.exception = new RuntimeException(stringWriter.toString(), e3);
            this.dispatcher.dispatchFailed(this);
        } catch (Exception e4) {
            this.exception = e4;
            this.dispatcher.dispatchFailed(this);
        } catch (Throwable th) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th;
        }
        Thread.currentThread().setName("Picasso-Idle");
    }

    /* access modifiers changed from: package-private */
    public Bitmap hunt() throws IOException {
        Bitmap bitmap;
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy)) {
            bitmap = this.cache.get(this.key);
            if (bitmap != null) {
                this.stats.dispatchCacheHit();
                this.loadedFrom = Picasso.LoadedFrom.MEMORY;
                if (this.picasso.loggingEnabled) {
                    Utils.log("Hunter", "decoded", this.data.logId(), "from cache");
                }
                return bitmap;
            }
        } else {
            bitmap = null;
        }
        this.networkPolicy = this.retryCount == 0 ? NetworkPolicy.OFFLINE.index : this.networkPolicy;
        RequestHandler.Result load = this.requestHandler.load(this.data, this.networkPolicy);
        if (load != null) {
            this.loadedFrom = load.getLoadedFrom();
            this.exifOrientation = load.getExifOrientation();
            bitmap = load.getBitmap();
            if (bitmap == null) {
                Source source = load.getSource();
                try {
                    bitmap = decodeStream(source, this.data);
                } finally {
                    try {
                        source.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        if (bitmap != null) {
            if (this.picasso.loggingEnabled) {
                Utils.log("Hunter", "decoded", this.data.logId());
            }
            this.stats.dispatchBitmapDecoded(bitmap);
            if (this.data.needsTransformation() || this.exifOrientation != 0) {
                synchronized (DECODE_LOCK) {
                    if (this.data.needsMatrixTransform() || this.exifOrientation != 0) {
                        bitmap = transformResult(this.data, bitmap, this.exifOrientation);
                        if (this.picasso.loggingEnabled) {
                            Utils.log("Hunter", "transformed", this.data.logId());
                        }
                    }
                    if (this.data.hasCustomTransformations()) {
                        bitmap = applyCustomTransformations(this.data.transformations, bitmap);
                        if (this.picasso.loggingEnabled) {
                            Utils.log("Hunter", "transformed", this.data.logId(), "from custom transformations");
                        }
                    }
                }
                if (bitmap != null) {
                    this.stats.dispatchBitmapTransformed(bitmap);
                }
            }
        }
        return bitmap;
    }

    /* access modifiers changed from: package-private */
    public void attach(Action action2) {
        boolean z = this.picasso.loggingEnabled;
        Request request = action2.request;
        if (this.action == null) {
            this.action = action2;
            if (z) {
                List<Action> list = this.actions;
                if (list == null || list.isEmpty()) {
                    Utils.log("Hunter", "joined", request.logId(), "to empty hunter");
                } else {
                    Utils.log("Hunter", "joined", request.logId(), Utils.getLogIdsForHunter(this, "to "));
                }
            }
        } else {
            if (this.actions == null) {
                this.actions = new ArrayList(3);
            }
            this.actions.add(action2);
            if (z) {
                Utils.log("Hunter", "joined", request.logId(), Utils.getLogIdsForHunter(this, "to "));
            }
            Picasso.Priority priority2 = action2.getPriority();
            if (priority2.ordinal() > this.priority.ordinal()) {
                this.priority = priority2;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void detach(Action action2) {
        boolean z;
        if (this.action == action2) {
            this.action = null;
            z = true;
        } else {
            List<Action> list = this.actions;
            z = list != null ? list.remove(action2) : false;
        }
        if (z && action2.getPriority() == this.priority) {
            this.priority = computeNewPriority();
        }
        if (this.picasso.loggingEnabled) {
            Utils.log("Hunter", "removed", action2.request.logId(), Utils.getLogIdsForHunter(this, "from "));
        }
    }

    private Picasso.Priority computeNewPriority() {
        Picasso.Priority priority2 = Picasso.Priority.LOW;
        List<Action> list = this.actions;
        boolean z = true;
        boolean z2 = list != null && !list.isEmpty();
        if (this.action == null && !z2) {
            z = false;
        }
        if (!z) {
            return priority2;
        }
        Action action2 = this.action;
        if (action2 != null) {
            priority2 = action2.getPriority();
        }
        if (z2) {
            int size = this.actions.size();
            for (int i = 0; i < size; i++) {
                Picasso.Priority priority3 = this.actions.get(i).getPriority();
                if (priority3.ordinal() > priority2.ordinal()) {
                    priority2 = priority3;
                }
            }
        }
        return priority2;
    }

    /* access modifiers changed from: package-private */
    public boolean cancel() {
        Future<?> future2;
        if (this.action != null) {
            return false;
        }
        List<Action> list = this.actions;
        if ((list == null || list.isEmpty()) && (future2 = this.future) != null && future2.cancel(false)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean isCancelled() {
        Future<?> future2 = this.future;
        return future2 != null && future2.isCancelled();
    }

    /* access modifiers changed from: package-private */
    public boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        if (!(this.retryCount > 0)) {
            return false;
        }
        this.retryCount--;
        return this.requestHandler.shouldRetry(z, networkInfo);
    }

    /* access modifiers changed from: package-private */
    public boolean supportsReplay() {
        return this.requestHandler.supportsReplay();
    }

    /* access modifiers changed from: package-private */
    public Bitmap getResult() {
        return this.result;
    }

    /* access modifiers changed from: package-private */
    public String getKey() {
        return this.key;
    }

    /* access modifiers changed from: package-private */
    public int getMemoryPolicy() {
        return this.memoryPolicy;
    }

    /* access modifiers changed from: package-private */
    public Request getData() {
        return this.data;
    }

    /* access modifiers changed from: package-private */
    public Action getAction() {
        return this.action;
    }

    /* access modifiers changed from: package-private */
    public Picasso getPicasso() {
        return this.picasso;
    }

    /* access modifiers changed from: package-private */
    public List<Action> getActions() {
        return this.actions;
    }

    /* access modifiers changed from: package-private */
    public Exception getException() {
        return this.exception;
    }

    /* access modifiers changed from: package-private */
    public Picasso.LoadedFrom getLoadedFrom() {
        return this.loadedFrom;
    }

    /* access modifiers changed from: package-private */
    public Picasso.Priority getPriority() {
        return this.priority;
    }

    static void updateThreadName(Request request) {
        String name = request.getName();
        StringBuilder sb = NAME_BUILDER.get();
        sb.ensureCapacity(name.length() + 8);
        sb.replace(8, sb.length(), name);
        Thread.currentThread().setName(sb.toString());
    }

    static BitmapHunter forRequest(Picasso picasso2, Dispatcher dispatcher2, Cache cache2, Stats stats2, Action action2) {
        Request request = action2.getRequest();
        List<RequestHandler> requestHandlers = picasso2.getRequestHandlers();
        int size = requestHandlers.size();
        for (int i = 0; i < size; i++) {
            RequestHandler requestHandler2 = requestHandlers.get(i);
            if (requestHandler2.canHandleRequest(request)) {
                return new BitmapHunter(picasso2, dispatcher2, cache2, stats2, action2, requestHandler2);
            }
        }
        return new BitmapHunter(picasso2, dispatcher2, cache2, stats2, action2, ERRORING_HANDLER);
    }

    static Bitmap applyCustomTransformations(List<Transformation> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            final Transformation transformation = list.get(i);
            try {
                Bitmap transform = transformation.transform(bitmap);
                if (transform == null) {
                    final StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(transformation.key());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    for (Transformation transformation2 : list) {
                        sb.append(transformation2.key());
                        sb.append('\n');
                    }
                    Picasso.HANDLER.post(new Runnable() {
                        /* class com.squareup.picasso.BitmapHunter.AnonymousClass4 */

                        public void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                } else if (transform == bitmap && bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() {
                        /* class com.squareup.picasso.BitmapHunter.AnonymousClass5 */

                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                } else if (transform == bitmap || bitmap.isRecycled()) {
                    i++;
                    bitmap = transform;
                } else {
                    Picasso.HANDLER.post(new Runnable() {
                        /* class com.squareup.picasso.BitmapHunter.AnonymousClass6 */

                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
            } catch (RuntimeException e) {
                Picasso.HANDLER.post(new Runnable() {
                    /* class com.squareup.picasso.BitmapHunter.AnonymousClass3 */

                    public void run() {
                        throw new RuntimeException("Transformation " + transformation.key() + " crashed with exception.", e);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x02c6  */
    static Bitmap transformResult(Request request, Bitmap bitmap, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        Matrix matrix;
        Bitmap createBitmap;
        int i6;
        int i7;
        int i8;
        Matrix matrix2;
        boolean z;
        int i9;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i10;
        int i11;
        float f9;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        float f12;
        boolean z2;
        int i15;
        int i16;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z3 = request.onlyScaleDown;
        Matrix matrix3 = new Matrix();
        if (request.needsMatrixTransform() || i != 0) {
            int i17 = request.targetWidth;
            int i18 = request.targetHeight;
            float f13 = request.rotationDegrees;
            if (f13 != 0.0f) {
                double d = (double) f13;
                double cos = Math.cos(Math.toRadians(d));
                double sin = Math.sin(Math.toRadians(d));
                if (request.hasRotationPivot) {
                    matrix3.setRotate(f13, request.rotationPivotX, request.rotationPivotY);
                    double d2 = (double) request.rotationPivotX;
                    double d3 = 1.0d - cos;
                    Double.isNaN(d2);
                    double d4 = (double) request.rotationPivotY;
                    Double.isNaN(d4);
                    double d5 = (d2 * d3) + (d4 * sin);
                    double d6 = (double) request.rotationPivotY;
                    Double.isNaN(d6);
                    double d7 = d6 * d3;
                    double d8 = (double) request.rotationPivotX;
                    Double.isNaN(d8);
                    double d9 = d7 - (d8 * sin);
                    double d10 = (double) request.targetWidth;
                    Double.isNaN(d10);
                    double d11 = (d10 * cos) + d5;
                    i9 = height;
                    z = z3;
                    double d12 = (double) request.targetWidth;
                    Double.isNaN(d12);
                    double d13 = (d12 * sin) + d9;
                    matrix2 = matrix3;
                    double d14 = (double) request.targetWidth;
                    Double.isNaN(d14);
                    i8 = width;
                    double d15 = (double) request.targetHeight;
                    Double.isNaN(d15);
                    double d16 = ((d14 * cos) + d5) - (d15 * sin);
                    double d17 = (double) request.targetWidth;
                    Double.isNaN(d17);
                    double d18 = (double) request.targetHeight;
                    Double.isNaN(d18);
                    double d19 = (d17 * sin) + d9 + (d18 * cos);
                    double d20 = (double) request.targetHeight;
                    Double.isNaN(d20);
                    double d21 = d5 - (d20 * sin);
                    double d22 = (double) request.targetHeight;
                    Double.isNaN(d22);
                    double d23 = (d22 * cos) + d9;
                    double max = Math.max(d21, Math.max(d16, Math.max(d5, d11)));
                    double min = Math.min(d21, Math.min(d16, Math.min(d5, d11)));
                    double max2 = Math.max(d23, Math.max(d19, Math.max(d9, d13)));
                    double min2 = Math.min(d23, Math.min(d19, Math.min(d9, d13)));
                    i17 = (int) Math.floor(max - min);
                    i18 = (int) Math.floor(max2 - min2);
                } else {
                    i8 = width;
                    i9 = height;
                    z = z3;
                    matrix3.setRotate(f13);
                    double d24 = (double) request.targetWidth;
                    Double.isNaN(d24);
                    double d25 = d24 * cos;
                    double d26 = (double) request.targetWidth;
                    Double.isNaN(d26);
                    double d27 = d26 * sin;
                    double d28 = (double) request.targetWidth;
                    Double.isNaN(d28);
                    double d29 = (double) request.targetHeight;
                    Double.isNaN(d29);
                    double d30 = (d28 * cos) - (d29 * sin);
                    double d31 = (double) request.targetWidth;
                    Double.isNaN(d31);
                    double d32 = (double) request.targetHeight;
                    Double.isNaN(d32);
                    double d33 = (d31 * sin) + (d32 * cos);
                    double d34 = (double) request.targetHeight;
                    Double.isNaN(d34);
                    double d35 = -(d34 * sin);
                    double d36 = (double) request.targetHeight;
                    Double.isNaN(d36);
                    double d37 = d36 * cos;
                    matrix2 = matrix3;
                    double max3 = Math.max(d35, Math.max(d30, Math.max(0.0d, d25)));
                    double min3 = Math.min(d35, Math.min(d30, Math.min(0.0d, d25)));
                    i18 = (int) Math.floor(Math.max(d37, Math.max(d33, Math.max(0.0d, d27))) - Math.min(d37, Math.min(d33, Math.min(0.0d, d27))));
                    i17 = (int) Math.floor(max3 - min3);
                }
            } else {
                i8 = width;
                i9 = height;
                z = z3;
                matrix2 = matrix3;
            }
            if (i != 0) {
                int exifRotation = getExifRotation(i);
                int exifTranslation = getExifTranslation(i);
                if (exifRotation != 0) {
                    matrix = matrix2;
                    matrix.preRotate((float) exifRotation);
                    if (exifRotation == 90 || exifRotation == 270) {
                        i18 = i17;
                        i17 = i18;
                    }
                } else {
                    matrix = matrix2;
                }
                if (exifTranslation != 1) {
                    matrix.postScale((float) exifTranslation, 1.0f);
                }
            } else {
                matrix = matrix2;
            }
            if (request.centerCrop) {
                if (i17 != 0) {
                    i11 = i8;
                    f9 = ((float) i17) / ((float) i11);
                    i10 = i9;
                } else {
                    i11 = i8;
                    i10 = i9;
                    f9 = ((float) i18) / ((float) i10);
                }
                if (i18 != 0) {
                    f11 = (float) i18;
                    f10 = (float) i10;
                } else {
                    f11 = (float) i17;
                    f10 = (float) i11;
                }
                float f14 = f11 / f10;
                if (f9 > f14) {
                    int ceil = (int) Math.ceil((double) (((float) i10) * (f14 / f9)));
                    if ((request.centerCropGravity & 48) == 48) {
                        i15 = 0;
                    } else if ((request.centerCropGravity & 80) == 80) {
                        i15 = i10 - ceil;
                    } else {
                        i15 = (i10 - ceil) / 2;
                    }
                    f12 = ((float) i18) / ((float) ceil);
                    i14 = i11;
                    i13 = ceil;
                    i12 = 0;
                    f14 = f9;
                    z2 = z;
                } else if (f9 < f14) {
                    int ceil2 = (int) Math.ceil((double) (((float) i11) * (f9 / f14)));
                    if ((request.centerCropGravity & 3) == 3) {
                        i16 = 0;
                    } else if ((request.centerCropGravity & 5) == 5) {
                        i16 = i11 - ceil2;
                    } else {
                        i16 = (i11 - ceil2) / 2;
                    }
                    float f15 = ((float) i17) / ((float) ceil2);
                    i12 = i16;
                    i14 = ceil2;
                    i13 = i10;
                    z2 = z;
                    i15 = 0;
                    f12 = f14;
                    f14 = f15;
                } else {
                    i14 = i11;
                    i13 = i10;
                    f12 = f14;
                    z2 = z;
                    i15 = 0;
                    i12 = 0;
                }
                if (shouldResize(z2, i11, i10, i17, i18)) {
                    matrix.preScale(f14, f12);
                }
                i4 = i15;
                i3 = i14;
                i2 = i13;
                i5 = i12;
                createBitmap = Bitmap.createBitmap(bitmap, i5, i4, i3, i2, matrix, true);
                if (createBitmap != bitmap) {
                    return bitmap;
                }
                bitmap.recycle();
                return createBitmap;
            }
            i6 = i9;
            i7 = i8;
            if (request.centerInside) {
                if (i17 != 0) {
                    f6 = (float) i17;
                    f5 = (float) i7;
                } else {
                    f6 = (float) i18;
                    f5 = (float) i6;
                }
                float f16 = f6 / f5;
                if (i18 != 0) {
                    f8 = (float) i18;
                    f7 = (float) i6;
                } else {
                    f8 = (float) i17;
                    f7 = (float) i7;
                }
                float f17 = f8 / f7;
                if (f16 >= f17) {
                    f16 = f17;
                }
                if (shouldResize(z, i7, i6, i17, i18)) {
                    matrix.preScale(f16, f16);
                }
            } else if (!((i17 == 0 && i18 == 0) || (i17 == i7 && i18 == i6))) {
                if (i17 != 0) {
                    f2 = (float) i17;
                    f = (float) i7;
                } else {
                    f2 = (float) i18;
                    f = (float) i6;
                }
                float f18 = f2 / f;
                if (i18 != 0) {
                    f4 = (float) i18;
                    f3 = (float) i6;
                } else {
                    f4 = (float) i17;
                    f3 = (float) i7;
                }
                float f19 = f4 / f3;
                if (shouldResize(z, i7, i6, i17, i18)) {
                    matrix.preScale(f18, f19);
                }
            }
        } else {
            i6 = height;
            matrix = matrix3;
            i7 = width;
        }
        i3 = i7;
        i2 = i6;
        i5 = 0;
        i4 = 0;
        createBitmap = Bitmap.createBitmap(bitmap, i5, i4, i3, i2, matrix, true);
        if (createBitmap != bitmap) {
        }
    }
}
