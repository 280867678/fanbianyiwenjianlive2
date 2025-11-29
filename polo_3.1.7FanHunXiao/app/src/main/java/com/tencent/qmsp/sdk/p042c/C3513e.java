package com.tencent.qmsp.sdk.p042c;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.tencent.qmsp.sdk.p040a.C3480b;
import com.tencent.qmsp.sdk.p040a.C3482d;
import com.tencent.qmsp.sdk.p040a.C3483e;
import com.tencent.qmsp.sdk.p040a.C3484f;
import com.tencent.qmsp.sdk.p040a.C3487g;
import com.tencent.qmsp.sdk.p041b.AbstractC3497e;
import com.tencent.qmsp.sdk.p041b.C3499g;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.c.e */
/* loaded from: classes2.dex */
public class C3513e {

    /* renamed from: f */
    public static final byte[] f10472f = {51, 117, -95};

    /* renamed from: g */
    public static final byte[] f10473g = {38, 114, -96};

    /* renamed from: h */
    public static final byte[] f10474h = {20, 125, -96, 80, 13, 57, 57, -7, 36, 100};

    /* renamed from: i */
    public static final byte[] f10475i = {20, 125, -96, 80, 13, 57, 91, -20, 49};

    /* renamed from: j */
    public static final byte[] f10476j = {52, 100};

    /* renamed from: k */
    public static final byte[] f10477k = {20, 125, -96, 80, 96, 24, 117};

    /* renamed from: l */
    public static final byte[][] f10478l = {new byte[]{54, 100}, new byte[]{49, 99, -70}, new byte[]{54, 115}};

    /* renamed from: m */
    public static C3513e f10479m;

    /* renamed from: c */
    public SharedPreferences f10482c;

    /* renamed from: d */
    public long f10483d;

    /* renamed from: a */
    public ConcurrentHashMap<Integer, Integer> f10480a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public CopyOnWriteArrayList<AbstractC3516c> f10481b = new CopyOnWriteArrayList<>();

    /* renamed from: e */
    public int f10484e = 0;

    /* renamed from: com.tencent.qmsp.sdk.c.e$a */
    /* loaded from: classes2.dex */
    public class RunnableC3514a implements Runnable {
        public RunnableC3514a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3513e.this.m12310a(false);
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.e$b */
    /* loaded from: classes2.dex */
    public class C3515b implements AbstractC3497e {
        public C3515b() {
        }

