package com.iboluo.boluovl.db;

import android.support.transition.Transition;
import android.support.v4.app.NotificationCompat;
import com.luck.picture.lib.model.LocalMediaLoader;
import h.a.b.f;

/* loaded from: classes.dex */
public class UploadVideoTaskBeanDao$Properties {
    public static final f Id = new f(0, Long.class, Transition.MATCH_ID_STR, true, "_id");
    public static final f UserId = new f(1, String.class, "userId", false, "USER_ID");
    public static final f TaskId = new f(2, Long.TYPE, "taskId", false, "TASK_ID");
    public static final f Title = new f(3, String.class, "title", false, "TITLE");
    public static final f Tags = new f(4, String.class, "tags", false, "TAGS");
    public static final f LocalCoverUrl = new f(5, String.class, "localCoverUrl", false, "LOCAL_COVER_URL");
    public static final f CoverUrl = new f(6, String.class, "CoverUrl", false, "COVER_URL");
    public static final f LocalVideoUrl = new f(7, String.class, "localVideoUrl", false, "LOCAL_VIDEO_URL");
    public static final f VideoUrl = new f(8, String.class, "videoUrl", false, "VIDEO_URL");
    public static final f VideoPrice = new f(9, Integer.TYPE, "videoPrice", false, "VIDEO_PRICE");
    public static final f CoverHeight = new f(10, Integer.TYPE, "coverHeight", false, "COVER_HEIGHT");
    public static final f CoverWidth = new f(11, Integer.TYPE, "coverWidth", false, "COVER_WIDTH");
    public static final f Progress = new f(12, Integer.TYPE, NotificationCompat.CATEGORY_PROGRESS, false, "PROGRESS");
    public static final f AddTime = new f(13, Long.TYPE, "addTime", false, "ADD_TIME");
    public static final f Duration = new f(14, Long.TYPE, LocalMediaLoader.DURATION, false, "DURATION");
}
