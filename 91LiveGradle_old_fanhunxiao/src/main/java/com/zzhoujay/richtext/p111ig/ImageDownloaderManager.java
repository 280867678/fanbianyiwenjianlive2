package com.zzhoujay.richtext.p111ig;

import com.zzhoujay.richtext.ImageHolder;
import com.zzhoujay.richtext.cache.BitmapPool;
import com.zzhoujay.richtext.callback.BitmapStream;
import com.zzhoujay.richtext.exceptions.ImageDownloadTaskAddFailureException;
import com.zzhoujay.richtext.exceptions.ImageLoadCancelledException;
import com.zzhoujay.richtext.ext.Debug;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* access modifiers changed from: package-private */
/* renamed from: com.zzhoujay.richtext.ig.ImageDownloaderManager */
public class ImageDownloaderManager {
    private final ImageDownloadFinishCallback IMAGE_READY_CALLBACK;
    private final HashMap<String, Task> tasks;

    /* access modifiers changed from: private */
    /* renamed from: com.zzhoujay.richtext.ig.ImageDownloaderManager$ExecutorServiceHolder */
    public static class ExecutorServiceHolder {
        private static final ExecutorService EXECUTOR_SERVICE = Executors.newCachedThreadPool();
    }

    /* renamed from: com.zzhoujay.richtext.ig.ImageDownloaderManager$ImageDownloadFinishCallback */
    public interface ImageDownloadFinishCallback {
        void imageDownloadFinish(String str);
    }

    /* access modifiers changed from: private */
    /* renamed from: com.zzhoujay.richtext.ig.ImageDownloaderManager$ImageDownloaderManagerHolder */
    public static class ImageDownloaderManagerHolder {
        private static final ImageDownloaderManager IMAGE_DOWNLOADER_MANAGER = new ImageDownloaderManager();
    }

    private ImageDownloaderManager() {
        this.IMAGE_READY_CALLBACK = new ImageDownloadFinishCallback() {
            /* class com.zzhoujay.richtext.p111ig.ImageDownloaderManager.C48691 */

            @Override // com.zzhoujay.richtext.p111ig.ImageDownloaderManager.ImageDownloadFinishCallback
            public void imageDownloadFinish(String str) {
                synchronized (ImageDownloaderManager.this.tasks) {
                    ImageDownloaderManager.this.tasks.remove(str);
                }
            }
        };
        this.tasks = new HashMap<>();
    }

    static ImageDownloaderManager getImageDownloaderManager() {
        return ImageDownloaderManagerHolder.IMAGE_DOWNLOADER_MANAGER;
    }

    /* access modifiers changed from: package-private */
    public Cancelable addTask(ImageHolder imageHolder, ImageDownloader imageDownloader, CallbackImageLoader callbackImageLoader) {
        Cancelable exec;
        String key = imageHolder.getKey();
        synchronized (this.tasks) {
            Task task = this.tasks.get(key);
            if (task == null) {
                task = new Task(imageHolder.getSource(), key, imageDownloader, this.IMAGE_READY_CALLBACK);
                this.tasks.put(key, task);
            }
            exec = task.exec(getExecutorService(), callbackImageLoader);
        }
        return exec;
    }

    /* access modifiers changed from: private */
    /* renamed from: com.zzhoujay.richtext.ig.ImageDownloaderManager$TaskCancelable */
    public static class TaskCancelable implements Cancelable {
        private WeakReference<CallbackImageLoader> callbackImageLoaderWeakReference;
        private WeakReference<Task> taskWeakReference;

        TaskCancelable(Task task, CallbackImageLoader callbackImageLoader) {
            this.taskWeakReference = new WeakReference<>(task);
            this.callbackImageLoaderWeakReference = new WeakReference<>(callbackImageLoader);
        }

        @Override // com.zzhoujay.richtext.p111ig.Cancelable
        public void cancel() {
            CallbackImageLoader callbackImageLoader;
            Task task = this.taskWeakReference.get();
            if (task != null && (callbackImageLoader = this.callbackImageLoaderWeakReference.get()) != null) {
                task.removeCallback(callbackImageLoader);
                callbackImageLoader.onFailure(new ImageLoadCancelledException());
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.zzhoujay.richtext.ig.ImageDownloaderManager$Task */
    public static class Task implements Runnable {
        private final ArrayList<CallbackImageLoader> callbackList;
        private final ImageDownloadFinishCallback imageDownloadFinishCallback;
        private final ImageDownloader imageDownloader;
        private final String imageUrl;
        private final String key;
        private volatile int state;
        private final Object stateLock = new Object();

        Task(String str, String str2, ImageDownloader imageDownloader2, ImageDownloadFinishCallback imageDownloadFinishCallback2) {
            this.imageUrl = str;
            this.imageDownloader = imageDownloader2;
            this.imageDownloadFinishCallback = imageDownloadFinishCallback2;
            this.state = 0;
            this.callbackList = new ArrayList<>();
            this.key = str2;
        }

        public void run() {
            synchronized (this.stateLock) {
                this.state = 1;
            }
            Exception e = null;
            try {
                BitmapStream download = this.imageDownloader.download(this.imageUrl);
                BitmapPool.getPool().writeBitmapToTemp(this.key, download.getInputStream());
                download.close();
            } catch (Exception e2) {
                e = e2;
            }
            synchronized (this.stateLock) {
                this.imageDownloadFinishCallback.imageDownloadFinish(this.key);
                if (this.state == 1) {
                    this.state = 2;
                    synchronized (this.callbackList) {
                        Iterator<CallbackImageLoader> it = this.callbackList.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().onImageDownloadFinish(this.key, e);
                            } catch (Throwable th) {
                                Debug.m3266e(th);
                            }
                        }
                    }
                    this.state = 3;
                }
            }
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private void removeCallback(CallbackImageLoader callbackImageLoader) {
            synchronized (this.callbackList) {
                this.callbackList.remove(callbackImageLoader);
            }
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private Cancelable exec(ExecutorService executorService, CallbackImageLoader callbackImageLoader) {
            TaskCancelable taskCancelable;
            synchronized (this.stateLock) {
                if (this.state == 1) {
                    synchronized (this.callbackList) {
                        this.callbackList.add(callbackImageLoader);
                        taskCancelable = new TaskCancelable(this, callbackImageLoader);
                    }
                } else {
                    taskCancelable = null;
                }
                if (this.state == 0) {
                    this.state = 1;
                    executorService.submit(this);
                    synchronized (this.callbackList) {
                        this.callbackList.add(callbackImageLoader);
                        taskCancelable = new TaskCancelable(this, callbackImageLoader);
                    }
                }
            }
            if (taskCancelable == null) {
                callbackImageLoader.onFailure(new ImageDownloadTaskAddFailureException());
            }
            return taskCancelable;
        }
    }

    private static ExecutorService getExecutorService() {
        return ExecutorServiceHolder.EXECUTOR_SERVICE;
    }
}
