package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapp_extensions.listener.DownRemove;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.reflect.TypeToken;
import com.hlw.movie.download.M3U8DloaderTask;
import com.hlw.movie.download.M3U8ParallelDloader;
import com.hlw.movie.download.data.DloadTaskInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VideoDownloadManager extends Unity {
    static VideoDownloadManager instance;
    Unity.Method clearCaches = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass8 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i("DDDDDD", "clearCaches  " + objArr[0].toString());
            methodCallback.run("success");
        }
    };
    Unity.Method download = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass6 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            String str = (String) ((ArrayList) objArr[0]).get(0);
            DownloadData createData = DownloadData.createData((Map) ((ArrayList) objArr[0]).get(1));
            for (DownloadItem downloadItem : VideoDownloadManager.this.downloadItems) {
                if (downloadItem.getUrl().equals(str)) {
                    methodCallback.run(downloadItem);
                    return;
                }
            }
            DownloadItem downloadItem2 = new DownloadItem();
            downloadItem2.setWebViewFragment(VideoDownloadManager.this.getWebViewFragment());
            downloadItem2.setExecutor(VideoDownloadManager.this.getExecutor());
            downloadItem2.setUrl(str);
            downloadItem2.setContent(createData);
            downloadItem2.setDownRemove(new DownRemove() {
                /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass6.AnonymousClass1 */

                @Override // com.gen.mh.webapp_extensions.listener.DownRemove
                public void downItemRemove(DownloadItem downloadItem) {
                    VideoDownloadManager.this.downloadItems.remove(downloadItem);
                }
            });
            VideoDownloadManager.this.downloadItems.add(downloadItem2);
            methodCallback.run(downloadItem2);
        }
    };
    List<DownloadItem> downloadItems;
    Unity.Method getFreeSize = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass10 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i("DDDDDD", "getFreeSize  " + objArr[0].toString());
            ArrayList arrayList = new ArrayList();
            for (DownloadItem downloadItem : VideoDownloadManager.this.downloadItems) {
                arrayList.add(Long.valueOf(downloadItem.getM3U8DloaderTask().getmDloadTaskInfo().getDloadSize()));
            }
            methodCallback.run(arrayList);
        }
    };
    Unity.Method getReachable = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass9 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i("DDDDDD", "getReachable  " + objArr[0].toString());
            methodCallback.run("success");
        }
    };
    Unity.Method getVersion = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass7 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i("DDDDDD", "getVersion  " + objArr[0].toString());
            methodCallback.run("1.1.0");
        }
    };
    boolean isFirst = true;
    Unity.Method list = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass4 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(new ArrayList(VideoDownloadManager.this.downloadItems));
        }
    };
    Unity.Method maxDownloadingCount = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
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
    Unity.Method startAll = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass5 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            try {
                M3U8ParallelDloader.with().parallelQueueHelper().startAllTask();
            } catch (NoClassDefFoundError unused) {
            }
            methodCallback.run("success");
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

    @Override // com.gen.mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (this.isFirst) {
            initM3U8Data();
        }
        initDownList();
    }

    private void initM3U8Data() {
        this.isFirst = false;
        try {
            M3U8ParallelDloader with = M3U8ParallelDloader.with();
            with.setRootPath(getWebViewFragment().getContext().getFilesDir() + File.separator + "videoDownload/");
            M3U8ParallelDloader.with().parallelQueueHelper().scanLocalMovieTask(new TypeToken<DloadTaskInfo<DownloadData>>() {
                /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass1 */
            }.getType());
        } catch (NoClassDefFoundError e) {
            e.printStackTrace();
        }
    }

    private void initDownList() {
        this.downloadItems = new ArrayList();
        try {
            for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryAllSortTask()) {
                DownloadItem downloadItem = new DownloadItem();
                downloadItem.setWebViewFragment(getWebViewFragment());
                downloadItem.setExecutor(getExecutor());
                downloadItem.initWithInfo(m3U8DloaderTask);
                downloadItem.setUrl(m3U8DloaderTask.getmDloadTaskInfo().getMovieUrl());
                downloadItem.setContent(m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo());
                downloadItem.setDownRemove(new DownRemove() {
                    /* class com.gen.mh.webapp_extensions.unity.VideoDownloadManager.AnonymousClass2 */

                    @Override // com.gen.mh.webapp_extensions.listener.DownRemove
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

    @Override // com.gen.mh.webapps.unity.Unity
    public void onHide() {
        super.onHide();
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void onShow() {
        super.onShow();
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        try {
            M3U8ParallelDloader.with().parallelQueueHelper().pauseAllTask();
            if (this.downloadItems != null) {
                this.downloadItems.clear();
            }
        } catch (NoClassDefFoundError unused) {
        }
    }
}
