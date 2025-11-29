package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.IDownloadSpeed;
import com.liulishuo.filedownloader.message.MessageSnapshot;

/* renamed from: com.liulishuo.filedownloader.ac */
/* loaded from: classes2.dex */
public interface ITaskHunter extends IDownloadSpeed.AbstractC4469a {

    /* compiled from: ITaskHunter.java */
    /* renamed from: com.liulishuo.filedownloader.ac$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4383a {
        /* renamed from: a */
        MessageSnapshot mo11453a(Throwable th);

        /* renamed from: a */
        boolean mo11454a(MessageSnapshot messageSnapshot);

        /* renamed from: b */
        boolean mo11452b(MessageSnapshot messageSnapshot);

        /* renamed from: c */
        boolean mo11450c(MessageSnapshot messageSnapshot);

        /* renamed from: d */
        IFileDownloadMessenger mo11449d();

        /* renamed from: d */
        boolean mo11448d(MessageSnapshot messageSnapshot);
    }

    /* compiled from: ITaskHunter.java */
    /* renamed from: com.liulishuo.filedownloader.ac$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4384b {
        /* renamed from: a */
        boolean mo11455a(FileDownloadListener lVar);

        /* renamed from: r */
        void mo11433r();
    }

    /* renamed from: e */
    void mo11447e();

    /* renamed from: f */
    boolean mo11445f();

    /* renamed from: g */
    byte mo11444g();

    /* renamed from: h */
    void mo11443h();

    /* renamed from: i */
    long mo11442i();

    /* renamed from: j */
    long mo11441j();

    /* renamed from: k */
    Throwable mo11440k();

    /* renamed from: l */
    int mo11439l();

    /* renamed from: m */
    boolean mo11438m();

    /* renamed from: n */
    boolean mo11437n();

    /* renamed from: o */
    String mo11436o();

    /* renamed from: p */
    boolean mo11435p();

    /* renamed from: q */
    void mo11434q();
}
