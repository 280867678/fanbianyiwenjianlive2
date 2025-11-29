package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.view.ViewTreeObserver;
import com.google.android.exoplayer2.util.C1280cb;
import com.google.android.exoplayer2.util.C1567kd;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.eb */
/* loaded from: classes6.dex */
public final class C1353eb {
    public static C1353eb OooO;
    public C1280cb.OooO0O0 OooO00o;
    public C1207ab OooO0O0;
    public boolean OooO0Oo = false;
    public long OooO0o0 = 0;
    public long OooO0o = 0;
    public int OooO0oO = 0;
    public boolean OooO0oo = false;
    public Map<String, C1207ab> OooO0OO = new HashMap();

    /* renamed from: com.google.android.exoplayer2.util.eb$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements C1280cb.OooO0O0 {

        /* renamed from: com.google.android.exoplayer2.util.eb$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class ViewTreeObserver$OnGlobalLayoutListenerC3017OooO00o implements ViewTreeObserver.OnGlobalLayoutListener {
            public final /* synthetic */ Activity OooO0Oo;

            public ViewTreeObserver$OnGlobalLayoutListenerC3017OooO00o(Activity activity) {
                this.OooO0Oo = activity;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C1207ab abVar;
                this.OooO0Oo.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                C1353eb ebVar = C1353eb.this;
                if (ebVar.OooO0Oo && (abVar = ebVar.OooO0O0) != null) {
                    abVar.OooO0oo = (long) ((System.nanoTime() - C1353eb.this.OooO0o0) / 1000000.0d);
                    C1779qa.OooO0OO(3, "ScreenTimeMonitor", "Start timed event for activity: " + C1353eb.this.OooO0O0.OooO0O0);
                    C1207ab abVar2 = C1353eb.this.OooO0O0;
                    if (!abVar2.OooO0o) {
                        C1779qa.OooO0OO(4, "ActivityScreenData", "Start timed activity event: " + abVar2.OooO0O0);
                        C1704o8 OooOOoo = C1704o8.OooOOoo();
                        String str = abVar2.OooO00o;
                        C1567kd.OooO00o oooO00o = C1567kd.OooO00o.PERFORMANCE;
                        String str2 = abVar2.OooO0OO;
                        if (str2 != null) {
                            abVar2.OooO0o0.put("fl.previous.screen", str2);
                        }
                        abVar2.OooO0o0.put("fl.current.screen", abVar2.OooO0O0);
                        abVar2.OooO0o0.put("fl.resume.time", Long.toString(abVar2.OooO0oO));
                        abVar2.OooO0o0.put("fl.layout.time", Long.toString(abVar2.OooO0oo));
                        Map<String, String> map = abVar2.OooO0o0;
                        if (!C1780qb.OooO0oO(16)) {
                            EnumC1597l8 l8Var = EnumC1597l8.kFlurryEventFailed;
                        } else {
                            OooOOoo.OooOOo(str, oooO00o, map, true, true);
                        }
                        abVar2.OooO0o = true;
                    }
                }
            }
        }

        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        public final void OooO00o(Activity activity) {
            C1779qa.OooO0OO(3, "ScreenTimeMonitor", "onActivityStarted for activity: " + activity.toString());
            C1353eb ebVar = C1353eb.this;
            C1207ab abVar = ebVar.OooO0O0;
            ebVar.OooO0O0 = new C1207ab(activity.getClass().getSimpleName(), abVar == null ? null : abVar.OooO0O0);
            C1353eb.this.OooO0OO.put(activity.toString(), C1353eb.this.OooO0O0);
            C1353eb ebVar2 = C1353eb.this;
            int i = ebVar2.OooO0oO + 1;
            ebVar2.OooO0oO = i;
            if (i == 1 && !ebVar2.OooO0oo) {
                C1779qa.OooO0OO(3, "ScreenTimeMonitor", "onForeground for activity: " + activity.toString());
                long nanoTime = System.nanoTime();
                C1353eb ebVar3 = C1353eb.this;
                long j = (long) ((nanoTime - ebVar3.OooO0o) / 1000000.0d);
                ebVar3.OooO0o = nanoTime;
                ebVar3.OooO0o0 = nanoTime;
                if (ebVar3.OooO0Oo) {
                    C1353eb.OooO0O0("fl.background.time", activity.getClass().getSimpleName(), j);
                }
            }
            activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC3017OooO00o(activity));
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        public final void OooO0O0(Activity activity) {
            C1207ab remove = C1353eb.this.OooO0OO.remove(activity.toString());
            C1353eb.this.OooO0oo = activity.isChangingConfigurations();
            C1353eb ebVar = C1353eb.this;
            int i = ebVar.OooO0oO - 1;
            ebVar.OooO0oO = i;
            if (i == 0 && !ebVar.OooO0oo) {
                C1779qa.OooO0OO(3, "ScreenTimeMonitor", "onBackground for activity: " + activity.toString());
                long nanoTime = System.nanoTime();
                C1353eb ebVar2 = C1353eb.this;
                long j = (long) ((nanoTime - ebVar2.OooO0o) / 1000000.0d);
                ebVar2.OooO0o = nanoTime;
                if (ebVar2.OooO0Oo) {
                    C1353eb.OooO0O0("fl.foreground.time", activity.getClass().getSimpleName(), j);
                }
            }
            if (C1353eb.this.OooO0Oo && remove != null) {
                C1779qa.OooO0OO(3, "ScreenTimeMonitor", "End timed event: " + remove.OooO0O0);
                if (remove.OooO0o) {
                    C1779qa.OooO0OO(4, "ActivityScreenData", "End timed activity event: " + remove.OooO0O0);
                    C1704o8 OooOOoo = C1704o8.OooOOoo();
                    String str = remove.OooO00o;
                    C1567kd.OooO00o oooO00o = C1567kd.OooO00o.PERFORMANCE;
                    remove.OooO0o0.put("fl.duration", Long.toString((long) ((System.nanoTime() - remove.OooO0Oo) / 1000000.0d)));
                    Map<String, String> map = remove.OooO0o0;
                    if (!C1780qb.OooO0oO(16)) {
                        EnumC1597l8 l8Var = EnumC1597l8.kFlurryEventFailed;
                    } else {
                        OooOOoo.OooOOo(str, oooO00o, map, true, false);
                    }
                    remove.OooO0o = false;
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        public final void OooO0OO(Activity activity) {
            C1207ab abVar;
            C1353eb ebVar = C1353eb.this;
            if (ebVar.OooO0Oo && (abVar = ebVar.OooO0O0) != null) {
                abVar.OooO0oO = (long) ((System.nanoTime() - C1353eb.this.OooO0o0) / 1000000.0d);
            }
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        /* renamed from: a */
        public final void mo965a() {
            C1353eb.this.OooO0o0 = System.nanoTime();
        }
    }

    public static synchronized C1353eb OooO00o() {
        C1353eb ebVar;
        synchronized (C1353eb.class) {
            if (OooO == null) {
                OooO = new C1353eb();
            }
            ebVar = OooO;
        }
        return ebVar;
    }

    public static /* synthetic */ void OooO0O0(String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.current.screen", str2);
        hashMap.put(str, Long.toString(j));
        C1704o8.OooOOoo().OooOOo0("Flurry.ForegroundTime", C1567kd.OooO00o.PERFORMANCE, hashMap);
    }

    public final void OooO0OO() {
        if (this.OooO00o == null) {
            C1779qa.OooO0OO(3, "ScreenTimeMonitor", "Register Screen Time metrics.");
            long nanoTime = System.nanoTime();
            this.OooO0o = nanoTime;
            this.OooO0o0 = nanoTime;
            this.OooO00o = new OooO00o();
            C1280cb.OooO00o().OooO0OO(this.OooO00o);
        }
    }
}
