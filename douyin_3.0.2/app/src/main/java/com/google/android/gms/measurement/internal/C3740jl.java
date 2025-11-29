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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.google.android.gms.internal.measurement.C3083ap;
import com.google.android.gms.internal.measurement.C3334jf;
import com.google.android.gms.internal.measurement.C3339jk;
import com.google.android.gms.internal.measurement.C3351jw;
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
import kotlinx.coroutines.Debug;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jl */
/* loaded from: classes.dex */
public class C3740jl implements AbstractC3646fz {

    /* renamed from: a */
    private static volatile C3740jl f21297a;

    /* renamed from: b */
    private C3615ev f21298b;

    /* renamed from: c */
    private C3594ea f21299c;

    /* renamed from: d */
    private C3566d f21300d;

    /* renamed from: e */
    private C3602ei f21301e;

    /* renamed from: f */
    private C3735jg f21302f;

    /* renamed from: g */
    private C3753jx f21303g;

    /* renamed from: h */
    private final C3745jp f21304h;

    /* renamed from: i */
    private C3686hl f21305i;

    /* renamed from: j */
    private final C3622fb f21306j;

    /* renamed from: k */
    private boolean f21307k;

    /* renamed from: l */
    private boolean f21308l;

    /* renamed from: m */
    private boolean f21309m;
    @VisibleForTesting

    /* renamed from: n */
    private long f21310n;

    /* renamed from: o */
    private List<Runnable> f21311o;

    /* renamed from: p */
    private int f21312p;

    /* renamed from: q */
    private int f21313q;

    /* renamed from: r */
    private boolean f21314r;

    /* renamed from: s */
    private boolean f21315s;

    /* renamed from: t */
    private boolean f21316t;

    /* renamed from: u */
    private FileLock f21317u;

    /* renamed from: v */
    private FileChannel f21318v;

    /* renamed from: w */
    private List<Long> f21319w;

    /* renamed from: x */
    private List<Long> f21320x;

    /* renamed from: y */
    private long f21321y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.measurement.internal.jl$a */
    /* loaded from: classes.dex */
    public class C3741a implements AbstractC3620f {

        /* renamed from: a */
        zzbr.C3460g f21322a;

        /* renamed from: b */
        List<Long> f21323b;

        /* renamed from: c */
        List<zzbr.C3452c> f21324c;

        /* renamed from: d */
        private long f21325d;

