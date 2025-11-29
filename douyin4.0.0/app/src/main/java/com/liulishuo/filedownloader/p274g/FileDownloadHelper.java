package com.liulishuo.filedownloader.p274g;

import android.annotation.SuppressLint;
import android.content.Context;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.exception.PathConflictException;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p273f.FileDownloadOutputStream;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.g.d */
/* loaded from: classes2.dex */
public class FileDownloadHelper {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static Context f27423a;

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4815a {
        /* renamed from: a */
        int mo13747a(int i, String str, String str2, long j);
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4816b {
        /* renamed from: a */
        FileDownloadConnection mo6406a(String str) throws IOException;
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4817c {
        /* renamed from: a */
        FileDownloadDatabase mo13746a();
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4818d {
        /* renamed from: a */
        int mo13492a(int i, String str, String str2, boolean z);

        /* renamed from: a */
        int mo13491a(String str, String str2, boolean z);
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.g.d$e */
    /* loaded from: classes2.dex */
    public interface AbstractC4819e {
        /* renamed from: a */
        FileDownloadOutputStream mo13744a(File file) throws IOException;

        /* renamed from: a */
        boolean mo13745a();
    }

    /* renamed from: a */
    public static void m13748a(Context context) {
        f27423a = context;
    }

    /* renamed from: a */
    public static Context m13752a() {
        return f27423a;
    }

    /* renamed from: a */
    public static boolean m13749a(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                MessageSnapshotFlow.m13611a().m13610a(MessageSnapshotTaker.m13603a(i, file, z2));
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m13750a(int i, FileDownloadModel fileDownloadModel, IThreadPoolMonitor adVar, boolean z) {
        if (!adVar.mo13447a(fileDownloadModel)) {
            return false;
        }
        MessageSnapshotFlow.m13611a().m13610a(MessageSnapshotTaker.m13605a(i, fileDownloadModel.m13572g(), fileDownloadModel.m13571h(), z));
        return true;
    }

    /* renamed from: a */
    public static boolean m13751a(int i, long j, String str, String str2, IThreadPoolMonitor adVar) {
        int a;
        if (str2 == null || str == null || (a = adVar.mo13446a(str, i)) == 0) {
            return false;
        }
        MessageSnapshotFlow.m13611a().m13610a(MessageSnapshotTaker.m13604a(i, j, new PathConflictException(a, str, str2)));
        return true;
    }
}
