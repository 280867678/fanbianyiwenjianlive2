package com.mixpanel.android.viewcrawler;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.JsonWriter;
import com.mixpanel.android.mpmetrics.AbstractC8393n;
import com.mixpanel.android.mpmetrics.AbstractC8398r;
import com.mixpanel.android.mpmetrics.AbstractC8405u;
import com.mixpanel.android.mpmetrics.C8368i;
import com.mixpanel.android.mpmetrics.C8369j;
import com.mixpanel.android.mpmetrics.C8409y;
import com.mixpanel.android.util.C8432d;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.util.C8436g;
import com.mixpanel.android.util.ImageStore;
import com.mixpanel.android.viewcrawler.AbstractC8480l;
import com.mixpanel.android.viewcrawler.C8456d;
import com.mixpanel.android.viewcrawler.EditProtocol;
import com.mixpanel.android.viewcrawler.EditorConnection;
import com.umeng.commonsdk.proguard.C16041ao;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.ssl.SSLSocketFactory;
import javax.xml.transform.OutputKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@TargetApi(16)
/* renamed from: com.mixpanel.android.viewcrawler.j */
/* loaded from: classes3.dex */
public class C8466j implements AbstractC8463g, AbstractC8465i, AbstractC8480l.AbstractC8493i {

    /* renamed from: A */
    private static final int f27337A = 13;

    /* renamed from: B */
    private static final int f27338B = 30000;

    /* renamed from: C */
    private static final String f27339C = "MixpanelAPI.ViewCrawler";

    /* renamed from: k */
    private static final String f27340k = "mixpanel.viewcrawler.changes";

    /* renamed from: l */
    private static final String f27341l = "mixpanel.viewcrawler.changes";

    /* renamed from: m */
    private static final String f27342m = "mixpanel.viewcrawler.bindings";

    /* renamed from: n */
    private static final int f27343n = 0;

    /* renamed from: o */
    private static final int f27344o = 1;

    /* renamed from: p */
    private static final int f27345p = 2;

    /* renamed from: q */
    private static final int f27346q = 3;

    /* renamed from: r */
    private static final int f27347r = 4;

    /* renamed from: s */
    private static final int f27348s = 5;

    /* renamed from: t */
    private static final int f27349t = 6;

    /* renamed from: u */
    private static final int f27350u = 7;

    /* renamed from: v */
    private static final int f27351v = 8;

    /* renamed from: w */
    private static final int f27352w = 9;

    /* renamed from: x */
    private static final int f27353x = 10;

    /* renamed from: y */
    private static final int f27354y = 11;

    /* renamed from: z */
    private static final int f27355z = 12;

    /* renamed from: a */
    private final C8368i f27356a;

    /* renamed from: b */
    private final Context f27357b;

    /* renamed from: c */
    private final C8369j f27358c;

    /* renamed from: d */
    private final C8448b f27359d;

    /* renamed from: f */
    private final C8409y f27361f;

    /* renamed from: g */
    private final Map<String, String> f27362g;

    /* renamed from: h */
    private final HandlerC8473f f27363h;

    /* renamed from: e */
    private final C8453c f27360e = new C8453c();

    /* renamed from: i */
    private final float f27364i = Resources.getSystem().getDisplayMetrics().scaledDensity;

    /* renamed from: j */
    private final Set<AbstractC8393n> f27365j = Collections.newSetFromMap(new ConcurrentHashMap());

