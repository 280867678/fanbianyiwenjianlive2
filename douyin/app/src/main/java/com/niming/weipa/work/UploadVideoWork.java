package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.b;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.e.c;
import com.niming.weipa.model.PostWork;
import java.io.File;
import java.util.UUID;
import okhttp3.d0;

/* loaded from: classes2.dex */
public class UploadVideoWork extends Worker {

    /* loaded from: classes2.dex */
    class a implements b.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostWork f9397a;

        a(PostWork postWork) {
            this.f9397a = postWork;
        }

        @Override // com.lzy.okgo.request.base.b.c
        public void uploadProgress(Progress progress) {
            this.f9397a.setStatus(1);
            this.f9397a.setProgress((int) ((progress.currentSize / (this.f9397a.getCoverSize() + this.f9397a.getVideoSize())) * 100.0d));
            this.f9397a.setVideoProgress((int) (progress.fraction * 100.0f));
            PostWorkUtil.update(this.f9397a);
            LogUtils.b("postwork", "===" + g.a(progress));
            Log.d("postwork", "===" + g.a(progress));
        }
    }

    public UploadVideoWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a s() {
        d0 a2;
        String g = d().g(PostWorkUtil.WORK_PARAMS_KEY);
        UUID c2 = c();
        Log.d("postwork", "===UploadVideoWork:" + c2 + "postWorkId：" + g);
        StringBuilder sb = new StringBuilder();
        sb.append(g);
        sb.append("");
        PostWork byId = PostWorkUtil.getById(sb.toString());
        if (byId == null) {
            return ListenableWorker.a.a();
        }
        if (byId.getVideoProgress() >= 100 && !TextUtils.isEmpty(byId.getRemoteVideoName()) && !TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            return ListenableWorker.a.b(new d.a().a(PostWorkUtil.WORK_PARAMS_KEY, g).a());
        }
        try {
            a2 = c.b().a(new File(byId.getLocalVideo()), "uv", new a(byId));
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===上传视频失败了" + e.getLocalizedMessage());
        }
        if (a2 == null) {
            throw new Exception("");
        } else if (a2.Y()) {
            Result result = (Result) g.b(a2.Q().W(), Result.class);
            if (k0.c(result)) {
                if (result.isOk()) {
                    byId.setStatus(1);
                    byId.setVideoProgress(100);
                    String resultStr = result.getResultStr("file_name");
                    String resultStr2 = result.getResultStr("file_path");
                    byId.setRemoteVideoName(resultStr);
                    byId.setRemoteVideoPath(resultStr2);
                    Log.d("postwork", "===file_name = " + resultStr + " file_path = " + resultStr2);
                    PostWorkUtil.update(byId);
                }
                Log.d("postwork", "===UploadVideoWork 修改视频进度:" + g.a(byId));
                return ListenableWorker.a.b(new d.a().a(PostWorkUtil.WORK_PARAMS_KEY, g).a());
            }
            throw new Exception("");
        } else {
            throw new Exception("");
        }
    }
}
