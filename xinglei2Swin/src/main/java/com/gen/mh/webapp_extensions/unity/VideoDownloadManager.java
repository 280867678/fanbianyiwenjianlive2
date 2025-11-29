package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapp_extensions.listener.DownRemove;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.reflect.TypeToken;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.data.DloadTaskInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VideoDownloadManager extends Unity {
    static VideoDownloadManager instance;
    Method clearCaches = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("clearCaches  ");
            stringBuilder.append(objArr[0].toString());
            Logger.i("DDDDDD", stringBuilder.toString());
            methodCallback.run("success");
        }
    };
    Method download = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            String str = (String) ((ArrayList) objArr[0]).get(0);
            objArr = DownloadData.createData((Map) ((ArrayList) objArr[0]).get(1));
            for (DownloadItem downloadItem : VideoDownloadManager.this.downloadItems) {
                if (downloadItem.getUrl().equals(str)) {
                    methodCallback.run(downloadItem);
                    return;
                }
            }
            Unity downloadItem2 = new DownloadItem();
            downloadItem2.setWebViewFragment(VideoDownloadManager.this.getWebViewFragment());
            downloadItem2.setExecutor(VideoDownloadManager.this.getExecutor());
            downloadItem2.setUrl(str);
            downloadItem2.setContent(objArr);
            downloadItem2.setDownRemove(new DownRemove() {
                public void downItemRemove(DownloadItem downloadItem) {
                    VideoDownloadManager.this.downloadItems.remove(downloadItem);
                }
            });
            VideoDownloadManager.this.downloadItems.add(downloadItem2);
            methodCallback.run(downloadItem2);
        }
    };
    List<DownloadItem> downloadItems;
    Method getFreeSize = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getFreeSize  ");
            stringBuilder.append(objArr[0].toString());
            Logger.i("DDDDDD", stringBuilder.toString());
            objArr = new ArrayList();
            for (DownloadItem m3U8DloaderTask : VideoDownloadManager.this.downloadItems) {
                objArr.add(Long.valueOf(m3U8DloaderTask.getM3U8DloaderTask().getmDloadTaskInfo().getDloadSize()));
            }
            methodCallback.run(objArr);
        }
    };
    Method getReachable = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getReachable  ");
            stringBuilder.append(objArr[0].toString());
            Logger.i("DDDDDD", stringBuilder.toString());
            methodCallback.run("success");
        }
    };
    Method getVersion = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getVersion  ");
            stringBuilder.append(objArr[0].toString());
            Logger.i("DDDDDD", stringBuilder.toString());
            methodCallback.run("1.1.0");
        }
    };
    boolean isFirst = true;
    Method list = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(new ArrayList(VideoDownloadManager.this.downloadItems));
        }
    };
    Method maxDownloadingCount = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.e(objArr[0].toString());
            List list = (List) objArr[0];
            if (list.size() > 0) {
                M3U8ParallelDloader.with().setMaxParallelRunningCount(((Number) list.get(0)).intValue());
                methodCallback.run("success");
                return;
            }
            methodCallback.run(null);
        }
    };
    Method startAll = new Method() {
        public void call(com.gen.mh.webapps.unity.Unity.MethodCallback r1, java.lang.Object... r2) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = this;
            r2 = com.okdl.movie.download.M3U8ParallelDloader.with();	 Catch:{ NoClassDefFoundError -> 0x000b }
            r2 = r2.parallelQueueHelper();	 Catch:{ NoClassDefFoundError -> 0x000b }
            r2.startAllTask();	 Catch:{ NoClassDefFoundError -> 0x000b }
        L_0x000b:
            r2 = "success";
            r1.run(r2);
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.unity.VideoDownloadManager.5.call(com.gen.mh.webapps.unity.Unity$MethodCallback, java.lang.Object[]):void");
        }
    };

    private VideoDownloadManager() {
        registerMethod("list", this.list);
        registerMethod("download", this.download);
        registerMethod("startAll", this.startAll);
        registerMethod("maxDownloadingCount", this.maxDownloadingCount);
        registerMethod("getVersion", this.getVersion);
        registerMethod("clearCaches", this.clearCaches);
        registerMethod("getReachable", this.getReachable);
        registerMethod("getFreeSize", this.getFreeSize);
    }

    public static Unity getInstance() throws NoClassDefFoundError {
        if (instance == null) {
            instance = new VideoDownloadManager();
        }
        return instance;
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (this.isFirst != null) {
            initM3U8Data();
        }
        initDownList();
    }

    private void initM3U8Data() {
        this.isFirst = false;
        try {
            M3U8ParallelDloader with = M3U8ParallelDloader.with();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getWebViewFragment().getContext().getFilesDir());
            stringBuilder.append(File.separator);
            stringBuilder.append("videoDownload/");
            with.setRootPath(stringBuilder.toString());
            M3U8ParallelDloader.with().parallelQueueHelper().scanLocalMovieTask(new TypeToken<DloadTaskInfo<DownloadData>>() {
            }.getType());
        } catch (NoClassDefFoundError e) {
            e.printStackTrace();
        }
    }

    private void initDownList() {
        this.downloadItems = new ArrayList();
        try {
            for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryAllSortTask()) {
                DownloadData downloadData = (DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo();
                Unity downloadItem = new DownloadItem();
                downloadItem.setWebViewFragment(getWebViewFragment());
                downloadItem.setExecutor(getExecutor());
                downloadItem.initWithInfo(m3U8DloaderTask);
                downloadItem.setUrl(m3U8DloaderTask.getmDloadTaskInfo().getMovieUrl());
                downloadItem.setContent(downloadData);
                downloadItem.setDownRemove(new DownRemove() {
                    public void downItemRemove(DownloadItem downloadItem) {
                        VideoDownloadManager.this.downloadItems.remove(downloadItem);
                    }
                });
                this.downloadItems.add(downloadItem);
            }
        } catch (NoClassDefFoundError e) {
            e.printStackTrace();
        }
    }

    public void onHide() {
        super.onHide();
    }

    public void onShow() {
        super.onShow();
    }

    public void unload() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        super.unload();
        r0 = com.okdl.movie.download.M3U8ParallelDloader.with();	 Catch:{ NoClassDefFoundError -> 0x0017 }
        r0 = r0.parallelQueueHelper();	 Catch:{ NoClassDefFoundError -> 0x0017 }
        r0.pauseAllTask();	 Catch:{ NoClassDefFoundError -> 0x0017 }
        r0 = r1.downloadItems;	 Catch:{ NoClassDefFoundError -> 0x0017 }
        if (r0 == 0) goto L_0x0017;	 Catch:{ NoClassDefFoundError -> 0x0017 }
    L_0x0012:
        r0 = r1.downloadItems;	 Catch:{ NoClassDefFoundError -> 0x0017 }
        r0.clear();	 Catch:{ NoClassDefFoundError -> 0x0017 }
    L_0x0017:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.unity.VideoDownloadManager.unload():void");
    }
}
