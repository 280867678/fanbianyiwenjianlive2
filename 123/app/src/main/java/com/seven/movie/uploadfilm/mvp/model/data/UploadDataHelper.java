package com.seven.movie.uploadfilm.mvp.model.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class UploadDataHelper {
    public static final String UPLOAD_KEY = "upload_key";

    public static void saveUploadData(List<UploadTask> list) {
        SessionManager.getDefault().putCommonCache(UPLOAD_KEY, new Gson().toJson(list));
    }

    public static void saveUploadData(UploadTask uploadTask) {
        List<UploadTask> uploadData = getUploadData();
        uploadData.add(uploadTask);
        SessionManager.getDefault().putCommonCache(UPLOAD_KEY, new Gson().toJson(uploadData));
    }

    public static void setUploadData(UploadTask uploadTask) {
        List<UploadTask> uploadData = getUploadData();
        if (uploadData == null || uploadData.size() <= 0) {
            uploadData.add(uploadTask);
        } else {
            uploadData.set(0, uploadTask);
        }
        SessionManager.getDefault().putCommonCache(UPLOAD_KEY, new Gson().toJson(uploadData));
    }

    public static void deleteAllData() {
        SessionManager.getDefault().putCommonCache(UPLOAD_KEY, "");
    }

    public static List<UploadTask> getUploadData() {
        List<UploadTask> list = (List) new Gson().fromJson(SessionManager.getDefault().getCommonCache(UPLOAD_KEY), new TypeToken<List<UploadTask>>() { // from class: com.seven.movie.uploadfilm.mvp.model.data.UploadDataHelper.1
        }.getType());
        return list == null ? new ArrayList() : list;
    }
}
