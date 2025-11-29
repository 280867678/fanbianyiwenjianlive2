package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzca;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzlj;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzmz;
import com.google.android.gms.internal.measurement.zznq;
import com.google.android.gms.internal.measurement.zznr;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public class zzkp implements zzgw {

    /* renamed from: a */
    public static volatile zzkp f21906a;

    /* renamed from: b */
    public zzfv f21907b;

    /* renamed from: c */
    public zzfa f21908c;

    /* renamed from: d */
    public zzac f21909d;

    /* renamed from: e */
    public zzfh f21910e;

    /* renamed from: f */
    public zzkl f21911f;

    /* renamed from: g */
    public zzo f21912g;

    /* renamed from: h */
    public final zzkt f21913h;

    /* renamed from: i */
    public zzil f21914i;

    /* renamed from: j */
    public zzjv f21915j;

    /* renamed from: k */
    public final zzgb f21916k;

    /* renamed from: l */
    public boolean f21917l;

    /* renamed from: m */
    public boolean f21918m;
    @VisibleForTesting

    /* renamed from: n */
    public long f21919n;

    /* renamed from: o */
    public List<Runnable> f21920o;

    /* renamed from: p */
    public int f21921p;

    /* renamed from: q */
    public int f21922q;

    /* renamed from: r */
    public boolean f21923r;

    /* renamed from: s */
    public boolean f21924s;

    /* renamed from: t */
    public boolean f21925t;

    /* renamed from: u */
    public FileLock f21926u;

    /* renamed from: v */
    public FileChannel f21927v;

    /* renamed from: w */
    public List<Long> f21928w;

    /* renamed from: x */
    public List<Long> f21929x;

    /* renamed from: y */
    public long f21930y;

    /* renamed from: z */
    public final Map<String, zzad> f21931z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
    /* loaded from: classes.dex */
    public class zza implements zzae {

        /* renamed from: a */
        public zzcd.zzg f21932a;

        /* renamed from: b */
        public List<Long> f21933b;

        /* renamed from: c */
        public List<zzcd.zzc> f21934c;

        /* renamed from: d */
        public long f21935d;

        public zza() {
        }

        @Override // com.google.android.gms.measurement.internal.zzae
        /* renamed from: a */
        public final void mo22065a(zzcd.zzg zzgVar) {
            Preconditions.m24858a(zzgVar);
            this.f21932a = zzgVar;
        }

        public /* synthetic */ zza(zzkp zzkpVar, zzko zzkoVar) {
            this();
        }

        @Override // com.google.android.gms.measurement.internal.zzae
        /* renamed from: a */
        public final boolean mo22067a(long j, zzcd.zzc zzcVar) {
            Preconditions.m24858a(zzcVar);
            if (this.f21934c == null) {
                this.f21934c = new ArrayList();
            }
            if (this.f21933b == null) {
                this.f21933b = new ArrayList();
            }
            if (this.f21934c.size() > 0 && m22066a(this.f21934c.get(0)) != m22066a(zzcVar)) {
                return false;
            }
            long e = this.f21935d + zzcVar.mo23464e();
            if (e >= Math.max(0, zzat.f21185j.m22624a(null).intValue())) {
                return false;
            }
            this.f21935d = e;
            this.f21934c.add(zzcVar);
            this.f21933b.add(Long.valueOf(j));
            return this.f21934c.size() < Math.max(1, zzat.f21187k.m22624a(null).intValue());
        }

        /* renamed from: a */
        public static long m22066a(zzcd.zzc zzcVar) {
            return ((zzcVar.m24387r() / 1000) / 60) / 60;
        }
    }

    public zzkp(zzku zzkuVar) {
        this(zzkuVar, null);
    }

    /* renamed from: a */
    public static zzkp m22129a(Context context) {
        Preconditions.m24858a(context);
        Preconditions.m24858a(context.getApplicationContext());
        if (f21906a == null) {
            synchronized (zzkp.class) {
                if (f21906a == null) {
                    f21906a = new zzkp(new zzku(context));
                }
            }
        }
        return f21906a;
    }

    /* renamed from: A */
    public final zzkl m22136A() {
        m22101b(this.f21911f);
        return this.f21911f;
    }

    @WorkerThread
    /* renamed from: B */
    public final void m22135B() {
        this.f21916k.mo22087g().mo22342c();
    }

    /* renamed from: C */
    public final long m22134C() {
        long b = this.f21916k.mo22132a().mo24756b();
        zzfj o = this.f21916k.m22379o();
        o.m22336n();
        o.mo22342c();
        long a = o.f21437j.m22460a();
        if (a == 0) {
            a = 1 + o.m22339j().m21961t().nextInt(86400000);
            o.f21437j.m22459a(a);
        }
        return ((((b + a) / 1000) / 60) / 60) / 24;
    }

    @WorkerThread
    @Deprecated
    /* renamed from: D */
    public final String m22133D() {
        byte[] bArr = new byte[16];
        this.f21916k.m22373u().m21961t().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22105b() {
        this.f21916k.mo22087g().mo22342c();
        m22080n().m22832K();
        if (this.f21916k.m22379o().f21433f.m22460a() == 0) {
            this.f21916k.m22379o().f21433f.m22459a(this.f21916k.mo22132a().mo24756b());
        }
        m22092d();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:84|(1:86)(1:87)|88|(5:93|100|(1:102)|104|(0))|94|322|95|99|100|(0)|104|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02aa, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02ac, code lost:
        r7.mo22086h().m22576s().m22565a("Error pruning currencies. appId", com.google.android.gms.measurement.internal.zzex.m22581a(r15), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02e0 A[Catch: all -> 0x0a01, TryCatch #0 {all -> 0x0a01, blocks: (B:37:0x0135, B:39:0x013e, B:43:0x014f, B:47:0x015d, B:49:0x0167, B:54:0x0173, B:61:0x0185, B:64:0x0191, B:66:0x01a8, B:71:0x01c1, B:73:0x01cb, B:75:0x01d9, B:78:0x01e3, B:79:0x0201, B:80:0x020b, B:82:0x0211, B:84:0x021f, B:86:0x022b, B:87:0x0230, B:88:0x0235, B:90:0x0240, B:93:0x0247, B:94:0x0271, B:95:0x028f, B:98:0x02ac, B:99:0x02bd, B:100:0x02d6, B:102:0x02e0, B:106:0x0318, B:110:0x032a, B:112:0x033e, B:114:0x034e, B:116:0x035f, B:118:0x0391, B:120:0x0396, B:121:0x03af, B:125:0x03c0, B:127:0x03d4, B:129:0x03d9, B:130:0x03f2, B:134:0x0415, B:138:0x043a, B:139:0x0453, B:142:0x0462, B:145:0x0485, B:146:0x04a1, B:148:0x04ab, B:150:0x04b7, B:152:0x04bd, B:153:0x04c8, B:155:0x04d4, B:156:0x04eb, B:158:0x0512, B:161:0x052b, B:164:0x056f, B:165:0x0589, B:166:0x0597, B:168:0x05d1, B:169:0x05d6, B:171:0x05de, B:172:0x05e3, B:174:0x05eb, B:175:0x05f0, B:177:0x05f9, B:178:0x05ff, B:180:0x060c, B:181:0x0611, B:183:0x0617, B:185:0x0625, B:187:0x063d, B:188:0x0644, B:190:0x064a, B:192:0x065a, B:194:0x0664, B:196:0x066c, B:197:0x0671, B:199:0x067b, B:201:0x0685, B:203:0x068d, B:204:0x0693, B:206:0x069d, B:208:0x06a5, B:209:0x06aa, B:211:0x06b2, B:212:0x06b7, B:214:0x06c6, B:215:0x06c9, B:217:0x06df, B:219:0x06ed, B:221:0x06f3, B:223:0x06fd, B:225:0x0707, B:227:0x070b, B:229:0x0716, B:230:0x0723, B:232:0x0735, B:234:0x0739, B:236:0x073f, B:238:0x074f, B:240:0x0761, B:241:0x077b, B:243:0x0781, B:244:0x0798, B:245:0x079b, B:247:0x07e3, B:248:0x07e8, B:250:0x07f0, B:252:0x07f6, B:254:0x0804, B:255:0x0808, B:256:0x080b, B:258:0x0811, B:259:0x0816, B:261:0x0822, B:263:0x0831, B:265:0x083f, B:266:0x0847, B:267:0x084e, B:269:0x085e, B:271:0x086c, B:273:0x0872, B:274:0x087d, B:276:0x08b2, B:277:0x08b7, B:278:0x08c3, B:280:0x08c9, B:282:0x08d7, B:284:0x08dd, B:286:0x08e7, B:287:0x08ee, B:289:0x08f8, B:290:0x08ff, B:291:0x090a, B:293:0x0910, B:295:0x0941, B:296:0x0951, B:298:0x0959, B:299:0x095f, B:301:0x0965, B:304:0x0972, B:306:0x0997, B:310:0x09ac, B:312:0x09b2, B:314:0x09b6, B:315:0x09ce), top: B:321:0x0135, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0318 A[Catch: all -> 0x0a01, TRY_LEAVE, TryCatch #0 {all -> 0x0a01, blocks: (B:37:0x0135, B:39:0x013e, B:43:0x014f, B:47:0x015d, B:49:0x0167, B:54:0x0173, B:61:0x0185, B:64:0x0191, B:66:0x01a8, B:71:0x01c1, B:73:0x01cb, B:75:0x01d9, B:78:0x01e3, B:79:0x0201, B:80:0x020b, B:82:0x0211, B:84:0x021f, B:86:0x022b, B:87:0x0230, B:88:0x0235, B:90:0x0240, B:93:0x0247, B:94:0x0271, B:95:0x028f, B:98:0x02ac, B:99:0x02bd, B:100:0x02d6, B:102:0x02e0, B:106:0x0318, B:110:0x032a, B:112:0x033e, B:114:0x034e, B:116:0x035f, B:118:0x0391, B:120:0x0396, B:121:0x03af, B:125:0x03c0, B:127:0x03d4, B:129:0x03d9, B:130:0x03f2, B:134:0x0415, B:138:0x043a, B:139:0x0453, B:142:0x0462, B:145:0x0485, B:146:0x04a1, B:148:0x04ab, B:150:0x04b7, B:152:0x04bd, B:153:0x04c8, B:155:0x04d4, B:156:0x04eb, B:158:0x0512, B:161:0x052b, B:164:0x056f, B:165:0x0589, B:166:0x0597, B:168:0x05d1, B:169:0x05d6, B:171:0x05de, B:172:0x05e3, B:174:0x05eb, B:175:0x05f0, B:177:0x05f9, B:178:0x05ff, B:180:0x060c, B:181:0x0611, B:183:0x0617, B:185:0x0625, B:187:0x063d, B:188:0x0644, B:190:0x064a, B:192:0x065a, B:194:0x0664, B:196:0x066c, B:197:0x0671, B:199:0x067b, B:201:0x0685, B:203:0x068d, B:204:0x0693, B:206:0x069d, B:208:0x06a5, B:209:0x06aa, B:211:0x06b2, B:212:0x06b7, B:214:0x06c6, B:215:0x06c9, B:217:0x06df, B:219:0x06ed, B:221:0x06f3, B:223:0x06fd, B:225:0x0707, B:227:0x070b, B:229:0x0716, B:230:0x0723, B:232:0x0735, B:234:0x0739, B:236:0x073f, B:238:0x074f, B:240:0x0761, B:241:0x077b, B:243:0x0781, B:244:0x0798, B:245:0x079b, B:247:0x07e3, B:248:0x07e8, B:250:0x07f0, B:252:0x07f6, B:254:0x0804, B:255:0x0808, B:256:0x080b, B:258:0x0811, B:259:0x0816, B:261:0x0822, B:263:0x0831, B:265:0x083f, B:266:0x0847, B:267:0x084e, B:269:0x085e, B:271:0x086c, B:273:0x0872, B:274:0x087d, B:276:0x08b2, B:277:0x08b7, B:278:0x08c3, B:280:0x08c9, B:282:0x08d7, B:284:0x08dd, B:286:0x08e7, B:287:0x08ee, B:289:0x08f8, B:290:0x08ff, B:291:0x090a, B:293:0x0910, B:295:0x0941, B:296:0x0951, B:298:0x0959, B:299:0x095f, B:301:0x0965, B:304:0x0972, B:306:0x0997, B:310:0x09ac, B:312:0x09b2, B:314:0x09b6, B:315:0x09ce), top: B:321:0x0135, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x033e A[Catch: all -> 0x0a01, TryCatch #0 {all -> 0x0a01, blocks: (B:37:0x0135, B:39:0x013e, B:43:0x014f, B:47:0x015d, B:49:0x0167, B:54:0x0173, B:61:0x0185, B:64:0x0191, B:66:0x01a8, B:71:0x01c1, B:73:0x01cb, B:75:0x01d9, B:78:0x01e3, B:79:0x0201, B:80:0x020b, B:82:0x0211, B:84:0x021f, B:86:0x022b, B:87:0x0230, B:88:0x0235, B:90:0x0240, B:93:0x0247, B:94:0x0271, B:95:0x028f, B:98:0x02ac, B:99:0x02bd, B:100:0x02d6, B:102:0x02e0, B:106:0x0318, B:110:0x032a, B:112:0x033e, B:114:0x034e, B:116:0x035f, B:118:0x0391, B:120:0x0396, B:121:0x03af, B:125:0x03c0, B:127:0x03d4, B:129:0x03d9, B:130:0x03f2, B:134:0x0415, B:138:0x043a, B:139:0x0453, B:142:0x0462, B:145:0x0485, B:146:0x04a1, B:148:0x04ab, B:150:0x04b7, B:152:0x04bd, B:153:0x04c8, B:155:0x04d4, B:156:0x04eb, B:158:0x0512, B:161:0x052b, B:164:0x056f, B:165:0x0589, B:166:0x0597, B:168:0x05d1, B:169:0x05d6, B:171:0x05de, B:172:0x05e3, B:174:0x05eb, B:175:0x05f0, B:177:0x05f9, B:178:0x05ff, B:180:0x060c, B:181:0x0611, B:183:0x0617, B:185:0x0625, B:187:0x063d, B:188:0x0644, B:190:0x064a, B:192:0x065a, B:194:0x0664, B:196:0x066c, B:197:0x0671, B:199:0x067b, B:201:0x0685, B:203:0x068d, B:204:0x0693, B:206:0x069d, B:208:0x06a5, B:209:0x06aa, B:211:0x06b2, B:212:0x06b7, B:214:0x06c6, B:215:0x06c9, B:217:0x06df, B:219:0x06ed, B:221:0x06f3, B:223:0x06fd, B:225:0x0707, B:227:0x070b, B:229:0x0716, B:230:0x0723, B:232:0x0735, B:234:0x0739, B:236:0x073f, B:238:0x074f, B:240:0x0761, B:241:0x077b, B:243:0x0781, B:244:0x0798, B:245:0x079b, B:247:0x07e3, B:248:0x07e8, B:250:0x07f0, B:252:0x07f6, B:254:0x0804, B:255:0x0808, B:256:0x080b, B:258:0x0811, B:259:0x0816, B:261:0x0822, B:263:0x0831, B:265:0x083f, B:266:0x0847, B:267:0x084e, B:269:0x085e, B:271:0x086c, B:273:0x0872, B:274:0x087d, B:276:0x08b2, B:277:0x08b7, B:278:0x08c3, B:280:0x08c9, B:282:0x08d7, B:284:0x08dd, B:286:0x08e7, B:287:0x08ee, B:289:0x08f8, B:290:0x08ff, B:291:0x090a, B:293:0x0910, B:295:0x0941, B:296:0x0951, B:298:0x0959, B:299:0x095f, B:301:0x0965, B:304:0x0972, B:306:0x0997, B:310:0x09ac, B:312:0x09b2, B:314:0x09b6, B:315:0x09ce), top: B:321:0x0135, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0391 A[Catch: all -> 0x0a01, TryCatch #0 {all -> 0x0a01, blocks: (B:37:0x0135, B:39:0x013e, B:43:0x014f, B:47:0x015d, B:49:0x0167, B:54:0x0173, B:61:0x0185, B:64:0x0191, B:66:0x01a8, B:71:0x01c1, B:73:0x01cb, B:75:0x01d9, B:78:0x01e3, B:79:0x0201, B:80:0x020b, B:82:0x0211, B:84:0x021f, B:86:0x022b, B:87:0x0230, B:88:0x0235, B:90:0x0240, B:93:0x0247, B:94:0x0271, B:95:0x028f, B:98:0x02ac, B:99:0x02bd, B:100:0x02d6, B:102:0x02e0, B:106:0x0318, B:110:0x032a, B:112:0x033e, B:114:0x034e, B:116:0x035f, B:118:0x0391, B:120:0x0396, B:121:0x03af, B:125:0x03c0, B:127:0x03d4, B:129:0x03d9, B:130:0x03f2, B:134:0x0415, B:138:0x043a, B:139:0x0453, B:142:0x0462, B:145:0x0485, B:146:0x04a1, B:148:0x04ab, B:150:0x04b7, B:152:0x04bd, B:153:0x04c8, B:155:0x04d4, B:156:0x04eb, B:158:0x0512, B:161:0x052b, B:164:0x056f, B:165:0x0589, B:166:0x0597, B:168:0x05d1, B:169:0x05d6, B:171:0x05de, B:172:0x05e3, B:174:0x05eb, B:175:0x05f0, B:177:0x05f9, B:178:0x05ff, B:180:0x060c, B:181:0x0611, B:183:0x0617, B:185:0x0625, B:187:0x063d, B:188:0x0644, B:190:0x064a, B:192:0x065a, B:194:0x0664, B:196:0x066c, B:197:0x0671, B:199:0x067b, B:201:0x0685, B:203:0x068d, B:204:0x0693, B:206:0x069d, B:208:0x06a5, B:209:0x06aa, B:211:0x06b2, B:212:0x06b7, B:214:0x06c6, B:215:0x06c9, B:217:0x06df, B:219:0x06ed, B:221:0x06f3, B:223:0x06fd, B:225:0x0707, B:227:0x070b, B:229:0x0716, B:230:0x0723, B:232:0x0735, B:234:0x0739, B:236:0x073f, B:238:0x074f, B:240:0x0761, B:241:0x077b, B:243:0x0781, B:244:0x0798, B:245:0x079b, B:247:0x07e3, B:248:0x07e8, B:250:0x07f0, B:252:0x07f6, B:254:0x0804, B:255:0x0808, B:256:0x080b, B:258:0x0811, B:259:0x0816, B:261:0x0822, B:263:0x0831, B:265:0x083f, B:266:0x0847, B:267:0x084e, B:269:0x085e, B:271:0x086c, B:273:0x0872, B:274:0x087d, B:276:0x08b2, B:277:0x08b7, B:278:0x08c3, B:280:0x08c9, B:282:0x08d7, B:284:0x08dd, B:286:0x08e7, B:287:0x08ee, B:289:0x08f8, B:290:0x08ff, B:291:0x090a, B:293:0x0910, B:295:0x0941, B:296:0x0951, B:298:0x0959, B:299:0x095f, B:301:0x0965, B:304:0x0972, B:306:0x0997, B:310:0x09ac, B:312:0x09b2, B:314:0x09b6, B:315:0x09ce), top: B:321:0x0135, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x09b2 A[Catch: all -> 0x0a01, TryCatch #0 {all -> 0x0a01, blocks: (B:37:0x0135, B:39:0x013e, B:43:0x014f, B:47:0x015d, B:49:0x0167, B:54:0x0173, B:61:0x0185, B:64:0x0191, B:66:0x01a8, B:71:0x01c1, B:73:0x01cb, B:75:0x01d9, B:78:0x01e3, B:79:0x0201, B:80:0x020b, B:82:0x0211, B:84:0x021f, B:86:0x022b, B:87:0x0230, B:88:0x0235, B:90:0x0240, B:93:0x0247, B:94:0x0271, B:95:0x028f, B:98:0x02ac, B:99:0x02bd, B:100:0x02d6, B:102:0x02e0, B:106:0x0318, B:110:0x032a, B:112:0x033e, B:114:0x034e, B:116:0x035f, B:118:0x0391, B:120:0x0396, B:121:0x03af, B:125:0x03c0, B:127:0x03d4, B:129:0x03d9, B:130:0x03f2, B:134:0x0415, B:138:0x043a, B:139:0x0453, B:142:0x0462, B:145:0x0485, B:146:0x04a1, B:148:0x04ab, B:150:0x04b7, B:152:0x04bd, B:153:0x04c8, B:155:0x04d4, B:156:0x04eb, B:158:0x0512, B:161:0x052b, B:164:0x056f, B:165:0x0589, B:166:0x0597, B:168:0x05d1, B:169:0x05d6, B:171:0x05de, B:172:0x05e3, B:174:0x05eb, B:175:0x05f0, B:177:0x05f9, B:178:0x05ff, B:180:0x060c, B:181:0x0611, B:183:0x0617, B:185:0x0625, B:187:0x063d, B:188:0x0644, B:190:0x064a, B:192:0x065a, B:194:0x0664, B:196:0x066c, B:197:0x0671, B:199:0x067b, B:201:0x0685, B:203:0x068d, B:204:0x0693, B:206:0x069d, B:208:0x06a5, B:209:0x06aa, B:211:0x06b2, B:212:0x06b7, B:214:0x06c6, B:215:0x06c9, B:217:0x06df, B:219:0x06ed, B:221:0x06f3, B:223:0x06fd, B:225:0x0707, B:227:0x070b, B:229:0x0716, B:230:0x0723, B:232:0x0735, B:234:0x0739, B:236:0x073f, B:238:0x074f, B:240:0x0761, B:241:0x077b, B:243:0x0781, B:244:0x0798, B:245:0x079b, B:247:0x07e3, B:248:0x07e8, B:250:0x07f0, B:252:0x07f6, B:254:0x0804, B:255:0x0808, B:256:0x080b, B:258:0x0811, B:259:0x0816, B:261:0x0822, B:263:0x0831, B:265:0x083f, B:266:0x0847, B:267:0x084e, B:269:0x085e, B:271:0x086c, B:273:0x0872, B:274:0x087d, B:276:0x08b2, B:277:0x08b7, B:278:0x08c3, B:280:0x08c9, B:282:0x08d7, B:284:0x08dd, B:286:0x08e7, B:287:0x08ee, B:289:0x08f8, B:290:0x08ff, B:291:0x090a, B:293:0x0910, B:295:0x0941, B:296:0x0951, B:298:0x0959, B:299:0x095f, B:301:0x0965, B:304:0x0972, B:306:0x0997, B:310:0x09ac, B:312:0x09b2, B:314:0x09b6, B:315:0x09ce), top: B:321:0x0135, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185 A[Catch: all -> 0x0a01, TRY_LEAVE, TryCatch #0 {all -> 0x0a01, blocks: (B:37:0x0135, B:39:0x013e, B:43:0x014f, B:47:0x015d, B:49:0x0167, B:54:0x0173, B:61:0x0185, B:64:0x0191, B:66:0x01a8, B:71:0x01c1, B:73:0x01cb, B:75:0x01d9, B:78:0x01e3, B:79:0x0201, B:80:0x020b, B:82:0x0211, B:84:0x021f, B:86:0x022b, B:87:0x0230, B:88:0x0235, B:90:0x0240, B:93:0x0247, B:94:0x0271, B:95:0x028f, B:98:0x02ac, B:99:0x02bd, B:100:0x02d6, B:102:0x02e0, B:106:0x0318, B:110:0x032a, B:112:0x033e, B:114:0x034e, B:116:0x035f, B:118:0x0391, B:120:0x0396, B:121:0x03af, B:125:0x03c0, B:127:0x03d4, B:129:0x03d9, B:130:0x03f2, B:134:0x0415, B:138:0x043a, B:139:0x0453, B:142:0x0462, B:145:0x0485, B:146:0x04a1, B:148:0x04ab, B:150:0x04b7, B:152:0x04bd, B:153:0x04c8, B:155:0x04d4, B:156:0x04eb, B:158:0x0512, B:161:0x052b, B:164:0x056f, B:165:0x0589, B:166:0x0597, B:168:0x05d1, B:169:0x05d6, B:171:0x05de, B:172:0x05e3, B:174:0x05eb, B:175:0x05f0, B:177:0x05f9, B:178:0x05ff, B:180:0x060c, B:181:0x0611, B:183:0x0617, B:185:0x0625, B:187:0x063d, B:188:0x0644, B:190:0x064a, B:192:0x065a, B:194:0x0664, B:196:0x066c, B:197:0x0671, B:199:0x067b, B:201:0x0685, B:203:0x068d, B:204:0x0693, B:206:0x069d, B:208:0x06a5, B:209:0x06aa, B:211:0x06b2, B:212:0x06b7, B:214:0x06c6, B:215:0x06c9, B:217:0x06df, B:219:0x06ed, B:221:0x06f3, B:223:0x06fd, B:225:0x0707, B:227:0x070b, B:229:0x0716, B:230:0x0723, B:232:0x0735, B:234:0x0739, B:236:0x073f, B:238:0x074f, B:240:0x0761, B:241:0x077b, B:243:0x0781, B:244:0x0798, B:245:0x079b, B:247:0x07e3, B:248:0x07e8, B:250:0x07f0, B:252:0x07f6, B:254:0x0804, B:255:0x0808, B:256:0x080b, B:258:0x0811, B:259:0x0816, B:261:0x0822, B:263:0x0831, B:265:0x083f, B:266:0x0847, B:267:0x084e, B:269:0x085e, B:271:0x086c, B:273:0x0872, B:274:0x087d, B:276:0x08b2, B:277:0x08b7, B:278:0x08c3, B:280:0x08c9, B:282:0x08d7, B:284:0x08dd, B:286:0x08e7, B:287:0x08ee, B:289:0x08f8, B:290:0x08ff, B:291:0x090a, B:293:0x0910, B:295:0x0941, B:296:0x0951, B:298:0x0959, B:299:0x095f, B:301:0x0965, B:304:0x0972, B:306:0x0997, B:310:0x09ac, B:312:0x09b2, B:314:0x09b6, B:315:0x09ce), top: B:321:0x0135, inners: #1, #2 }] */
    @androidx.annotation.WorkerThread
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22094c(com.google.android.gms.measurement.internal.zzar r27, com.google.android.gms.measurement.internal.zzn r28) {
        /*
            Method dump skipped, instructions count: 2571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22094c(com.google.android.gms.measurement.internal.zzar, com.google.android.gms.measurement.internal.zzn):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ab  */
    @androidx.annotation.WorkerThread
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22092d() {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22092d():void");
    }

    @WorkerThread
    /* renamed from: e */
    public final void m22090e() {
        m22135B();
        if (this.f21923r || this.f21924s || this.f21925t) {
            this.f21916k.mo22086h().m22590A().m22564a("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f21923r), Boolean.valueOf(this.f21924s), Boolean.valueOf(this.f21925t));
            return;
        }
        this.f21916k.mo22086h().m22590A().m22567a("Stopping uploading service(s)");
        List<Runnable> list = this.f21920o;
        if (list != null) {
            for (Runnable runnable : list) {
                runnable.run();
            }
            this.f21920o.clear();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: f */
    public final Context mo22088f() {
        return this.f21916k.mo22088f();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: g */
    public final zzfu mo22087g() {
        return this.f21916k.mo22087g();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: h */
    public final zzex mo22086h() {
        return this.f21916k.mo22086h();
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: i */
    public final zzx mo22085i() {
        return this.f21916k.mo22085i();
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: j */
    public final boolean m22084j() {
        FileLock fileLock;
        m22135B();
        if (!this.f21916k.m22391b().m21929a(zzat.f21188ka) || (fileLock = this.f21926u) == null || !fileLock.isValid()) {
            try {
                this.f21927v = new RandomAccessFile(new File(this.f21916k.mo22088f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.f21926u = this.f21927v.tryLock();
                if (this.f21926u != null) {
                    this.f21916k.mo22086h().m22590A().m22567a("Storage concurrent access okay");
                    return true;
                }
                this.f21916k.mo22086h().m22576s().m22567a("Storage concurrent data access panic");
                return false;
            } catch (FileNotFoundException e) {
                this.f21916k.mo22086h().m22576s().m22566a("Failed to acquire storage lock", e);
                return false;
            } catch (IOException e2) {
                this.f21916k.mo22086h().m22576s().m22566a("Failed to access storage lock file", e2);
                return false;
            } catch (OverlappingFileLockException e3) {
                this.f21916k.mo22086h().m22573v().m22566a("Storage lock already acquired", e3);
                return false;
            }
        } else {
            this.f21916k.mo22086h().m22590A().m22567a("Storage concurrent access okay");
            return true;
        }
    }

    /* renamed from: k */
    public final zzy m22083k() {
        return this.f21916k.m22391b();
    }

    /* renamed from: l */
    public final zzfv m22082l() {
        m22101b(this.f21907b);
        return this.f21907b;
    }

    /* renamed from: m */
    public final zzfa m22081m() {
        m22101b(this.f21908c);
        return this.f21908c;
    }

    /* renamed from: n */
    public final zzac m22080n() {
        m22101b(this.f21909d);
        return this.f21909d;
    }

    /* renamed from: o */
    public final zzo m22079o() {
        m22101b(this.f21912g);
        return this.f21912g;
    }

    /* renamed from: p */
    public final zzil m22078p() {
        m22101b(this.f21914i);
        return this.f21914i;
    }

    /* renamed from: q */
    public final zzkt m22077q() {
        m22101b(this.f21913h);
        return this.f21913h;
    }

    /* renamed from: r */
    public final zzjv m22076r() {
        return this.f21915j;
    }

    /* renamed from: s */
    public final zzev m22075s() {
        return this.f21916k.m22372v();
    }

    /* renamed from: t */
    public final zzkx m22074t() {
        return this.f21916k.m22373u();
    }

    /* renamed from: u */
    public final void m22073u() {
        if (!this.f21917l) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02c1 A[Catch: all -> 0x03ad, TryCatch #1 {all -> 0x03ad, blocks: (B:3:0x000c, B:5:0x0018, B:8:0x002d, B:10:0x0033, B:13:0x0048, B:15:0x0050, B:18:0x0059, B:23:0x0065, B:26:0x007a, B:28:0x0084, B:31:0x009c, B:33:0x00bc, B:35:0x00c2, B:36:0x00c5, B:38:0x00d5, B:39:0x00ee, B:41:0x00fe, B:43:0x0104, B:44:0x010e, B:46:0x0138, B:48:0x013e, B:50:0x014c, B:52:0x0156, B:53:0x015a, B:55:0x0160, B:57:0x0174, B:61:0x017d, B:63:0x0183, B:65:0x0197, B:67:0x01a1, B:68:0x01a6, B:69:0x01a9, B:71:0x01c6, B:73:0x01cc, B:75:0x01da, B:79:0x01e7, B:81:0x01ed, B:83:0x01fb, B:88:0x0209, B:90:0x020f, B:92:0x021d, B:99:0x022e, B:101:0x025e, B:102:0x0261, B:104:0x0267, B:107:0x0277, B:109:0x027f, B:110:0x0282, B:112:0x0290, B:113:0x02a7, B:114:0x02b2, B:116:0x02c1, B:118:0x02d3, B:119:0x02eb, B:123:0x02f9, B:125:0x0300, B:126:0x0310, B:127:0x0319, B:129:0x0328, B:130:0x0330, B:131:0x0371, B:132:0x0385, B:134:0x039a, B:136:0x03a4), top: B:144:0x000c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0300 A[Catch: MalformedURLException -> 0x0371, all -> 0x03ad, TryCatch #0 {MalformedURLException -> 0x0371, blocks: (B:119:0x02eb, B:123:0x02f9, B:125:0x0300, B:126:0x0310, B:127:0x0319, B:129:0x0328, B:130:0x0330), top: B:142:0x02eb, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0310 A[Catch: MalformedURLException -> 0x0371, all -> 0x03ad, TryCatch #0 {MalformedURLException -> 0x0371, blocks: (B:119:0x02eb, B:123:0x02f9, B:125:0x0300, B:126:0x0310, B:127:0x0319, B:129:0x0328, B:130:0x0330), top: B:142:0x02eb, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0328 A[Catch: MalformedURLException -> 0x0371, all -> 0x03ad, TryCatch #0 {MalformedURLException -> 0x0371, blocks: (B:119:0x02eb, B:123:0x02f9, B:125:0x0300, B:126:0x0310, B:127:0x0319, B:129:0x0328, B:130:0x0330), top: B:142:0x02eb, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022e A[Catch: all -> 0x03ad, TryCatch #1 {all -> 0x03ad, blocks: (B:3:0x000c, B:5:0x0018, B:8:0x002d, B:10:0x0033, B:13:0x0048, B:15:0x0050, B:18:0x0059, B:23:0x0065, B:26:0x007a, B:28:0x0084, B:31:0x009c, B:33:0x00bc, B:35:0x00c2, B:36:0x00c5, B:38:0x00d5, B:39:0x00ee, B:41:0x00fe, B:43:0x0104, B:44:0x010e, B:46:0x0138, B:48:0x013e, B:50:0x014c, B:52:0x0156, B:53:0x015a, B:55:0x0160, B:57:0x0174, B:61:0x017d, B:63:0x0183, B:65:0x0197, B:67:0x01a1, B:68:0x01a6, B:69:0x01a9, B:71:0x01c6, B:73:0x01cc, B:75:0x01da, B:79:0x01e7, B:81:0x01ed, B:83:0x01fb, B:88:0x0209, B:90:0x020f, B:92:0x021d, B:99:0x022e, B:101:0x025e, B:102:0x0261, B:104:0x0267, B:107:0x0277, B:109:0x027f, B:110:0x0282, B:112:0x0290, B:113:0x02a7, B:114:0x02b2, B:116:0x02c1, B:118:0x02d3, B:119:0x02eb, B:123:0x02f9, B:125:0x0300, B:126:0x0310, B:127:0x0319, B:129:0x0328, B:130:0x0330, B:131:0x0371, B:132:0x0385, B:134:0x039a, B:136:0x03a4), top: B:144:0x000c, inners: #0 }] */
    @androidx.annotation.WorkerThread
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22072v() {
        /*
            Method dump skipped, instructions count: 948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22072v():void");
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: w */
    public final void m22071w() {
        m22135B();
        m22073u();
        if (!this.f21918m) {
            this.f21918m = true;
            if (m22084j()) {
                int a = m22107a(this.f21927v);
                int E = this.f21916k.m22403F().m22618E();
                m22135B();
                if (a > E) {
                    this.f21916k.mo22086h().m22576s().m22565a("Panic: can't downgrade version. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                } else if (a >= E) {
                } else {
                    if (m22130a(E, this.f21927v)) {
                        this.f21916k.mo22086h().m22590A().m22565a("Storage version upgraded. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                    } else {
                        this.f21916k.mo22086h().m22576s().m22565a("Storage version upgrade failed. Previous, current version", Integer.valueOf(a), Integer.valueOf(E));
                    }
                }
            }
        }
    }

    /* renamed from: x */
    public final void m22070x() {
        this.f21922q++;
    }

    /* renamed from: y */
    public final zzgb m22069y() {
        return this.f21916k;
    }

    /* renamed from: z */
    public final zzfh m22068z() {
        zzfh zzfhVar = this.f21910e;
        if (zzfhVar != null) {
            return zzfhVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public zzkp(zzku zzkuVar, zzgb zzgbVar) {
        this.f21917l = false;
        Preconditions.m24858a(zzkuVar);
        this.f21916k = zzgb.m22400a(zzkuVar.f21942a, null, null);
        this.f21930y = -1L;
        zzkt zzktVar = new zzkt(this);
        zzktVar.m22142t();
        this.f21913h = zzktVar;
        zzfa zzfaVar = new zzfa(this);
        zzfaVar.m22142t();
        this.f21908c = zzfaVar;
        zzfv zzfvVar = new zzfv(this);
        zzfvVar.m22142t();
        this.f21907b = zzfvVar;
        this.f21931z = new HashMap();
        this.f21916k.mo22087g().m22446a(new zzko(this, zzkuVar));
    }

    /* renamed from: b */
    public static void m22101b(zzkm zzkmVar) {
        if (zzkmVar == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!zzkmVar.m22144r()) {
            String valueOf = String.valueOf(zzkmVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22118a(zzku zzkuVar) {
        this.f21916k.mo22087g().mo22342c();
        zzac zzacVar = new zzac(this);
        zzacVar.m22142t();
        this.f21909d = zzacVar;
        this.f21916k.m22391b().m21930a(this.f21907b);
        zzjv zzjvVar = new zzjv(this);
        zzjvVar.m22142t();
        this.f21915j = zzjvVar;
        zzo zzoVar = new zzo(this);
        zzoVar.m22142t();
        this.f21912g = zzoVar;
        zzil zzilVar = new zzil(this);
        zzilVar.m22142t();
        this.f21914i = zzilVar;
        zzkl zzklVar = new zzkl(this);
        zzklVar.m22142t();
        this.f21911f = zzklVar;
        this.f21910e = new zzfh(this);
        if (this.f21921p != this.f21922q) {
            this.f21916k.mo22086h().m22576s().m22565a("Not all upload components initialized", Integer.valueOf(this.f21921p), Integer.valueOf(this.f21922q));
        }
        this.f21917l = true;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22103b(zzar zzarVar, zzn zznVar) {
        if (zznr.m22941a() && this.f21916k.m22391b().m21929a(zzat.f21139Ka)) {
            zzfb a = zzfb.m22493a(zzarVar);
            this.f21916k.m22373u().m22019a(a.f21408d, m22080n().m22782i(zznVar.f21968a));
            this.f21916k.m22373u().m22008a(a, this.f21916k.m22391b().m21927a(zznVar.f21968a));
            zzarVar = a.m22494a();
        }
        if (this.f21916k.m22391b().m21929a(zzat.f21180ga) && "_cmp".equals(zzarVar.f21113a) && "referrer API v2".equals(zzarVar.f21114b.m22737d("_cis"))) {
            String d = zzarVar.f21114b.m22737d("gclid");
            if (!TextUtils.isEmpty(d)) {
                m22117a(new zzkw("_lgclid", zzarVar.f21116d, d, "auto"), zznVar);
            }
        }
        m22123a(zzarVar, zznVar);
    }

    /* renamed from: e */
    public final boolean m22089e(zzn zznVar) {
        return (!zznq.m22943a() || !this.f21916k.m22391b().m21916e(zznVar.f21968a, zzat.f21190la)) ? !TextUtils.isEmpty(zznVar.f21969b) || !TextUtils.isEmpty(zznVar.f21985r) : !TextUtils.isEmpty(zznVar.f21969b) || !TextUtils.isEmpty(zznVar.f21989v) || !TextUtils.isEmpty(zznVar.f21985r);
    }

    /* renamed from: b */
    public final void m22104b(zzcd.zzc.zza zzaVar, zzcd.zzc.zza zzaVar2) {
        Preconditions.m24854a("_e".equals(zzaVar.m24367n()));
        m22077q();
        zzcd.zze a = zzkt.m22059a((zzcd.zzc) zzaVar.mo23467z(), "_et");
        if (a.m24329r() && a.m24328s() > 0) {
            long s = a.m24328s();
            m22077q();
            zzcd.zze a2 = zzkt.m22059a((zzcd.zzc) zzaVar2.mo23467z(), "_et");
            if (a2 != null && a2.m24328s() > 0) {
                s += a2.m24328s();
            }
            m22077q().m22060a(zzaVar2, "_et", Long.valueOf(s));
            m22077q().m22060a(zzaVar, "_fr", (Object) 1L);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgw
    /* renamed from: a */
    public final Clock mo22132a() {
        return this.f21916k.mo22132a();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22108a(String str, zzad zzadVar) {
        if (zzmb.m23010a() && this.f21916k.m22391b().m21929a(zzat.f21155Sa)) {
            m22135B();
            m22073u();
            this.f21931z.put(str, zzadVar);
            zzac n = m22080n();
            if (zzmb.m23010a() && n.m22337l().m21929a(zzat.f21155Sa)) {
                Preconditions.m24858a(str);
                Preconditions.m24858a(zzadVar);
                n.mo22342c();
                n.m22143s();
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str);
                contentValues.put("consent_state", zzadVar.m22775a());
                try {
                    if (n.m22779w().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                        n.mo22086h().m22576s().m22566a("Failed to insert/update consent setting (got -1). appId", zzex.m22581a(str));
                    }
                } catch (SQLiteException e) {
                    n.mo22086h().m22576s().m22565a("Error storing consent setting. appId, error", zzex.m22581a(str), e);
                }
            }
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final Boolean m22102b(zzf zzfVar) {
        try {
            if (zzfVar.m22503v() != -2147483648L) {
                if (zzfVar.m22503v() == Wrappers.m24714a(this.f21916k.mo22088f()).m24715b(zzfVar.m22518l(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.m24714a(this.f21916k.mo22088f()).m24715b(zzfVar.m22518l(), 0).versionName;
                if (zzfVar.m22504u() != null && zzfVar.m22504u().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22100b(zzkw zzkwVar, zzn zznVar) {
        m22135B();
        m22073u();
        if (m22089e(zznVar)) {
            if (!zznVar.f21975h) {
                m22093c(zznVar);
            } else if (!"_npa".equals(zzkwVar.f21944b) || zznVar.f21986s == null) {
                this.f21916k.mo22086h().m22569z().m22566a("Removing user property", this.f21916k.m22372v().m22592c(zzkwVar.f21944b));
                m22080n().m22834I();
                try {
                    m22093c(zznVar);
                    m22080n().m22798b(zznVar.f21968a, zzkwVar.f21944b);
                    m22080n().m22780v();
                    this.f21916k.mo22086h().m22569z().m22566a("User property removed", this.f21916k.m22372v().m22592c(zzkwVar.f21944b));
                } finally {
                    m22080n().m22833J();
                }
            } else {
                this.f21916k.mo22086h().m22569z().m22567a("Falling back to manifest metadata value for ad personalization");
                m22117a(new zzkw("_npa", this.f21916k.mo22132a().mo24756b(), Long.valueOf(zznVar.f21986s.booleanValue() ? 1L : 0L), "auto"), zznVar);
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final zzad m22111a(String str) {
        zzad zzadVar = zzad.f21072a;
        if (zzmb.m23010a() && this.f21916k.m22391b().m21929a(zzat.f21155Sa)) {
            m22135B();
            m22073u();
            zzadVar = this.f21931z.get(str);
            if (zzadVar == null) {
                zzadVar = m22080n().m22781j(str);
                if (zzadVar == null) {
                    zzadVar = zzad.f21072a;
                }
                m22108a(str, zzadVar);
            }
        }
        return zzadVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22122a(zzar zzarVar, String str) {
        boolean z;
        String str2;
        zzf b = m22080n().m22799b(str);
        if (b == null || TextUtils.isEmpty(b.m22504u())) {
            this.f21916k.mo22086h().m22569z().m22566a("No app data available; dropping event", str);
            return;
        }
        Boolean b2 = m22102b(b);
        if (b2 == null) {
            if (!"_ui".equals(zzarVar.f21113a)) {
                this.f21916k.mo22086h().m22573v().m22566a("Could not find package. appId", zzex.m22581a(str));
            }
        } else if (!b2.booleanValue()) {
            this.f21916k.mo22086h().m22576s().m22566a("App version does not match; dropping event. appId", zzex.m22581a(str));
            return;
        }
        String n = b.m22514n();
        String u = b.m22504u();
        long v = b.m22503v();
        String w = b.m22502w();
        long x = b.m22501x();
        long y = b.m22500y();
        boolean A = b.m22563A();
        String r = b.m22507r();
        long f = b.m22534f();
        boolean g = b.m22531g();
        boolean h = b.m22528h();
        String o = b.m22512o();
        Boolean i = b.m22525i();
        long z2 = b.m22499z();
        List<String> j = b.m22522j();
        if (zznq.m22943a()) {
            z = A;
            if (this.f21916k.m22391b().m21916e(b.m22518l(), zzat.f21190la)) {
                str2 = b.m22510p();
                m22103b(zzarVar, new zzn(str, n, u, v, w, x, y, (String) null, z, false, r, f, 0L, 0, g, h, false, o, i, z2, j, str2, (zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa)) ? "" : m22111a(str).m22775a()));
            }
        } else {
            z = A;
        }
        str2 = null;
        m22103b(zzarVar, new zzn(str, n, u, v, w, x, y, (String) null, z, false, r, f, 0L, 0, g, h, false, o, i, z2, j, str2, (zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa)) ? "" : m22111a(str).m22775a()));
    }

    /* renamed from: d */
    public final String m22091d(zzn zznVar) {
        try {
            return (String) this.f21916k.mo22087g().m22445a(new zzks(this, zznVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.f21916k.mo22086h().m22576s().m22565a("Failed to get app instance id. appId", zzex.m22581a(zznVar.f21968a), e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x04a2 A[Catch: all -> 0x04cd, TryCatch #3 {all -> 0x04cd, blocks: (B:24:0x009e, B:26:0x00ac, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:57:0x01bf, B:61:0x01d5, B:63:0x01e0, B:68:0x01ef, B:70:0x01f7, B:72:0x01fd, B:76:0x020c, B:78:0x020f, B:81:0x0234, B:83:0x0239, B:86:0x0249, B:89:0x0259, B:92:0x026d, B:94:0x0294, B:95:0x02a2, B:97:0x02d7, B:99:0x02df, B:101:0x02e3, B:102:0x02e6, B:104:0x0307, B:107:0x0323, B:109:0x0336, B:111:0x034e, B:113:0x0356, B:115:0x0360, B:119:0x0374, B:120:0x037a, B:123:0x0382, B:127:0x038d, B:129:0x03a0, B:131:0x03b3, B:133:0x03cb, B:135:0x03d1, B:136:0x03d6, B:138:0x03dc, B:141:0x03e9, B:142:0x03ee, B:145:0x0406, B:147:0x043b, B:149:0x0443, B:151:0x0447, B:152:0x044a, B:153:0x045d, B:155:0x046d, B:157:0x0487, B:158:0x048e, B:159:0x04a2, B:161:0x04a6, B:162:0x04be), top: B:174:0x009e, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119 A[Catch: all -> 0x04cd, TryCatch #3 {all -> 0x04cd, blocks: (B:24:0x009e, B:26:0x00ac, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:57:0x01bf, B:61:0x01d5, B:63:0x01e0, B:68:0x01ef, B:70:0x01f7, B:72:0x01fd, B:76:0x020c, B:78:0x020f, B:81:0x0234, B:83:0x0239, B:86:0x0249, B:89:0x0259, B:92:0x026d, B:94:0x0294, B:95:0x02a2, B:97:0x02d7, B:99:0x02df, B:101:0x02e3, B:102:0x02e6, B:104:0x0307, B:107:0x0323, B:109:0x0336, B:111:0x034e, B:113:0x0356, B:115:0x0360, B:119:0x0374, B:120:0x037a, B:123:0x0382, B:127:0x038d, B:129:0x03a0, B:131:0x03b3, B:133:0x03cb, B:135:0x03d1, B:136:0x03d6, B:138:0x03dc, B:141:0x03e9, B:142:0x03ee, B:145:0x0406, B:147:0x043b, B:149:0x0443, B:151:0x0447, B:152:0x044a, B:153:0x045d, B:155:0x046d, B:157:0x0487, B:158:0x048e, B:159:0x04a2, B:161:0x04a6, B:162:0x04be), top: B:174:0x009e, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d5 A[Catch: all -> 0x04cd, TryCatch #3 {all -> 0x04cd, blocks: (B:24:0x009e, B:26:0x00ac, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:57:0x01bf, B:61:0x01d5, B:63:0x01e0, B:68:0x01ef, B:70:0x01f7, B:72:0x01fd, B:76:0x020c, B:78:0x020f, B:81:0x0234, B:83:0x0239, B:86:0x0249, B:89:0x0259, B:92:0x026d, B:94:0x0294, B:95:0x02a2, B:97:0x02d7, B:99:0x02df, B:101:0x02e3, B:102:0x02e6, B:104:0x0307, B:107:0x0323, B:109:0x0336, B:111:0x034e, B:113:0x0356, B:115:0x0360, B:119:0x0374, B:120:0x037a, B:123:0x0382, B:127:0x038d, B:129:0x03a0, B:131:0x03b3, B:133:0x03cb, B:135:0x03d1, B:136:0x03d6, B:138:0x03dc, B:141:0x03e9, B:142:0x03ee, B:145:0x0406, B:147:0x043b, B:149:0x0443, B:151:0x0447, B:152:0x044a, B:153:0x045d, B:155:0x046d, B:157:0x0487, B:158:0x048e, B:159:0x04a2, B:161:0x04a6, B:162:0x04be), top: B:174:0x009e, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020f A[Catch: all -> 0x04cd, TryCatch #3 {all -> 0x04cd, blocks: (B:24:0x009e, B:26:0x00ac, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:57:0x01bf, B:61:0x01d5, B:63:0x01e0, B:68:0x01ef, B:70:0x01f7, B:72:0x01fd, B:76:0x020c, B:78:0x020f, B:81:0x0234, B:83:0x0239, B:86:0x0249, B:89:0x0259, B:92:0x026d, B:94:0x0294, B:95:0x02a2, B:97:0x02d7, B:99:0x02df, B:101:0x02e3, B:102:0x02e6, B:104:0x0307, B:107:0x0323, B:109:0x0336, B:111:0x034e, B:113:0x0356, B:115:0x0360, B:119:0x0374, B:120:0x037a, B:123:0x0382, B:127:0x038d, B:129:0x03a0, B:131:0x03b3, B:133:0x03cb, B:135:0x03d1, B:136:0x03d6, B:138:0x03dc, B:141:0x03e9, B:142:0x03ee, B:145:0x0406, B:147:0x043b, B:149:0x0443, B:151:0x0447, B:152:0x044a, B:153:0x045d, B:155:0x046d, B:157:0x0487, B:158:0x048e, B:159:0x04a2, B:161:0x04a6, B:162:0x04be), top: B:174:0x009e, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0239 A[Catch: all -> 0x04cd, TryCatch #3 {all -> 0x04cd, blocks: (B:24:0x009e, B:26:0x00ac, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:57:0x01bf, B:61:0x01d5, B:63:0x01e0, B:68:0x01ef, B:70:0x01f7, B:72:0x01fd, B:76:0x020c, B:78:0x020f, B:81:0x0234, B:83:0x0239, B:86:0x0249, B:89:0x0259, B:92:0x026d, B:94:0x0294, B:95:0x02a2, B:97:0x02d7, B:99:0x02df, B:101:0x02e3, B:102:0x02e6, B:104:0x0307, B:107:0x0323, B:109:0x0336, B:111:0x034e, B:113:0x0356, B:115:0x0360, B:119:0x0374, B:120:0x037a, B:123:0x0382, B:127:0x038d, B:129:0x03a0, B:131:0x03b3, B:133:0x03cb, B:135:0x03d1, B:136:0x03d6, B:138:0x03dc, B:141:0x03e9, B:142:0x03ee, B:145:0x0406, B:147:0x043b, B:149:0x0443, B:151:0x0447, B:152:0x044a, B:153:0x045d, B:155:0x046d, B:157:0x0487, B:158:0x048e, B:159:0x04a2, B:161:0x04a6, B:162:0x04be), top: B:174:0x009e, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0259 A[Catch: all -> 0x04cd, TRY_LEAVE, TryCatch #3 {all -> 0x04cd, blocks: (B:24:0x009e, B:26:0x00ac, B:30:0x00bb, B:32:0x00bf, B:36:0x00d0, B:38:0x00ea, B:40:0x00f4, B:43:0x00fe, B:44:0x010d, B:46:0x0119, B:48:0x0130, B:49:0x0158, B:51:0x015f, B:53:0x01a9, B:57:0x01bf, B:61:0x01d5, B:63:0x01e0, B:68:0x01ef, B:70:0x01f7, B:72:0x01fd, B:76:0x020c, B:78:0x020f, B:81:0x0234, B:83:0x0239, B:86:0x0249, B:89:0x0259, B:92:0x026d, B:94:0x0294, B:95:0x02a2, B:97:0x02d7, B:99:0x02df, B:101:0x02e3, B:102:0x02e6, B:104:0x0307, B:107:0x0323, B:109:0x0336, B:111:0x034e, B:113:0x0356, B:115:0x0360, B:119:0x0374, B:120:0x037a, B:123:0x0382, B:127:0x038d, B:129:0x03a0, B:131:0x03b3, B:133:0x03cb, B:135:0x03d1, B:136:0x03d6, B:138:0x03dc, B:141:0x03e9, B:142:0x03ee, B:145:0x0406, B:147:0x043b, B:149:0x0443, B:151:0x0447, B:152:0x044a, B:153:0x045d, B:155:0x046d, B:157:0x0487, B:158:0x048e, B:159:0x04a2, B:161:0x04a6, B:162:0x04be), top: B:174:0x009e, inners: #0, #1 }] */
    @androidx.annotation.WorkerThread
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22099b(com.google.android.gms.measurement.internal.zzn r22) {
        /*
            Method dump skipped, instructions count: 1238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22099b(com.google.android.gms.measurement.internal.zzn):void");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22123a(zzar zzarVar, zzn zznVar) {
        List<zzw> list;
        List<zzw> list2;
        List<zzw> list3;
        zzar zzarVar2 = zzarVar;
        Preconditions.m24858a(zznVar);
        Preconditions.m24851b(zznVar.f21968a);
        m22135B();
        m22073u();
        String str = zznVar.f21968a;
        long j = zzarVar2.f21116d;
        m22077q();
        if (zzkt.m22052a(zzarVar, zznVar)) {
            if (!zznVar.f21975h) {
                m22093c(zznVar);
                return;
            }
            List<String> list4 = zznVar.f21988u;
            if (list4 != null) {
                if (list4.contains(zzarVar2.f21113a)) {
                    Bundle l = zzarVar2.f21114b.m22736l();
                    l.putLong("ga_safelisted", 1L);
                    zzarVar2 = new zzar(zzarVar2.f21113a, new zzam(l), zzarVar2.f21115c, zzarVar2.f21116d);
                } else {
                    this.f21916k.mo22086h().m22569z().m22564a("Dropping non-safelisted event. appId, event name, origin", str, zzarVar2.f21113a, zzarVar2.f21115c);
                    return;
                }
            }
            m22080n().m22834I();
            try {
                zzac n = m22080n();
                Preconditions.m24851b(str);
                n.mo22342c();
                n.m22143s();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i < 0) {
                    n.mo22086h().m22573v().m22565a("Invalid time querying timed out conditional properties", zzex.m22581a(str), Long.valueOf(j));
                    list = Collections.emptyList();
                } else {
                    list = n.m22803a("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzw zzwVar : list) {
                    if (zzwVar != null) {
                        this.f21916k.mo22086h().m22590A().m22564a("User property timed out", zzwVar.f22021a, this.f21916k.m22372v().m22592c(zzwVar.f22023c.f21944b), zzwVar.f22023c.m22033b());
                        if (zzwVar.f22027g != null) {
                            m22094c(new zzar(zzwVar.f22027g, j), zznVar);
                        }
                        m22080n().m22789e(str, zzwVar.f22023c.f21944b);
                    }
                }
                zzac n2 = m22080n();
                Preconditions.m24851b(str);
                n2.mo22342c();
                n2.m22143s();
                if (i < 0) {
                    n2.mo22086h().m22573v().m22565a("Invalid time querying expired conditional properties", zzex.m22581a(str), Long.valueOf(j));
                    list2 = Collections.emptyList();
                } else {
                    list2 = n2.m22803a("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                for (zzw zzwVar2 : list2) {
                    if (zzwVar2 != null) {
                        this.f21916k.mo22086h().m22590A().m22564a("User property expired", zzwVar2.f22021a, this.f21916k.m22372v().m22592c(zzwVar2.f22023c.f21944b), zzwVar2.f22023c.m22033b());
                        m22080n().m22798b(str, zzwVar2.f22023c.f21944b);
                        if (zzwVar2.f22031k != null) {
                            arrayList.add(zzwVar2.f22031k);
                        }
                        m22080n().m22789e(str, zzwVar2.f22023c.f21944b);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    m22094c(new zzar((zzar) obj, j), zznVar);
                }
                zzac n3 = m22080n();
                String str2 = zzarVar2.f21113a;
                Preconditions.m24851b(str);
                Preconditions.m24851b(str2);
                n3.mo22342c();
                n3.m22143s();
                if (i < 0) {
                    n3.mo22086h().m22573v().m22564a("Invalid time querying triggered conditional properties", zzex.m22581a(str), n3.m22340e().m22596a(str2), Long.valueOf(j));
                    list3 = Collections.emptyList();
                } else {
                    list3 = n3.m22803a("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(list3.size());
                for (zzw zzwVar3 : list3) {
                    if (zzwVar3 != null) {
                        zzkw zzkwVar = zzwVar3.f22023c;
                        zzky zzkyVar = new zzky(zzwVar3.f22021a, zzwVar3.f22022b, zzkwVar.f21944b, j, zzkwVar.m22033b());
                        if (m22080n().m22815a(zzkyVar)) {
                            this.f21916k.mo22086h().m22590A().m22564a("User property triggered", zzwVar3.f22021a, this.f21916k.m22372v().m22592c(zzkyVar.f21959c), zzkyVar.f21961e);
                        } else {
                            this.f21916k.mo22086h().m22576s().m22564a("Too many active user properties, ignoring", zzex.m22581a(zzwVar3.f22021a), this.f21916k.m22372v().m22592c(zzkyVar.f21959c), zzkyVar.f21961e);
                        }
                        if (zzwVar3.f22029i != null) {
                            arrayList2.add(zzwVar3.f22029i);
                        }
                        zzwVar3.f22023c = new zzkw(zzkyVar);
                        zzwVar3.f22025e = true;
                        m22080n().m22814a(zzwVar3);
                    }
                }
                m22094c(zzarVar2, zznVar);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    m22094c(new zzar((zzar) obj2, j), zznVar);
                }
                m22080n().m22780v();
            } finally {
                m22080n().m22833J();
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final String m22124a(zzad zzadVar) {
        if (!zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa) || zzadVar.m22759e()) {
            return m22133D();
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:2|575|3|4|(3:572|5|569)|(6:7|(2:578|9)(1:16)|(1:18)(1:19)|20|21|(5:(1:24)|101|(2:106|(34:109|(3:110|111|(4:113|114|(6:116|(4:121|(1:126)|127|592)|122|(2:124|126)|127|592)(22:128|(2:134|(3:136|(4:139|(2:145|594)|146|137)|593))|147|148|(2:150|(2:152|(6:154|(3:159|(1:173)(1:172)|(1:175)(9:176|(11:221|(4:224|(2:226|608)(2:227|(2:229|607)(1:609))|230|222)|606|231|(2:233|(8:238|(1:240)(3:241|(4:244|(3:247|(2:610|249)(1:250)|245)|611|251)(0)|243)|(1:253)|256|(2:258|(3:260|(2:(2:265|(2:267|268))|269)|270)(2:271|(3:273|(2:(2:278|(2:280|268))|281)|270)(2:282|(2:286|(9:291|(1:293)(1:294)|295|(1:297)|(1:299)(1:300)|301|(1:303)|(1:305)|306)))))(1:307)|(2:311|(1:313)(2:314|(1:316)(1:317)))|318|591)(1:237))|255|256|(0)(0)|(3:309|311|(0)(0))|318|591)|254|255|256|(0)(0)|(0)|318|591))|166|(1:168)|173|(0)(0))(6:160|(4:162|(0)|173|(0)(0))|166|(0)|173|(0)(0)))(6:163|(4:165|(0)|173|(0)(0))|166|(0)|173|(0)(0)))(1:177)|178|(3:179|180|(3:182|(2:184|600)(2:185|(2:187|599)(1:601))|188)(1:598))|189|(1:192)|(1:194)|195|(1:197)(1:198)|199|(4:204|(4:207|(2:209|604)(2:210|(2:212|603)(1:605))|213|205)|602|(1:(1:218)(1:219))(1:216))|(0)|254|255|256|(0)(0)|(0)|318|591)|319)(1:590))|320|(3:322|(5:324|(2:326|(3:328|614|339))|329|(1:615)(3:331|(1:333)(1:334)|(2:338|613))|339)|612)(1:340)|341|(2:342|(2:344|(2:619|346))(2:618|347))|(1:349)|350|(1:352)(1:353)|(1:355)(2:356|(1:358))|359|(3:367|(2:368|(2:370|(2:620|372)(1:373))(2:621|374))|(1:376))|377|(6:380|(1:382)|383|(2:385|623)(1:624)|386|378)|622|387|(1:391)|392|(9:573|394|(6:397|(5:399|(1:401)|402|(5:404|(1:406)|407|(1:411)|412)|413)(5:415|(4:418|(2:419|(2:421|(3:629|423|(1:435)(0))(1:436))(1:628))|(1:439)(1:440)|(1:442)(7:443|(2:445|(2:447|448))(1:449)|450|(1:452)(1:453)|454|455|(3:457|(1:465)|466)(5:467|(4:469|(1:471)|472|473)(5:474|475|(2:477|478)(1:479)|480|(3:482|(1:484)|485)(2:486|(1:488)))|489|626|490)))(0)|437|(0)(0)|(0)(0))|414|627|490|395)|625|491|(1:493)|494|(2:497|495)|630)|498|(2:500|501)(2:502|(9:504|(1:506)(1:507)|508|(1:510)(1:511)|512|(1:514)(1:515)|516|(1:518)(1:519)|520))|521|(5:523|(2:528|533)|529|(1:531)(1:532)|533)|534|(3:(2:538|632)(1:633)|539|535)|631|540|(1:542)|543|580|544|548|549|550)(4:553|554|555|556))|107|(0)(0))(4:25|570|26|27))(6:30|(2:32|33)(1:34)|(1:36)(1:37)|38|39|(5:(1:42)|101|(3:103|106|(0)(0))|107|(0)(0))(2:43|44))|586|45|(2:47|(1:49))(11:50|582|51|52|(1:54)|55|(1:57)(1:58)|59|587|60|(2:62|(1:64))(1:(8:65|584|66|67|68|(2:589|(1:71))|75|(2:588|(1:78)))))|101|(0)|107|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0240, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0243, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0244, code lost:
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x026a A[Catch: all -> 0x0fee, TRY_ENTER, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0271 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027f A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0638 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0713 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0899 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x08a9 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x08c3 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0c49 A[Catch: all -> 0x0fee, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0c5c  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0c5f A[Catch: all -> 0x0fee, TRY_LEAVE, TryCatch #9 {all -> 0x0fee, blocks: (B:3:0x000b, B:24:0x0083, B:42:0x00e0, B:49:0x012e, B:64:0x01c4, B:71:0x01fd, B:78:0x021d, B:86:0x023c, B:100:0x026a, B:101:0x026d, B:103:0x0271, B:109:0x027f, B:110:0x02a8, B:113:0x02b8, B:116:0x02de, B:118:0x0317, B:124:0x032d, B:126:0x0337, B:128:0x035e, B:130:0x0366, B:132:0x037a, B:134:0x038a, B:137:0x03ac, B:139:0x03b2, B:141:0x03c2, B:143:0x03d0, B:145:0x03e0, B:146:0x03ef, B:147:0x03f2, B:150:0x0408, B:157:0x0428, B:160:0x0432, B:163:0x043c, B:179:0x0465, B:182:0x046f, B:184:0x047d, B:185:0x049c, B:187:0x04ac, B:188:0x04c8, B:192:0x04d5, B:194:0x0505, B:195:0x0533, B:197:0x0567, B:199:0x056d, B:202:0x0579, B:204:0x05ae, B:205:0x05cb, B:207:0x05d1, B:209:0x05df, B:210:0x05e7, B:213:0x05f2, B:216:0x05f9, B:218:0x05ff, B:219:0x061d, B:221:0x0638, B:222:0x0644, B:224:0x064a, B:227:0x065e, B:230:0x0671, B:233:0x0677, B:235:0x0683, B:237:0x068f, B:241:0x06b2, B:245:0x06c6, B:247:0x06cc, B:250:0x06d7, B:253:0x06e0, B:256:0x06ff, B:258:0x0713, B:260:0x071f, B:263:0x0734, B:265:0x0747, B:267:0x0755, B:271:0x076a, B:273:0x0776, B:276:0x0789, B:278:0x079c, B:280:0x07aa, B:282:0x07b8, B:284:0x07ce, B:286:0x07da, B:289:0x07ed, B:291:0x0801, B:293:0x084c, B:295:0x0853, B:297:0x0859, B:299:0x0864, B:301:0x086b, B:303:0x0871, B:305:0x087c, B:306:0x088d, B:309:0x0899, B:311:0x08a3, B:313:0x08a9, B:314:0x08c3, B:316:0x08d7, B:317:0x08f1, B:318:0x08f9, B:319:0x0910, B:324:0x092a, B:326:0x0938, B:328:0x0943, B:329:0x094b, B:331:0x0954, B:333:0x095a, B:336:0x0966, B:338:0x0970, B:339:0x0975, B:341:0x097a, B:342:0x0986, B:344:0x098c, B:349:0x09a3, B:350:0x09b0, B:355:0x09bd, B:356:0x09c2, B:358:0x09ca, B:359:0x09e6, B:361:0x0a05, B:363:0x0a13, B:365:0x0a19, B:367:0x0a23, B:368:0x0a55, B:370:0x0a5b, B:372:0x0a6b, B:373:0x0a70, B:376:0x0a76, B:377:0x0a79, B:378:0x0a88, B:380:0x0a8e, B:382:0x0a9e, B:383:0x0aa5, B:385:0x0ab1, B:386:0x0ab8, B:387:0x0abb, B:389:0x0ac1, B:391:0x0ad3, B:392:0x0ad6, B:399:0x0b44, B:401:0x0b60, B:402:0x0b71, B:404:0x0b75, B:406:0x0b81, B:407:0x0b8c, B:409:0x0b90, B:411:0x0b98, B:412:0x0ba7, B:413:0x0bb2, B:418:0x0bef, B:419:0x0bf7, B:421:0x0bfd, B:423:0x0c0f, B:425:0x0c13, B:427:0x0c21, B:429:0x0c25, B:431:0x0c2f, B:433:0x0c33, B:439:0x0c49, B:442:0x0c5f, B:445:0x0c92, B:447:0x0ca8, B:457:0x0d0a, B:459:0x0d1b, B:461:0x0d1f, B:463:0x0d23, B:465:0x0d27, B:466:0x0d33, B:469:0x0d3e, B:471:0x0d61, B:472:0x0d6a, B:477:0x0d84, B:51:0x0137), top: B:575:0x000b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0c86 A[Catch: all -> 0x0fcd, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0fcd, blocks: (B:394:0x0b13, B:395:0x0b28, B:397:0x0b2e, B:415:0x0bbb, B:443:0x0c86, B:450:0x0cea, B:454:0x0d03, B:467:0x0d38, B:475:0x0d80, B:479:0x0d8c, B:482:0x0da0, B:484:0x0dce, B:485:0x0ddc, B:486:0x0ded, B:488:0x0df4, B:489:0x0e00, B:490:0x0e05, B:491:0x0e0e, B:493:0x0e19, B:494:0x0e20, B:495:0x0e28, B:497:0x0e2e, B:498:0x0e42), top: B:573:0x0b13 }] */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0fd1  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0fe8 A[Catch: all -> 0x0fec, TRY_ENTER, TryCatch #6 {all -> 0x0fec, blocks: (B:501:0x0e54, B:502:0x0e6e, B:504:0x0e76, B:506:0x0e80, B:507:0x0e84, B:508:0x0e87, B:514:0x0e97, B:515:0x0e9b, B:516:0x0e9e, B:518:0x0ebd, B:519:0x0ec1, B:520:0x0ec4, B:521:0x0ecb, B:523:0x0ed1, B:525:0x0ee1, B:528:0x0ee8, B:529:0x0ef0, B:531:0x0efc, B:532:0x0f02, B:533:0x0f1b, B:534:0x0f2c, B:535:0x0f43, B:538:0x0f4b, B:539:0x0f50, B:540:0x0f60, B:542:0x0f7a, B:543:0x0f93, B:544:0x0f9b, B:547:0x0fac, B:548:0x0fbd, B:554:0x0fd2, B:560:0x0fe8, B:561:0x0feb), top: B:572:0x0025, inners: #12 }] */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m22109a(java.lang.String r44, long r45) {
        /*
            Method dump skipped, instructions count: 4089
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22109a(java.lang.String, long):boolean");
    }

    @WorkerThread
    /* renamed from: b */
    public final zzn m22096b(String str) {
        zzf b = m22080n().m22799b(str);
        if (b == null || TextUtils.isEmpty(b.m22504u())) {
            this.f21916k.mo22086h().m22569z().m22566a("No app data available; dropping", str);
            return null;
        }
        Boolean b2 = m22102b(b);
        if (b2 == null || b2.booleanValue()) {
            return new zzn(str, b.m22514n(), b.m22504u(), b.m22503v(), b.m22502w(), b.m22501x(), b.m22500y(), (String) null, b.m22563A(), false, b.m22507r(), b.m22534f(), 0L, 0, b.m22531g(), b.m22528h(), false, b.m22512o(), b.m22525i(), b.m22499z(), b.m22522j(), (!zznq.m22943a() || !this.f21916k.m22391b().m21916e(str, zzat.f21190la)) ? null : b.m22510p(), (!zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa)) ? "" : m22111a(str).m22775a());
        }
        this.f21916k.mo22086h().m22576s().m22566a("App version does not match; dropping. appId", zzex.m22581a(str));
        return null;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22098b(zzw zzwVar) {
        zzn b = m22096b(zzwVar.f22021a);
        if (b != null) {
            m22097b(zzwVar, b);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22097b(zzw zzwVar, zzn zznVar) {
        Preconditions.m24858a(zzwVar);
        Preconditions.m24851b(zzwVar.f22021a);
        Preconditions.m24858a(zzwVar.f22023c);
        Preconditions.m24851b(zzwVar.f22023c.f21944b);
        m22135B();
        m22073u();
        if (m22089e(zznVar)) {
            if (!zznVar.f21975h) {
                m22093c(zznVar);
                return;
            }
            m22080n().m22834I();
            try {
                m22093c(zznVar);
                zzw d = m22080n().m22791d(zzwVar.f22021a, zzwVar.f22023c.f21944b);
                if (d != null) {
                    this.f21916k.mo22086h().m22569z().m22565a("Removing conditional user property", zzwVar.f22021a, this.f21916k.m22372v().m22592c(zzwVar.f22023c.f21944b));
                    m22080n().m22789e(zzwVar.f22021a, zzwVar.f22023c.f21944b);
                    if (d.f22025e) {
                        m22080n().m22798b(zzwVar.f22021a, zzwVar.f22023c.f21944b);
                    }
                    if (zzwVar.f22031k != null) {
                        Bundle bundle = null;
                        if (zzwVar.f22031k.f21114b != null) {
                            bundle = zzwVar.f22031k.f21114b.m22736l();
                        }
                        m22094c(this.f21916k.m22373u().m21997a(zzwVar.f22021a, zzwVar.f22031k.f21113a, bundle, d.f22022b, zzwVar.f22031k.f21116d, true, false, zzlj.m23137a() && this.f21916k.m22391b().m21929a(zzat.f21161Va)), zznVar);
                    }
                } else {
                    this.f21916k.mo22086h().m22573v().m22565a("Conditional user property doesn't exist", zzex.m22581a(zzwVar.f22021a), this.f21916k.m22372v().m22592c(zzwVar.f22023c.f21944b));
                }
                m22080n().m22780v();
            } finally {
                m22080n().m22833J();
            }
        }
    }

    /* renamed from: c */
    public final boolean m22095c() {
        m22135B();
        m22073u();
        return m22080n().m22829N() || !TextUtils.isEmpty(m22080n().m22778x());
    }

    @WorkerThread
    /* renamed from: c */
    public final zzf m22093c(zzn zznVar) {
        m22135B();
        m22073u();
        Preconditions.m24858a(zznVar);
        Preconditions.m24851b(zznVar.f21968a);
        zzf b = m22080n().m22799b(zznVar.f21968a);
        zzad zzadVar = zzad.f21072a;
        if (zzmb.m23010a() && this.f21916k.m22391b().m21929a(zzat.f21155Sa)) {
            zzadVar = m22111a(zznVar.f21968a).m22765b(zzad.m22768a(zznVar.f21990w));
        }
        String a = (!zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa) || zzadVar.m22762c()) ? this.f21915j.m22182a(zznVar.f21968a) : "";
        if (!zzmz.m22963a() || !this.f21916k.m22391b().m21929a(zzat.f21202ra)) {
            return m22115a(zznVar, b, a);
        }
        if (b == null) {
            b = new zzf(this.f21916k, zznVar.f21968a);
            if (!zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa)) {
                b.m22551a(m22133D());
                b.m22535e(a);
            } else {
                if (zzadVar.m22759e()) {
                    b.m22551a(m22124a(zzadVar));
                }
                if (zzadVar.m22762c()) {
                    b.m22535e(a);
                }
            }
        } else if ((!zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa) || zzadVar.m22762c()) && !a.equals(b.m22508q())) {
            b.m22535e(a);
            if (!zzmb.m23010a() || !this.f21916k.m22391b().m21929a(zzat.f21155Sa)) {
                b.m22551a(m22133D());
            } else {
                b.m22551a(m22124a(zzadVar));
            }
        }
        b.m22546b(zznVar.f21969b);
        b.m22542c(zznVar.f21985r);
        if (zznq.m22943a() && this.f21916k.m22391b().m21916e(b.m22518l(), zzat.f21190la)) {
            b.m22538d(zznVar.f21989v);
        }
        if (!TextUtils.isEmpty(zznVar.f21978k)) {
            b.m22532f(zznVar.f21978k);
        }
        long j = zznVar.f21972e;
        if (j != 0) {
            b.m22539d(j);
        }
        if (!TextUtils.isEmpty(zznVar.f21970c)) {
            b.m22529g(zznVar.f21970c);
        }
        b.m22543c(zznVar.f21977j);
        String str = zznVar.f21971d;
        if (str != null) {
            b.m22526h(str);
        }
        b.m22536e(zznVar.f21973f);
        b.m22549a(zznVar.f21975h);
        if (!TextUtils.isEmpty(zznVar.f21974g)) {
            b.m22523i(zznVar.f21974g);
        }
        if (!this.f21916k.m22391b().m21929a(zzat.f21135Ia)) {
            b.m22509p(zznVar.f21979l);
        }
        b.m22545b(zznVar.f21982o);
        b.m22541c(zznVar.f21983p);
        b.m22552a(zznVar.f21986s);
        b.m22533f(zznVar.f21987t);
        if (b.m22554a()) {
            m22080n().m22816a(b);
        }
        return b;
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m22125a(zzcd.zzg.zza zzaVar, long j, boolean z) {
        zzky zzkyVar;
        String str = z ? "_se" : "_lte";
        zzky c = m22080n().m22793c(zzaVar.m24062t(), str);
        if (c == null || c.f21961e == null) {
            zzkyVar = new zzky(zzaVar.m24062t(), "auto", str, this.f21916k.mo22132a().mo24756b(), Long.valueOf(j));
        } else {
            zzkyVar = new zzky(zzaVar.m24062t(), "auto", str, this.f21916k.mo22132a().mo24756b(), Long.valueOf(((Long) c.f21961e).longValue() + j));
        }
        zzcd.zzk zzkVar = (zzcd.zzk) zzcd.zzk.m23973w().mo23810a(str).m23969a(this.f21916k.mo22132a().mo24756b()).m23967b(((Long) zzkyVar.f21961e).longValue()).mo23467z();
        boolean z2 = false;
        int a = zzkt.m22056a(zzaVar, str);
        if (a >= 0) {
            zzaVar.m24118a(a, zzkVar);
            z2 = true;
        }
        if (!z2) {
            zzaVar.m24113a(zzkVar);
        }
        if (j > 0) {
            m22080n().m22815a(zzkyVar);
            this.f21916k.mo22086h().m22590A().m22565a("Updated engagement user property. scope, value", z ? "session-scoped" : "lifetime", zzkyVar.f21961e);
        }
    }

    /* renamed from: a */
    public final boolean m22127a(zzcd.zzc.zza zzaVar, zzcd.zzc.zza zzaVar2) {
        Preconditions.m24854a("_e".equals(zzaVar.m24367n()));
        m22077q();
        zzcd.zze a = zzkt.m22059a((zzcd.zzc) zzaVar.mo23467z(), "_sc");
        String str = null;
        String q = a == null ? null : a.m24330q();
        m22077q();
        zzcd.zze a2 = zzkt.m22059a((zzcd.zzc) zzaVar2.mo23467z(), "_pc");
        if (a2 != null) {
            str = a2.m24330q();
        }
        if (str == null || !str.equals(q)) {
            return false;
        }
        m22104b(zzaVar, zzaVar2);
        return true;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m22126a(zzcd.zzc.zza zzaVar, @NonNull String str) {
        List<zzcd.zze> b = zzaVar.m24372b();
        for (int i = 0; i < b.size(); i++) {
            if (str.equals(b.get(i).m24332o())) {
                zzaVar.m24371b(i);
                return;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m22128a(zzcd.zzc.zza zzaVar, int i, String str) {
        List<zzcd.zze> b = zzaVar.m24372b();
        for (int i2 = 0; i2 < b.size(); i2++) {
            if ("_err".equals(b.get(i2).m24332o())) {
                return;
            }
        }
        zzaVar.m24374a((zzcd.zze) zzcd.zze.m24356A().mo23810a("_err").m24320a(Long.valueOf(i).longValue()).mo23467z()).m24374a((zzcd.zze) zzcd.zze.m24356A().mo23810a("_ev").m24316b(str).mo23467z());
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0158, code lost:
        r8.f21916k.m22379o().f21435h.m22459a(r8.f21916k.mo22132a().mo24756b());
     */
    /* JADX WARN: Finally extract failed */
    @com.google.android.gms.common.util.VisibleForTesting
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22131a(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22131a(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22121a(zzf zzfVar) {
        m22135B();
        if (!zznq.m22943a() || !this.f21916k.m22391b().m21916e(zzfVar.m22518l(), zzat.f21190la)) {
            if (TextUtils.isEmpty(zzfVar.m22514n()) && TextUtils.isEmpty(zzfVar.m22512o())) {
                m22110a(zzfVar.m22518l(), TbsListener.ErrorCode.APK_INVALID, null, null, null);
                return;
            }
        } else if (TextUtils.isEmpty(zzfVar.m22514n()) && TextUtils.isEmpty(zzfVar.m22510p()) && TextUtils.isEmpty(zzfVar.m22512o())) {
            m22110a(zzfVar.m22518l(), TbsListener.ErrorCode.APK_INVALID, null, null, null);
            return;
        }
        String a = this.f21916k.m22391b().m21928a(zzfVar);
        try {
            URL url = new URL(a);
            this.f21916k.mo22086h().m22590A().m22566a("Fetching remote configuration", zzfVar.m22518l());
            zzca.zzb a2 = m22082l().m22432a(zzfVar.m22518l());
            ArrayMap arrayMap = null;
            String b = m22082l().m22427b(zzfVar.m22518l());
            if (a2 != null && !TextUtils.isEmpty(b)) {
                ArrayMap arrayMap2 = new ArrayMap();
                arrayMap2.put("If-Modified-Since", b);
                arrayMap = arrayMap2;
            }
            this.f21923r = true;
            zzfa m = m22081m();
            String l = zzfVar.m22518l();
            zzkq zzkqVar = new zzkq(this);
            m.mo22342c();
            m.m22143s();
            Preconditions.m24858a(url);
            Preconditions.m24858a(zzkqVar);
            m.mo22087g().m22438c(new zzfe(m, l, url, null, arrayMap, zzkqVar));
        } catch (MalformedURLException unused) {
            this.f21916k.mo22086h().m22576s().m22565a("Failed to parse config URL. Not fetching. appId", zzex.m22581a(zzfVar.m22518l()), a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
        r6.f21916k.m22379o().f21435h.m22459a(r6.f21916k.mo22132a().mo24756b());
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
    public final void m22110a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22110a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22112a(Runnable runnable) {
        m22135B();
        if (this.f21920o == null) {
            this.f21920o = new ArrayList();
        }
        this.f21920o.add(runnable);
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final int m22107a(FileChannel fileChannel) {
        m22135B();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f21916k.mo22086h().m22576s().m22567a("Bad channel to read from");
            return 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int read = fileChannel.read(allocate);
            if (read != 4) {
                if (read != -1) {
                    this.f21916k.mo22086h().m22573v().m22566a("Unexpected data length. Bytes read", Integer.valueOf(read));
                }
                return 0;
            }
            allocate.flip();
            return allocate.getInt();
        } catch (IOException e) {
            this.f21916k.mo22086h().m22576s().m22566a("Failed to read from channel", e);
            return 0;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final boolean m22130a(int i, FileChannel fileChannel) {
        m22135B();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f21916k.mo22086h().m22576s().m22567a("Bad channel to read from");
            return false;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(i);
        allocate.flip();
        try {
            fileChannel.truncate(0L);
            if (this.f21916k.m22391b().m21929a(zzat.f21210va) && Build.VERSION.SDK_INT <= 19) {
                fileChannel.position(0L);
            }
            fileChannel.write(allocate);
            fileChannel.force(true);
            if (fileChannel.size() != 4) {
                this.f21916k.mo22086h().m22576s().m22566a("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e) {
            this.f21916k.mo22086h().m22576s().m22566a("Failed to write to channel", e);
            return false;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m22116a(zzn zznVar) {
        if (this.f21928w != null) {
            this.f21929x = new ArrayList();
            this.f21929x.addAll(this.f21928w);
        }
        zzac n = m22080n();
        String str = zznVar.f21968a;
        Preconditions.m24851b(str);
        n.mo22342c();
        n.m22143s();
        try {
            SQLiteDatabase w = n.m22779w();
            String[] strArr = {str};
            int delete = w.delete("apps", "app_id=?", strArr) + 0 + w.delete("events", "app_id=?", strArr) + w.delete("user_attributes", "app_id=?", strArr) + w.delete("conditional_properties", "app_id=?", strArr) + w.delete("raw_events", "app_id=?", strArr) + w.delete("raw_events_metadata", "app_id=?", strArr) + w.delete("queue", "app_id=?", strArr) + w.delete("audience_filter_values", "app_id=?", strArr) + w.delete("main_event_params", "app_id=?", strArr) + w.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                n.mo22086h().m22590A().m22565a("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            n.mo22086h().m22576s().m22565a("Error resetting analytics data. appId, error", zzex.m22581a(str), e);
        }
        if (zznVar.f21975h) {
            m22099b(zznVar);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22117a(zzkw zzkwVar, zzn zznVar) {
        m22135B();
        m22073u();
        if (m22089e(zznVar)) {
            if (!zznVar.f21975h) {
                m22093c(zznVar);
                return;
            }
            int b = this.f21916k.m22373u().m21980b(zzkwVar.f21944b);
            if (b != 0) {
                this.f21916k.m22373u();
                String a = zzkx.m22001a(zzkwVar.f21944b, 24, true);
                String str = zzkwVar.f21944b;
                this.f21916k.m22373u().m22002a(zznVar.f21968a, b, "_ev", a, str != null ? str.length() : 0);
                return;
            }
            int b2 = this.f21916k.m22373u().m21979b(zzkwVar.f21944b, zzkwVar.m22033b());
            if (b2 != 0) {
                this.f21916k.m22373u();
                String a2 = zzkx.m22001a(zzkwVar.f21944b, 24, true);
                Object b3 = zzkwVar.m22033b();
                this.f21916k.m22373u().m22002a(zznVar.f21968a, b2, "_ev", a2, (b3 == null || (!(b3 instanceof String) && !(b3 instanceof CharSequence))) ? 0 : String.valueOf(b3).length());
                return;
            }
            Object c = this.f21916k.m22373u().m21973c(zzkwVar.f21944b, zzkwVar.m22033b());
            if (c != null) {
                if ("_sid".equals(zzkwVar.f21944b)) {
                    long j = zzkwVar.f21945c;
                    String str2 = zzkwVar.f21949g;
                    long j2 = 0;
                    zzky c2 = m22080n().m22793c(zznVar.f21968a, "_sno");
                    if (c2 != null) {
                        Object obj = c2.f21961e;
                        if (obj instanceof Long) {
                            j2 = ((Long) obj).longValue();
                            m22117a(new zzkw("_sno", j, Long.valueOf(j2 + 1), str2), zznVar);
                        }
                    }
                    if (c2 != null) {
                        this.f21916k.mo22086h().m22573v().m22566a("Retrieved last session number from database does not contain a valid (long) value", c2.f21961e);
                    }
                    zzan a3 = m22080n().m22806a(zznVar.f21968a, "_s");
                    if (a3 != null) {
                        j2 = a3.f21102c;
                        this.f21916k.mo22086h().m22590A().m22566a("Backfill the session number. Last used session number", Long.valueOf(j2));
                    }
                    m22117a(new zzkw("_sno", j, Long.valueOf(j2 + 1), str2), zznVar);
                }
                zzky zzkyVar = new zzky(zznVar.f21968a, zzkwVar.f21949g, zzkwVar.f21944b, zzkwVar.f21945c, c);
                this.f21916k.mo22086h().m22590A().m22565a("Setting user property", this.f21916k.m22372v().m22592c(zzkyVar.f21959c), c);
                m22080n().m22834I();
                try {
                    m22093c(zznVar);
                    boolean a4 = m22080n().m22815a(zzkyVar);
                    m22080n().m22780v();
                    if (!a4) {
                        this.f21916k.mo22086h().m22576s().m22565a("Too many unique user properties are set. Ignoring user property", this.f21916k.m22372v().m22592c(zzkyVar.f21959c), zzkyVar.f21961e);
                        this.f21916k.m22373u().m22002a(zznVar.f21968a, 9, (String) null, (String) null, 0);
                    }
                } finally {
                    m22080n().m22833J();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m22120a(zzkm zzkmVar) {
        this.f21921p++;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22114a(zzw zzwVar) {
        zzn b = m22096b(zzwVar.f22021a);
        if (b != null) {
            m22113a(zzwVar, b);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22113a(zzw zzwVar, zzn zznVar) {
        Preconditions.m24858a(zzwVar);
        Preconditions.m24851b(zzwVar.f22021a);
        Preconditions.m24858a(zzwVar.f22022b);
        Preconditions.m24858a(zzwVar.f22023c);
        Preconditions.m24851b(zzwVar.f22023c.f21944b);
        m22135B();
        m22073u();
        if (m22089e(zznVar)) {
            if (!zznVar.f21975h) {
                m22093c(zznVar);
                return;
            }
            zzw zzwVar2 = new zzw(zzwVar);
            boolean z = false;
            zzwVar2.f22025e = false;
            m22080n().m22834I();
            try {
                zzw d = m22080n().m22791d(zzwVar2.f22021a, zzwVar2.f22023c.f21944b);
                if (d != null && !d.f22022b.equals(zzwVar2.f22022b)) {
                    this.f21916k.mo22086h().m22573v().m22564a("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f21916k.m22372v().m22592c(zzwVar2.f22023c.f21944b), zzwVar2.f22022b, d.f22022b);
                }
                if (d != null && d.f22025e) {
                    zzwVar2.f22022b = d.f22022b;
                    zzwVar2.f22024d = d.f22024d;
                    zzwVar2.f22028h = d.f22028h;
                    zzwVar2.f22026f = d.f22026f;
                    zzwVar2.f22029i = d.f22029i;
                    zzwVar2.f22025e = d.f22025e;
                    zzwVar2.f22023c = new zzkw(zzwVar2.f22023c.f21944b, d.f22023c.f21945c, zzwVar2.f22023c.m22033b(), d.f22023c.f21949g);
                } else if (TextUtils.isEmpty(zzwVar2.f22026f)) {
                    zzwVar2.f22023c = new zzkw(zzwVar2.f22023c.f21944b, zzwVar2.f22024d, zzwVar2.f22023c.m22033b(), zzwVar2.f22023c.f21949g);
                    zzwVar2.f22025e = true;
                    z = true;
                }
                if (zzwVar2.f22025e) {
                    zzkw zzkwVar = zzwVar2.f22023c;
                    zzky zzkyVar = new zzky(zzwVar2.f22021a, zzwVar2.f22022b, zzkwVar.f21944b, zzkwVar.f21945c, zzkwVar.m22033b());
                    if (m22080n().m22815a(zzkyVar)) {
                        this.f21916k.mo22086h().m22569z().m22564a("User property updated immediately", zzwVar2.f22021a, this.f21916k.m22372v().m22592c(zzkyVar.f21959c), zzkyVar.f21961e);
                    } else {
                        this.f21916k.mo22086h().m22576s().m22564a("(2)Too many active user properties, ignoring", zzex.m22581a(zzwVar2.f22021a), this.f21916k.m22372v().m22592c(zzkyVar.f21959c), zzkyVar.f21961e);
                    }
                    if (z && zzwVar2.f22029i != null) {
                        m22094c(new zzar(zzwVar2.f22029i, zzwVar2.f22024d), zznVar);
                    }
                }
                if (m22080n().m22814a(zzwVar2)) {
                    this.f21916k.mo22086h().m22569z().m22564a("Conditional property added", zzwVar2.f22021a, this.f21916k.m22372v().m22592c(zzwVar2.f22023c.f21944b), zzwVar2.f22023c.m22033b());
                } else {
                    this.f21916k.mo22086h().m22576s().m22564a("Too many conditional properties, ignoring", zzex.m22581a(zzwVar2.f22021a), this.f21916k.m22372v().m22592c(zzwVar2.f22023c.f21944b), zzwVar2.f22023c.m22033b());
                }
                m22080n().m22780v();
            } finally {
                m22080n().m22833J();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzf m22115a(com.google.android.gms.measurement.internal.zzn r9, com.google.android.gms.measurement.internal.zzf r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkp.m22115a(com.google.android.gms.measurement.internal.zzn, com.google.android.gms.measurement.internal.zzf, java.lang.String):com.google.android.gms.measurement.internal.zzf");
    }

    /* renamed from: a */
    public final void m22106a(boolean z) {
        m22092d();
    }
}
