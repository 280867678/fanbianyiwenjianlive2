package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class DBFileTraversalUtil {

    /* renamed from: a */
    private static ExecutorService f27591a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static FileLockUtil f27592b = new FileLockUtil();

    /* renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6947a {
        /* renamed from: a */
        void mo3593a();
    }

    public static void traverseDBFiles(String str, final FileLockCallback fileLockCallback, final AbstractC6947a abstractC6947a) {
        final File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return;
        }
        f27591a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    for (File file2 : file.listFiles()) {
                        if (file2.getName().endsWith(AbstractC6951a.f27614d)) {
                            DBFileTraversalUtil.f27592b.doFileOperateion(file2, fileLockCallback);
                            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                        }
                    }
                    AbstractC6947a abstractC6947a2 = abstractC6947a;
                    if (abstractC6947a2 != null) {
                        abstractC6947a2.mo3593a();
                    }
                } catch (Throwable unused) {
                }
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
            }
        });
    }
}
