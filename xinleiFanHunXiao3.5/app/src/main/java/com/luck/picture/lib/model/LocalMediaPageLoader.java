package com.luck.picture.lib.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.luck.picture.lib.C3201R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.entity.MediaData;
import com.luck.picture.lib.listener.OnQueryDataResultListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.ValueOf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class LocalMediaPageLoader {
    private static final int AUDIO_DURATION = 500;
    private static final String COLUMN_BUCKET_ID = "bucket_id";
    private static final String COLUMN_COUNT = "count";
    private static final long FILE_SIZE_UNIT = 1048576;
    private static final String GROUP_BY_BUCKET_Id = " GROUP BY (bucket_id";
    private static final String NOT_GIF = "!='image/gif' AND mime_type!='image/*'";
    private static final String NOT_GIF_UNKNOWN = "!='image/*'";
    private static final String ORDER_BY = "_id DESC";
    private static final String SELECTION = "(media_type=? ) AND _size>0) GROUP BY (bucket_id";
    private static final String SELECTION_29 = "media_type=?  AND _size>0";
    private static final String SELECTION_NOT_GIF = "(media_type=? AND mime_type!='image/gif' AND mime_type!='image/*') AND _size>0) GROUP BY (bucket_id";
    private static final String SELECTION_NOT_GIF_29 = "media_type=? AND mime_type!='image/gif' AND mime_type!='image/*' AND _size>0";
    private static final String SELECTION_SPECIFIED_FORMAT = "(media_type=? AND mime_type";
    private static final String SELECTION_SPECIFIED_FORMAT_29 = "media_type=? AND mime_type";
    private static final String TAG = "LocalMediaPageLoader";
    private static LocalMediaPageLoader instance;
    private PictureSelectionConfig config;
    private Context mContext;
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] SELECTION_ALL_ARGS = {String.valueOf(1), String.valueOf(3)};
    private static final String COLUMN_BUCKET_DISPLAY_NAME = "bucket_display_name";
    private static final String[] PROJECTION_29 = {TransferTable.COLUMN_ID, "bucket_id", COLUMN_BUCKET_DISPLAY_NAME, "mime_type"};
    private static final String[] PROJECTION = {TransferTable.COLUMN_ID, "_data", "bucket_id", COLUMN_BUCKET_DISPLAY_NAME, "mime_type", "COUNT(*) AS count"};
    private static final String[] PROJECTION_PAGE = {TransferTable.COLUMN_ID, "_data", "mime_type", "width", "height", "duration", "_size", COLUMN_BUCKET_DISPLAY_NAME, "_display_name", "bucket_id"};

    private static String getSelectionArgsForSingleMediaCondition(String str) {
        if (SdkVersionUtils.checkedAndroid_Q()) {
            return "media_type=? AND _size>0 AND " + str;
        }
        return "(media_type=?) AND _size>0 AND " + str + ")" + GROUP_BY_BUCKET_Id;
    }

    private static String getSelectionArgsForAllMediaCondition(String str, boolean z) {
        String str2 = "";
        if (SdkVersionUtils.checkedAndroid_Q()) {
            StringBuilder sb = new StringBuilder();
            sb.append("(media_type=?");
            if (!z) {
                str2 = " AND mime_type!='image/gif' AND mime_type!='image/*'";
            }
            sb.append(str2);
            sb.append(" OR ");
            sb.append("media_type");
            sb.append("=? AND ");
            sb.append(str);
            sb.append(") AND ");
            sb.append("_size");
            sb.append(">0");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(media_type=?");
        if (!z) {
            str2 = " AND mime_type!='image/gif' AND mime_type!='image/*'";
        }
        sb2.append(str2);
        sb2.append(" OR ");
        sb2.append("media_type=? AND ");
        sb2.append(str);
        sb2.append(") AND ");
        sb2.append("_size");
        sb2.append(">0)");
        sb2.append(GROUP_BY_BUCKET_Id);
        return sb2.toString();
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private static String[] getSelectionArgsForPageSingleMediaType(int i, long j) {
        return j == -1 ? new String[]{String.valueOf(i)} : new String[]{String.valueOf(i), ValueOf.toString(Long.valueOf(j))};
    }

    public LocalMediaPageLoader(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.mContext = context;
        this.config = pictureSelectionConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
        if (r10.isClosed() == false) goto L_0x007b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
        if (r10.isClosed() == false) goto L_0x007b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
        r10.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [long] */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getFirstCover(long j) {
        Throwable th;
        Cursor cursor;
        Exception e;
        try {
            try {
                cursor = this.mContext.getContentResolver().query(QUERY_URI, new String[]{TransferTable.COLUMN_ID, "_data"}, getPageSelection(j), getPageSelectionArgs(j), "_id DESC limit 1 offset 0");
                if (cursor != null) {
                    try {
                        if (cursor.getCount() > 0) {
                            if (cursor.moveToFirst()) {
                                String realPathAndroid_Q = SdkVersionUtils.checkedAndroid_Q() ? getRealPathAndroid_Q(cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID))) : cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return realPathAndroid_Q;
                            }
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        if (cursor != null) {
                        }
                        return null;
                    }
                }
                if (cursor != null) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (j != 0 && !j.isClosed()) {
                    j.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            j = 0;
            if (j != 0) {
                j.close();
            }
            throw th;
        }
        return null;
    }

    public void loadPageMediaData(long j, int i, int i2, OnQueryDataResultListener onQueryDataResultListener) {
        loadPageMediaData(j, i, i2, this.config.pageSize, onQueryDataResultListener);
    }

    public void loadPageMediaData(long j, int i, OnQueryDataResultListener onQueryDataResultListener) {
        int i2 = this.config.pageSize;
        loadPageMediaData(j, i, i2, i2, onQueryDataResultListener);
    }

    public void loadPageMediaData(final long j, final int i, final int i2, final int i3, final OnQueryDataResultListener onQueryDataResultListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<MediaData>() { // from class: com.luck.picture.lib.model.LocalMediaPageLoader.1
            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public MediaData doInBackground() {
                Cursor cursor;
                Throwable th;
                Exception e;
                String str;
                try {
                    char c = 1;
                    if (i == -1) {
                        str = LocalMediaPageLoader.ORDER_BY;
                    } else {
                        str = "_id DESC limit " + i2 + " offset " + ((i - 1) * i3);
                    }
                    cursor = LocalMediaPageLoader.this.mContext.getContentResolver().query(LocalMediaPageLoader.QUERY_URI, LocalMediaPageLoader.PROJECTION_PAGE, LocalMediaPageLoader.this.getPageSelection(j), LocalMediaPageLoader.this.getPageSelectionArgs(j), str);
                    if (cursor != null) {
                        try {
                            try {
                                ArrayList arrayList = new ArrayList();
                                char c2 = 0;
                                if (cursor.getCount() > 0) {
                                    cursor.moveToFirst();
                                    while (true) {
                                        long j2 = cursor.getLong(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[c2]));
                                        String string = cursor.getString(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[c]));
                                        String realPathAndroid_Q = SdkVersionUtils.checkedAndroid_Q() ? LocalMediaPageLoader.getRealPathAndroid_Q(j2) : string;
                                        if (!LocalMediaPageLoader.this.config.isFilterInvalidFile || PictureFileUtils.isFileExists(string)) {
                                            String string2 = cursor.getString(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[2]));
                                            if (TextUtils.isEmpty(string2)) {
                                                string2 = PictureMimeType.ofJPEG();
                                            }
                                            if (PictureMimeType.isHasImage(string2)) {
                                                if (PictureMimeType.isContent(realPathAndroid_Q)) {
                                                    string2 = PictureMimeType.getImageMimeType(string);
                                                } else {
                                                    string2 = PictureMimeType.getImageMimeType(realPathAndroid_Q);
                                                }
                                                if (!LocalMediaPageLoader.this.config.isGif) {
                                                    if (PictureMimeType.isGif(string2)) {
                                                    }
                                                }
                                                if (!PictureMimeType.isSuffixOfImage(string)) {
                                                }
                                            }
                                            int i4 = cursor.getInt(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[3]));
                                            int i5 = cursor.getInt(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[4]));
                                            long j3 = cursor.getLong(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[5]));
                                            long j4 = cursor.getLong(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[6]));
                                            String string3 = cursor.getString(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[7]));
                                            String string4 = cursor.getString(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[8]));
                                            long j5 = cursor.getLong(cursor.getColumnIndexOrThrow(LocalMediaPageLoader.PROJECTION_PAGE[9]));
                                            if ((LocalMediaPageLoader.this.config.filterFileSize <= 0.0f || ((float) j4) <= LocalMediaPageLoader.this.config.filterFileSize * 1048576.0f) && (!PictureMimeType.isHasVideo(string2) || (PictureMimeType.isHasConfigVideo(string2) && ((LocalMediaPageLoader.this.config.videoMinSecond <= 0 || j3 >= LocalMediaPageLoader.this.config.videoMinSecond) && ((LocalMediaPageLoader.this.config.videoMaxSecond <= 0 || j3 <= LocalMediaPageLoader.this.config.videoMaxSecond) && j3 != 0 && j4 > 0))))) {
                                                arrayList.add(new LocalMedia(j2, realPathAndroid_Q, string, string4, string3, j3, LocalMediaPageLoader.this.config.chooseMode, string2, i4, i5, j4, j5));
                                            }
                                        }
                                        if (!cursor.moveToNext()) {
                                            break;
                                        }
                                        c = 1;
                                        c2 = 0;
                                    }
                                }
                                MediaData mediaData = new MediaData(cursor.getCount() > 0, arrayList);
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return mediaData;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                Log.i(LocalMediaPageLoader.TAG, "loadMedia Page Data Error: " + e.getMessage());
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } else {
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    cursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }

            public void onSuccess(MediaData mediaData) {
                OnQueryDataResultListener onQueryDataResultListener2 = onQueryDataResultListener;
                if (onQueryDataResultListener2 != null && mediaData != null) {
                    onQueryDataResultListener2.onComplete(mediaData.data, i, mediaData.isHasNextMore);
                }
            }
        });
    }

    public void loadAllMedia(final OnQueryDataResultListener onQueryDataResultListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<List<LocalMediaFolder>>() { // from class: com.luck.picture.lib.model.LocalMediaPageLoader.2
            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public List<LocalMediaFolder> doInBackground() {
                int i;
                long j;
                Cursor query = LocalMediaPageLoader.this.mContext.getContentResolver().query(LocalMediaPageLoader.QUERY_URI, SdkVersionUtils.checkedAndroid_Q() ? LocalMediaPageLoader.PROJECTION_29 : LocalMediaPageLoader.PROJECTION, LocalMediaPageLoader.this.getSelection(), LocalMediaPageLoader.this.getSelectionArgs(), LocalMediaPageLoader.ORDER_BY);
                if (query != null) {
                    try {
                        try {
                            int count = query.getCount();
                            ArrayList arrayList = new ArrayList();
                            if (count > 0) {
                                if (SdkVersionUtils.checkedAndroid_Q()) {
                                    HashMap hashMap = new HashMap();
                                    while (query.moveToNext()) {
                                        long j2 = query.getLong(query.getColumnIndex("bucket_id"));
                                        Long l = (Long) hashMap.get(Long.valueOf(j2));
                                        if (l == null) {
                                            j = 1L;
                                        } else {
                                            j = Long.valueOf(l.longValue() + 1);
                                        }
                                        hashMap.put(Long.valueOf(j2), j);
                                    }
                                    if (query.moveToFirst()) {
                                        HashSet hashSet = new HashSet();
                                        i = 0;
                                        do {
                                            long j3 = query.getLong(query.getColumnIndex("bucket_id"));
                                            if (!hashSet.contains(Long.valueOf(j3))) {
                                                LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                                localMediaFolder.setBucketId(j3);
                                                String string = query.getString(query.getColumnIndex(LocalMediaPageLoader.COLUMN_BUCKET_DISPLAY_NAME));
                                                long longValue = ((Long) hashMap.get(Long.valueOf(j3))).longValue();
                                                long j4 = query.getLong(query.getColumnIndex(TransferTable.COLUMN_ID));
                                                localMediaFolder.setName(string);
                                                localMediaFolder.setImageNum(ValueOf.toInt(Long.valueOf(longValue)));
                                                localMediaFolder.setFirstImagePath(LocalMediaPageLoader.getRealPathAndroid_Q(j4));
                                                arrayList.add(localMediaFolder);
                                                hashSet.add(Long.valueOf(j3));
                                                i = (int) (i + longValue);
                                            }
                                        } while (query.moveToNext());
                                    } else {
                                        i = 0;
                                    }
                                } else {
                                    query.moveToFirst();
                                    i = 0;
                                    do {
                                        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                                        long j5 = query.getLong(query.getColumnIndex("bucket_id"));
                                        String string2 = query.getString(query.getColumnIndex(LocalMediaPageLoader.COLUMN_BUCKET_DISPLAY_NAME));
                                        int i2 = query.getInt(query.getColumnIndex("count"));
                                        localMediaFolder2.setBucketId(j5);
                                        localMediaFolder2.setFirstImagePath(query.getString(query.getColumnIndex("_data")));
                                        localMediaFolder2.setName(string2);
                                        localMediaFolder2.setImageNum(i2);
                                        arrayList.add(localMediaFolder2);
                                        i += i2;
                                    } while (query.moveToNext());
                                }
                                LocalMediaPageLoader.this.sortFolder(arrayList);
                                LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                localMediaFolder3.setImageNum(i);
                                localMediaFolder3.setChecked(true);
                                localMediaFolder3.setBucketId(-1L);
                                if (query.moveToFirst()) {
                                    localMediaFolder3.setFirstImagePath(SdkVersionUtils.checkedAndroid_Q() ? LocalMediaPageLoader.getFirstUri(query) : LocalMediaPageLoader.getFirstUrl(query));
                                }
                                localMediaFolder3.setName(LocalMediaPageLoader.this.config.chooseMode == PictureMimeType.ofAudio() ? LocalMediaPageLoader.this.mContext.getString(C3201R.string.picture_all_audio) : LocalMediaPageLoader.this.mContext.getString(C3201R.string.picture_camera_roll));
                                localMediaFolder3.setOfAllType(LocalMediaPageLoader.this.config.chooseMode);
                                localMediaFolder3.setCameraFolder(true);
                                arrayList.add(0, localMediaFolder3);
                                if (query != null && !query.isClosed()) {
                                    query.close();
                                }
                                return arrayList;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            String str = LocalMediaPageLoader.TAG;
                            Log.i(str, "loadAllMedia Data Error: " + e.getMessage());
                            if (query != null && !query.isClosed()) {
                                query.close();
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        if (query != null && !query.isClosed()) {
                            query.close();
                        }
                        throw th;
                    }
                }
                if (query != null && !query.isClosed()) {
                    query.close();
                }
                return new ArrayList();
            }

            public void onSuccess(List<LocalMediaFolder> list) {
                OnQueryDataResultListener onQueryDataResultListener2 = onQueryDataResultListener;
                if (onQueryDataResultListener2 != null && list != null) {
                    onQueryDataResultListener2.onComplete(list, 1, false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFirstUri(Cursor cursor) {
        return getRealPathAndroid_Q(cursor.getLong(cursor.getColumnIndex(TransferTable.COLUMN_ID)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFirstUrl(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("_data"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPageSelection(long j) {
        String durationCondition = getDurationCondition(0L, 0L);
        boolean z = !TextUtils.isEmpty(this.config.specifiedFormat);
        int i = this.config.chooseMode;
        String str = " AND mime_type!='image/gif' AND mime_type!='image/*'";
        String str2 = "";
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return null;
                }
                if (j == -1) {
                    if (z) {
                        return "(media_type=? AND mime_type='" + this.config.specifiedFormat + "' AND " + durationCondition + ") AND _size>0";
                    }
                    return "(media_type=? AND " + durationCondition + ") AND _size>0";
                } else if (z) {
                    return "(media_type=? AND mime_type='" + this.config.specifiedFormat + "' AND " + durationCondition + ") AND bucket_id=? AND _size>0";
                } else {
                    return "(media_type=? AND " + durationCondition + ") AND bucket_id=? AND _size>0";
                }
            } else if (j == -1) {
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("(media_type=?");
                    if (!this.config.isGif) {
                        str2 = " AND mime_type!='image/gif' AND mime_type!='image/*' AND mime_type='" + this.config.specifiedFormat + "'";
                    }
                    sb.append(str2);
                    sb.append(") AND ");
                    sb.append("_size");
                    sb.append(">0");
                    return sb.toString();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("(media_type=?");
                if (this.config.isGif) {
                    str = str2;
                }
                sb2.append(str);
                sb2.append(") AND ");
                sb2.append("_size");
                sb2.append(">0");
                return sb2.toString();
            } else if (z) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("(media_type=?");
                if (!this.config.isGif) {
                    str2 = " AND mime_type!='image/gif' AND mime_type!='image/*' AND mime_type='" + this.config.specifiedFormat + "'";
                }
                sb3.append(str2);
                sb3.append(") AND ");
                sb3.append("bucket_id");
                sb3.append("=? AND ");
                sb3.append("_size");
                sb3.append(">0");
                return sb3.toString();
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("(media_type=?");
                if (this.config.isGif) {
                    str = str2;
                }
                sb4.append(str);
                sb4.append(") AND ");
                sb4.append("bucket_id");
                sb4.append("=? AND ");
                sb4.append("_size");
                sb4.append(">0");
                return sb4.toString();
            }
        } else if (j == -1) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("(media_type=?");
            if (this.config.isGif) {
                str = str2;
            }
            sb5.append(str);
            sb5.append(" OR ");
            sb5.append("media_type");
            sb5.append("=? AND ");
            sb5.append(durationCondition);
            sb5.append(") AND ");
            sb5.append("_size");
            sb5.append(">0");
            return sb5.toString();
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append("(media_type=?");
            if (this.config.isGif) {
                str = str2;
            }
            sb6.append(str);
            sb6.append(" OR ");
            sb6.append("media_type");
            sb6.append("=? AND ");
            sb6.append(durationCondition);
            sb6.append(") AND ");
            sb6.append("bucket_id");
            sb6.append("=? AND ");
            sb6.append("_size");
            sb6.append(">0");
            return sb6.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] getPageSelectionArgs(long j) {
        int i = this.config.chooseMode;
        if (i == 0) {
            return j == -1 ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), ValueOf.toString(Long.valueOf(j))};
        }
        if (i == 1) {
            return getSelectionArgsForPageSingleMediaType(1, j);
        }
        if (i == 2) {
            return getSelectionArgsForPageSingleMediaType(3, j);
        }
        if (i != 3) {
            return null;
        }
        return getSelectionArgsForPageSingleMediaType(2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSelection() {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        int i = pictureSelectionConfig.chooseMode;
        if (i == 0) {
            return getSelectionArgsForAllMediaCondition(getDurationCondition(0L, 0L), this.config.isGif);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
                    return getSelectionArgsForSingleMediaCondition(getDurationCondition(0L, 500L));
                }
                if (SdkVersionUtils.checkedAndroid_Q()) {
                    return "media_type=? AND mime_type='" + this.config.specifiedFormat + "' AND _size>0";
                }
                return "(media_type=? AND mime_type='" + this.config.specifiedFormat + "') AND _size>0)" + GROUP_BY_BUCKET_Id;
            } else if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
                return getSelectionArgsForSingleMediaCondition(getDurationCondition(0L, 0L));
            } else {
                if (SdkVersionUtils.checkedAndroid_Q()) {
                    return "media_type=? AND mime_type='" + this.config.specifiedFormat + "' AND _size>0";
                }
                return "(media_type=? AND mime_type='" + this.config.specifiedFormat + "') AND _size>0)" + GROUP_BY_BUCKET_Id;
            }
        } else if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
            return SdkVersionUtils.checkedAndroid_Q() ? this.config.isGif ? SELECTION_29 : SELECTION_NOT_GIF_29 : this.config.isGif ? SELECTION : SELECTION_NOT_GIF;
        } else {
            if (SdkVersionUtils.checkedAndroid_Q()) {
                return "media_type=? AND mime_type='" + this.config.specifiedFormat + "' AND _size>0";
            }
            return "(media_type=? AND mime_type='" + this.config.specifiedFormat + "') AND _size>0)" + GROUP_BY_BUCKET_Id;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] getSelectionArgs() {
        int i = this.config.chooseMode;
        if (i == 0) {
            return SELECTION_ALL_ARGS;
        }
        if (i == 1) {
            return getSelectionArgsForSingleMediaType(1);
        }
        if (i == 2) {
            return getSelectionArgsForSingleMediaType(3);
        }
        if (i != 3) {
            return null;
        }
        return getSelectionArgsForSingleMediaType(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sortFolder(List<LocalMediaFolder> list) {
        Collections.sort(list, $$Lambda$LocalMediaPageLoader$emBWSexBuXWFQXco8EsphZe7J40.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$sortFolder$0(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.getData() == null || localMediaFolder2.getData() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.getImageNum(), localMediaFolder.getImageNum());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getRealPathAndroid_Q(long j) {
        return QUERY_URI.buildUpon().appendPath(ValueOf.toString(Long.valueOf(j))).build().toString();
    }

    private String getDurationCondition(long j, long j2) {
        int i = this.config.videoMaxSecond;
        long j3 = i == 0 ? Long.MAX_VALUE : i;
        if (j != 0) {
            j3 = Math.min(j3, j);
        }
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(Math.max(j2, this.config.videoMinSecond));
        objArr[1] = Math.max(j2, (long) this.config.videoMinSecond) == 0 ? "" : "=";
        objArr[2] = Long.valueOf(j3);
        return String.format(locale, "%d <%s duration and duration <= %d", objArr);
    }

    public static LocalMediaPageLoader getInstance(Context context, PictureSelectionConfig pictureSelectionConfig) {
        if (instance == null) {
            synchronized (LocalMediaPageLoader.class) {
                if (instance == null) {
                    instance = new LocalMediaPageLoader(context.getApplicationContext(), pictureSelectionConfig);
                }
            }
        }
        return instance;
    }

    public static void setInstanceNull() {
        instance = null;
    }

    private int getVideoIntData(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }
}
