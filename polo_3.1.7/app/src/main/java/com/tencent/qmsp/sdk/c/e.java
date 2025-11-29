package com.tencent.qmsp.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.tencent.qmsp.sdk.a.d;
import com.tencent.qmsp.sdk.a.f;
import com.tencent.qmsp.sdk.f.g;
import com.tencent.qmsp.sdk.f.k;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f6480f = {51, 117, -95};

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f6481g = {38, 114, -96};

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f6482h = {20, 125, -96, 80, 13, 57, 57, -7, 36, 100};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f6483i = {20, 125, -96, 80, 13, 57, 91, -20, 49};
    public static final byte[] j = {52, 100};
    public static final byte[] k = {20, 125, -96, 80, 96, 24, 117};
    public static final byte[][] l = {new byte[]{54, 100}, new byte[]{49, 99, -70}, new byte[]{54, 115}};
    public static e m;

    /* renamed from: c  reason: collision with root package name */
    public SharedPreferences f6486c;

    /* renamed from: d  reason: collision with root package name */
    public long f6487d;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<Integer, Integer> f6484a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public CopyOnWriteArrayList<c> f6485b = new CopyOnWriteArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public int f6488e = 0;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.a(false);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements com.tencent.qmsp.sdk.b.e {
        public b() {
        }

        @Override // com.tencent.qmsp.sdk.b.e
        public void a(int i2, JSONObject jSONObject) {
            if (i2 == 161 && jSONObject != null) {
                e.this.a(jSONObject);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(List<Pair<Integer, Integer>> list);
    }

    public e() {
        AtomicInteger atomCbTimeout;
        Context context;
        this.f6486c = null;
        atomCbTimeout = e.u.d.a.a.a.getAtomCbTimeout();
        this.f6487d = atomCbTimeout.get();
        context = e.u.d.a.a.a.getContext();
        this.f6486c = context.getSharedPreferences(a(f6483i), 0);
        b();
    }

    private int a(int i2, int i3) {
        return a(new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    private int a(Pair<Integer, Integer> pair) {
        AtomicInteger atomConnTimeOut;
        AtomicInteger atomConnTimeOut2;
        AtomicInteger atomConnTimeOut3;
        AtomicInteger atomReadTimeOut;
        AtomicInteger atomReadTimeOut2;
        AtomicInteger atomReadTimeOut3;
        AtomicInteger atomCbTimeout;
        AtomicInteger atomCbTimeout2;
        AtomicInteger atomCbTimeout3;
        AtomicInteger atomUpdateInterval;
        AtomicInteger atomUpdateInterval2;
        AtomicInteger atomUpdateInterval3;
        if (pair == null) {
            return -1;
        }
        switch (((Integer) pair.first).intValue()) {
            case 10000:
                atomConnTimeOut = e.u.d.a.a.a.getAtomConnTimeOut();
                if (atomConnTimeOut.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 5000) {
                    atomConnTimeOut2 = e.u.d.a.a.a.getAtomConnTimeOut();
                    atomConnTimeOut2.set(((Integer) pair.second).intValue());
                    String a2 = a(k);
                    StringBuilder sb = new StringBuilder();
                    sb.append("[CB-CYC] Socket Conn TimeOut: ");
                    atomConnTimeOut3 = e.u.d.a.a.a.getAtomConnTimeOut();
                    sb.append(atomConnTimeOut3.get());
                    g.a(a2, 1, sb.toString());
                }
                return 0;
            case 10001:
                atomReadTimeOut = e.u.d.a.a.a.getAtomReadTimeOut();
                if (atomReadTimeOut.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 5000) {
                    atomReadTimeOut2 = e.u.d.a.a.a.getAtomReadTimeOut();
                    atomReadTimeOut2.set(((Integer) pair.second).intValue());
                    String a3 = a(k);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("[CB-CYC] Socket Read TimeOut: ");
                    atomReadTimeOut3 = e.u.d.a.a.a.getAtomReadTimeOut();
                    sb2.append(atomReadTimeOut3.get());
                    g.a(a3, 1, sb2.toString());
                }
                return 0;
            case 10002:
                atomCbTimeout = e.u.d.a.a.a.getAtomCbTimeout();
                if (atomCbTimeout.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 3600000) {
                    atomCbTimeout2 = e.u.d.a.a.a.getAtomCbTimeout();
                    atomCbTimeout2.set(((Integer) pair.second).intValue());
                    String a4 = a(k);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("[CB-CYC] CB Ruery TimeOut : ");
                    atomCbTimeout3 = e.u.d.a.a.a.getAtomCbTimeout();
                    sb3.append(atomCbTimeout3.get());
                    g.a(a4, 1, sb3.toString());
                }
                return 0;
            case 10003:
                atomUpdateInterval = e.u.d.a.a.a.getAtomUpdateInterval();
                if (atomUpdateInterval.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 3600000) {
                    atomUpdateInterval2 = e.u.d.a.a.a.getAtomUpdateInterval();
                    atomUpdateInterval2.set(((Integer) pair.second).intValue());
                    String a5 = a(k);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("[CB-CYC] Plugin Ruery TimeOut : ");
                    atomUpdateInterval3 = e.u.d.a.a.a.getAtomUpdateInterval();
                    sb4.append(atomUpdateInterval3.get());
                    g.a(a5, 1, sb4.toString());
                }
                return 0;
            default:
                return -1;
        }
    }

    private Pair<Integer, Integer> a(String str, JSONObject jSONObject) {
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(str)), Integer.valueOf(jSONObject.getInt(str)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private String a(byte[] bArr) {
        return k.a(bArr);
    }

    private void a(int i2, int i3, int i4) {
        g.a(a(k), 1, String.format("[CB] report: funType=%d, result=%d,  NowTaskID=%d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
        com.tencent.qmsp.sdk.a.g gVar = new com.tencent.qmsp.sdk.a.g();
        try {
            gVar.a(i2).a(i3).a(i4);
            f.a(gVar.toString(), 1);
        } catch (Exception e2) {
            e2.printStackTrace();
            g.b(g.f6612a, 0, "onReport error!");
        }
    }

    private void a(long j2) {
        f.i().c().postDelayed(new a(), j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (r3.byteValue() != ((java.lang.Integer) r2.second).intValue()) goto L_0x005a;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r6) {
        /*
            r5 = this;
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: Exception -> 0x0067
            r1.<init>(r6)     // Catch: Exception -> 0x0067
            byte[] r6 = com.tencent.qmsp.sdk.c.e.f6480f     // Catch: Exception -> 0x0067
            java.lang.String r6 = r5.a(r6)     // Catch: Exception -> 0x0067
            int r6 = r1.getInt(r6)     // Catch: Exception -> 0x0067
            r2 = 1
            if (r6 == r2) goto L_0x0018
            return
        L_0x0018:
            byte[] r6 = com.tencent.qmsp.sdk.c.e.f6481g     // Catch: Exception -> 0x0067
            java.lang.String r6 = r5.a(r6)     // Catch: Exception -> 0x0067
            org.json.JSONObject r6 = r1.getJSONObject(r6)     // Catch: Exception -> 0x0067
            if (r6 == 0) goto L_0x0073
            java.util.Iterator r1 = r6.keys()     // Catch: Exception -> 0x0067
            if (r1 == 0) goto L_0x0073
        L_0x002a:
            boolean r2 = r1.hasNext()     // Catch: Exception -> 0x0067
            if (r2 == 0) goto L_0x0073
            java.lang.Object r2 = r1.next()     // Catch: Exception -> 0x0067
            java.lang.String r2 = (java.lang.String) r2     // Catch: Exception -> 0x0067
            android.util.Pair r2 = r5.a(r2, r6)     // Catch: Exception -> 0x0067
            if (r2 == 0) goto L_0x002a
            r5.a(r2)     // Catch: Exception -> 0x0067
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r3 = r5.f6484a     // Catch: Exception -> 0x0067
            java.lang.Object r4 = r2.first     // Catch: Exception -> 0x0067
            java.lang.Object r3 = r3.get(r4)     // Catch: Exception -> 0x0067
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: Exception -> 0x0067
            if (r3 != 0) goto L_0x004c
            goto L_0x005a
        L_0x004c:
            byte r3 = r3.byteValue()     // Catch: Exception -> 0x0067
            java.lang.Object r4 = r2.second     // Catch: Exception -> 0x0067
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: Exception -> 0x0067
            int r4 = r4.intValue()     // Catch: Exception -> 0x0067
            if (r3 == r4) goto L_0x005d
        L_0x005a:
            r0.add(r2)     // Catch: Exception -> 0x0067
        L_0x005d:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r3 = r5.f6484a     // Catch: Exception -> 0x0067
            java.lang.Object r4 = r2.first     // Catch: Exception -> 0x0067
            java.lang.Object r2 = r2.second     // Catch: Exception -> 0x0067
            r3.put(r4, r2)     // Catch: Exception -> 0x0067
            goto L_0x002a
        L_0x0067:
            r6 = move-exception
            int r1 = r5.f6488e
            r2 = 1002(0x3ea, float:1.404E-42)
            r3 = -1
            r5.a(r2, r3, r1)
            r6.printStackTrace()
        L_0x0073:
            r5.g()
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L_0x0092
            java.util.concurrent.CopyOnWriteArrayList<com.tencent.qmsp.sdk.c.e$c> r6 = r5.f6485b
            java.util.Iterator r6 = r6.iterator()
        L_0x0082:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0092
            java.lang.Object r1 = r6.next()
            com.tencent.qmsp.sdk.c.e$c r1 = (com.tencent.qmsp.sdk.c.e.c) r1
            r1.a(r0)
            goto L_0x0082
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.c.e.a(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("cb-->Result: ");
            sb.append(jSONObject);
            g.a("Task: ", 0, sb.toString());
            int i2 = -1;
            if (!jSONObject.isNull(a(l[0])) && !jSONObject.isNull(a(l[1])) && !jSONObject.isNull(a(l[2]))) {
                i2 = jSONObject.optInt(a(l[0]));
                this.f6488e = Integer.valueOf(jSONObject.optString(a(l[1]))).intValue();
                String optString = jSONObject.optString(a(l[2]));
                if (i2 == 0 && optString != null && !optString.equals("")) {
                    a(optString);
                }
            }
            a(1001, i2, this.f6488e);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(byte[] r4) {
        /*
            r3 = this;
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch: all -> 0x002c, IOException -> 0x002e
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x002c, IOException -> 0x002e
            r2.<init>(r4)     // Catch: all -> 0x002c, IOException -> 0x002e
            r1.<init>(r2)     // Catch: all -> 0x002c, IOException -> 0x002e
        L_0x000b:
            int r4 = r1.available()     // Catch: IOException -> 0x002a, all -> 0x003e
            if (r4 == 0) goto L_0x0035
            int r4 = r1.readInt()     // Catch: IOException -> 0x002a, all -> 0x003e
            int r0 = r1.readInt()     // Catch: IOException -> 0x002a, all -> 0x003e
            r3.a(r4, r0)     // Catch: IOException -> 0x002a, all -> 0x003e
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r2 = r3.f6484a     // Catch: IOException -> 0x002a, all -> 0x003e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: IOException -> 0x002a, all -> 0x003e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: IOException -> 0x002a, all -> 0x003e
            r2.put(r4, r0)     // Catch: IOException -> 0x002a, all -> 0x003e
            goto L_0x000b
        L_0x002a:
            r4 = move-exception
            goto L_0x0030
        L_0x002c:
            r4 = move-exception
            goto L_0x0040
        L_0x002e:
            r4 = move-exception
            r1 = r0
        L_0x0030:
            r4.printStackTrace()     // Catch: all -> 0x003e
            if (r1 == 0) goto L_0x003d
        L_0x0035:
            r1.close()     // Catch: IOException -> 0x0039
            goto L_0x003d
        L_0x0039:
            r4 = move-exception
            r4.printStackTrace()
        L_0x003d:
            return
        L_0x003e:
            r4 = move-exception
            r0 = r1
        L_0x0040:
            if (r0 == 0) goto L_0x004a
            r0.close()     // Catch: IOException -> 0x0046
            goto L_0x004a
        L_0x0046:
            r0 = move-exception
            r0.printStackTrace()
        L_0x004a:
            goto L_0x004c
        L_0x004b:
            throw r4
        L_0x004c:
            goto L_0x004b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.c.e.b(byte[]):void");
    }

    private JSONObject c() {
        try {
            SharedPreferences.Editor edit = this.f6486c.edit();
            edit.putLong(a(j), System.currentTimeMillis());
            edit.commit();
            JSONObject jSONObject = new JSONObject();
            JSONObject a2 = d.a(1);
            if (a2 == null) {
                g.d(a(k), 0, "make query head Fail!");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.tencent.qmsp.sdk.a.e.a(20), 1);
            jSONObject2.put(com.tencent.qmsp.sdk.a.e.a(21), 512);
            jSONObject.put(com.tencent.qmsp.sdk.a.e.a(15), a2);
            jSONObject.put(com.tencent.qmsp.sdk.a.e.a(16), jSONObject2);
            return jSONObject;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static e d() {
        if (m == null) {
            synchronized (e.class) {
                if (m == null) {
                    m = new e();
                }
            }
        }
        return m;
    }

    private String e() {
        return com.tencent.qmsp.sdk.a.b.a() + File.separator + a(f6482h);
    }

    private boolean f() {
        AtomicInteger atomCbTimeout;
        AtomicInteger atomCbTimeout2;
        try {
            atomCbTimeout = e.u.d.a.a.a.getAtomCbTimeout();
            this.f6487d = atomCbTimeout.get();
            long currentTimeMillis = System.currentTimeMillis() - this.f6486c.getLong(a(j), 0L);
            if (currentTimeMillis < 0) {
                currentTimeMillis = 0;
            }
            atomCbTimeout2 = e.u.d.a.a.a.getAtomCbTimeout();
            if (currentTimeMillis >= atomCbTimeout2.get()) {
                return true;
            }
            this.f6487d -= currentTimeMillis;
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    private void g() {
        byte[] h2 = h();
        if (h2 != null) {
            new l().a(e(), h2, null, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] h() {
        /*
            r7 = this;
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0059, IOException -> 0x005d
            r1.<init>()     // Catch: all -> 0x0059, IOException -> 0x005d
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: all -> 0x0053, IOException -> 0x0055
            r2.<init>(r1)     // Catch: all -> 0x0053, IOException -> 0x0055
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r3 = r7.f6484a     // Catch: IOException -> 0x0051, all -> 0x0079
            java.util.Set r3 = r3.entrySet()     // Catch: IOException -> 0x0051, all -> 0x0079
            java.util.Iterator r3 = r3.iterator()     // Catch: IOException -> 0x0051, all -> 0x0079
        L_0x0015:
            boolean r4 = r3.hasNext()     // Catch: IOException -> 0x0051, all -> 0x0079
            if (r4 == 0) goto L_0x003c
            java.lang.Object r4 = r3.next()     // Catch: IOException -> 0x0051, all -> 0x0079
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: IOException -> 0x0051, all -> 0x0079
            java.lang.Object r5 = r4.getKey()     // Catch: IOException -> 0x0051, all -> 0x0079
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: IOException -> 0x0051, all -> 0x0079
            int r5 = r5.intValue()     // Catch: IOException -> 0x0051, all -> 0x0079
            r2.writeInt(r5)     // Catch: IOException -> 0x0051, all -> 0x0079
            java.lang.Object r4 = r4.getValue()     // Catch: IOException -> 0x0051, all -> 0x0079
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: IOException -> 0x0051, all -> 0x0079
            int r4 = r4.intValue()     // Catch: IOException -> 0x0051, all -> 0x0079
            r2.writeInt(r4)     // Catch: IOException -> 0x0051, all -> 0x0079
            goto L_0x0015
        L_0x003c:
            byte[] r0 = r1.toByteArray()     // Catch: IOException -> 0x0051, all -> 0x0079
            r1.close()     // Catch: IOException -> 0x0044
            goto L_0x0048
        L_0x0044:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0048:
            r2.close()     // Catch: IOException -> 0x004c
            goto L_0x0050
        L_0x004c:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0050:
            return r0
        L_0x0051:
            r3 = move-exception
            goto L_0x0061
        L_0x0053:
            r2 = move-exception
            goto L_0x007d
        L_0x0055:
            r2 = move-exception
            r3 = r2
            r2 = r0
            goto L_0x0061
        L_0x0059:
            r1 = move-exception
            r2 = r1
            r1 = r0
            goto L_0x007d
        L_0x005d:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r2 = r1
        L_0x0061:
            r3.printStackTrace()     // Catch: all -> 0x0079
            if (r1 == 0) goto L_0x006e
            r1.close()     // Catch: IOException -> 0x006a
            goto L_0x006e
        L_0x006a:
            r1 = move-exception
            r1.printStackTrace()
        L_0x006e:
            if (r2 == 0) goto L_0x0078
            r2.close()     // Catch: IOException -> 0x0074
            goto L_0x0078
        L_0x0074:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0078:
            return r0
        L_0x0079:
            r0 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
        L_0x007d:
            if (r1 == 0) goto L_0x0087
            r1.close()     // Catch: IOException -> 0x0083
            goto L_0x0087
        L_0x0083:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0087:
            if (r0 == 0) goto L_0x0091
            r0.close()     // Catch: IOException -> 0x008d
            goto L_0x0091
        L_0x008d:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0091:
            goto L_0x0093
        L_0x0092:
            throw r2
        L_0x0093:
            goto L_0x0092
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.c.e.h():byte[]");
    }

    private void i() {
        String appID;
        try {
            a(1003, 0, this.f6488e);
            JSONObject c2 = c();
            String a2 = a(k);
            StringBuilder sb = new StringBuilder();
            sb.append("CB: ");
            sb.append(c2.toString());
            g.d(a2, 0, sb.toString());
            com.tencent.qmsp.sdk.b.g b2 = com.tencent.qmsp.sdk.b.g.b();
            appID = e.u.d.a.a.a.getAppID();
            b2.a(1, appID, 1, c2, new b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public int a(int i2) {
        Integer num = this.f6484a.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public void a() {
        if (m != null) {
            m = null;
        }
    }

    public void a(c cVar) {
        this.f6485b.add(cVar);
    }

    public void a(boolean z) {
        boolean taskStatus;
        String str;
        StringBuilder sb;
        taskStatus = e.u.d.a.a.a.getTaskStatus();
        if (!taskStatus) {
            g.a(a(k), 1, "cb Task Finish！");
            return;
        }
        try {
            g.a(a(k), 1, "Start to query cb!");
            if (!z) {
                if (!f()) {
                    g.a(a(k), 1, "time has not arrived!");
                } else {
                    i();
                }
            }
            str = a(k);
            sb = new StringBuilder();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                str = a(k);
                sb = new StringBuilder();
            } catch (Throwable th2) {
                String a2 = a(k);
                g.a(a2, 0, "next time: " + this.f6487d);
                a(this.f6487d);
                throw th2;
            }
        }
        sb.append("next time: ");
        sb.append(this.f6487d);
        g.a(str, 0, sb.toString());
        a(this.f6487d);
    }

    public void b() {
        byte[] a2 = new l().a(e(), null, 1);
        if (a2 != null) {
            b(a2);
        }
    }
}
