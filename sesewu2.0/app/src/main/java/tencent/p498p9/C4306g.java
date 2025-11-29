package tencent.p498p9;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import tencent.p374l9.Logger;
import tencent.p467o9.C4069l;
import tencent.p583s1.outline;

/* compiled from: QueueFileLogStore.java */
/* renamed from: tencent.p9.g */
/* loaded from: classes.dex */
public class C4306g implements FileLogStore {

    /* renamed from: d */
    public static final Charset f17174d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final File f17175a;

    /* renamed from: b */
    public final int f17176b;

    /* renamed from: c */
    public QueueFile f17177c;

    /* compiled from: QueueFileLogStore.java */
    /* renamed from: tencent.p9.g$a */
    /* loaded from: classes.dex */
    public static class C4307a {

        /* renamed from: a */
        public final byte[] f17178a;

        /* renamed from: b */
        public final int f17179b;

        public C4307a(byte[] bArr, int i) {
            this.f17178a = bArr;
            this.f17179b = i;
        }
    }

    public C4306g(File file, int i) {
        this.f17175a = file;
        this.f17176b = i;
    }

    @Override // tencent.p498p9.FileLogStore
    /* renamed from: a */
    public void mo4916a() {
        C4069l.m5407a(this.f17177c, "There was a problem closing the Crashlytics log file.");
        this.f17177c = null;
    }

    @Override // tencent.p498p9.FileLogStore
    /* renamed from: b */
    public String mo4915b() {
        byte[] d = m4913d();
        if (d != null) {
            return new String(d, f17174d);
        }
        return null;
    }

    @Override // tencent.p498p9.FileLogStore
    /* renamed from: c */
    public void mo4914c(long j, String str) {
        int i;
        m4912e();
        if (this.f17177c != null) {
            if (str == null) {
                str = "null";
            }
            try {
                if (str.length() > this.f17176b / 4) {
                    str = "..." + str.substring(str.length() - i);
                }
                this.f17177c.m4919q(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f17174d));
                while (!this.f17177c.m4930T() && this.f17177c.m4923m0() > this.f17176b) {
                    this.f17177c.m4926d0();
                }
            } catch (IOException e) {
                if (Logger.f13258a.m7188a(6)) {
                    Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m4913d() {
        /*
            r7 = this;
            java.io.File r0 = r7.f17175a
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Lc
        La:
            r4 = r1
            goto L42
        Lc:
            r7.m4912e()
            tencent.p9.e r0 = r7.f17177c
            if (r0 != 0) goto L14
            goto La
        L14:
            r3 = 1
            int[] r3 = new int[r3]
            r3[r2] = r2
            int r0 = r0.m4923m0()
            byte[] r0 = new byte[r0]
            tencent.p9.e r4 = r7.f17177c     // Catch: java.io.IOException -> L2a
            tencent.p9.f r5 = new tencent.p9.f     // Catch: java.io.IOException -> L2a
            r5.<init>(r7, r0, r3)     // Catch: java.io.IOException -> L2a
            r4.m4931S(r5)     // Catch: java.io.IOException -> L2a
            goto L3b
        L2a:
            r4 = move-exception
            tencent.l9.f r5 = tencent.p374l9.Logger.f13258a
            r6 = 6
            boolean r5 = r5.m7188a(r6)
            if (r5 == 0) goto L3b
            java.lang.String r5 = "FirebaseCrashlytics"
            java.lang.String r6 = "A problem occurred while reading the Crashlytics log file."
            android.util.Log.e(r5, r6, r4)
        L3b:
            tencent.p9.g$a r4 = new tencent.p9.g$a
            r3 = r3[r2]
            r4.<init>(r0, r3)
        L42:
            if (r4 != 0) goto L45
            return r1
        L45:
            int r0 = r4.f17179b
            byte[] r1 = new byte[r0]
            byte[] r3 = r4.f17178a
            java.lang.System.arraycopy(r3, r2, r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p498p9.C4306g.m4913d():byte[]");
    }

    /* renamed from: e */
    public final void m4912e() {
        if (this.f17177c == null) {
            try {
                this.f17177c = new QueueFile(this.f17175a);
            } catch (IOException e) {
                Logger fVar = Logger.f13258a;
                StringBuilder T = outline.m3646T("Could not open log file: ");
                T.append(this.f17175a);
                fVar.m7185d(T.toString(), e);
            }
        }
    }
}
