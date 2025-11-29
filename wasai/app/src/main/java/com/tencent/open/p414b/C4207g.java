package com.tencent.open.p414b;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.p416ut.device.AidConstants;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4235f;
import com.tencent.open.utils.C4239i;
import com.tencent.open.utils.C4244k;
import com.tencent.open.utils.HttpUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.Serializable;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.entity.ByteArrayEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b.g */
/* loaded from: classes.dex */
public class C4207g {

    /* renamed from: a */
    protected static C4207g f18920a;

    /* renamed from: e */
    protected HandlerThread f18924e;

    /* renamed from: f */
    protected Handler f18925f;

    /* renamed from: b */
    protected Random f18921b = new Random();

    /* renamed from: d */
    protected List<Serializable> f18923d = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    protected List<Serializable> f18922c = Collections.synchronizedList(new ArrayList());

    /* renamed from: g */
    protected Executor f18926g = C4239i.m5470b();

    /* renamed from: h */
    protected Executor f18927h = C4239i.m5470b();

    /* renamed from: a */
    public static synchronized C4207g m5551a() {
        C4207g gVar;
        synchronized (C4207g.class) {
            if (f18920a == null) {
                f18920a = new C4207g();
            }
            gVar = f18920a;
        }
        return gVar;
    }

    private C4207g() {
        this.f18924e = null;
        if (this.f18924e == null) {
            this.f18924e = new HandlerThread("opensdk.report.handlerthread", 10);
            this.f18924e.start();
        }
        if (this.f18924e.isAlive() && this.f18924e.getLooper() != null) {
            this.f18925f = new Handler(this.f18924e.getLooper()) { // from class: com.tencent.open.b.g.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    switch (message.what) {
                        case AidConstants.EVENT_REQUEST_STARTED /* 1000 */:
                            C4207g.this.m5543b();
                            break;
                        case 1001:
                            C4207g.this.m5540e();
                            break;
                    }
                    super.handleMessage(message);
                }
            };
        }
    }

    /* renamed from: a */
    public void m5549a(final Bundle bundle, String str, final boolean z) {
        if (bundle != null) {
            C4195f.m5597a("openSDK_LOG.ReportManager", "-->reportVia, bundle: " + bundle.toString());
            if (m5545a("report_via", str) || z) {
                this.f18926g.execute(new Runnable() { // from class: com.tencent.open.b.g.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("uin", Constants.DEFAULT_UIN);
                            bundle2.putString("imei", C4203c.m5566b(C4234e.m5503a()));
                            bundle2.putString("imsi", C4203c.m5565c(C4234e.m5503a()));
                            bundle2.putString("android_id", C4203c.m5564d(C4234e.m5503a()));
                            bundle2.putString("mac", C4203c.m5569a());
                            bundle2.putString("platform", "1");
                            bundle2.putString("os_ver", Build.VERSION.RELEASE);
                            bundle2.putString("position", C4244k.m5450c(C4234e.m5503a()));
                            bundle2.putString("network", C4201a.m5574a(C4234e.m5503a()));
                            bundle2.putString("language", C4203c.m5567b());
                            bundle2.putString("resolution", C4203c.m5568a(C4234e.m5503a()));
                            bundle2.putString("apn", C4201a.m5573b(C4234e.m5503a()));
                            bundle2.putString("model_name", Build.MODEL);
                            bundle2.putString("timezone", TimeZone.getDefault().getID());
                            bundle2.putString("sdk_ver", Constants.SDK_VERSION);
                            bundle2.putString("qz_ver", C4244k.m5446d(C4234e.m5503a(), Constants.PACKAGE_QZONE));
                            bundle2.putString("qq_ver", C4244k.m5449c(C4234e.m5503a(), "com.tencent.mobileqq"));
                            bundle2.putString("qua", C4244k.m5443e(C4234e.m5503a(), C4234e.m5501b()));
                            bundle2.putString("packagename", C4234e.m5501b());
                            bundle2.putString("app_ver", C4244k.m5446d(C4234e.m5503a(), C4234e.m5501b()));
                            if (bundle != null) {
                                bundle2.putAll(bundle);
                            }
                            C4207g.this.f18923d.add(new C4202b(bundle2));
                            int size = C4207g.this.f18923d.size();
                            int a = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Agent_ReportTimeInterval");
                            if (a == 0) {
                                a = 10000;
                            }
                            if (!C4207g.this.m5548a("report_via", size) && !z) {
                                if (!C4207g.this.f18925f.hasMessages(1001)) {
                                    Message obtain = Message.obtain();
                                    obtain.what = 1001;
                                    C4207g.this.f18925f.sendMessageDelayed(obtain, a);
                                    return;
                                }
                                return;
                            }
                            C4207g.this.m5540e();
                            C4207g.this.f18925f.removeMessages(1001);
                        } catch (Exception e) {
                            C4195f.m5593b("openSDK_LOG.ReportManager", "--> reporVia, exception in sub thread.", e);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public void m5547a(String str, long j, long j2, long j3, int i) {
        m5546a(str, j, j2, j3, i, "", false);
    }

    /* renamed from: a */
    public void m5546a(final String str, final long j, final long j2, final long j3, final int i, final String str2, final boolean z) {
        C4195f.m5597a("openSDK_LOG.ReportManager", "-->reportCgi, command: " + str + " | startTime: " + j + " | reqSize:" + j2 + " | rspSize: " + j3 + " | responseCode: " + i + " | detail: " + str2);
        if (m5545a("report_cgi", "" + i) || z) {
            this.f18927h.execute(new Runnable() { // from class: com.tencent.open.b.g.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
                        Bundle bundle = new Bundle();
                        String a = C4201a.m5574a(C4234e.m5503a());
                        bundle.putString("apn", a);
                        bundle.putString("appid", "1000067");
                        bundle.putString("commandid", str);
                        bundle.putString("detail", str2);
                        StringBuilder sb = new StringBuilder();
                        sb.append("network=");
                        sb.append(a);
                        sb.append('&');
                        sb.append("sdcard=");
                        sb.append(Environment.getExternalStorageState().equals("mounted") ? 1 : 0);
                        sb.append('&');
                        sb.append("wifi=");
                        sb.append(C4201a.m5570e(C4234e.m5503a()));
                        bundle.putString("deviceInfo", sb.toString());
                        int a2 = 100 / C4207g.this.m5550a(i);
                        if (a2 <= 0) {
                            a2 = 1;
                        } else if (a2 > 100) {
                            a2 = 100;
                        }
                        bundle.putString("frequency", a2 + "");
                        bundle.putString("reqSize", j2 + "");
                        bundle.putString("resultCode", i + "");
                        bundle.putString("rspSize", j3 + "");
                        bundle.putString("timeCost", elapsedRealtime + "");
                        bundle.putString("uin", Constants.DEFAULT_UIN);
                        C4207g.this.f18922c.add(new C4202b(bundle));
                        int size = C4207g.this.f18922c.size();
                        int a3 = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Agent_ReportTimeInterval");
                        if (a3 == 0) {
                            a3 = 10000;
                        }
                        if (!C4207g.this.m5548a("report_cgi", size) && !z) {
                            if (!C4207g.this.f18925f.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                                Message obtain = Message.obtain();
                                obtain.what = AidConstants.EVENT_REQUEST_STARTED;
                                C4207g.this.f18925f.sendMessageDelayed(obtain, a3);
                            }
                        }
                        C4207g.this.m5543b();
                        C4207g.this.f18925f.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
                    } catch (Exception e) {
                        C4195f.m5593b("openSDK_LOG.ReportManager", "--> reportCGI, exception in sub thread.", e);
                    }
                }
            });
        }
    }

    /* renamed from: b */
    protected void m5543b() {
        this.f18927h.execute(new Runnable() { // from class: com.tencent.open.b.g.4
            /*  JADX ERROR: IF instruction can be used only in fallback mode
                jadx.core.utils.exceptions.CodegenException: IF instruction can be used only in fallback mode
                	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:644)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:513)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:271)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:241)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:90)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:174)
                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:167)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:122)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:301)
                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:267)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:260)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:369)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.util.ArrayList.forEach(ArrayList.java:1257)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r10 = this;
                    com.tencent.open.b.g r0 = com.tencent.open.p414b.C4207g.this     // Catch: Exception -> 0x00c8
                    android.os.Bundle r0 = r0.m5542c()     // Catch: Exception -> 0x00c8
                    if (r0 != 0) goto L_0x0009
                    return
                L_0x0009:
                    android.content.Context r1 = com.tencent.open.utils.C4234e.m5503a()     // Catch: Exception -> 0x00c8
                    r2 = 0
                    com.tencent.open.utils.f r1 = com.tencent.open.utils.C4235f.m5498a(r1, r2)     // Catch: Exception -> 0x00c8
                    java.lang.String r3 = "Common_HttpRetryCount"
                    int r1 = r1.m5494a(r3)     // Catch: Exception -> 0x00c8
                    if (r1 != 0) goto L_0x001b
                    r1 = 3
                L_0x001b:
                    java.lang.String r3 = "openSDK_LOG.ReportManager"
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x00c8
                    r4.<init>()     // Catch: Exception -> 0x00c8
                    java.lang.String r5 = "-->doReportCgi, retryCount: "
                    r4.append(r5)     // Catch: Exception -> 0x00c8
                    r4.append(r1)     // Catch: Exception -> 0x00c8
                    java.lang.String r4 = r4.toString()     // Catch: Exception -> 0x00c8
                    com.tencent.open.p413a.C4195f.m5594b(r3, r4)     // Catch: Exception -> 0x00c8
                    r3 = 0
                    r4 = 0
                L_0x0033:
                    r5 = 1
                    int r4 = r4 + r5
                    android.content.Context r6 = com.tencent.open.utils.C4234e.m5503a()     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r7 = "https://wspeed.qq.com/w.cgi"
                    org.apache.http.client.HttpClient r6 = com.tencent.open.utils.HttpUtils.getHttpClient(r6, r2, r7)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    org.apache.http.client.methods.HttpPost r7 = new org.apache.http.client.methods.HttpPost     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r8 = "https://wspeed.qq.com/w.cgi"
                    r7.<init>(r8)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r8 = "Accept-Encoding"
                    java.lang.String r9 = "gzip"
                    r7.addHeader(r8, r9)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r8 = "Content-Type"
                    java.lang.String r9 = "application/x-www-form-urlencoded"
                    r7.setHeader(r8, r9)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r8 = com.tencent.open.utils.HttpUtils.encodeUrl(r0)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    byte[] r8 = com.tencent.open.utils.C4244k.m5435i(r8)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    org.apache.http.entity.ByteArrayEntity r9 = new org.apache.http.entity.ByteArrayEntity     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    r9.<init>(r8)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    r7.setEntity(r9)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    org.apache.http.HttpResponse r6 = r6.execute(r7)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    org.apache.http.StatusLine r6 = r6.getStatusLine()     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    int r6 = r6.getStatusCode()     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r7 = "openSDK_LOG.ReportManager"
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    r8.<init>()     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r9 = "-->doReportCgi, statusCode: "
                    r8.append(r9)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    r8.append(r6)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r8 = r8.toString()     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    com.tencent.open.p413a.C4195f.m5594b(r7, r8)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    r7 = 200(0xc8, float:2.8E-43)
                    if (r6 != r7) goto L_0x00b1
                    com.tencent.open.b.f r6 = com.tencent.open.p414b.C4206f.m5555a()     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    java.lang.String r7 = "report_cgi"
                    r6.m5552b(r7)     // Catch: Exception -> 0x0095, SocketTimeoutException -> 0x009e, ConnectTimeoutException -> 0x00a7
                    r3 = 1
                    goto L_0x00b1
                L_0x0095:
                    r0 = move-exception
                    java.lang.String r1 = "openSDK_LOG.ReportManager"
                    java.lang.String r2 = "-->doReportCgi, doupload exception"
                    com.tencent.open.p413a.C4195f.m5593b(r1, r2, r0)     // Catch: Exception -> 0x00c8
                    goto L_0x00b1
                L_0x009e:
                    r5 = move-exception
                    java.lang.String r6 = "openSDK_LOG.ReportManager"
                    java.lang.String r7 = "-->doReportCgi, doupload exception"
                    com.tencent.open.p413a.C4195f.m5593b(r6, r7, r5)     // Catch: Exception -> 0x00c8
                    goto L_0x00af
                L_0x00a7:
                    r5 = move-exception
                    java.lang.String r6 = "openSDK_LOG.ReportManager"
                    java.lang.String r7 = "-->doReportCgi, doupload exception"
                    com.tencent.open.p413a.C4195f.m5593b(r6, r7, r5)     // Catch: Exception -> 0x00c8
                L_0x00af:
                    if (r4 < r1) goto L_0x0033
                L_0x00b1:
                    if (r3 != 0) goto L_0x00c0
                    com.tencent.open.b.f r0 = com.tencent.open.p414b.C4206f.m5555a()     // Catch: Exception -> 0x00c8
                    java.lang.String r1 = "report_cgi"
                    com.tencent.open.b.g r2 = com.tencent.open.p414b.C4207g.this     // Catch: Exception -> 0x00c8
                    java.util.List<java.io.Serializable> r2 = r2.f18922c     // Catch: Exception -> 0x00c8
                    r0.m5553a(r1, r2)     // Catch: Exception -> 0x00c8
                L_0x00c0:
                    com.tencent.open.b.g r0 = com.tencent.open.p414b.C4207g.this     // Catch: Exception -> 0x00c8
                    java.util.List<java.io.Serializable> r0 = r0.f18922c     // Catch: Exception -> 0x00c8
                    r0.clear()     // Catch: Exception -> 0x00c8
                    goto L_0x00d0
                L_0x00c8:
                    r0 = move-exception
                    java.lang.String r1 = "openSDK_LOG.ReportManager"
                    java.lang.String r2 = "-->doReportCgi, doupload exception out."
                    com.tencent.open.p413a.C4195f.m5593b(r1, r2, r0)
                L_0x00d0:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.p414b.C4207g.RunnableC42114.run():void");
            }
        });
    }

    /* renamed from: a */
    protected boolean m5545a(String str, String str2) {
        int a;
        C4195f.m5594b("openSDK_LOG.ReportManager", "-->availableFrequency, report: " + str + " | ext: " + str2);
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.equals("report_cgi")) {
            try {
                a = m5550a(Integer.parseInt(str2));
                if (this.f18921b.nextInt(100) < a) {
                    z = true;
                }
            } catch (Exception unused) {
                return false;
            }
        } else if (str.equals("report_via")) {
            a = C4205e.m5556a(str2);
            if (this.f18921b.nextInt(100) < a) {
                z = true;
            }
        } else {
            a = 100;
        }
        C4195f.m5594b("openSDK_LOG.ReportManager", "-->availableFrequency, result: " + z + " | frequency: " + a);
        return z;
    }

    /* renamed from: a */
    protected boolean m5548a(String str, int i) {
        int i2;
        if (str.equals("report_cgi")) {
            i2 = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Common_CGIReportMaxcount");
            if (i2 == 0) {
                i2 = 5;
            }
        } else if (str.equals("report_via")) {
            i2 = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Agent_ReportBatchCount");
            if (i2 == 0) {
                i2 = 5;
            }
        } else {
            i2 = 0;
        }
        C4195f.m5594b("openSDK_LOG.ReportManager", "-->availableCount, report: " + str + " | dataSize: " + i + " | maxcount: " + i2);
        return i >= i2;
    }

    /* renamed from: a */
    protected int m5550a(int i) {
        if (i == 0) {
            int a = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Common_CGIReportFrequencySuccess");
            if (a == 0) {
                return 10;
            }
            return a;
        }
        int a2 = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Common_CGIReportFrequencyFailed");
        if (a2 == 0) {
            return 100;
        }
        return a2;
    }

    /* renamed from: c */
    protected Bundle m5542c() {
        if (this.f18922c.size() == 0) {
            return null;
        }
        C4202b bVar = (C4202b) this.f18922c.get(0);
        if (bVar == null) {
            C4195f.m5594b("openSDK_LOG.ReportManager", "-->prepareCgiData, the 0th cgireportitem is null.");
            return null;
        }
        String str = bVar.f18911a.get("appid");
        List<Serializable> a = C4206f.m5555a().m5554a("report_cgi");
        if (a != null) {
            this.f18922c.addAll(a);
        }
        C4195f.m5594b("openSDK_LOG.ReportManager", "-->prepareCgiData, mCgiList size: " + this.f18922c.size());
        if (this.f18922c.size() == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        try {
            bundle.putString("appid", str);
            bundle.putString("releaseversion", Constants.SDK_VERSION_REPORT);
            bundle.putString("device", Build.DEVICE);
            bundle.putString("qua", Constants.SDK_QUA);
            bundle.putString("key", "apn,frequency,commandid,resultcode,tmcost,reqsize,rspsize,detail,touin,deviceinfo");
            for (int i = 0; i < this.f18922c.size(); i++) {
                C4202b bVar2 = (C4202b) this.f18922c.get(i);
                bundle.putString(i + "_1", bVar2.f18911a.get("apn"));
                bundle.putString(i + "_2", bVar2.f18911a.get("frequency"));
                bundle.putString(i + "_3", bVar2.f18911a.get("commandid"));
                bundle.putString(i + "_4", bVar2.f18911a.get("resultCode"));
                bundle.putString(i + "_5", bVar2.f18911a.get("timeCost"));
                bundle.putString(i + "_6", bVar2.f18911a.get("reqSize"));
                bundle.putString(i + "_7", bVar2.f18911a.get("rspSize"));
                bundle.putString(i + "_8", bVar2.f18911a.get("detail"));
                bundle.putString(i + "_9", bVar2.f18911a.get("uin"));
                bundle.putString(i + "_10", C4203c.m5563e(C4234e.m5503a()) + ContainerUtils.FIELD_DELIMITER + bVar2.f18911a.get("deviceInfo"));
            }
            C4195f.m5597a("openSDK_LOG.ReportManager", "-->prepareCgiData, end. params: " + bundle.toString());
            return bundle;
        } catch (Exception e) {
            C4195f.m5593b("openSDK_LOG.ReportManager", "-->prepareCgiData, exception.", e);
            return null;
        }
    }

    /* renamed from: d */
    protected Bundle m5541d() {
        List<Serializable> a = C4206f.m5555a().m5554a("report_via");
        if (a != null) {
            this.f18923d.addAll(a);
        }
        C4195f.m5594b("openSDK_LOG.ReportManager", "-->prepareViaData, mViaList size: " + this.f18923d.size());
        if (this.f18923d.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Serializable> it2 = this.f18923d.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObject = new JSONObject();
            C4202b bVar = (C4202b) it2.next();
            for (String str : bVar.f18911a.keySet()) {
                try {
                    String str2 = bVar.f18911a.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put(str, str2);
                } catch (JSONException e) {
                    C4195f.m5593b("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e);
                }
            }
            jSONArray.put(jSONObject);
        }
        C4195f.m5597a("openSDK_LOG.ReportManager", "-->prepareViaData, JSONArray array: " + jSONArray.toString());
        Bundle bundle = new Bundle();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("data", jSONArray);
            bundle.putString("data", jSONObject2.toString());
            return bundle;
        } catch (JSONException e2) {
            C4195f.m5593b("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e2);
            return null;
        }
    }

    /* renamed from: e */
    protected void m5540e() {
        this.f18926g.execute(new Runnable() { // from class: com.tencent.open.b.g.5
            /* JADX WARN: Removed duplicated region for block: B:35:0x00d0 A[Catch: Exception -> 0x0105, TryCatch #6 {Exception -> 0x0105, blocks: (B:3:0x0002, B:6:0x000b, B:20:0x006e, B:25:0x008f, B:29:0x00a5, B:30:0x00ae, B:33:0x00c1, B:35:0x00d0, B:36:0x00da, B:37:0x00e7, B:9:0x0038, B:10:0x004a, B:13:0x0054, B:16:0x005e), top: B:46:0x0002, inners: #7, #8, #10, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00da A[Catch: Exception -> 0x0105, TryCatch #6 {Exception -> 0x0105, blocks: (B:3:0x0002, B:6:0x000b, B:20:0x006e, B:25:0x008f, B:29:0x00a5, B:30:0x00ae, B:33:0x00c1, B:35:0x00d0, B:36:0x00da, B:37:0x00e7, B:9:0x0038, B:10:0x004a, B:13:0x0054, B:16:0x005e), top: B:46:0x0002, inners: #7, #8, #10, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00b9 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 270
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.p414b.C4207g.RunnableC42125.run():void");
            }
        });
    }

    /* renamed from: a */
    public void m5544a(final String str, final String str2, final Bundle bundle, final boolean z) {
        C4239i.m5471a(new Runnable() { // from class: com.tencent.open.b.g.6
            /* JADX WARN: Removed duplicated region for block: B:34:0x00f0 A[Catch: Exception -> 0x0108, TryCatch #4 {Exception -> 0x0108, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:9:0x0013, B:11:0x003e, B:12:0x0042, B:14:0x0050, B:15:0x0064, B:17:0x0072, B:18:0x0086, B:29:0x00d5, B:30:0x00dd, B:31:0x00e5, B:34:0x00f0, B:35:0x00f8, B:36:0x0100), top: B:43:0x0000 }] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00f8 A[Catch: Exception -> 0x0108, TryCatch #4 {Exception -> 0x0108, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:9:0x0013, B:11:0x003e, B:12:0x0042, B:14:0x0050, B:15:0x0064, B:17:0x0072, B:18:0x0086, B:29:0x00d5, B:30:0x00dd, B:31:0x00e5, B:34:0x00f0, B:35:0x00f8, B:36:0x0100), top: B:43:0x0000 }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00ee A[EDGE_INSN: B:49:0x00ee->B:33:0x00ee ?: BREAK  , SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.p414b.C4207g.RunnableC42136.run():void");
            }
        });
    }
}
