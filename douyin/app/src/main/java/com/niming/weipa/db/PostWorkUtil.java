package com.niming.weipa.db;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.b;
import androidx.work.d;
import androidx.work.k;
import androidx.work.q;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.g1;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.work.SumitDataWork;
import com.niming.weipa.work.UploadCoverWork;
import com.niming.weipa.work.UploadVideoWork;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class PostWorkUtil {
    private static final String UniqueWork_Name = "upload_work";
    public static final String WORK_PARAMS_KEY = "post_work_id";
    public static final String WORK_PARAMS_RESULT_KEY = "work_params_result_key";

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
        b a2 = new b.a().a(NetworkType.CONNECTED).a();
        d.a aVar = new d.a();
        d a3 = aVar.a(WORK_PARAMS_KEY, j5 + "").a();
        q.a(g1.a()).a(UniqueWork_Name, ExistingWorkPolicy.APPEND, new k.a(UploadVideoWork.class).a(a2).a(a3).a()).a(new k.a(UploadCoverWork.class).a(a2).a()).a(new k.a(SumitDataWork.class).a(a2).a()).a();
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

    public static void cancelUniqueWorkBuyPostWorkId(long j) {
        q e = q.e();
        boolean isCancelled = e.b(j + "").a().isCancelled();
        LogUtils.b("beginUniqueWork postWork.getId() = " + j + "  cancelled = " + isCancelled);
    }

    public static void delete(long j) {
        AppDataBase.getInstance().postWorkDao().delete(j);
    }

    public static void deleteByWorkId(String str) {
        AppDataBase.getInstance().postWorkDao().deleteByWorkId(str);
    }

    public static void deleteNetVideoInfo(VideoInfo videoInfo) {
        String id = videoInfo.getId();
        PostWork byWorkId = getByWorkId(id);
        if (byWorkId != null) {
            boolean d2 = a0.d(new File(byWorkId.getLocalVideo()).getParent());
            Log.d("postwork", "===本地数据删除是否成功:" + d2);
        }
        deleteByWorkId(id);
        Log.d("postwork", "===本地数据库任务删除是否成功");
    }

    public static void deleteWork(PostWork postWork) {
        boolean d2 = a0.d(new File(postWork.getLocalVideo()).getParent());
        Log.d("postwork", "===本地数据删除是否成功:" + d2);
        delete(postWork.getId());
        Log.d("postwork", "===本地数据库任务删除是否成功");
    }

    public static LiveData<List<PostWork>> getAllByLiveData() {
        return AppDataBase.getInstance().postWorkDao().getAllByLiveData();
    }

    public static PostWork getById(String str) {
        return AppDataBase.getInstance().postWorkDao().get(str);
    }

    public static PostWork getByWorkId(String str) {
        return AppDataBase.getInstance().postWorkDao().getByWorkId(str);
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
        b a2 = new b.a().a(NetworkType.CONNECTED).a();
        d.a aVar = new d.a();
        d a3 = aVar.a(WORK_PARAMS_KEY, id + "").a();
        LogUtils.b("beginUniqueWork postWork.getId() = " + postWork.getId());
        q.a(g1.a()).a(UniqueWork_Name, ExistingWorkPolicy.APPEND_OR_REPLACE, new k.a(UploadVideoWork.class).a(a2).a(a3).a()).a(new k.a(UploadCoverWork.class).a(a2).a()).a(new k.a(SumitDataWork.class).a(a2).a()).a();
    }

    public static void removeALL() {
        AppDataBase.getInstance().postWorkDao().deleteAll();
    }

    private static long save(PostWork postWork) {
        return AppDataBase.getInstance().postWorkDao().save(postWork);
    }

    public static void update(PostWork postWork) {
        AppDataBase.getInstance().postWorkDao().update(postWork);
    }
}
