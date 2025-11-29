package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.services.FDServiceSharedHandler;

/* renamed from: com.liulishuo.filedownloader.s */
/* loaded from: classes2.dex */
public class FileDownloadServiceProxy implements IFileDownloadServiceProxy {

    /* renamed from: a */
    private final IFileDownloadServiceProxy f27608a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadServiceProxy.java */
    /* renamed from: com.liulishuo.filedownloader.s$a */
    /* loaded from: classes2.dex */
    public static final class C4848a {

        /* renamed from: a */
        private static final FileDownloadServiceProxy f27609a = new FileDownloadServiceProxy();

        private C4848a() {
        }
    }

    /* renamed from: a */
    public static FileDownloadServiceProxy m13501a() {
        return C4848a.f27609a;
    }

    /* renamed from: b */
    public static FDServiceSharedHandler.AbstractC4850a m13500b() {
        if (m13501a().f27608a instanceof FileDownloadServiceSharedTransmit) {
            return (FDServiceSharedHandler.AbstractC4850a) m13501a().f27608a;
        }
        return null;
    }

    private FileDownloadServiceProxy() {
        this.f27608a = FileDownloadProperties.m13734a().f27439d ? new FileDownloadServiceSharedTransmit() : new FileDownloadServiceUIGuard();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13314a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        return this.f27608a.mo13314a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13319a(int i) {
        return this.f27608a.mo13319a(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13315a(String str, String str2) {
        return this.f27608a.mo13315a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public long mo13312b(int i) {
        return this.f27608a.mo13312b(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public long mo13309c(int i) {
        return this.f27608a.mo13309c(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public byte mo13307d(int i) {
        return this.f27608a.mo13307d(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public void mo13310c() {
        this.f27608a.mo13310c();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public boolean mo13308d() {
        return this.f27608a.mo13308d();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo13306e() {
        return this.f27608a.mo13306e();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13317a(Context context) {
        this.f27608a.mo13317a(context);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13316a(Context context, Runnable runnable) {
        this.f27608a.mo13316a(context, runnable);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public void mo13311b(Context context) {
        this.f27608a.mo13311b(context);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13318a(int i, Notification notification) {
        this.f27608a.mo13318a(i, notification);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13313a(boolean z) {
        this.f27608a.mo13313a(z);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo13305e(int i) {
        return this.f27608a.mo13305e(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public boolean mo13303f(int i) {
        return this.f27608a.mo13303f(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public void mo13304f() {
        this.f27608a.mo13304f();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: g */
    public boolean mo13302g() {
        return this.f27608a.mo13302g();
    }
}
