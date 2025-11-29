package com.liulishuo.okdownload.p380a.p387g;

import android.content.Context;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.g.a */
/* loaded from: classes.dex */
public interface DownloadOutputStream {

    /* compiled from: DownloadOutputStream.java */
    /* renamed from: com.liulishuo.okdownload.a.g.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3636a {
        /* renamed from: a */
        DownloadOutputStream mo7107a(Context context, Uri uri, int i) throws FileNotFoundException;

        /* renamed from: a */
        boolean mo7108a();
    }

    /* renamed from: a */
    void mo7113a() throws IOException;

    /* renamed from: a */
    void mo7112a(long j) throws IOException;

    /* renamed from: a */
    void mo7111a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: b */
    void mo7110b() throws IOException;

    /* renamed from: b */
    void mo7109b(long j) throws IOException;
}
