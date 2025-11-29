package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.services.FDServiceSharedHandler;

/* renamed from: com.liulishuo.filedownloader.s */
/* loaded from: classes2.dex */
public class FileDownloadServiceProxy implements IFileDownloadServiceProxy {

    /* renamed from: a */
    private final IFileDownloadServiceProxy f25424a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadServiceProxy.java */
    /* renamed from: com.liulishuo.filedownloader.s$a */
    /* loaded from: classes2.dex */
    public static final class C4459a {

        /* renamed from: a */
        private static final FileDownloadServiceProxy f25425a = new FileDownloadServiceProxy();

        private C4459a() {
        }
    }

    /* renamed from: a */
    public static FileDownloadServiceProxy m11099a() {
        return C4459a.f25425a;
    }

    /* renamed from: b */
    public static FDServiceSharedHandler.AbstractC4461a m11098b() {
        if (m11099a().f25424a instanceof FileDownloadServiceSharedTransmit) {
            return (FDServiceSharedHandler.AbstractC4461a) m11099a().f25424a;
        }
        return null;
    }

    private FileDownloadServiceProxy() {
        this.f25424a = FileDownloadProperties.m11332a().f25255d ? new FileDownloadServiceSharedTransmit() : new FileDownloadServiceUIGuard();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10912a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        return this.f25424a.mo10912a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10917a(int i) {
        return this.f25424a.mo10917a(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10913a(String str, String str2) {
        return this.f25424a.mo10913a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public long mo10910b(int i) {
        return this.f25424a.mo10910b(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public long mo10907c(int i) {
        return this.f25424a.mo10907c(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public byte mo10905d(int i) {
        return this.f25424a.mo10905d(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public void mo10908c() {
        this.f25424a.mo10908c();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public boolean mo10906d() {
        return this.f25424a.mo10906d();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo10904e() {
        return this.f25424a.mo10904e();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10915a(Context context) {
        this.f25424a.mo10915a(context);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10914a(Context context, Runnable runnable) {
        this.f25424a.mo10914a(context, runnable);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public void mo10909b(Context context) {
        this.f25424a.mo10909b(context);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10916a(int i, Notification notification) {
        this.f25424a.mo10916a(i, notification);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10911a(boolean z) {
        this.f25424a.mo10911a(z);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo10903e(int i) {
        return this.f25424a.mo10903e(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public boolean mo10901f(int i) {
        return this.f25424a.mo10901f(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public void mo10902f() {
        this.f25424a.mo10902f();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: g */
    public boolean mo10900g() {
        return this.f25424a.mo10900g();
    }
}
