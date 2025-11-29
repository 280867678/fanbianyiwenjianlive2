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
    private static ExecutorService f3860a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static FileLockUtil f3861b = new FileLockUtil();

    /* renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    /* loaded from: classes.dex */
    public interface AbstractC0648a {
        /* renamed from: a */
        void mo11027a();
    }

    public static void traverseDBFiles(String str, final FileLockCallback fileLockCallback, final AbstractC0648a aVar) {
        final File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            f3860a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles;
                    try {
                        for (File file2 : file.listFiles()) {
                            if (file2.getName().endsWith(DBConstant.f3883d)) {
                                DBFileTraversalUtil.f3861b.doFileOperateion(file2, fileLockCallback);
                                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                            }
                        }
                        AbstractC0648a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.mo11027a();
                        }
                    } catch (Throwable unused) {
                    }
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
                }
            });
        }
    }
}
