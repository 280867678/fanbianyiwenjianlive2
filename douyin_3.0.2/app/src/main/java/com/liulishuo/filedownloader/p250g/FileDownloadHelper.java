package com.liulishuo.filedownloader.p250g;

import android.annotation.SuppressLint;
import android.content.Context;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.exception.PathConflictException;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p249f.FileDownloadOutputStream;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.g.d */
/* loaded from: classes2.dex */
public class FileDownloadHelper {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static Context f25239a;

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4426a {
        /* renamed from: a */
        int mo11345a(int i, String str, String str2, long j);
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4427b {
        /* renamed from: a */
        FileDownloadConnection mo6369a(String str) throws IOException;
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4428c {
        /* renamed from: a */
        FileDownloadDatabase mo11344a();
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4429d {
        /* renamed from: a */
        int mo11090a(int i, String str, String str2, boolean z);

        /* renamed from: a */
        int mo11089a(String str, String str2, boolean z);
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$e */
    /* loaded from: classes2.dex */
    public interface AbstractC4430e {
        /* renamed from: a */
        FileDownloadOutputStream mo11342a(File file) throws IOException;

        /* renamed from: a */
        boolean mo11343a();
    }

    /* renamed from: a */
    public static void m11346a(Context context) {
        f25239a = context;
    }

    /* renamed from: a */
    public static Context m11350a() {
        return f25239a;
    }

    /* renamed from: a */
    public static boolean m11347a(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                MessageSnapshotFlow.m11209a().m11208a(MessageSnapshotTaker.m11201a(i, file, z2));
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m11348a(int i, FileDownloadModel fileDownloadModel, IThreadPoolMonitor adVar, boolean z) {
        if (!adVar.mo11045a(fileDownloadModel)) {
            return false;
        }
        MessageSnapshotFlow.m11209a().m11208a(MessageSnapshotTaker.m11203a(i, fileDownloadModel.m11170g(), fileDownloadModel.m11169h(), z));
        return true;
    }

    /* renamed from: a */
    public static boolean m11349a(int i, long j, String str, String str2, IThreadPoolMonitor adVar) {
        int a;
        if (str2 == null || str == null || (a = adVar.mo11044a(str, i)) == 0) {
            return false;
        }
        MessageSnapshotFlow.m11209a().m11208a(MessageSnapshotTaker.m11202a(i, j, new PathConflictException(a, str, str2)));
        return true;
    }
}
