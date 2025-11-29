package com.luck.picture.lib.model;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.p004v7.widget.RecyclerView;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.rxbus2.RxUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p067e.p266p.p267a.p268a.p271h.C4731a;

/* loaded from: classes.dex */
public class LocalMediaLoader {
    public static final int AUDIO_DURATION = 500;
    public static final String NOT_GIF = "!='image/gif'";
    public static final String ORDER_BY = "_id DESC";
    public static final String SELECTION = "media_type=? AND _size>0";
    public static final String SELECTION_NOT_GIF = "media_type=? AND _size>0 AND mime_type!='image/gif'";
    public boolean isAndroidQ = SdkVersionUtils.checkedAndroid_Q();
    public boolean isGif;
    public Context mContext;
    public int type;
    public long videoMaxS;
    public long videoMinS;
    public static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    public static final String DURATION = "duration";
    public static final String[] PROJECTION = {"_id", "_data", "mime_type", "width", "height", DURATION};
    public static final String[] SELECTION_ALL_ARGS = {String.valueOf(1), String.valueOf(3)};

    /* loaded from: classes.dex */
    public interface LocalMediaLoadListener {
        void loadComplete(List<LocalMediaFolder> list);
    }

    public LocalMediaLoader(Context context, int i, boolean z, long j, long j2) {
        this.mContext = context.getApplicationContext();
        this.type = i;
        this.isGif = z;
        this.videoMaxS = j;
        this.videoMinS = j2;
    }

    /* renamed from: a */
    public static /* synthetic */ int m18693a(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        int imageNum;
        int imageNum2;
        if (localMediaFolder.getImages() == null || localMediaFolder2.getImages() == null || (imageNum = localMediaFolder.getImageNum()) == (imageNum2 = localMediaFolder2.getImageNum())) {
            return 0;
        }
        return imageNum < imageNum2 ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDurationCondition(long j, long j2) {
        long j3 = this.videoMaxS;
        if (j3 == 0) {
            j3 = RecyclerView.FOREVER_NS;
        }
        if (j != 0) {
            j3 = Math.min(j3, j);
        }
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(Math.max(j2, this.videoMinS));
        objArr[1] = Math.max(j2, this.videoMinS) == 0 ? "" : "=";
        objArr[2] = Long.valueOf(j3);
        return String.format(locale, "%d <%s duration and duration <= %d", objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LocalMediaFolder getImageFolder(String str, List<LocalMediaFolder> list) {
        File parentFile = new File(str).getParentFile();
        for (LocalMediaFolder localMediaFolder : list) {
            if (localMediaFolder.getName().equals(parentFile.getName())) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.setName(parentFile.getName());
        localMediaFolder2.setPath(parentFile.getAbsolutePath());
        localMediaFolder2.setFirstImagePath(str);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getRealPathAndroid_Q(long j) {
        return QUERY_URI.buildUpon().appendPath(String.valueOf(j)).build().toString();
    }

    public static String getSelectionArgsForAllMediaCondition(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("(media_type=?");
        sb.append(z ? "" : " AND mime_type!='image/gif'");
        sb.append(" OR ");
        sb.append("media_type=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append("_size");
        sb.append(">0");
        return sb.toString();
    }

    public static String getSelectionArgsForSingleMediaCondition(String str) {
        return "media_type=? AND _size>0 AND " + str;
    }

    public static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sortFolder(List<LocalMediaFolder> list) {
        Collections.sort(list, C4731a.f17199b);
    }

    public void loadAllMedia(final LocalMediaLoadListener localMediaLoadListener) {
        RxUtils.m18688io(new RxUtils.RxSimpleTask<List<LocalMediaFolder>>() { // from class: com.luck.picture.lib.model.LocalMediaLoader.1
            /* JADX WARN: Can't wrap try/catch for region: R(9:2|(1:(1:(1:(7:7|17|42|18|(5:22|(4:23|(1:25)(1:26)|27|(1:44)(1:37))|29|(3:31|(1:33)(1:34)|35)|36)|40|41)(1:8))(1:9))(3:10|(1:12)(1:13)|14))(1:15)|16|17|42|18|(6:20|22|(5:23|(0)(0)|27|(0)(0)|37)|29|(0)|36)|40|41) */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x017b, code lost:
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x017c, code lost:
                r0.printStackTrace();
             */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00ab A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:18:0x007a, B:20:0x008b, B:22:0x0091, B:23:0x0094, B:25:0x00ab, B:26:0x00b2, B:27:0x00c0, B:29:0x0131, B:31:0x0137, B:33:0x0158, B:34:0x0165, B:35:0x0171), top: B:42:0x007a }] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00b2 A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:18:0x007a, B:20:0x008b, B:22:0x0091, B:23:0x0094, B:25:0x00ab, B:26:0x00b2, B:27:0x00c0, B:29:0x0131, B:31:0x0137, B:33:0x0158, B:34:0x0165, B:35:0x0171), top: B:42:0x007a }] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0137 A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:18:0x007a, B:20:0x008b, B:22:0x0091, B:23:0x0094, B:25:0x00ab, B:26:0x00b2, B:27:0x00c0, B:29:0x0131, B:31:0x0137, B:33:0x0158, B:34:0x0165, B:35:0x0171), top: B:42:0x007a }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0178 A[LOOP:0: B:23:0x0094->B:37:0x0178, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0131 A[EDGE_INSN: B:44:0x0131->B:29:0x0131 ?: BREAK  , SYNTHETIC] */
            @Override // com.luck.picture.lib.rxbus2.RxUtils.RxSimpleTask
            @android.support.annotation.NonNull
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.util.List<com.luck.picture.lib.entity.LocalMediaFolder> doSth(java.lang.Object... r20) {
                /*
                    Method dump skipped, instructions count: 388
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.model.LocalMediaLoader.C16941.doSth(java.lang.Object[]):java.util.List");
            }

            @Override // com.luck.picture.lib.rxbus2.RxUtils.RxSimpleTask
            public List<LocalMediaFolder> getDefault() {
                return new ArrayList();
            }

            public void onNext(List<LocalMediaFolder> list) {
                super.onNext((C16941) list);
                LocalMediaLoadListener localMediaLoadListener2 = localMediaLoadListener;
                if (localMediaLoadListener2 != null) {
                    localMediaLoadListener2.loadComplete(list);
                }
            }
        });
    }
}
