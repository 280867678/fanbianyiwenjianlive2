package com.seven.movie.cachemovie.m3u8download;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.NetworkUtils;
import com.common.use.util.SDCardUtils;
import com.common.use.util.SizeUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.cachemovie.mvp.model.entity.DownloadListener;
import com.seven.movie.cachemovie.mvp.model.entity.event.DownloadDataEvent;
import com.seven.movie.cachemovie.util.Md5Util;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* loaded from: classes.dex */
public class M3u8DownManager {
    public static final int DOWNLOADING = 1;
    public static final int DOWNLOAD_BREAK = 5;
    public static final int DOWNLOAD_FAIL = 3;
    public static final int DOWNLOAD_FINISH = 4;
    private static int DOWNLOAD_LIST_MAX = 30;
    public static final int DOWNLOAD_M3U8_FAIL = 9;
    public static final int DOWNLOAD_NO_NETWORK = 7;
    public static final int DOWNLOAD_NO_SPACE = 8;
    public static final int DOWNLOAD_PLAY = 10;
    private static int DOWNLOAD_PROCESS_NUM = 1;
    public static final int DOWNLOAD_READ = 0;
    public static final int DOWNLOAD_WITHOUT_WIFI = 6;
    private static int ROM_CHECK_RATE = 10;
    private static int ROM_MIN_TIPS = 1024;
    public static final int TIME_OUT = 2;
    @SuppressLint({"StaticFieldLeak"})
    private static M3u8DownManager m3u8DownManager = null;
    private static int romCheckTimes = 10;
    private Context mContext;
    private boolean isLoad = false;
    public int sleepValue = 4;
    public boolean stopServiceLock = false;
    private Map<String, DownloadData> downloadingMap = new HashMap();
    private Map<String, DownloadData> downloadedMap = new HashMap();
    private Map<String, M3u8Down> mDownTasks = new HashMap();
    private int doingCount = 0;
    DownloadListener dListener = new DownloadListener() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8DownManager.5
        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public /* synthetic */ void onCancel() {
            DownloadListener.CC.$default$onCancel(this);
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public /* synthetic */ void onRefreshAll() {
            DownloadListener.CC.$default$onRefreshAll(this);
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public void onStart(String str) {
            if (M3u8DownManager.this.downloadingMap.containsKey(str)) {
                if (((DownloadData) M3u8DownManager.this.downloadingMap.get(str)).getDownloadState() != 10) {
                    M3u8DownManager.access$608(M3u8DownManager.this);
                }
                ((DownloadData) M3u8DownManager.this.downloadingMap.get(str)).setDownloadState(1);
                M3u8DownManager m3u8DownManager2 = M3u8DownManager.this;
                m3u8DownManager2.onUpdateEventBus((DownloadData) m3u8DownManager2.downloadingMap.get(str));
            }
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public void onUpdate(DownloadData downloadData) {
            if (M3u8DownManager.this.downloadingMap.containsKey(downloadData.getId())) {
                M3u8DownManager.this.downloadingMap.put(downloadData.getId(), downloadData);
            }
            M3u8DownManager.this.onUpdateEventBus(downloadData);
            M3u8DownManager.access$708();
            if (M3u8DownManager.romCheckTimes > M3u8DownManager.ROM_CHECK_RATE) {
                int unused = M3u8DownManager.romCheckTimes = 0;
                if (!M3u8DownManager.this.isEnoughSpace()) {
                    M3u8DownManager.this.noSpaceChangeState();
                }
            }
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public void onFinished(DownloadData downloadData) {
            if (M3u8DownManager.this.mDownTasks.containsKey(downloadData.getId())) {
                M3u8DownManager.this.mDownTasks.remove(downloadData.getId());
            }
            if (M3u8DownManager.this.downloadingMap.containsKey(downloadData.getId())) {
                M3u8DownManager.access$610(M3u8DownManager.this);
                downloadData.setFinish(true);
                M3u8DownManager.this.downloadedMap.put(downloadData.getId(), downloadData);
                M3u8DownManager.this.downloadingMap.remove(downloadData.getId());
                M3u8DownManager.this.onFinishedEventBus(downloadData);
                M3u8DownManager.this.autoStartNext();
            }
            if (M3u8DownManager.this.downloadingMap.size() <= 0) {
                M3u8DownManager.this.stopFileService();
            }
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public void onFailed(String str, int i) {
            if (M3u8DownManager.this.downloadingMap.containsKey(str) && (((DownloadData) M3u8DownManager.this.downloadingMap.get(str)).getDownloadState() == 1 || ((DownloadData) M3u8DownManager.this.downloadingMap.get(str)).getDownloadState() == 10)) {
                M3u8DownManager.access$610(M3u8DownManager.this);
                ((DownloadData) M3u8DownManager.this.downloadingMap.get(str)).setDownloadState(3);
                M3u8DownManager m3u8DownManager2 = M3u8DownManager.this;
                m3u8DownManager2.onUpdateEventBus((DownloadData) m3u8DownManager2.downloadingMap.get(str));
                M3u8DownManager.this.autoStartNext();
            }
            if (M3u8DownManager.this.downloadingMap.size() <= 0) {
                M3u8DownManager.this.stopFileService();
            }
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public void onPause(DownloadData downloadData) {
            if (M3u8DownManager.this.downloadingMap.containsKey(downloadData.getId()) && ((DownloadData) M3u8DownManager.this.downloadingMap.get(downloadData.getId())).getDownloadState() == 1) {
                M3u8DownManager.access$610(M3u8DownManager.this);
                ((DownloadData) M3u8DownManager.this.downloadingMap.get(downloadData.getId())).setDownloadState(2);
                M3u8DownManager m3u8DownManager2 = M3u8DownManager.this;
                m3u8DownManager2.onUpdateEventBus((DownloadData) m3u8DownManager2.downloadingMap.get(downloadData.getId()));
                M3u8DownManager.this.autoStartNext();
            }
        }

        @Override // com.seven.movie.cachemovie.mvp.model.entity.DownloadListener
        public void onM3u8DownFinished(String str, boolean z) {
            M3u8DownManager.this.autoStartNext();
        }
    };

    static /* synthetic */ int access$608(M3u8DownManager m3u8DownManager2) {
        int i = m3u8DownManager2.doingCount;
        m3u8DownManager2.doingCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$610(M3u8DownManager m3u8DownManager2) {
        int i = m3u8DownManager2.doingCount;
        m3u8DownManager2.doingCount = i - 1;
        return i;
    }

    static /* synthetic */ int access$708() {
        int i = romCheckTimes;
        romCheckTimes = i + 1;
        return i;
    }

    public static M3u8DownManager getM3u8DownManager() {
        if (m3u8DownManager == null) {
            m3u8DownManager = new M3u8DownManager();
            EventBus.getDefault().register(m3u8DownManager);
        }
        return m3u8DownManager;
    }

    public void onDestroy() {
        EventBus.getDefault().unregister(m3u8DownManager);
    }

    public boolean isLoad() {
        return this.isLoad;
    }

    public void init(Context context) {
        this.mContext = context;
        if (PermissionUtil.hasPermission(context, Permission.READ_EXTERNAL_STORAGE)) {
            loadDownFileList();
            this.isLoad = true;
        }
    }

    public boolean checkPermission(Context context) {
        boolean hasPermission = PermissionUtil.hasPermission(context, Permission.READ_EXTERNAL_STORAGE);
        if (hasPermission && !this.isLoad) {
            loadDownFileList();
        }
        return hasPermission;
    }

    public void loadData() {
        loadDownFileList();
    }

    public static String getVideoCacheFolder() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "HLWDownload" + File.separator + "video";
    }

    private void startFileService() {
        Intent intent = new Intent(this.mContext, DownloadService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            this.mContext.startForegroundService(intent);
        } else {
            this.mContext.startService(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopFileService() {
        if (!this.stopServiceLock) {
            this.stopServiceLock = true;
            new Thread() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8DownManager.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(3000L);
                        M3u8DownManager.this.mContext.stopService(new Intent(M3u8DownManager.this.mContext, DownloadService.class));
                        M3u8DownManager.this.stopServiceLock = false;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        M3u8DownManager.this.stopServiceLock = false;
                    }
                }
            }.start();
        }
    }

    public void createTask(List<DownloadData> list) {
        for (DownloadData downloadData : list) {
            if (!this.mDownTasks.containsKey(downloadData.getId())) {
                this.mDownTasks.put(downloadData.getId(), new M3u8Down(downloadData, this.dListener));
            }
            try {
                this.mDownTasks.get(downloadData.getId()).downM3u8File();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean createTask(DownloadData downloadData) {
        if (isCached(downloadData.getId())) {
            ToastUtils.showShort("不能重复缓存");
            return false;
        } else if (!isEnoughSpace()) {
            ToastUtils.showShort("缓存空间不足");
            return false;
        } else {
            downloadData.setDownloadState(0);
            this.downloadingMap.put(downloadData.getId(), downloadData);
            if (!this.mDownTasks.containsKey(downloadData.getId())) {
                this.mDownTasks.put(downloadData.getId(), new M3u8Down(downloadData, this.dListener));
            }
            try {
                this.mDownTasks.get(downloadData.getId()).downM3u8File();
                ToastUtils.showShort("加入正在缓存队列");
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    public void setVip(int i) {
        this.sleepValue = i;
    }

    public int getVip() {
        return this.sleepValue;
    }

    public List<DownloadData> getCachingList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.downloadingMap.values());
        Collections.sort(arrayList, new Comparator<DownloadData>() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8DownManager.2
            public int compare(DownloadData downloadData, DownloadData downloadData2) {
                return (int) (downloadData.getAddTime() - downloadData2.getAddTime());
            }
        });
        return arrayList;
    }

    public List<DownloadData> getCachedList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.downloadedMap.values());
        Collections.sort(arrayList, new Comparator<DownloadData>() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8DownManager.3
            public int compare(DownloadData downloadData, DownloadData downloadData2) {
                return (int) (downloadData.getAddTime() - downloadData2.getAddTime());
            }
        });
        return arrayList;
    }

    public void downItemOnClick(DownloadData downloadData) {
        if (downloadData.isFinish()) {
            ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(new Bundle()).navigation(this.mContext);
            return;
        }
        switch (downloadData.getDownloadState()) {
            case 0:
                if (this.downloadingMap.containsKey(downloadData.getId())) {
                    this.downloadingMap.get(downloadData.getId()).setDownloadState(2);
                    onUpdateEventBus(downloadData);
                    return;
                }
                return;
            case 1:
                pause(downloadData);
                return;
            case 2:
            case 3:
            case 5:
                if (this.doingCount < DOWNLOAD_PROCESS_NUM) {
                    if (!isEnoughSpace()) {
                        ToastUtils.showShort("缓存空间不足");
                        noSpaceChangeState();
                        return;
                    }
                    start(downloadData);
                    return;
                } else if (this.downloadingMap.containsKey(downloadData.getId())) {
                    this.downloadingMap.get(downloadData.getId()).setDownloadState(0);
                    onUpdateEventBus(downloadData);
                    return;
                } else {
                    return;
                }
            case 4:
            case 6:
            default:
                return;
            case 7:
                ToastUtils.showShort("网络已断开");
                return;
            case 8:
                if (!isEnoughSpace()) {
                    ToastUtils.showShort("缓存空间不足");
                    return;
                }
                spaceChangeState();
                start(downloadData);
                return;
            case 9:
                ToastUtils.showShort("文件损坏，缓存失败，请删除任务重新缓存！");
                return;
            case 10:
                start(downloadData);
                return;
        }
    }

    public void downPlay(DownloadData downloadData) {
        if (this.downloadingMap.containsKey(downloadData.getId())) {
            this.downloadingMap.get(downloadData.getId()).setDownloadState(10);
            pause(downloadData);
            onUpdateEventBus(this.downloadingMap.get(downloadData.getId()));
            ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(new Bundle()).navigation(this.mContext);
        }
    }

    private void start(DownloadData downloadData) {
        M3u8Down m3u8Down;
        if (this.mDownTasks.containsKey(downloadData.getId())) {
            m3u8Down = this.mDownTasks.get(downloadData.getId());
        } else {
            M3u8Down m3u8Down2 = new M3u8Down(downloadData, this.dListener);
            this.mDownTasks.put(downloadData.getId(), m3u8Down2);
            m3u8Down = m3u8Down2;
        }
        try {
            startFileService();
            m3u8Down.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void delete(DownloadData downloadData) {
        if (downloadData != null) {
            if (this.downloadedMap.containsKey(downloadData.getId())) {
                this.downloadedMap.remove(downloadData.getId());
            }
            if (this.downloadingMap.containsKey(downloadData.getId())) {
                this.downloadingMap.remove(downloadData.getId());
            }
            if (this.mDownTasks.containsKey(downloadData.getId())) {
                this.mDownTasks.get(downloadData.getId()).delete();
                this.mDownTasks.remove(downloadData.getId());
                if (downloadData.getDownloadState() == 1) {
                    this.doingCount--;
                    autoStartNext();
                }
            } else {
                fileDelete(downloadData.getVideoUrl());
            }
            onDeleteEventBus(downloadData);
            if (this.mDownTasks.size() <= 0) {
                stopFileService();
            }
            if (isEnoughSpace()) {
                spaceChangeState();
            }
        }
    }

    private void pause(DownloadData downloadData) {
        if (this.mDownTasks.containsKey(downloadData.getId())) {
            this.mDownTasks.get(downloadData.getId()).pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoStartNext() {
        if (this.doingCount < DOWNLOAD_PROCESS_NUM && isEnoughSpace()) {
            for (DownloadData downloadData : this.downloadingMap.values()) {
                if (downloadData.getDownloadState() == 0) {
                    start(downloadData);
                    return;
                }
            }
        }
    }

    private void stopAll() {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 1) {
                pause(downloadData);
            } else if (downloadData.getDownloadState() == 0) {
                downloadData.setDownloadState(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void noSpaceChangeState() {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 1) {
                pause(downloadData);
            }
            this.downloadingMap.get(downloadData.getId()).setDownloadState(8);
        }
        this.doingCount = 0;
        onRefreshAllEventBus();
    }

    private void spaceChangeState() {
        boolean z = false;
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 8) {
                this.downloadingMap.get(downloadData.getId()).setDownloadState(2);
                z = true;
            }
        }
        if (z) {
            onRefreshAllEventBus();
        }
    }

    private void loadDownFileList() {
        new Thread() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8DownManager.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                File[] listFiles = new File(M3u8DownManager.getVideoCacheFolder()).listFiles();
                if (listFiles != null) {
                    for (int i = 0; i < listFiles.length; i++) {
                        if (listFiles[i].isDirectory()) {
                            File file = listFiles[i];
                            File file2 = new File(file, File.separator + "info");
                            if (!file2.exists() || !file2.isFile()) {
                                M3u8DownManager.this._delete(listFiles[i]);
                            } else {
                                DownloadInfo downloadInfo = new DownloadInfo();
                                if (downloadInfo.load(file2)) {
                                    M3u8DownManager.this.revisesDownLoadData(listFiles[i], downloadInfo);
                                    downloadInfo.getDownloadData().setDownloadState(2);
                                    arrayList.add(downloadInfo.getDownloadData());
                                } else {
                                    M3u8DownManager.this._delete(listFiles[i]);
                                }
                            }
                        }
                    }
                }
                M3u8DownManager.this.loadDownFile(arrayList);
                EventBus.getDefault().post("", EventBusHub.DownloadTag.DOWN_LOAD);
                M3u8DownManager.this.isLoad = true;
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void revisesDownLoadData(File file, DownloadInfo downloadInfo) {
        String videoUrl = downloadInfo.getDownloadData().getVideoUrl();
        if (StringUtils.isNotEmpty(videoUrl)) {
            int lastIndexOf = videoUrl.lastIndexOf("?");
            if (lastIndexOf > 0 && file.getName().equals(Md5Util.getMd5(videoUrl))) {
                String str = getVideoCacheFolder() + File.separator;
                String substring = videoUrl.substring(0, lastIndexOf);
                String substring2 = substring.substring(substring.lastIndexOf("/") + 1);
                File file2 = new File(file, File.separator + (substring2 + "?" + videoUrl.substring(lastIndexOf + 1)));
                if (file2.exists() && file2.isFile()) {
                    file2.renameTo(new File(file.getPath() + File.separator + substring2));
                }
                file.renameTo(new File(str + Md5Util.getMd5(substring)));
                String str2 = str + Md5Util.getMd5(substring);
                downloadInfo.setLocalUrl(str2 + File.separator + "info", str2 + File.separator + substring2);
                return;
            }
            return;
        }
        Log.e("xxxx", downloadInfo.getDownloadData().getVideoTitle() + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadDownFile(List<DownloadData> list) {
        for (DownloadData downloadData : list) {
            if (StringUtils.isEmpty(downloadData.getId())) {
                delete(downloadData);
            }
            if (downloadData.isFinish()) {
                this.downloadedMap.put(downloadData.getId(), downloadData);
            } else if (downloadData.getVideoUrl() != null) {
                downloadData.setDownloadState(2);
                this.downloadingMap.put(downloadData.getId(), downloadData);
            }
        }
    }

    private void fileDelete(String str) {
        if (StringUtils.isNotEmpty(str)) {
            String md5Key = Md5Util.getMd5Key(str);
            _delete(new File(getVideoCacheFolder() + File.separator + md5Key));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _delete(File file) {
        File[] listFiles;
        if (file.exists()) {
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isDirectory()) {
                        _delete(listFiles[i]);
                    } else {
                        listFiles[i].delete();
                    }
                }
            }
            file.delete();
        }
    }

    public long getDownAllSize() {
        long j = 0;
        for (DownloadData downloadData : this.downloadedMap.values()) {
            j += downloadData.getDownloadSize();
        }
        for (DownloadData downloadData2 : this.downloadingMap.values()) {
            j += downloadData2.getDownloadSize();
        }
        return j;
    }

    public boolean isEnoughSpace() {
        return SizeUtils.Byte2MByte(SDCardUtils.getSDAvailableSize()) > ((float) ROM_MIN_TIPS);
    }

    public boolean isCached(String str) {
        boolean containsKey = this.downloadingMap.containsKey(str);
        if (this.downloadedMap.containsKey(str)) {
            return true;
        }
        return containsKey;
    }

    public int getCacheState(String str) {
        boolean containsKey = this.downloadingMap.containsKey(str);
        if (this.downloadedMap.containsKey(str)) {
            return 2;
        }
        return containsKey ? 1 : 0;
    }

    public void setWatchSize(String str, int i) {
        if (this.downloadedMap.containsKey(str)) {
            this.downloadedMap.get(str).setWatchSize(i);
            saveInfo(this.downloadedMap.get(str));
            onUpdateEventBus(this.downloadedMap.get(str));
        }
    }

    public void saveInfo(DownloadData downloadData) {
        new DownloadInfo(downloadData).setInfo();
    }

    public void onNetworkDisconnectedChangeState() {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 1) {
                pause(downloadData);
            }
            this.downloadingMap.get(downloadData.getId()).setDownloadState(7);
        }
        this.doingCount = 0;
        onRefreshAllEventBus();
    }

    public void onNetworkConnectedChangeState() {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            this.downloadingMap.get(downloadData.getId()).setDownloadState(2);
        }
        onRefreshAllEventBus();
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_ON_DISCONNECTED)
    public void noNetWorkDis(NetworkUtils.NetworkType networkType) {
        onNetworkDisconnectedChangeState();
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_ON_CONNECTED)
    public void onNetWorkCon(NetworkUtils.NetworkType networkType) {
        onNetworkConnectedChangeState();
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE)
    public void onTokenChange(int i) {
        stopAll();
    }

    public void onUpdateEventBus(DownloadData downloadData) {
        EventBus.getDefault().post(new DownloadDataEvent(downloadData), EventBusHub.DownloadTag.DOWN_UPDATE);
    }

    public void onFinishedEventBus(DownloadData downloadData) {
        EventBus.getDefault().post(new DownloadDataEvent(downloadData), EventBusHub.DownloadTag.DOWN_FINISH);
    }

    public void onRefreshAllEventBus() {
        EventBus.getDefault().post("", EventBusHub.DownloadTag.DOWN_REFRESH_ALL);
    }

    public void onDeleteEventBus(DownloadData downloadData) {
        EventBus.getDefault().post(new DownloadDataEvent(downloadData), EventBusHub.DownloadTag.DOWN_DELETE);
    }

    @Subscriber(tag = EventBusHub.REQUEST_ORIENTATION_PORTRAIT)
    public void requestPori(String str) {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 10 && this.doingCount > 0) {
                start(downloadData);
                return;
            }
        }
    }
}
