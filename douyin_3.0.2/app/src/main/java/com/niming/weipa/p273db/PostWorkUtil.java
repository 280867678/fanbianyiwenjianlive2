package com.niming.weipa.p273db;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.request.base.Request;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.ReviewInfo;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.work.SumitDataWork;
import com.niming.weipa.work.UploadCoverWork;
import com.niming.weipa.work.UploadVideoWork;
import java.io.File;
import java.util.List;

/* renamed from: com.niming.weipa.db.PostWorkUtil */
/* loaded from: classes2.dex */
public class PostWorkUtil {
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

    public static void addWorkInDraft(long j, String str, String str2, String str3, String str4, long j2, long j3, long j4, String str5, int i) {
        PostWork postWork = new PostWork();
        postWork.setId(j);
        postWork.setTopic_id(str5);
        postWork.setContent(str);
        postWork.setLocalCover(str3);
        postWork.setLocalVideo(str2);
        postWork.setType(str4);
        postWork.setCoverProgress(0);
        postWork.setVideoProgress(0);
        postWork.setProgress(0);
        postWork.setVideoSize(j4);
        postWork.setCoverSize(j3);
        postWork.setStatus(-2);
        postWork.setDuration(j2);
        postWork.setCoins(i);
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
        Constraints a = new Constraints.C1114a().m30952a(NetworkType.CONNECTED).m30955a();
        Data.C1116a aVar = new Data.C1116a();
        Data a2 = aVar.m30911a(WORK_PARAMS_KEY, id + "").m30918a();
        WorkManager.m30518a().m30512a("upload_work", ExistingWorkPolicy.APPEND, new OneTimeWorkRequest.C1118a(UploadVideoWork.class).m30486a(a).m30485a(a2).m30477e()).m30524a(new OneTimeWorkRequest.C1118a(UploadCoverWork.class).m30486a(a).m30477e()).m30524a(new OneTimeWorkRequest.C1118a(SumitDataWork.class).m30486a(a).m30477e()).mo30520c();
    }

    public static void addWork(long j, String str, String str2, String str3, String str4, long j2, long j3, long j4, String str5, int i) {
        long j5;
        PostWork postWork = new PostWork();
        postWork.setId(j);
        postWork.setTopic_id(str5);
        postWork.setContent(str);
        postWork.setLocalCover(str3);
        postWork.setLocalVideo(str2);
        postWork.setType(str4);
        postWork.setCoverProgress(0);
        postWork.setVideoProgress(0);
        postWork.setProgress(0);
        postWork.setVideoSize(j4);
        postWork.setCoverSize(j3);
        postWork.setStatus(-1);
        postWork.setDuration(j2);
        postWork.setCoins(i);
        if (postWork.getId() > 0) {
            update(postWork);
            j5 = postWork.getId();
        } else {
            j5 = save(postWork);
            Log.d("postwork", "====save:" + j5);
        }
        Constraints a = new Constraints.C1114a().m30952a(NetworkType.CONNECTED).m30955a();
        Data.C1116a aVar = new Data.C1116a();
        Data a2 = aVar.m30911a(WORK_PARAMS_KEY, j5 + "").m30918a();
        WorkManager.m30518a().m30512a("upload_work", ExistingWorkPolicy.APPEND, new OneTimeWorkRequest.C1118a(UploadVideoWork.class).m30486a(a).m30485a(a2).m30477e()).m30524a(new OneTimeWorkRequest.C1118a(UploadCoverWork.class).m30486a(a).m30477e()).m30524a(new OneTimeWorkRequest.C1118a(SumitDataWork.class).m30486a(a).m30477e()).mo30520c();
    }

    public static void deleteWork(PostWork postWork) {
        boolean i = FileUtils.m25788i(new File(postWork.getLocalVideo()).getParent());
        Log.d("postwork", "===本地数据删除是否成功:" + i);
        delete(postWork.getId());
        Log.d("postwork", "===本地数据库任务删除是否成功");
    }

    public static void deleteNetVideoInfo(VideoInfo videoInfo) {
        String id = videoInfo.getId();
        PostWork byWorkId = getByWorkId(id);
        if (byWorkId != null) {
            boolean i = FileUtils.m25788i(new File(byWorkId.getLocalVideo()).getParent());
            Log.d("postwork", "===本地数据删除是否成功:" + i);
        }
        deleteByWorkId(id);
        Log.d("postwork", "===本地数据库任务删除是否成功");
    }

    public static void checkDayIsCanUpload(final ICheckUploadCountListener iCheckUploadCountListener) {
        HttpHelper.m9008a().m8882x(new AbsHttpCallback() { // from class: com.niming.weipa.db.PostWorkUtil.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onStart(Request<String, ? extends Request> request) {
                super.onStart(request);
                ICheckUploadCountListener.this.onStart();
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onFinish() {
                super.onFinish();
                ICheckUploadCountListener.this.onFinish();
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ICheckUploadCountListener.this.checkResult(((Boolean) JSONUtil.m9779a(result.getResult(), Boolean.class)).booleanValue());
                } else {
                    ICheckUploadCountListener.this.checkResult(false);
                }
            }
        });
    }

    public static void checkUserUploadPermission() {
        HttpHelper.m9008a().m8884w(new AbsHttpCallback() { // from class: com.niming.weipa.db.PostWorkUtil.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ReviewInfo reviewInfo = (ReviewInfo) JSONUtil.m9779a(result.getResult(), ReviewInfo.class);
                } else {
                    ToastUtils.m26597a(result.getMessage());
                }
            }
        });
    }
}
