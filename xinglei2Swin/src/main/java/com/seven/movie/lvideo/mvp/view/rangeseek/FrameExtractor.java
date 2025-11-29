package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.util.Log;
import android.util.SparseArray;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FrameExtractor {
    private static final String TAG = "FrameExtractor";
    private final SynchronizedPool<ShareableBitmap> mBitmapPool = new SynchronizedPool(new BitmapAllocator(128, 128));
    private final Canvas mCanvas = new Canvas();
    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();
    private SparseArray mMetaDataCache = new SparseArray();
    private final Rect mRect = new Rect();
    private final MediaMetadataRetriever mRetriever = new MediaMetadataRetriever();
    private String mVideoPath;

    public interface Callback {
        void onFrameExtracted(ShareableBitmap shareableBitmap, long j);
    }

    private class Task extends AsyncTask<Void, Void, ShareableBitmap> {
        private Callback callback;
        private final long timestampNano;

        public Task(Callback callback, long j) {
            this.callback = callback;
            this.timestampNano = j;
        }

        protected ShareableBitmap doInBackground(Void... voidArr) {
            if (isCancelled() != null) {
                return null;
            }
            voidArr = FrameExtractor.this.mRetriever.getFrameAtTime(TimeUnit.NANOSECONDS.toMicros(this.timestampNano));
            if (voidArr == null || isCancelled()) {
                return null;
            }
            ShareableBitmap shareableBitmap = (ShareableBitmap) FrameExtractor.this.mBitmapPool.allocate();
            FrameExtractor.this.mCanvas.setBitmap(shareableBitmap.getData());
            Rect rect = new Rect();
            int width = voidArr.getWidth();
            int height = voidArr.getHeight();
            if (width >= height) {
                width = (width - height) / 2;
                rect.left = width;
                rect.right = width + height;
                rect.top = 0;
                rect.bottom = height;
            } else {
                rect.left = 0;
                rect.right = width;
                height = (height - width) / 2;
                rect.top = height;
                rect.bottom = height + width;
            }
            FrameExtractor.this.mCanvas.drawBitmap(voidArr, rect, FrameExtractor.this.mRect, null);
            voidArr.recycle();
            return shareableBitmap;
        }

        protected void onCancelled(ShareableBitmap shareableBitmap) {
            if (shareableBitmap != null) {
                shareableBitmap.release();
            }
        }

        protected void onPostExecute(ShareableBitmap shareableBitmap) {
            this.callback.onFrameExtracted(shareableBitmap, this.timestampNano);
        }
    }

    public FrameExtractor() {
        this.mRect.set(0, 0, 128, 128);
    }

    public AsyncTask<Void, Void, ShareableBitmap> newTask(Callback callback, long j) {
        return new Task(callback, j).executeOnExecutor(this.mExecutor, new Void[0]);
    }

    public boolean setDataSource(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.mVideoPath = r2;	 Catch:{ Exception -> 0x0009 }
        r0 = r1.mRetriever;	 Catch:{ Exception -> 0x0009 }
        r0.setDataSource(r2);	 Catch:{ Exception -> 0x0009 }
        r2 = 1;
        return r2;
    L_0x0009:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor.setDataSource(java.lang.String):boolean");
    }

    public long getVideoDuration() {
        Object obj = this.mMetaDataCache.get(9);
        if (obj != null) {
            return ((Long) obj).longValue();
        }
        String str = this.mVideoPath;
        String str2 = TAG;
        if (str != null) {
            str = this.mRetriever.extractMetadata(9);
            if (str == null || "".equals(str)) {
                Log.e(str2, "Retrieve video duration failed");
                return 0;
            }
            Long valueOf = Long.valueOf(Long.parseLong(str));
            this.mMetaDataCache.put(9, valueOf);
            return valueOf.longValue();
        }
        Log.e(str2, "Has no video source,so duration is 0");
        return 0;
    }

    public void release() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.mExecutor;
        r0.shutdownNow();
    L_0x0005:
        r0 = r4.mExecutor;	 Catch:{ InterruptedException -> 0x0005 }
        r1 = 1;	 Catch:{ InterruptedException -> 0x0005 }
        r3 = java.util.concurrent.TimeUnit.SECONDS;	 Catch:{ InterruptedException -> 0x0005 }
        r0 = r0.awaitTermination(r1, r3);	 Catch:{ InterruptedException -> 0x0005 }
        if (r0 == 0) goto L_0x0005;
    L_0x0011:
        r0 = r4.mRetriever;
        r0.release();
        r0 = r4.mBitmapPool;
        r0.release();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor.release():void");
    }
}
