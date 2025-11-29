package cn.jiguang.a.a.d;

import android.app.Application;
import android.content.Context;
import cn.jiguang.a.b.c;
import cn.jiguang.d.a;
import cn.jiguang.d.d.x;
import cn.jiguang.g.i;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {
    public static boolean a = false;
    public static boolean b = false;
    private static volatile b c;
    private ExecutorService d = Executors.newSingleThreadExecutor();
    private String e = null;
    private String f = null;
    private long g = 30;
    private long h = 0;
    private long i = 0;
    private boolean j = true;
    private boolean k = false;
    private boolean l = true;
    private long m = 0;
    private JSONObject n = null;
    private final Object o = new Object();

    private b() {
    }

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                c = new b();
            }
        }
        return c;
    }

    private JSONObject a(Context context, long j) {
        c.a().b(context, "cur_session_start", this.h);
        StringBuilder sb = new StringBuilder();
        String b2 = a.b(context);
        if (!i.a(b2)) {
            sb.append(b2);
        }
        String i = cn.jiguang.g.a.i(context);
        if (!i.a(i)) {
            sb.append(i);
        }
        sb.append(j);
        this.f = cn.jiguang.g.a.a(sb.toString());
        c.a().b(context, "session_id", this.f);
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject);
            x.a(context, jSONObject, "active_launch");
            jSONObject.put("session_id", this.f);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        if ((r9.h - r7) <= (r9.g * 1000)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
        if ((r9.h - r9.i) <= (r9.g * 1000)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(b bVar, Context context) {
        JSONObject d;
        boolean z = false;
        if (bVar.j) {
            bVar.j = false;
            long a2 = c.a().a(context, "last_pause", -1L);
            if (a2 != -1) {
            }
            z = true;
        }
        if (z) {
            JSONArray jSONArray = new JSONArray();
            JSONObject a3 = bVar.a(context, bVar.h);
            if (a3 != null) {
                jSONArray.put(a3);
            }
            synchronized (bVar.o) {
                d = bVar.d(context);
                if (d != null && d.length() > 0) {
                    try {
                        x.a(context, d, "active_terminate");
                    } catch (Exception unused) {
                    }
                    x.a(context, "jpush_stat_cache.json", (JSONObject) null);
                    bVar.n = null;
                }
            }
            if (d != null && d.length() > 0) {
                jSONArray.put(d);
            }
            x.a(context, jSONArray);
            return;
        }
        bVar.f = c.a().a(context, "session_id", (String) null);
    }

    private static void a(JSONObject jSONObject) {
        String a2 = cn.jiguang.d.h.c.a();
        String str = a2.split("_")[0];
        String str2 = a2.split("_")[1];
        jSONObject.put("date", str);
        jSONObject.put("time", str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(b bVar, Context context) {
        if (context != null) {
            synchronized (bVar.o) {
                c.a().b(context, "last_pause", bVar.i);
                c.a().b(context, "cur_seesion_end", bVar.i);
                JSONObject d = bVar.d(context);
                if (d == null) {
                    d = new JSONObject();
                }
                try {
                    long a2 = c.a().a(context, "cur_session_start", 0L);
                    long j = 10;
                    if (a2 == 0) {
                        long j2 = bVar.i - bVar.m;
                        if (j2 > 0) {
                            j = j2 / 1000;
                        }
                        c.a().b(context, "cur_session_start", bVar.m);
                    } else {
                        j = (bVar.i - a2) / 1000;
                    }
                    d.put("duration", j);
                    d.put("itime", cn.jiguang.d.a.a.q());
                    d.put("session_id", bVar.f);
                    a(d);
                } catch (Exception unused) {
                }
                bVar.n = d;
                if (bVar.n != null) {
                    try {
                        x.a(context, bVar.n.toString().getBytes("utf-8").length);
                    } catch (UnsupportedEncodingException | Exception unused2) {
                    }
                }
                x.a(context, "jpush_stat_cache.json", d);
            }
        }
    }

    private boolean c(Context context, String str) {
        if (!this.l || context == null) {
            return false;
        }
        if (!(context instanceof Application)) {
            return true;
        }
        cn.jiguang.e.c.d("JPushSA", "Context should be an Activity on this method : " + str);
        return false;
    }

    private JSONObject d(Context context) {
        if (this.n == null) {
            this.n = x.a(context, "jpush_stat_cache.json");
        }
        return this.n;
    }

    public final void a(Context context) {
        if (c(context, "onResume")) {
            a = true;
            try {
                this.k = false;
            } catch (ClassCastException | Exception unused) {
            }
            if (!this.k) {
                this.k = true;
                this.h = System.currentTimeMillis();
                this.e = context.getClass().getName();
                try {
                    this.d.execute(new e(this, context.getApplicationContext()));
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void a(Context context, String str) {
        if (!this.k) {
            this.k = true;
            this.e = str;
            this.h = System.currentTimeMillis();
            try {
                this.d.execute(new c(this, context.getApplicationContext()));
            } catch (Throwable unused) {
            }
        }
    }

    public final void b(Context context) {
        if (c(context, "onPause")) {
            b = true;
            try {
                this.k = true;
            } catch (ClassCastException unused) {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.k) {
                this.k = false;
                String str = this.e;
                if (str != null && str.equals(context.getClass().getName())) {
                    this.i = System.currentTimeMillis();
                    this.m = this.h;
                    try {
                        this.d.execute(new f(this, context.getApplicationContext()));
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public final void b(Context context, String str) {
        if (this.k) {
            this.k = false;
            String str2 = this.e;
            if (str2 == null || !str2.equals(str)) {
                cn.jiguang.e.c.d("JPushSA", "page name didn't match the last one passed by onResume");
                return;
            }
            this.i = System.currentTimeMillis();
            try {
                this.d.execute(new d(this, context.getApplicationContext()));
            } catch (Throwable unused) {
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x001d
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public final void c(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = r2.e     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L1d     // Catch: java.lang.Exception -> L1d
            boolean r0 = r2.k     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L1d     // Catch: java.lang.Exception -> L1d
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L1d
            r0 = move-result     // Catch: java.lang.Exception -> L1d
            r2.i = r0     // Catch: java.lang.Exception -> L1d
            r3.getApplicationContext()     // Catch: java.lang.Exception -> L1d
            r3 = move-result     // Catch: java.lang.Exception -> L1d
            java.util.concurrent.ExecutorService r0 = r2.d
            cn.jiguang.a.a.d.g r1 = new cn.jiguang.a.a.d.g
            r1.<init>(r2, r3)
            r0.execute(r1)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.a.a.d.b.c(android.content.Context):void");
    }
}