        private C3741a() {
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC3620f
        /* renamed from: a */
        public final void mo15958a(zzbr.C3460g gVar) {
            C2793aa.m19050a(gVar);
            this.f21322a = gVar;
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC3620f
        /* renamed from: a */
        public final boolean mo15960a(long j, zzbr.C3452c cVar) {
            C2793aa.m19050a(cVar);
            if (this.f21324c == null) {
                this.f21324c = new ArrayList();
            }
            if (this.f21323b == null) {
                this.f21323b = new ArrayList();
            }
            if (this.f21324c.size() > 0 && m15959a(this.f21324c.get(0)) != m15959a(cVar)) {
                return false;
            }
            long am = this.f21325d + cVar.mo17896am();
            if (am >= Math.max(0, C3769o.f21480l.m16482a(null).intValue())) {
                return false;
            }
            this.f21325d = am;
            this.f21324c.add(cVar);
            this.f21323b.add(Long.valueOf(j));
            return this.f21324c.size() < Math.max(1, C3769o.f21481m.m16482a(null).intValue());
        }

        /* renamed from: a */
        private static long m15959a(zzbr.C3452c cVar) {
            return ((cVar.m17098e() / 1000) / 60) / 60;
        }

        /* synthetic */ C3741a(C3740jl jlVar, RunnableC3739jk jkVar) {
            this();
        }
    }

    /* renamed from: a */
    public static C3740jl m16014a(Context context) {
        C2793aa.m19050a(context);
        C2793aa.m19050a(context.getApplicationContext());
        if (f21297a == null) {
            synchronized (C3740jl.class) {
                if (f21297a == null) {
                    f21297a = new C3740jl(new C3746jq(context));
                }
            }
        }
        return f21297a;
    }

    private C3740jl(C3746jq jqVar) {
        this(jqVar, null);
    }

    private C3740jl(C3746jq jqVar, C3622fb fbVar) {
        this.f21307k = false;
        C2793aa.m19050a(jqVar);
        this.f21306j = C3622fb.m16338a(jqVar.f21332a, (zzv) null);
        this.f21321y = -1L;
        C3745jp jpVar = new C3745jp(this);
        jpVar.m16021x();
        this.f21304h = jpVar;
        C3594ea eaVar = new C3594ea(this);
        eaVar.m16021x();
        this.f21299c = eaVar;
        C3615ev evVar = new C3615ev(this);
        evVar.m16021x();
        this.f21298b = evVar;
        this.f21306j.mo15689E_().m16361a(new RunnableC3739jk(this, jqVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m16004a(C3746jq jqVar) {
        this.f21306j.mo15689E_().mo15665j();
        C3566d dVar = new C3566d(this);
        dVar.m16021x();
        this.f21300d = dVar;
        this.f21306j.m16329b().m15833a(this.f21298b);
        C3753jx jxVar = new C3753jx(this);
        jxVar.m16021x();
        this.f21303g = jxVar;
        C3686hl hlVar = new C3686hl(this);
        hlVar.m16021x();
        this.f21305i = hlVar;
        C3735jg jgVar = new C3735jg(this);
        jgVar.m16021x();
        this.f21302f = jgVar;
        this.f21301e = new C3602ei(this);
        if (this.f21312p != this.f21313q) {
            this.f21306j.mo15690D_().m16450J_().m16427a("Not all upload components initialized", Integer.valueOf(this.f21312p), Integer.valueOf(this.f21313q));
        }
        this.f21307k = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16017a() {
        this.f21306j.mo15689E_().mo15665j();
        m15977e().m16495s_();
        if (this.f21306j.m16326c().f20830c.m16398a() == 0) {
            this.f21306j.m16326c().f20830c.m16397a(this.f21306j.mo15663l().mo18446a());
        }
        m15961z();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final C3762kf mo15693A_() {
        return this.f21306j.mo15693A_();
    }

    /* renamed from: b */
    public final C3763kg m15990b() {
        return this.f21306j.m16329b();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final C3589dw mo15690D_() {
        return this.f21306j.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final C3618ey mo15689E_() {
        return this.f21306j.mo15689E_();
    }

    /* renamed from: c */
    public final C3615ev m15981c() {
        m15987b(this.f21298b);
        return this.f21298b;
    }

    /* renamed from: d */
    public final C3594ea m15979d() {
        m15987b(this.f21299c);
        return this.f21299c;
    }

    /* renamed from: e */
    public final C3566d m15977e() {
        m15987b(this.f21300d);
        return this.f21300d;
    }

    /* renamed from: u */
    private final C3602ei m15966u() {
        C3602ei eiVar = this.f21301e;
        if (eiVar != null) {
            return eiVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    /* renamed from: v */
    private final C3735jg m15965v() {
        m15987b(this.f21302f);
        return this.f21302f;
    }

    /* renamed from: f */
    public final C3753jx m15976f() {
        m15987b(this.f21303g);
        return this.f21303g;
    }

    /* renamed from: g */
    public final C3686hl m15975g() {
        m15987b(this.f21305i);
        return this.f21305i;
    }

    /* renamed from: h */
    public final C3745jp m15974h() {
        m15987b(this.f21304h);
        return this.f21304h;
    }

    /* renamed from: i */
    public final C3587du m15973i() {
        return this.f21306j.m16319j();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final Context mo15686H_() {
        return this.f21306j.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final AbstractC2956f mo15663l() {
        return this.f21306j.mo15663l();
    }

    /* renamed from: j */
    public final C3748js m15972j() {
        return this.f21306j.m16320i();
    }

    @WorkerThread
    /* renamed from: w */
    private final void m15964w() {
        this.f21306j.mo15689E_().mo15665j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final void m15971k() {
        if (!this.f21307k) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* renamed from: b */
    private static void m15987b(AbstractC3736jh jhVar) {
        if (jhVar == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!jhVar.m16023v()) {
            String valueOf = String.valueOf(jhVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* renamed from: x */
    private final long m15963x() {
        long a = this.f21306j.mo15663l().mo18446a();
        C3604ek c = this.f21306j.m16326c();
        c.m16219A();
        c.mo15665j();
        long a2 = c.f20834g.m16398a();
        if (a2 == 0) {
            a2 = 1 + c.mo15688F_().m15873d().nextInt(TimeConstants.f10731e);
            c.f20834g.m16397a(a2);
        }
        return ((((a + a2) / 1000) / 60) / 60) / 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16002a(zzan zzanVar, String str) {
        C3625fe b = m15977e().m16524b(str);
        if (b == null || TextUtils.isEmpty(b.m16260l())) {
            this.f21306j.mo15690D_().m16432w().m16428a("No app data available; dropping event", str);
            return;
        }
        Boolean b2 = m15988b(b);
        if (b2 == null) {
            if (!"_ui".equals(zzanVar.f21508a)) {
                this.f21306j.mo15690D_().m16436e().m16428a("Could not find package. appId", C3589dw.m16443a(str));
            }
        } else if (!b2.booleanValue()) {
            this.f21306j.mo15690D_().m16450J_().m16428a("App version does not match; dropping event. appId", C3589dw.m16443a(str));
            return;
        }
        m16003a(zzanVar, new zzm(str, b.m16279e(), b.m16260l(), b.m16258m(), b.m16256n(), b.m16254o(), b.m16252p(), (String) null, b.m16249r(), false, b.m16267i(), b.m16301E(), 0L, 0, b.m16300F(), b.m16299G(), false, b.m16276f(), b.m16298H(), b.m16250q(), b.m16297I(), (!C3351jw.m17398b() || !this.f21306j.m16329b().m15818e(b.m16286c(), C3769o.f21428aI)) ? null : b.m16273g()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16003a(zzan zzanVar, zzm zzmVar) {
        List<zzv> list;
        List<zzv> list2;
        List<zzv> list3;
        zzan zzanVar2 = zzanVar;
        C2793aa.m19050a(zzmVar);
        C2793aa.m19048a(zzmVar.f21520a);
        m15964w();
        m15971k();
        String str = zzmVar.f21520a;
        long j = zzanVar2.f21511d;
        if (m15974h().m15946a(zzanVar2, zzmVar)) {
            if (!zzmVar.f21527h) {
                m15980c(zzmVar);
                return;
            }
            if (this.f21306j.m16329b().m15818e(str, C3769o.f21461ar) && zzmVar.f21540u != null) {
                if (zzmVar.f21540u.contains(zzanVar2.f21508a)) {
                    Bundle b = zzanVar2.f21509b.m15658b();
                    b.putLong("ga_safelisted", 1L);
                    zzanVar2 = new zzan(zzanVar2.f21508a, new zzam(b), zzanVar2.f21510c, zzanVar2.f21511d);
                } else {
                    this.f21306j.mo15690D_().m16432w().m16426a("Dropping non-safelisted event. appId, event name, origin", str, zzanVar2.f21508a, zzanVar2.f21510c);
                    return;
                }
            }
            m15977e().m16525b();
            try {
                C3566d e = m15977e();
                C2793aa.m19048a(str);
                e.mo15665j();
                e.m16022w();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i < 0) {
                    e.mo15690D_().m16436e().m16427a("Invalid time querying timed out conditional properties", C3589dw.m16443a(str), Long.valueOf(j));
                    list = Collections.emptyList();
                } else {
                    list = e.m16528a("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzv zzvVar : list) {
                    if (zzvVar != null) {
                        this.f21306j.mo15690D_().m16432w().m16426a("User property timed out", zzvVar.f21542a, this.f21306j.m16319j().m16452c(zzvVar.f21544c.f21512a), zzvVar.f21544c.m15654a());
                        if (zzvVar.f21548g != null) {
                            m15986b(new zzan(zzvVar.f21548g, j), zzmVar);
                        }
                        m15977e().m16511e(str, zzvVar.f21544c.f21512a);
                    }
                }
                C3566d e2 = m15977e();
                C2793aa.m19048a(str);
                e2.mo15665j();
                e2.m16022w();
                if (i < 0) {
                    e2.mo15690D_().m16436e().m16427a("Invalid time querying expired conditional properties", C3589dw.m16443a(str), Long.valueOf(j));
                    list2 = Collections.emptyList();
                } else {
                    list2 = e2.m16528a("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                for (zzv zzvVar2 : list2) {
                    if (zzvVar2 != null) {
                        this.f21306j.mo15690D_().m16432w().m16426a("User property expired", zzvVar2.f21542a, this.f21306j.m16319j().m16452c(zzvVar2.f21544c.f21512a), zzvVar2.f21544c.m15654a());
                        m15977e().m16523b(str, zzvVar2.f21544c.f21512a);
                        if (zzvVar2.f21552k != null) {
                            arrayList.add(zzvVar2.f21552k);
                        }
                        m15977e().m16511e(str, zzvVar2.f21544c.f21512a);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    m15986b(new zzan((zzan) obj, j), zzmVar);
                }
                C3566d e3 = m15977e();
                String str2 = zzanVar2.f21508a;
                C2793aa.m19048a(str);
                C2793aa.m19048a(str2);
                e3.mo15665j();
                e3.m16022w();
                if (i < 0) {
                    e3.mo15690D_().m16436e().m16426a("Invalid time querying triggered conditional properties", C3589dw.m16443a(str), e3.mo15687G_().m16456a(str2), Long.valueOf(j));
                    list3 = Collections.emptyList();
                } else {
                    list3 = e3.m16528a("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList3 = new ArrayList(list3.size());
                for (zzv zzvVar3 : list3) {
                    if (zzvVar3 != null) {
                        zzkj zzkjVar = zzvVar3.f21544c;
                        C3749jt jtVar = new C3749jt(zzvVar3.f21542a, zzvVar3.f21543b, zzkjVar.f21512a, j, zzkjVar.m15654a());
                        if (m15977e().m16541a(jtVar)) {
                            this.f21306j.mo15690D_().m16432w().m16426a("User property triggered", zzvVar3.f21542a, this.f21306j.m16319j().m16452c(jtVar.f21340c), jtVar.f21342e);
                        } else {
                            this.f21306j.mo15690D_().m16450J_().m16426a("Too many active user properties, ignoring", C3589dw.m16443a(zzvVar3.f21542a), this.f21306j.m16319j().m16452c(jtVar.f21340c), jtVar.f21342e);
                        }
                        if (zzvVar3.f21550i != null) {
                            arrayList3.add(zzvVar3.f21550i);
                        }
                        zzvVar3.f21544c = new zzkj(jtVar);
                        zzvVar3.f21546e = true;
                        m15977e().m16538a(zzvVar3);
                    }
                }
                m15986b(zzanVar2, zzmVar);
                ArrayList arrayList4 = arrayList3;
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    m15986b(new zzan((zzan) obj2, j), zzmVar);
                }
                m15977e().m16519c();
            } finally {
                m15977e().m16499q_();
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
        r6.mo15690D_().m16450J_().m16427a("Error pruning currencies. appId", com.google.android.gms.measurement.internal.C3589dw.m16443a(r15), r0);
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
    private final void m15986b(com.google.android.gms.measurement.internal.zzan r25, com.google.android.gms.measurement.internal.zzm r26) {
        /*
            Method dump skipped, instructions count: 2267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3740jl.m15986b(com.google.android.gms.measurement.internal.zzan, com.google.android.gms.measurement.internal.zzm):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: n */
    public final void m15970n() {
        C3625fe b;
        String str;
        m15964w();
        m15971k();
        this.f21316t = true;
        try {
            this.f21306j.mo15693A_();
            Boolean G = this.f21306j.m16311w().m16111G();
            if (G == null) {
                this.f21306j.mo15690D_().m16436e().m16429a("Upload data called on the client side before use of service was decided");
            } else if (G.booleanValue()) {
                this.f21306j.mo15690D_().m16450J_().m16429a("Upload called in the client side when service should be used");
            } else if (this.f21310n > 0) {
                m15961z();
            } else {
                m15964w();
                if (this.f21319w != null) {
                    this.f21306j.mo15690D_().m16431x().m16429a("Uploading requested multiple times");
                } else if (!m15979d().m16422b()) {
                    this.f21306j.mo15690D_().m16431x().m16429a("Network not connected, ignoring upload request");
                    m15961z();
                } else {
                    long a = this.f21306j.mo15663l().mo18446a();
                    m15993a((String) null, a - C3763kg.m15804v());
                    long a2 = this.f21306j.m16326c().f20830c.m16398a();
                    if (a2 != 0) {
                        this.f21306j.mo15690D_().m16432w().m16428a("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(a - a2)));
                    }
                    String f = m15977e().m16510f();
                    if (!TextUtils.isEmpty(f)) {
                        if (this.f21321y == -1) {
                            this.f21321y = m15977e().m16504m();
                        }
                        List<Pair<zzbr.C3460g, Long>> a3 = m15977e().m16536a(f, this.f21306j.m16329b().m15827b(f, C3769o.f21478j), Math.max(0, this.f21306j.m16329b().m15827b(f, C3769o.f21479k)));
                        if (!a3.isEmpty()) {
                            Iterator<Pair<zzbr.C3460g, Long>> it = a3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    str = null;
                                    break;
                                }
                                zzbr.C3460g gVar = (zzbr.C3460g) it.next().first;
                                if (!TextUtils.isEmpty(gVar.m17026D())) {
                                    str = gVar.m17026D();
                                    break;
                                }
                            }
                            if (str != null) {
                                int i = 0;
                                while (true) {
                                    if (i >= a3.size()) {
                                        break;
                                    }
                                    zzbr.C3460g gVar2 = (zzbr.C3460g) a3.get(i).first;
                                    if (!(TextUtils.isEmpty(gVar2.m17026D()) || gVar2.m17026D().equals(str))) {
                                        a3 = a3.subList(0, i);
                                        break;
                                    }
                                    i++;
                                }
                            }
                            zzbr.C3458f.C3459a b2 = zzbr.C3458f.m17033b();
                            int size = a3.size();
                            ArrayList arrayList = new ArrayList(a3.size());
                            boolean z = C3763kg.m15801y() && this.f21306j.m16329b().m15822d(f);
                            for (int i2 = 0; i2 < size; i2++) {
                                zzbr.C3460g.C3461a al = ((zzbr.C3460g) a3.get(i2).first).m17988al();
                                arrayList.add((Long) a3.get(i2).second);
                                zzbr.C3460g.C3461a a4 = al.m16825g(this.f21306j.m16329b().m15829b()).m16859a(a);
                                this.f21306j.mo15693A_();
                                a4.m16846b(false);
                                if (!z) {
                                    al.m16804n();
                                }
                                if (this.f21306j.m16329b().m15818e(f, C3769o.f21456am)) {
                                    al.m16808l(m15974h().m15935a(((zzbr.C3460g) ((AbstractC3187ed) al.mo17899t())).m18119ah()));
                                }
                                b2.m17030a(al);
                            }
                            String a5 = this.f21306j.mo15690D_().m16449a(2) ? m15974h().m15949a((zzbr.C3458f) ((AbstractC3187ed) b2.mo17899t())) : null;
                            m15974h();
                            byte[] ah = ((zzbr.C3458f) ((AbstractC3187ed) b2.mo17899t())).m18119ah();
                            String a6 = C3769o.f21488t.m16482a(null);
                            try {
                                URL url = new URL(a6);
                                C2793aa.m19042b(!arrayList.isEmpty());
                                if (this.f21319w != null) {
                                    this.f21306j.mo15690D_().m16450J_().m16429a("Set uploading progress before finishing the previous upload");
                                } else {
                                    this.f21319w = new ArrayList(arrayList);
                                }
                                this.f21306j.m16326c().f20831d.m16397a(a);
                                String str2 = "?";
                                if (size > 0) {
                                    str2 = b2.m17031a(0).m16866x();
                                }
                                this.f21306j.mo15690D_().m16431x().m16426a("Uploading data. app, uncompressed size, data", str2, Integer.valueOf(ah.length), a5);
                                this.f21315s = true;
                                C3594ea d = m15979d();
                                C3743jn jnVar = new C3743jn(this, f);
                                d.mo15665j();
                                d.m16022w();
                                C2793aa.m19050a(url);
                                C2793aa.m19050a(ah);
                                C2793aa.m19050a(jnVar);
                                d.mo15689E_().m16356b(new RunnableC3599ef(d, f, url, ah, null, jnVar));
                            } catch (MalformedURLException unused) {
                                this.f21306j.mo15690D_().m16450J_().m16427a("Failed to parse upload URL. Not uploading. appId", C3589dw.m16443a(f), a6);
                            }
                        }
                    } else {
                        this.f21321y = -1L;
                        String a7 = m15977e().m16549a(a - C3763kg.m15804v());
                        if (!TextUtils.isEmpty(a7) && (b = m15977e().m16524b(a7)) != null) {
                            m16007a(b);
                        }
                    }
                }
            }
        } finally {
            this.f21316t = false;
            m16020A();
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
    private final boolean m15993a(java.lang.String r61, long r62) {
        /*
            Method dump skipped, instructions count: 4050
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3740jl.m15993a(java.lang.String, long):boolean");
    }

    /* renamed from: a */
    private static void m16009a(zzbr.C3460g.C3461a aVar) {
        aVar.m16849b(Long.MAX_VALUE).m16843c(Long.MIN_VALUE);
        for (int i = 0; i < aVar.m16851b(); i++) {
            zzbr.C3452c b = aVar.m16850b(i);
            if (b.m17098e() < aVar.m16831f()) {
                aVar.m16849b(b.m17098e());
            }
            if (b.m17098e() > aVar.m16827g()) {
                aVar.m16843c(b.m17098e());
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private final void m16008a(zzbr.C3460g.C3461a aVar, long j, boolean z) {
        C3749jt jtVar;
        String str = "_lte";
        if (z) {
            str = "_se";
        }
        C3749jt c = m15977e().m16517c(aVar.m16815j(), str);
        if (c == null || c.f21342e == null) {
            jtVar = new C3749jt(aVar.m16815j(), Debug.f31904c, str, this.f21306j.mo15663l().mo18446a(), Long.valueOf(j));
        } else {
            jtVar = new C3749jt(aVar.m16815j(), Debug.f31904c, str, this.f21306j.mo15663l().mo18446a(), Long.valueOf(((Long) c.f21342e).longValue() + j));
        }
        zzbr.C3466j jVar = (zzbr.C3466j) ((AbstractC3187ed) zzbr.C3466j.m16720j().m16712a(str).m16713a(this.f21306j.mo15663l().mo18446a()).m16710b(((Long) jtVar.f21342e).longValue()).mo17899t());
        boolean z2 = false;
        int a = C3745jp.m15948a(aVar, str);
        if (a >= 0) {
            aVar.m16860a(a, jVar);
            z2 = true;
        }
        if (!z2) {
            aVar.m16856a(jVar);
        }
        if (j > 0) {
            m15977e().m16541a(jtVar);
            String str2 = "lifetime";
            if (z) {
                str2 = "session-scoped";
            }
            this.f21306j.mo15690D_().m16432w().m16427a("Updated engagement user property. scope, value", str2, jtVar.f21342e);
        }
    }

    /* renamed from: a */
    private final boolean m16011a(zzbr.C3452c.C3453a aVar, zzbr.C3452c.C3453a aVar2) {
        C2793aa.m19042b("_e".equals(aVar.m17079c()));
        m15974h();
        zzbr.C3456e a = C3745jp.m15951a((zzbr.C3452c) ((AbstractC3187ed) aVar.mo17899t()), "_sc");
        String str = null;
        String c = a == null ? null : a.m17055c();
        m15974h();
        zzbr.C3456e a2 = C3745jp.m15951a((zzbr.C3452c) ((AbstractC3187ed) aVar2.mo17899t()), "_pc");
        if (a2 != null) {
            str = a2.m17055c();
        }
        if (str == null || !str.equals(c)) {
            return false;
        }
        m15989b(aVar, aVar2);
        return true;
    }

    /* renamed from: b */
    private final void m15989b(zzbr.C3452c.C3453a aVar, zzbr.C3452c.C3453a aVar2) {
        C2793aa.m19042b("_e".equals(aVar.m17079c()));
        m15974h();
        zzbr.C3456e a = C3745jp.m15951a((zzbr.C3452c) ((AbstractC3187ed) aVar.mo17899t()), "_et");
        if (a.m17053d() && a.m17052e() > 0) {
            long e = a.m17052e();
            m15974h();
            zzbr.C3456e a2 = C3745jp.m15951a((zzbr.C3452c) ((AbstractC3187ed) aVar2.mo17899t()), "_et");
            if (a2 != null && a2.m17052e() > 0) {
                e += a2.m17052e();
            }
            m15974h();
            C3745jp.m15952a(aVar2, "_et", Long.valueOf(e));
            m15974h();
            C3745jp.m15952a(aVar, "_fr", (Object) 1L);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static void m16010a(zzbr.C3452c.C3453a aVar, @NonNull String str) {
        List<zzbr.C3456e> a = aVar.m17090a();
        for (int i = 0; i < a.size(); i++) {
            if (str.equals(a.get(i).m17067a())) {
                aVar.m17081b(i);
                return;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static void m16012a(zzbr.C3452c.C3453a aVar, int i, String str) {
        List<zzbr.C3456e> a = aVar.m17090a();
        for (int i2 = 0; i2 < a.size(); i2++) {
            if ("_err".equals(a.get(i2).m17067a())) {
                return;
            }
        }
        aVar.m17084a((zzbr.C3456e) ((AbstractC3187ed) zzbr.C3456e.m17049h().m17041a("_err").m17042a(Long.valueOf(i).longValue()).mo17899t())).m17084a((zzbr.C3456e) ((AbstractC3187ed) zzbr.C3456e.m17049h().m17041a("_ev").m17039b(str).mo17899t()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0158, code lost:
        r8.f21306j.m16326c().f20832e.m16397a(r8.f21306j.mo15663l().mo18446a());
     */
    /* JADX WARN: Finally extract failed */
    @com.google.android.gms.common.util.VisibleForTesting
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16016a(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3740jl.m16016a(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    /* renamed from: y */
    private final boolean m15962y() {
        m15964w();
        m15971k();
        return m15977e().m16490v_() || !TextUtils.isEmpty(m15977e().m16510f());
    }

    @WorkerThread
    /* renamed from: a */
    private final void m16007a(C3625fe feVar) {
        ArrayMap aVar;
        m15964w();
        if (!TextUtils.isEmpty(feVar.m16279e()) || !TextUtils.isEmpty(feVar.m16276f())) {
            C3763kg b = this.f21306j.m16329b();
            Uri.Builder builder = new Uri.Builder();
            String e = feVar.m16279e();
            if (TextUtils.isEmpty(e)) {
                e = feVar.m16276f();
            }
            Uri.Builder encodedAuthority = builder.scheme(C3769o.f21476h.m16482a(null)).encodedAuthority(C3769o.f21477i.m16482a(null));
            String valueOf = String.valueOf(e);
            encodedAuthority.path(valueOf.length() != 0 ? "config/app/".concat(valueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", feVar.m16282d()).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", String.valueOf(b.m15829b()));
            String uri = builder.build().toString();
            try {
                URL url = new URL(uri);
                this.f21306j.mo15690D_().m16431x().m16428a("Fetching remote configuration", feVar.m16286c());
                C3083ap.C3086b a = m15981c().m16381a(feVar.m16286c());
                String b2 = m15981c().m16377b(feVar.m16286c());
                if (a == null || TextUtils.isEmpty(b2)) {
                    aVar = null;
                } else {
                    ArrayMap aVar2 = new ArrayMap();
                    aVar2.put(HttpHeaders.HEAD_KEY_IF_MODIFIED_SINCE, b2);
                    aVar = aVar2;
                }
                this.f21314r = true;
                C3594ea d = m15979d();
                String c = feVar.m16286c();
                C3742jm jmVar = new C3742jm(this);
                d.mo15665j();
                d.m16022w();
                C2793aa.m19050a(url);
                C2793aa.m19050a(jmVar);
                d.mo15689E_().m16356b(new RunnableC3599ef(d, c, url, null, aVar, jmVar));
            } catch (MalformedURLException unused) {
                this.f21306j.mo15690D_().m16450J_().m16427a("Failed to parse config URL. Not fetching. appId", C3589dw.m16443a(feVar.m16286c()), uri);
            }
        } else {
            m15994a(feVar.m16286c(), 204, null, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
        r6.f21306j.m16326c().f20832e.m16397a(r6.f21306j.mo15663l().mo18446a());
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
    public final void m15994a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3740jl.m15994a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @WorkerThread
    /* renamed from: z */
    private final void m15961z() {
        long j;
        long j2;
        m15964w();
        m15971k();
        if (m16018C() || this.f21306j.m16329b().m15834a(C3769o.f21453aj)) {
            if (this.f21310n > 0) {
                long abs = 3600000 - Math.abs(this.f21306j.mo15663l().mo18445b() - this.f21310n);
                if (abs > 0) {
                    this.f21306j.mo15690D_().m16431x().m16428a("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                    m15966u().m16418b();
                    m15965v().m16027b();
                    return;
                }
                this.f21310n = 0L;
            }
            if (!this.f21306j.m16343G() || !m15962y()) {
                this.f21306j.mo15690D_().m16431x().m16429a("Nothing to upload or uploading impossible");
                m15966u().m16418b();
                m15965v().m16027b();
                return;
            }
            long a = this.f21306j.mo15663l().mo18446a();
            long max = Math.max(0L, C3769o.f21396D.m16482a(null).longValue());
            boolean z = m15977e().m16489w_() || m15977e().m16497r_();
            if (z) {
                String w = this.f21306j.m16329b().m15803w();
                if (TextUtils.isEmpty(w) || ".none.".equals(w)) {
                    j = Math.max(0L, C3769o.f21492x.m16482a(null).longValue());
                } else {
                    j = Math.max(0L, C3769o.f21493y.m16482a(null).longValue());
                }
            } else {
                j = Math.max(0L, C3769o.f21491w.m16482a(null).longValue());
            }
            long a2 = this.f21306j.m16326c().f20830c.m16398a();
            long a3 = this.f21306j.m16326c().f20831d.m16398a();
            long max2 = Math.max(m15977e().m16493t_(), m15977e().m16491u_());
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
                if (!m15974h().m15956a(max3, j)) {
                    j2 = max3 + j;
                }
                if (abs4 != 0 && abs4 >= abs2) {
                    int i = 0;
                    while (true) {
                        if (i >= Math.min(20, Math.max(0, C3769o.f21398F.m16482a(null).intValue()))) {
                            j2 = 0;
                            break;
                        }
                        j2 += Math.max(0L, C3769o.f21397E.m16482a(null).longValue()) * (1 << i);
                        if (j2 > abs4) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (j2 == 0) {
                this.f21306j.mo15690D_().m16431x().m16429a("Next upload time is 0");
                m15966u().m16418b();
                m15965v().m16027b();
            } else if (!m15979d().m16422b()) {
                this.f21306j.mo15690D_().m16431x().m16429a("No network");
                m15966u().m16420a();
                m15965v().m16027b();
            } else {
                long a4 = this.f21306j.m16326c().f20832e.m16398a();
                long max4 = Math.max(0L, C3769o.f21489u.m16482a(null).longValue());
                if (!m15974h().m15956a(a4, max4)) {
                    j2 = Math.max(j2, a4 + max4);
                }
                m15966u().m16418b();
                long a5 = j2 - this.f21306j.mo15663l().mo18446a();
                if (a5 <= 0) {
                    a5 = Math.max(0L, C3769o.f21494z.m16482a(null).longValue());
                    this.f21306j.m16326c().f20830c.m16397a(this.f21306j.mo15663l().mo18446a());
                }
                this.f21306j.mo15690D_().m16431x().m16428a("Upload scheduled in approximately ms", Long.valueOf(a5));
                m15965v().m16028a(a5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m15996a(Runnable runnable) {
        m15964w();
        if (this.f21311o == null) {
            this.f21311o = new ArrayList();
        }
        this.f21311o.add(runnable);
    }

    @WorkerThread
    /* renamed from: A */
    private final void m16020A() {
        m15964w();
        if (this.f21314r || this.f21315s || this.f21316t) {
            this.f21306j.mo15690D_().m16431x().m16426a("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f21314r), Boolean.valueOf(this.f21315s), Boolean.valueOf(this.f21316t));
            return;
        }
        this.f21306j.mo15690D_().m16431x().m16429a("Stopping uploading service(s)");
        List<Runnable> list = this.f21311o;
        if (list != null) {
            for (Runnable runnable : list) {
                runnable.run();
            }
            this.f21311o.clear();
        }
    }

    @WorkerThread
    /* renamed from: b */
    private final Boolean m15988b(C3625fe feVar) {
        try {
            if (feVar.m16258m() != -2147483648L) {
                if (feVar.m16258m() == C2775c.m19172a(this.f21306j.mo15686H_()).m19173b(feVar.m16286c(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = C2775c.m19172a(this.f21306j.mo15686H_()).m19173b(feVar.m16286c(), 0).versionName;
                if (feVar.m16260l() != null && feVar.m16260l().equals(str)) {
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
    private final boolean m16019B() {
        FileLock fileLock;
        m15964w();
        if (!this.f21306j.m16329b().m15834a(C3769o.f21426aG) || (fileLock = this.f21317u) == null || !fileLock.isValid()) {
            try {
                this.f21318v = new RandomAccessFile(new File(this.f21306j.mo15686H_().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.f21317u = this.f21318v.tryLock();
                if (this.f21317u != null) {
                    this.f21306j.mo15690D_().m16431x().m16429a("Storage concurrent access okay");
                    return true;
                }
                this.f21306j.mo15690D_().m16450J_().m16429a("Storage concurrent data access panic");
                return false;
            } catch (FileNotFoundException e) {
                this.f21306j.mo15690D_().m16450J_().m16428a("Failed to acquire storage lock", e);
                return false;
            } catch (IOException e2) {
                this.f21306j.mo15690D_().m16450J_().m16428a("Failed to access storage lock file", e2);
                return false;
            } catch (OverlappingFileLockException e3) {
                this.f21306j.mo15690D_().m16436e().m16428a("Storage lock already acquired", e3);
                return false;
            }
        } else {
            this.f21306j.mo15690D_().m16431x().m16429a("Storage concurrent access okay");
            return true;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    private final int m15992a(FileChannel fileChannel) {
        m15964w();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f21306j.mo15690D_().m16450J_().m16429a("Bad channel to read from");
            return 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int read = fileChannel.read(allocate);
            if (read != 4) {
                if (read != -1) {
                    this.f21306j.mo15690D_().m16436e().m16428a("Unexpected data length. Bytes read", Integer.valueOf(read));
                }
                return 0;
            }
            allocate.flip();
            return allocate.getInt();
        } catch (IOException e) {
            this.f21306j.mo15690D_().m16450J_().m16428a("Failed to read from channel", e);
            return 0;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    private final boolean m16015a(int i, FileChannel fileChannel) {
        m15964w();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f21306j.mo15690D_().m16450J_().m16429a("Bad channel to read from");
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
                this.f21306j.mo15690D_().m16450J_().m16428a("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e) {
            this.f21306j.mo15690D_().m16450J_().m16428a("Failed to write to channel", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: o */
    public final void m15969o() {
        m15964w();
        m15971k();
        if (!this.f21309m) {
            this.f21309m = true;
            m15964w();
            m15971k();
            if ((this.f21306j.m16329b().m15834a(C3769o.f21453aj) || m16018C()) && m16019B()) {
                int a = m15992a(this.f21318v);
                int E = this.f21306j.m16309y().m16465E();
                m15964w();
                if (a > E) {
                    this.f21306j.mo15690D_().m16450J_().m16427a("Panic: can't downgrade version. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                } else if (a < E) {
                    if (m16015a(E, this.f21318v)) {
                        this.f21306j.mo15690D_().m16431x().m16427a("Storage version upgraded. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                    } else {
                        this.f21306j.mo15690D_().m16450J_().m16427a("Storage version upgrade failed. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                    }
                }
            }
        }
        if (!this.f21308l && !this.f21306j.m16329b().m15834a(C3769o.f21453aj)) {
            this.f21306j.mo15690D_().m16433v().m16429a("This instance being marked as an uploader");
            this.f21308l = true;
            m15961z();
        }
    }

    @WorkerThread
    /* renamed from: C */
    private final boolean m16018C() {
        m15964w();
        m15971k();
        return this.f21308l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m16000a(zzm zzmVar) {
        if (this.f21319w != null) {
            this.f21320x = new ArrayList();
            this.f21320x.addAll(this.f21319w);
        }
        C3566d e = m15977e();
        String str = zzmVar.f21520a;
        C2793aa.m19048a(str);
        e.mo15665j();
        e.m16022w();
        try {
            SQLiteDatabase e2 = e.m16513e();
            String[] strArr = {str};
            int delete = e2.delete("apps", "app_id=?", strArr) + 0 + e2.delete("events", "app_id=?", strArr) + e2.delete("user_attributes", "app_id=?", strArr) + e2.delete("conditional_properties", "app_id=?", strArr) + e2.delete("raw_events", "app_id=?", strArr) + e2.delete("raw_events_metadata", "app_id=?", strArr) + e2.delete("queue", "app_id=?", strArr) + e2.delete("audience_filter_values", "app_id=?", strArr) + e2.delete("main_event_params", "app_id=?", strArr);
            if (delete > 0) {
                e.mo15690D_().m16431x().m16427a("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e3) {
            e.mo15690D_().m16450J_().m16427a("Error resetting analytics data. appId, error", C3589dw.m16443a(str), e3);
        }
        if (!C3334jf.m17419b() || !this.f21306j.m16329b().m15834a(C3769o.f21433aN)) {
            zzm a = m16013a(this.f21306j.mo15686H_(), zzmVar.f21520a, zzmVar.f21521b, zzmVar.f21527h, zzmVar.f21534o, zzmVar.f21535p, zzmVar.f21532m, zzmVar.f21537r, zzmVar.f21541v);
            if (zzmVar.f21527h) {
                m15984b(a);
            }
        } else if (zzmVar.f21527h) {
            m15984b(zzmVar);
        }
    }

    /* renamed from: a */
    private final zzm m16013a(Context context, String str, String str2, boolean z, boolean z2, boolean z3, long j, String str3, String str4) {
        String str5;
        int i;
        String str6 = "Unknown";
        String str7 = "Unknown";
        String str8 = "Unknown";
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            this.f21306j.mo15690D_().m16450J_().m16429a("PackageManager is null, can not log app install information");
            return null;
        }
        try {
            str6 = packageManager.getInstallerPackageName(str);
        } catch (IllegalArgumentException unused) {
            this.f21306j.mo15690D_().m16450J_().m16428a("Error retrieving installer package name. appId", C3589dw.m16443a(str));
        }
        if (str6 == null) {
            str5 = "manual_install";
        } else {
            str5 = "com.android.vending".equals(str6) ? "" : str6;
        }
        try {
            PackageInfo b = C2775c.m19172a(context).m19173b(str, 0);
            if (b != null) {
                CharSequence b2 = C2775c.m19172a(context).m19174b(str);
                if (!TextUtils.isEmpty(b2)) {
                    str8 = b2.toString();
                }
                String str9 = b.versionName;
                i = b.versionCode;
                str7 = str9;
            } else {
                i = Integer.MIN_VALUE;
            }
            this.f21306j.mo15693A_();
            long j2 = 0;
            if (this.f21306j.m16329b().m15813i(str)) {
                j2 = j;
            }
            return new zzm(str, str2, str7, i, str5, this.f21306j.m16329b().m15829b(), this.f21306j.m16320i().m15919a(context, str), (String) null, z, false, "", 0L, j2, 0, z2, z3, false, str3, (Boolean) null, 0L, (List<String>) null, (!C3351jw.m17398b() || !this.f21306j.m16329b().m15818e(str, C3769o.f21428aI)) ? null : str4);
        } catch (PackageManager.NameNotFoundException unused2) {
            this.f21306j.mo15690D_().m16450J_().m16427a("Error retrieving newly installed package info. appId, appName", C3589dw.m16443a(str), str8);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16001a(zzkj zzkjVar, zzm zzmVar) {
        C3756k a;
        m15964w();
        m15971k();
        if (TextUtils.isEmpty(zzmVar.f21521b) && TextUtils.isEmpty(zzmVar.f21537r)) {
            return;
        }
        if (!zzmVar.f21527h) {
            m15980c(zzmVar);
            return;
        }
        int c = this.f21306j.m16320i().m15876c(zzkjVar.f21512a);
        if (c != 0) {
            this.f21306j.m16320i();
            this.f21306j.m16320i().m15897a(zzmVar.f21520a, c, "_ev", C3748js.m15896a(zzkjVar.f21512a, 24, true), zzkjVar.f21512a != null ? zzkjVar.f21512a.length() : 0);
            return;
        }
        int b = this.f21306j.m16320i().m15881b(zzkjVar.f21512a, zzkjVar.m15654a());
        if (b != 0) {
            this.f21306j.m16320i();
            String a2 = C3748js.m15896a(zzkjVar.f21512a, 24, true);
            Object a3 = zzkjVar.m15654a();
            this.f21306j.m16320i().m15897a(zzmVar.f21520a, b, "_ev", a2, (a3 == null || (!(a3 instanceof String) && !(a3 instanceof CharSequence))) ? 0 : String.valueOf(a3).length());
            return;
        }
        Object c2 = this.f21306j.m16320i().m15875c(zzkjVar.f21512a, zzkjVar.m15654a());
        if (c2 != null) {
            if ("_sid".equals(zzkjVar.f21512a) && this.f21306j.m16329b().m15809m(zzmVar.f21520a)) {
                long j = zzkjVar.f21513b;
                String str = zzkjVar.f21516e;
                long j2 = 0;
                C3749jt c3 = m15977e().m16517c(zzmVar.f21520a, "_sno");
                if (c3 == null || !(c3.f21342e instanceof Long)) {
                    if (c3 != null) {
                        this.f21306j.mo15690D_().m16436e().m16428a("Retrieved last session number from database does not contain a valid (long) value", c3.f21342e);
                    }
                    if (this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21418Z) && (a = m15977e().m16531a(zzmVar.f21520a, "_s")) != null) {
                        j2 = a.f21356c;
                        this.f21306j.mo15690D_().m16431x().m16428a("Backfill the session number. Last used session number", Long.valueOf(j2));
                    }
                } else {
                    j2 = ((Long) c3.f21342e).longValue();
                }
                m16001a(new zzkj("_sno", j, Long.valueOf(j2 + 1), str), zzmVar);
            }
            C3749jt jtVar = new C3749jt(zzmVar.f21520a, zzkjVar.f21516e, zzkjVar.f21512a, zzkjVar.f21513b, c2);
            this.f21306j.mo15690D_().m16432w().m16427a("Setting user property", this.f21306j.m16319j().m16452c(jtVar.f21340c), c2);
            m15977e().m16525b();
            try {
                m15980c(zzmVar);
                boolean a4 = m15977e().m16541a(jtVar);
                m15977e().m16519c();
                if (a4) {
                    this.f21306j.mo15690D_().m16432w().m16427a("User property set", this.f21306j.m16319j().m16452c(jtVar.f21340c), jtVar.f21342e);
                } else {
                    this.f21306j.mo15690D_().m16450J_().m16427a("Too many unique user properties are set. Ignoring user property", this.f21306j.m16319j().m16452c(jtVar.f21340c), jtVar.f21342e);
                    this.f21306j.m16320i().m15897a(zzmVar.f21520a, 9, (String) null, (String) null, 0);
                }
            } finally {
                m15977e().m16499q_();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m15985b(zzkj zzkjVar, zzm zzmVar) {
        m15964w();
        m15971k();
        if (TextUtils.isEmpty(zzmVar.f21521b) && TextUtils.isEmpty(zzmVar.f21537r)) {
            return;
        }
        if (!zzmVar.f21527h) {
            m15980c(zzmVar);
        } else if (!this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21450ag)) {
            this.f21306j.mo15690D_().m16432w().m16428a("Removing user property", this.f21306j.m16319j().m16452c(zzkjVar.f21512a));
            m15977e().m16525b();
            try {
                m15980c(zzmVar);
                m15977e().m16523b(zzmVar.f21520a, zzkjVar.f21512a);
                m15977e().m16519c();
                this.f21306j.mo15690D_().m16432w().m16428a("User property removed", this.f21306j.m16319j().m16452c(zzkjVar.f21512a));
            } finally {
            }
        } else if (!"_npa".equals(zzkjVar.f21512a) || zzmVar.f21538s == null) {
            this.f21306j.mo15690D_().m16432w().m16428a("Removing user property", this.f21306j.m16319j().m16452c(zzkjVar.f21512a));
            m15977e().m16525b();
            try {
                m15980c(zzmVar);
                m15977e().m16523b(zzmVar.f21520a, zzkjVar.f21512a);
                m15977e().m16519c();
                this.f21306j.mo15690D_().m16432w().m16428a("User property removed", this.f21306j.m16319j().m16452c(zzkjVar.f21512a));
            } finally {
            }
        } else {
            this.f21306j.mo15690D_().m16432w().m16429a("Falling back to manifest metadata value for ad personalization");
            m16001a(new zzkj("_npa", this.f21306j.mo15663l().mo18446a(), Long.valueOf(zzmVar.f21538s.booleanValue() ? 1L : 0L), Debug.f31904c), zzmVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16006a(AbstractC3736jh jhVar) {
        this.f21312p++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public final void m15968r() {
        this.f21313q++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public final C3622fb m15967s() {
        return this.f21306j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m15984b(zzm zzmVar) {
        int i;
        C3756k kVar;
        long j;
        PackageInfo packageInfo;
        long j2;
        long j3;
        long j4;
        boolean z;
        C3749jt c;
        m15964w();
        m15971k();
        C2793aa.m19050a(zzmVar);
        C2793aa.m19048a(zzmVar.f21520a);
        if (!TextUtils.isEmpty(zzmVar.f21521b) || !TextUtils.isEmpty(zzmVar.f21537r)) {
            C3625fe b = m15977e().m16524b(zzmVar.f21520a);
            if (b != null && TextUtils.isEmpty(b.m16279e()) && !TextUtils.isEmpty(zzmVar.f21521b)) {
                b.m16269h(0L);
                m15977e().m16542a(b);
                m15981c().m16373d(zzmVar.f21520a);
            }
            if (!zzmVar.f21527h) {
                m15980c(zzmVar);
                return;
            }
            long j5 = zzmVar.f21532m;
            if (j5 == 0) {
                j5 = this.f21306j.mo15663l().mo18446a();
            }
            if (this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21450ag)) {
                this.f21306j.m16310x().m16077e();
            }
            int i2 = zzmVar.f21533n;
            if (i2 == 0 || i2 == 1) {
                i = i2;
            } else {
                this.f21306j.mo15690D_().m16436e().m16427a("Incorrect app type, assuming installed app. appId, appType", C3589dw.m16443a(zzmVar.f21520a), Integer.valueOf(i2));
                i = 0;
            }
            m15977e().m16525b();
            try {
                long j6 = 1;
                if (this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21450ag) && ((c = m15977e().m16517c(zzmVar.f21520a, "_npa")) == null || Debug.f31904c.equals(c.f21339b))) {
                    if (zzmVar.f21538s != null) {
                        if (!zzmVar.f21538s.booleanValue()) {
                            j6 = 0;
                        }
                        zzkj zzkjVar = new zzkj("_npa", j5, Long.valueOf(j6), Debug.f31904c);
                        if (c == null || !c.f21342e.equals(zzkjVar.f21514c)) {
                            m16001a(zzkjVar, zzmVar);
                        }
                    } else if (c != null) {
                        m15985b(new zzkj("_npa", j5, null, Debug.f31904c), zzmVar);
                    }
                }
                C3625fe b2 = m15977e().m16524b(zzmVar.f21520a);
                ApplicationInfo applicationInfo = null;
                if (b2 != null) {
                    this.f21306j.m16320i();
                    if (C3748js.m15890a(zzmVar.f21521b, b2.m16279e(), zzmVar.f21537r, b2.m16276f())) {
                        this.f21306j.mo15690D_().m16436e().m16428a("New GMP App Id passed in. Removing cached database data. appId", C3589dw.m16443a(b2.m16286c()));
                        C3566d e = m15977e();
                        String c2 = b2.m16286c();
                        e.m16022w();
                        e.mo15665j();
                        C2793aa.m19048a(c2);
                        try {
                            SQLiteDatabase e2 = e.m16513e();
                            String[] strArr = {c2};
                            int delete = e2.delete("events", "app_id=?", strArr) + 0 + e2.delete("user_attributes", "app_id=?", strArr) + e2.delete("conditional_properties", "app_id=?", strArr) + e2.delete("apps", "app_id=?", strArr) + e2.delete("raw_events", "app_id=?", strArr) + e2.delete("raw_events_metadata", "app_id=?", strArr) + e2.delete("event_filters", "app_id=?", strArr) + e2.delete("property_filters", "app_id=?", strArr) + e2.delete("audience_filter_values", "app_id=?", strArr);
                            if (delete > 0) {
                                e.mo15690D_().m16431x().m16427a("Deleted application data. app, records", c2, Integer.valueOf(delete));
                            }
                        } catch (SQLiteException e3) {
                            e.mo15690D_().m16450J_().m16427a("Error deleting application data. appId, error", C3589dw.m16443a(c2), e3);
                        }
                        b2 = null;
                    }
                }
                if (b2 != null) {
                    if (((b2.m16258m() == -2147483648L || b2.m16258m() == zzmVar.f21529j) ? false : true) || (b2.m16258m() == -2147483648L && b2.m16260l() != null && !b2.m16260l().equals(zzmVar.f21522c))) {
                        Bundle bundle = new Bundle();
                        bundle.putString("_pv", b2.m16260l());
                        m16003a(new zzan("_au", new zzam(bundle), Debug.f31904c, j5), zzmVar);
                    }
                }
                m15980c(zzmVar);
                if (i == 0) {
                    kVar = m15977e().m16531a(zzmVar.f21520a, "_f");
                } else {
                    kVar = i == 1 ? m15977e().m16531a(zzmVar.f21520a, "_v") : null;
                }
                if (kVar == null) {
                    long j7 = ((j5 / 3600000) + 1) * 3600000;
                    if (i == 0) {
                        j = 1;
                        m16001a(new zzkj("_fot", j5, Long.valueOf(j7), Debug.f31904c), zzmVar);
                        if (this.f21306j.m16329b().m15812j(zzmVar.f21521b)) {
                            m15964w();
                            this.f21306j.m16323f().m16386a(zzmVar.f21520a);
                        }
                        m15964w();
                        m15971k();
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("_c", 1L);
                        bundle2.putLong("_r", 1L);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        if (this.f21306j.m16329b().m15806p(zzmVar.f21520a)) {
                            bundle2.putLong("_et", 1L);
                        }
                        if (zzmVar.f21536q) {
                            bundle2.putLong("_dac", 1L);
                        }
                        C3566d e4 = m15977e();
                        String str = zzmVar.f21520a;
                        C2793aa.m19048a(str);
                        e4.mo15665j();
                        e4.m16022w();
                        long h = e4.m16505h(str, "first_open_count");
                        if (this.f21306j.mo15686H_().getPackageManager() == null) {
                            this.f21306j.mo15690D_().m16450J_().m16428a("PackageManager is null, first open report might be inaccurate. appId", C3589dw.m16443a(zzmVar.f21520a));
                            j3 = h;
                            j4 = 0;
                        } else {
                            try {
                                packageInfo = C2775c.m19172a(this.f21306j.mo15686H_()).m19173b(zzmVar.f21520a, 0);
                            } catch (PackageManager.NameNotFoundException e5) {
                                this.f21306j.mo15690D_().m16450J_().m16427a("Package info is null, first open report might be inaccurate. appId", C3589dw.m16443a(zzmVar.f21520a), e5);
                                packageInfo = null;
                            }
                            if (packageInfo == null) {
                                j2 = h;
                            } else if (packageInfo.firstInstallTime != 0) {
                                if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                    if (!this.f21306j.m16329b().m15834a(C3769o.f21434aO)) {
                                        bundle2.putLong("_uwa", 1L);
                                    } else if (h == 0) {
                                        bundle2.putLong("_uwa", 1L);
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                                j2 = h;
                                m16001a(new zzkj("_fi", j5, Long.valueOf(z ? 1L : 0L), Debug.f31904c), zzmVar);
                            } else {
                                j2 = h;
                            }
                            try {
                                applicationInfo = C2775c.m19172a(this.f21306j.mo15686H_()).m19177a(zzmVar.f21520a, 0);
                            } catch (PackageManager.NameNotFoundException e6) {
                                this.f21306j.mo15690D_().m16450J_().m16427a("Application info is null, first open report might be inaccurate. appId", C3589dw.m16443a(zzmVar.f21520a), e6);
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
                        m16003a(new zzan("_f", new zzam(bundle2), Debug.f31904c, j5), zzmVar);
                    } else {
                        j = 1;
                        if (i == 1) {
                            m16001a(new zzkj("_fvt", j5, Long.valueOf(j7), Debug.f31904c), zzmVar);
                            m15964w();
                            m15971k();
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("_c", 1L);
                            bundle3.putLong("_r", 1L);
                            if (this.f21306j.m16329b().m15806p(zzmVar.f21520a)) {
                                bundle3.putLong("_et", 1L);
                            }
                            if (zzmVar.f21536q) {
                                bundle3.putLong("_dac", 1L);
                            }
                            m16003a(new zzan("_v", new zzam(bundle3), Debug.f31904c, j5), zzmVar);
                        }
                    }
                    if (!this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21449af)) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("_et", j);
                        if (this.f21306j.m16329b().m15806p(zzmVar.f21520a)) {
                            bundle4.putLong("_fr", j);
                        }
                        m16003a(new zzan("_e", new zzam(bundle4), Debug.f31904c, j5), zzmVar);
                    }
                } else if (zzmVar.f21528i) {
                    m16003a(new zzan("_cd", new zzam(new Bundle()), Debug.f31904c, j5), zzmVar);
                }
                m15977e().m16519c();
            } finally {
                m15977e().m16499q_();
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final zzm m15995a(String str) {
        C3625fe b = m15977e().m16524b(str);
        if (b == null || TextUtils.isEmpty(b.m16260l())) {
            this.f21306j.mo15690D_().m16432w().m16428a("No app data available; dropping", str);
            return null;
        }
        Boolean b2 = m15988b(b);
        if (b2 == null || b2.booleanValue()) {
            return new zzm(str, b.m16279e(), b.m16260l(), b.m16258m(), b.m16256n(), b.m16254o(), b.m16252p(), (String) null, b.m16249r(), false, b.m16267i(), b.m16301E(), 0L, 0, b.m16300F(), b.m16299G(), false, b.m16276f(), b.m16298H(), b.m16250q(), b.m16297I(), (!C3351jw.m17398b() || !this.f21306j.m16329b().m15818e(str, C3769o.f21428aI)) ? null : b.m16273g());
        }
        this.f21306j.mo15690D_().m16450J_().m16428a("App version does not match; dropping. appId", C3589dw.m16443a(str));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m15998a(zzv zzvVar) {
        zzm a = m15995a(zzvVar.f21542a);
        if (a != null) {
            m15997a(zzvVar, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m15997a(zzv zzvVar, zzm zzmVar) {
        C2793aa.m19050a(zzvVar);
        C2793aa.m19048a(zzvVar.f21542a);
        C2793aa.m19050a(zzvVar.f21543b);
        C2793aa.m19050a(zzvVar.f21544c);
        C2793aa.m19048a(zzvVar.f21544c.f21512a);
        m15964w();
        m15971k();
        if (TextUtils.isEmpty(zzmVar.f21521b) && TextUtils.isEmpty(zzmVar.f21537r)) {
            return;
        }
        if (!zzmVar.f21527h) {
            m15980c(zzmVar);
            return;
        }
        zzv zzvVar2 = new zzv(zzvVar);
        boolean z = false;
        zzvVar2.f21546e = false;
        m15977e().m16525b();
        try {
            zzv d = m15977e().m16514d(zzvVar2.f21542a, zzvVar2.f21544c.f21512a);
            if (d != null && !d.f21543b.equals(zzvVar2.f21543b)) {
                this.f21306j.mo15690D_().m16436e().m16426a("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f21306j.m16319j().m16452c(zzvVar2.f21544c.f21512a), zzvVar2.f21543b, d.f21543b);
            }
            if (d != null && d.f21546e) {
                zzvVar2.f21543b = d.f21543b;
                zzvVar2.f21545d = d.f21545d;
                zzvVar2.f21549h = d.f21549h;
                zzvVar2.f21547f = d.f21547f;
                zzvVar2.f21550i = d.f21550i;
                zzvVar2.f21546e = d.f21546e;
                zzvVar2.f21544c = new zzkj(zzvVar2.f21544c.f21512a, d.f21544c.f21513b, zzvVar2.f21544c.m15654a(), d.f21544c.f21516e);
            } else if (TextUtils.isEmpty(zzvVar2.f21547f)) {
                zzvVar2.f21544c = new zzkj(zzvVar2.f21544c.f21512a, zzvVar2.f21545d, zzvVar2.f21544c.m15654a(), zzvVar2.f21544c.f21516e);
                zzvVar2.f21546e = true;
                z = true;
            }
            if (zzvVar2.f21546e) {
                zzkj zzkjVar = zzvVar2.f21544c;
                C3749jt jtVar = new C3749jt(zzvVar2.f21542a, zzvVar2.f21543b, zzkjVar.f21512a, zzkjVar.f21513b, zzkjVar.m15654a());
                if (m15977e().m16541a(jtVar)) {
                    this.f21306j.mo15690D_().m16432w().m16426a("User property updated immediately", zzvVar2.f21542a, this.f21306j.m16319j().m16452c(jtVar.f21340c), jtVar.f21342e);
                } else {
                    this.f21306j.mo15690D_().m16450J_().m16426a("(2)Too many active user properties, ignoring", C3589dw.m16443a(zzvVar2.f21542a), this.f21306j.m16319j().m16452c(jtVar.f21340c), jtVar.f21342e);
                }
                if (z && zzvVar2.f21550i != null) {
                    m15986b(new zzan(zzvVar2.f21550i, zzvVar2.f21545d), zzmVar);
                }
            }
            if (m15977e().m16538a(zzvVar2)) {
                this.f21306j.mo15690D_().m16432w().m16426a("Conditional property added", zzvVar2.f21542a, this.f21306j.m16319j().m16452c(zzvVar2.f21544c.f21512a), zzvVar2.f21544c.m15654a());
            } else {
                this.f21306j.mo15690D_().m16450J_().m16426a("Too many conditional properties, ignoring", C3589dw.m16443a(zzvVar2.f21542a), this.f21306j.m16319j().m16452c(zzvVar2.f21544c.f21512a), zzvVar2.f21544c.m15654a());
            }
            m15977e().m16519c();
        } finally {
            m15977e().m16499q_();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m15983b(zzv zzvVar) {
        zzm a = m15995a(zzvVar.f21542a);
        if (a != null) {
            m15982b(zzvVar, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m15982b(zzv zzvVar, zzm zzmVar) {
        C2793aa.m19050a(zzvVar);
        C2793aa.m19048a(zzvVar.f21542a);
        C2793aa.m19050a(zzvVar.f21544c);
        C2793aa.m19048a(zzvVar.f21544c.f21512a);
        m15964w();
        m15971k();
        if (TextUtils.isEmpty(zzmVar.f21521b) && TextUtils.isEmpty(zzmVar.f21537r)) {
            return;
        }
        if (!zzmVar.f21527h) {
            m15980c(zzmVar);
            return;
        }
        m15977e().m16525b();
        try {
            m15980c(zzmVar);
            zzv d = m15977e().m16514d(zzvVar.f21542a, zzvVar.f21544c.f21512a);
            if (d != null) {
                this.f21306j.mo15690D_().m16432w().m16427a("Removing conditional user property", zzvVar.f21542a, this.f21306j.m16319j().m16452c(zzvVar.f21544c.f21512a));
                m15977e().m16511e(zzvVar.f21542a, zzvVar.f21544c.f21512a);
                if (d.f21546e) {
                    m15977e().m16523b(zzvVar.f21542a, zzvVar.f21544c.f21512a);
                }
                if (zzvVar.f21552k != null) {
                    Bundle bundle = null;
                    if (zzvVar.f21552k.f21509b != null) {
                        bundle = zzvVar.f21552k.f21509b.m15658b();
                    }
                    m15986b(this.f21306j.m16320i().m15892a(zzvVar.f21542a, zzvVar.f21552k.f21508a, bundle, d.f21543b, zzvVar.f21552k.f21511d, true, false), zzmVar);
                }
            } else {
                this.f21306j.mo15690D_().m16436e().m16427a("Conditional user property doesn't exist", C3589dw.m16443a(zzvVar.f21542a), this.f21306j.m16319j().m16452c(zzvVar.f21544c.f21512a));
            }
            m15977e().m16519c();
        } finally {
            m15977e().m16499q_();
        }
    }

    /* renamed from: a */
    private final C3625fe m15999a(zzm zzmVar, C3625fe feVar, String str) {
        boolean z;
        if (feVar == null) {
            feVar = new C3625fe(this.f21306j, zzmVar.f21520a);
            feVar.m16293a(this.f21306j.m16320i().m15864u());
            feVar.m16277e(str);
            z = true;
        } else if (!str.equals(feVar.m16270h())) {
            feVar.m16277e(str);
            feVar.m16293a(this.f21306j.m16320i().m15864u());
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(zzmVar.f21521b, feVar.m16279e())) {
            feVar.m16288b(zzmVar.f21521b);
            z = true;
        }
        if (!TextUtils.equals(zzmVar.f21537r, feVar.m16276f())) {
            feVar.m16284c(zzmVar.f21537r);
            z = true;
        }
        if (C3351jw.m17398b() && this.f21306j.m16329b().m15818e(feVar.m16286c(), C3769o.f21428aI) && !TextUtils.equals(zzmVar.f21541v, feVar.m16273g())) {
            feVar.m16280d(zzmVar.f21541v);
            z = true;
        }
        if (!TextUtils.isEmpty(zzmVar.f21530k) && !zzmVar.f21530k.equals(feVar.m16267i())) {
            feVar.m16274f(zzmVar.f21530k);
            z = true;
        }
        if (!(zzmVar.f21524e == 0 || zzmVar.f21524e == feVar.m16254o())) {
            feVar.m16281d(zzmVar.f21524e);
            z = true;
        }
        if (!TextUtils.isEmpty(zzmVar.f21522c) && !zzmVar.f21522c.equals(feVar.m16260l())) {
            feVar.m16271g(zzmVar.f21522c);
            z = true;
        }
        if (zzmVar.f21529j != feVar.m16258m()) {
            feVar.m16285c(zzmVar.f21529j);
            z = true;
        }
        if (zzmVar.f21523d != null && !zzmVar.f21523d.equals(feVar.m16256n())) {
            feVar.m16268h(zzmVar.f21523d);
            z = true;
        }
        if (zzmVar.f21525f != feVar.m16252p()) {
            feVar.m16278e(zzmVar.f21525f);
            z = true;
        }
        if (zzmVar.f21527h != feVar.m16249r()) {
            feVar.m16291a(zzmVar.f21527h);
            z = true;
        }
        if (!TextUtils.isEmpty(zzmVar.f21526g) && !zzmVar.f21526g.equals(feVar.m16303C())) {
            feVar.m16265i(zzmVar.f21526g);
            z = true;
        }
        if (zzmVar.f21531l != feVar.m16301E()) {
            feVar.m16251p(zzmVar.f21531l);
            z = true;
        }
        if (zzmVar.f21534o != feVar.m16300F()) {
            feVar.m16287b(zzmVar.f21534o);
            z = true;
        }
        if (zzmVar.f21535p != feVar.m16299G()) {
            feVar.m16283c(zzmVar.f21535p);
            z = true;
        }
        if (this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21450ag) && zzmVar.f21538s != feVar.m16298H()) {
            feVar.m16294a(zzmVar.f21538s);
            z = true;
        }
        if (!(zzmVar.f21539t == 0 || zzmVar.f21539t == feVar.m16250q())) {
            feVar.m16275f(zzmVar.f21539t);
            z = true;
        }
        if (z) {
            m15977e().m16542a(feVar);
        }
        return feVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final C3625fe m15980c(zzm zzmVar) {
        m15964w();
        m15971k();
        C2793aa.m19050a(zzmVar);
        C2793aa.m19048a(zzmVar.f21520a);
        C3625fe b = m15977e().m16524b(zzmVar.f21520a);
        String b2 = this.f21306j.m16326c().m16413b(zzmVar.f21520a);
        if (!C3339jk.m17414b() || !C3769o.f21436aQ.m16482a(null).booleanValue()) {
            return m15999a(zzmVar, b, b2);
        }
        if (b == null) {
            b = new C3625fe(this.f21306j, zzmVar.f21520a);
            b.m16293a(this.f21306j.m16320i().m15864u());
            b.m16277e(b2);
        } else if (!b2.equals(b.m16270h())) {
            b.m16277e(b2);
            b.m16293a(this.f21306j.m16320i().m15864u());
        }
        b.m16288b(zzmVar.f21521b);
        b.m16284c(zzmVar.f21537r);
        if (C3351jw.m17398b() && this.f21306j.m16329b().m15818e(b.m16286c(), C3769o.f21428aI)) {
            b.m16280d(zzmVar.f21541v);
        }
        if (!TextUtils.isEmpty(zzmVar.f21530k)) {
            b.m16274f(zzmVar.f21530k);
        }
        if (zzmVar.f21524e != 0) {
            b.m16281d(zzmVar.f21524e);
        }
        if (!TextUtils.isEmpty(zzmVar.f21522c)) {
            b.m16271g(zzmVar.f21522c);
        }
        b.m16285c(zzmVar.f21529j);
        if (zzmVar.f21523d != null) {
            b.m16268h(zzmVar.f21523d);
        }
        b.m16278e(zzmVar.f21525f);
        b.m16291a(zzmVar.f21527h);
        if (!TextUtils.isEmpty(zzmVar.f21526g)) {
            b.m16265i(zzmVar.f21526g);
        }
        b.m16251p(zzmVar.f21531l);
        b.m16287b(zzmVar.f21534o);
        b.m16283c(zzmVar.f21535p);
        if (this.f21306j.m16329b().m15818e(zzmVar.f21520a, C3769o.f21450ag)) {
            b.m16294a(zzmVar.f21538s);
        }
        b.m16275f(zzmVar.f21539t);
        if (b.m16296a()) {
            m15977e().m16542a(b);
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m15978d(zzm zzmVar) {
        try {
            return (String) this.f21306j.mo15689E_().m16360a(new CallableC3744jo(this, zzmVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.f21306j.mo15690D_().m16450J_().m16427a("Failed to get app instance id. appId", C3589dw.m16443a(zzmVar.f21520a), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15991a(boolean z) {
        m15961z();
    }
}