        @Override // com.tencent.qmsp.sdk.p041b.AbstractC3497e
        /* renamed from: a */
        public void mo12146a(int i, JSONObject jSONObject) {
            if (i == 161 && jSONObject != null) {
                C3513e.this.m12311a(jSONObject);
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.e$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3516c {
        /* renamed from: a */
        void mo12213a(List<Pair<Integer, Integer>> list);
    }

    public C3513e() {
        AtomicInteger atomCbTimeout;
        Context context;
        this.f10482c = null;
        atomCbTimeout = AbstractC6080a.getAtomCbTimeout();
        this.f10483d = atomCbTimeout.get();
        context = AbstractC6080a.getContext();
        this.f10482c = context.getSharedPreferences(m12309a(f10475i), 0);
        m12308b();
    }

    /* renamed from: a */
    private int m12319a(int i, int i2) {
        return m12316a(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* renamed from: a */
    private int m12316a(Pair<Integer, Integer> pair) {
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
                atomConnTimeOut = AbstractC6080a.getAtomConnTimeOut();
                if (atomConnTimeOut.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 5000) {
                    atomConnTimeOut2 = AbstractC6080a.getAtomConnTimeOut();
                    atomConnTimeOut2.set(((Integer) pair.second).intValue());
                    String a = m12309a(f10477k);
                    StringBuilder sb = new StringBuilder();
                    sb.append("[CB-CYC] Socket Conn TimeOut: ");
                    atomConnTimeOut3 = AbstractC6080a.getAtomConnTimeOut();
                    sb.append(atomConnTimeOut3.get());
                    C3569g.m12123a(a, 1, sb.toString());
                }
                return 0;
            case 10001:
                atomReadTimeOut = AbstractC6080a.getAtomReadTimeOut();
                if (atomReadTimeOut.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 5000) {
                    atomReadTimeOut2 = AbstractC6080a.getAtomReadTimeOut();
                    atomReadTimeOut2.set(((Integer) pair.second).intValue());
                    String a2 = m12309a(f10477k);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("[CB-CYC] Socket Read TimeOut: ");
                    atomReadTimeOut3 = AbstractC6080a.getAtomReadTimeOut();
                    sb2.append(atomReadTimeOut3.get());
                    C3569g.m12123a(a2, 1, sb2.toString());
                }
                return 0;
            case 10002:
                atomCbTimeout = AbstractC6080a.getAtomCbTimeout();
                if (atomCbTimeout.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 3600000) {
                    atomCbTimeout2 = AbstractC6080a.getAtomCbTimeout();
                    atomCbTimeout2.set(((Integer) pair.second).intValue());
                    String a3 = m12309a(f10477k);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("[CB-CYC] CB Ruery TimeOut : ");
                    atomCbTimeout3 = AbstractC6080a.getAtomCbTimeout();
                    sb3.append(atomCbTimeout3.get());
                    C3569g.m12123a(a3, 1, sb3.toString());
                }
                return 0;
            case 10003:
                atomUpdateInterval = AbstractC6080a.getAtomUpdateInterval();
                if (atomUpdateInterval.get() != ((Integer) pair.second).intValue() && ((Integer) pair.second).intValue() > 3600000) {
                    atomUpdateInterval2 = AbstractC6080a.getAtomUpdateInterval();
                    atomUpdateInterval2.set(((Integer) pair.second).intValue());
                    String a4 = m12309a(f10477k);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("[CB-CYC] Plugin Ruery TimeOut : ");
                    atomUpdateInterval3 = AbstractC6080a.getAtomUpdateInterval();
                    sb4.append(atomUpdateInterval3.get());
                    C3569g.m12123a(a4, 1, sb4.toString());
                }
                return 0;
            default:
                return -1;
        }
    }

    /* renamed from: a */
    private Pair<Integer, Integer> m12312a(String str, JSONObject jSONObject) {
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(str)), Integer.valueOf(jSONObject.getInt(str)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private String m12309a(byte[] bArr) {
        return C3573k.m12111a(bArr);
    }

    /* renamed from: a */
    private void m12318a(int i, int i2, int i3) {
        C3569g.m12123a(m12309a(f10477k), 1, String.format("[CB] report: funType=%d, result=%d,  NowTaskID=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        C3487g gVar = new C3487g();
        try {
            gVar.m12372a(i).m12372a(i2).m12372a(i3);
            C3484f.m12376a(gVar.toString(), 1);
        } catch (Exception e) {
            e.printStackTrace();
            C3569g.m12121b(C3569g.f10629a, 0, "onReport error!");
        }
    }

    /* renamed from: a */
    private void m12317a(long j) {
        C3517f.m12275i().m12285c().postDelayed(new RunnableC3514a(), j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (r3.byteValue() != ((java.lang.Integer) r2.second).intValue()) goto L_0x005a;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12313a(java.lang.String r6) {
        /*
            r5 = this;
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: Exception -> 0x0067
            r1.<init>(r6)     // Catch: Exception -> 0x0067
            byte[] r6 = com.tencent.qmsp.sdk.p042c.C3513e.f10472f     // Catch: Exception -> 0x0067
            java.lang.String r6 = r5.m12309a(r6)     // Catch: Exception -> 0x0067
            int r6 = r1.getInt(r6)     // Catch: Exception -> 0x0067
            r2 = 1
            if (r6 == r2) goto L_0x0018
            return
        L_0x0018:
            byte[] r6 = com.tencent.qmsp.sdk.p042c.C3513e.f10473g     // Catch: Exception -> 0x0067
            java.lang.String r6 = r5.m12309a(r6)     // Catch: Exception -> 0x0067
            org.json.JSONObject r6 = r1.getJSONObject(r6)     // Catch: Exception -> 0x0067
            if (r6 == 0) goto L_0x0073
            java.util.Iterator r1 = r6.keys()     // Catch: Exception -> 0x0067
            if (r1 == 0) goto L_0x0073
        L_0x002a:
            boolean r2 = r1.hasNext()     // Catch: Exception -> 0x0067
            if (r2 == 0) goto L_0x0073
            java.lang.Object r2 = r1.next()     // Catch: Exception -> 0x0067
            java.lang.String r2 = (java.lang.String) r2     // Catch: Exception -> 0x0067
            android.util.Pair r2 = r5.m12312a(r2, r6)     // Catch: Exception -> 0x0067
            if (r2 == 0) goto L_0x002a
            r5.m12316a(r2)     // Catch: Exception -> 0x0067
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r3 = r5.f10480a     // Catch: Exception -> 0x0067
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
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r3 = r5.f10480a     // Catch: Exception -> 0x0067
            java.lang.Object r4 = r2.first     // Catch: Exception -> 0x0067
            java.lang.Object r2 = r2.second     // Catch: Exception -> 0x0067
            r3.put(r4, r2)     // Catch: Exception -> 0x0067
            goto L_0x002a
        L_0x0067:
            r6 = move-exception
            int r1 = r5.f10484e
            r2 = 1002(0x3ea, float:1.404E-42)
            r3 = -1
            r5.m12318a(r2, r3, r1)
            r6.printStackTrace()
        L_0x0073:
            r5.m12302g()
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L_0x0092
            java.util.concurrent.CopyOnWriteArrayList<com.tencent.qmsp.sdk.c.e$c> r6 = r5.f10481b
            java.util.Iterator r6 = r6.iterator()
        L_0x0082:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0092
            java.lang.Object r1 = r6.next()
            com.tencent.qmsp.sdk.c.e$c r1 = (com.tencent.qmsp.sdk.p042c.C3513e.AbstractC3516c) r1
            r1.mo12213a(r0)
            goto L_0x0082
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3513e.m12313a(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12311a(JSONObject jSONObject) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("cb-->Result: ");
            sb.append(jSONObject);
            C3569g.m12123a("Task: ", 0, sb.toString());
            int i = -1;
            if (!jSONObject.isNull(m12309a(f10478l[0])) && !jSONObject.isNull(m12309a(f10478l[1])) && !jSONObject.isNull(m12309a(f10478l[2]))) {
                i = jSONObject.optInt(m12309a(f10478l[0]));
                this.f10484e = Integer.valueOf(jSONObject.optString(m12309a(f10478l[1]))).intValue();
                String optString = jSONObject.optString(m12309a(f10478l[2]));
                if (i == 0 && optString != null && !optString.equals("")) {
                    m12313a(optString);
                }
            }
            m12318a(1001, i, this.f10484e);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12307b(byte[] r4) {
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
            r3.m12319a(r4, r0)     // Catch: IOException -> 0x002a, all -> 0x003e
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r2 = r3.f10480a     // Catch: IOException -> 0x002a, all -> 0x003e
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3513e.m12307b(byte[]):void");
    }

    /* renamed from: c */
    private JSONObject m12306c() {
        try {
            SharedPreferences.Editor edit = this.f10482c.edit();
            edit.putLong(m12309a(f10476j), System.currentTimeMillis());
            edit.commit();
            JSONObject jSONObject = new JSONObject();
            JSONObject a = C3482d.m12380a(1);
            if (a == null) {
                C3569g.m12119d(m12309a(f10477k), 0, "make query head Fail!");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C3483e.m12379a(20), 1);
            jSONObject2.put(C3483e.m12379a(21), 512);
            jSONObject.put(C3483e.m12379a(15), a);
            jSONObject.put(C3483e.m12379a(16), jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static C3513e m12305d() {
        if (f10479m == null) {
            synchronized (C3513e.class) {
                if (f10479m == null) {
                    f10479m = new C3513e();
                }
            }
        }
        return f10479m;
    }

    /* renamed from: e */
    private String m12304e() {
        return C3480b.m12392a() + File.separator + m12309a(f10474h);
    }

    /* renamed from: f */
    private boolean m12303f() {
        AtomicInteger atomCbTimeout;
        AtomicInteger atomCbTimeout2;
        try {
            atomCbTimeout = AbstractC6080a.getAtomCbTimeout();
            this.f10483d = atomCbTimeout.get();
            long currentTimeMillis = System.currentTimeMillis() - this.f10482c.getLong(m12309a(f10476j), 0L);
            if (currentTimeMillis < 0) {
                currentTimeMillis = 0;
            }
            atomCbTimeout2 = AbstractC6080a.getAtomCbTimeout();
            if (currentTimeMillis >= atomCbTimeout2.get()) {
                return true;
            }
            this.f10483d -= currentTimeMillis;
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: g */
    private void m12302g() {
        byte[] h = m12301h();
        if (h != null) {
            new C3541l().m12205a(m12304e(), h, null, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] m12301h() {
        /*
            r7 = this;
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0059, IOException -> 0x005d
            r1.<init>()     // Catch: all -> 0x0059, IOException -> 0x005d
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: all -> 0x0053, IOException -> 0x0055
            r2.<init>(r1)     // Catch: all -> 0x0053, IOException -> 0x0055
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r3 = r7.f10480a     // Catch: IOException -> 0x0051, all -> 0x0079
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3513e.m12301h():byte[]");
    }

    /* renamed from: i */
    private void m12300i() {
        String appID;
        try {
            m12318a(1003, 0, this.f10484e);
            JSONObject c = m12306c();
            String a = m12309a(f10477k);
            StringBuilder sb = new StringBuilder();
            sb.append("CB: ");
            sb.append(c.toString());
            C3569g.m12119d(a, 0, sb.toString());
            C3499g b = C3499g.m12340b();
            appID = AbstractC6080a.getAppID();
            b.m12346a(1, appID, 1, c, new C3515b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public int m12320a(int i) {
        Integer num = this.f10480a.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public void m12321a() {
        if (f10479m != null) {
            f10479m = null;
        }
    }

    /* renamed from: a */
    public void m12315a(AbstractC3516c cVar) {
        this.f10481b.add(cVar);
    }

    /* renamed from: a */
    public void m12310a(boolean z) {
        boolean taskStatus;
        String str;
        StringBuilder sb;
        taskStatus = AbstractC6080a.getTaskStatus();
        if (!taskStatus) {
            C3569g.m12123a(m12309a(f10477k), 1, "cb Task Finish！");
            return;
        }
        try {
            C3569g.m12123a(m12309a(f10477k), 1, "Start to query cb!");
            if (!z) {
                if (!m12303f()) {
                    C3569g.m12123a(m12309a(f10477k), 1, "time has not arrived!");
                } else {
                    m12300i();
                }
            }
            str = m12309a(f10477k);
            sb = new StringBuilder();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                str = m12309a(f10477k);
                sb = new StringBuilder();
            } catch (Throwable th2) {
                String a = m12309a(f10477k);
                C3569g.m12123a(a, 0, "next time: " + this.f10483d);
                m12317a(this.f10483d);
                throw th2;
            }
        }
        sb.append("next time: ");
        sb.append(this.f10483d);
        C3569g.m12123a(str, 0, sb.toString());
        m12317a(this.f10483d);
    }

    /* renamed from: b */
    public void m12308b() {
        byte[] a = new C3541l().m12206a(m12304e(), null, 1);
        if (a != null) {
            m12307b(a);
        }
    }
}
