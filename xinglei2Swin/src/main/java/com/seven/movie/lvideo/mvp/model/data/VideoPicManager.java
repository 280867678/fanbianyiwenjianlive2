package com.seven.movie.lvideo.mvp.model.data;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.common.use.util.ArrayUtils;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import java.util.ArrayList;
import java.util.List;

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
        str = mediaMetadataRetriever.extractMetadata(9);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        str = getVideoIntData(str);
        int videoIntData = getVideoIntData(extractMetadata);
        int videoIntData2 = getVideoIntData(extractMetadata2);
        int i2 = (str - 100) / 7;
        int i3 = 100;
        int i4 = 0;
        while (i3 < str) {
            UploadVideoInfo uploadVideoInfo = new UploadVideoInfo();
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime((long) (i3 * 1000), 2);
            if (frameAtTime != null) {
                uploadVideoInfo.setBitmap(frameAtTime);
                uploadVideoInfo.setDuration(i3);
                uploadVideoInfo.setHeight(videoIntData2);
                uploadVideoInfo.setWidth(videoIntData);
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
        return mediaMetadataRetriever.getFrameAtTime(100000, 2);
    }

    public Bitmap getBitmap(int i) {
        List list = this.uploadVideoInfos;
        return (list == null || list.size() < i + 1) ? 0 : ((UploadVideoInfo) this.uploadVideoInfos.get(i)).getBitmap();
    }

    public UploadVideoInfo getUploadVideoInfo(int i) {
        List list = this.uploadVideoInfos;
        return (list == null || list.size() < i + 1) ? 0 : (UploadVideoInfo) this.uploadVideoInfos.get(i);
    }

    public long getTotalDuration(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return (long) getVideoIntData(mediaMetadataRetriever.extractMetadata(9));
    }

    public void setSelectData(List<UploadVideoInfo> list, int i) {
        clearSelect(list);
        ((UploadVideoInfo) list.get(i)).setSelect(1);
    }

    public void clearSelect(List<UploadVideoInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            ((UploadVideoInfo) list.get(i)).setSelect(false);
        }
    }

    private int getVideoIntData(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ Exception -> 0x0005 }
        return r1;
    L_0x0005:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.model.data.VideoPicManager.getVideoIntData(java.lang.String):int");
    }

    public void clean() {
        if (ArrayUtils.isNotEmpty(this.uploadVideoInfos)) {
            this.uploadVideoInfos.clear();
        }
    }
}
