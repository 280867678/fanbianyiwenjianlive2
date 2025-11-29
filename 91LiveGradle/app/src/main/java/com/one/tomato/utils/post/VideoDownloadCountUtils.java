package com.one.tomato.utils.post;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class VideoDownloadCountUtils {
    private static VideoDownloadCountUtils videoDownloadCountUtils;
    private int vipSaveCount = 3;

    private VideoDownloadCountUtils() {
        new ArrayList();
        new ArrayList();
    }

    public static VideoDownloadCountUtils getInstance() {
        if (videoDownloadCountUtils == null) {
            synchronized (VideoDownloadCountUtils.class) {
                if (videoDownloadCountUtils == null) {
                    videoDownloadCountUtils = new VideoDownloadCountUtils();
                }
            }
        }
        return videoDownloadCountUtils;
    }

    public int getVipSaveCount() {
        if (this.vipSaveCount <= 0) {
            this.vipSaveCount = 0;
        }
        return this.vipSaveCount;
    }
}
