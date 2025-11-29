package com.luck.picture.lib.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.luck.picture.lib.C3201R;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.ValueOf;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@Deprecated
/* loaded from: classes7.dex */
public final class LocalMediaLoader {
    private static final int AUDIO_DURATION = 500;
    private static final long FILE_SIZE_UNIT = 1048576;
    private static final String NOT_GIF = "!='image/gif'";
    private static final String ORDER_BY = "_id DESC";
    private static final String SELECTION = "media_type=? AND _size>0";
    private static final String SELECTION_NOT_GIF = "media_type=? AND _size>0 AND mime_type!='image/gif'";
    private static final String SELECTION_SPECIFIED_FORMAT = "media_type=? AND _size>0 AND mime_type";
    private static final String TAG = "LocalMediaLoader";
    private PictureSelectionConfig config;
    private boolean isAndroidQ = SdkVersionUtils.checkedAndroid_Q();
    private Context mContext;
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] PROJECTION = {TransferTable.COLUMN_ID, "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", PictureConfig.EXTRA_BUCKET_ID};
    private static final String[] SELECTION_ALL_ARGS = {String.valueOf(1), String.valueOf(3)};

    private static String getSelectionArgsForSingleMediaCondition() {
        return SELECTION;
    }

    private static String getSelectionArgsForSingleMediaCondition(String str) {
        return "media_type=? AND _size>0 AND " + str;
    }

    private static String getSelectionArgsForAllMediaCondition(String str, boolean z) {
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

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    public LocalMediaLoader(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.mContext = context.getApplicationContext();
        this.config = pictureSelectionConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
        if (com.luck.picture.lib.config.PictureMimeType.isSuffixOfImage(r12) == false) goto L_0x0097;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<LocalMediaFolder> loadAllMedia() {
        boolean z;
        String str;
        Cursor query = this.mContext.getContentResolver().query(QUERY_URI, PROJECTION, getSelection(), getSelectionArgs(), ORDER_BY);
        if (query != null) {
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                    ArrayList arrayList2 = new ArrayList();
                    if (query.getCount() > 0) {
                        query.moveToFirst();
                        do {
                            long j = query.getLong(query.getColumnIndexOrThrow(PROJECTION[0]));
                            String string = query.getString(query.getColumnIndexOrThrow(PROJECTION[1]));
                            String realPathAndroid_Q = this.isAndroidQ ? getRealPathAndroid_Q(j) : string;
                            String string2 = query.getString(query.getColumnIndexOrThrow(PROJECTION[2]));
                            if (TextUtils.isEmpty(string2)) {
                                string2 = PictureMimeType.ofJPEG();
                            }
                            if (PictureMimeType.isHasImage(string2)) {
                                if (PictureMimeType.isContent(realPathAndroid_Q)) {
                                    string2 = PictureMimeType.getImageMimeType(string);
                                } else {
                                    string2 = PictureMimeType.getImageMimeType(realPathAndroid_Q);
                                }
                                if (!this.config.isGif) {
                                    if (PictureMimeType.isGif(string2)) {
                                        z = true;
                                    }
                                }
                            }
                            int i = query.getInt(query.getColumnIndexOrThrow(PROJECTION[3]));
                            int i2 = query.getInt(query.getColumnIndexOrThrow(PROJECTION[4]));
                            long j2 = query.getLong(query.getColumnIndexOrThrow(PROJECTION[5]));
                            long j3 = query.getLong(query.getColumnIndexOrThrow(PROJECTION[6]));
                            String string3 = query.getString(query.getColumnIndexOrThrow(PROJECTION[7]));
                            String string4 = query.getString(query.getColumnIndexOrThrow(PROJECTION[8]));
                            long j4 = query.getLong(query.getColumnIndexOrThrow(PROJECTION[9]));
                            if ((this.config.filterFileSize <= 0.0f || ((float) j3) <= this.config.filterFileSize * 1048576.0f) && (!PictureMimeType.isHasVideo(string2) || ((this.config.videoMinSecond <= 0 || j2 >= this.config.videoMinSecond) && ((this.config.videoMaxSecond <= 0 || j2 <= this.config.videoMaxSecond) && j2 != 0 && j3 > 0)))) {
                                z = true;
                                LocalMedia localMedia = new LocalMedia(j, realPathAndroid_Q, string, string4, string3, j2, this.config.chooseMode, string2, i, i2, j3, j4);
                                LocalMediaFolder imageFolder = getImageFolder(realPathAndroid_Q, string3, arrayList);
                                imageFolder.setBucketId(localMedia.getBucketId());
                                imageFolder.getData().add(localMedia);
                                imageFolder.setImageNum(imageFolder.getImageNum() + 1);
                                imageFolder.setBucketId(localMedia.getBucketId());
                                arrayList2.add(localMedia);
                                localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                            }
                            z = true;
                        } while (query.moveToNext());
                        if (arrayList2.size() > 0) {
                            sortFolder(arrayList);
                            arrayList.add(0, localMediaFolder);
                            localMediaFolder.setFirstImagePath(arrayList2.get(0).getPath());
                            if (this.config.chooseMode == PictureMimeType.ofAudio()) {
                                str = this.mContext.getString(C3201R.string.picture_all_audio);
                            } else {
                                str = this.mContext.getString(C3201R.string.picture_camera_roll);
                            }
                            localMediaFolder.setName(str);
                            localMediaFolder.setBucketId(-1L);
                            localMediaFolder.setOfAllType(this.config.chooseMode);
                            localMediaFolder.setCameraFolder(z);
                            localMediaFolder.setData(arrayList2);
                        }
                    }
                    if (query != null && !query.isClosed()) {
                        query.close();
                    }
                    return arrayList;
                } catch (Exception e) {
                    e.printStackTrace();
                    String str2 = TAG;
                    Log.i(str2, "loadAllMedia Data Error: " + e.getMessage());
                    if (query == null || query.isClosed()) {
                        return null;
                    }
                    query.close();
                    return null;
                }
            } catch (Throwable th) {
                if (query != null && !query.isClosed()) {
                    query.close();
                }
                throw th;
            }
        } else if (query == null || query.isClosed()) {
            return null;
        } else {
            query.close();
            return null;
        }
    }

    private String getSelection() {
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
                return "media_type=? AND _size>0 AND mime_type='" + this.config.specifiedFormat + "'";
            } else if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
                return getSelectionArgsForSingleMediaCondition();
            } else {
                return "media_type=? AND _size>0 AND mime_type='" + this.config.specifiedFormat + "'";
            }
        } else if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
            return this.config.isGif ? SELECTION : SELECTION_NOT_GIF;
        } else {
            return "media_type=? AND _size>0 AND mime_type='" + this.config.specifiedFormat + "'";
        }
    }

    private String[] getSelectionArgs() {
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

    private void sortFolder(List<LocalMediaFolder> list) {
        Collections.sort(list, $$Lambda$LocalMediaLoader$LafE7yF8qALfFSTGs7gTFKjrnc.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$sortFolder$0(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.getData() == null || localMediaFolder2.getData() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.getImageNum(), localMediaFolder.getImageNum());
    }

    private String getRealPathAndroid_Q(long j) {
        return QUERY_URI.buildUpon().appendPath(ValueOf.toString(Long.valueOf(j))).build().toString();
    }

    private LocalMediaFolder getImageFolder(String str, String str2, List<LocalMediaFolder> list) {
        if (!this.config.isFallbackVersion) {
            for (LocalMediaFolder localMediaFolder : list) {
                String name = localMediaFolder.getName();
                if (!TextUtils.isEmpty(name) && name.equals(str2)) {
                    return localMediaFolder;
                }
            }
            LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
            localMediaFolder2.setName(str2);
            localMediaFolder2.setFirstImagePath(str);
            list.add(localMediaFolder2);
            return localMediaFolder2;
        }
        File parentFile = new File(str).getParentFile();
        for (LocalMediaFolder localMediaFolder3 : list) {
            String name2 = localMediaFolder3.getName();
            if (!TextUtils.isEmpty(name2) && parentFile != null && name2.equals(parentFile.getName())) {
                return localMediaFolder3;
            }
        }
        LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
        localMediaFolder4.setName(parentFile != null ? parentFile.getName() : "");
        localMediaFolder4.setFirstImagePath(str);
        list.add(localMediaFolder4);
        return localMediaFolder4;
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
}
