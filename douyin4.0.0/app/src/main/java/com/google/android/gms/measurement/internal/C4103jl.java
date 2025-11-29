package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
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
import androidx.p013b.ArrayMap;
import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3550ed;
import com.google.android.gms.internal.measurement.C3446ap;
import com.google.android.gms.internal.measurement.C3697jf;
import com.google.android.gms.internal.measurement.C3702jk;
import com.google.android.gms.internal.measurement.C3714jw;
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
import kotlinx.coroutines.C7025as;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jl */
/* loaded from: classes.dex */
public class C4103jl implements AbstractC4009fz {

    /* renamed from: a */
    private static volatile C4103jl f23323a;

    /* renamed from: b */
    private C3978ev f23324b;

    /* renamed from: c */
    private C3957ea f23325c;

    /* renamed from: d */
    private C3929d f23326d;

    /* renamed from: e */
    private C3965ei f23327e;

    /* renamed from: f */
    private C4098jg f23328f;

    /* renamed from: g */
    private C4116jx f23329g;

    /* renamed from: h */
    private final C4108jp f23330h;

    /* renamed from: i */
    private C4049hl f23331i;

    /* renamed from: j */
    private final C3985fb f23332j;

    /* renamed from: k */
    private boolean f23333k;

    /* renamed from: l */
    private boolean f23334l;

    /* renamed from: m */
    private boolean f23335m;
    @VisibleForTesting

    /* renamed from: n */
    private long f23336n;

    /* renamed from: o */
    private List<Runnable> f23337o;

    /* renamed from: p */
    private int f23338p;

    /* renamed from: q */
    private int f23339q;

    /* renamed from: r */
    private boolean f23340r;

    /* renamed from: s */
    private boolean f23341s;

    /* renamed from: t */
    private boolean f23342t;

    /* renamed from: u */
    private FileLock f23343u;

    /* renamed from: v */
    private FileChannel f23344v;

    /* renamed from: w */
    private List<Long> f23345w;

    /* renamed from: x */
    private List<Long> f23346x;

    /* renamed from: y */
    private long f23347y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.measurement.internal.jl$a */
    /* loaded from: classes.dex */
    public class C4104a implements AbstractC3983f {

        /* renamed from: a */
        zzbr.C3823g f23348a;

        /* renamed from: b */
        List<Long> f23349b;

        /* renamed from: c */
        List<zzbr.C3815c> f23350c;

        /* renamed from: d */
        private long f23351d;

