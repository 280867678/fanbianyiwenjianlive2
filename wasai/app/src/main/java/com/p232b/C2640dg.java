package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;

/* compiled from: CoordinatorSoDownloader.java */
/* renamed from: com.b.dg */
/* loaded from: classes.dex */
public final class C2640dg extends C2649dm {

    /* renamed from: g */
    private boolean f13199g = false;

    public C2640dg(Context context, String str, String str2, String str3) {
        super(context, str, str2, str3);
    }

    /* renamed from: a */
    private static void m11833a(File file, File file2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(new byte[32]);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            byte[] bArr = new byte[1024];
            int i = 0;
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    if (read == 1024) {
                        randomAccessFile.seek(i);
                        randomAccessFile.write(bArr);
                    } else {
                        byte[] bArr2 = new byte[read];
                        System.arraycopy(bArr, 0, bArr2, 0, read);
                        randomAccessFile.seek(i);
                        randomAccessFile.write(bArr2);
                    }
                    i += read;
                } else {
                    fileInputStream.close();
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p232b.C2649dm
    /* renamed from: a */
    public final void mo11757a() {
        if (this.f13231a != null && !TextUtils.isEmpty(this.f13231a.mo11579c()) && this.f13231a.mo11579c().endsWith("png")) {
            String c = this.f13231a.mo11579c();
            Context context = this.f13236f;
            if (c.contains(C2653do.m11733a())) {
                if ((this.f13199g || !C2653do.m11730a(this.f13236f)) && !new File(this.f13234d).exists()) {
                    start();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m11832a(boolean z) {
        this.f13199g = z;
    }

    @Override // com.p232b.C2649dm, com.p232b.C2542aq.AbstractC2543a
    /* renamed from: d */
    public final void mo11603d() {
        try {
            if (this.f13232b != null) {
                this.f13232b.close();
            }
            String a = C2647dk.m11771a(this.f13233c);
            if (a == null || !a.equalsIgnoreCase(this.f13235e)) {
                m11755b();
                return;
            }
            File file = new File(this.f13234d);
            if (file.exists()) {
                m11755b();
                return;
            }
            File file2 = new File(this.f13233c);
            if (file2.exists()) {
                m11833a(file2, file);
                m11755b();
            }
        } catch (Throwable th) {
            m11755b();
            File file3 = new File(this.f13234d);
            if (file3.exists()) {
                file3.delete();
            }
            C2660h.m11693a(th, "sdl", "ofs");
        }
    }
}
