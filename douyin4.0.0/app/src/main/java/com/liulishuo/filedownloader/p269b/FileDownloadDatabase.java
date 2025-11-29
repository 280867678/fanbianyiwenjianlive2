package com.liulishuo.filedownloader.p269b;

import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.b.a */
/* loaded from: classes2.dex */
public interface FileDownloadDatabase {

    /* compiled from: FileDownloadDatabase.java */
    /* renamed from: com.liulishuo.filedownloader.b.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4778a extends Iterable<FileDownloadModel> {
        /* renamed from: a */
        void mo14077a();

        /* renamed from: a */
        void mo14076a(int i, FileDownloadModel fileDownloadModel);

        /* renamed from: a */
        void mo14075a(FileDownloadModel fileDownloadModel);

        /* renamed from: b */
        void mo14074b(FileDownloadModel fileDownloadModel);
    }

    /* renamed from: a */
    void mo14103a();

    /* renamed from: a */
    void mo14102a(int i);

    /* renamed from: a */
    void mo14101a(int i, int i2);

    /* renamed from: a */
    void mo14100a(int i, int i2, long j);

    /* renamed from: a */
    void mo14099a(int i, long j);

    /* renamed from: a */
    void mo14098a(int i, long j, String str, String str2);

    /* renamed from: a */
    void mo14096a(int i, String str, long j, long j2, int i2);

    /* renamed from: a */
    void mo14095a(int i, Throwable th);

    /* renamed from: a */
    void mo14094a(int i, Throwable th, long j);

    /* renamed from: a */
    void mo14090a(FileDownloadModel fileDownloadModel);

    /* renamed from: a */
    void mo14089a(ConnectionModel aVar);

    /* renamed from: b */
    AbstractC4778a mo14088b();

    /* renamed from: b */
    FileDownloadModel mo14087b(int i);

    /* renamed from: b */
    void mo14086b(int i, long j);

    /* renamed from: b */
    void mo14084b(FileDownloadModel fileDownloadModel);

    /* renamed from: c */
    List<ConnectionModel> mo14082c(int i);

    /* renamed from: c */
    void mo14081c(int i, long j);

    /* renamed from: d */
    void mo14080d(int i);

    /* renamed from: e */
    boolean mo14079e(int i);

    /* renamed from: f */
    void mo14078f(int i);
}
