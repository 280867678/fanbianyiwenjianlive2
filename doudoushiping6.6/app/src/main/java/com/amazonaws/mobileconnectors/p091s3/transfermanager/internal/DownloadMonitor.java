package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import java.util.concurrent.Future;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.DownloadMonitor */
/* loaded from: classes2.dex */
public class DownloadMonitor implements TransferMonitor {

    /* renamed from: a */
    private final Future<?> f7452a;

    /* renamed from: b */
    private final DownloadImpl f7453b;

    public DownloadMonitor(DownloadImpl downloadImpl, Future<?> future) {
        this.f7453b = downloadImpl;
        this.f7452a = future;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: a */
    public Future<?> mo64815a() {
        return this.f7452a;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: b */
    public boolean mo64808b() {
        return this.f7453b.mo64903f();
    }
}
