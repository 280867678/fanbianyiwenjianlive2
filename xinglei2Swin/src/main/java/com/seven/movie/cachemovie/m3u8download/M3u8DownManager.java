package com.seven.movie.cachemovie.m3u8download;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.NetworkUtils.NetworkType;
import com.common.use.util.SDCardUtils;
import com.common.use.util.SizeUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.cachemovie.mvp.model.entity.DownloadListener;
import com.seven.movie.cachemovie.mvp.model.entity.event.DownloadDataEvent;
import com.seven.movie.cachemovie.util.Md5Util;
import com.seven.movie.commonsdk.core.EventBusHub.DownloadTag;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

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
    DownloadListener dListener = new M3u8DownManager$5(this);
    private int doingCount = 0;
    private Map<String, DownloadData> downloadedMap = new HashMap();
    private Map<String, DownloadData> downloadingMap = new HashMap();
    private boolean isLoad = false;
    private Context mContext;
    private Map<String, M3u8Down> mDownTasks = new HashMap();
    public int sleepValue = 4;
    public boolean stopServiceLock = false;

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
        if (PermissionUtil.hasPermission(context, Permission.READ_EXTERNAL_STORAGE) != null) {
            loadDownFileList();
            this.isLoad = true;
        }
    }

    public boolean checkPermission(Context context) {
        context = PermissionUtil.hasPermission(context, Permission.READ_EXTERNAL_STORAGE);
        if (!(context == null || this.isLoad)) {
            loadDownFileList();
        }
        return context;
    }

    public void loadData() {
        loadDownFileList();
    }

    public static String getVideoCacheFolder() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("HLWDownload");
        stringBuilder.append(File.separator);
        stringBuilder.append("video");
        return stringBuilder.toString();
    }

    private void startFileService() {
        Intent intent = new Intent(this.mContext, DownloadService.class);
        if (VERSION.SDK_INT >= 26) {
            this.mContext.startForegroundService(intent);
        } else {
            this.mContext.startService(intent);
        }
    }

    private void stopFileService() {
        if (!this.stopServiceLock) {
            this.stopServiceLock = true;
            new M3u8DownManager$1(this).start();
        }
    }

    public void createTask(List<DownloadData> list) {
        for (DownloadData downloadData : list) {
            if (!this.mDownTasks.containsKey(downloadData.getId())) {
                this.mDownTasks.put(downloadData.getId(), new M3u8Down(downloadData, this.dListener));
            }
            try {
                ((M3u8Down) this.mDownTasks.get(downloadData.getId())).downM3u8File();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean createTask(DownloadData downloadData) {
        if (isCached(downloadData.getId())) {
            ToastUtils.showShort("不能重复缓存");
            return false;
        } else if (isEnoughSpace()) {
            downloadData.setDownloadState(0);
            this.downloadingMap.put(downloadData.getId(), downloadData);
            if (!this.mDownTasks.containsKey(downloadData.getId())) {
                this.mDownTasks.put(downloadData.getId(), new M3u8Down(downloadData, this.dListener));
            }
            try {
                ((M3u8Down) this.mDownTasks.get(downloadData.getId())).downM3u8File();
                ToastUtils.showShort("加入正在缓存队列");
                return true;
            } catch (DownloadData downloadData2) {
                downloadData2.printStackTrace();
                return false;
            }
        } else {
            ToastUtils.showShort("缓存空间不足");
            return false;
        }
    }

    public void setVip(int i) {
        this.sleepValue = i;
    }

    public int getVip() {
        return this.sleepValue;
    }

    public List<DownloadData> getCachingList() {
        List<DownloadData> arrayList = new ArrayList();
        arrayList.addAll(this.downloadingMap.values());
        Collections.sort(arrayList, new M3u8DownManager$2(this));
        return arrayList;
    }

    public List<DownloadData> getCachedList() {
        List<DownloadData> arrayList = new ArrayList();
        arrayList.addAll(this.downloadedMap.values());
        Collections.sort(arrayList, new M3u8DownManager$3(this));
        return arrayList;
    }

    public void downItemOnClick(DownloadData downloadData) {
        if (downloadData.isFinish()) {
            ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(new Bundle()).navigation(this.mContext);
            return;
        }
        String str = "缓存空间不足";
        switch (downloadData.getDownloadState()) {
            case 0:
                if (this.downloadingMap.containsKey(downloadData.getId())) {
                    ((DownloadData) this.downloadingMap.get(downloadData.getId())).setDownloadState(2);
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
                    if (isEnoughSpace()) {
                        start(downloadData);
                        return;
                    }
                    ToastUtils.showShort(str);
                    noSpaceChangeState();
                    return;
                } else if (this.downloadingMap.containsKey(downloadData.getId())) {
                    ((DownloadData) this.downloadingMap.get(downloadData.getId())).setDownloadState(0);
                    onUpdateEventBus(downloadData);
                    return;
                } else {
                    return;
                }
            case 4:
            case 6:
                return;
            case 7:
                ToastUtils.showShort("网络已断开");
                return;
            case 8:
                if (isEnoughSpace()) {
                    spaceChangeState();
                    start(downloadData);
                    return;
                }
                ToastUtils.showShort(str);
                return;
            case 9:
                ToastUtils.showShort("文件损坏，缓存失败，请删除任务重新缓存！");
                return;
            case 10:
                start(downloadData);
                return;
            default:
                return;
        }
    }

    public void downPlay(DownloadData downloadData) {
        if (this.downloadingMap.containsKey(downloadData.getId())) {
            ((DownloadData) this.downloadingMap.get(downloadData.getId())).setDownloadState(10);
            pause(downloadData);
            onUpdateEventBus((DownloadData) this.downloadingMap.get(downloadData.getId()));
            ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(new Bundle()).navigation(this.mContext);
        }
    }

    private void start(DownloadData downloadData) {
        if (this.mDownTasks.containsKey(downloadData.getId())) {
            downloadData = (M3u8Down) this.mDownTasks.get(downloadData.getId());
        } else {
            M3u8Down m3u8Down = new M3u8Down(downloadData, this.dListener);
            this.mDownTasks.put(downloadData.getId(), m3u8Down);
            downloadData = m3u8Down;
        }
        try {
            startFileService();
            downloadData.start();
        } catch (DownloadData downloadData2) {
            downloadData2.printStackTrace();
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
                ((M3u8Down) this.mDownTasks.get(downloadData.getId())).delete();
                this.mDownTasks.remove(downloadData.getId());
                if (downloadData.getDownloadState() == 1) {
                    this.doingCount--;
                    autoStartNext();
                }
            } else {
                fileDelete(downloadData.getVideoUrl());
            }
            onDeleteEventBus(downloadData);
            if (this.mDownTasks.size() <= null) {
                stopFileService();
            }
            if (isEnoughSpace() != null) {
                spaceChangeState();
            }
        }
    }

    private void pause(DownloadData downloadData) {
        if (this.mDownTasks.containsKey(downloadData.getId())) {
            ((M3u8Down) this.mDownTasks.get(downloadData.getId())).pause();
        }
    }

    private void autoStartNext() {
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

    private void noSpaceChangeState() {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 1) {
                pause(downloadData);
            }
            ((DownloadData) this.downloadingMap.get(downloadData.getId())).setDownloadState(8);
        }
        this.doingCount = 0;
        onRefreshAllEventBus();
    }

    private void spaceChangeState() {
        Object obj = null;
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 8) {
                ((DownloadData) this.downloadingMap.get(downloadData.getId())).setDownloadState(2);
                obj = 1;
            }
        }
        if (obj != null) {
            onRefreshAllEventBus();
        }
    }

    private void loadDownFileList() {
        new M3u8DownManager$4(this).start();
    }

    private void revisesDownLoadData(File file, DownloadInfo downloadInfo) {
        String videoUrl = downloadInfo.getDownloadData().getVideoUrl();
        if (StringUtils.isNotEmpty(videoUrl)) {
            String str = "?";
            int lastIndexOf = videoUrl.lastIndexOf(str);
            if (lastIndexOf > 0 && file.getName().equals(Md5Util.getMd5(videoUrl))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(getVideoCacheFolder());
                stringBuilder.append(File.separator);
                String stringBuilder2 = stringBuilder.toString();
                String substring = videoUrl.substring(0, lastIndexOf);
                String substring2 = substring.substring(substring.lastIndexOf("/") + 1);
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(substring2);
                stringBuilder3.append(str);
                stringBuilder3.append(videoUrl.substring(lastIndexOf + 1));
                videoUrl = stringBuilder3.toString();
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(File.separator);
                stringBuilder4.append(videoUrl);
                File file2 = new File(file, stringBuilder4.toString());
                if (file2.exists() && file2.isFile()) {
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(file.getPath());
                    stringBuilder4.append(File.separator);
                    stringBuilder4.append(substring2);
                    file2.renameTo(new File(stringBuilder4.toString()));
                }
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(stringBuilder2);
                stringBuilder5.append(Md5Util.getMd5(substring));
                file.renameTo(new File(stringBuilder5.toString()));
                file = new StringBuilder();
                file.append(stringBuilder2);
                file.append(Md5Util.getMd5(substring));
                file = file.toString();
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append(file);
                stringBuilder6.append(File.separator);
                stringBuilder6.append("info");
                videoUrl = stringBuilder6.toString();
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append(file);
                stringBuilder5.append(File.separator);
                stringBuilder5.append(substring2);
                downloadInfo.setLocalUrl(videoUrl, stringBuilder5.toString());
                return;
            }
            return;
        }
        file = new StringBuilder();
        file.append(downloadInfo.getDownloadData().getVideoTitle());
        file.append("");
        Log.e("xxxx", file.toString());
    }

    private void loadDownFile(List<DownloadData> list) {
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
            str = Md5Util.getMd5Key(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getVideoCacheFolder());
            stringBuilder.append(File.separator);
            stringBuilder.append(str);
            _delete(new File(stringBuilder.toString()));
        }
    }

    private void _delete(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (int i = 0; i < listFiles.length; i++) {
                        if (listFiles[i].isDirectory()) {
                            _delete(listFiles[i]);
                        } else {
                            listFiles[i].delete();
                        }
                    }
                }
            }
            file.delete();
        }
    }

    public long getDownAllSize() {
        long j = 0;
        for (DownloadData downloadSize : this.downloadedMap.values()) {
            j += downloadSize.getDownloadSize();
        }
        for (DownloadData downloadSize2 : this.downloadingMap.values()) {
            j += downloadSize2.getDownloadSize();
        }
        return j;
    }

    public boolean isEnoughSpace() {
        return SizeUtils.Byte2MByte(SDCardUtils.getSDAvailableSize()) > ((float) ROM_MIN_TIPS);
    }

    public boolean isCached(String str) {
        return this.downloadedMap.containsKey(str) != null ? true : this.downloadingMap.containsKey(str);
    }

    public int getCacheState(String str) {
        return this.downloadedMap.containsKey(str) != null ? 2 : this.downloadingMap.containsKey(str);
    }

    public void setWatchSize(String str, int i) {
        if (this.downloadedMap.containsKey(str)) {
            ((DownloadData) this.downloadedMap.get(str)).setWatchSize(i);
            saveInfo((DownloadData) this.downloadedMap.get(str));
            onUpdateEventBus((DownloadData) this.downloadedMap.get(str));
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
            ((DownloadData) this.downloadingMap.get(downloadData.getId())).setDownloadState(7);
        }
        this.doingCount = 0;
        onRefreshAllEventBus();
    }

    public void onNetworkConnectedChangeState() {
        for (DownloadData id : this.downloadingMap.values()) {
            ((DownloadData) this.downloadingMap.get(id.getId())).setDownloadState(2);
        }
        onRefreshAllEventBus();
    }

    @Subscriber(tag = "net_on_disconnected")
    public void noNetWorkDis(NetworkType networkType) {
        onNetworkDisconnectedChangeState();
    }

    @Subscriber(tag = "net_on_connected")
    public void onNetWorkCon(NetworkType networkType) {
        onNetworkConnectedChangeState();
    }

    @Subscriber(tag = "account_change_token_isnot_use")
    public void onTokenChange(int i) {
        stopAll();
    }

    public void onUpdateEventBus(DownloadData downloadData) {
        EventBus.getDefault().post(new DownloadDataEvent(downloadData), DownloadTag.DOWN_UPDATE);
    }

    public void onFinishedEventBus(DownloadData downloadData) {
        EventBus.getDefault().post(new DownloadDataEvent(downloadData), DownloadTag.DOWN_FINISH);
    }

    public void onRefreshAllEventBus() {
        EventBus.getDefault().post("", DownloadTag.DOWN_REFRESH_ALL);
    }

    public void onDeleteEventBus(DownloadData downloadData) {
        EventBus.getDefault().post(new DownloadDataEvent(downloadData), DownloadTag.DOWN_DELETE);
    }

    @Subscriber(tag = "REQUEST_ORIENTATION_PORTRAIT")
    public void requestPori(String str) {
        for (DownloadData downloadData : this.downloadingMap.values()) {
            if (downloadData.getDownloadState() == 10 && this.doingCount > 0) {
                start(downloadData);
                return;
            }
        }
    }
}