        private C4104a() {
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC3983f
        /* renamed from: a */
        public final void mo18543a(zzbr.C3823g gVar) {
            C3156aa.m21635a(gVar);
            this.f23348a = gVar;
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC3983f
        /* renamed from: a */
        public final boolean mo18545a(long j, zzbr.C3815c cVar) {
            C3156aa.m21635a(cVar);
            if (this.f23350c == null) {
                this.f23350c = new ArrayList();
            }
            if (this.f23349b == null) {
                this.f23349b = new ArrayList();
            }
            if (this.f23350c.size() > 0 && m18544a(this.f23350c.get(0)) != m18544a(cVar)) {
                return false;
            }
            long am = this.f23351d + cVar.mo20481am();
            if (am >= Math.max(0, C4132o.f23506l.m19067a(null).intValue())) {
                return false;
            }
            this.f23351d = am;
            this.f23350c.add(cVar);
            this.f23349b.add(Long.valueOf(j));
            return this.f23350c.size() < Math.max(1, C4132o.f23507m.m19067a(null).intValue());
        }

        /* renamed from: a */
        private static long m18544a(zzbr.C3815c cVar) {
            return ((cVar.m19683e() / 1000) / 60) / 60;
        }

        /* synthetic */ C4104a(C4103jl jlVar, RunnableC4102jk jkVar) {
            this();
        }
    }

    /* renamed from: a */
    public static C4103jl m18599a(Context context) {
        C3156aa.m21635a(context);
        C3156aa.m21635a(context.getApplicationContext());
        if (f23323a == null) {
            synchronized (C4103jl.class) {
                if (f23323a == null) {
                    f23323a = new C4103jl(new C4109jq(context));
                }
            }
        }
        return f23323a;
    }

    private C4103jl(C4109jq jqVar) {
        this(jqVar, null);
    }

    private C4103jl(C4109jq jqVar, C3985fb fbVar) {
        this.f23333k = false;
        C3156aa.m21635a(jqVar);
        this.f23332j = C3985fb.m18923a(jqVar.f23358a, (zzv) null);
        this.f23347y = -1L;
        C4108jp jpVar = new C4108jp(this);
        jpVar.m18606x();
        this.f23330h = jpVar;
        C3957ea eaVar = new C3957ea(this);
        eaVar.m18606x();
        this.f23325c = eaVar;
        C3978ev evVar = new C3978ev(this);
        evVar.m18606x();
        this.f23324b = evVar;
        this.f23332j.mo18275D_().m18946a(new RunnableC4102jk(this, jqVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m18589a(C4109jq jqVar) {
        this.f23332j.mo18275D_().mo18251j();
        C3929d dVar = new C3929d(this);
        dVar.m18606x();
        this.f23326d = dVar;
        this.f23332j.m18914b().m18418a(this.f23324b);
        C4116jx jxVar = new C4116jx(this);
        jxVar.m18606x();
        this.f23329g = jxVar;
        C4049hl hlVar = new C4049hl(this);
        hlVar.m18606x();
        this.f23331i = hlVar;
        C4098jg jgVar = new C4098jg(this);
        jgVar.m18606x();
        this.f23328f = jgVar;
        this.f23327e = new C3965ei(this);
        if (this.f23338p != this.f23339q) {
            this.f23332j.mo18276C_().m19035I_().m19012a("Not all upload components initialized", Integer.valueOf(this.f23338p), Integer.valueOf(this.f23339q));
        }
        this.f23333k = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18602a() {
        this.f23332j.mo18275D_().mo18251j();
        m18562e().m19081r_();
        if (this.f23332j.m18911c().f22856c.m18983a() == 0) {
            this.f23332j.m18911c().f22856c.m18982a(this.f23332j.mo18249l().mo21031a());
        }
        m18546z();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final C4125kf mo18247z_() {
        return this.f23332j.mo18247z_();
    }

    /* renamed from: b */
    public final C4126kg m18575b() {
        return this.f23332j.m18914b();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final C3952dw mo18276C_() {
        return this.f23332j.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final C3981ey mo18275D_() {
        return this.f23332j.mo18275D_();
    }

    /* renamed from: c */
    public final C3978ev m18566c() {
        m18572b(this.f23324b);
        return this.f23324b;
    }

    /* renamed from: d */
    public final C3957ea m18564d() {
        m18572b(this.f23325c);
        return this.f23325c;
    }

    /* renamed from: e */
    public final C3929d m18562e() {
        m18572b(this.f23326d);
        return this.f23326d;
    }

    /* renamed from: u */
    private final C3965ei m18551u() {
        C3965ei eiVar = this.f23327e;
        if (eiVar != null) {
            return eiVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    /* renamed from: v */
    private final C4098jg m18550v() {
        m18572b(this.f23328f);
        return this.f23328f;
    }

    /* renamed from: f */
    public final C4116jx m18561f() {
        m18572b(this.f23329g);
        return this.f23329g;
    }

    /* renamed from: g */
    public final C4049hl m18560g() {
        m18572b(this.f23331i);
        return this.f23331i;
    }

    /* renamed from: h */
    public final C4108jp m18559h() {
        m18572b(this.f23330h);
        return this.f23330h;
    }

    /* renamed from: i */
    public final C3950du m18558i() {
        return this.f23332j.m18904j();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final Context mo18272G_() {
        return this.f23332j.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final AbstractC3319f mo18249l() {
        return this.f23332j.mo18249l();
    }

    /* renamed from: j */
    public final C4111js m18557j() {
        return this.f23332j.m18905i();
    }

    @WorkerThread
    /* renamed from: w */
    private final void m18549w() {
        this.f23332j.mo18275D_().mo18251j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final void m18556k() {
        if (!this.f23333k) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* renamed from: b */
    private static void m18572b(AbstractC4099jh jhVar) {
        if (jhVar == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!jhVar.m18608v()) {
            String valueOf = String.valueOf(jhVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: x */
    private final long m18548x() {
        long a = this.f23332j.mo18249l().mo21031a();
        C3967ek c = this.f23332j.m18911c();
        c.m18804A();
        c.mo18251j();
        long a2 = c.f22860g.m18983a();
        if (a2 == 0) {
            a2 = 1 + c.mo18274E_().m18458d().nextInt(TimeConstants.f12256e);
            c.f22860g.m18982a(a2);
        }
        return ((((a + a2) / 1000) / 60) / 60) / 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18587a(zzan zzanVar, String str) {
        C3988fe b = m18562e().m19109b(str);
        if (b == null || TextUtils.isEmpty(b.m18845l())) {
            this.f23332j.mo18276C_().m19017w().m19013a("No app data available; dropping event", str);
            return;
        }
        Boolean b2 = m18573b(b);
        if (b2 == null) {
            if (!"_ui".equals(zzanVar.f23534a)) {
                this.f23332j.mo18276C_().m19021e().m19013a("Could not find package. appId", C3952dw.m19028a(str));
            }
        } else if (!b2.booleanValue()) {
            this.f23332j.mo18276C_().m19035I_().m19013a("App version does not match; dropping event. appId", C3952dw.m19028a(str));
            return;
        }
        m18588a(zzanVar, new zzm(str, b.m18864e(), b.m18845l(), b.m18843m(), b.m18841n(), b.m18839o(), b.m18837p(), (String) null, b.m18834r(), false, b.m18852i(), b.m18886E(), 0L, 0, b.m18885F(), b.m18884G(), false, b.m18861f(), b.m18883H(), b.m18835q(), b.m18882I(), (!C3714jw.m19983b() || !this.f23332j.m18914b().m18403e(b.m18871c(), C4132o.f23454aI)) ? null : b.m18858g()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18588a(zzan zzanVar, zzm zzmVar) {
        List<zzv> list;
        List<zzv> list2;
        List<zzv> list3;
        zzan zzanVar2 = zzanVar;
        C3156aa.m21635a(zzmVar);
        C3156aa.m21633a(zzmVar.f23546a);
        m18549w();
        m18556k();
        String str = zzmVar.f23546a;
        long j = zzanVar2.f23537d;
        if (m18559h().m18531a(zzanVar2, zzmVar)) {
            if (!zzmVar.f23553h) {
                m18565c(zzmVar);
                return;
            }
            if (this.f23332j.m18914b().m18403e(str, C4132o.f23487ar) && zzmVar.f23566u != null) {
                if (zzmVar.f23566u.contains(zzanVar2.f23534a)) {
                    Bundle b = zzanVar2.f23535b.m18243b();
                    b.putLong("ga_safelisted", 1L);
                    zzanVar2 = new zzan(zzanVar2.f23534a, new zzam(b), zzanVar2.f23536c, zzanVar2.f23537d);
                } else {
                    this.f23332j.mo18276C_().m19017w().m19011a("Dropping non-safelisted event. appId, event name, origin", str, zzanVar2.f23534a, zzanVar2.f23536c);
                    return;
                }
            }
            m18562e().m19110b();
            try {
                C3929d e = m18562e();
                C3156aa.m21633a(str);
                e.mo18251j();
                e.m18607w();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i < 0) {
                    e.mo18276C_().m19021e().m19012a("Invalid time querying timed out conditional properties", C3952dw.m19028a(str), Long.valueOf(j));
                    list = Collections.emptyList();
                } else {
                    list = e.m19113a("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzv zzvVar : list) {
                    if (zzvVar != null) {
                        this.f23332j.mo18276C_().m19017w().m19011a("User property timed out", zzvVar.f23568a, this.f23332j.m18904j().m19037c(zzvVar.f23570c.f23538a), zzvVar.f23570c.m18239a());
                        if (zzvVar.f23574g != null) {
                            m18571b(new zzan(zzvVar.f23574g, j), zzmVar);
                        }
                        m18562e().m19096e(str, zzvVar.f23570c.f23538a);
                    }
                }
                C3929d e2 = m18562e();
                C3156aa.m21633a(str);
                e2.mo18251j();
                e2.m18607w();
                if (i < 0) {
                    e2.mo18276C_().m19021e().m19012a("Invalid time querying expired conditional properties", C3952dw.m19028a(str), Long.valueOf(j));
                    list2 = Collections.emptyList();
                } else {
                    list2 = e2.m19113a("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                for (zzv zzvVar2 : list2) {
                    if (zzvVar2 != null) {
                        this.f23332j.mo18276C_().m19017w().m19011a("User property expired", zzvVar2.f23568a, this.f23332j.m18904j().m19037c(zzvVar2.f23570c.f23538a), zzvVar2.f23570c.m18239a());
                        m18562e().m19108b(str, zzvVar2.f23570c.f23538a);
                        if (zzvVar2.f23578k != null) {
                            arrayList.add(zzvVar2.f23578k);
                        }
                        m18562e().m19096e(str, zzvVar2.f23570c.f23538a);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    m18571b(new zzan((zzan) obj, j), zzmVar);
                }
                C3929d e3 = m18562e();
                String str2 = zzanVar2.f23534a;
                C3156aa.m21633a(str);
                C3156aa.m21633a(str2);
                e3.mo18251j();
                e3.m18607w();
                if (i < 0) {
                    e3.mo18276C_().m19021e().m19011a("Invalid time querying triggered conditional properties", C3952dw.m19028a(str), e3.mo18273F_().m19041a(str2), Long.valueOf(j));
                    list3 = Collections.emptyList();
                } else {
                    list3 = e3.m19113a("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList3 = new ArrayList(list3.size());
                for (zzv zzvVar3 : list3) {
                    if (zzvVar3 != null) {
                        zzkj zzkjVar = zzvVar3.f23570c;
                        C4112jt jtVar = new C4112jt(zzvVar3.f23568a, zzvVar3.f23569b, zzkjVar.f23538a, j, zzkjVar.m18239a());
                        if (m18562e().m19126a(jtVar)) {
                            this.f23332j.mo18276C_().m19017w().m19011a("User property triggered", zzvVar3.f23568a, this.f23332j.m18904j().m19037c(jtVar.f23366c), jtVar.f23368e);
                        } else {
                            this.f23332j.mo18276C_().m19035I_().m19011a("Too many active user properties, ignoring", C3952dw.m19028a(zzvVar3.f23568a), this.f23332j.m18904j().m19037c(jtVar.f23366c), jtVar.f23368e);
                        }
                        if (zzvVar3.f23576i != null) {
                            arrayList3.add(zzvVar3.f23576i);
                        }
                        zzvVar3.f23570c = new zzkj(jtVar);
                        zzvVar3.f23572e = true;
                        m18562e().m19123a(zzvVar3);
                    }
                }
                m18571b(zzanVar2, zzmVar);
                ArrayList arrayList4 = arrayList3;
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    m18571b(new zzan((zzan) obj2, j), zzmVar);
                }
                m18562e().m19104c();
            } finally {
                m18562e().m19085p_();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:53|(1:55)(1:56)|57|(3:62|77|(1:79))|63|254|64|65|250|66|67|256|68|76|77|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x023e, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0240, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0242, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0248, code lost:
        r6.mo18276C_().m19035I_().m19012a("Error pruning currencies. appId", com.google.android.gms.measurement.internal.C3952dw.m19028a(r15), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x085c A[Catch: all -> 0x08d1, TryCatch #0 {all -> 0x08d1, blocks: (B:31:0x0104, B:33:0x0111, B:37:0x0122, B:39:0x0134, B:41:0x014d, B:46:0x0168, B:47:0x016d, B:48:0x018b, B:49:0x0197, B:51:0x019d, B:53:0x01ab, B:55:0x01bb, B:56:0x01c0, B:57:0x01c5, B:59:0x01d0, B:62:0x01d7, B:63:0x0208, B:64:0x0223, B:66:0x0230, B:68:0x0238, B:75:0x0248, B:76:0x0259, B:77:0x0274, B:79:0x027e, B:84:0x02bb, B:87:0x02ca, B:89:0x030a, B:91:0x030f, B:92:0x0328, B:96:0x0339, B:98:0x034f, B:100:0x0354, B:101:0x036f, B:106:0x0393, B:110:0x03b9, B:111:0x03d2, B:115:0x03e2, B:117:0x0401, B:118:0x041f, B:120:0x0429, B:122:0x0437, B:124:0x0445, B:126:0x044b, B:127:0x0458, B:129:0x0462, B:131:0x0472, B:133:0x0480, B:134:0x048b, B:136:0x0497, B:137:0x04ae, B:139:0x04d2, B:142:0x04e2, B:145:0x051e, B:146:0x0538, B:147:0x0546, B:149:0x0580, B:150:0x0585, B:152:0x058d, B:153:0x0592, B:155:0x059a, B:156:0x059f, B:158:0x05a8, B:159:0x05ae, B:161:0x05bb, B:162:0x05c0, B:164:0x05ce, B:166:0x05d8, B:168:0x05e0, B:169:0x05e6, B:171:0x05ee, B:172:0x05f3, B:174:0x05fb, B:175:0x0600, B:177:0x0615, B:179:0x061f, B:180:0x0622, B:182:0x0630, B:184:0x063a, B:186:0x063e, B:188:0x0649, B:189:0x0655, B:191:0x0667, B:193:0x066b, B:195:0x067d, B:196:0x0697, B:198:0x069d, B:199:0x06b4, B:200:0x06b7, B:202:0x06ff, B:204:0x0705, B:206:0x070f, B:207:0x0712, B:209:0x071e, B:210:0x0785, B:212:0x078f, B:213:0x0796, B:215:0x07a0, B:216:0x07a7, B:217:0x07b2, B:219:0x07b8, B:221:0x07e9, B:222:0x07f9, B:224:0x0801, B:225:0x0807, B:227:0x080d, B:230:0x081c, B:232:0x0841, B:236:0x0856, B:238:0x085c, B:240:0x0860, B:241:0x0878, B:243:0x088c), top: B:249:0x0104, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x088c A[Catch: all -> 0x08d1, TRY_LEAVE, TryCatch #0 {all -> 0x08d1, blocks: (B:31:0x0104, B:33:0x0111, B:37:0x0122, B:39:0x0134, B:41:0x014d, B:46:0x0168, B:47:0x016d, B:48:0x018b, B:49:0x0197, B:51:0x019d, B:53:0x01ab, B:55:0x01bb, B:56:0x01c0, B:57:0x01c5, B:59:0x01d0, B:62:0x01d7, B:63:0x0208, B:64:0x0223, B:66:0x0230, B:68:0x0238, B:75:0x0248, B:76:0x0259, B:77:0x0274, B:79:0x027e, B:84:0x02bb, B:87:0x02ca, B:89:0x030a, B:91:0x030f, B:92:0x0328, B:96:0x0339, B:98:0x034f, B:100:0x0354, B:101:0x036f, B:106:0x0393, B:110:0x03b9, B:111:0x03d2, B:115:0x03e2, B:117:0x0401, B:118:0x041f, B:120:0x0429, B:122:0x0437, B:124:0x0445, B:126:0x044b, B:127:0x0458, B:129:0x0462, B:131:0x0472, B:133:0x0480, B:134:0x048b, B:136:0x0497, B:137:0x04ae, B:139:0x04d2, B:142:0x04e2, B:145:0x051e, B:146:0x0538, B:147:0x0546, B:149:0x0580, B:150:0x0585, B:152:0x058d, B:153:0x0592, B:155:0x059a, B:156:0x059f, B:158:0x05a8, B:159:0x05ae, B:161:0x05bb, B:162:0x05c0, B:164:0x05ce, B:166:0x05d8, B:168:0x05e0, B:169:0x05e6, B:171:0x05ee, B:172:0x05f3, B:174:0x05fb, B:175:0x0600, B:177:0x0615, B:179:0x061f, B:180:0x0622, B:182:0x0630, B:184:0x063a, B:186:0x063e, B:188:0x0649, B:189:0x0655, B:191:0x0667, B:193:0x066b, B:195:0x067d, B:196:0x0697, B:198:0x069d, B:199:0x06b4, B:200:0x06b7, B:202:0x06ff, B:204:0x0705, B:206:0x070f, B:207:0x0712, B:209:0x071e, B:210:0x0785, B:212:0x078f, B:213:0x0796, B:215:0x07a0, B:216:0x07a7, B:217:0x07b2, B:219:0x07b8, B:221:0x07e9, B:222:0x07f9, B:224:0x0801, B:225:0x0807, B:227:0x080d, B:230:0x081c, B:232:0x0841, B:236:0x0856, B:238:0x085c, B:240:0x0860, B:241:0x0878, B:243:0x088c), top: B:249:0x0104, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027e A[Catch: all -> 0x08d1, TryCatch #0 {all -> 0x08d1, blocks: (B:31:0x0104, B:33:0x0111, B:37:0x0122, B:39:0x0134, B:41:0x014d, B:46:0x0168, B:47:0x016d, B:48:0x018b, B:49:0x0197, B:51:0x019d, B:53:0x01ab, B:55:0x01bb, B:56:0x01c0, B:57:0x01c5, B:59:0x01d0, B:62:0x01d7, B:63:0x0208, B:64:0x0223, B:66:0x0230, B:68:0x0238, B:75:0x0248, B:76:0x0259, B:77:0x0274, B:79:0x027e, B:84:0x02bb, B:87:0x02ca, B:89:0x030a, B:91:0x030f, B:92:0x0328, B:96:0x0339, B:98:0x034f, B:100:0x0354, B:101:0x036f, B:106:0x0393, B:110:0x03b9, B:111:0x03d2, B:115:0x03e2, B:117:0x0401, B:118:0x041f, B:120:0x0429, B:122:0x0437, B:124:0x0445, B:126:0x044b, B:127:0x0458, B:129:0x0462, B:131:0x0472, B:133:0x0480, B:134:0x048b, B:136:0x0497, B:137:0x04ae, B:139:0x04d2, B:142:0x04e2, B:145:0x051e, B:146:0x0538, B:147:0x0546, B:149:0x0580, B:150:0x0585, B:152:0x058d, B:153:0x0592, B:155:0x059a, B:156:0x059f, B:158:0x05a8, B:159:0x05ae, B:161:0x05bb, B:162:0x05c0, B:164:0x05ce, B:166:0x05d8, B:168:0x05e0, B:169:0x05e6, B:171:0x05ee, B:172:0x05f3, B:174:0x05fb, B:175:0x0600, B:177:0x0615, B:179:0x061f, B:180:0x0622, B:182:0x0630, B:184:0x063a, B:186:0x063e, B:188:0x0649, B:189:0x0655, B:191:0x0667, B:193:0x066b, B:195:0x067d, B:196:0x0697, B:198:0x069d, B:199:0x06b4, B:200:0x06b7, B:202:0x06ff, B:204:0x0705, B:206:0x070f, B:207:0x0712, B:209:0x071e, B:210:0x0785, B:212:0x078f, B:213:0x0796, B:215:0x07a0, B:216:0x07a7, B:217:0x07b2, B:219:0x07b8, B:221:0x07e9, B:222:0x07f9, B:224:0x0801, B:225:0x0807, B:227:0x080d, B:230:0x081c, B:232:0x0841, B:236:0x0856, B:238:0x085c, B:240:0x0860, B:241:0x0878, B:243:0x088c), top: B:249:0x0104, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02bb A[Catch: all -> 0x08d1, TRY_LEAVE, TryCatch #0 {all -> 0x08d1, blocks: (B:31:0x0104, B:33:0x0111, B:37:0x0122, B:39:0x0134, B:41:0x014d, B:46:0x0168, B:47:0x016d, B:48:0x018b, B:49:0x0197, B:51:0x019d, B:53:0x01ab, B:55:0x01bb, B:56:0x01c0, B:57:0x01c5, B:59:0x01d0, B:62:0x01d7, B:63:0x0208, B:64:0x0223, B:66:0x0230, B:68:0x0238, B:75:0x0248, B:76:0x0259, B:77:0x0274, B:79:0x027e, B:84:0x02bb, B:87:0x02ca, B:89:0x030a, B:91:0x030f, B:92:0x0328, B:96:0x0339, B:98:0x034f, B:100:0x0354, B:101:0x036f, B:106:0x0393, B:110:0x03b9, B:111:0x03d2, B:115:0x03e2, B:117:0x0401, B:118:0x041f, B:120:0x0429, B:122:0x0437, B:124:0x0445, B:126:0x044b, B:127:0x0458, B:129:0x0462, B:131:0x0472, B:133:0x0480, B:134:0x048b, B:136:0x0497, B:137:0x04ae, B:139:0x04d2, B:142:0x04e2, B:145:0x051e, B:146:0x0538, B:147:0x0546, B:149:0x0580, B:150:0x0585, B:152:0x058d, B:153:0x0592, B:155:0x059a, B:156:0x059f, B:158:0x05a8, B:159:0x05ae, B:161:0x05bb, B:162:0x05c0, B:164:0x05ce, B:166:0x05d8, B:168:0x05e0, B:169:0x05e6, B:171:0x05ee, B:172:0x05f3, B:174:0x05fb, B:175:0x0600, B:177:0x0615, B:179:0x061f, B:180:0x0622, B:182:0x0630, B:184:0x063a, B:186:0x063e, B:188:0x0649, B:189:0x0655, B:191:0x0667, B:193:0x066b, B:195:0x067d, B:196:0x0697, B:198:0x069d, B:199:0x06b4, B:200:0x06b7, B:202:0x06ff, B:204:0x0705, B:206:0x070f, B:207:0x0712, B:209:0x071e, B:210:0x0785, B:212:0x078f, B:213:0x0796, B:215:0x07a0, B:216:0x07a7, B:217:0x07b2, B:219:0x07b8, B:221:0x07e9, B:222:0x07f9, B:224:0x0801, B:225:0x0807, B:227:0x080d, B:230:0x081c, B:232:0x0841, B:236:0x0856, B:238:0x085c, B:240:0x0860, B:241:0x0878, B:243:0x088c), top: B:249:0x0104, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x030a A[Catch: all -> 0x08d1, TryCatch #0 {all -> 0x08d1, blocks: (B:31:0x0104, B:33:0x0111, B:37:0x0122, B:39:0x0134, B:41:0x014d, B:46:0x0168, B:47:0x016d, B:48:0x018b, B:49:0x0197, B:51:0x019d, B:53:0x01ab, B:55:0x01bb, B:56:0x01c0, B:57:0x01c5, B:59:0x01d0, B:62:0x01d7, B:63:0x0208, B:64:0x0223, B:66:0x0230, B:68:0x0238, B:75:0x0248, B:76:0x0259, B:77:0x0274, B:79:0x027e, B:84:0x02bb, B:87:0x02ca, B:89:0x030a, B:91:0x030f, B:92:0x0328, B:96:0x0339, B:98:0x034f, B:100:0x0354, B:101:0x036f, B:106:0x0393, B:110:0x03b9, B:111:0x03d2, B:115:0x03e2, B:117:0x0401, B:118:0x041f, B:120:0x0429, B:122:0x0437, B:124:0x0445, B:126:0x044b, B:127:0x0458, B:129:0x0462, B:131:0x0472, B:133:0x0480, B:134:0x048b, B:136:0x0497, B:137:0x04ae, B:139:0x04d2, B:142:0x04e2, B:145:0x051e, B:146:0x0538, B:147:0x0546, B:149:0x0580, B:150:0x0585, B:152:0x058d, B:153:0x0592, B:155:0x059a, B:156:0x059f, B:158:0x05a8, B:159:0x05ae, B:161:0x05bb, B:162:0x05c0, B:164:0x05ce, B:166:0x05d8, B:168:0x05e0, B:169:0x05e6, B:171:0x05ee, B:172:0x05f3, B:174:0x05fb, B:175:0x0600, B:177:0x0615, B:179:0x061f, B:180:0x0622, B:182:0x0630, B:184:0x063a, B:186:0x063e, B:188:0x0649, B:189:0x0655, B:191:0x0667, B:193:0x066b, B:195:0x067d, B:196:0x0697, B:198:0x069d, B:199:0x06b4, B:200:0x06b7, B:202:0x06ff, B:204:0x0705, B:206:0x070f, B:207:0x0712, B:209:0x071e, B:210:0x0785, B:212:0x078f, B:213:0x0796, B:215:0x07a0, B:216:0x07a7, B:217:0x07b2, B:219:0x07b8, B:221:0x07e9, B:222:0x07f9, B:224:0x0801, B:225:0x0807, B:227:0x080d, B:230:0x081c, B:232:0x0841, B:236:0x0856, B:238:0x085c, B:240:0x0860, B:241:0x0878, B:243:0x088c), top: B:249:0x0104, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0337  */
    @androidx.annotation.WorkerThread
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m18571b(com.google.android.gms.measurement.internal.zzan r25, com.google.android.gms.measurement.internal.zzm r26) {
        /*
            Method dump skipped, instructions count: 2267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4103jl.m18571b(com.google.android.gms.measurement.internal.zzan, com.google.android.gms.measurement.internal.zzm):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: n */
    public final void m18555n() {
        C3988fe b;
        String str;
        m18549w();
        m18556k();
        this.f23342t = true;
        try {
            this.f23332j.mo18247z_();
            Boolean G = this.f23332j.m18896w().m18696G();
            if (G == null) {
                this.f23332j.mo18276C_().m19021e().m19014a("Upload data called on the client side before use of service was decided");
            } else if (G.booleanValue()) {
                this.f23332j.mo18276C_().m19035I_().m19014a("Upload called in the client side when service should be used");
            } else if (this.f23336n > 0) {
                m18546z();
            } else {
                m18549w();
                if (this.f23345w != null) {
                    this.f23332j.mo18276C_().m19016x().m19014a("Uploading requested multiple times");
                } else if (!m18564d().m19007b()) {
                    this.f23332j.mo18276C_().m19016x().m19014a("Network not connected, ignoring upload request");
                    m18546z();
                } else {
                    long a = this.f23332j.mo18249l().mo21031a();
                    m18578a((String) null, a - C4126kg.m18389v());
                    long a2 = this.f23332j.m18911c().f22856c.m18983a();
                    if (a2 != 0) {
                        this.f23332j.mo18276C_().m19017w().m19013a("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(a - a2)));
                    }
                    String f = m18562e().m19095f();
                    if (!TextUtils.isEmpty(f)) {
                        if (this.f23347y == -1) {
                            this.f23347y = m18562e().m19089m();
                        }
                        List<Pair<zzbr.C3823g, Long>> a3 = m18562e().m19121a(f, this.f23332j.m18914b().m18412b(f, C4132o.f23504j), Math.max(0, this.f23332j.m18914b().m18412b(f, C4132o.f23505k)));
                        if (!a3.isEmpty()) {
                            Iterator<Pair<zzbr.C3823g, Long>> it = a3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    str = null;
                                    break;
                                }
                                zzbr.C3823g gVar = (zzbr.C3823g) it.next().first;
                                if (!TextUtils.isEmpty(gVar.m19611D())) {
                                    str = gVar.m19611D();
                                    break;
                                }
                            }
                            if (str != null) {
                                int i = 0;
                                while (true) {
                                    if (i >= a3.size()) {
                                        break;
                                    }
                                    zzbr.C3823g gVar2 = (zzbr.C3823g) a3.get(i).first;
                                    if (!(TextUtils.isEmpty(gVar2.m19611D()) || gVar2.m19611D().equals(str))) {
                                        a3 = a3.subList(0, i);
                                        break;
                                    }
                                    i++;
                                }
                            }
                            zzbr.C3821f.C3822a b2 = zzbr.C3821f.m19618b();
                            int size = a3.size();
                            ArrayList arrayList = new ArrayList(a3.size());
                            boolean z = C4126kg.m18386y() && this.f23332j.m18914b().m18407d(f);
                            for (int i2 = 0; i2 < size; i2++) {
                                zzbr.C3823g.C3824a al = ((zzbr.C3823g) a3.get(i2).first).m20573al();
                                arrayList.add((Long) a3.get(i2).second);
                                zzbr.C3823g.C3824a a4 = al.m19410g(this.f23332j.m18914b().m18414b()).m19444a(a);
                                this.f23332j.mo18247z_();
                                a4.m19431b(false);
                                if (!z) {
                                    al.m19389n();
                                }
                                if (this.f23332j.m18914b().m18403e(f, C4132o.f23482am)) {
                                    al.m19393l(m18559h().m18520a(((zzbr.C3823g) ((AbstractC3550ed) al.mo20484t())).m20704ah()));
                                }
                                b2.m19615a(al);
                            }
                            String a5 = this.f23332j.mo18276C_().m19034a(2) ? m18559h().m18534a((zzbr.C3821f) ((AbstractC3550ed) b2.mo20484t())) : null;
                            m18559h();
                            byte[] ah = ((zzbr.C3821f) ((AbstractC3550ed) b2.mo20484t())).m20704ah();
                            String a6 = C4132o.f23514t.m19067a(null);
                            try {
                                URL url = new URL(a6);
                                C3156aa.m21627b(!arrayList.isEmpty());
                                if (this.f23345w != null) {
                                    this.f23332j.mo18276C_().m19035I_().m19014a("Set uploading progress before finishing the previous upload");
                                } else {
                                    this.f23345w = new ArrayList(arrayList);
                                }
                                this.f23332j.m18911c().f22857d.m18982a(a);
                                String str2 = "?";
                                if (size > 0) {
                                    str2 = b2.m19616a(0).m19451x();
                                }
                                this.f23332j.mo18276C_().m19016x().m19011a("Uploading data. app, uncompressed size, data", str2, Integer.valueOf(ah.length), a5);
                                this.f23341s = true;
                                C3957ea d = m18564d();
                                C4106jn jnVar = new C4106jn(this, f);
                                d.mo18251j();
                                d.m18607w();
                                C3156aa.m21635a(url);
                                C3156aa.m21635a(ah);
                                C3156aa.m21635a(jnVar);
                                d.mo18275D_().m18941b(new RunnableC3962ef(d, f, url, ah, null, jnVar));
                            } catch (MalformedURLException unused) {
                                this.f23332j.mo18276C_().m19035I_().m19012a("Failed to parse upload URL. Not uploading. appId", C3952dw.m19028a(f), a6);
                            }
                        }
                    } else {
                        this.f23347y = -1L;
                        String a7 = m18562e().m19134a(a - C4126kg.m18389v());
                        if (!TextUtils.isEmpty(a7) && (b = m18562e().m19109b(a7)) != null) {
                            m18592a(b);
                        }
                    }
                }
            }
        } finally {
            this.f23342t = false;
            m18605A();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0296 A[Catch: all -> 0x0fbe, TRY_ENTER, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029d A[Catch: all -> 0x0fbe, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ab A[Catch: all -> 0x0fbe, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05db A[Catch: all -> 0x0fbe, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06bf A[Catch: all -> 0x0fbe, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x07cc A[Catch: all -> 0x0fbe, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x07e6 A[Catch: all -> 0x0fbe, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125 A[Catch: all -> 0x013d, SQLiteException -> 0x0143, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SQLiteException -> 0x0143, all -> 0x013d, blocks: (B:46:0x0125, B:57:0x0164, B:61:0x017f), top: B:584:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0fa4 A[Catch: all -> 0x0fbe, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0fba A[Catch: all -> 0x0fbe, TRY_ENTER, TryCatch #19 {all -> 0x0fbe, blocks: (B:3:0x0009, B:23:0x0087, B:40:0x00e8, B:48:0x0138, B:71:0x01da, B:78:0x0213, B:85:0x0233, B:94:0x0259, B:113:0x0296, B:114:0x0299, B:116:0x029d, B:122:0x02ab, B:123:0x02d6, B:125:0x02de, B:127:0x0302, B:129:0x033d, B:135:0x0353, B:137:0x035f, B:139:0x037f, B:141:0x0397, B:148:0x03b5, B:151:0x03bf, B:154:0x03c9, B:158:0x03d4, B:165:0x03e6, B:167:0x03ec, B:169:0x03fe, B:170:0x041f, B:172:0x0431, B:173:0x044f, B:177:0x045e, B:179:0x0490, B:180:0x04c0, B:182:0x04f3, B:184:0x04fc, B:187:0x0508, B:189:0x053d, B:190:0x055a, B:192:0x0560, B:194:0x0572, B:195:0x057c, B:198:0x0589, B:202:0x0594, B:204:0x059a, B:205:0x05ba, B:209:0x05db, B:210:0x05e7, B:212:0x05ed, B:215:0x0601, B:218:0x0614, B:221:0x061a, B:223:0x0626, B:225:0x0632, B:229:0x0659, B:233:0x066d, B:235:0x0673, B:238:0x067f, B:241:0x0688, B:244:0x06ab, B:246:0x06bf, B:248:0x06cd, B:251:0x06e2, B:253:0x06f4, B:255:0x0702, B:257:0x0711, B:259:0x071d, B:262:0x0732, B:264:0x0744, B:266:0x0752, B:268:0x075f, B:270:0x0773, B:272:0x077f, B:275:0x0794, B:277:0x07a8, B:279:0x07ba, B:281:0x07c6, B:283:0x07cc, B:284:0x07e6, B:286:0x07fb, B:287:0x0815, B:289:0x081e, B:290:0x0832, B:295:0x0847, B:297:0x0857, B:299:0x0862, B:300:0x086b, B:302:0x0876, B:304:0x087c, B:307:0x0888, B:309:0x0892, B:311:0x089a, B:314:0x08a1, B:316:0x08b6, B:317:0x08be, B:319:0x08c4, B:324:0x08db, B:325:0x08e8, B:327:0x08ee, B:329:0x0900, B:334:0x090d, B:336:0x0915, B:340:0x0937, B:341:0x093b, B:343:0x094d, B:344:0x095a, B:346:0x096c, B:348:0x098b, B:350:0x0999, B:352:0x099f, B:354:0x09a9, B:355:0x09db, B:357:0x09e1, B:359:0x09f1, B:360:0x09f6, B:363:0x09fc, B:364:0x09ff, B:366:0x0a11, B:367:0x0a14, B:374:0x0a7f, B:376:0x0a9a, B:377:0x0aab, B:379:0x0aaf, B:381:0x0abb, B:382:0x0ac5, B:384:0x0ac9, B:386:0x0ad1, B:387:0x0adf, B:388:0x0aea, B:393:0x0b28, B:394:0x0b30, B:396:0x0b36, B:398:0x0b48, B:400:0x0b4c, B:402:0x0b5a, B:404:0x0b5e, B:406:0x0b68, B:408:0x0b6c, B:416:0x0b86, B:419:0x0b9c, B:423:0x0bd4, B:425:0x0bea, B:427:0x0c17, B:428:0x0c3e, B:438:0x0c84, B:440:0x0c95, B:442:0x0c99, B:444:0x0c9d, B:446:0x0ca1, B:447:0x0cad, B:451:0x0cbd, B:453:0x0cde, B:454:0x0ce7, B:461:0x0d14, B:494:0x0dfe, B:496:0x0e10, B:498:0x0e18, B:500:0x0e28, B:501:0x0e42, B:503:0x0e48, B:505:0x0e52, B:506:0x0e56, B:507:0x0e59, B:513:0x0e69, B:514:0x0e6d, B:515:0x0e70, B:517:0x0e8f, B:518:0x0e93, B:519:0x0e96, B:520:0x0e9d, B:522:0x0ea3, B:524:0x0eb8, B:527:0x0ebf, B:528:0x0ec7, B:530:0x0ed3, B:531:0x0ed9, B:532:0x0ef2, B:533:0x0f03, B:534:0x0f1a, B:537:0x0f22, B:538:0x0f27, B:539:0x0f37, B:541:0x0f51, B:542:0x0f6a, B:543:0x0f72, B:546:0x0f83, B:547:0x0f94, B:550:0x0fa4, B:556:0x0fba, B:557:0x0fbd, B:54:0x014c), top: B:581:0x0009, inners: #5, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v174 */
    /* JADX WARN: Type inference failed for: r6v175, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v181, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v183, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v185, types: [com.google.android.gms.measurement.internal.dy] */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean m18578a(java.lang.String r61, long r62) {
        /*
            Method dump skipped, instructions count: 4050
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4103jl.m18578a(java.lang.String, long):boolean");
    }

    /* renamed from: a */
    private static void m18594a(zzbr.C3823g.C3824a aVar) {
        aVar.m19434b(Long.MAX_VALUE).m19428c(Long.MIN_VALUE);
        for (int i = 0; i < aVar.m19436b(); i++) {
            zzbr.C3815c b = aVar.m19435b(i);
            if (b.m19683e() < aVar.m19416f()) {
                aVar.m19434b(b.m19683e());
            }
            if (b.m19683e() > aVar.m19412g()) {
                aVar.m19428c(b.m19683e());
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private final void m18593a(zzbr.C3823g.C3824a aVar, long j, boolean z) {
        C4112jt jtVar;
        String str = "_lte";
        if (z) {
            str = "_se";
        }
        C4112jt c = m18562e().m19102c(aVar.m19400j(), str);
        if (c == null || c.f23368e == null) {
            jtVar = new C4112jt(aVar.m19400j(), C7025as.f35422c, str, this.f23332j.mo18249l().mo21031a(), Long.valueOf(j));
        } else {
            jtVar = new C4112jt(aVar.m19400j(), C7025as.f35422c, str, this.f23332j.mo18249l().mo21031a(), Long.valueOf(((Long) c.f23368e).longValue() + j));
        }
        zzbr.C3829j jVar = (zzbr.C3829j) ((AbstractC3550ed) zzbr.C3829j.m19305j().m19297a(str).m19298a(this.f23332j.mo18249l().mo21031a()).m19295b(((Long) jtVar.f23368e).longValue()).mo20484t());
        boolean z2 = false;
        int a = C4108jp.m18533a(aVar, str);
        if (a >= 0) {
            aVar.m19445a(a, jVar);
            z2 = true;
        }
        if (!z2) {
            aVar.m19441a(jVar);
        }
        if (j > 0) {
            m18562e().m19126a(jtVar);
            String str2 = "lifetime";
            if (z) {
                str2 = "session-scoped";
            }
            this.f23332j.mo18276C_().m19017w().m19012a("Updated engagement user property. scope, value", str2, jtVar.f23368e);
        }
    }

    /* renamed from: a */
    private final boolean m18596a(zzbr.C3815c.C3816a aVar, zzbr.C3815c.C3816a aVar2) {
        C3156aa.m21627b("_e".equals(aVar.m19664c()));
        m18559h();
        zzbr.C3819e a = C4108jp.m18536a((zzbr.C3815c) ((AbstractC3550ed) aVar.mo20484t()), "_sc");
        String str = null;
        String c = a == null ? null : a.m19640c();
        m18559h();
        zzbr.C3819e a2 = C4108jp.m18536a((zzbr.C3815c) ((AbstractC3550ed) aVar2.mo20484t()), "_pc");
        if (a2 != null) {
            str = a2.m19640c();
        }
        if (str == null || !str.equals(c)) {
            return false;
        }
        m18574b(aVar, aVar2);
        return true;
    }

    /* renamed from: b */
    private final void m18574b(zzbr.C3815c.C3816a aVar, zzbr.C3815c.C3816a aVar2) {
        C3156aa.m21627b("_e".equals(aVar.m19664c()));
        m18559h();
        zzbr.C3819e a = C4108jp.m18536a((zzbr.C3815c) ((AbstractC3550ed) aVar.mo20484t()), "_et");
        if (a.m19638d() && a.m19637e() > 0) {
            long e = a.m19637e();
            m18559h();
            zzbr.C3819e a2 = C4108jp.m18536a((zzbr.C3815c) ((AbstractC3550ed) aVar2.mo20484t()), "_et");
            if (a2 != null && a2.m19637e() > 0) {
                e += a2.m19637e();
            }
            m18559h();
            C4108jp.m18537a(aVar2, "_et", Long.valueOf(e));
            m18559h();
            C4108jp.m18537a(aVar, "_fr", (Object) 1L);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static void m18595a(zzbr.C3815c.C3816a aVar, @NonNull String str) {
        List<zzbr.C3819e> a = aVar.m19675a();
        for (int i = 0; i < a.size(); i++) {
            if (str.equals(a.get(i).m19652a())) {
                aVar.m19666b(i);
                return;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static void m18597a(zzbr.C3815c.C3816a aVar, int i, String str) {
        List<zzbr.C3819e> a = aVar.m19675a();
        for (int i2 = 0; i2 < a.size(); i2++) {
            if ("_err".equals(a.get(i2).m19652a())) {
                return;
            }
        }
        aVar.m19669a((zzbr.C3819e) ((AbstractC3550ed) zzbr.C3819e.m19634h().m19626a("_err").m19627a(Long.valueOf(i).longValue()).mo20484t())).m19669a((zzbr.C3819e) ((AbstractC3550ed) zzbr.C3819e.m19634h().m19626a("_ev").m19624b(str).mo20484t()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0158, code lost:
        r8.f23332j.m18911c().f22858e.m18982a(r8.f23332j.mo18249l().mo21031a());
     */
    /* JADX WARN: Finally extract failed */
    @com.google.android.gms.common.util.VisibleForTesting
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18601a(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4103jl.m18601a(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    /* renamed from: y */
    private final boolean m18547y() {
        m18549w();
        m18556k();
        return m18562e().m19075u_() || !TextUtils.isEmpty(m18562e().m19095f());
    }

    @WorkerThread
    /* renamed from: a */
    private final void m18592a(C3988fe feVar) {
        ArrayMap aVar;
        m18549w();
        if (!TextUtils.isEmpty(feVar.m18864e()) || !TextUtils.isEmpty(feVar.m18861f())) {
            C4126kg b = this.f23332j.m18914b();
            Uri.Builder builder = new Uri.Builder();
            String e = feVar.m18864e();
            if (TextUtils.isEmpty(e)) {
                e = feVar.m18861f();
            }
            Uri.Builder encodedAuthority = builder.scheme(C4132o.f23502h.m19067a(null)).encodedAuthority(C4132o.f23503i.m19067a(null));
            String valueOf = String.valueOf(e);
            encodedAuthority.path(valueOf.length() != 0 ? "config/app/".concat(valueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", feVar.m18867d()).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", String.valueOf(b.m18414b()));
            String uri = builder.build().toString();
            try {
                URL url = new URL(uri);
                this.f23332j.mo18276C_().m19016x().m19013a("Fetching remote configuration", feVar.m18871c());
                C3446ap.C3449b a = m18566c().m18966a(feVar.m18871c());
                String b2 = m18566c().m18962b(feVar.m18871c());
                if (a == null || TextUtils.isEmpty(b2)) {
                    aVar = null;
                } else {
                    ArrayMap aVar2 = new ArrayMap();
                    aVar2.put(HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE, b2);
                    aVar = aVar2;
                }
                this.f23340r = true;
                C3957ea d = m18564d();
                String c = feVar.m18871c();
                C4105jm jmVar = new C4105jm(this);
                d.mo18251j();
                d.m18607w();
                C3156aa.m21635a(url);
                C3156aa.m21635a(jmVar);
                d.mo18275D_().m18941b(new RunnableC3962ef(d, c, url, null, aVar, jmVar));
            } catch (MalformedURLException unused) {
                this.f23332j.mo18276C_().m19035I_().m19012a("Failed to parse config URL. Not fetching. appId", C3952dw.m19028a(feVar.m18871c()), uri);
            }
        } else {
            m18579a(feVar.m18871c(), 204, null, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
        r6.f23332j.m18911c().f22858e.m18982a(r6.f23332j.mo18249l().mo21031a());
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013a A[Catch: all -> 0x018d, TryCatch #2 {all -> 0x0196, blocks: (B:4:0x000c, B:5:0x000e, B:43:0x00f6, B:50:0x0117, B:64:0x0180, B:6:0x0029, B:15:0x0045, B:20:0x0061, B:27:0x00b0, B:28:0x00c5, B:31:0x00cd, B:34:0x00d9, B:36:0x00df, B:41:0x00ec, B:46:0x0103, B:48:0x010d, B:53:0x0124, B:55:0x013a, B:56:0x014a, B:57:0x0162, B:59:0x016c, B:61:0x0172, B:62:0x0176, B:63:0x0179), top: B:70:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a A[Catch: all -> 0x018d, TryCatch #2 {all -> 0x0196, blocks: (B:4:0x000c, B:5:0x000e, B:43:0x00f6, B:50:0x0117, B:64:0x0180, B:6:0x0029, B:15:0x0045, B:20:0x0061, B:27:0x00b0, B:28:0x00c5, B:31:0x00cd, B:34:0x00d9, B:36:0x00df, B:41:0x00ec, B:46:0x0103, B:48:0x010d, B:53:0x0124, B:55:0x013a, B:56:0x014a, B:57:0x0162, B:59:0x016c, B:61:0x0172, B:62:0x0176, B:63:0x0179), top: B:70:0x000c }] */
    @com.google.android.gms.common.util.VisibleForTesting
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18579a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4103jl.m18579a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @WorkerThread
    /* renamed from: z */
    private final void m18546z() {
        long j;
        long j2;
        m18549w();
        m18556k();
        if (m18603C() || this.f23332j.m18914b().m18419a(C4132o.f23479aj)) {
            if (this.f23336n > 0) {
                long abs = 3600000 - Math.abs(this.f23332j.mo18249l().mo21030b() - this.f23336n);
                if (abs > 0) {
                    this.f23332j.mo18276C_().m19016x().m19013a("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                    m18551u().m19003b();
                    m18550v().m18612b();
                    return;
                }
                this.f23336n = 0L;
            }
            if (!this.f23332j.m18928G() || !m18547y()) {
                this.f23332j.mo18276C_().m19016x().m19014a("Nothing to upload or uploading impossible");
                m18551u().m19003b();
                m18550v().m18612b();
                return;
            }
            long a = this.f23332j.mo18249l().mo21031a();
            long max = Math.max(0L, C4132o.f23422D.m19067a(null).longValue());
            boolean z = m18562e().m19074v_() || m18562e().m19083q_();
            if (z) {
                String w = this.f23332j.m18914b().m18388w();
                if (TextUtils.isEmpty(w) || ".none.".equals(w)) {
                    j = Math.max(0L, C4132o.f23518x.m19067a(null).longValue());
                } else {
                    j = Math.max(0L, C4132o.f23519y.m19067a(null).longValue());
                }
            } else {
                j = Math.max(0L, C4132o.f23517w.m19067a(null).longValue());
            }
            long a2 = this.f23332j.m18911c().f22856c.m18983a();
            long a3 = this.f23332j.m18911c().f22857d.m18983a();
            long max2 = Math.max(m18562e().m19079s_(), m18562e().m19077t_());
            if (max2 == 0) {
                j2 = 0;
            } else {
                long abs2 = a - Math.abs(max2 - a);
                long abs3 = a - Math.abs(a2 - a);
                long abs4 = a - Math.abs(a3 - a);
                long max3 = Math.max(abs3, abs4);
                j2 = abs2 + max;
                if (z && max3 > 0) {
                    j2 = Math.min(abs2, max3) + j;
                }
                if (!m18559h().m18541a(max3, j)) {
                    j2 = max3 + j;
                }
                if (abs4 != 0 && abs4 >= abs2) {
                    int i = 0;
                    while (true) {
                        if (i >= Math.min(20, Math.max(0, C4132o.f23424F.m19067a(null).intValue()))) {
                            j2 = 0;
                            break;
                        }
                        j2 += Math.max(0L, C4132o.f23423E.m19067a(null).longValue()) * (1 << i);
                        if (j2 > abs4) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (j2 == 0) {
                this.f23332j.mo18276C_().m19016x().m19014a("Next upload time is 0");
                m18551u().m19003b();
                m18550v().m18612b();
            } else if (!m18564d().m19007b()) {
                this.f23332j.mo18276C_().m19016x().m19014a("No network");
                m18551u().m19005a();
                m18550v().m18612b();
            } else {
                long a4 = this.f23332j.m18911c().f22858e.m18983a();
                long max4 = Math.max(0L, C4132o.f23515u.m19067a(null).longValue());
                if (!m18559h().m18541a(a4, max4)) {
                    j2 = Math.max(j2, a4 + max4);
                }
                m18551u().m19003b();
                long a5 = j2 - this.f23332j.mo18249l().mo21031a();
                if (a5 <= 0) {
                    a5 = Math.max(0L, C4132o.f23520z.m19067a(null).longValue());
                    this.f23332j.m18911c().f22856c.m18982a(this.f23332j.mo18249l().mo21031a());
                }
                this.f23332j.mo18276C_().m19016x().m19013a("Upload scheduled in approximately ms", Long.valueOf(a5));
                m18550v().m18613a(a5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18581a(Runnable runnable) {
        m18549w();
        if (this.f23337o == null) {
            this.f23337o = new ArrayList();
        }
        this.f23337o.add(runnable);
    }

    @WorkerThread
    /* renamed from: A */
    private final void m18605A() {
        m18549w();
        if (this.f23340r || this.f23341s || this.f23342t) {
            this.f23332j.mo18276C_().m19016x().m19011a("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f23340r), Boolean.valueOf(this.f23341s), Boolean.valueOf(this.f23342t));
            return;
        }
        this.f23332j.mo18276C_().m19016x().m19014a("Stopping uploading service(s)");
        List<Runnable> list = this.f23337o;
        if (list != null) {
            for (Runnable runnable : list) {
                runnable.run();
            }
            this.f23337o.clear();
        }
    }

    @WorkerThread
    /* renamed from: b */
    private final Boolean m18573b(C3988fe feVar) {
        try {
            if (feVar.m18843m() != -2147483648L) {
                if (feVar.m18843m() == C3138c.m21757a(this.f23332j.mo18272G_()).m21758b(feVar.m18871c(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = C3138c.m21757a(this.f23332j.mo18272G_()).m21758b(feVar.m18871c(), 0).versionName;
                if (feVar.m18845l() != null && feVar.m18845l().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: B */
    private final boolean m18604B() {
        FileLock fileLock;
        m18549w();
        if (!this.f23332j.m18914b().m18419a(C4132o.f23452aG) || (fileLock = this.f23343u) == null || !fileLock.isValid()) {
            try {
                this.f23344v = new RandomAccessFile(new File(this.f23332j.mo18272G_().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.f23343u = this.f23344v.tryLock();
                if (this.f23343u != null) {
                    this.f23332j.mo18276C_().m19016x().m19014a("Storage concurrent access okay");
                    return true;
                }
                this.f23332j.mo18276C_().m19035I_().m19014a("Storage concurrent data access panic");
                return false;
            } catch (FileNotFoundException e) {
                this.f23332j.mo18276C_().m19035I_().m19013a("Failed to acquire storage lock", e);
                return false;
            } catch (IOException e2) {
                this.f23332j.mo18276C_().m19035I_().m19013a("Failed to access storage lock file", e2);
                return false;
            } catch (OverlappingFileLockException e3) {
                this.f23332j.mo18276C_().m19021e().m19013a("Storage lock already acquired", e3);
                return false;
            }
        } else {
            this.f23332j.mo18276C_().m19016x().m19014a("Storage concurrent access okay");
            return true;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    private final int m18577a(FileChannel fileChannel) {
        m18549w();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f23332j.mo18276C_().m19035I_().m19014a("Bad channel to read from");
            return 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int read = fileChannel.read(allocate);
            if (read != 4) {
                if (read != -1) {
                    this.f23332j.mo18276C_().m19021e().m19013a("Unexpected data length. Bytes read", Integer.valueOf(read));
                }
                return 0;
            }
            allocate.flip();
            return allocate.getInt();
        } catch (IOException e) {
            this.f23332j.mo18276C_().m19035I_().m19013a("Failed to read from channel", e);
            return 0;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    private final boolean m18600a(int i, FileChannel fileChannel) {
        m18549w();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f23332j.mo18276C_().m19035I_().m19014a("Bad channel to read from");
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
                this.f23332j.mo18276C_().m19035I_().m19013a("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e) {
            this.f23332j.mo18276C_().m19035I_().m19013a("Failed to write to channel", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: o */
    public final void m18554o() {
        m18549w();
        m18556k();
        if (!this.f23335m) {
            this.f23335m = true;
            m18549w();
            m18556k();
            if ((this.f23332j.m18914b().m18419a(C4132o.f23479aj) || m18603C()) && m18604B()) {
                int a = m18577a(this.f23344v);
                int E = this.f23332j.m18894y().m19050E();
                m18549w();
                if (a > E) {
                    this.f23332j.mo18276C_().m19035I_().m19012a("Panic: can't downgrade version. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                } else if (a < E) {
                    if (m18600a(E, this.f23344v)) {
                        this.f23332j.mo18276C_().m19016x().m19012a("Storage version upgraded. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                    } else {
                        this.f23332j.mo18276C_().m19035I_().m19012a("Storage version upgrade failed. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                    }
                }
            }
        }
        if (!this.f23334l && !this.f23332j.m18914b().m18419a(C4132o.f23479aj)) {
            this.f23332j.mo18276C_().m19018v().m19014a("This instance being marked as an uploader");
            this.f23334l = true;
            m18546z();
        }
    }

    @WorkerThread
    /* renamed from: C */
    private final boolean m18603C() {
        m18549w();
        m18556k();
        return this.f23334l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m18585a(zzm zzmVar) {
        if (this.f23345w != null) {
            this.f23346x = new ArrayList();
            this.f23346x.addAll(this.f23345w);
        }
        C3929d e = m18562e();
        String str = zzmVar.f23546a;
        C3156aa.m21633a(str);
        e.mo18251j();
        e.m18607w();
        try {
            SQLiteDatabase e2 = e.m19098e();
            String[] strArr = {str};
            int delete = e2.delete("apps", "app_id=?", strArr) + 0 + e2.delete("events", "app_id=?", strArr) + e2.delete("user_attributes", "app_id=?", strArr) + e2.delete("conditional_properties", "app_id=?", strArr) + e2.delete("raw_events", "app_id=?", strArr) + e2.delete("raw_events_metadata", "app_id=?", strArr) + e2.delete("queue", "app_id=?", strArr) + e2.delete("audience_filter_values", "app_id=?", strArr) + e2.delete("main_event_params", "app_id=?", strArr);
            if (delete > 0) {
                e.mo18276C_().m19016x().m19012a("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e3) {
            e.mo18276C_().m19035I_().m19012a("Error resetting analytics data. appId, error", C3952dw.m19028a(str), e3);
        }
        if (!C3697jf.m20004b() || !this.f23332j.m18914b().m18419a(C4132o.f23459aN)) {
            zzm a = m18598a(this.f23332j.mo18272G_(), zzmVar.f23546a, zzmVar.f23547b, zzmVar.f23553h, zzmVar.f23560o, zzmVar.f23561p, zzmVar.f23558m, zzmVar.f23563r, zzmVar.f23567v);
            if (zzmVar.f23553h) {
                m18569b(a);
            }
        } else if (zzmVar.f23553h) {
            m18569b(zzmVar);
        }
    }

    /* renamed from: a */
    private final zzm m18598a(Context context, String str, String str2, boolean z, boolean z2, boolean z3, long j, String str3, String str4) {
        String str5;
        int i;
        String str6 = "Unknown";
        String str7 = "Unknown";
        String str8 = "Unknown";
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            this.f23332j.mo18276C_().m19035I_().m19014a("PackageManager is null, can not log app install information");
            return null;
        }
        try {
            str6 = packageManager.getInstallerPackageName(str);
        } catch (IllegalArgumentException unused) {
            this.f23332j.mo18276C_().m19035I_().m19013a("Error retrieving installer package name. appId", C3952dw.m19028a(str));
        }
        if (str6 == null) {
            str5 = "manual_install";
        } else {
            str5 = "com.android.vending".equals(str6) ? "" : str6;
        }
        try {
            PackageInfo b = C3138c.m21757a(context).m21758b(str, 0);
            if (b != null) {
                CharSequence b2 = C3138c.m21757a(context).m21759b(str);
                if (!TextUtils.isEmpty(b2)) {
                    str8 = b2.toString();
                }
                String str9 = b.versionName;
                i = b.versionCode;
                str7 = str9;
            } else {
                i = Integer.MIN_VALUE;
            }
            this.f23332j.mo18247z_();
            long j2 = 0;
            if (this.f23332j.m18914b().m18398i(str)) {
                j2 = j;
            }
            return new zzm(str, str2, str7, i, str5, this.f23332j.m18914b().m18414b(), this.f23332j.m18905i().m18504a(context, str), (String) null, z, false, "", 0L, j2, 0, z2, z3, false, str3, (Boolean) null, 0L, (List<String>) null, (!C3714jw.m19983b() || !this.f23332j.m18914b().m18403e(str, C4132o.f23454aI)) ? null : str4);
        } catch (PackageManager.NameNotFoundException unused2) {
            this.f23332j.mo18276C_().m19035I_().m19012a("Error retrieving newly installed package info. appId, appName", C3952dw.m19028a(str), str8);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18586a(zzkj zzkjVar, zzm zzmVar) {
        C4119k a;
        m18549w();
        m18556k();
        if (TextUtils.isEmpty(zzmVar.f23547b) && TextUtils.isEmpty(zzmVar.f23563r)) {
            return;
        }
        if (!zzmVar.f23553h) {
            m18565c(zzmVar);
            return;
        }
        int c = this.f23332j.m18905i().m18461c(zzkjVar.f23538a);
        if (c != 0) {
            this.f23332j.m18905i();
            this.f23332j.m18905i().m18482a(zzmVar.f23546a, c, "_ev", C4111js.m18481a(zzkjVar.f23538a, 24, true), zzkjVar.f23538a != null ? zzkjVar.f23538a.length() : 0);
            return;
        }
        int b = this.f23332j.m18905i().m18466b(zzkjVar.f23538a, zzkjVar.m18239a());
        if (b != 0) {
            this.f23332j.m18905i();
            String a2 = C4111js.m18481a(zzkjVar.f23538a, 24, true);
            Object a3 = zzkjVar.m18239a();
            this.f23332j.m18905i().m18482a(zzmVar.f23546a, b, "_ev", a2, (a3 == null || (!(a3 instanceof String) && !(a3 instanceof CharSequence))) ? 0 : String.valueOf(a3).length());
            return;
        }
        Object c2 = this.f23332j.m18905i().m18460c(zzkjVar.f23538a, zzkjVar.m18239a());
        if (c2 != null) {
            if ("_sid".equals(zzkjVar.f23538a) && this.f23332j.m18914b().m18394m(zzmVar.f23546a)) {
                long j = zzkjVar.f23539b;
                String str = zzkjVar.f23542e;
                long j2 = 0;
                C4112jt c3 = m18562e().m19102c(zzmVar.f23546a, "_sno");
                if (c3 == null || !(c3.f23368e instanceof Long)) {
                    if (c3 != null) {
                        this.f23332j.mo18276C_().m19021e().m19013a("Retrieved last session number from database does not contain a valid (long) value", c3.f23368e);
                    }
                    if (this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23444Z) && (a = m18562e().m19116a(zzmVar.f23546a, "_s")) != null) {
                        j2 = a.f23382c;
                        this.f23332j.mo18276C_().m19016x().m19013a("Backfill the session number. Last used session number", Long.valueOf(j2));
                    }
                } else {
                    j2 = ((Long) c3.f23368e).longValue();
                }
                m18586a(new zzkj("_sno", j, Long.valueOf(j2 + 1), str), zzmVar);
            }
            C4112jt jtVar = new C4112jt(zzmVar.f23546a, zzkjVar.f23542e, zzkjVar.f23538a, zzkjVar.f23539b, c2);
            this.f23332j.mo18276C_().m19017w().m19012a("Setting user property", this.f23332j.m18904j().m19037c(jtVar.f23366c), c2);
            m18562e().m19110b();
            try {
                m18565c(zzmVar);
                boolean a4 = m18562e().m19126a(jtVar);
                m18562e().m19104c();
                if (a4) {
                    this.f23332j.mo18276C_().m19017w().m19012a("User property set", this.f23332j.m18904j().m19037c(jtVar.f23366c), jtVar.f23368e);
                } else {
                    this.f23332j.mo18276C_().m19035I_().m19012a("Too many unique user properties are set. Ignoring user property", this.f23332j.m18904j().m19037c(jtVar.f23366c), jtVar.f23368e);
                    this.f23332j.m18905i().m18482a(zzmVar.f23546a, 9, (String) null, (String) null, 0);
                }
            } finally {
                m18562e().m19085p_();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18570b(zzkj zzkjVar, zzm zzmVar) {
        m18549w();
        m18556k();
        if (TextUtils.isEmpty(zzmVar.f23547b) && TextUtils.isEmpty(zzmVar.f23563r)) {
            return;
        }
        if (!zzmVar.f23553h) {
            m18565c(zzmVar);
        } else if (!this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23476ag)) {
            this.f23332j.mo18276C_().m19017w().m19013a("Removing user property", this.f23332j.m18904j().m19037c(zzkjVar.f23538a));
            m18562e().m19110b();
            try {
                m18565c(zzmVar);
                m18562e().m19108b(zzmVar.f23546a, zzkjVar.f23538a);
                m18562e().m19104c();
                this.f23332j.mo18276C_().m19017w().m19013a("User property removed", this.f23332j.m18904j().m19037c(zzkjVar.f23538a));
            } finally {
            }
        } else if (!"_npa".equals(zzkjVar.f23538a) || zzmVar.f23564s == null) {
            this.f23332j.mo18276C_().m19017w().m19013a("Removing user property", this.f23332j.m18904j().m19037c(zzkjVar.f23538a));
            m18562e().m19110b();
            try {
                m18565c(zzmVar);
                m18562e().m19108b(zzmVar.f23546a, zzkjVar.f23538a);
                m18562e().m19104c();
                this.f23332j.mo18276C_().m19017w().m19013a("User property removed", this.f23332j.m18904j().m19037c(zzkjVar.f23538a));
            } finally {
            }
        } else {
            this.f23332j.mo18276C_().m19017w().m19014a("Falling back to manifest metadata value for ad personalization");
            m18586a(new zzkj("_npa", this.f23332j.mo18249l().mo21031a(), Long.valueOf(zzmVar.f23564s.booleanValue() ? 1L : 0L), C7025as.f35422c), zzmVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18591a(AbstractC4099jh jhVar) {
        this.f23338p++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public final void m18553r() {
        this.f23339q++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public final C3985fb m18552s() {
        return this.f23332j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18569b(zzm zzmVar) {
        int i;
        C4119k kVar;
        long j;
        PackageInfo packageInfo;
        long j2;
        long j3;
        long j4;
        boolean z;
        C4112jt c;
        m18549w();
        m18556k();
        C3156aa.m21635a(zzmVar);
        C3156aa.m21633a(zzmVar.f23546a);
        if (!TextUtils.isEmpty(zzmVar.f23547b) || !TextUtils.isEmpty(zzmVar.f23563r)) {
            C3988fe b = m18562e().m19109b(zzmVar.f23546a);
            if (b != null && TextUtils.isEmpty(b.m18864e()) && !TextUtils.isEmpty(zzmVar.f23547b)) {
                b.m18854h(0L);
                m18562e().m19127a(b);
                m18566c().m18958d(zzmVar.f23546a);
            }
            if (!zzmVar.f23553h) {
                m18565c(zzmVar);
                return;
            }
            long j5 = zzmVar.f23558m;
            if (j5 == 0) {
                j5 = this.f23332j.mo18249l().mo21031a();
            }
            if (this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23476ag)) {
                this.f23332j.m18895x().m18662e();
            }
            int i2 = zzmVar.f23559n;
            if (i2 == 0 || i2 == 1) {
                i = i2;
            } else {
                this.f23332j.mo18276C_().m19021e().m19012a("Incorrect app type, assuming installed app. appId, appType", C3952dw.m19028a(zzmVar.f23546a), Integer.valueOf(i2));
                i = 0;
            }
            m18562e().m19110b();
            try {
                long j6 = 1;
                if (this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23476ag) && ((c = m18562e().m19102c(zzmVar.f23546a, "_npa")) == null || C7025as.f35422c.equals(c.f23365b))) {
                    if (zzmVar.f23564s != null) {
                        if (!zzmVar.f23564s.booleanValue()) {
                            j6 = 0;
                        }
                        zzkj zzkjVar = new zzkj("_npa", j5, Long.valueOf(j6), C7025as.f35422c);
                        if (c == null || !c.f23368e.equals(zzkjVar.f23540c)) {
                            m18586a(zzkjVar, zzmVar);
                        }
                    } else if (c != null) {
                        m18570b(new zzkj("_npa", j5, null, C7025as.f35422c), zzmVar);
                    }
                }
                C3988fe b2 = m18562e().m19109b(zzmVar.f23546a);
                ApplicationInfo applicationInfo = null;
                if (b2 != null) {
                    this.f23332j.m18905i();
                    if (C4111js.m18475a(zzmVar.f23547b, b2.m18864e(), zzmVar.f23563r, b2.m18861f())) {
                        this.f23332j.mo18276C_().m19021e().m19013a("New GMP App Id passed in. Removing cached database data. appId", C3952dw.m19028a(b2.m18871c()));
                        C3929d e = m18562e();
                        String c2 = b2.m18871c();
                        e.m18607w();
                        e.mo18251j();
                        C3156aa.m21633a(c2);
                        try {
                            SQLiteDatabase e2 = e.m19098e();
                            String[] strArr = {c2};
                            int delete = e2.delete("events", "app_id=?", strArr) + 0 + e2.delete("user_attributes", "app_id=?", strArr) + e2.delete("conditional_properties", "app_id=?", strArr) + e2.delete("apps", "app_id=?", strArr) + e2.delete("raw_events", "app_id=?", strArr) + e2.delete("raw_events_metadata", "app_id=?", strArr) + e2.delete("event_filters", "app_id=?", strArr) + e2.delete("property_filters", "app_id=?", strArr) + e2.delete("audience_filter_values", "app_id=?", strArr);
                            if (delete > 0) {
                                e.mo18276C_().m19016x().m19012a("Deleted application data. app, records", c2, Integer.valueOf(delete));
                            }
                        } catch (SQLiteException e3) {
                            e.mo18276C_().m19035I_().m19012a("Error deleting application data. appId, error", C3952dw.m19028a(c2), e3);
                        }
                        b2 = null;
                    }
                }
                if (b2 != null) {
                    if (((b2.m18843m() == -2147483648L || b2.m18843m() == zzmVar.f23555j) ? false : true) || (b2.m18843m() == -2147483648L && b2.m18845l() != null && !b2.m18845l().equals(zzmVar.f23548c))) {
                        Bundle bundle = new Bundle();
                        bundle.putString("_pv", b2.m18845l());
                        m18588a(new zzan("_au", new zzam(bundle), C7025as.f35422c, j5), zzmVar);
                    }
                }
                m18565c(zzmVar);
                if (i == 0) {
                    kVar = m18562e().m19116a(zzmVar.f23546a, "_f");
                } else {
                    kVar = i == 1 ? m18562e().m19116a(zzmVar.f23546a, "_v") : null;
                }
                if (kVar == null) {
                    long j7 = ((j5 / 3600000) + 1) * 3600000;
                    if (i == 0) {
                        j = 1;
                        m18586a(new zzkj("_fot", j5, Long.valueOf(j7), C7025as.f35422c), zzmVar);
                        if (this.f23332j.m18914b().m18397j(zzmVar.f23547b)) {
                            m18549w();
                            this.f23332j.m18908f().m18971a(zzmVar.f23546a);
                        }
                        m18549w();
                        m18556k();
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("_c", 1L);
                        bundle2.putLong("_r", 1L);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        if (this.f23332j.m18914b().m18391p(zzmVar.f23546a)) {
                            bundle2.putLong("_et", 1L);
                        }
                        if (zzmVar.f23562q) {
                            bundle2.putLong("_dac", 1L);
                        }
                        C3929d e4 = m18562e();
                        String str = zzmVar.f23546a;
                        C3156aa.m21633a(str);
                        e4.mo18251j();
                        e4.m18607w();
                        long h = e4.m19090h(str, "first_open_count");
                        if (this.f23332j.mo18272G_().getPackageManager() == null) {
                            this.f23332j.mo18276C_().m19035I_().m19013a("PackageManager is null, first open report might be inaccurate. appId", C3952dw.m19028a(zzmVar.f23546a));
                            j3 = h;
                            j4 = 0;
                        } else {
                            try {
                                packageInfo = C3138c.m21757a(this.f23332j.mo18272G_()).m21758b(zzmVar.f23546a, 0);
                            } catch (PackageManager.NameNotFoundException e5) {
                                this.f23332j.mo18276C_().m19035I_().m19012a("Package info is null, first open report might be inaccurate. appId", C3952dw.m19028a(zzmVar.f23546a), e5);
                                packageInfo = null;
                            }
                            if (packageInfo == null) {
                                j2 = h;
                            } else if (packageInfo.firstInstallTime != 0) {
                                if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                    if (!this.f23332j.m18914b().m18419a(C4132o.f23460aO)) {
                                        bundle2.putLong("_uwa", 1L);
                                    } else if (h == 0) {
                                        bundle2.putLong("_uwa", 1L);
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                                j2 = h;
                                m18586a(new zzkj("_fi", j5, Long.valueOf(z ? 1L : 0L), C7025as.f35422c), zzmVar);
                            } else {
                                j2 = h;
                            }
                            try {
                                applicationInfo = C3138c.m21757a(this.f23332j.mo18272G_()).m21762a(zzmVar.f23546a, 0);
                            } catch (PackageManager.NameNotFoundException e6) {
                                this.f23332j.mo18276C_().m19035I_().m19012a("Application info is null, first open report might be inaccurate. appId", C3952dw.m19028a(zzmVar.f23546a), e6);
                            }
                            if (applicationInfo != null) {
                                if ((applicationInfo.flags & 1) != 0) {
                                    bundle2.putLong("_sys", 1L);
                                }
                                if ((applicationInfo.flags & 128) != 0) {
                                    bundle2.putLong("_sysu", 1L);
                                    j3 = j2;
                                    j4 = 0;
                                } else {
                                    j3 = j2;
                                    j4 = 0;
                                }
                            } else {
                                j3 = j2;
                                j4 = 0;
                            }
                        }
                        if (j3 >= j4) {
                            bundle2.putLong("_pfo", j3);
                        }
                        m18588a(new zzan("_f", new zzam(bundle2), C7025as.f35422c, j5), zzmVar);
                    } else {
                        j = 1;
                        if (i == 1) {
                            m18586a(new zzkj("_fvt", j5, Long.valueOf(j7), C7025as.f35422c), zzmVar);
                            m18549w();
                            m18556k();
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("_c", 1L);
                            bundle3.putLong("_r", 1L);
                            if (this.f23332j.m18914b().m18391p(zzmVar.f23546a)) {
                                bundle3.putLong("_et", 1L);
                            }
                            if (zzmVar.f23562q) {
                                bundle3.putLong("_dac", 1L);
                            }
                            m18588a(new zzan("_v", new zzam(bundle3), C7025as.f35422c, j5), zzmVar);
                        }
                    }
                    if (!this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23475af)) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("_et", j);
                        if (this.f23332j.m18914b().m18391p(zzmVar.f23546a)) {
                            bundle4.putLong("_fr", j);
                        }
                        m18588a(new zzan("_e", new zzam(bundle4), C7025as.f35422c, j5), zzmVar);
                    }
                } else if (zzmVar.f23554i) {
                    m18588a(new zzan("_cd", new zzam(new Bundle()), C7025as.f35422c, j5), zzmVar);
                }
                m18562e().m19104c();
            } finally {
                m18562e().m19085p_();
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final zzm m18580a(String str) {
        C3988fe b = m18562e().m19109b(str);
        if (b == null || TextUtils.isEmpty(b.m18845l())) {
            this.f23332j.mo18276C_().m19017w().m19013a("No app data available; dropping", str);
            return null;
        }
        Boolean b2 = m18573b(b);
        if (b2 == null || b2.booleanValue()) {
            return new zzm(str, b.m18864e(), b.m18845l(), b.m18843m(), b.m18841n(), b.m18839o(), b.m18837p(), (String) null, b.m18834r(), false, b.m18852i(), b.m18886E(), 0L, 0, b.m18885F(), b.m18884G(), false, b.m18861f(), b.m18883H(), b.m18835q(), b.m18882I(), (!C3714jw.m19983b() || !this.f23332j.m18914b().m18403e(str, C4132o.f23454aI)) ? null : b.m18858g());
        }
        this.f23332j.mo18276C_().m19035I_().m19013a("App version does not match; dropping. appId", C3952dw.m19028a(str));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18583a(zzv zzvVar) {
        zzm a = m18580a(zzvVar.f23568a);
        if (a != null) {
            m18582a(zzvVar, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18582a(zzv zzvVar, zzm zzmVar) {
        C3156aa.m21635a(zzvVar);
        C3156aa.m21633a(zzvVar.f23568a);
        C3156aa.m21635a(zzvVar.f23569b);
        C3156aa.m21635a(zzvVar.f23570c);
        C3156aa.m21633a(zzvVar.f23570c.f23538a);
        m18549w();
        m18556k();
        if (TextUtils.isEmpty(zzmVar.f23547b) && TextUtils.isEmpty(zzmVar.f23563r)) {
            return;
        }
        if (!zzmVar.f23553h) {
            m18565c(zzmVar);
            return;
        }
        zzv zzvVar2 = new zzv(zzvVar);
        boolean z = false;
        zzvVar2.f23572e = false;
        m18562e().m19110b();
        try {
            zzv d = m18562e().m19099d(zzvVar2.f23568a, zzvVar2.f23570c.f23538a);
            if (d != null && !d.f23569b.equals(zzvVar2.f23569b)) {
                this.f23332j.mo18276C_().m19021e().m19011a("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f23332j.m18904j().m19037c(zzvVar2.f23570c.f23538a), zzvVar2.f23569b, d.f23569b);
            }
            if (d != null && d.f23572e) {
                zzvVar2.f23569b = d.f23569b;
                zzvVar2.f23571d = d.f23571d;
                zzvVar2.f23575h = d.f23575h;
                zzvVar2.f23573f = d.f23573f;
                zzvVar2.f23576i = d.f23576i;
                zzvVar2.f23572e = d.f23572e;
                zzvVar2.f23570c = new zzkj(zzvVar2.f23570c.f23538a, d.f23570c.f23539b, zzvVar2.f23570c.m18239a(), d.f23570c.f23542e);
            } else if (TextUtils.isEmpty(zzvVar2.f23573f)) {
                zzvVar2.f23570c = new zzkj(zzvVar2.f23570c.f23538a, zzvVar2.f23571d, zzvVar2.f23570c.m18239a(), zzvVar2.f23570c.f23542e);
                zzvVar2.f23572e = true;
                z = true;
            }
            if (zzvVar2.f23572e) {
                zzkj zzkjVar = zzvVar2.f23570c;
                C4112jt jtVar = new C4112jt(zzvVar2.f23568a, zzvVar2.f23569b, zzkjVar.f23538a, zzkjVar.f23539b, zzkjVar.m18239a());
                if (m18562e().m19126a(jtVar)) {
                    this.f23332j.mo18276C_().m19017w().m19011a("User property updated immediately", zzvVar2.f23568a, this.f23332j.m18904j().m19037c(jtVar.f23366c), jtVar.f23368e);
                } else {
                    this.f23332j.mo18276C_().m19035I_().m19011a("(2)Too many active user properties, ignoring", C3952dw.m19028a(zzvVar2.f23568a), this.f23332j.m18904j().m19037c(jtVar.f23366c), jtVar.f23368e);
                }
                if (z && zzvVar2.f23576i != null) {
                    m18571b(new zzan(zzvVar2.f23576i, zzvVar2.f23571d), zzmVar);
                }
            }
            if (m18562e().m19123a(zzvVar2)) {
                this.f23332j.mo18276C_().m19017w().m19011a("Conditional property added", zzvVar2.f23568a, this.f23332j.m18904j().m19037c(zzvVar2.f23570c.f23538a), zzvVar2.f23570c.m18239a());
            } else {
                this.f23332j.mo18276C_().m19035I_().m19011a("Too many conditional properties, ignoring", C3952dw.m19028a(zzvVar2.f23568a), this.f23332j.m18904j().m19037c(zzvVar2.f23570c.f23538a), zzvVar2.f23570c.m18239a());
            }
            m18562e().m19104c();
        } finally {
            m18562e().m19085p_();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18568b(zzv zzvVar) {
        zzm a = m18580a(zzvVar.f23568a);
        if (a != null) {
            m18567b(zzvVar, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18567b(zzv zzvVar, zzm zzmVar) {
        C3156aa.m21635a(zzvVar);
        C3156aa.m21633a(zzvVar.f23568a);
        C3156aa.m21635a(zzvVar.f23570c);
        C3156aa.m21633a(zzvVar.f23570c.f23538a);
        m18549w();
        m18556k();
        if (TextUtils.isEmpty(zzmVar.f23547b) && TextUtils.isEmpty(zzmVar.f23563r)) {
            return;
        }
        if (!zzmVar.f23553h) {
            m18565c(zzmVar);
            return;
        }
        m18562e().m19110b();
        try {
            m18565c(zzmVar);
            zzv d = m18562e().m19099d(zzvVar.f23568a, zzvVar.f23570c.f23538a);
            if (d != null) {
                this.f23332j.mo18276C_().m19017w().m19012a("Removing conditional user property", zzvVar.f23568a, this.f23332j.m18904j().m19037c(zzvVar.f23570c.f23538a));
                m18562e().m19096e(zzvVar.f23568a, zzvVar.f23570c.f23538a);
                if (d.f23572e) {
                    m18562e().m19108b(zzvVar.f23568a, zzvVar.f23570c.f23538a);
                }
                if (zzvVar.f23578k != null) {
                    Bundle bundle = null;
                    if (zzvVar.f23578k.f23535b != null) {
                        bundle = zzvVar.f23578k.f23535b.m18243b();
                    }
                    m18571b(this.f23332j.m18905i().m18477a(zzvVar.f23568a, zzvVar.f23578k.f23534a, bundle, d.f23569b, zzvVar.f23578k.f23537d, true, false), zzmVar);
                }
            } else {
                this.f23332j.mo18276C_().m19021e().m19012a("Conditional user property doesn't exist", C3952dw.m19028a(zzvVar.f23568a), this.f23332j.m18904j().m19037c(zzvVar.f23570c.f23538a));
            }
            m18562e().m19104c();
        } finally {
            m18562e().m19085p_();
        }
    }

    /* renamed from: a */
    private final C3988fe m18584a(zzm zzmVar, C3988fe feVar, String str) {
        boolean z;
        if (feVar == null) {
            feVar = new C3988fe(this.f23332j, zzmVar.f23546a);
            feVar.m18878a(this.f23332j.m18905i().m18449u());
            feVar.m18862e(str);
            z = true;
        } else if (!str.equals(feVar.m18855h())) {
            feVar.m18862e(str);
            feVar.m18878a(this.f23332j.m18905i().m18449u());
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(zzmVar.f23547b, feVar.m18864e())) {
            feVar.m18873b(zzmVar.f23547b);
            z = true;
        }
        if (!TextUtils.equals(zzmVar.f23563r, feVar.m18861f())) {
            feVar.m18869c(zzmVar.f23563r);
            z = true;
        }
        if (C3714jw.m19983b() && this.f23332j.m18914b().m18403e(feVar.m18871c(), C4132o.f23454aI) && !TextUtils.equals(zzmVar.f23567v, feVar.m18858g())) {
            feVar.m18865d(zzmVar.f23567v);
            z = true;
        }
        if (!TextUtils.isEmpty(zzmVar.f23556k) && !zzmVar.f23556k.equals(feVar.m18852i())) {
            feVar.m18859f(zzmVar.f23556k);
            z = true;
        }
        if (!(zzmVar.f23550e == 0 || zzmVar.f23550e == feVar.m18839o())) {
            feVar.m18866d(zzmVar.f23550e);
            z = true;
        }
        if (!TextUtils.isEmpty(zzmVar.f23548c) && !zzmVar.f23548c.equals(feVar.m18845l())) {
            feVar.m18856g(zzmVar.f23548c);
            z = true;
        }
        if (zzmVar.f23555j != feVar.m18843m()) {
            feVar.m18870c(zzmVar.f23555j);
            z = true;
        }
        if (zzmVar.f23549d != null && !zzmVar.f23549d.equals(feVar.m18841n())) {
            feVar.m18853h(zzmVar.f23549d);
            z = true;
        }
        if (zzmVar.f23551f != feVar.m18837p()) {
            feVar.m18863e(zzmVar.f23551f);
            z = true;
        }
        if (zzmVar.f23553h != feVar.m18834r()) {
            feVar.m18876a(zzmVar.f23553h);
            z = true;
        }
        if (!TextUtils.isEmpty(zzmVar.f23552g) && !zzmVar.f23552g.equals(feVar.m18888C())) {
            feVar.m18850i(zzmVar.f23552g);
            z = true;
        }
        if (zzmVar.f23557l != feVar.m18886E()) {
            feVar.m18836p(zzmVar.f23557l);
            z = true;
        }
        if (zzmVar.f23560o != feVar.m18885F()) {
            feVar.m18872b(zzmVar.f23560o);
            z = true;
        }
        if (zzmVar.f23561p != feVar.m18884G()) {
            feVar.m18868c(zzmVar.f23561p);
            z = true;
        }
        if (this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23476ag) && zzmVar.f23564s != feVar.m18883H()) {
            feVar.m18879a(zzmVar.f23564s);
            z = true;
        }
        if (!(zzmVar.f23565t == 0 || zzmVar.f23565t == feVar.m18835q())) {
            feVar.m18860f(zzmVar.f23565t);
            z = true;
        }
        if (z) {
            m18562e().m19127a(feVar);
        }
        return feVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final C3988fe m18565c(zzm zzmVar) {
        m18549w();
        m18556k();
        C3156aa.m21635a(zzmVar);
        C3156aa.m21633a(zzmVar.f23546a);
        C3988fe b = m18562e().m19109b(zzmVar.f23546a);
        String b2 = this.f23332j.m18911c().m18998b(zzmVar.f23546a);
        if (!C3702jk.m19999b() || !C4132o.f23462aQ.m19067a(null).booleanValue()) {
            return m18584a(zzmVar, b, b2);
        }
        if (b == null) {
            b = new C3988fe(this.f23332j, zzmVar.f23546a);
            b.m18878a(this.f23332j.m18905i().m18449u());
            b.m18862e(b2);
        } else if (!b2.equals(b.m18855h())) {
            b.m18862e(b2);
            b.m18878a(this.f23332j.m18905i().m18449u());
        }
        b.m18873b(zzmVar.f23547b);
        b.m18869c(zzmVar.f23563r);
        if (C3714jw.m19983b() && this.f23332j.m18914b().m18403e(b.m18871c(), C4132o.f23454aI)) {
            b.m18865d(zzmVar.f23567v);
        }
        if (!TextUtils.isEmpty(zzmVar.f23556k)) {
            b.m18859f(zzmVar.f23556k);
        }
        if (zzmVar.f23550e != 0) {
            b.m18866d(zzmVar.f23550e);
        }
        if (!TextUtils.isEmpty(zzmVar.f23548c)) {
            b.m18856g(zzmVar.f23548c);
        }
        b.m18870c(zzmVar.f23555j);
        if (zzmVar.f23549d != null) {
            b.m18853h(zzmVar.f23549d);
        }
        b.m18863e(zzmVar.f23551f);
        b.m18876a(zzmVar.f23553h);
        if (!TextUtils.isEmpty(zzmVar.f23552g)) {
            b.m18850i(zzmVar.f23552g);
        }
        b.m18836p(zzmVar.f23557l);
        b.m18872b(zzmVar.f23560o);
        b.m18868c(zzmVar.f23561p);
        if (this.f23332j.m18914b().m18403e(zzmVar.f23546a, C4132o.f23476ag)) {
            b.m18879a(zzmVar.f23564s);
        }
        b.m18860f(zzmVar.f23565t);
        if (b.m18881a()) {
            m18562e().m19127a(b);
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m18563d(zzm zzmVar) {
        try {
            return (String) this.f23332j.mo18275D_().m18945a(new CallableC4107jo(this, zzmVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.f23332j.mo18276C_().m19035I_().m19012a("Failed to get app instance id. appId", C3952dw.m19028a(zzmVar.f23546a), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18576a(boolean z) {
        m18546z();
    }
}
