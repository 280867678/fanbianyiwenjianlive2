package p477jc.photopicker.util;

import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import co.tinode.tinodesdk.C1908R;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;
import p477jc.photopicker.model.BGAPhotoFolderModel;
import p477jc.photopicker.util.BGAAsyncTask;

/* renamed from: jc.photopicker.util.BGALoadPhotoTask */
/* loaded from: classes.dex */
public class BGALoadPhotoTask extends BGAAsyncTask<Void, ArrayList<BGAPhotoFolderModel>> {
    private Context mContext;
    private boolean mTakePhotoEnabled;

    public BGALoadPhotoTask(BGAAsyncTask.Callback<ArrayList<BGAPhotoFolderModel>> callback, Context context, boolean z) {
        super(callback);
        this.mContext = context.getApplicationContext();
        this.mTakePhotoEnabled = z;
    }

    private static boolean isNotImageFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(str);
        return !file.exists() || file.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ArrayList<BGAPhotoFolderModel> doInBackground(Void... voidArr) {
        Throwable th;
        Cursor cursor;
        Exception e;
        BGAPhotoFolderModel bGAPhotoFolderModel;
        int lastIndexOf;
        ArrayList<BGAPhotoFolderModel> arrayList = new ArrayList<>();
        BGAPhotoFolderModel bGAPhotoFolderModel2 = new BGAPhotoFolderModel(this.mTakePhotoEnabled);
        bGAPhotoFolderModel2.name = this.mContext.getString(C1908R.string.jccore_bga_pp_all_image);
        arrayList.add(bGAPhotoFolderModel2);
        HashMap hashMap = new HashMap();
        Cursor cursor2 = null;
        try {
            try {
                cursor = this.mContext.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_data"}, "mime_type=? or mime_type=? or mime_type=?", new String[]{DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG, DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG, "image/jpg"}, "date_added DESC");
                if (cursor != null) {
                    try {
                        if (cursor.getCount() > 0) {
                            boolean z = true;
                            while (cursor.moveToNext()) {
                                String string = cursor.getString(cursor.getColumnIndex("_data"));
                                if (!isNotImageFile(string)) {
                                    if (z) {
                                        bGAPhotoFolderModel2.coverPath = string;
                                        z = false;
                                    }
                                    bGAPhotoFolderModel2.addLastPhoto(string);
                                    File parentFile = new File(string).getParentFile();
                                    String absolutePath = parentFile != null ? parentFile.getAbsolutePath() : null;
                                    if (TextUtils.isEmpty(absolutePath) && (lastIndexOf = string.lastIndexOf(File.separator)) != -1) {
                                        absolutePath = string.substring(0, lastIndexOf);
                                    }
                                    if (!TextUtils.isEmpty(absolutePath)) {
                                        if (hashMap.containsKey(absolutePath)) {
                                            bGAPhotoFolderModel = (BGAPhotoFolderModel) hashMap.get(absolutePath);
                                        } else {
                                            String substring = absolutePath.substring(absolutePath.lastIndexOf(File.separator) + 1);
                                            if (TextUtils.isEmpty(substring)) {
                                                substring = "/";
                                            }
                                            BGAPhotoFolderModel bGAPhotoFolderModel3 = new BGAPhotoFolderModel(substring, string);
                                            hashMap.put(absolutePath, bGAPhotoFolderModel3);
                                            bGAPhotoFolderModel = bGAPhotoFolderModel3;
                                        }
                                        bGAPhotoFolderModel.addLastPhoto(string);
                                    }
                                }
                            }
                            arrayList.addAll(hashMap.values());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        e.printStackTrace();
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = cursor2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return arrayList;
    }

    public BGALoadPhotoTask perform() {
        if (Build.VERSION.SDK_INT >= 11) {
            executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } else {
            execute(new Void[0]);
        }
        return this;
    }
}
