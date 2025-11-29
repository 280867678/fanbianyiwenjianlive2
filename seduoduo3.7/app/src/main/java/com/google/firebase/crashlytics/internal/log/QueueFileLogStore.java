package com.google.firebase.crashlytics.internal.log;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.log.QueueFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* loaded from: classes2.dex */
public class QueueFileLogStore implements FileLogStore {

    /* renamed from: a */
    public static final Charset f27078a = Charset.forName("UTF-8");

    /* renamed from: b */
    public final File f27079b;

    /* renamed from: c */
    public final int f27080c;

    /* renamed from: d */
    public QueueFile f27081d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class LogBytes {

        /* renamed from: a */
        public final byte[] f27084a;

        /* renamed from: b */
        public final int f27085b;

        public LogBytes(byte[] bArr, int i) {
            this.f27084a = bArr;
            this.f27085b = i;
        }
    }

    public QueueFileLogStore(File file, int i) {
        this.f27079b = file;
        this.f27080c = i;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    /* renamed from: a */
    public void mo16183a(long j, String str) {
        m16177f();
        m16181b(j, str);
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    /* renamed from: b */
    public String mo16182b() {
        byte[] c = mo16180c();
        if (c != null) {
            return new String(c, f27078a);
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    /* renamed from: c */
    public byte[] mo16180c() {
        LogBytes e = m16178e();
        if (e == null) {
            return null;
        }
        int i = e.f27085b;
        byte[] bArr = new byte[i];
        System.arraycopy(e.f27084a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    /* renamed from: d */
    public void mo16179d() {
        mo16184a();
        this.f27079b.delete();
    }

    /* renamed from: e */
    public final LogBytes m16178e() {
        if (!this.f27079b.exists()) {
            return null;
        }
        m16177f();
        QueueFile queueFile = this.f27081d;
        if (queueFile == null) {
            return null;
        }
        final int[] iArr = {0};
        final byte[] bArr = new byte[queueFile.m16187f()];
        try {
            this.f27081d.m16206a(new QueueFile.ElementReader() { // from class: com.google.firebase.crashlytics.internal.log.QueueFileLogStore.1
                @Override // com.google.firebase.crashlytics.internal.log.QueueFile.ElementReader
                /* renamed from: a */
                public void mo16176a(InputStream inputStream, int i) throws IOException {
                    try {
                        inputStream.read(bArr, iArr[0], i);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + i;
                    } finally {
                        inputStream.close();
                    }
                }
            });
        } catch (IOException e) {
            Logger.m16548a().m16543b("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new LogBytes(bArr, iArr[0]);
    }

    /* renamed from: f */
    public final void m16177f() {
        if (this.f27081d == null) {
            try {
                this.f27081d = new QueueFile(this.f27079b);
            } catch (IOException e) {
                Logger a = Logger.m16548a();
                a.m16543b("Could not open log file: " + this.f27079b, e);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
    /* renamed from: a */
    public void mo16184a() {
        CommonUtils.m16482a(this.f27081d, "There was a problem closing the Crashlytics log file.");
        this.f27081d = null;
    }

    /* renamed from: b */
    public final void m16181b(long j, String str) {
        int i;
        if (this.f27081d != null) {
            if (str == null) {
                str = "null";
            }
            try {
                if (str.length() > this.f27080c / 4) {
                    str = "..." + str.substring(str.length() - i);
                }
                this.f27081d.m16200a(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f27078a));
                while (!this.f27081d.m16196b() && this.f27081d.m16187f() > this.f27080c) {
                    this.f27081d.m16189e();
                }
            } catch (IOException e) {
                Logger.m16548a().m16543b("There was a problem writing to the Crashlytics log.", e);
            }
        }
    }
}
