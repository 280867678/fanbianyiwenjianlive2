package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class DBFileTraversalUtil {

    /* renamed from: a */
    private static ExecutorService f24672a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static FileLockUtil f24673b = new FileLockUtil();

    /* renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    /* loaded from: classes.dex */
    public interface AbstractC6578a {
        /* renamed from: a */
        void mo23872a();
    }

    public static void traverseDBFiles(String str, final FileLockCallback fileLockCallback, final AbstractC6578a abstractC6578a) {
        final File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return;
        }
        f24672a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    for (File file2 : file.listFiles()) {
                        if (file2.getName().endsWith(AbstractC6582a.f24695d)) {
                            DBFileTraversalUtil.f24673b.doFileOperateion(file2, fileLockCallback);
                            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                        }
                    }
                    AbstractC6578a abstractC6578a2 = abstractC6578a;
                    if (abstractC6578a2 != null) {
                        abstractC6578a2.mo23872a();
                    }
                } catch (Throwable unused) {
                }
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
            }
        });
    }
}
