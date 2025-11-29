package com.liulishuo.filedownloader.p245b;

import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.b.a */
/* loaded from: classes2.dex */
public interface FileDownloadDatabase {

    /* compiled from: FileDownloadDatabase.java */
    /* renamed from: com.liulishuo.filedownloader.b.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4389a extends Iterable<FileDownloadModel> {
        /* renamed from: a */
        void mo11675a();

        /* renamed from: a */
        void mo11674a(int i, FileDownloadModel fileDownloadModel);

        /* renamed from: a */
        void mo11673a(FileDownloadModel fileDownloadModel);

        /* renamed from: b */
        void mo11672b(FileDownloadModel fileDownloadModel);
    }

    /* renamed from: a */
    void mo11701a();

    /* renamed from: a */
    void mo11700a(int i);

    /* renamed from: a */
    void mo11699a(int i, int i2);

    /* renamed from: a */
    void mo11698a(int i, int i2, long j);

    /* renamed from: a */
    void mo11697a(int i, long j);

    /* renamed from: a */
    void mo11696a(int i, long j, String str, String str2);

    /* renamed from: a */
    void mo11694a(int i, String str, long j, long j2, int i2);

    /* renamed from: a */
    void mo11693a(int i, Throwable th);

    /* renamed from: a */
    void mo11692a(int i, Throwable th, long j);

    /* renamed from: a */
    void mo11688a(FileDownloadModel fileDownloadModel);

    /* renamed from: a */
    void mo11687a(ConnectionModel aVar);

    /* renamed from: b */
    AbstractC4389a mo11686b();

    /* renamed from: b */
    FileDownloadModel mo11685b(int i);

    /* renamed from: b */
    void mo11684b(int i, long j);

    /* renamed from: b */
    void mo11682b(FileDownloadModel fileDownloadModel);

    /* renamed from: c */
    List<ConnectionModel> mo11680c(int i);

    /* renamed from: c */
    void mo11679c(int i, long j);

    /* renamed from: d */
    void mo11678d(int i);

    /* renamed from: e */
    boolean mo11677e(int i);

    /* renamed from: f */
    void mo11676f(int i);
}
