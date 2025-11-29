package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1567kd;
import com.google.android.exoplayer2.util.C1676ng;
import com.google.android.exoplayer2.util.C1812r8;
import com.google.android.exoplayer2.util.C1996wb;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.util.o8 */
/* loaded from: classes6.dex */
public final class C1704o8 extends C2106zb {
    public List<AbstractC1632m8> OooOO0o;
    public static AtomicBoolean OooOOO0 = new AtomicBoolean(false);
    public static C1704o8 OooOOO = null;

    /* renamed from: com.google.android.exoplayer2.util.o8$OooO */
    /* loaded from: classes6.dex */
    public class OooO extends AbstractRunnableC1888tb {
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ Context OooO0oO;

        public OooO(C1704o8 o8Var, int i, Context context) {
            this.OooO0o = i;
            this.OooO0oO = context;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            if (this.OooO0o != C1668n8.OooO00o) {
                C1280cb.OooO00o().OooO0O0(this.OooO0oO, null);
            }
            int i = this.OooO0o;
            int i2 = C1668n8.OooO0O0;
            if ((i & i2) == i2) {
                C1243bb OooO00o = C1243bb.OooO00o();
                OooO00o.OooO0o = true;
                if (OooO00o.OooO0oO) {
                    OooO00o.OooO0o();
                }
            }
            int i3 = this.OooO0o;
            int i4 = C1668n8.OooO0OO;
            if ((i3 & i4) == i4) {
                C1353eb.OooO00o().OooO0Oo = true;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ boolean OooO;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ C1567kd.OooO00o OooO0oO;
        public final /* synthetic */ Map OooO0oo;
        public final /* synthetic */ boolean OooOO0;
        public final /* synthetic */ long OooOO0O;
        public final /* synthetic */ long OooOO0o;

        public OooO00o(C1704o8 o8Var, String str, C1567kd.OooO00o oooO00o, Map map, boolean z, boolean z2, long j, long j2) {
            this.OooO0o = str;
            this.OooO0oO = oooO00o;
            this.OooO0oo = map;
            this.OooO = z;
            this.OooOO0 = z2;
            this.OooOO0O = j;
            this.OooOO0o = j2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1531jd.OooO0o0(this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0, this.OooOO0O, this.OooOO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ long OooO0o;
        public final /* synthetic */ AbstractC1562k8 OooO0oO;

        public OooO0O0(C1704o8 o8Var, long j, AbstractC1562k8 k8Var) {
            this.OooO0o = j;
            this.OooO0oO = k8Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1856sg.OooO00o().OooOO0O.OooOOOo = this.OooO0o;
            C1856sg.OooO00o().OooOO0O.OooOoO0(this.OooO0oO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {
        public final /* synthetic */ Throwable OooO;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ long OooO0oO;
        public final /* synthetic */ String OooO0oo;
        public final /* synthetic */ Map OooOO0;

        public OooO0OO(C1704o8 o8Var, String str, long j, String str2, Throwable th, Map map) {
            this.OooO0o = str;
            this.OooO0oO = j;
            this.OooO0oo = str2;
            this.OooO = th;
            this.OooOO0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1856sg.OooO00o().OooO0o.OooOo0O(this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO.getClass().getName(), this.OooO, C1286ch.OooO00o(), this.OooOO0);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooO0o */
    /* loaded from: classes6.dex */
    public class OooO0o extends AbstractRunnableC1888tb {
        public final /* synthetic */ Context OooO0o;
        public final /* synthetic */ List OooO0oO;

        public OooO0o(C1704o8 o8Var, Context context, List list) {
            this.OooO0o = context;
            this.OooO0oO = list;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1208ac OooO00o = C1208ac.OooO00o();
            OooO00o.OooO0OO.mo940a();
            OooO00o.OooO00o.OooO00o.OooO00o();
            C1676ng ngVar = OooO00o.OooO0O0;
            File[] listFiles = new File(C1354ec.OooO0OO()).listFiles();
            if (listFiles != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isFile()) {
                        C1779qa.OooO0OO(3, "StreamingFileUtil", "File " + listFiles[i].getName());
                    } else if (listFiles[i].isDirectory()) {
                        C1779qa.OooO0OO(3, "StreamingFileUtil", "Directory " + listFiles[i].getName());
                    }
                }
            }
            System.out.println();
            C1779qa.OooO0OO(2, "VNodeFileProcessor", "Number of files already pending: in startWatching " + listFiles.length);
            ngVar.OooO0Oo(Arrays.asList(listFiles));
            ngVar.OooOO0O(new C1676ng.OooO00o(ngVar));
            C1959vb.OooO00o();
            C1922ua.OooO00o(this.OooO0o);
            C1959vb.OooO0OO(this.OooO0oO);
            C1959vb.OooO0O0(this.OooO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooOO0 */
    /* loaded from: classes6.dex */
    public class OooOO0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ boolean OooO0o;

        public OooOO0(C1704o8 o8Var, boolean z) {
            this.OooO0o = z;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1856sg.OooO00o().OooOOOo.OooOo0O(this.OooO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooOO0O */
    /* loaded from: classes6.dex */
    public class OooOO0O extends AbstractRunnableC1888tb {
        public final /* synthetic */ boolean OooO0o;
        public final /* synthetic */ boolean OooO0oO;

        public OooOO0O(C1704o8 o8Var, boolean z, boolean z2) {
            this.OooO0o = z;
            this.OooO0oO = z2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            int identifier;
            C1812r8 r8Var = C1856sg.OooO00o().OooO0oo;
            String OooO0O0 = C2067y9.OooO00o().OooO0O0();
            boolean z = this.OooO0o;
            boolean z2 = this.OooO0oO;
            r8Var.OooOOO0 = OooO0O0;
            r8Var.OooOOO = z;
            r8Var.OooOOOO = z2;
            r8Var.OooOO0O(new C1812r8.OooO0OO());
            String property = System.getProperty("os.arch");
            String str = "";
            if (TextUtils.isEmpty(property)) {
                property = str;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("device.model", Build.MODEL);
            hashMap.put("build.brand", Build.BRAND);
            hashMap.put("build.id", Build.ID);
            hashMap.put("version.release", Build.VERSION.RELEASE);
            hashMap.put("build.device", Build.DEVICE);
            hashMap.put("build.product", Build.PRODUCT);
            C2104z9.OooO00o();
            Context OooO00o = C1742p9.OooO00o();
            if (!(OooO00o == null || (identifier = OooO00o.getResources().getIdentifier("com.flurry.crash.map_id", "string", OooO00o.getPackageName())) == 0)) {
                str = OooO00o.getResources().getString(identifier);
            }
            hashMap.put("proguard.build.uuid", str);
            hashMap.put("device.arch", property);
            C1208ac.OooO00o().OooO0O0(new C1284cf(new C1321df(hashMap)));
            C1854se.OooO0o0();
            C1357ef.OooO0o0();
            Map<String, List<String>> OooO00o2 = new C1493ia().OooO00o();
            if (OooO00o2.size() > 0) {
                C1208ac.OooO00o().OooO0O0(new C1963vf(new C2000wf(OooO00o2)));
            }
            C1926ue.OooO0o0(C1856sg.OooO00o().OooO0OO.OooOOO0);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o8$OooOOO0 */
    /* loaded from: classes6.dex */
    public class OooOOO0 extends AbstractRunnableC1888tb {
        public OooOOO0(C1704o8 o8Var) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1357ef.OooO0o0();
            C1856sg.OooO00o().OooOO0O.OooOoOO(EnumC1886t9.FOREGROUND, true);
        }
    }

    public C1704o8() {
        super("FlurryAgentImpl", C1996wb.OooO00o(C1996wb.OooO0O0.PUBLIC_API));
        new ArrayList();
    }

    public static C1704o8 OooOOoo() {
        if (OooOOO == null) {
            OooOOO = new C1704o8();
        }
        return OooOOO;
    }

    public static boolean OooOo0() {
        return OooOOO0.get();
    }

    public final EnumC1597l8 OooOOo(String str, C1567kd.OooO00o oooO00o, Map<String, String> map, boolean z, boolean z2) {
        EnumC1597l8 l8Var;
        if (!OooOOO0.get()) {
            C1779qa.OooOOO("FlurryAgentImpl", "Invalid call to logEvent. Flurry is not initialized");
            return null;
        } else if (C1780qb.OooO0O0(str).length() == 0) {
            return EnumC1597l8.kFlurryEventFailed;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            if (hashMap.size() > 10) {
                l8Var = EnumC1597l8.kFlurryEventParamsCountExceeded;
            } else {
                l8Var = EnumC1597l8.kFlurryEventRecorded;
            }
            OooOO0O(new OooO00o(this, str, oooO00o, hashMap, z, z2, currentTimeMillis, elapsedRealtime));
            return l8Var;
        }
    }

    public final EnumC1597l8 OooOOo0(String str, C1567kd.OooO00o oooO00o, Map<String, String> map) {
        if (!C1780qb.OooO0oO(16)) {
            return EnumC1597l8.kFlurryEventFailed;
        }
        return OooOOo(str, oooO00o, map, false, false);
    }

    public final void OooOo00(Context context) {
        if (context instanceof Activity) {
            C1779qa.OooO0o0("FlurryAgentImpl", "Activity's session is controlled by Flurry SDK");
        } else if (!OooOOO0.get()) {
            C1779qa.OooOOO("FlurryAgentImpl", "Invalid call to onStartSession. Flurry is not initialized");
        } else {
            OooOO0O(new OooOOO0(this));
        }
    }
}
