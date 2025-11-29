package com.liulishuo.okdownload.p380a.p387g;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* renamed from: com.liulishuo.okdownload.a.g.b */
/* loaded from: classes.dex */
public class DownloadUriOutputStream implements DownloadOutputStream {

    /* renamed from: a */
    final ParcelFileDescriptor f16870a;

    /* renamed from: b */
    final BufferedOutputStream f16871b;

    /* renamed from: c */
    final FileOutputStream f16872c;

    /* renamed from: d */
    private final FileChannel f16873d;

    public DownloadUriOutputStream(Context context, Uri uri, int i) throws FileNotFoundException {
        ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (openFileDescriptor != null) {
            this.f16870a = openFileDescriptor;
            this.f16872c = new FileOutputStream(openFileDescriptor.getFileDescriptor());
            this.f16873d = this.f16872c.getChannel();
            this.f16871b = new BufferedOutputStream(this.f16872c, i);
            return;
        }
        throw new FileNotFoundException("result of " + uri + " is null!");
    }

    @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream
    /* renamed from: a */
    public void mo7111a(byte[] bArr, int i, int i2) throws IOException {
        this.f16871b.write(bArr, i, i2);
    }

    @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream
    /* renamed from: a */
    public void mo7113a() throws IOException {
        this.f16871b.close();
        this.f16872c.close();
    }

    @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream
    /* renamed from: b */
    public void mo7110b() throws IOException {
        this.f16871b.flush();
        this.f16870a.getFileDescriptor().sync();
    }

    @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream
    /* renamed from: a */
    public void mo7112a(long j) throws IOException {
        this.f16873d.position(j);
    }

    @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream
    /* renamed from: b */
    public void mo7109b(long j) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.posix_fallocate(this.f16870a.getFileDescriptor(), 0L, j);
            } catch (Throwable th) {
                if (th instanceof ErrnoException) {
                    ErrnoException errnoException = (ErrnoException) th;
                    if (errnoException.errno == OsConstants.ENOSYS || errnoException.errno == OsConstants.ENOTSUP) {
                        C3609c.m7265a("DownloadUriOutputStream", "fallocate() not supported; falling back to ftruncate()");
                        try {
                            Os.ftruncate(this.f16870a.getFileDescriptor(), j);
                        } catch (Throwable th2) {
                            C3609c.m7265a("DownloadUriOutputStream", "It can't pre-allocate length(" + j + ") on the sdk version(" + Build.VERSION.SDK_INT + "), because of " + th2);
                        }
                    }
                } else {
                    C3609c.m7265a("DownloadUriOutputStream", "It can't pre-allocate length(" + j + ") on the sdk version(" + Build.VERSION.SDK_INT + "), because of " + th);
                }
            }
        } else {
            C3609c.m7265a("DownloadUriOutputStream", "It can't pre-allocate length(" + j + ") on the sdk version(" + Build.VERSION.SDK_INT + ")");
        }
    }

    /* compiled from: DownloadUriOutputStream.java */
    /* renamed from: com.liulishuo.okdownload.a.g.b$a */
    /* loaded from: classes.dex */
    public static class C3637a implements DownloadOutputStream.AbstractC3636a {
        @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream.AbstractC3636a
        /* renamed from: a */
        public boolean mo7108a() {
            return true;
        }

        @Override // com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream.AbstractC3636a
        /* renamed from: a */
        public DownloadOutputStream mo7107a(Context context, Uri uri, int i) throws FileNotFoundException {
            return new DownloadUriOutputStream(context, uri, i);
        }
    }
}
