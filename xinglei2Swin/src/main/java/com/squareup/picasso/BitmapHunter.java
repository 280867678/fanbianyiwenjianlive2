package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import com.squareup.picasso.Picasso.LoadedFrom;
import com.squareup.picasso.Picasso.Priority;
import com.squareup.picasso.RequestHandler.Result;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Okio;
import okio.Source;

class BitmapHunter implements Runnable {
    private static final Object DECODE_LOCK = new Object();
    private static final RequestHandler ERRORING_HANDLER = new RequestHandler() {
        public boolean canHandleRequest(Request request) {
            return true;
        }

        public Result load(Request request, int i) throws IOException {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unrecognized type of request: ");
            stringBuilder.append(request);
            throw new IllegalStateException(stringBuilder.toString());
        }
    };
    private static final ThreadLocal<StringBuilder> NAME_BUILDER = new ThreadLocal<StringBuilder>() {
        protected StringBuilder initialValue() {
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
    LoadedFrom loadedFrom;
    final int memoryPolicy;
    int networkPolicy;
    final Picasso picasso;
    Priority priority;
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
        if (z && (i3 == 0 || i <= i3)) {
            if (i4 == 0 || i2 <= i4) {
                return false;
            }
        }
        return true;
    }

    BitmapHunter(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action, RequestHandler requestHandler) {
        this.picasso = picasso;
        this.dispatcher = dispatcher;
        this.cache = cache;
        this.stats = stats;
        this.action = action;
        this.key = action.getKey();
        this.data = action.getRequest();
        this.priority = action.getPriority();
        this.memoryPolicy = action.getMemoryPolicy();
        this.networkPolicy = action.getNetworkPolicy();
        this.requestHandler = requestHandler;
        this.retryCount = requestHandler.getRetryCount();
    }

    static Bitmap decodeStream(Source source, Request request) throws IOException {
        source = Okio.buffer(source);
        boolean isWebPFile = Utils.isWebPFile(source);
        Object obj = (!request.purgeable || VERSION.SDK_INT >= 21) ? null : 1;
        Options createBitmapOptions = RequestHandler.createBitmapOptions(request);
        boolean requiresInSampleSize = RequestHandler.requiresInSampleSize(createBitmapOptions);
        if (!isWebPFile) {
            if (obj == null) {
                source = source.inputStream();
                if (requiresInSampleSize) {
                    InputStream markableInputStream = new MarkableInputStream(source);
                    markableInputStream.allowMarksToExpire(false);
                    long savePosition = markableInputStream.savePosition(1024);
                    BitmapFactory.decodeStream(markableInputStream, null, createBitmapOptions);
                    RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, createBitmapOptions, request);
                    markableInputStream.reset(savePosition);
                    markableInputStream.allowMarksToExpire(true);
                    source = markableInputStream;
                }
                source = BitmapFactory.decodeStream(source, null, createBitmapOptions);
                if (source != null) {
                    return source;
                }
                throw new IOException("Failed to decode stream.");
            }
        }
        source = source.readByteArray();
        if (requiresInSampleSize) {
            BitmapFactory.decodeByteArray(source, 0, source.length, createBitmapOptions);
            RequestHandler.calculateInSampleSize(request.targetWidth, request.targetHeight, createBitmapOptions, request);
        }
        return BitmapFactory.decodeByteArray(source, 0, source.length, createBitmapOptions);
    }

