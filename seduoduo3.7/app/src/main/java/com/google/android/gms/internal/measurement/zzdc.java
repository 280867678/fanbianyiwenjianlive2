package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzdc<T> {

    /* renamed from: a */
    public static final Object f20380a = new Object();

    /* renamed from: b */
    public static volatile zzdk f20381b = null;

    /* renamed from: c */
    public static volatile boolean f20382c = false;

    /* renamed from: d */
    public static final AtomicReference<Collection<zzdc<?>>> f20383d = new AtomicReference<>();

    /* renamed from: e */
    public static zzdp f20384e = new zzdp(zzde.f20393a);

    /* renamed from: f */
    public static final AtomicInteger f20385f = new AtomicInteger();

    /* renamed from: g */
    public final zzdl f20386g;

    /* renamed from: h */
    public final String f20387h;

    /* renamed from: i */
    public final T f20388i;

    /* renamed from: j */
    public volatile int f20389j;

    /* renamed from: k */
    public volatile T f20390k;

    /* renamed from: l */
    public final boolean f20391l;

    public zzdc(zzdl zzdlVar, String str, T t, boolean z) {
        this.f20389j = -1;
        if (zzdlVar.f20396b != null) {
            this.f20386g = zzdlVar;
            this.f20387h = str;
            this.f20388i = t;
            this.f20391l = z;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    @Deprecated
    /* renamed from: a */
    public static void m23931a(final Context context) {
        synchronized (f20380a) {
            zzdk zzdkVar = f20381b;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (zzdkVar == null || zzdkVar.mo23913a() != context) {
                zzco.m23948c();
                zzdn.m23907a();
                zzcx.m23942a();
                f20381b = new zzcp(context, zzea.m23884a(new zzeb(context) { // from class: com.google.android.gms.internal.measurement.zzdf

                    /* renamed from: a */
                    public final Context f20394a;

                    {
                        this.f20394a = context;
                    }

                    @Override // com.google.android.gms.internal.measurement.zzeb
                    /* renamed from: b */
                    public final Object mo22870b() {
                        return zzdc.m23924b(this.f20394a);
                    }
                }));
                f20385f.incrementAndGet();
            }
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ boolean m23918d() {
        return true;
    }

    /* renamed from: a */
    public abstract T mo23915a(Object obj);

    /* renamed from: b */
    public final String m23925b() {
        return m23926a(this.f20386g.f20398d);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00be A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:28:0x0078, B:30:0x0082, B:32:0x008c, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:38:0x00b1, B:39:0x00b7, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:57:0x0110), top: B:64:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:8:0x001c, B:10:0x0020, B:14:0x0029, B:16:0x0040, B:22:0x0051, B:24:0x0057, B:26:0x0065, B:28:0x0078, B:30:0x0082, B:32:0x008c, B:33:0x0091, B:35:0x009a, B:37:0x00ac, B:38:0x00b1, B:39:0x00b7, B:43:0x00be, B:45:0x00d4, B:49:0x00dd, B:50:0x00df, B:52:0x00ef, B:54:0x0105, B:55:0x0108, B:56:0x010c, B:57:0x0110), top: B:64:0x001c }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T m23919c() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzdc.m23919c():java.lang.Object");
    }

    /* renamed from: b */
    public static zzdc<Long> m23922b(zzdl zzdlVar, String str, long j, boolean z) {
        return new zzdh(zzdlVar, str, Long.valueOf(j), true);
    }

    /* renamed from: b */
    public static zzdc<Boolean> m23920b(zzdl zzdlVar, String str, boolean z, boolean z2) {
        return new zzdg(zzdlVar, str, Boolean.valueOf(z), true);
    }

    /* renamed from: b */
    public static zzdc<Double> m23923b(zzdl zzdlVar, String str, double d, boolean z) {
        return new zzdj(zzdlVar, str, Double.valueOf(-3.0d), true);
    }

    /* renamed from: b */
    public static zzdc<String> m23921b(zzdl zzdlVar, String str, String str2, boolean z) {
        return new zzdi(zzdlVar, str, str2, true);
    }

    /* renamed from: b */
    public static final /* synthetic */ zzdx m23924b(Context context) {
        new zzdb();
        return zzdb.m23935a(context);
    }

    public /* synthetic */ zzdc(zzdl zzdlVar, String str, Object obj, boolean z, zzdh zzdhVar) {
        this(zzdlVar, str, obj, z);
    }

    /* renamed from: a */
    public static void m23932a() {
        f20385f.incrementAndGet();
    }

    /* renamed from: a */
    public final String m23926a(String str) {
        if (str != null && str.isEmpty()) {
            return this.f20387h;
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(this.f20387h);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }
}
