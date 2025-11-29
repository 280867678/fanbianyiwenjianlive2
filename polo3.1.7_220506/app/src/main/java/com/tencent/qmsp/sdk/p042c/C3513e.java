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
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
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
    */
    private void m12313a(String str) {
        JSONObject jSONObject;
        Iterator<String> keys;
        LinkedList linkedList = new LinkedList();
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            m12318a(1002, -1, this.f10484e);
            e.printStackTrace();
        }
        if (jSONObject.getInt(m12309a(f10472f)) == 1) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(m12309a(f10473g));
            if (!(jSONObject2 == null || (keys = jSONObject2.keys()) == null)) {
                while (keys.hasNext()) {
                    Pair<Integer, Integer> a = m12312a(keys.next(), jSONObject2);
                    if (a != null) {
                        m12316a(a);
                        Integer num = this.f10480a.get(a.first);
                        if (num != null) {
                        }
                        linkedList.add(a);
                        this.f10480a.put(a.first, a.second);
                    }
                }
            }
            m12302g();
            if (!linkedList.isEmpty()) {
                Iterator<AbstractC3516c> it = this.f10481b.iterator();
                while (it.hasNext()) {
                    it.next().mo12213a(linkedList);
                }
            }
        }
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
    */
    private void m12307b(byte[] bArr) {
        Throwable th;
        IOException e;
        DataInputStream dataInputStream = null;
        try {
            dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            while (dataInputStream.available() != 0) {
                try {
                    try {
                        int readInt = dataInputStream.readInt();
                        int readInt2 = dataInputStream.readInt();
                        m12319a(readInt, readInt2);
                        this.f10480a.put(Integer.valueOf(readInt), Integer.valueOf(readInt2));
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (dataInputStream == null) {
                            return;
                        }
                        dataInputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (IOException e4) {
            e = e4;
            dataInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (dataInputStream != null) {
            }
            throw th;
        }
        try {
            dataInputStream.close();
        } catch (IOException e5) {
            e5.printStackTrace();
        }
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
    */
    private byte[] m12301h() {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        DataOutputStream dataOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    try {
                        for (Map.Entry<Integer, Integer> entry : this.f10480a.entrySet()) {
                            dataOutputStream.writeInt(entry.getKey().intValue());
                            dataOutputStream.writeInt(entry.getValue().intValue());
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        try {
                            dataOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        return byteArray;
                    } catch (IOException e4) {
                        e = e4;
                        e.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                dataOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (byteArrayOutputStream != null) {
                }
                if (dataOutputStream != null) {
                }
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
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
