package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.n0.f;
import com.liulishuo.filedownloader.services.e;

/* renamed from: com.liulishuo.filedownloader.r  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class FileDownloadServiceProxy implements y {
    private final y o0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadServiceProxy.java */
    /* renamed from: com.liulishuo.filedownloader.r$b */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final FileDownloadServiceProxy f7992a = new FileDownloadServiceProxy();

        private b() {
        }
    }

    public static e.a a() {
        if (c().o0 instanceof s) {
            return (e.a) c().o0;
        }
        return null;
    }

    public static FileDownloadServiceProxy c() {
        return b.f7992a;
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean b(int i) {
        return this.o0.b(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean d() {
        return this.o0.d();
    }

    @Override // com.liulishuo.filedownloader.y
    public long e(int i) {
        return this.o0.e(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public long f(int i) {
        return this.o0.f(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean isConnected() {
        return this.o0.isConnected();
    }

    private FileDownloadServiceProxy() {
        this.o0 = f.a().f7976d ? new s() : new t();
    }

    @Override // com.liulishuo.filedownloader.y
    public void b(Context context) {
        this.o0.b(context);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean c(int i) {
        return this.o0.c(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean d(int i) {
        return this.o0.d(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public void e() {
        this.o0.e();
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean f() {
        return this.o0.f();
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        return this.o0.a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.y
    public void b() {
        this.o0.b();
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean a(String str, String str2) {
        return this.o0.a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.y
    public byte a(int i) {
        return this.o0.a(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(Context context, Runnable runnable) {
        this.o0.a(context, runnable);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(Context context) {
        this.o0.a(context);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(int i, Notification notification) {
        this.o0.a(i, notification);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(boolean z) {
        this.o0.a(z);
    }
}
