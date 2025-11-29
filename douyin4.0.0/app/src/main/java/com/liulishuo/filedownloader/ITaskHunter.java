package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.IDownloadSpeed;
import com.liulishuo.filedownloader.message.MessageSnapshot;

/* renamed from: com.liulishuo.filedownloader.ac */
/* loaded from: classes2.dex */
public interface ITaskHunter extends IDownloadSpeed.AbstractC4858a {

    /* compiled from: ITaskHunter.java */
    /* renamed from: com.liulishuo.filedownloader.ac$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4772a {
        /* renamed from: a */
        MessageSnapshot mo13855a(Throwable th);

        /* renamed from: a */
        boolean mo13856a(MessageSnapshot messageSnapshot);

        /* renamed from: b */
        boolean mo13854b(MessageSnapshot messageSnapshot);

        /* renamed from: c */
        boolean mo13852c(MessageSnapshot messageSnapshot);

        /* renamed from: d */
        IFileDownloadMessenger mo13851d();

        /* renamed from: d */
        boolean mo13850d(MessageSnapshot messageSnapshot);
    }

    /* compiled from: ITaskHunter.java */
    /* renamed from: com.liulishuo.filedownloader.ac$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4773b {
        /* renamed from: a */
        boolean mo13857a(FileDownloadListener lVar);

        /* renamed from: r */
        void mo13835r();
    }

    /* renamed from: e */
    void mo13849e();

    /* renamed from: f */
    boolean mo13847f();

    /* renamed from: g */
    byte mo13846g();

    /* renamed from: h */
    void mo13845h();

    /* renamed from: i */
    long mo13844i();

    /* renamed from: j */
    long mo13843j();

    /* renamed from: k */
    Throwable mo13842k();

    /* renamed from: l */
    int mo13841l();

    /* renamed from: m */
    boolean mo13840m();

    /* renamed from: n */
    boolean mo13839n();

    /* renamed from: o */
    String mo13838o();

    /* renamed from: p */
    boolean mo13837p();

    /* renamed from: q */
    void mo13836q();
}
