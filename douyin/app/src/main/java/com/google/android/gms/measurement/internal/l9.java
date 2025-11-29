package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.p.c;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.f9;
import com.google.android.gms.internal.measurement.k9;
import com.google.android.gms.internal.measurement.p0;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzv;
import com.lzy.okgo.model.HttpHeaders;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlinx.coroutines.s0;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public class l9 implements z5 {
    private static volatile l9 y;

    /* renamed from: a  reason: collision with root package name */
    private v4 f6555a;

    /* renamed from: b  reason: collision with root package name */
    private a4 f6556b;

    /* renamed from: c  reason: collision with root package name */
    private d f6557c;

    /* renamed from: d  reason: collision with root package name */
    private i4 f6558d;
    private g9 e;
    private x9 f;
    private final p9 g;
    private l7 h;
    private final b5 i;
    private boolean j;
    private boolean k;
    private boolean l;
    @VisibleForTesting
    private long m;
    private List<Runnable> n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private FileLock t;
    private FileChannel u;
    private List<Long> v;
    private List<Long> w;
    private long x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public class a implements f {

        /* renamed from: a  reason: collision with root package name */
        zzbr.g f6559a;

        /* renamed from: b  reason: collision with root package name */
        List<Long> f6560b;

        /* renamed from: c  reason: collision with root package name */
        List<zzbr.c> f6561c;

        /* renamed from: d  reason: collision with root package name */
        private long f6562d;

        private a() {
        }

        @Override // com.google.android.gms.measurement.internal.f
        public final void a(zzbr.g gVar) {
            a0.a(gVar);
            this.f6559a = gVar;
        }

        /* synthetic */ a(l9 l9Var, k9 k9Var) {
            this();
        }

        @Override // com.google.android.gms.measurement.internal.f
        public final boolean a(long j, zzbr.c cVar) {
            a0.a(cVar);
            if (this.f6561c == null) {
                this.f6561c = new ArrayList();
            }
            if (this.f6560b == null) {
                this.f6560b = new ArrayList();
            }
            if (this.f6561c.size() > 0 && a(this.f6561c.get(0)) != a(cVar)) {
                return false;
            }
            long f = this.f6562d + cVar.f();
            if (f >= Math.max(0, o.p.a(null).intValue())) {
                return false;
            }
            this.f6562d = f;
            this.f6561c.add(cVar);
            this.f6560b.add(Long.valueOf(j));
            return this.f6561c.size() < Math.max(1, o.q.a(null).intValue());
        }

        private static long a(zzbr.c cVar) {
            return ((cVar.q() / 1000) / 60) / 60;
        }
    }

    private l9(q9 q9Var) {
        this(q9Var, null);
    }

    private final long A() {
        long b2 = this.i.l().b();
        k4 o = this.i.o();
        o.o();
        o.g();
        long a2 = o.i.a();
        if (a2 == 0) {
            a2 = 1 + o.j().v().nextInt(TimeConstants.e);
            o.i.a(a2);
        }
        return ((((b2 + a2) / 1000) / 60) / 60) / 24;
    }

    private final boolean B() {
        z();
        o();
        return h().G() || !TextUtils.isEmpty(h().y());
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c0  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void C() {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.C():void");
    }

    public static l9 a(Context context) {
        a0.a(context);
        a0.a(context.getApplicationContext());
        if (y == null) {
            synchronized (l9.class) {
                if (y == null) {
                    y = new l9(new q9(context));
                }
            }
        }
        return y;
    }

    @WorkerThread
    private final void u() {
        z();
        if (this.q || this.r || this.s) {
            this.i.b().C().a("Not stopping services. fetch, network, upload", Boolean.valueOf(this.q), Boolean.valueOf(this.r), Boolean.valueOf(this.s));
            return;
        }
        this.i.b().C().a("Stopping uploading service(s)");
        List<Runnable> list = this.n;
        if (list != null) {
            for (Runnable runnable : list) {
                runnable.run();
            }
            this.n.clear();
        }
    }

    @VisibleForTesting
    @WorkerThread
    private final boolean v() {
        FileLock fileLock;
        z();
        if (!this.i.n().a(o.L0) || (fileLock = this.t) == null || !fileLock.isValid()) {
            try {
                this.u = new RandomAccessFile(new File(this.i.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.t = this.u.tryLock();
                if (this.t != null) {
                    this.i.b().C().a("Storage concurrent access okay");
                    return true;
                }
                this.i.b().u().a("Storage concurrent data access panic");
                return false;
            } catch (FileNotFoundException e) {
                this.i.b().u().a("Failed to acquire storage lock", e);
                return false;
            } catch (IOException e2) {
                this.i.b().u().a("Failed to access storage lock file", e2);
                return false;
            } catch (OverlappingFileLockException e3) {
                this.i.b().x().a("Storage lock already acquired", e3);
                return false;
            }
        } else {
            this.i.b().C().a("Storage concurrent access okay");
            return true;
        }
    }

    @WorkerThread
    private final boolean w() {
        z();
        o();
        return this.k;
    }

    private final i4 x() {
        i4 i4Var = this.f6558d;
        if (i4Var != null) {
            return i4Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    private final g9 y() {
        b(this.e);
        return this.e;
    }

    @WorkerThread
    private final void z() {
        this.i.a().g();
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final w3 b() {
        return this.i.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final void c() {
        this.i.a().g();
        h().D();
        if (this.i.o().e.a() == 0) {
            this.i.o().e.a(this.i.l().b());
        }
        C();
    }

    public final ga d() {
        return this.i.n();
    }

    public final v4 e() {
        b(this.f6555a);
        return this.f6555a;
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final Context f() {
        return this.i.f();
    }

    public final a4 g() {
        b(this.f6556b);
        return this.f6556b;
    }

    public final d h() {
        b(this.f6557c);
        return this.f6557c;
    }

    public final x9 i() {
        b(this.f);
        return this.f;
    }

    public final l7 j() {
        b(this.h);
        return this.h;
    }

    public final p9 k() {
        b(this.g);
        return this.g;
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final g l() {
        return this.i.l();
    }

    public final u3 m() {
        return this.i.w();
    }

    public final s9 n() {
        return this.i.v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o() {
        if (!this.j) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void p() {
        e5 b2;
        String str;
        z();
        o();
        this.s = true;
        try {
            this.i.q();
            Boolean G = this.i.E().G();
            if (G == null) {
                this.i.b().x().a("Upload data called on the client side before use of service was decided");
            } else if (G.booleanValue()) {
                this.i.b().u().a("Upload called in the client side when service should be used");
            } else if (this.m > 0) {
                C();
            } else {
                z();
                if (this.v != null) {
                    this.i.b().C().a("Uploading requested multiple times");
                } else if (!g().w()) {
                    this.i.b().C().a("Network not connected, ignoring upload request");
                    C();
                } else {
                    long b3 = this.i.l().b();
                    a((String) null, b3 - ga.z());
                    long a2 = this.i.o().e.a();
                    if (a2 != 0) {
                        this.i.b().B().a("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(b3 - a2)));
                    }
                    String y2 = h().y();
                    if (!TextUtils.isEmpty(y2)) {
                        if (this.x == -1) {
                            this.x = h().z();
                        }
                        List<Pair<zzbr.g, Long>> a3 = h().a(y2, this.i.n().b(y2, o.n), Math.max(0, this.i.n().b(y2, o.o)));
                        if (!a3.isEmpty()) {
                            Iterator<Pair<zzbr.g, Long>> it = a3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    str = null;
                                    break;
                                }
                                zzbr.g gVar = (zzbr.g) it.next().first;
                                if (!TextUtils.isEmpty(gVar.q())) {
                                    str = gVar.q();
                                    break;
                                }
                            }
                            if (str != null) {
                                int i = 0;
                                while (true) {
                                    if (i >= a3.size()) {
                                        break;
                                    }
                                    zzbr.g gVar2 = (zzbr.g) a3.get(i).first;
                                    if (!(TextUtils.isEmpty(gVar2.q()) || gVar2.q().equals(str))) {
                                        a3 = a3.subList(0, i);
                                        break;
                                    }
                                    i++;
                                }
                            }
                            zzbr.f.a n = zzbr.f.n();
                            int size = a3.size();
                            ArrayList arrayList = new ArrayList(a3.size());
                            boolean z = ga.A() && this.i.n().d(y2);
                            for (int i2 = 0; i2 < size; i2++) {
                                zzbr.g.a j = ((zzbr.g) a3.get(i2).first).j();
                                arrayList.add((Long) a3.get(i2).second);
                                zzbr.g.a a4 = j.g(this.i.n().n()).a(b3);
                                this.i.q();
                                a4.b(false);
                                if (!z) {
                                    j.y();
                                }
                                if (this.i.n().e(y2, o.q0)) {
                                    j.l(k().a(((zzbr.g) ((d4) j.u())).g()));
                                }
                                n.a(j);
                            }
                            String a5 = this.i.b().a(2) ? k().a((zzbr.f) ((d4) n.u())) : null;
                            k();
                            byte[] g = ((zzbr.f) ((d4) n.u())).g();
                            String a6 = o.x.a(null);
                            try {
                                URL url = new URL(a6);
                                a0.a(!arrayList.isEmpty());
                                if (this.v != null) {
                                    this.i.b().u().a("Set uploading progress before finishing the previous upload");
                                } else {
                                    this.v = new ArrayList(arrayList);
                                }
                                this.i.o().f.a(b3);
                                String str2 = "?";
                                if (size > 0) {
                                    str2 = n.a(0).n0();
                                }
                                this.i.b().C().a("Uploading data. app, uncompressed size, data", str2, Integer.valueOf(g.length), a5);
                                this.r = true;
                                a4 g2 = g();
                                n9 n9Var = new n9(this, y2);
                                g2.g();
                                g2.t();
                                a0.a(url);
                                a0.a(g);
                                a0.a(n9Var);
                                g2.a().b(new f4(g2, y2, url, g, null, n9Var));
                            } catch (MalformedURLException unused) {
                                this.i.b().u().a("Failed to parse upload URL. Not uploading. appId", w3.a(y2), a6);
                            }
                        }
                    } else {
                        this.x = -1L;
                        String a7 = h().a(b3 - ga.z());
                        if (!TextUtils.isEmpty(a7) && (b2 = h().b(a7)) != null) {
                            a(b2);
                        }
                    }
                }
            }
        } finally {
            this.s = false;
            u();
        }
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final fa q() {
        return this.i.q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void r() {
        z();
        o();
        if (!this.l) {
            this.l = true;
            z();
            o();
            if ((this.i.n().a(o.n0) || w()) && v()) {
                int a2 = a(this.u);
                int E = this.i.G().E();
                z();
                if (a2 > E) {
                    this.i.b().u().a("Panic: can't downgrade version. Previous, current version", Integer.valueOf(a2), Integer.valueOf(E));
                } else if (a2 < E) {
                    if (a(E, this.u)) {
                        this.i.b().C().a("Storage version upgraded. Previous, current version", Integer.valueOf(a2), Integer.valueOf(E));
                    } else {
                        this.i.b().u().a("Storage version upgrade failed. Previous, current version", Integer.valueOf(a2), Integer.valueOf(E));
                    }
                }
            }
        }
        if (!this.k && !this.i.n().a(o.n0)) {
            this.i.b().A().a("This instance being marked as an uploader");
            this.k = true;
            C();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s() {
        this.p++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final b5 t() {
        return this.i;
    }

    private l9(q9 q9Var, b5 b5Var) {
        this.j = false;
        a0.a(q9Var);
        this.i = b5.a(q9Var.f6616a, (zzv) null);
        this.x = -1L;
        p9 p9Var = new p9(this);
        p9Var.u();
        this.g = p9Var;
        a4 a4Var = new a4(this);
        a4Var.u();
        this.f6556b = a4Var;
        v4 v4Var = new v4(this);
        v4Var.u();
        this.f6555a = v4Var;
        this.i.a().a(new k9(this, q9Var));
    }

    private static void b(h9 h9Var) {
        if (h9Var == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!h9Var.s()) {
            String valueOf = String.valueOf(h9Var.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String d(zzm zzmVar) {
        try {
            return (String) this.i.a().a(new o9(this, zzmVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.i.b().u().a("Failed to get app instance id. appId", w3.a(zzmVar.o0), e);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:56|(1:58)(1:59)|60|(7:65|72|(1:74)|76|(0)|81|(0)(0))|66|246|67|71|72|(0)|76|(0)|81|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0237, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0239, code lost:
        r7.b().u().a("Error pruning currencies. appId", com.google.android.gms.measurement.internal.w3.a(r15), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0850 A[Catch: all -> 0x08c5, TryCatch #1 {all -> 0x08c5, blocks: (B:32:0x0108, B:35:0x0117, B:39:0x0125, B:42:0x0137, B:44:0x014e, B:49:0x0167, B:50:0x016c, B:51:0x0189, B:52:0x0193, B:54:0x0199, B:56:0x01a7, B:58:0x01b3, B:59:0x01b8, B:60:0x01bd, B:62:0x01c8, B:65:0x01cf, B:66:0x01fe, B:67:0x021c, B:70:0x0239, B:71:0x024a, B:72:0x0265, B:74:0x026f, B:78:0x02a6, B:81:0x02b5, B:83:0x02f4, B:85:0x02f9, B:86:0x0312, B:90:0x0323, B:92:0x0338, B:94:0x033f, B:95:0x0358, B:99:0x037b, B:103:0x03a3, B:104:0x03bc, B:108:0x03cc, B:111:0x03ef, B:112:0x040d, B:115:0x0417, B:117:0x0425, B:119:0x0431, B:121:0x0437, B:122:0x0442, B:124:0x044a, B:126:0x045a, B:128:0x0468, B:130:0x0473, B:132:0x047f, B:133:0x0496, B:135:0x04c3, B:138:0x04d3, B:141:0x050f, B:142:0x0529, B:143:0x0537, B:145:0x0571, B:146:0x0576, B:148:0x057e, B:149:0x0583, B:151:0x058b, B:152:0x0590, B:154:0x0599, B:155:0x059f, B:157:0x05ac, B:158:0x05b1, B:160:0x05bf, B:162:0x05c9, B:164:0x05d1, B:165:0x05d7, B:167:0x05df, B:168:0x05e4, B:170:0x05ec, B:171:0x05f1, B:173:0x0606, B:175:0x0610, B:176:0x0613, B:178:0x0621, B:180:0x062b, B:182:0x062f, B:184:0x063a, B:185:0x0646, B:187:0x0658, B:189:0x065c, B:191:0x066e, B:192:0x0688, B:194:0x068e, B:195:0x06a5, B:196:0x06a8, B:198:0x06f0, B:200:0x06f6, B:202:0x06ff, B:203:0x0704, B:205:0x0710, B:206:0x0777, B:208:0x0781, B:209:0x0788, B:211:0x0792, B:212:0x0799, B:213:0x07a4, B:215:0x07aa, B:217:0x07db, B:218:0x07eb, B:220:0x07f3, B:221:0x07f9, B:223:0x07ff, B:227:0x0811, B:229:0x0835, B:233:0x084a, B:235:0x0850, B:237:0x0854, B:238:0x086c, B:240:0x0880), top: B:248:0x0108, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0880 A[Catch: all -> 0x08c5, TRY_LEAVE, TryCatch #1 {all -> 0x08c5, blocks: (B:32:0x0108, B:35:0x0117, B:39:0x0125, B:42:0x0137, B:44:0x014e, B:49:0x0167, B:50:0x016c, B:51:0x0189, B:52:0x0193, B:54:0x0199, B:56:0x01a7, B:58:0x01b3, B:59:0x01b8, B:60:0x01bd, B:62:0x01c8, B:65:0x01cf, B:66:0x01fe, B:67:0x021c, B:70:0x0239, B:71:0x024a, B:72:0x0265, B:74:0x026f, B:78:0x02a6, B:81:0x02b5, B:83:0x02f4, B:85:0x02f9, B:86:0x0312, B:90:0x0323, B:92:0x0338, B:94:0x033f, B:95:0x0358, B:99:0x037b, B:103:0x03a3, B:104:0x03bc, B:108:0x03cc, B:111:0x03ef, B:112:0x040d, B:115:0x0417, B:117:0x0425, B:119:0x0431, B:121:0x0437, B:122:0x0442, B:124:0x044a, B:126:0x045a, B:128:0x0468, B:130:0x0473, B:132:0x047f, B:133:0x0496, B:135:0x04c3, B:138:0x04d3, B:141:0x050f, B:142:0x0529, B:143:0x0537, B:145:0x0571, B:146:0x0576, B:148:0x057e, B:149:0x0583, B:151:0x058b, B:152:0x0590, B:154:0x0599, B:155:0x059f, B:157:0x05ac, B:158:0x05b1, B:160:0x05bf, B:162:0x05c9, B:164:0x05d1, B:165:0x05d7, B:167:0x05df, B:168:0x05e4, B:170:0x05ec, B:171:0x05f1, B:173:0x0606, B:175:0x0610, B:176:0x0613, B:178:0x0621, B:180:0x062b, B:182:0x062f, B:184:0x063a, B:185:0x0646, B:187:0x0658, B:189:0x065c, B:191:0x066e, B:192:0x0688, B:194:0x068e, B:195:0x06a5, B:196:0x06a8, B:198:0x06f0, B:200:0x06f6, B:202:0x06ff, B:203:0x0704, B:205:0x0710, B:206:0x0777, B:208:0x0781, B:209:0x0788, B:211:0x0792, B:212:0x0799, B:213:0x07a4, B:215:0x07aa, B:217:0x07db, B:218:0x07eb, B:220:0x07f3, B:221:0x07f9, B:223:0x07ff, B:227:0x0811, B:229:0x0835, B:233:0x084a, B:235:0x0850, B:237:0x0854, B:238:0x086c, B:240:0x0880), top: B:248:0x0108, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x026f A[Catch: all -> 0x08c5, TryCatch #1 {all -> 0x08c5, blocks: (B:32:0x0108, B:35:0x0117, B:39:0x0125, B:42:0x0137, B:44:0x014e, B:49:0x0167, B:50:0x016c, B:51:0x0189, B:52:0x0193, B:54:0x0199, B:56:0x01a7, B:58:0x01b3, B:59:0x01b8, B:60:0x01bd, B:62:0x01c8, B:65:0x01cf, B:66:0x01fe, B:67:0x021c, B:70:0x0239, B:71:0x024a, B:72:0x0265, B:74:0x026f, B:78:0x02a6, B:81:0x02b5, B:83:0x02f4, B:85:0x02f9, B:86:0x0312, B:90:0x0323, B:92:0x0338, B:94:0x033f, B:95:0x0358, B:99:0x037b, B:103:0x03a3, B:104:0x03bc, B:108:0x03cc, B:111:0x03ef, B:112:0x040d, B:115:0x0417, B:117:0x0425, B:119:0x0431, B:121:0x0437, B:122:0x0442, B:124:0x044a, B:126:0x045a, B:128:0x0468, B:130:0x0473, B:132:0x047f, B:133:0x0496, B:135:0x04c3, B:138:0x04d3, B:141:0x050f, B:142:0x0529, B:143:0x0537, B:145:0x0571, B:146:0x0576, B:148:0x057e, B:149:0x0583, B:151:0x058b, B:152:0x0590, B:154:0x0599, B:155:0x059f, B:157:0x05ac, B:158:0x05b1, B:160:0x05bf, B:162:0x05c9, B:164:0x05d1, B:165:0x05d7, B:167:0x05df, B:168:0x05e4, B:170:0x05ec, B:171:0x05f1, B:173:0x0606, B:175:0x0610, B:176:0x0613, B:178:0x0621, B:180:0x062b, B:182:0x062f, B:184:0x063a, B:185:0x0646, B:187:0x0658, B:189:0x065c, B:191:0x066e, B:192:0x0688, B:194:0x068e, B:195:0x06a5, B:196:0x06a8, B:198:0x06f0, B:200:0x06f6, B:202:0x06ff, B:203:0x0704, B:205:0x0710, B:206:0x0777, B:208:0x0781, B:209:0x0788, B:211:0x0792, B:212:0x0799, B:213:0x07a4, B:215:0x07aa, B:217:0x07db, B:218:0x07eb, B:220:0x07f3, B:221:0x07f9, B:223:0x07ff, B:227:0x0811, B:229:0x0835, B:233:0x084a, B:235:0x0850, B:237:0x0854, B:238:0x086c, B:240:0x0880), top: B:248:0x0108, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a6 A[Catch: all -> 0x08c5, TRY_LEAVE, TryCatch #1 {all -> 0x08c5, blocks: (B:32:0x0108, B:35:0x0117, B:39:0x0125, B:42:0x0137, B:44:0x014e, B:49:0x0167, B:50:0x016c, B:51:0x0189, B:52:0x0193, B:54:0x0199, B:56:0x01a7, B:58:0x01b3, B:59:0x01b8, B:60:0x01bd, B:62:0x01c8, B:65:0x01cf, B:66:0x01fe, B:67:0x021c, B:70:0x0239, B:71:0x024a, B:72:0x0265, B:74:0x026f, B:78:0x02a6, B:81:0x02b5, B:83:0x02f4, B:85:0x02f9, B:86:0x0312, B:90:0x0323, B:92:0x0338, B:94:0x033f, B:95:0x0358, B:99:0x037b, B:103:0x03a3, B:104:0x03bc, B:108:0x03cc, B:111:0x03ef, B:112:0x040d, B:115:0x0417, B:117:0x0425, B:119:0x0431, B:121:0x0437, B:122:0x0442, B:124:0x044a, B:126:0x045a, B:128:0x0468, B:130:0x0473, B:132:0x047f, B:133:0x0496, B:135:0x04c3, B:138:0x04d3, B:141:0x050f, B:142:0x0529, B:143:0x0537, B:145:0x0571, B:146:0x0576, B:148:0x057e, B:149:0x0583, B:151:0x058b, B:152:0x0590, B:154:0x0599, B:155:0x059f, B:157:0x05ac, B:158:0x05b1, B:160:0x05bf, B:162:0x05c9, B:164:0x05d1, B:165:0x05d7, B:167:0x05df, B:168:0x05e4, B:170:0x05ec, B:171:0x05f1, B:173:0x0606, B:175:0x0610, B:176:0x0613, B:178:0x0621, B:180:0x062b, B:182:0x062f, B:184:0x063a, B:185:0x0646, B:187:0x0658, B:189:0x065c, B:191:0x066e, B:192:0x0688, B:194:0x068e, B:195:0x06a5, B:196:0x06a8, B:198:0x06f0, B:200:0x06f6, B:202:0x06ff, B:203:0x0704, B:205:0x0710, B:206:0x0777, B:208:0x0781, B:209:0x0788, B:211:0x0792, B:212:0x0799, B:213:0x07a4, B:215:0x07aa, B:217:0x07db, B:218:0x07eb, B:220:0x07f3, B:221:0x07f9, B:223:0x07ff, B:227:0x0811, B:229:0x0835, B:233:0x084a, B:235:0x0850, B:237:0x0854, B:238:0x086c, B:240:0x0880), top: B:248:0x0108, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02f4 A[Catch: all -> 0x08c5, TryCatch #1 {all -> 0x08c5, blocks: (B:32:0x0108, B:35:0x0117, B:39:0x0125, B:42:0x0137, B:44:0x014e, B:49:0x0167, B:50:0x016c, B:51:0x0189, B:52:0x0193, B:54:0x0199, B:56:0x01a7, B:58:0x01b3, B:59:0x01b8, B:60:0x01bd, B:62:0x01c8, B:65:0x01cf, B:66:0x01fe, B:67:0x021c, B:70:0x0239, B:71:0x024a, B:72:0x0265, B:74:0x026f, B:78:0x02a6, B:81:0x02b5, B:83:0x02f4, B:85:0x02f9, B:86:0x0312, B:90:0x0323, B:92:0x0338, B:94:0x033f, B:95:0x0358, B:99:0x037b, B:103:0x03a3, B:104:0x03bc, B:108:0x03cc, B:111:0x03ef, B:112:0x040d, B:115:0x0417, B:117:0x0425, B:119:0x0431, B:121:0x0437, B:122:0x0442, B:124:0x044a, B:126:0x045a, B:128:0x0468, B:130:0x0473, B:132:0x047f, B:133:0x0496, B:135:0x04c3, B:138:0x04d3, B:141:0x050f, B:142:0x0529, B:143:0x0537, B:145:0x0571, B:146:0x0576, B:148:0x057e, B:149:0x0583, B:151:0x058b, B:152:0x0590, B:154:0x0599, B:155:0x059f, B:157:0x05ac, B:158:0x05b1, B:160:0x05bf, B:162:0x05c9, B:164:0x05d1, B:165:0x05d7, B:167:0x05df, B:168:0x05e4, B:170:0x05ec, B:171:0x05f1, B:173:0x0606, B:175:0x0610, B:176:0x0613, B:178:0x0621, B:180:0x062b, B:182:0x062f, B:184:0x063a, B:185:0x0646, B:187:0x0658, B:189:0x065c, B:191:0x066e, B:192:0x0688, B:194:0x068e, B:195:0x06a5, B:196:0x06a8, B:198:0x06f0, B:200:0x06f6, B:202:0x06ff, B:203:0x0704, B:205:0x0710, B:206:0x0777, B:208:0x0781, B:209:0x0788, B:211:0x0792, B:212:0x0799, B:213:0x07a4, B:215:0x07aa, B:217:0x07db, B:218:0x07eb, B:220:0x07f3, B:221:0x07f9, B:223:0x07ff, B:227:0x0811, B:229:0x0835, B:233:0x084a, B:235:0x0850, B:237:0x0854, B:238:0x086c, B:240:0x0880), top: B:248:0x0108, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0321  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void b(com.google.android.gms.measurement.internal.zzan r28, com.google.android.gms.measurement.internal.zzm r29) {
        /*
            Method dump skipped, instructions count: 2255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.b(com.google.android.gms.measurement.internal.zzan, com.google.android.gms.measurement.internal.zzm):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void a(q9 q9Var) {
        this.i.a().g();
        d dVar = new d(this);
        dVar.u();
        this.f6557c = dVar;
        this.i.n().a(this.f6555a);
        x9 x9Var = new x9(this);
        x9Var.u();
        this.f = x9Var;
        l7 l7Var = new l7(this);
        l7Var.u();
        this.h = l7Var;
        g9 g9Var = new g9(this);
        g9Var.u();
        this.e = g9Var;
        this.f6558d = new i4(this);
        if (this.o != this.p) {
            this.i.b().u().a("Not all upload components initialized", Integer.valueOf(this.o), Integer.valueOf(this.p));
        }
        this.j = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final e5 c(zzm zzmVar) {
        z();
        o();
        a0.a(zzmVar);
        a0.b(zzmVar.o0);
        e5 b2 = h().b(zzmVar.o0);
        String b3 = this.i.o().b(zzmVar.o0);
        if (!k9.a() || !o.V0.a(null).booleanValue()) {
            return a(zzmVar, b2, b3);
        }
        if (b2 == null) {
            b2 = new e5(this.i, zzmVar.o0);
            b2.a(this.i.v().x());
            b2.e(b3);
        } else if (!b3.equals(b2.q())) {
            b2.e(b3);
            b2.a(this.i.v().x());
        }
        b2.b(zzmVar.p0);
        b2.c(zzmVar.F0);
        if (w9.a() && this.i.n().e(b2.l(), o.N0)) {
            b2.d(zzmVar.J0);
        }
        if (!TextUtils.isEmpty(zzmVar.y0)) {
            b2.f(zzmVar.y0);
        }
        long j = zzmVar.s0;
        if (j != 0) {
            b2.d(j);
        }
        if (!TextUtils.isEmpty(zzmVar.q0)) {
            b2.g(zzmVar.q0);
        }
        b2.c(zzmVar.x0);
        String str = zzmVar.r0;
        if (str != null) {
            b2.h(str);
        }
        b2.e(zzmVar.t0);
        b2.a(zzmVar.v0);
        if (!TextUtils.isEmpty(zzmVar.u0)) {
            b2.i(zzmVar.u0);
        }
        b2.p(zzmVar.z0);
        b2.b(zzmVar.C0);
        b2.c(zzmVar.D0);
        if (this.i.n().e(zzmVar.o0, o.k0)) {
            b2.a(zzmVar.G0);
        }
        b2.f(zzmVar.H0);
        if (b2.a()) {
            h().a(b2);
        }
        return b2;
    }

    @Override // com.google.android.gms.measurement.internal.z5
    public final y4 a() {
        return this.i.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(zzan zzanVar, String str) {
        e5 b2 = h().b(str);
        if (b2 == null || TextUtils.isEmpty(b2.u())) {
            this.i.b().B().a("No app data available; dropping event", str);
            return;
        }
        Boolean b3 = b(b2);
        if (b3 == null) {
            if (!"_ui".equals(zzanVar.o0)) {
                this.i.b().x().a("Could not find package. appId", w3.a(str));
            }
        } else if (!b3.booleanValue()) {
            this.i.b().u().a("App version does not match; dropping event. appId", w3.a(str));
            return;
        }
        a(zzanVar, new zzm(str, b2.n(), b2.u(), b2.v(), b2.w(), b2.x(), b2.y(), (String) null, b2.A(), false, b2.r(), b2.f(), 0L, 0, b2.g(), b2.h(), false, b2.o(), b2.i(), b2.z(), b2.j(), (!w9.a() || !this.i.n().e(b2.l(), o.N0)) ? null : b2.p()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(zzan zzanVar, zzm zzmVar) {
        List<zzv> list;
        List<zzv> list2;
        List<zzv> list3;
        List<String> list4;
        zzan zzanVar2 = zzanVar;
        a0.a(zzmVar);
        a0.b(zzmVar.o0);
        z();
        o();
        String str = zzmVar.o0;
        long j = zzanVar2.r0;
        if (k().a(zzanVar2, zzmVar)) {
            if (!zzmVar.v0) {
                c(zzmVar);
                return;
            }
            if (this.i.n().e(str, o.v0) && (list4 = zzmVar.I0) != null) {
                if (list4.contains(zzanVar2.o0)) {
                    Bundle zzb = zzanVar2.p0.zzb();
                    zzb.putLong("ga_safelisted", 1L);
                    zzanVar2 = new zzan(zzanVar2.o0, new zzam(zzb), zzanVar2.q0, zzanVar2.r0);
                } else {
                    this.i.b().B().a("Dropping non-safelisted event. appId, event name, origin", str, zzanVar2.o0, zzanVar2.q0);
                    return;
                }
            }
            h().A();
            try {
                d h = h();
                a0.b(str);
                h.g();
                h.t();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i < 0) {
                    h.b().x().a("Invalid time querying timed out conditional properties", w3.a(str), Long.valueOf(j));
                    list = Collections.emptyList();
                } else {
                    list = h.a("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzv zzvVar : list) {
                    if (zzvVar != null) {
                        this.i.b().B().a("User property timed out", zzvVar.o0, this.i.w().c(zzvVar.q0.p0), zzvVar.q0.zza());
                        if (zzvVar.u0 != null) {
                            b(new zzan(zzvVar.u0, j), zzmVar);
                        }
                        h().e(str, zzvVar.q0.p0);
                    }
                }
                d h2 = h();
                a0.b(str);
                h2.g();
                h2.t();
                if (i < 0) {
                    h2.b().x().a("Invalid time querying expired conditional properties", w3.a(str), Long.valueOf(j));
                    list2 = Collections.emptyList();
                } else {
                    list2 = h2.a("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                for (zzv zzvVar2 : list2) {
                    if (zzvVar2 != null) {
                        this.i.b().B().a("User property expired", zzvVar2.o0, this.i.w().c(zzvVar2.q0.p0), zzvVar2.q0.zza());
                        h().b(str, zzvVar2.q0.p0);
                        if (zzvVar2.y0 != null) {
                            arrayList.add(zzvVar2.y0);
                        }
                        h().e(str, zzvVar2.q0.p0);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    b(new zzan((zzan) obj, j), zzmVar);
                }
                d h3 = h();
                String str2 = zzanVar2.o0;
                a0.b(str);
                a0.b(str2);
                h3.g();
                h3.t();
                if (i < 0) {
                    h3.b().x().a("Invalid time querying triggered conditional properties", w3.a(str), h3.i().a(str2), Long.valueOf(j));
                    list3 = Collections.emptyList();
                } else {
                    list3 = h3.a("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(list3.size());
                for (zzv zzvVar3 : list3) {
                    if (zzvVar3 != null) {
                        zzkj zzkjVar = zzvVar3.q0;
                        t9 t9Var = new t9(zzvVar3.o0, zzvVar3.p0, zzkjVar.p0, j, zzkjVar.zza());
                        if (h().a(t9Var)) {
                            this.i.b().B().a("User property triggered", zzvVar3.o0, this.i.w().c(t9Var.f6647c), t9Var.e);
                        } else {
                            this.i.b().u().a("Too many active user properties, ignoring", w3.a(zzvVar3.o0), this.i.w().c(t9Var.f6647c), t9Var.e);
                        }
                        if (zzvVar3.w0 != null) {
                            arrayList2.add(zzvVar3.w0);
                        }
                        zzvVar3.q0 = new zzkj(t9Var);
                        zzvVar3.s0 = true;
                        h().a(zzvVar3);
                    }
                }
                b(zzanVar2, zzmVar);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    b(new zzan((zzan) obj2, j), zzmVar);
                }
                h().w();
            } finally {
                h().B();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:468:0x0d01, code lost:
        if (r6 != r11) goto L_0x0d03;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028e A[Catch: all -> 0x0f83, TRY_ENTER, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0295 A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a3 A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05cb A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x06a6 A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x07af A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x07bf A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x07d9 A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0b63 A[Catch: all -> 0x0f83, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0b76  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0b79 A[Catch: all -> 0x0f83, TRY_LEAVE, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0ba0 A[Catch: all -> 0x0dbd, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x0dbd, blocks: (B:376:0x0a2f, B:377:0x0a44, B:379:0x0a4a, B:397:0x0ad5, B:425:0x0ba0, B:435:0x0c3c, B:439:0x0c54, B:452:0x0c89, B:460:0x0ccf, B:462:0x0ce1, B:466:0x0cee, B:471:0x0d07, B:475:0x0d1e, B:477:0x0d4a, B:478:0x0d58, B:479:0x0d68, B:481:0x0d6e, B:482:0x0d7a, B:483:0x0d7e, B:484:0x0d88, B:486:0x0d94, B:487:0x0d9b, B:488:0x0da3, B:490:0x0da9), top: B:577:0x0a2f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d A[Catch: all -> 0x0135, SQLiteException -> 0x013b, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SQLiteException -> 0x013b, all -> 0x0135, blocks: (B:46:0x011d, B:57:0x015c, B:61:0x0177), top: B:583:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0f69 A[Catch: all -> 0x0f83, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0f7f A[Catch: all -> 0x0f83, TRY_ENTER, TryCatch #4 {all -> 0x0f83, blocks: (B:3:0x0009, B:23:0x0083, B:40:0x00e0, B:48:0x0130, B:71:0x01d2, B:78:0x020b, B:85:0x022b, B:94:0x0251, B:113:0x028e, B:114:0x0291, B:116:0x0295, B:122:0x02a3, B:123:0x02cc, B:126:0x02dc, B:129:0x0300, B:131:0x0337, B:137:0x034d, B:139:0x0357, B:141:0x037f, B:144:0x0395, B:151:0x03b7, B:154:0x03c1, B:157:0x03cb, B:173:0x03f6, B:176:0x0400, B:178:0x040e, B:179:0x042d, B:181:0x043d, B:182:0x0459, B:186:0x0466, B:189:0x0499, B:190:0x04c7, B:192:0x04fa, B:194:0x0500, B:197:0x050c, B:199:0x0541, B:200:0x055e, B:202:0x0564, B:204:0x0572, B:205:0x057a, B:208:0x0585, B:211:0x058c, B:213:0x0592, B:214:0x05b0, B:216:0x05cb, B:217:0x05d7, B:219:0x05dd, B:222:0x05f1, B:225:0x0604, B:228:0x060a, B:230:0x0616, B:232:0x0622, B:236:0x0645, B:240:0x0659, B:242:0x065f, B:245:0x066a, B:248:0x0673, B:251:0x0692, B:253:0x06a6, B:255:0x06b0, B:258:0x06c5, B:260:0x06d8, B:262:0x06e6, B:267:0x0701, B:269:0x070f, B:272:0x0722, B:274:0x0735, B:276:0x0743, B:278:0x0750, B:280:0x0766, B:282:0x0772, B:285:0x0785, B:287:0x0798, B:290:0x07af, B:292:0x07b9, B:294:0x07bf, B:295:0x07d9, B:297:0x07ec, B:298:0x0806, B:300:0x080f, B:301:0x0825, B:306:0x083b, B:308:0x0849, B:310:0x0854, B:311:0x085c, B:313:0x0865, B:315:0x086b, B:318:0x0877, B:320:0x0881, B:321:0x0886, B:323:0x088b, B:326:0x08a3, B:327:0x08ab, B:329:0x08b1, B:334:0x08c8, B:335:0x08d3, B:337:0x08d9, B:339:0x08eb, B:344:0x08f8, B:346:0x08fe, B:347:0x091b, B:348:0x0920, B:350:0x0932, B:351:0x093d, B:353:0x094f, B:355:0x096e, B:357:0x097c, B:359:0x0982, B:361:0x098c, B:362:0x09be, B:364:0x09c4, B:366:0x09d4, B:367:0x09d9, B:370:0x09df, B:371:0x09e2, B:373:0x09f4, B:374:0x09f7, B:381:0x0a60, B:383:0x0a7b, B:384:0x0a8c, B:386:0x0a90, B:388:0x0a9c, B:389:0x0aa6, B:391:0x0aaa, B:393:0x0ab2, B:394:0x0ac0, B:395:0x0acb, B:400:0x0b09, B:401:0x0b11, B:403:0x0b17, B:405:0x0b29, B:407:0x0b2d, B:409:0x0b3b, B:411:0x0b3f, B:413:0x0b49, B:415:0x0b4d, B:421:0x0b63, B:424:0x0b79, B:427:0x0bac, B:429:0x0bc2, B:431:0x0bef, B:432:0x0c15, B:442:0x0c5b, B:444:0x0c6c, B:446:0x0c70, B:448:0x0c74, B:450:0x0c78, B:451:0x0c84, B:454:0x0c8f, B:456:0x0cb0, B:457:0x0cb9, B:464:0x0ce5, B:495:0x0dc6, B:497:0x0dd8, B:498:0x0ddb, B:500:0x0ded, B:501:0x0e07, B:503:0x0e0d, B:505:0x0e17, B:506:0x0e1b, B:507:0x0e1e, B:513:0x0e2e, B:514:0x0e32, B:515:0x0e35, B:517:0x0e54, B:518:0x0e58, B:519:0x0e5b, B:520:0x0e62, B:522:0x0e68, B:524:0x0e7d, B:527:0x0e84, B:528:0x0e8c, B:530:0x0e98, B:531:0x0e9e, B:532:0x0eb7, B:533:0x0ec8, B:534:0x0edf, B:537:0x0ee7, B:538:0x0eec, B:539:0x0efc, B:541:0x0f16, B:542:0x0f2f, B:543:0x0f37, B:546:0x0f48, B:547:0x0f59, B:550:0x0f69, B:556:0x0f7f, B:557:0x0f82, B:54:0x0144), top: B:564:0x0009, inners: #13, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v126 */
    /* JADX WARN: Type inference failed for: r6v127, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v133, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v135, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v137, types: [com.google.android.gms.measurement.internal.y3] */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean a(java.lang.String r64, long r65) {
        /*
            Method dump skipped, instructions count: 3981
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.a(java.lang.String, long):boolean");
    }

    private final void b(zzbr.c.a aVar, zzbr.c.a aVar2) {
        a0.a("_e".equals(aVar.l()));
        k();
        zzbr.e a2 = p9.a((zzbr.c) aVar.u(), "_et");
        if (a2.p() && a2.q() > 0) {
            long q = a2.q();
            k();
            zzbr.e a3 = p9.a((zzbr.c) aVar2.u(), "_et");
            if (a3 != null && a3.q() > 0) {
                q += a3.q();
            }
            k();
            p9.a(aVar2, "_et", Long.valueOf(q));
            k();
            p9.a(aVar, "_fr", (Object) 1L);
        }
    }

    @WorkerThread
    private final Boolean b(e5 e5Var) {
        try {
            if (e5Var.v() != -2147483648L) {
                if (e5Var.v() == c.a(this.i.f()).b(e5Var.l(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = c.a(this.i.f()).b(e5Var.l(), 0).versionName;
                if (e5Var.u() != null && e5Var.u().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(zzkj zzkjVar, zzm zzmVar) {
        z();
        o();
        if (TextUtils.isEmpty(zzmVar.p0) && TextUtils.isEmpty(zzmVar.F0)) {
            return;
        }
        if (!zzmVar.v0) {
            c(zzmVar);
        } else if (!this.i.n().e(zzmVar.o0, o.k0)) {
            this.i.b().B().a("Removing user property", this.i.w().c(zzkjVar.p0));
            h().A();
            try {
                c(zzmVar);
                h().b(zzmVar.o0, zzkjVar.p0);
                h().w();
                this.i.b().B().a("User property removed", this.i.w().c(zzkjVar.p0));
            } finally {
            }
        } else if (!"_npa".equals(zzkjVar.p0) || zzmVar.G0 == null) {
            this.i.b().B().a("Removing user property", this.i.w().c(zzkjVar.p0));
            h().A();
            try {
                c(zzmVar);
                h().b(zzmVar.o0, zzkjVar.p0);
                h().w();
                this.i.b().B().a("User property removed", this.i.w().c(zzkjVar.p0));
            } finally {
            }
        } else {
            this.i.b().B().a("Falling back to manifest metadata value for ad personalization");
            a(new zzkj("_npa", this.i.l().b(), Long.valueOf(zzmVar.G0.booleanValue() ? 1L : 0L), s0.f10237c), zzmVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04b4 A[Catch: all -> 0x04df, TryCatch #4 {all -> 0x04df, blocks: (B:29:0x00b8, B:31:0x00c8, B:33:0x00d6, B:35:0x00e0, B:37:0x00e4, B:41:0x00f5, B:43:0x010d, B:45:0x0117, B:48:0x0121, B:50:0x0134, B:52:0x0140, B:54:0x0157, B:55:0x017f, B:57:0x0186, B:59:0x01c9, B:63:0x01df, B:67:0x01f5, B:69:0x0200, B:74:0x020f, B:76:0x0217, B:78:0x021d, B:82:0x022c, B:84:0x022f, B:87:0x0254, B:89:0x0259, B:92:0x0269, B:95:0x0279, B:98:0x028d, B:100:0x02b2, B:101:0x02c0, B:103:0x02f5, B:104:0x02f8, B:106:0x02fc, B:107:0x02ff, B:109:0x0320, B:112:0x033c, B:114:0x034f, B:116:0x0367, B:118:0x036f, B:120:0x0379, B:124:0x038d, B:125:0x0393, B:128:0x039b, B:132:0x03a6, B:134:0x03b9, B:136:0x03cc, B:138:0x03e4, B:140:0x03ea, B:141:0x03ef, B:143:0x03f5, B:146:0x0402, B:147:0x0407, B:150:0x041f, B:152:0x0454, B:153:0x0457, B:155:0x045b, B:156:0x045e, B:157:0x0471, B:159:0x0481, B:161:0x0499, B:162:0x04a0, B:163:0x04b4, B:165:0x04b8, B:166:0x04d0), top: B:180:0x00b8, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f5 A[Catch: all -> 0x04df, TryCatch #4 {all -> 0x04df, blocks: (B:29:0x00b8, B:31:0x00c8, B:33:0x00d6, B:35:0x00e0, B:37:0x00e4, B:41:0x00f5, B:43:0x010d, B:45:0x0117, B:48:0x0121, B:50:0x0134, B:52:0x0140, B:54:0x0157, B:55:0x017f, B:57:0x0186, B:59:0x01c9, B:63:0x01df, B:67:0x01f5, B:69:0x0200, B:74:0x020f, B:76:0x0217, B:78:0x021d, B:82:0x022c, B:84:0x022f, B:87:0x0254, B:89:0x0259, B:92:0x0269, B:95:0x0279, B:98:0x028d, B:100:0x02b2, B:101:0x02c0, B:103:0x02f5, B:104:0x02f8, B:106:0x02fc, B:107:0x02ff, B:109:0x0320, B:112:0x033c, B:114:0x034f, B:116:0x0367, B:118:0x036f, B:120:0x0379, B:124:0x038d, B:125:0x0393, B:128:0x039b, B:132:0x03a6, B:134:0x03b9, B:136:0x03cc, B:138:0x03e4, B:140:0x03ea, B:141:0x03ef, B:143:0x03f5, B:146:0x0402, B:147:0x0407, B:150:0x041f, B:152:0x0454, B:153:0x0457, B:155:0x045b, B:156:0x045e, B:157:0x0471, B:159:0x0481, B:161:0x0499, B:162:0x04a0, B:163:0x04b4, B:165:0x04b8, B:166:0x04d0), top: B:180:0x00b8, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022f A[Catch: all -> 0x04df, TryCatch #4 {all -> 0x04df, blocks: (B:29:0x00b8, B:31:0x00c8, B:33:0x00d6, B:35:0x00e0, B:37:0x00e4, B:41:0x00f5, B:43:0x010d, B:45:0x0117, B:48:0x0121, B:50:0x0134, B:52:0x0140, B:54:0x0157, B:55:0x017f, B:57:0x0186, B:59:0x01c9, B:63:0x01df, B:67:0x01f5, B:69:0x0200, B:74:0x020f, B:76:0x0217, B:78:0x021d, B:82:0x022c, B:84:0x022f, B:87:0x0254, B:89:0x0259, B:92:0x0269, B:95:0x0279, B:98:0x028d, B:100:0x02b2, B:101:0x02c0, B:103:0x02f5, B:104:0x02f8, B:106:0x02fc, B:107:0x02ff, B:109:0x0320, B:112:0x033c, B:114:0x034f, B:116:0x0367, B:118:0x036f, B:120:0x0379, B:124:0x038d, B:125:0x0393, B:128:0x039b, B:132:0x03a6, B:134:0x03b9, B:136:0x03cc, B:138:0x03e4, B:140:0x03ea, B:141:0x03ef, B:143:0x03f5, B:146:0x0402, B:147:0x0407, B:150:0x041f, B:152:0x0454, B:153:0x0457, B:155:0x045b, B:156:0x045e, B:157:0x0471, B:159:0x0481, B:161:0x0499, B:162:0x04a0, B:163:0x04b4, B:165:0x04b8, B:166:0x04d0), top: B:180:0x00b8, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0259 A[Catch: all -> 0x04df, TryCatch #4 {all -> 0x04df, blocks: (B:29:0x00b8, B:31:0x00c8, B:33:0x00d6, B:35:0x00e0, B:37:0x00e4, B:41:0x00f5, B:43:0x010d, B:45:0x0117, B:48:0x0121, B:50:0x0134, B:52:0x0140, B:54:0x0157, B:55:0x017f, B:57:0x0186, B:59:0x01c9, B:63:0x01df, B:67:0x01f5, B:69:0x0200, B:74:0x020f, B:76:0x0217, B:78:0x021d, B:82:0x022c, B:84:0x022f, B:87:0x0254, B:89:0x0259, B:92:0x0269, B:95:0x0279, B:98:0x028d, B:100:0x02b2, B:101:0x02c0, B:103:0x02f5, B:104:0x02f8, B:106:0x02fc, B:107:0x02ff, B:109:0x0320, B:112:0x033c, B:114:0x034f, B:116:0x0367, B:118:0x036f, B:120:0x0379, B:124:0x038d, B:125:0x0393, B:128:0x039b, B:132:0x03a6, B:134:0x03b9, B:136:0x03cc, B:138:0x03e4, B:140:0x03ea, B:141:0x03ef, B:143:0x03f5, B:146:0x0402, B:147:0x0407, B:150:0x041f, B:152:0x0454, B:153:0x0457, B:155:0x045b, B:156:0x045e, B:157:0x0471, B:159:0x0481, B:161:0x0499, B:162:0x04a0, B:163:0x04b4, B:165:0x04b8, B:166:0x04d0), top: B:180:0x00b8, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0279 A[Catch: all -> 0x04df, TRY_LEAVE, TryCatch #4 {all -> 0x04df, blocks: (B:29:0x00b8, B:31:0x00c8, B:33:0x00d6, B:35:0x00e0, B:37:0x00e4, B:41:0x00f5, B:43:0x010d, B:45:0x0117, B:48:0x0121, B:50:0x0134, B:52:0x0140, B:54:0x0157, B:55:0x017f, B:57:0x0186, B:59:0x01c9, B:63:0x01df, B:67:0x01f5, B:69:0x0200, B:74:0x020f, B:76:0x0217, B:78:0x021d, B:82:0x022c, B:84:0x022f, B:87:0x0254, B:89:0x0259, B:92:0x0269, B:95:0x0279, B:98:0x028d, B:100:0x02b2, B:101:0x02c0, B:103:0x02f5, B:104:0x02f8, B:106:0x02fc, B:107:0x02ff, B:109:0x0320, B:112:0x033c, B:114:0x034f, B:116:0x0367, B:118:0x036f, B:120:0x0379, B:124:0x038d, B:125:0x0393, B:128:0x039b, B:132:0x03a6, B:134:0x03b9, B:136:0x03cc, B:138:0x03e4, B:140:0x03ea, B:141:0x03ef, B:143:0x03f5, B:146:0x0402, B:147:0x0407, B:150:0x041f, B:152:0x0454, B:153:0x0457, B:155:0x045b, B:156:0x045e, B:157:0x0471, B:159:0x0481, B:161:0x0499, B:162:0x04a0, B:163:0x04b4, B:165:0x04b8, B:166:0x04d0), top: B:180:0x00b8, inners: #0, #2 }] */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.google.android.gms.measurement.internal.zzm r22) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.b(com.google.android.gms.measurement.internal.zzm):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(zzv zzvVar) {
        zzm a2 = a(zzvVar.o0);
        if (a2 != null) {
            b(zzvVar, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(zzv zzvVar, zzm zzmVar) {
        a0.a(zzvVar);
        a0.b(zzvVar.o0);
        a0.a(zzvVar.q0);
        a0.b(zzvVar.q0.p0);
        z();
        o();
        if (TextUtils.isEmpty(zzmVar.p0) && TextUtils.isEmpty(zzmVar.F0)) {
            return;
        }
        if (!zzmVar.v0) {
            c(zzmVar);
            return;
        }
        h().A();
        try {
            c(zzmVar);
            zzv d2 = h().d(zzvVar.o0, zzvVar.q0.p0);
            if (d2 != null) {
                this.i.b().B().a("Removing conditional user property", zzvVar.o0, this.i.w().c(zzvVar.q0.p0));
                h().e(zzvVar.o0, zzvVar.q0.p0);
                if (d2.s0) {
                    h().b(zzvVar.o0, zzvVar.q0.p0);
                }
                if (zzvVar.y0 != null) {
                    Bundle bundle = null;
                    if (zzvVar.y0.p0 != null) {
                        bundle = zzvVar.y0.p0.zzb();
                    }
                    b(this.i.v().a(zzvVar.o0, zzvVar.y0.o0, bundle, d2.p0, zzvVar.y0.r0, true, false), zzmVar);
                }
            } else {
                this.i.b().x().a("Conditional user property doesn't exist", w3.a(zzvVar.o0), this.i.w().c(zzvVar.q0.p0));
            }
            h().w();
        } finally {
            h().B();
        }
    }

    private static void a(zzbr.g.a aVar) {
        aVar.b(Long.MAX_VALUE).c(Long.MIN_VALUE);
        for (int i = 0; i < aVar.k(); i++) {
            zzbr.c b2 = aVar.b(i);
            if (b2.q() < aVar.o()) {
                aVar.b(b2.q());
            }
            if (b2.q() > aVar.p()) {
                aVar.c(b2.q());
            }
        }
    }

    @VisibleForTesting
    private final void a(zzbr.g.a aVar, long j, boolean z) {
        t9 t9Var;
        String str = z ? "_se" : "_lte";
        t9 c2 = h().c(aVar.s(), str);
        if (c2 == null || c2.e == null) {
            t9Var = new t9(aVar.s(), s0.f10237c, str, this.i.l().b(), Long.valueOf(j));
        } else {
            t9Var = new t9(aVar.s(), s0.f10237c, str, this.i.l().b(), Long.valueOf(((Long) c2.e).longValue() + j));
        }
        zzbr.j jVar = (zzbr.j) zzbr.j.x().a(str).a(this.i.l().b()).b(((Long) t9Var.e).longValue()).u();
        boolean z2 = false;
        int a2 = p9.a(aVar, str);
        if (a2 >= 0) {
            aVar.a(a2, jVar);
            z2 = true;
        }
        if (!z2) {
            aVar.a(jVar);
        }
        if (j > 0) {
            h().a(t9Var);
            this.i.b().B().a("Updated engagement user property. scope, value", z ? "session-scoped" : "lifetime", t9Var.e);
        }
    }

    private final boolean a(zzbr.c.a aVar, zzbr.c.a aVar2) {
        a0.a("_e".equals(aVar.l()));
        k();
        zzbr.e a2 = p9.a((zzbr.c) aVar.u(), "_sc");
        String str = null;
        String o = a2 == null ? null : a2.o();
        k();
        zzbr.e a3 = p9.a((zzbr.c) aVar2.u(), "_pc");
        if (a3 != null) {
            str = a3.o();
        }
        if (str == null || !str.equals(o)) {
            return false;
        }
        b(aVar, aVar2);
        return true;
    }

    @VisibleForTesting
    private static void a(zzbr.c.a aVar, @NonNull String str) {
        List<zzbr.e> zza = aVar.zza();
        for (int i = 0; i < zza.size(); i++) {
            if (str.equals(zza.get(i).zza())) {
                aVar.b(i);
                return;
            }
        }
    }

    @VisibleForTesting
    private static void a(zzbr.c.a aVar, int i, String str) {
        List<zzbr.e> zza = aVar.zza();
        for (int i2 = 0; i2 < zza.size(); i2++) {
            if ("_err".equals(zza.get(i2).zza())) {
                return;
            }
        }
        aVar.a((zzbr.e) zzbr.e.v().a("_err").a(Long.valueOf(i).longValue()).u()).a((zzbr.e) zzbr.e.v().a("_ev").b(str).u());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0158, code lost:
        r8.i.o().g.a(r8.i.l().b());
     */
    /* JADX WARN: Finally extract failed */
    @com.google.android.gms.common.util.VisibleForTesting
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.a(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    @WorkerThread
    private final void a(e5 e5Var) {
        z();
        if (!TextUtils.isEmpty(e5Var.n()) || !TextUtils.isEmpty(e5Var.o())) {
            ga n = this.i.n();
            Uri.Builder builder = new Uri.Builder();
            String n2 = e5Var.n();
            if (TextUtils.isEmpty(n2)) {
                n2 = e5Var.o();
            }
            b.b.a aVar = null;
            Uri.Builder encodedAuthority = builder.scheme(o.l.a(null)).encodedAuthority(o.m.a(null));
            String valueOf = String.valueOf(n2);
            encodedAuthority.path(valueOf.length() != 0 ? "config/app/".concat(valueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", e5Var.m()).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", String.valueOf(n.n()));
            String uri = builder.build().toString();
            try {
                URL url = new URL(uri);
                this.i.b().C().a("Fetching remote configuration", e5Var.l());
                p0.b a2 = e().a(e5Var.l());
                String b2 = e().b(e5Var.l());
                if (a2 != null && !TextUtils.isEmpty(b2)) {
                    aVar = new b.b.a();
                    aVar.put(HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE, b2);
                }
                this.q = true;
                a4 g = g();
                String l = e5Var.l();
                m9 m9Var = new m9(this);
                g.g();
                g.t();
                a0.a(url);
                a0.a(m9Var);
                g.a().b(new f4(g, l, url, null, aVar, m9Var));
            } catch (MalformedURLException unused) {
                this.i.b().u().a("Failed to parse config URL. Not fetching. appId", w3.a(e5Var.l()), uri);
            }
        } else {
            a(e5Var.l(), 204, null, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
        r6.i.o().g.a(r6.i.l().b());
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013a A[Catch: all -> 0x018d, TryCatch #2 {all -> 0x0196, blocks: (B:4:0x000c, B:5:0x000e, B:43:0x00f6, B:50:0x0117, B:64:0x0180, B:6:0x0029, B:15:0x0045, B:20:0x0061, B:27:0x00b0, B:28:0x00c5, B:31:0x00cd, B:34:0x00d9, B:36:0x00df, B:41:0x00ec, B:46:0x0103, B:48:0x010d, B:53:0x0124, B:55:0x013a, B:56:0x014a, B:57:0x0162, B:59:0x016c, B:61:0x0172, B:62:0x0176, B:63:0x0179), top: B:70:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a A[Catch: all -> 0x018d, TryCatch #2 {all -> 0x0196, blocks: (B:4:0x000c, B:5:0x000e, B:43:0x00f6, B:50:0x0117, B:64:0x0180, B:6:0x0029, B:15:0x0045, B:20:0x0061, B:27:0x00b0, B:28:0x00c5, B:31:0x00cd, B:34:0x00d9, B:36:0x00df, B:41:0x00ec, B:46:0x0103, B:48:0x010d, B:53:0x0124, B:55:0x013a, B:56:0x014a, B:57:0x0162, B:59:0x016c, B:61:0x0172, B:62:0x0176, B:63:0x0179), top: B:70:0x000c }] */
    @com.google.android.gms.common.util.VisibleForTesting
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(Runnable runnable) {
        z();
        if (this.n == null) {
            this.n = new ArrayList();
        }
        this.n.add(runnable);
    }

    @VisibleForTesting
    @WorkerThread
    private final int a(FileChannel fileChannel) {
        z();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.i.b().u().a("Bad channel to read from");
            return 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int read = fileChannel.read(allocate);
            if (read != 4) {
                if (read != -1) {
                    this.i.b().x().a("Unexpected data length. Bytes read", Integer.valueOf(read));
                }
                return 0;
            }
            allocate.flip();
            return allocate.getInt();
        } catch (IOException e) {
            this.i.b().u().a("Failed to read from channel", e);
            return 0;
        }
    }

    @VisibleForTesting
    @WorkerThread
    private final boolean a(int i, FileChannel fileChannel) {
        z();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.i.b().u().a("Bad channel to read from");
            return false;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(i);
        allocate.flip();
        try {
            fileChannel.truncate(0L);
            fileChannel.write(allocate);
            fileChannel.force(true);
            if (fileChannel.size() != 4) {
                this.i.b().u().a("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e) {
            this.i.b().u().a("Failed to write to channel", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    public final void a(zzm zzmVar) {
        if (this.v != null) {
            this.w = new ArrayList();
            this.w.addAll(this.v);
        }
        d h = h();
        String str = zzmVar.o0;
        a0.b(str);
        h.g();
        h.t();
        try {
            SQLiteDatabase x = h.x();
            String[] strArr = {str};
            int delete = x.delete("apps", "app_id=?", strArr) + 0 + x.delete("events", "app_id=?", strArr) + x.delete("user_attributes", "app_id=?", strArr) + x.delete("conditional_properties", "app_id=?", strArr) + x.delete("raw_events", "app_id=?", strArr) + x.delete("raw_events_metadata", "app_id=?", strArr) + x.delete("queue", "app_id=?", strArr) + x.delete("audience_filter_values", "app_id=?", strArr) + x.delete("main_event_params", "app_id=?", strArr);
            if (delete > 0) {
                h.b().C().a("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            h.b().u().a("Error resetting analytics data. appId, error", w3.a(str), e);
        }
        if (!f9.a() || !this.i.n().a(o.S0)) {
            zzm a2 = a(this.i.f(), zzmVar.o0, zzmVar.p0, zzmVar.v0, zzmVar.C0, zzmVar.D0, zzmVar.A0, zzmVar.F0, zzmVar.J0);
            if (zzmVar.v0) {
                b(a2);
            }
        } else if (zzmVar.v0) {
            b(zzmVar);
        }
    }

    private final zzm a(Context context, String str, String str2, boolean z, boolean z2, boolean z3, long j, String str3, String str4) {
        String str5;
        String str6;
        int i;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            this.i.b().u().a("PackageManager is null, can not log app install information");
            return null;
        }
        try {
            str5 = packageManager.getInstallerPackageName(str);
        } catch (IllegalArgumentException unused) {
            this.i.b().u().a("Error retrieving installer package name. appId", w3.a(str));
            str5 = "Unknown";
        }
        if (str5 == null) {
            str5 = "manual_install";
        } else if ("com.android.vending".equals(str5)) {
            str5 = "";
        }
        try {
            PackageInfo b2 = c.a(context).b(str, 0);
            if (b2 != null) {
                CharSequence b3 = c.a(context).b(str);
                if (!TextUtils.isEmpty(b3)) {
                    b3.toString();
                }
                str6 = b2.versionName;
                i = b2.versionCode;
            } else {
                str6 = "Unknown";
                i = Integer.MIN_VALUE;
            }
            this.i.q();
            long j2 = 0;
            if (this.i.n().i(str)) {
                j2 = j;
            }
            return new zzm(str, str2, str6, i, str5, this.i.n().n(), this.i.v().a(context, str), (String) null, z, false, "", 0L, j2, 0, z2, z3, false, str3, (Boolean) null, 0L, (List<String>) null, (!w9.a() || !this.i.n().e(str, o.N0)) ? null : str4);
        } catch (PackageManager.NameNotFoundException unused2) {
            this.i.b().u().a("Error retrieving newly installed package info. appId, appName", w3.a(str), "Unknown");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(zzkj zzkjVar, zzm zzmVar) {
        k a2;
        z();
        o();
        if (TextUtils.isEmpty(zzmVar.p0) && TextUtils.isEmpty(zzmVar.F0)) {
            return;
        }
        if (!zzmVar.v0) {
            c(zzmVar);
            return;
        }
        int b2 = this.i.v().b(zzkjVar.p0);
        if (b2 != 0) {
            this.i.v();
            String a3 = s9.a(zzkjVar.p0, 24, true);
            String str = zzkjVar.p0;
            this.i.v().a(zzmVar.o0, b2, "_ev", a3, str != null ? str.length() : 0);
            return;
        }
        int b3 = this.i.v().b(zzkjVar.p0, zzkjVar.zza());
        if (b3 != 0) {
            this.i.v();
            String a4 = s9.a(zzkjVar.p0, 24, true);
            Object zza = zzkjVar.zza();
            this.i.v().a(zzmVar.o0, b3, "_ev", a4, (zza == null || (!(zza instanceof String) && !(zza instanceof CharSequence))) ? 0 : String.valueOf(zza).length());
            return;
        }
        Object c2 = this.i.v().c(zzkjVar.p0, zzkjVar.zza());
        if (c2 != null) {
            if ("_sid".equals(zzkjVar.p0) && this.i.n().m(zzmVar.o0)) {
                long j = zzkjVar.q0;
                String str2 = zzkjVar.u0;
                long j2 = 0;
                t9 c3 = h().c(zzmVar.o0, "_sno");
                if (c3 != null) {
                    Object obj = c3.e;
                    if (obj instanceof Long) {
                        j2 = ((Long) obj).longValue();
                        a(new zzkj("_sno", j, Long.valueOf(j2 + 1), str2), zzmVar);
                    }
                }
                if (c3 != null) {
                    this.i.b().x().a("Retrieved last session number from database does not contain a valid (long) value", c3.e);
                }
                if (this.i.n().e(zzmVar.o0, o.d0) && (a2 = h().a(zzmVar.o0, "_s")) != null) {
                    j2 = a2.f6527c;
                    this.i.b().C().a("Backfill the session number. Last used session number", Long.valueOf(j2));
                }
                a(new zzkj("_sno", j, Long.valueOf(j2 + 1), str2), zzmVar);
            }
            t9 t9Var = new t9(zzmVar.o0, zzkjVar.u0, zzkjVar.p0, zzkjVar.q0, c2);
            this.i.b().B().a("Setting user property", this.i.w().c(t9Var.f6647c), c2);
            h().A();
            try {
                c(zzmVar);
                boolean a5 = h().a(t9Var);
                h().w();
                if (a5) {
                    this.i.b().B().a("User property set", this.i.w().c(t9Var.f6647c), t9Var.e);
                } else {
                    this.i.b().u().a("Too many unique user properties are set. Ignoring user property", this.i.w().c(t9Var.f6647c), t9Var.e);
                    this.i.v().a(zzmVar.o0, 9, (String) null, (String) null, 0);
                }
            } finally {
                h().B();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(h9 h9Var) {
        this.o++;
    }

    @WorkerThread
    private final zzm a(String str) {
        e5 b2 = h().b(str);
        if (b2 == null || TextUtils.isEmpty(b2.u())) {
            this.i.b().B().a("No app data available; dropping", str);
            return null;
        }
        Boolean b3 = b(b2);
        if (b3 == null || b3.booleanValue()) {
            return new zzm(str, b2.n(), b2.u(), b2.v(), b2.w(), b2.x(), b2.y(), (String) null, b2.A(), false, b2.r(), b2.f(), 0L, 0, b2.g(), b2.h(), false, b2.o(), b2.i(), b2.z(), b2.j(), (!w9.a() || !this.i.n().e(str, o.N0)) ? null : b2.p());
        }
        this.i.b().u().a("App version does not match; dropping. appId", w3.a(str));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(zzv zzvVar) {
        zzm a2 = a(zzvVar.o0);
        if (a2 != null) {
            a(zzvVar, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(zzv zzvVar, zzm zzmVar) {
        a0.a(zzvVar);
        a0.b(zzvVar.o0);
        a0.a(zzvVar.p0);
        a0.a(zzvVar.q0);
        a0.b(zzvVar.q0.p0);
        z();
        o();
        if (TextUtils.isEmpty(zzmVar.p0) && TextUtils.isEmpty(zzmVar.F0)) {
            return;
        }
        if (!zzmVar.v0) {
            c(zzmVar);
            return;
        }
        zzv zzvVar2 = new zzv(zzvVar);
        boolean z = false;
        zzvVar2.s0 = false;
        h().A();
        try {
            zzv d2 = h().d(zzvVar2.o0, zzvVar2.q0.p0);
            if (d2 != null && !d2.p0.equals(zzvVar2.p0)) {
                this.i.b().x().a("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.i.w().c(zzvVar2.q0.p0), zzvVar2.p0, d2.p0);
            }
            if (d2 != null && d2.s0) {
                zzvVar2.p0 = d2.p0;
                zzvVar2.r0 = d2.r0;
                zzvVar2.v0 = d2.v0;
                zzvVar2.t0 = d2.t0;
                zzvVar2.w0 = d2.w0;
                zzvVar2.s0 = d2.s0;
                zzvVar2.q0 = new zzkj(zzvVar2.q0.p0, d2.q0.q0, zzvVar2.q0.zza(), d2.q0.u0);
            } else if (TextUtils.isEmpty(zzvVar2.t0)) {
                zzvVar2.q0 = new zzkj(zzvVar2.q0.p0, zzvVar2.r0, zzvVar2.q0.zza(), zzvVar2.q0.u0);
                zzvVar2.s0 = true;
                z = true;
            }
            if (zzvVar2.s0) {
                zzkj zzkjVar = zzvVar2.q0;
                t9 t9Var = new t9(zzvVar2.o0, zzvVar2.p0, zzkjVar.p0, zzkjVar.q0, zzkjVar.zza());
                if (h().a(t9Var)) {
                    this.i.b().B().a("User property updated immediately", zzvVar2.o0, this.i.w().c(t9Var.f6647c), t9Var.e);
                } else {
                    this.i.b().u().a("(2)Too many active user properties, ignoring", w3.a(zzvVar2.o0), this.i.w().c(t9Var.f6647c), t9Var.e);
                }
                if (z && zzvVar2.w0 != null) {
                    b(new zzan(zzvVar2.w0, zzvVar2.r0), zzmVar);
                }
            }
            if (h().a(zzvVar2)) {
                this.i.b().B().a("Conditional property added", zzvVar2.o0, this.i.w().c(zzvVar2.q0.p0), zzvVar2.q0.zza());
            } else {
                this.i.b().u().a("Too many conditional properties, ignoring", w3.a(zzvVar2.o0), this.i.w().c(zzvVar2.q0.p0), zzvVar2.q0.zza());
            }
            h().w();
        } finally {
            h().B();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.android.gms.measurement.internal.e5 a(com.google.android.gms.measurement.internal.zzm r9, com.google.android.gms.measurement.internal.e5 r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.a(com.google.android.gms.measurement.internal.zzm, com.google.android.gms.measurement.internal.e5, java.lang.String):com.google.android.gms.measurement.internal.e5");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(boolean z) {
        C();
    }
}
