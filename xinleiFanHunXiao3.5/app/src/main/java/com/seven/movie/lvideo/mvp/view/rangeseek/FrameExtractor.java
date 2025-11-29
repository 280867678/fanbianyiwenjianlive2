package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.util.Log;
import android.util.SparseArray;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class FrameExtractor {
    private static final String TAG = "FrameExtractor";
    private String mVideoPath;
    private final MediaMetadataRetriever mRetriever = new MediaMetadataRetriever();
    private final Canvas mCanvas = new Canvas();
    private final Rect mRect = new Rect();
    private SparseArray mMetaDataCache = new SparseArray();
    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();
    private final SynchronizedPool<ShareableBitmap> mBitmapPool = new SynchronizedPool<>(new BitmapAllocator(128, 128));

    /* loaded from: classes14.dex */
    public interface Callback {
        void onFrameExtracted(ShareableBitmap shareableBitmap, long j);
    }

    public FrameExtractor() {
        this.mRect.set(0, 0, 128, 128);
    }

    /* loaded from: classes14.dex */
    private class Task extends AsyncTask<Void, Void, ShareableBitmap> {
        private Callback callback;
        private final long timestampNano;

        public Task(Callback callback, long j) {
            this.callback = callback;
            this.timestampNano = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public ShareableBitmap doInBackground(Void... voidArr) {
            if (isCancelled()) {
                return null;
            }
            Bitmap frameAtTime = FrameExtractor.this.mRetriever.getFrameAtTime(TimeUnit.NANOSECONDS.toMicros(this.timestampNano));
            if (frameAtTime == null || isCancelled()) {
                return null;
            }
            ShareableBitmap shareableBitmap = (ShareableBitmap) FrameExtractor.this.mBitmapPool.allocate();
            FrameExtractor.this.mCanvas.setBitmap(shareableBitmap.getData());
            Rect rect = new Rect();
            int width = frameAtTime.getWidth();
            int height = frameAtTime.getHeight();
            if (width >= height) {
                int i = (width - height) / 2;
                rect.left = i;
                rect.right = i + height;
                rect.top = 0;
                rect.bottom = height;
            } else {
                rect.left = 0;
                rect.right = width;
                int i2 = (height - width) / 2;
                rect.top = i2;
                rect.bottom = i2 + width;
            }
            FrameExtractor.this.mCanvas.drawBitmap(frameAtTime, rect, FrameExtractor.this.mRect, (Paint) null);
            frameAtTime.recycle();
            return shareableBitmap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void onCancelled(ShareableBitmap shareableBitmap) {
            if (shareableBitmap != null) {
                shareableBitmap.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void onPostExecute(ShareableBitmap shareableBitmap) {
            this.callback.onFrameExtracted(shareableBitmap, this.timestampNano);
        }
    }

    public AsyncTask<Void, Void, ShareableBitmap> newTask(Callback callback, long j) {
        return new Task(callback, j).executeOnExecutor(this.mExecutor, new Void[0]);
    }

    public boolean setDataSource(String str) {
        try {
            this.mVideoPath = str;
            this.mRetriever.setDataSource(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public long getVideoDuration() {
        Object obj = this.mMetaDataCache.get(9);
        if (obj != null) {
            return ((Long) obj).longValue();
        }
        if (this.mVideoPath != null) {
            String extractMetadata = this.mRetriever.extractMetadata(9);
            if (extractMetadata == null || "".equals(extractMetadata)) {
                Log.e(TAG, "Retrieve video duration failed");
                return 0L;
            }
            Long valueOf = Long.valueOf(Long.parseLong(extractMetadata));
            this.mMetaDataCache.put(9, valueOf);
            return valueOf.longValue();
        }
        Log.e(TAG, "Has no video source,so duration is 0");
        return 0L;
    }

    public void release() {
        this.mExecutor.shutdownNow();
        while (!this.mExecutor.awaitTermination(1L, TimeUnit.SECONDS)) {
        }
        this.mRetriever.release();
        this.mBitmapPool.release();
    }
}
