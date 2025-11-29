package com.seven.movie.cachemovie.m3u8download;

import android.content.Intent;

class M3u8DownManager$1 extends Thread {
    final /* synthetic */ M3u8DownManager this$0;

    M3u8DownManager$1(M3u8DownManager m3u8DownManager) {
        this.this$0 = m3u8DownManager;
    }

    public void run() {
        try {
            Thread.sleep(3000);
            M3u8DownManager.access$000(this.this$0).stopService(new Intent(M3u8DownManager.access$000(this.this$0), DownloadService.class));
            this.this$0.stopServiceLock = false;
        } catch (InterruptedException e) {
            e.printStackTrace();
            this.this$0.stopServiceLock = false;
        }
    }
}
