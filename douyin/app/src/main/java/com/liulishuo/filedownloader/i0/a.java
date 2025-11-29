package com.liulishuo.filedownloader.i0;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* compiled from: FileDownloadDatabase.java */
/* loaded from: classes2.dex */
public interface a {

    /* compiled from: FileDownloadDatabase.java */
    /* renamed from: com.liulishuo.filedownloader.i0.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0260a extends Iterable<FileDownloadModel> {
        void T();

        void a(int i, FileDownloadModel fileDownloadModel);

        void a(FileDownloadModel fileDownloadModel);

        void b(FileDownloadModel fileDownloadModel);
    }

    AbstractC0260a a();

    void a(int i);

    void a(int i, int i2);

    void a(int i, int i2, long j);

    void a(int i, long j);

    void a(int i, long j, String str, String str2);

    void a(int i, String str, long j, long j2, int i2);

    void a(int i, Throwable th);

    void a(int i, Throwable th, long j);

    void a(FileDownloadModel fileDownloadModel);

    void a(com.liulishuo.filedownloader.model.a aVar);

    void b(int i);

    void b(int i, long j);

    void b(FileDownloadModel fileDownloadModel);

    void c(int i);

    void c(int i, long j);

    void clear();

    List<com.liulishuo.filedownloader.model.a> d(int i);

    FileDownloadModel e(int i);

    boolean remove(int i);
}
