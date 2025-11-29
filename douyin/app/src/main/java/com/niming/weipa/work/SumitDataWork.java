package com.niming.weipa.work;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.d;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.e.c;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.PostWorkEvent;
import java.util.List;
import java.util.UUID;
import okhttp3.d0;

/* loaded from: classes2.dex */
public class SumitDataWork extends Worker {
    public SumitDataWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a s() {
        d0 a2;
        String g = d().g(PostWorkUtil.WORK_PARAMS_KEY);
        UUID c2 = c();
        Log.d("postwork", "===SumitDataWork:" + c2 + "postWorkId：" + g);
        StringBuilder sb = new StringBuilder();
        sb.append(g);
        sb.append("");
        PostWork byId = PostWorkUtil.getById(sb.toString());
        Log.d("postwork", "===SumitDataWork:" + g.a(byId));
        if (byId == null) {
            return ListenableWorker.a.a();
        }
        if (TextUtils.isEmpty(byId.getRemoteCover()) || TextUtils.isEmpty(byId.getRemoteVideoName()) || TextUtils.isEmpty(byId.getRemoteVideoPath())) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===提交视频失败了");
            return ListenableWorker.a.c();
        }
        try {
            String content = byId.getContent();
            String topic_id = byId.getTopic_id();
            String remoteCover = byId.getRemoteCover();
            long duration = byId.getDuration();
            byId.getRemoteVideoName();
            String remoteVideoPath = byId.getRemoteVideoPath();
            String type = byId.getType();
            int coins = byId.getCoins();
            StringBuilder sb2 = new StringBuilder();
            if (type != null) {
                List a3 = g.a(type, LabelTagInfoModel.class);
                for (int i = 0; i < a3.size(); i++) {
                    if (i == a3.size() - 1) {
                        sb2.append(((LabelTagInfoModel) a3.get(i)).getId());
                    } else {
                        sb2.append(((LabelTagInfoModel) a3.get(i)).getId());
                        sb2.append(",");
                    }
                }
            }
            c b2 = c.b();
            a2 = b2.a(topic_id, coins, content, remoteCover, duration + "", sb2.toString(), remoteVideoPath);
        } catch (Exception e) {
            byId.setStatus(3);
            PostWorkUtil.update(byId);
            Log.d("postwork", "===提交视频失败了" + e.getLocalizedMessage());
        }
        if (a2 == null) {
            throw new Exception("");
        } else if (a2.Y()) {
            Result result = (Result) g.b(a2.Q().W(), Result.class);
            if (!k0.c(result)) {
                throw new Exception("");
            } else if (result.isOk()) {
                byId.setStatus(2);
                byId.setWorkId(result.getResult());
                PostWorkUtil.update(byId);
                Log.d("postwork", "===提交视频成功");
                d.b(new PostWorkEvent(3));
                return ListenableWorker.a.c();
            } else {
                throw new Exception("");
            }
        } else {
            throw new Exception("");
        }
    }
}