    public C8466j(Context context, String str, C8369j jVar, C8409y yVar) {
        this.f27356a = C8368i.m42788a(context);
        this.f27357b = context;
        this.f27361f = yVar;
        this.f27362g = jVar.m42682i();
        HandlerThread handlerThread = new HandlerThread(C8466j.class.getCanonicalName());
        handlerThread.setPriority(10);
        handlerThread.start();
        this.f27363h = new HandlerC8473f(context, str, handlerThread.getLooper(), this);
        this.f27359d = new C8448b(jVar, this.f27363h);
        this.f27358c = jVar;
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C8470c());
        this.f27361f.addOnTweakDeclaredListener(new C8409y.AbstractC8422a() { // from class: com.mixpanel.android.viewcrawler.j.1
            @Override // com.mixpanel.android.mpmetrics.C8409y.AbstractC8422a
            /* renamed from: a */
            public void mo42304a() {
                C8466j.this.f27363h.sendMessage(C8466j.this.f27363h.obtainMessage(4));
            }
        });
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    /* renamed from: a */
    public void mo42321a() {
        this.f27363h.m42290a();
        mo42317b();
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    /* renamed from: b */
    public void mo42317b() {
        HandlerC8473f fVar = this.f27363h;
        fVar.sendMessage(fVar.obtainMessage(0));
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    /* renamed from: a */
    public void mo42318a(JSONArray jSONArray) {
        if (jSONArray != null) {
            Message obtainMessage = this.f27363h.obtainMessage(13);
            obtainMessage.obj = jSONArray;
            this.f27363h.sendMessage(obtainMessage);
        }
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    /* renamed from: c */
    public C8409y mo42314c() {
        return this.f27361f;
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    /* renamed from: b */
    public void mo42315b(JSONArray jSONArray) {
        if (jSONArray != null) {
            Message obtainMessage = this.f27363h.obtainMessage(5);
            obtainMessage.obj = jSONArray;
            this.f27363h.sendMessage(obtainMessage);
        }
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    /* renamed from: c */
    public void mo42312c(JSONArray jSONArray) {
        if (jSONArray != null) {
            Message obtainMessage = this.f27363h.obtainMessage(9);
            obtainMessage.obj = jSONArray;
            this.f27363h.sendMessage(obtainMessage);
        }
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    public void addOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar) {
        if (nVar != null) {
            this.f27365j.add(nVar);
            return;
        }
        throw new NullPointerException("Listener cannot be null");
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
    public void removeOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar) {
        this.f27365j.remove(nVar);
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8463g
    /* renamed from: a */
    public void mo42319a(String str) {
        Message obtainMessage = this.f27363h.obtainMessage();
        obtainMessage.what = 7;
        obtainMessage.obj = str;
        this.f27363h.sendMessage(obtainMessage);
    }

    @Override // com.mixpanel.android.viewcrawler.AbstractC8480l.AbstractC8493i
    /* renamed from: a */
    public void mo42241a(AbstractC8480l.C8488e eVar) {
        Message obtainMessage = this.f27363h.obtainMessage();
        obtainMessage.what = 12;
        obtainMessage.obj = eVar;
        this.f27363h.sendMessage(obtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.j$b */
    /* loaded from: classes3.dex */
    public class RunnableC8469b implements Runnable {

        /* renamed from: b */
        private volatile boolean f27369b = true;

        public RunnableC8469b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f27369b) {
                C8466j.this.f27363h.sendMessage(C8466j.this.f27363h.obtainMessage(1));
            }
            C8466j.this.f27363h.postDelayed(this, 30000L);
        }

        /* renamed from: a */
        public void m42296a() {
            this.f27369b = false;
            C8466j.this.f27363h.post(this);
        }

        /* renamed from: b */
        public void m42295b() {
            this.f27369b = true;
            C8466j.this.f27363h.removeCallbacks(this);
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.j$c */
    /* loaded from: classes3.dex */
    private class C8470c implements Application.ActivityLifecycleCallbacks, C8456d.AbstractC8457a {

        /* renamed from: b */
        private final C8456d f27371b = new C8456d(this);

        /* renamed from: c */
        private final RunnableC8469b f27372c;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        public C8470c() {
            this.f27372c = new RunnableC8469b();
        }

        @Override // com.mixpanel.android.viewcrawler.C8456d.AbstractC8457a
        /* renamed from: a */
        public void mo42294a() {
            C8466j.this.f27358c.m42697d("$ab_gesture3");
            C8466j.this.f27363h.sendMessage(C8466j.this.f27363h.obtainMessage(1));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            m42293a(activity);
            C8466j.this.f27360e.mo42322b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C8466j.this.f27360e.mo42324a(activity);
            m42291b(activity);
        }

        /* renamed from: a */
        private void m42293a(Activity activity) {
            if (m42292b() && !C8466j.this.f27356a.m42775g()) {
                this.f27372c.m42296a();
            } else if (!C8466j.this.f27356a.m42776f()) {
                SensorManager sensorManager = (SensorManager) activity.getSystemService(C16041ao.f49848aa);
                sensorManager.registerListener(this.f27371b, sensorManager.getDefaultSensor(1), 3);
            }
        }

        /* renamed from: b */
        private void m42291b(Activity activity) {
            if (m42292b() && !C8466j.this.f27356a.m42775g()) {
                this.f27372c.m42295b();
            } else if (!C8466j.this.f27356a.m42776f()) {
                ((SensorManager) activity.getSystemService(C16041ao.f49848aa)).unregisterListener(this.f27371b);
            }
        }

        /* renamed from: b */
        private boolean m42292b() {
            if (Build.HARDWARE.toLowerCase().equals("goldfish") || Build.HARDWARE.toLowerCase().equals("ranchu")) {
                return (Build.BRAND.toLowerCase().startsWith("generic") || Build.BRAND.toLowerCase().equals("android") || Build.BRAND.toLowerCase().equals("google")) && Build.DEVICE.toLowerCase().startsWith("generic") && Build.PRODUCT.toLowerCase().contains(CommonUtils.f55853d) && Build.MODEL.toLowerCase(Locale.US).contains(CommonUtils.f55853d);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.j$f */
    /* loaded from: classes3.dex */
    public class HandlerC8473f extends Handler {

        /* renamed from: b */
        private EditorConnection f27381b;

        /* renamed from: c */
        private C8475k f27382c = null;

        /* renamed from: d */
        private final String f27383d;

        /* renamed from: e */
        private final Lock f27384e;

        /* renamed from: f */
        private final EditProtocol f27385f;

        /* renamed from: g */
        private final ImageStore f27386g;

        /* renamed from: h */
        private final Map<String, C8436g<String, JSONObject>> f27387h;

        /* renamed from: i */
        private final Map<String, C8436g<String, Object>> f27388i;

        /* renamed from: j */
        private final List<String> f27389j;

        /* renamed from: k */
        private final Map<String, C8436g<String, JSONObject>> f27390k;

        /* renamed from: l */
        private final Set<C8471d> f27391l;

        /* renamed from: m */
        private final Set<C8472e> f27392m;

        /* renamed from: n */
        private final Set<C8436g<Integer, Integer>> f27393n;

        /* renamed from: o */
        private final Set<C8436g<String, JSONObject>> f27394o;

        /* renamed from: p */
        private final Set<C8436g<String, JSONObject>> f27395p;

        /* renamed from: q */
        private final Set<C8436g<Integer, Integer>> f27396q;

        public HandlerC8473f(Context context, String str, Looper looper, AbstractC8480l.AbstractC8493i iVar) {
            super(looper);
            this.f27383d = str;
            String F = C8466j.this.f27356a.m42793F();
            AbstractC8398r.C8400b bVar = new AbstractC8398r.C8400b(F == null ? context.getPackageName() : F, context);
            this.f27386g = new ImageStore(context, "ViewCrawler");
            this.f27385f = new EditProtocol(context, bVar, this.f27386g, iVar);
            this.f27395p = new HashSet();
            this.f27387h = new HashMap();
            this.f27388i = new HashMap();
            this.f27389j = new ArrayList();
            this.f27390k = new HashMap();
            this.f27391l = new HashSet();
            this.f27392m = new HashSet();
            this.f27393n = new HashSet();
            this.f27394o = new HashSet();
            this.f27396q = new HashSet();
            this.f27384e = new ReentrantLock();
            this.f27384e.lock();
        }

        /* renamed from: a */
        public void m42290a() {
            this.f27384e.unlock();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f27384e.lock();
            try {
                switch (message.what) {
                    case 0:
                        m42283b();
                        break;
                    case 1:
                        m42279c();
                        break;
                    case 2:
                        m42284a((JSONObject) message.obj);
                        break;
                    case 3:
                        m42280b((JSONObject) message.obj);
                        break;
                    case 4:
                        m42275d();
                        break;
                    case 5:
                        m42277c((JSONArray) message.obj);
                        break;
                    case 6:
                        m42272e((JSONObject) message.obj);
                        break;
                    case 7:
                        m42278c((String) message.obj);
                        break;
                    case 8:
                        m42273e();
                        break;
                    case 9:
                        m42281b((JSONArray) message.obj);
                        break;
                    case 10:
                        m42276c((JSONObject) message.obj);
                        break;
                    case 11:
                        m42274d((JSONObject) message.obj);
                        break;
                    case 12:
                        m42289a((AbstractC8480l.C8488e) message.obj);
                        break;
                    case 13:
                        m42285a((JSONArray) message.obj);
                        break;
                }
            } finally {
                this.f27384e.unlock();
            }
        }

        /* renamed from: b */
        private void m42283b() {
            SharedPreferences g = m42270g();
            String string = g.getString("mixpanel.viewcrawler.changes", null);
            String string2 = g.getString(C8466j.f27342m, null);
            this.f27391l.clear();
            this.f27392m.clear();
            this.f27396q.clear();
            m42287a(string, false);
            this.f27394o.clear();
            m42288a(string2);
            m42271f();
        }

        /* renamed from: a */
        private void m42285a(JSONArray jSONArray) {
            SharedPreferences.Editor edit = m42270g().edit();
            edit.putString("mixpanel.viewcrawler.changes", jSONArray.toString());
            edit.apply();
        }

        /* renamed from: a */
        private void m42287a(String str, boolean z) {
            if (str != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        C8436g<Integer, Integer> gVar = new C8436g<>(Integer.valueOf(jSONObject.getInt("experiment_id")), Integer.valueOf(jSONObject.getInt("id")));
                        JSONArray jSONArray2 = jSONObject.getJSONArray("actions");
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                            this.f27391l.add(new C8471d(jSONObject2.getString("name"), C8432d.m42396a(jSONObject2, "target_activity"), jSONObject2, gVar));
                        }
                        JSONArray jSONArray3 = jSONObject.getJSONArray("tweaks");
                        int length3 = jSONArray3.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            JSONObject jSONObject3 = jSONArray3.getJSONObject(i3);
                            this.f27392m.add(new C8472e(jSONObject3.getString("name"), jSONObject3, gVar));
                        }
                        if (!z) {
                            this.f27396q.add(gVar);
                        }
                        if (length3 == 0 && length2 == 0) {
                            this.f27393n.add(gVar);
                        }
                    }
                } catch (JSONException e) {
                    C8435f.m42388c(C8466j.f27339C, "JSON error when loading ab tests / tweaks, clearing persistent memory", e);
                    SharedPreferences.Editor edit = m42270g().edit();
                    edit.remove("mixpanel.viewcrawler.changes");
                    edit.apply();
                }
            }
        }

        /* renamed from: a */
        private void m42288a(String str) {
            if (str != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    this.f27394o.clear();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        this.f27394o.add(new C8436g<>(C8432d.m42396a(jSONObject, "target_activity"), jSONObject));
                    }
                } catch (JSONException e) {
                    C8435f.m42388c(C8466j.f27339C, "JSON error when loading event bindings, clearing persistent memory", e);
                    SharedPreferences.Editor edit = m42270g().edit();
                    edit.remove(C8466j.f27342m);
                    edit.apply();
                }
            }
        }

        /* renamed from: c */
        private void m42279c() {
            C8435f.m42394a(C8466j.f27339C, "connecting to editor");
            EditorConnection editorConnection = this.f27381b;
            if (editorConnection == null || !editorConnection.m42367a()) {
                SSLSocketFactory G = C8466j.this.f27356a.m42792G();
                if (G == null) {
                    C8435f.m42394a(C8466j.f27339C, "SSL is not available on this device, no connection will be attempted to the events editor.");
                    return;
                }
                String str = C8368i.m42788a(C8466j.this.f27357b).m42761u() + this.f27383d;
                try {
                    this.f27381b = new EditorConnection(new URI(str), new C8468a(), G.createSocket());
                } catch (EditorConnection.EditorConnectionException e) {
                    C8435f.m42384e(C8466j.f27339C, "Error connecting to URI " + str, e);
                } catch (IOException e2) {
                    C8435f.m42388c(C8466j.f27339C, "Can't create SSL Socket to connect to editor service", e2);
                } catch (URISyntaxException e3) {
                    C8435f.m42384e(C8466j.f27339C, "Error parsing URI " + str + " for editor websocket", e3);
                }
            } else {
                C8435f.m42394a(C8466j.f27339C, "There is already a valid connection to an events editor.");
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:19:0x005b
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1210)
            	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1018)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
            */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005c -> B:21:0x005f). Please submit an issue!!! */
        /* renamed from: b */
        private void m42282b(java.lang.String r5) {
            /*
                r4 = this;
                java.lang.String r0 = "Could not close output writer to editor"
                java.lang.String r1 = "MixpanelAPI.ViewCrawler"
                com.mixpanel.android.viewcrawler.EditorConnection r2 = r4.f27381b
                if (r2 == 0) goto L69
                boolean r2 = r2.m42367a()
                if (r2 == 0) goto L69
                com.mixpanel.android.viewcrawler.EditorConnection r2 = r4.f27381b
                boolean r2 = r2.m42365b()
                if (r2 != 0) goto L17
                goto L69
            L17:
                org.json.JSONObject r2 = new org.json.JSONObject
                r2.<init>()
                java.lang.String r3 = "error_message"
                r2.put(r3, r5)     // Catch: org.json.JSONException -> L22
                goto L28
            L22:
                r5 = move-exception
                java.lang.String r3 = "Apparently impossible JSONException"
                com.mixpanel.android.util.C8435f.m42384e(r1, r3, r5)
            L28:
                java.io.OutputStreamWriter r5 = new java.io.OutputStreamWriter
                com.mixpanel.android.viewcrawler.EditorConnection r3 = r4.f27381b
                java.io.BufferedOutputStream r3 = r3.m42363c()
                r5.<init>(r3)
                java.lang.String r3 = "{\"type\": \"error\", "
                r5.write(r3)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
                java.lang.String r3 = "\"payload\": "
                r5.write(r3)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
                r5.write(r2)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
                java.lang.String r2 = "}"
                r5.write(r2)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
                r5.close()     // Catch: java.io.IOException -> L5b
                goto L5f
            L4f:
                r2 = move-exception
                goto L60
            L51:
                r2 = move-exception
                java.lang.String r3 = "Can't write error message to editor"
                com.mixpanel.android.util.C8435f.m42384e(r1, r3, r2)     // Catch: java.lang.Throwable -> L4f
                r5.close()     // Catch: java.io.IOException -> L5b
                goto L5f
            L5b:
                r5 = move-exception
                com.mixpanel.android.util.C8435f.m42384e(r1, r0, r5)
            L5f:
                return
            L60:
                r5.close()     // Catch: java.io.IOException -> L64
                goto L68
            L64:
                r5 = move-exception
                com.mixpanel.android.util.C8435f.m42384e(r1, r0, r5)
            L68:
                throw r2
            L69:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.viewcrawler.C8466j.HandlerC8473f.m42282b(java.lang.String):void");
        }

        /* renamed from: d */
        private void m42275d() {
            EditorConnection editorConnection = this.f27381b;
            if (editorConnection != null && editorConnection.m42367a() && this.f27381b.m42365b()) {
                JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(this.f27381b.m42363c()));
                try {
                    try {
                        try {
                            jsonWriter.beginObject();
                            jsonWriter.name("type").value("device_info_response");
                            jsonWriter.name("payload").beginObject();
                            jsonWriter.name(C16041ao.f49853af).value("Android");
                            JsonWriter name = jsonWriter.name(C16041ao.f49829I);
                            name.value(Build.BRAND + "/" + Build.MODEL);
                            jsonWriter.name("scaled_density").value((double) C8466j.this.f27364i);
                            for (Map.Entry entry : C8466j.this.f27362g.entrySet()) {
                                jsonWriter.name((String) entry.getKey()).value((String) entry.getValue());
                            }
                            Map<String, C8409y.C8423b> a = C8466j.this.f27361f.m42477a();
                            jsonWriter.name("tweaks").beginArray();
                            for (Map.Entry<String, C8409y.C8423b> entry2 : a.entrySet()) {
                                C8409y.C8423b value = entry2.getValue();
                                jsonWriter.beginObject();
                                jsonWriter.name("name").value(entry2.getKey());
                                jsonWriter.name("minimum").value(value.m42437d());
                                jsonWriter.name("maximum").value(value.m42436e());
                                int i = value.f27197a;
                                if (i == 1) {
                                    jsonWriter.name("type").value("boolean");
                                    jsonWriter.name("value").value(value.m42438c().booleanValue());
                                    jsonWriter.name("default").value(((Boolean) value.m42435f()).booleanValue());
                                } else if (i == 2) {
                                    jsonWriter.name("type").value("number");
                                    jsonWriter.name(OutputKeys.ENCODING).value("d");
                                    jsonWriter.name("value").value(value.m42440b().doubleValue());
                                    jsonWriter.name("default").value(((Number) value.m42435f()).doubleValue());
                                } else if (i == 3) {
                                    jsonWriter.name("type").value("number");
                                    jsonWriter.name(OutputKeys.ENCODING).value("l");
                                    jsonWriter.name("value").value(value.m42440b().longValue());
                                    jsonWriter.name("default").value(((Number) value.m42435f()).longValue());
                                } else if (i != 4) {
                                    C8435f.m42383f(C8466j.f27339C, "Unrecognized Tweak Type " + value.f27197a + " encountered.");
                                } else {
                                    jsonWriter.name("type").value("string");
                                    jsonWriter.name("value").value(value.m42444a());
                                    jsonWriter.name("default").value((String) value.m42435f());
                                }
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                            jsonWriter.endObject();
                            jsonWriter.endObject();
                            jsonWriter.close();
                        } catch (IOException e) {
                            C8435f.m42384e(C8466j.f27339C, "Can't write device_info to server", e);
                            jsonWriter.close();
                        }
                    } catch (Throwable th) {
                        try {
                            jsonWriter.close();
                        } catch (IOException e2) {
                            C8435f.m42384e(C8466j.f27339C, "Can't close websocket writer", e2);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    C8435f.m42384e(C8466j.f27339C, "Can't close websocket writer", e3);
                }
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:17:0x008a
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1210)
            	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1018)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
            */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008b -> B:19:0x008e). Please submit an issue!!! */
        /* renamed from: a */
        private void m42284a(org.json.JSONObject r9) {
            /*
                r8 = this;
                java.lang.String r0 = "}"
                java.lang.String r1 = "Can't close writer."
                java.lang.String r2 = "MixpanelAPI.ViewCrawler"
                long r3 = java.lang.System.currentTimeMillis()
                java.lang.String r5 = "payload"
                org.json.JSONObject r9 = r9.getJSONObject(r5)     // Catch: com.mixpanel.android.viewcrawler.EditProtocol.BadInstructionsException -> L98 org.json.JSONException -> La6
                java.lang.String r5 = "config"
                boolean r5 = r9.has(r5)     // Catch: com.mixpanel.android.viewcrawler.EditProtocol.BadInstructionsException -> L98 org.json.JSONException -> La6
                if (r5 == 0) goto L26
                com.mixpanel.android.viewcrawler.EditProtocol r5 = r8.f27385f     // Catch: com.mixpanel.android.viewcrawler.EditProtocol.BadInstructionsException -> L98 org.json.JSONException -> La6
                com.mixpanel.android.viewcrawler.k r9 = r5.m42369b(r9)     // Catch: com.mixpanel.android.viewcrawler.EditProtocol.BadInstructionsException -> L98 org.json.JSONException -> La6
                r8.f27382c = r9     // Catch: com.mixpanel.android.viewcrawler.EditProtocol.BadInstructionsException -> L98 org.json.JSONException -> La6
                java.lang.String r9 = "Initializing snapshot with configuration"
                com.mixpanel.android.util.C8435f.m42394a(r2, r9)     // Catch: com.mixpanel.android.viewcrawler.EditProtocol.BadInstructionsException -> L98 org.json.JSONException -> La6
            L26:
                com.mixpanel.android.viewcrawler.k r9 = r8.f27382c
                if (r9 != 0) goto L35
                java.lang.String r9 = "No snapshot configuration (or a malformed snapshot configuration) was sent."
                r8.m42282b(r9)
                java.lang.String r9 = "Mixpanel editor is misconfigured, sent a snapshot request without a valid configuration."
                com.mixpanel.android.util.C8435f.m42387d(r2, r9)
                return
            L35:
                com.mixpanel.android.viewcrawler.EditorConnection r9 = r8.f27381b
                java.io.BufferedOutputStream r9 = r9.m42363c()
                java.io.OutputStreamWriter r5 = new java.io.OutputStreamWriter
                r5.<init>(r9)
                java.lang.String r6 = "{"
                r5.write(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                java.lang.String r6 = "\"type\": \"snapshot_response\","
                r5.write(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                java.lang.String r6 = "\"payload\": {"
                r5.write(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                java.lang.String r6 = "\"activities\":"
                r5.write(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                r5.flush()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                com.mixpanel.android.viewcrawler.k r6 = r8.f27382c     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                com.mixpanel.android.viewcrawler.j r7 = com.mixpanel.android.viewcrawler.C8466j.this     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                com.mixpanel.android.viewcrawler.c r7 = com.mixpanel.android.viewcrawler.C8466j.m42313c(r7)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                r6.m42266a(r7, r9)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                long r6 = r6 - r3
                java.lang.String r9 = ",\"snapshot_time_millis\": "
                r5.write(r9)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                java.lang.String r9 = java.lang.Long.toString(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                r5.write(r9)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                r5.write(r0)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                r5.write(r0)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L80
                r5.close()     // Catch: java.io.IOException -> L8a
                goto L8e
            L7e:
                r9 = move-exception
                goto L8f
            L80:
                r9 = move-exception
                java.lang.String r0 = "Can't write snapshot request to server"
                com.mixpanel.android.util.C8435f.m42384e(r2, r0, r9)     // Catch: java.lang.Throwable -> L7e
                r5.close()     // Catch: java.io.IOException -> L8a
                goto L8e
            L8a:
                r9 = move-exception
                com.mixpanel.android.util.C8435f.m42384e(r2, r1, r9)
            L8e:
                return
            L8f:
                r5.close()     // Catch: java.io.IOException -> L93
                goto L97
            L93:
                r0 = move-exception
                com.mixpanel.android.util.C8435f.m42384e(r2, r1, r0)
            L97:
                throw r9
            L98:
                r9 = move-exception
                java.lang.String r0 = "Editor sent malformed message with snapshot request"
                com.mixpanel.android.util.C8435f.m42384e(r2, r0, r9)
                java.lang.String r9 = r9.getMessage()
                r8.m42282b(r9)
                return
            La6:
                r9 = move-exception
                java.lang.String r0 = "Payload with snapshot config required with snapshot request"
                com.mixpanel.android.util.C8435f.m42384e(r2, r0, r9)
                r8.m42282b(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.viewcrawler.C8466j.HandlerC8473f.m42284a(org.json.JSONObject):void");
        }

        /* renamed from: c */
        private void m42278c(String str) {
            EditorConnection editorConnection = this.f27381b;
            if (editorConnection != null && editorConnection.m42367a() && this.f27381b.m42365b()) {
                JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(this.f27381b.m42363c()));
                try {
                    try {
                        try {
                            jsonWriter.beginObject();
                            jsonWriter.name("type").value("track_message");
                            jsonWriter.name("payload");
                            jsonWriter.beginObject();
                            jsonWriter.name("event_name").value(str);
                            jsonWriter.endObject();
                            jsonWriter.endObject();
                            jsonWriter.flush();
                            jsonWriter.close();
                        } catch (IOException e) {
                            C8435f.m42384e(C8466j.f27339C, "Can't write track_message to server", e);
                            jsonWriter.close();
                        }
                    } catch (Throwable th) {
                        try {
                            jsonWriter.close();
                        } catch (IOException e2) {
                            C8435f.m42384e(C8466j.f27339C, "Can't close writer.", e2);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    C8435f.m42384e(C8466j.f27339C, "Can't close writer.", e3);
                }
            }
        }

        /* renamed from: a */
        private void m42289a(AbstractC8480l.C8488e eVar) {
            EditorConnection editorConnection = this.f27381b;
            if (editorConnection != null && editorConnection.m42367a() && this.f27381b.m42365b()) {
                JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(this.f27381b.m42363c()));
                try {
                    try {
                        try {
                            jsonWriter.beginObject();
                            jsonWriter.name("type").value("layout_error");
                            jsonWriter.name("exception_type").value(eVar.m42246a());
                            jsonWriter.name("cid").value(eVar.m42245b());
                            jsonWriter.endObject();
                            jsonWriter.close();
                        } catch (IOException e) {
                            C8435f.m42384e(C8466j.f27339C, "Can't write track_message to server", e);
                            jsonWriter.close();
                        }
                    } catch (Throwable th) {
                        try {
                            jsonWriter.close();
                        } catch (IOException e2) {
                            C8435f.m42384e(C8466j.f27339C, "Can't close writer.", e2);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    C8435f.m42384e(C8466j.f27339C, "Can't close writer.", e3);
                }
            }
        }

        /* renamed from: b */
        private void m42280b(JSONObject jSONObject) {
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("payload").getJSONArray("actions");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String a = C8432d.m42396a(jSONObject2, "target_activity");
                    this.f27387h.put(jSONObject2.getString("name"), new C8436g<>(a, jSONObject2));
                }
                m42271f();
            } catch (JSONException e) {
                C8435f.m42384e(C8466j.f27339C, "Bad change request received", e);
            }
        }

        /* renamed from: c */
        private void m42276c(JSONObject jSONObject) {
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("payload").getJSONArray("actions");
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.f27387h.remove(jSONArray.getString(i));
                }
            } catch (JSONException e) {
                C8435f.m42384e(C8466j.f27339C, "Bad clear request received", e);
            }
            m42271f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        private void m42274d(JSONObject jSONObject) {
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("payload").getJSONArray("tweaks");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    C8436g<String, Object> c = this.f27385f.m42368c(jSONArray.getJSONObject(i));
                    this.f27388i.put(c.first, c);
                }
            } catch (EditProtocol.BadInstructionsException e) {
                C8435f.m42384e(C8466j.f27339C, "Bad tweaks received", e);
            } catch (JSONException e2) {
                C8435f.m42384e(C8466j.f27339C, "Bad tweaks received", e2);
            }
            m42271f();
        }

        /* renamed from: b */
        private void m42281b(JSONArray jSONArray) {
            m42285a(jSONArray);
            m42287a(jSONArray.toString(), true);
            m42271f();
        }

        /* renamed from: c */
        private void m42277c(JSONArray jSONArray) {
            SharedPreferences.Editor edit = m42270g().edit();
            edit.putString(C8466j.f27342m, jSONArray.toString());
            edit.apply();
            m42288a(jSONArray.toString());
            m42271f();
        }

        /* renamed from: e */
        private void m42272e(JSONObject jSONObject) {
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("payload").getJSONArray("events");
                int length = jSONArray.length();
                this.f27390k.clear();
                if (!this.f27394o.isEmpty() && this.f27395p.isEmpty()) {
                    this.f27395p.addAll(this.f27394o);
                    for (C8436g<String, JSONObject> gVar : this.f27394o) {
                        try {
                            this.f27390k.put(((JSONObject) gVar.second).get("path").toString(), gVar);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    this.f27394o.clear();
                }
                for (int i = 0; i < length; i++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        this.f27390k.put(jSONObject2.get("path").toString(), new C8436g<>(C8432d.m42396a(jSONObject2, "target_activity"), jSONObject2));
                    } catch (JSONException e2) {
                        C8435f.m42384e(C8466j.f27339C, "Bad event binding received from editor in " + jSONArray.toString(), e2);
                    }
                }
                m42271f();
            } catch (JSONException e3) {
                C8435f.m42384e(C8466j.f27339C, "Bad event bindings received", e3);
            }
        }

        /* renamed from: e */
        private void m42273e() {
            this.f27387h.clear();
            this.f27390k.clear();
            this.f27388i.clear();
            this.f27394o.addAll(this.f27395p);
            this.f27395p.clear();
            this.f27382c = null;
            C8435f.m42394a(C8466j.f27339C, "Editor closed- freeing snapshot");
            m42271f();
            for (String str : this.f27389j) {
                this.f27386g.m42418c(str);
            }
        }

        /* renamed from: f */
        private void m42271f() {
            List list;
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (C8471d dVar : this.f27391l) {
                try {
                    arrayList.add(new C8436g(dVar.f27374b, this.f27385f.m42372a(dVar.f27375c).f27265a));
                    if (!this.f27396q.contains(dVar.f27376d)) {
                        hashSet.add(dVar.f27376d);
                    }
                } catch (EditProtocol.BadInstructionsException e) {
                    C8435f.m42384e(C8466j.f27339C, "Bad persistent change request cannot be applied.", e);
                } catch (EditProtocol.CantGetEditAssetsException e2) {
                    C8435f.m42393a(C8466j.f27339C, "Can't load assets for an edit, won't apply the change now", e2);
                } catch (EditProtocol.InapplicableInstructionsException e3) {
                    C8435f.m42389c(C8466j.f27339C, e3.getMessage());
                }
            }
            for (C8472e eVar : this.f27392m) {
                try {
                    C8436g<String, Object> c = this.f27385f.m42368c(eVar.f27378b);
                    if (!this.f27396q.contains(eVar.f27379c)) {
                        hashSet.add(eVar.f27379c);
                        hashSet2.add(c.first);
                    } else if (C8466j.this.f27361f.m42458b((String) c.first, c.second)) {
                        hashSet2.add(c.first);
                    }
                    if (!C8466j.this.f27361f.m42477a().containsKey(c.first)) {
                        C8466j.this.f27361f.m42465a((String) c.first, C8409y.C8423b.m42441a(eVar.f27378b));
                    } else {
                        C8466j.this.f27361f.m42464a((String) c.first, c.second);
                    }
                } catch (EditProtocol.BadInstructionsException e4) {
                    C8435f.m42384e(C8466j.f27339C, "Bad editor tweak cannot be applied.", e4);
                }
            }
            if (this.f27392m.size() == 0) {
                for (Map.Entry<String, C8409y.C8423b> entry : C8466j.this.f27361f.m42459b().entrySet()) {
                    C8409y.C8423b value = entry.getValue();
                    String key = entry.getKey();
                    if (C8466j.this.f27361f.m42458b(key, value.m42434g())) {
                        C8466j.this.f27361f.m42464a(key, value.m42434g());
                        hashSet2.add(key);
                    }
                }
            }
            for (C8436g<String, JSONObject> gVar : this.f27387h.values()) {
                try {
                    EditProtocol.C8442a a = this.f27385f.m42372a((JSONObject) gVar.second);
                    arrayList.add(new C8436g(gVar.first, a.f27265a));
                    this.f27389j.addAll(a.f27266b);
                } catch (EditProtocol.InapplicableInstructionsException e5) {
                    C8435f.m42389c(C8466j.f27339C, e5.getMessage());
                } catch (EditProtocol.BadInstructionsException e6) {
                    C8435f.m42384e(C8466j.f27339C, "Bad editor change request cannot be applied.", e6);
                } catch (EditProtocol.CantGetEditAssetsException e7) {
                    C8435f.m42393a(C8466j.f27339C, "Can't load assets for an edit, won't apply the change now", e7);
                }
            }
            for (C8436g<String, Object> gVar2 : this.f27388i.values()) {
                if (C8466j.this.f27361f.m42458b((String) gVar2.first, gVar2.second)) {
                    hashSet2.add(gVar2.first);
                }
                C8466j.this.f27361f.m42464a((String) gVar2.first, gVar2.second);
            }
            if (this.f27390k.size() == 0 && this.f27395p.size() == 0) {
                for (C8436g<String, JSONObject> gVar3 : this.f27394o) {
                    try {
                        arrayList.add(new C8436g(gVar3.first, this.f27385f.m42371a((JSONObject) gVar3.second, C8466j.this.f27359d)));
                    } catch (EditProtocol.InapplicableInstructionsException e8) {
                        C8435f.m42389c(C8466j.f27339C, e8.getMessage());
                    } catch (EditProtocol.BadInstructionsException e9) {
                        C8435f.m42384e(C8466j.f27339C, "Bad persistent event binding cannot be applied.", e9);
                    }
                }
            }
            for (C8436g<String, JSONObject> gVar4 : this.f27390k.values()) {
                try {
                    arrayList.add(new C8436g(gVar4.first, this.f27385f.m42371a((JSONObject) gVar4.second, C8466j.this.f27359d)));
                } catch (EditProtocol.InapplicableInstructionsException e10) {
                    C8435f.m42389c(C8466j.f27339C, e10.getMessage());
                } catch (EditProtocol.BadInstructionsException e11) {
                    C8435f.m42384e(C8466j.f27339C, "Bad editor event binding cannot be applied.", e11);
                }
            }
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C8436g gVar5 = (C8436g) arrayList.get(i);
                if (hashMap.containsKey(gVar5.first)) {
                    list = (List) hashMap.get(gVar5.first);
                } else {
                    list = new ArrayList();
                    hashMap.put(gVar5.first, list);
                }
                list.add(gVar5.second);
            }
            C8466j.this.f27360e.m42343a((Map<String, List<AbstractC8480l>>) hashMap);
            for (C8436g<Integer, Integer> gVar6 : this.f27393n) {
                if (!this.f27396q.contains(gVar6)) {
                    hashSet.add(gVar6);
                }
            }
            this.f27396q.addAll(hashSet);
            m42286a(hashSet);
            this.f27393n.clear();
            if (hashSet2.size() > 0) {
                for (AbstractC8393n nVar : C8466j.this.f27365j) {
                    nVar.m42558a(hashSet2);
                }
            }
        }

        /* renamed from: a */
        private void m42286a(Set<C8436g<Integer, Integer>> set) {
            if (set != null && set.size() > 0) {
                final JSONObject jSONObject = new JSONObject();
                try {
                    for (C8436g<Integer, Integer> gVar : set) {
                        int intValue = ((Integer) gVar.first).intValue();
                        int intValue2 = ((Integer) gVar.second).intValue();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("$experiment_id", intValue);
                        jSONObject2.put("$variant_id", intValue2);
                        jSONObject.put(Integer.toString(intValue), intValue2);
                        C8466j.this.f27358c.m42687g().mo42639a("$experiments", jSONObject);
                        C8466j.this.f27358c.m42739a(new AbstractC8405u() { // from class: com.mixpanel.android.viewcrawler.j.f.1
                            @Override // com.mixpanel.android.mpmetrics.AbstractC8405u
                            /* renamed from: a */
                            public JSONObject mo42269a(JSONObject jSONObject3) {
                                try {
                                    jSONObject3.put("$experiments", jSONObject);
                                } catch (JSONException e) {
                                    C8435f.m42382f(C8466j.f27339C, "Can't write $experiments super property", e);
                                }
                                return jSONObject3;
                            }
                        });
                        C8466j.this.f27358c.m42722a("$experiment_started", jSONObject2);
                    }
                } catch (JSONException e) {
                    C8435f.m42382f(C8466j.f27339C, "Could not build JSON for reporting experiment start", e);
                }
            }
        }

        /* renamed from: g */
        private SharedPreferences m42270g() {
            return C8466j.this.f27357b.getSharedPreferences("mixpanel.viewcrawler.changes" + this.f27383d, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.j$a */
    /* loaded from: classes3.dex */
    public class C8468a implements EditorConnection.AbstractC8444a {
        private C8468a() {
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: a */
        public void mo42302a(JSONObject jSONObject) {
            Message obtainMessage = C8466j.this.f27363h.obtainMessage(2);
            obtainMessage.obj = jSONObject;
            C8466j.this.f27363h.sendMessage(obtainMessage);
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: b */
        public void mo42300b(JSONObject jSONObject) {
            Message obtainMessage = C8466j.this.f27363h.obtainMessage(3);
            obtainMessage.obj = jSONObject;
            C8466j.this.f27363h.sendMessage(obtainMessage);
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: c */
        public void mo42299c(JSONObject jSONObject) {
            Message obtainMessage = C8466j.this.f27363h.obtainMessage(10);
            obtainMessage.obj = jSONObject;
            C8466j.this.f27363h.sendMessage(obtainMessage);
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: e */
        public void mo42297e(JSONObject jSONObject) {
            Message obtainMessage = C8466j.this.f27363h.obtainMessage(11);
            obtainMessage.obj = jSONObject;
            C8466j.this.f27363h.sendMessage(obtainMessage);
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: d */
        public void mo42298d(JSONObject jSONObject) {
            Message obtainMessage = C8466j.this.f27363h.obtainMessage(6);
            obtainMessage.obj = jSONObject;
            C8466j.this.f27363h.sendMessage(obtainMessage);
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: a */
        public void mo42303a() {
            C8466j.this.f27363h.sendMessage(C8466j.this.f27363h.obtainMessage(4));
        }

        @Override // com.mixpanel.android.viewcrawler.EditorConnection.AbstractC8444a
        /* renamed from: b */
        public void mo42301b() {
            C8466j.this.f27363h.sendMessage(C8466j.this.f27363h.obtainMessage(8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.j$d */
    /* loaded from: classes3.dex */
    public static class C8471d {

        /* renamed from: a */
        public final String f27373a;

        /* renamed from: b */
        public final String f27374b;

        /* renamed from: c */
        public final JSONObject f27375c;

        /* renamed from: d */
        public final C8436g<Integer, Integer> f27376d;

        public C8471d(String str, String str2, JSONObject jSONObject, C8436g<Integer, Integer> gVar) {
            this.f27373a = str;
            this.f27374b = str2;
            this.f27375c = jSONObject;
            this.f27376d = gVar;
        }

        public int hashCode() {
            return this.f27373a.hashCode();
        }

        public boolean equals(Object obj) {
            return (obj instanceof C8471d) && obj.hashCode() == hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.j$e */
    /* loaded from: classes3.dex */
    public static class C8472e {

        /* renamed from: a */
        public final String f27377a;

        /* renamed from: b */
        public final JSONObject f27378b;

        /* renamed from: c */
        public final C8436g<Integer, Integer> f27379c;

        public C8472e(String str, JSONObject jSONObject, C8436g<Integer, Integer> gVar) {
            this.f27377a = str;
            this.f27378b = jSONObject;
            this.f27379c = gVar;
        }

        public int hashCode() {
            return this.f27377a.hashCode();
        }

        public boolean equals(Object obj) {
            return (obj instanceof C8472e) && obj.hashCode() == hashCode();
        }
    }
}