    public void run() {
        String str = "Picasso-Idle";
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
        } catch (Exception e) {
            if (!(NetworkPolicy.isOfflineOnly(e.networkPolicy) && e.code == 504)) {
                this.exception = e;
            }
            this.dispatcher.dispatchFailed(this);
        } catch (Exception e2) {
            this.exception = e2;
            this.dispatcher.dispatchRetry(this);
        } catch (Throwable e3) {
            Writer stringWriter = new StringWriter();
            this.stats.createSnapshot().dump(new PrintWriter(stringWriter));
            this.exception = new RuntimeException(stringWriter.toString(), e3);
            this.dispatcher.dispatchFailed(this);
        } catch (Exception e22) {
            this.exception = e22;
            this.dispatcher.dispatchFailed(this);
        } catch (Throwable th) {
            Thread.currentThread().setName(str);
        }
        Thread.currentThread().setName(str);
    }

    android.graphics.Bitmap hunt() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.memoryPolicy;
        r0 = com.squareup.picasso.MemoryPolicy.shouldReadFromMemoryCache(r0);
        if (r0 == 0) goto L_0x0031;
    L_0x0008:
        r0 = r6.cache;
        r1 = r6.key;
        r0 = r0.get(r1);
        if (r0 == 0) goto L_0x0032;
    L_0x0012:
        r1 = r6.stats;
        r1.dispatchCacheHit();
        r1 = com.squareup.picasso.Picasso.LoadedFrom.MEMORY;
        r6.loadedFrom = r1;
        r1 = r6.picasso;
        r1 = r1.loggingEnabled;
        if (r1 == 0) goto L_0x0030;
    L_0x0021:
        r1 = r6.data;
        r1 = r1.logId();
        r2 = "Hunter";
        r3 = "decoded";
        r4 = "from cache";
        com.squareup.picasso.Utils.log(r2, r3, r1, r4);
    L_0x0030:
        return r0;
    L_0x0031:
        r0 = 0;
    L_0x0032:
        r1 = r6.retryCount;
        if (r1 != 0) goto L_0x003b;
    L_0x0036:
        r1 = com.squareup.picasso.NetworkPolicy.OFFLINE;
        r1 = r1.index;
        goto L_0x003d;
    L_0x003b:
        r1 = r6.networkPolicy;
    L_0x003d:
        r6.networkPolicy = r1;
        r1 = r6.requestHandler;
        r2 = r6.data;
        r3 = r6.networkPolicy;
        r1 = r1.load(r2, r3);
        if (r1 == 0) goto L_0x0071;
    L_0x004b:
        r0 = r1.getLoadedFrom();
        r6.loadedFrom = r0;
        r0 = r1.getExifOrientation();
        r6.exifOrientation = r0;
        r0 = r1.getBitmap();
        if (r0 != 0) goto L_0x0071;
    L_0x005d:
        r0 = r1.getSource();
        r1 = r6.data;	 Catch:{ all -> 0x006c }
        r1 = decodeStream(r0, r1);	 Catch:{ all -> 0x006c }
        r0.close();	 Catch:{ IOException -> 0x006a }
    L_0x006a:
        r0 = r1;
        goto L_0x0071;
    L_0x006c:
        r1 = move-exception;
        r0.close();	 Catch:{ IOException -> 0x0070 }
    L_0x0070:
        throw r1;
    L_0x0071:
        if (r0 == 0) goto L_0x00f2;
    L_0x0073:
        r1 = r6.picasso;
        r1 = r1.loggingEnabled;
        if (r1 == 0) goto L_0x0086;
    L_0x0079:
        r1 = r6.data;
        r1 = r1.logId();
        r2 = "Hunter";
        r3 = "decoded";
        com.squareup.picasso.Utils.log(r2, r3, r1);
    L_0x0086:
        r1 = r6.stats;
        r1.dispatchBitmapDecoded(r0);
        r1 = r6.data;
        r1 = r1.needsTransformation();
        if (r1 != 0) goto L_0x0097;
    L_0x0093:
        r1 = r6.exifOrientation;
        if (r1 == 0) goto L_0x00f2;
    L_0x0097:
        r1 = DECODE_LOCK;
        monitor-enter(r1);
        r2 = r6.data;	 Catch:{ all -> 0x00ef }
        r2 = r2.needsMatrixTransform();	 Catch:{ all -> 0x00ef }
        if (r2 != 0) goto L_0x00a6;	 Catch:{ all -> 0x00ef }
    L_0x00a2:
        r2 = r6.exifOrientation;	 Catch:{ all -> 0x00ef }
        if (r2 == 0) goto L_0x00c1;	 Catch:{ all -> 0x00ef }
    L_0x00a6:
        r2 = r6.data;	 Catch:{ all -> 0x00ef }
        r3 = r6.exifOrientation;	 Catch:{ all -> 0x00ef }
        r0 = transformResult(r2, r0, r3);	 Catch:{ all -> 0x00ef }
        r2 = r6.picasso;	 Catch:{ all -> 0x00ef }
        r2 = r2.loggingEnabled;	 Catch:{ all -> 0x00ef }
        if (r2 == 0) goto L_0x00c1;	 Catch:{ all -> 0x00ef }
    L_0x00b4:
        r2 = "Hunter";	 Catch:{ all -> 0x00ef }
        r3 = "transformed";	 Catch:{ all -> 0x00ef }
        r4 = r6.data;	 Catch:{ all -> 0x00ef }
        r4 = r4.logId();	 Catch:{ all -> 0x00ef }
        com.squareup.picasso.Utils.log(r2, r3, r4);	 Catch:{ all -> 0x00ef }
    L_0x00c1:
        r2 = r6.data;	 Catch:{ all -> 0x00ef }
        r2 = r2.hasCustomTransformations();	 Catch:{ all -> 0x00ef }
        if (r2 == 0) goto L_0x00e6;	 Catch:{ all -> 0x00ef }
    L_0x00c9:
        r2 = r6.data;	 Catch:{ all -> 0x00ef }
        r2 = r2.transformations;	 Catch:{ all -> 0x00ef }
        r0 = applyCustomTransformations(r2, r0);	 Catch:{ all -> 0x00ef }
        r2 = r6.picasso;	 Catch:{ all -> 0x00ef }
        r2 = r2.loggingEnabled;	 Catch:{ all -> 0x00ef }
        if (r2 == 0) goto L_0x00e6;	 Catch:{ all -> 0x00ef }
    L_0x00d7:
        r2 = "Hunter";	 Catch:{ all -> 0x00ef }
        r3 = "transformed";	 Catch:{ all -> 0x00ef }
        r4 = r6.data;	 Catch:{ all -> 0x00ef }
        r4 = r4.logId();	 Catch:{ all -> 0x00ef }
        r5 = "from custom transformations";	 Catch:{ all -> 0x00ef }
        com.squareup.picasso.Utils.log(r2, r3, r4, r5);	 Catch:{ all -> 0x00ef }
    L_0x00e6:
        monitor-exit(r1);	 Catch:{ all -> 0x00ef }
        if (r0 == 0) goto L_0x00f2;
    L_0x00e9:
        r1 = r6.stats;
        r1.dispatchBitmapTransformed(r0);
        goto L_0x00f2;
    L_0x00ef:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x00ef }
        throw r0;
    L_0x00f2:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.BitmapHunter.hunt():android.graphics.Bitmap");
    }

    void attach(Action action) {
        boolean z = this.picasso.loggingEnabled;
        Request request = action.request;
        String str = "to ";
        String str2 = "joined";
        String str3 = "Hunter";
        if (this.action == null) {
            this.action = action;
            if (z) {
                action = this.actions;
                if (action != null) {
                    if (action.isEmpty() == null) {
                        Utils.log(str3, str2, request.logId(), Utils.getLogIdsForHunter(this, str));
                    }
                }
                Utils.log(str3, str2, request.logId(), "to empty hunter");
            }
            return;
        }
        if (this.actions == null) {
            this.actions = new ArrayList(3);
        }
        this.actions.add(action);
        if (z) {
            Utils.log(str3, str2, request.logId(), Utils.getLogIdsForHunter(this, str));
        }
        action = action.getPriority();
        if (action.ordinal() > this.priority.ordinal()) {
            this.priority = action;
        }
    }

    void detach(Action action) {
        boolean z;
        if (this.action == action) {
            this.action = null;
            z = true;
        } else {
            List list = this.actions;
            z = list != null ? list.remove(action) : false;
        }
        if (z && action.getPriority() == this.priority) {
            this.priority = computeNewPriority();
        }
        if (this.picasso.loggingEnabled) {
            Utils.log("Hunter", "removed", action.request.logId(), Utils.getLogIdsForHunter(this, "from "));
        }
    }

    private Priority computeNewPriority() {
        Priority priority = Priority.LOW;
        List list = this.actions;
        Object obj = 1;
        Object obj2 = (list == null || list.isEmpty()) ? null : 1;
        if (this.action == null) {
            if (obj2 == null) {
                obj = null;
            }
        }
        if (obj == null) {
            return priority;
        }
        Action action = this.action;
        if (action != null) {
            priority = action.getPriority();
        }
        if (obj2 != null) {
            int size = this.actions.size();
            for (int i = 0; i < size; i++) {
                Enum priority2 = ((Action) this.actions.get(i)).getPriority();
                if (priority2.ordinal() > priority.ordinal()) {
                    priority = priority2;
                }
            }
        }
        return priority;
    }

    boolean cancel() {
        if (this.action != null) {
            return false;
        }
        List list = this.actions;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        Future future = this.future;
        if (future == null || !future.cancel(false)) {
            return false;
        }
        return true;
    }

    boolean isCancelled() {
        Future future = this.future;
        return future != null && future.isCancelled();
    }

    boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        if ((this.retryCount > 0 ? 1 : null) == null) {
            return false;
        }
        this.retryCount--;
        return this.requestHandler.shouldRetry(z, networkInfo);
    }

    boolean supportsReplay() {
        return this.requestHandler.supportsReplay();
    }

    Bitmap getResult() {
        return this.result;
    }

    String getKey() {
        return this.key;
    }

    int getMemoryPolicy() {
        return this.memoryPolicy;
    }

    Request getData() {
        return this.data;
    }

    Action getAction() {
        return this.action;
    }

    Picasso getPicasso() {
        return this.picasso;
    }

    List<Action> getActions() {
        return this.actions;
    }

    Exception getException() {
        return this.exception;
    }

    LoadedFrom getLoadedFrom() {
        return this.loadedFrom;
    }

    Priority getPriority() {
        return this.priority;
    }

    static void updateThreadName(Request request) {
        request = request.getName();
        StringBuilder stringBuilder = (StringBuilder) NAME_BUILDER.get();
        stringBuilder.ensureCapacity(request.length() + 8);
        stringBuilder.replace(8, stringBuilder.length(), request);
        Thread.currentThread().setName(stringBuilder.toString());
    }

    static BitmapHunter forRequest(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action) {
        Request request = action.getRequest();
        List requestHandlers = picasso.getRequestHandlers();
        int size = requestHandlers.size();
        for (int i = 0; i < size; i++) {
            RequestHandler requestHandler = (RequestHandler) requestHandlers.get(i);
            if (requestHandler.canHandleRequest(request)) {
                return new BitmapHunter(picasso, dispatcher, cache, stats, action, requestHandler);
            }
        }
        return new BitmapHunter(picasso, dispatcher, cache, stats, action, ERRORING_HANDLER);
    }

    static Bitmap applyCustomTransformations(List<Transformation> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            final Transformation transformation = (Transformation) list.get(i);
            try {
                Bitmap transform = transformation.transform(bitmap);
                if (transform == null) {
                    bitmap = new StringBuilder();
                    bitmap.append("Transformation ");
                    bitmap.append(transformation.key());
                    bitmap.append(" returned null after ");
                    bitmap.append(i);
                    bitmap.append(" previous transformation(s).\n\nTransformation list:\n");
                    for (Transformation key : list) {
                        bitmap.append(key.key());
                        bitmap.append('\n');
                    }
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            throw new NullPointerException(bitmap.toString());
                        }
                    });
                    return null;
                } else if (transform == bitmap && bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Transformation ");
                            stringBuilder.append(transformation.key());
                            stringBuilder.append(" returned input Bitmap but recycled it.");
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    });
                    return null;
                } else if (transform == bitmap || bitmap.isRecycled() != null) {
                    i++;
                    bitmap = transform;
                } else {
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Transformation ");
                            stringBuilder.append(transformation.key());
                            stringBuilder.append(" mutated input Bitmap but failed to recycle the original.");
                            throw new IllegalStateException(stringBuilder.toString());
                        }
                    });
                    return null;
                }
            } catch (final List<Transformation> list2) {
                Picasso.HANDLER.post(new Runnable() {
                    public void run() {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Transformation ");
                        stringBuilder.append(transformation.key());
                        stringBuilder.append(" crashed with exception.");
                        throw new RuntimeException(stringBuilder.toString(), list2);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    static Bitmap transformResult(Request request, Bitmap bitmap, int i) {
        int i2;
        Bitmap createBitmap;
        Bitmap bitmap2;
        boolean z;
        int i3;
        int i4;
        Request request2;
        Request request3 = request;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z2 = request3.onlyScaleDown;
        Matrix matrix = new Matrix();
        if (!request.needsMatrixTransform()) {
            if (i == 0) {
                int i5 = width;
                int i6 = height;
                Matrix matrix2 = matrix;
                int i7 = i5;
                int i8 = i6;
                i6 = 0;
                i2 = 0;
                createBitmap = Bitmap.createBitmap(bitmap, i6, i2, i7, i8, matrix2, true);
                bitmap2 = bitmap;
                if (createBitmap != bitmap2) {
                    return bitmap2;
                }
                bitmap.recycle();
                return createBitmap;
            }
        }
        int i9 = request3.targetWidth;
        i2 = request3.targetHeight;
        float f = request3.rotationDegrees;
        if (f != 0.0f) {
            double d = (double) f;
            double cos = Math.cos(Math.toRadians(d));
            d = Math.sin(Math.toRadians(d));
            double d2;
            double d3;
            if (request3.hasRotationPivot) {
                matrix.setRotate(f, request3.rotationPivotX, request3.rotationPivotY);
                float f2 = request3.rotationPivotX;
                double d4 = (double) f2;
                d2 = 1.0d - cos;
                Double.isNaN(d4);
                d4 *= d2;
                float f3 = request3.rotationPivotY;
                double d5 = d4;
                d3 = (double) f3;
                Double.isNaN(d3);
                d4 = d5 + (d3 * d);
                i6 = height;
                z = z2;
                double d6 = (double) f3;
                Double.isNaN(d6);
                d6 *= d2;
                d2 = (double) f2;
                Double.isNaN(d2);
                d6 -= d2 * d;
                i9 = request3.targetWidth;
                d2 = (double) i9;
                Double.isNaN(d2);
                d2 = (d2 * cos) + d4;
                Matrix matrix3 = matrix;
                double d7 = (double) i9;
                Double.isNaN(d7);
                double d8 = (d7 * d) + d6;
                d7 = (double) i9;
                Double.isNaN(d7);
                d7 = (d7 * cos) + d4;
                i3 = i6;
                i6 = request3.targetHeight;
                i4 = width;
                double d9 = (double) i6;
                Double.isNaN(d9);
                d7 -= d9 * d;
                d9 = (double) i9;
                Double.isNaN(d9);
                d9 = (d9 * d) + d6;
                double d10 = d7;
                d7 = (double) i6;
                Double.isNaN(d7);
                d9 += d7 * cos;
                d7 = (double) i6;
                Double.isNaN(d7);
                d7 = d4 - (d7 * d);
                double d11 = (double) i6;
                Double.isNaN(d11);
                d11 = (d11 * cos) + d6;
                cos = d10;
                d = Math.max(d7, Math.max(cos, Math.max(d4, d2)));
                d4 = Math.min(d7, Math.min(cos, Math.min(d4, d2)));
                d7 = d8;
                cos = Math.max(d11, Math.max(d9, Math.max(d6, d7)));
                d9 = Math.min(d11, Math.min(d9, Math.min(d6, d7)));
                i9 = (int) Math.floor(d - d4);
                i2 = (int) Math.floor(cos - d9);
                matrix2 = matrix3;
            } else {
                i4 = width;
                i3 = height;
                z = z2;
                matrix2 = matrix;
                matrix2.setRotate(f);
                request2 = request;
                height = request2.targetWidth;
                double d12 = (double) height;
                Double.isNaN(d12);
                d12 *= cos;
                d3 = (double) height;
                Double.isNaN(d3);
                d3 *= d;
                double d13 = (double) height;
                Double.isNaN(d13);
                d13 *= cos;
                int i10 = request2.targetHeight;
                d2 = (double) i10;
                Double.isNaN(d2);
                d13 -= d2 * d;
                d2 = (double) height;
                Double.isNaN(d2);
                d2 *= d;
                double d14 = (double) i10;
                Double.isNaN(d14);
                d2 += d14 * cos;
                d14 = (double) i10;
                Double.isNaN(d14);
                d14 = -(d14 * d);
                double d15 = (double) i10;
                Double.isNaN(d15);
                double d16 = d15 * cos;
                d15 = Math.max(d14, Math.max(d13, Math.max(0.0d, d12)));
                d14 = Math.min(d14, Math.min(d13, Math.min(0.0d, d12)));
                d13 = d16;
                i2 = (int) Math.floor(Math.max(d13, Math.max(d2, Math.max(0.0d, d3))) - Math.min(d13, Math.min(d2, Math.min(0.0d, d3))));
                i9 = (int) Math.floor(d15 - d14);
            }
        } else {
            i4 = width;
            i3 = height;
            z = z2;
            matrix2 = matrix;
        }
        if (i != 0) {
            width = getExifRotation(i);
            height = getExifTranslation(i);
            if (width != 0) {
                matrix2.preRotate((float) width);
                if (width == 90 || width == 270) {
                    int i11 = i2;
                    i2 = i9;
                    i9 = i11;
                }
            }
            if (height != 1) {
                matrix2.postScale((float) height, 1.0f);
            }
        }
        request2 = request;
        boolean z3;
        if (request2.centerCrop) {
            float f4;
            int i12;
            int i13;
            if (i9 != 0) {
                i5 = i4;
                f4 = ((float) i9) / ((float) i5);
                i6 = i3;
            } else {
                i5 = i4;
                i6 = i3;
                f4 = ((float) i2) / ((float) i6);
            }
            if (i2 != 0) {
                f = (float) i2;
                f3 = (float) i6;
            } else {
                f = (float) i9;
                f3 = (float) i5;
            }
            f /= f3;
            if (f4 > f) {
                i7 = (int) Math.ceil((double) (((float) i6) * (f / f4)));
                width = request2.centerCropGravity;
                width = (width & 48) == 48 ? 0 : (width & 80) == 80 ? i6 - i7 : (i6 - i7) / 2;
                f3 = ((float) i2) / ((float) i7);
                i10 = i5;
                i12 = i7;
                i13 = 0;
                f = f4;
                z3 = z;
            } else if (f4 < f) {
                height = (int) Math.ceil((double) (((float) i5) * (f4 / f)));
                width = request2.centerCropGravity;
                width = (width & 3) == 3 ? 0 : (width & 5) == 5 ? i5 - height : (i5 - height) / 2;
                f3 = ((float) i9) / ((float) height);
                i13 = width;
                i10 = height;
                i12 = i6;
                z3 = z;
                width = 0;
                float f5 = f3;
                f3 = f;
                f = f5;
            } else {
                i10 = i5;
                i12 = i6;
                f3 = f;
                z3 = z;
                width = 0;
                i13 = 0;
            }
            if (shouldResize(z3, i5, i6, i9, i2)) {
                matrix2.preScale(f, f3);
            }
            i2 = width;
            i7 = i10;
            i8 = i12;
            i6 = i13;
            createBitmap = Bitmap.createBitmap(bitmap, i6, i2, i7, i8, matrix2, true);
            bitmap2 = bitmap;
            if (createBitmap != bitmap2) {
                return bitmap2;
            }
            bitmap.recycle();
            return createBitmap;
        }
        z3 = z;
        i6 = i3;
        i5 = i4;
        float f6;
        if (request2.centerInside) {
            if (i9 != 0) {
                f6 = (float) i9;
                f = (float) i5;
            } else {
                f6 = (float) i2;
                f = (float) i6;
            }
            f6 /= f;
            if (i2 != 0) {
                f = (float) i2;
                f3 = (float) i6;
            } else {
                f = (float) i9;
                f3 = (float) i5;
            }
            f /= f3;
            if (f6 >= f) {
                f6 = f;
            }
            if (shouldResize(z3, i5, i6, i9, i2)) {
                matrix2.preScale(f6, f6);
            }
        } else if (!((i9 == 0 && i2 == 0) || (i9 == i5 && i2 == i6))) {
            if (i9 != 0) {
                f6 = (float) i9;
                f = (float) i5;
            } else {
                f6 = (float) i2;
                f = (float) i6;
            }
            f6 /= f;
            if (i2 != 0) {
                f = (float) i2;
                f3 = (float) i6;
            } else {
                f = (float) i9;
                f3 = (float) i5;
            }
            f /= f3;
            if (shouldResize(z3, i5, i6, i9, i2)) {
                matrix2.preScale(f6, f);
            }
        }
        int i72 = i5;
        int i82 = i6;
        i6 = 0;
        i2 = 0;
        createBitmap = Bitmap.createBitmap(bitmap, i6, i2, i72, i82, matrix2, true);
        bitmap2 = bitmap;
        if (createBitmap != bitmap2) {
            return bitmap2;
        }
        bitmap.recycle();
        return createBitmap;
    }
}
