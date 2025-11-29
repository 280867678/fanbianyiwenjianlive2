package com.niming.weipa.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.x;
import com.blankj.utilcode.util.z;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.e.c;
import com.niming.weipa.utils.a;
import java.io.File;
import okhttp3.d0;

/* loaded from: classes2.dex */
public class UploadLogWork extends Worker {
    public UploadLogWork(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a s() {
        try {
            String g = d().g("file_name");
            File file = new File(g);
            if (!file.exists()) {
                return ListenableWorker.a.a();
            }
            String e = z.e(g);
            LogUtils.b("logwork", "=====日志上传服务器开始:" + e);
            d0 a2 = c.b().a(x.g(e));
            LogUtils.b("logwork", "=====日志上传服务器返回数据:");
            if (a2 == null) {
                LogUtils.b("logwork", "=====日志上传失败3:" + g);
                return ListenableWorker.a.b();
            } else if (a2.Y()) {
                Result result = (Result) g.b(a2.Q().W(), Result.class);
                if (k0.c(result)) {
                    String result2 = result.getResult();
                    LogUtils.b("===decrypt resultResult:" + result2);
                    String f = x.f(result2);
                    LogUtils.b("===decrypt resultResult urlDecode:" + f);
                    String a3 = a.a(f);
                    LogUtils.b("===decrypt:" + a3);
                    result.setResult(a3);
                }
                if (k0.c(result)) {
                    if (result.isOk()) {
                        LogUtils.b("logwork", "=====日志上传成功:" + g);
                        boolean delete = file.delete();
                        LogUtils.b("logwork", "=====日志上传成功删除:" + delete);
                    }
                    return ListenableWorker.a.a();
                }
                LogUtils.b("logwork", "=====日志上传失败1:" + g);
                return ListenableWorker.a.b();
            } else {
                LogUtils.b("logwork", "=====日志上传失败2:" + g);
                return ListenableWorker.a.b();
            }
        } catch (Exception unused) {
            return ListenableWorker.a.b();
        }
    }
}
