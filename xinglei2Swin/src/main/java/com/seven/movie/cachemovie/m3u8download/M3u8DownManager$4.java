package com.seven.movie.cachemovie.m3u8download;

import com.seven.movie.commonsdk.core.EventBusHub.DownloadTag;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

class M3u8DownManager$4 extends Thread {
    final /* synthetic */ M3u8DownManager this$0;

    M3u8DownManager$4(M3u8DownManager m3u8DownManager) {
        this.this$0 = m3u8DownManager;
    }

    public void run() {
        List arrayList = new ArrayList();
        File[] listFiles = new File(M3u8DownManager.getVideoCacheFolder()).listFiles();
        if (listFiles != null) {
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    File file = listFiles[i];
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(File.separator);
                    stringBuilder.append("info");
                    File file2 = new File(file, stringBuilder.toString());
                    if (file2.exists() && file2.isFile()) {
                        DownloadInfo downloadInfo = new DownloadInfo();
                        if (downloadInfo.load(file2)) {
                            M3u8DownManager.access$100(this.this$0, listFiles[i], downloadInfo);
                            downloadInfo.getDownloadData().setDownloadState(2);
                            arrayList.add(downloadInfo.getDownloadData());
                        } else {
                            M3u8DownManager.access$200(this.this$0, listFiles[i]);
                        }
                    } else {
                        M3u8DownManager.access$200(this.this$0, listFiles[i]);
                    }
                }
            }
        }
        M3u8DownManager.access$300(this.this$0, arrayList);
        EventBus.getDefault().post("", DownloadTag.DOWN_LOAD);
        M3u8DownManager.access$402(this.this$0, true);
    }
}
