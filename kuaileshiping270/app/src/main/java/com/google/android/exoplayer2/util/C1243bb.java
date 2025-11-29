package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.view.ViewTreeObserver;
import com.google.android.exoplayer2.util.C1280cb;
import com.google.android.exoplayer2.util.C1567kd;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.bb */
/* loaded from: classes6.dex */
public final class C1243bb {
    public static final long OooO = System.nanoTime();
    public static C1243bb OooO0oo;
    public long OooO00o;
    public long OooO0O0;
    public long OooO0OO;
    public C1280cb.OooO0O0 OooO0o0;
    public boolean OooO0o = false;
    public boolean OooO0oO = false;
    public Map<String, String> OooO0Oo = new HashMap();

    /* renamed from: com.google.android.exoplayer2.util.bb$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements C1280cb.OooO0O0 {

        /* renamed from: com.google.android.exoplayer2.util.bb$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class ViewTreeObserver$OnGlobalLayoutListenerC3012OooO00o implements ViewTreeObserver.OnGlobalLayoutListener {
            public final /* synthetic */ Activity OooO0Oo;

            public ViewTreeObserver$OnGlobalLayoutListenerC3012OooO00o(Activity activity) {
                this.OooO0Oo = activity;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.OooO0Oo.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                C1243bb bbVar = C1243bb.this;
                this.OooO0Oo.getApplication();
                C1243bb.OooO0Oo(bbVar);
                C1243bb.this.OooO0OO(this.OooO0Oo, "onGlobalLayout", "fl.layout.time", "fl.layout.runtime.memory", "fl.layout.system.memory");
                C1243bb.this.OooO0oO = true;
                if (C1243bb.this.OooO0o) {
                    C1243bb.this.OooO0o();
                }
            }
        }

        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        public final void OooO00o(Activity activity) {
            activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC3012OooO00o(activity));
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        public final void OooO0O0(Activity activity) {
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        public final void OooO0OO(Activity activity) {
            C1243bb.this.OooO0OO(activity, "onActivityResumed", "fl.resume.time", "fl.resume.runtime.memory", "fl.resume.system.memory");
        }

        @Override // com.google.android.exoplayer2.util.C1280cb.OooO0O0
        /* renamed from: a */
        public final void mo965a() {
        }
    }

    public static synchronized C1243bb OooO00o() {
        C1243bb bbVar;
        synchronized (C1243bb.class) {
            if (OooO0oo == null) {
                OooO0oo = new C1243bb();
            }
            bbVar = OooO0oo;
        }
        return bbVar;
    }

    public static /* synthetic */ void OooO0Oo(C1243bb bbVar) {
        if (bbVar.OooO0o0 != null) {
            C1280cb OooO00o2 = C1280cb.OooO00o();
            C1280cb.OooO0O0 oooO0O0 = bbVar.OooO0o0;
            synchronized (OooO00o2.OooO0O0) {
                OooO00o2.OooO0O0.remove(oooO0O0);
            }
            bbVar.OooO0o0 = null;
        }
    }

    public final void OooO0O0(Context context, Cursor cursor) {
        if (this.OooO0o0 == null) {
            boolean z = true;
            if (cursor != null) {
                cursor.moveToFirst();
                this.OooO00o = cursor.getLong(0);
                this.OooO0O0 = cursor.getLong(1);
                this.OooO0OO = cursor.getLong(2);
                cursor.close();
            } else {
                Runtime runtime = Runtime.getRuntime();
                ActivityManager.MemoryInfo OooO00o2 = C1317db.OooO00o(context);
                this.OooO00o = OooO;
                this.OooO0O0 = runtime.totalMemory() - runtime.freeMemory();
                this.OooO0OO = OooO00o2.totalMem - OooO00o2.availMem;
            }
            StringBuilder sb = new StringBuilder("Registered with Content Provider: ");
            if (cursor == null) {
                z = false;
            }
            sb.append(z);
            sb.append(", start time: ");
            sb.append(this.OooO00o);
            sb.append(", runtime memory: ");
            sb.append(this.OooO0O0);
            sb.append(", system memory: ");
            sb.append(this.OooO0OO);
            C1779qa.OooO0OO(3, "ColdStartMonitor", sb.toString());
            this.OooO0o0 = new OooO00o();
            C1280cb.OooO00o().OooO0OO(this.OooO0o0);
        }
    }

    public final void OooO0OO(Context context, String str, String str2, String str3, String str4) {
        long nanoTime = (long) ((System.nanoTime() - this.OooO00o) / 1000000.0d);
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.totalMemory() - runtime.freeMemory();
        long j = freeMemory - this.OooO0O0;
        long j2 = 0;
        if (j < 0) {
            j = 0;
        }
        ActivityManager.MemoryInfo OooO00o2 = C1317db.OooO00o(context);
        long j3 = OooO00o2.totalMem - OooO00o2.availMem;
        long j4 = j3 - this.OooO0OO;
        if (j4 >= 0) {
            j2 = j4;
        }
        C1779qa.OooO0OO(3, "ColdStartMonitor", str + " time: " + nanoTime + ", runtime memory usage: " + freeMemory + ", system memory usage: " + j3);
        this.OooO0Oo.put(str2, Long.toString(nanoTime));
        this.OooO0Oo.put(str3, Long.toString(j));
        this.OooO0Oo.put(str4, Long.toString(j2));
    }

    public final synchronized void OooO0o() {
        if (!this.OooO0Oo.isEmpty()) {
            C1779qa.OooO0OO(4, "ColdStartMonitor", "Log Cold Start time event: " + this.OooO0Oo);
            C1704o8.OooOOoo().OooOOo0("Flurry.ColdStartTime", C1567kd.OooO00o.PERFORMANCE, this.OooO0Oo);
            this.OooO0Oo.clear();
        }
    }
}
