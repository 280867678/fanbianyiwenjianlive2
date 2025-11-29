package com.niming.weipa.p297db;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.blankj.utilcode.util.C1973bg;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.work.SumitDataWork;
import com.niming.weipa.work.UploadCoverWork;
import com.niming.weipa.work.UploadVideoWork;
import java.io.File;
import java.util.List;

/* renamed from: com.niming.weipa.db.PostWorkUtil */
/* loaded from: classes2.dex */
public class PostWorkUtil {
    private static final String UniqueWork_Name = "upload_work";
    public static final String WORK_PARAMS_KEY = "post_work_id";
    public static final String WORK_PARAMS_RESULT_KEY = "work_params_result_key";

    public static void delete(long j) {
        AppDataBase.getInstance().postWorkDao().delete(j);
    }

    public static void deleteByWorkId(String str) {
        AppDataBase.getInstance().postWorkDao().deleteByWorkId(str);
    }

    public static void removeALL() {
        AppDataBase.getInstance().postWorkDao().deleteAll();
    }

    private static long save(PostWork postWork) {
        return AppDataBase.getInstance().postWorkDao().save(postWork);
    }

    public static PostWork getById(String str) {
        return AppDataBase.getInstance().postWorkDao().get(str);
    }

    public static PostWork getByWorkId(String str) {
        return AppDataBase.getInstance().postWorkDao().getByWorkId(str);
    }

    public static void update(PostWork postWork) {
        AppDataBase.getInstance().postWorkDao().update(postWork);
    }

    public static LiveData<List<PostWork>> getAllByLiveData() {
        return AppDataBase.getInstance().postWorkDao().getAllByLiveData();
    }

    public static void addWorkInDraft(int i, String str, long j, String str2, String str3, String str4, String str5, long j2, long j3, long j4) {
        PostWork postWork = new PostWork();
        postWork.setId(j);
        postWork.setTopic_id(str);
        postWork.setCoins(i);
        postWork.setContent(str2);
        postWork.setLocalCover(str4);
        postWork.setLocalVideo(str3);
        postWork.setType(str5);
        postWork.setCoverProgress(0);
        postWork.setVideoProgress(0);
        postWork.setProgress(0);
        postWork.setVideoSize(j4);
        postWork.setCoverSize(j3);
        postWork.setStatus(-2);
        postWork.setDuration(j2);
        if (postWork.getId() > 0) {
            update(postWork);
            return;
        }
        long save = save(postWork);
        Log.d("postwork", "====save:" + save);
    }

    public static void reStartWork(PostWork postWork) {
        postWork.setStatus(-1);
        postWork.setRemoteCover("");
        postWork.setRemoteVideoPath("");
        postWork.setRemoteVideoName("");
        postWork.setProgress(0);
        postWork.setVideoProgress(0);
        postWork.setCoverProgress(0);
        update(postWork);
        long id = postWork.getId();
        Constraints a = new Constraints.C1298a().m34924a(NetworkType.CONNECTED).m34927a();
        Data.C1300a aVar = new Data.C1300a();
        Data a2 = aVar.m34877a(WORK_PARAMS_KEY, id + "").m34885a();
        LogUtils.m31413b("beginUniqueWork postWork.getId() = " + postWork.getId());
        WorkManager.m34390a(C1973bg.m29992a()).m34383a(UniqueWork_Name, ExistingWorkPolicy.APPEND_OR_REPLACE, new OneTimeWorkRequest.C1412a(UploadVideoWork.class).m34344a(a).m34343a(a2).m34334e()).m34397a(new OneTimeWorkRequest.C1412a(UploadCoverWork.class).m34344a(a).m34334e()).m34397a(new OneTimeWorkRequest.C1412a(SumitDataWork.class).m34344a(a).m34334e()).mo34393c();
    }

    public static void cancelUniqueWorkBuyPostWorkId(long j) {
        WorkManager a = WorkManager.m34391a();
        boolean isCancelled = a.mo34377b(j + "").mo34405b().isCancelled();
        LogUtils.m31413b("beginUniqueWork postWork.getId() = " + j + "  cancelled = " + isCancelled);
    }

    public static void addWork(int i, String str, long j, String str2, String str3, String str4, String str5, long j2, long j3, long j4) {
        long j5;
        PostWork postWork = new PostWork();
        postWork.setId(j);
        postWork.setTopic_id(str);
        postWork.setCoins(i);
        postWork.setContent(str2);
        postWork.setLocalCover(str4);
        postWork.setLocalVideo(str3);
        postWork.setType(str5);
        postWork.setCoverProgress(0);
        postWork.setVideoProgress(0);
        postWork.setProgress(0);
        postWork.setVideoSize(j4);
        postWork.setCoverSize(j3);
        postWork.setStatus(-1);
        postWork.setDuration(j2);
        if (postWork.getId() > 0) {
            update(postWork);
            j5 = postWork.getId();
        } else {
            j5 = save(postWork);
            Log.d("postwork", "====save:" + j5);
        }
        Constraints a = new Constraints.C1298a().m34924a(NetworkType.CONNECTED).m34927a();
        Data.C1300a aVar = new Data.C1300a();
        Data a2 = aVar.m34877a(WORK_PARAMS_KEY, j5 + "").m34885a();
        WorkManager.m34390a(C1973bg.m29992a()).m34383a(UniqueWork_Name, ExistingWorkPolicy.APPEND, new OneTimeWorkRequest.C1412a(UploadVideoWork.class).m34344a(a).m34343a(a2).m34334e()).m34397a(new OneTimeWorkRequest.C1412a(UploadCoverWork.class).m34344a(a).m34334e()).m34397a(new OneTimeWorkRequest.C1412a(SumitDataWork.class).m34344a(a).m34334e()).mo34393c();
    }

    public static void deleteWork(PostWork postWork) {
        boolean h = FileUtils.m28808h(new File(postWork.getLocalVideo()).getParent());
        Log.d("postwork", "===本地数据删除是否成功:" + h);
        delete(postWork.getId());
        Log.d("postwork", "===本地数据库任务删除是否成功");
    }

    public static void deleteNetVideoInfo(VideoInfo videoInfo) {
        String id = videoInfo.getId();
        PostWork byWorkId = getByWorkId(id);
        if (byWorkId != null) {
            boolean h = FileUtils.m28808h(new File(byWorkId.getLocalVideo()).getParent());
            Log.d("postwork", "===本地数据删除是否成功:" + h);
        }
        deleteByWorkId(id);
        Log.d("postwork", "===本地数据库任务删除是否成功");
    }
}
