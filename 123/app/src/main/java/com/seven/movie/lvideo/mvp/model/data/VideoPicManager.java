package com.seven.movie.lvideo.mvp.model.data;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.common.use.util.ArrayUtils;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class VideoPicManager {
    private static final int MAX_PIC = 8;
    private static VideoPicManager videoPicManager;
    private List<UploadVideoInfo> uploadVideoInfos;

    public static VideoPicManager getInstance() {
        if (videoPicManager == null) {
            videoPicManager = new VideoPicManager();
        }
        return videoPicManager;
    }

    public List<UploadVideoInfo> getVideoDataInfo(String str, int i) {
        this.uploadVideoInfos = new ArrayList();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
        int videoIntData = getVideoIntData(extractMetadata);
        int videoIntData2 = getVideoIntData(extractMetadata2);
        int videoIntData3 = getVideoIntData(extractMetadata3);
        int i2 = (videoIntData - 100) / 7;
        int i3 = 100;
        int i4 = 0;
        while (i3 < videoIntData) {
            UploadVideoInfo uploadVideoInfo = new UploadVideoInfo();
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(i3 * 1000, 2);
            if (frameAtTime != null) {
                uploadVideoInfo.setBitmap(frameAtTime);
                uploadVideoInfo.setDuration(i3);
                uploadVideoInfo.setHeight(videoIntData3);
                uploadVideoInfo.setWidth(videoIntData2);
                this.uploadVideoInfos.add(uploadVideoInfo);
                uploadVideoInfo.setSelect(i == i4);
            }
            i3 += i2;
            i4++;
        }
        mediaMetadataRetriever.release();
        return this.uploadVideoInfos;
    }

    public Bitmap getFirstBitmap(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime(100000L, 2);
    }

    public Bitmap getBitmap(int i) {
        List<UploadVideoInfo> list = this.uploadVideoInfos;
        if (list == null || list.size() < i + 1) {
            return null;
        }
        return this.uploadVideoInfos.get(i).getBitmap();
    }

    public UploadVideoInfo getUploadVideoInfo(int i) {
        List<UploadVideoInfo> list = this.uploadVideoInfos;
        if (list == null || list.size() < i + 1) {
            return null;
        }
        return this.uploadVideoInfos.get(i);
    }

    public long getTotalDuration(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return getVideoIntData(mediaMetadataRetriever.extractMetadata(9));
    }

    public void setSelectData(List<UploadVideoInfo> list, int i) {
        clearSelect(list);
        list.get(i).setSelect(true);
    }

    public void clearSelect(List<UploadVideoInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setSelect(false);
        }
    }

    private int getVideoIntData(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void clean() {
        if (ArrayUtils.isNotEmpty(this.uploadVideoInfos)) {
            this.uploadVideoInfos.clear();
        }
    }
}
