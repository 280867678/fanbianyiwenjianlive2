package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p273db.PostWorkUtil;
import java.io.File;
import java.util.UUID;
import okhttp3.C6415ad;

/* loaded from: classes2.dex */
public class UploadVideoWork extends Worker {
    public UploadVideoWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: r */
    public ListenableWorker.AbstractC1103a mo6118r() {
        C6415ad b;
        String f = m31019c().m30920f(PostWorkUtil.WORK_PARAMS_KEY);
        UUID b2 = m31020b();
        Log.d("postwork", "===UploadVideoWork:" + b2 + "postWorkId：" + f);
        StringBuilder sb = new StringBuilder();
        sb.append(f);
        sb.append("");
        final PostWork byId = PostWorkUtil.getById(sb.toString());
        if (byId.getVideoProgress() >= 100 && !TextUtils.isEmpty(byId.getRemoteVideoName()) && !TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            return ListenableWorker.AbstractC1103a.m31005a(new Data.C1116a().m30911a(PostWorkUtil.WORK_PARAMS_KEY, f).m30918a());
        }
        try {
            b = HttpHelper.m9008a().m8977b(new File(byId.getLocalVideo()), new ProgressRequestBody.AbstractC4639b() { // from class: com.niming.weipa.work.UploadVideoWork.1
                @Override // com.lzy.okgo.request.base.ProgressRequestBody.AbstractC4639b
                /* renamed from: a */
                public void mo6117a(Progress progress) {
                    byId.setStatus(1);
                    byId.setProgress((int) ((progress.currentSize / (byId.getCoverSize() + byId.getVideoSize())) * 100));
                    byId.setVideoProgress((int) (progress.fraction * 100.0f));
                    PostWorkUtil.update(byId);
                    Log.d("postwork", "===" + JSONUtil.m9780a(progress));
                }
            });
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===上传视频失败了" + e.getLocalizedMessage());
        }
        if (b == null) {
            throw new Exception("");
        } else if (b.m1850d()) {
            Result result = (Result) JSONUtil.m9779a(b.m1846h().m1810h(), Result.class);
            if (ObjectUtils.m27072b(result)) {
                if (result.isOk()) {
                    byId.setStatus(1);
                    byId.setVideoProgress(100);
                    String resultStr = result.getResultStr("file_name");
                    String resultStr2 = result.getResultStr("file_path");
                    byId.setRemoteVideoName(resultStr);
                    byId.setRemoteVideoPath(resultStr2);
                    PostWorkUtil.update(byId);
                }
                Log.d("postwork", "===UploadVideoWork 修改视频进度:" + JSONUtil.m9780a(byId));
                return ListenableWorker.AbstractC1103a.m31005a(new Data.C1116a().m30911a(PostWorkUtil.WORK_PARAMS_KEY, f).m30918a());
            }
            throw new Exception("");
        } else {
            throw new Exception("");
        }
    }
}
