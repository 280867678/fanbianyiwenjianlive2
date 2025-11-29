package com.luck.picture.lib.model;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import com.iceteck.silicompressorr.FileUtils;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.MediaData;
import com.luck.picture.lib.listener.OnQueryDataResultListener;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import java.util.ArrayList;
import java.util.List;

class LocalMediaPageLoader$1 extends PictureThreadUtils$SimpleTask<MediaData> {
    final /* synthetic */ LocalMediaPageLoader this$0;
    final /* synthetic */ long val$bucketId;
    final /* synthetic */ int val$limit;
    final /* synthetic */ OnQueryDataResultListener val$listener;
    final /* synthetic */ int val$page;
    final /* synthetic */ int val$pageSize;

    LocalMediaPageLoader$1(LocalMediaPageLoader localMediaPageLoader, int i, int i2, int i3, long j, OnQueryDataResultListener onQueryDataResultListener) {
        this.this$0 = localMediaPageLoader;
        this.val$page = i;
        this.val$limit = i2;
        this.val$pageSize = i3;
        this.val$bucketId = j;
        this.val$listener = onQueryDataResultListener;
    }

    public MediaData doInBackground() {
        Cursor query;
        Exception e;
        String access$700;
        StringBuilder stringBuilder;
        Throwable th;
        try {
            String str;
            int i = 1;
            if (this.val$page == -1) {
                str = "_id DESC";
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("_id DESC limit ");
                stringBuilder2.append(r1.val$limit);
                stringBuilder2.append(" offset ");
                stringBuilder2.append((r1.val$page - 1) * r1.val$pageSize);
                str = stringBuilder2.toString();
            }
            query = LocalMediaPageLoader.access$400(r1.this$0).getContentResolver().query(LocalMediaPageLoader.access$000(), LocalMediaPageLoader.access$100(), LocalMediaPageLoader.access$200(r1.this$0, r1.val$bucketId), LocalMediaPageLoader.access$300(r1.this$0, r1.val$bucketId), str);
            if (query != null) {
                try {
                    List arrayList = new ArrayList();
                    int i2 = 0;
                    if (query.getCount() > 0) {
                        query.moveToFirst();
                        while (true) {
                            long j = query.getLong(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[i2]));
                            String string = query.getString(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[i]));
                            String access$500 = SdkVersionUtils.checkedAndroid_Q() ? LocalMediaPageLoader.access$500(j) : string;
                            if (!LocalMediaPageLoader.access$600(r1.this$0).isFilterInvalidFile || PictureFileUtils.isFileExists(string)) {
                                String string2 = query.getString(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[2]));
                                if (TextUtils.isEmpty(string2)) {
                                    string2 = PictureMimeType.ofJPEG();
                                }
                                if (string2.endsWith(FileUtils.MIME_TYPE_IMAGE)) {
                                    if (PictureMimeType.isContent(access$500)) {
                                        string2 = PictureMimeType.getImageMimeType(string);
                                    } else {
                                        string2 = PictureMimeType.getImageMimeType(access$500);
                                    }
                                    if (!LocalMediaPageLoader.access$600(r1.this$0).isGif && PictureMimeType.isGif(r5)) {
                                    }
                                }
                                String str2 = string2;
                                int i3 = query.getInt(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[3]));
                                int i4 = query.getInt(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[4]));
                                long j2 = query.getLong(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[5]));
                                long j3 = query.getLong(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[6]));
                                string2 = query.getString(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[7]));
                                String string3 = query.getString(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[8]));
                                long j4 = query.getLong(query.getColumnIndexOrThrow(LocalMediaPageLoader.access$100()[9]));
                                if (LocalMediaPageLoader.access$600(r1.this$0).filterFileSize <= 0.0f || ((float) j3) <= LocalMediaPageLoader.access$600(r1.this$0).filterFileSize * 1048576.0f) {
                                    if (PictureMimeType.isHasVideo(str2)) {
                                        if (PictureMimeType.isHasConfigVideo(str2)) {
                                            if (LocalMediaPageLoader.access$600(r1.this$0).videoMinSecond <= 0 || j2 >= ((long) LocalMediaPageLoader.access$600(r1.this$0).videoMinSecond)) {
                                                if (LocalMediaPageLoader.access$600(r1.this$0).videoMaxSecond <= 0 || j2 <= ((long) LocalMediaPageLoader.access$600(r1.this$0).videoMaxSecond)) {
                                                    if (j2 != 0) {
                                                        if (j3 <= 0) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(new LocalMedia(j, access$500, string, string3, string2, j2, LocalMediaPageLoader.access$600(r1.this$0).chooseMode, str2, i3, i4, j3, j4));
                                }
                            }
                            if (!query.moveToNext()) {
                                break;
                            }
                            i = 1;
                            i2 = 0;
                        }
                    }
                    MediaData mediaData = new MediaData(query.getCount() > 0, arrayList);
                    if (!(query == null || query.isClosed())) {
                        query.close();
                    }
                    return mediaData;
                } catch (Exception e2) {
                    e = e2;
                    try {
                        e.printStackTrace();
                        access$700 = LocalMediaPageLoader.access$700();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("loadMedia Page Data Error: ");
                        stringBuilder.append(e.getMessage());
                        Log.i(access$700, stringBuilder.toString());
                        query.close();
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!(query == null || query.isClosed())) {
                            query.close();
                        }
                        throw th;
                    }
                }
            }
            if (!(query == null || query.isClosed())) {
                query.close();
            }
            return null;
        } catch (Exception e3) {
            e = e3;
            query = null;
            e.printStackTrace();
            access$700 = LocalMediaPageLoader.access$700();
            stringBuilder = new StringBuilder();
            stringBuilder.append("loadMedia Page Data Error: ");
            stringBuilder.append(e.getMessage());
            Log.i(access$700, stringBuilder.toString());
            if (!(query == null || query.isClosed())) {
                query.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            query = null;
            query.close();
            throw th;
        }
    }

    public void onSuccess(MediaData mediaData) {
        OnQueryDataResultListener onQueryDataResultListener = this.val$listener;
        if (onQueryDataResultListener != null && mediaData != null) {
            onQueryDataResultListener.onComplete(mediaData.data, this.val$page, mediaData.isHasNextMore);
        }
    }
}
