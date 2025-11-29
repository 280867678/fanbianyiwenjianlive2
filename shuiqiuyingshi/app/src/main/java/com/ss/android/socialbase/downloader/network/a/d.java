package com.ss.android.socialbase.downloader.network.a;

import com.ss.android.socialbase.downloader.network.i;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: FakeDownloadHttpConnection.java */
/* loaded from: classes6.dex */
public class d implements i {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f4852a;

    /* renamed from: b  reason: collision with root package name */
    private final List<com.ss.android.socialbase.downloader.model.c> f4853b;
    private i c;
    private boolean d;
    private long e;
    private InputStream f;

    public boolean a(int i) {
        return i >= 200 && i < 300;
    }

    public void e() throws InterruptedException {
        synchronized (this.f4852a) {
            if (this.d && this.c == null) {
                this.f4852a.wait();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.network.i
    public InputStream a() throws IOException {
        InputStream inputStream = this.f;
        if (inputStream != null) {
            return inputStream;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.network.i
    public void d() {
        i iVar = this.c;
        if (iVar != null) {
            iVar.d();
        }
    }

    @Override // com.ss.android.socialbase.downloader.network.g
    public String a(String str) {
        i iVar = this.c;
        if (iVar != null) {
            return iVar.a(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.network.g
    public int b() throws IOException {
        i iVar = this.c;
        if (iVar != null) {
            return iVar.b();
        }
        return 0;
    }

    public List<com.ss.android.socialbase.downloader.model.c> f() {
        return this.f4853b;
    }

    @Override // com.ss.android.socialbase.downloader.network.g
    public void c() {
        i iVar = this.c;
        if (iVar != null) {
            iVar.c();
        }
    }

    public boolean g() {
        try {
            i iVar = this.c;
            if (iVar == null) {
                return false;
            }
            return a(iVar.b());
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean h() {
        return System.currentTimeMillis() - this.e < b.f4846a;
    }
}
