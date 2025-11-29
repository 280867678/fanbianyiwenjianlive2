package com.zzz.ipfssdk;

import android.util.Log;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.callback.exception.CodeState;
import com.zzz.ipfssdk.callback.exception.ServerInnerException;
import com.zzz.ipfssdk.callback.exception.UrlNotExsitsException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007b.p023c.p024a.AbstractC0804s;
import p007b.p023c.p024a.AbstractC0805t;
import p007b.p023c.p024a.C0730H;
import p007b.p023c.p024a.C0735M;
import p007b.p023c.p024a.C0738P;
import p007b.p023c.p024a.C0739Q;
import p007b.p023c.p024a.C0741T;
import p007b.p023c.p024a.C0748a;
import p007b.p023c.p024a.C0785ga;
import p007b.p023c.p024a.C0801p;
import p007b.p023c.p024a.RunnableC0740S;
import p007b.p023c.p024a.p025a.C0749a;

public class P2PUdpUtil {

    /* renamed from: a */
    public static P2PUdpUtil f2965a;

    /* renamed from: b */
    public String f2966b;

    /* renamed from: e */
    public String f2967e;

    /* renamed from: f */
    public int f2968f;

    /* renamed from: g */
    public String f2969g;

    /* renamed from: h */
    public int f2970h;

    /* renamed from: j */
    public List<C0785ga> f2971j = new ArrayList();

    /* renamed from: k */
    public ConcurrentHashMap<Long, C0738P> f2972k = new ConcurrentHashMap<>();

    /* renamed from: l */
    public ConcurrentHashMap<String, AbstractC0804s> f2973l = new ConcurrentHashMap<>();

    /* renamed from: m */
    public ConcurrentHashMap<String, AbstractC0804s> f2974m = new ConcurrentHashMap<>();

    /* renamed from: n */
    public BlockingQueue<C0739Q> f2975n = new LinkedBlockingQueue();

    /* renamed from: o */
    public Set f2976o = new HashSet();

    /* renamed from: p */
    public Object f2977p = new Object();

    /* renamed from: q */
    public Thread f2978q;

    /* renamed from: r */
    public AtomicBoolean f2979r = new AtomicBoolean(false);

    /* renamed from: s */
    public AtomicBoolean f2980s;

    public P2PUdpUtil() {
        RunnableC0740S s = new RunnableC0740S(this);
        this.f2980s = new AtomicBoolean(false);
        this.f2978q = new Thread(s);
    }

    /* renamed from: a */
    public static P2PUdpUtil m3273a() {
        if (f2965a == null) {
            f2965a = new P2PUdpUtil();
        }
        return f2965a;
    }

    private void onCloseTaskCallback(long j) {
    }

    private void onCreateTaskCallback(long j) {
        C0738P p = this.f2972k.get(Long.valueOf(j));
        if (p != null && p.mo11526a() != null) {
            p.mo11526a().mo11509a(j);
        }
    }

    private void onRecvDataCallback(long j, byte[] bArr) {
        if (this.f2972k.get(Long.valueOf(j)) != null) {
            this.f2975n.add(new C0739Q(j, bArr, bArr.length));
        }
    }

    private void onRecvMsgCallback(String str, byte[] bArr, String str2, int i) {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "onRecvMsgCallback: " + str);
        String format = String.format("%s:%d", str2, Integer.valueOf(i));
        AbstractC0804s sVar = this.f2973l.get(str);
        if (sVar == null) {
            sVar = this.f2973l.get(format);
        }
        if (sVar != null) {
            sVar.mo11529a(str, bArr, str2, i);
        }
    }

    private int onRecvRegisterCallback(String str, String str2, int i, String str3, int i2, String str4, int i3) {
        AbstractC0804s sVar = this.f2974m.get(str);
        if (sVar == null) {
            return 0;
        }
        sVar.mo11528a(str, str2, i, str3, i2, str4);
        return 0;
    }

    private void onRecvTaskMsgCallback(long j, String str, String str2, byte[] bArr, int i) {
        C0738P p;
        AbstractC0805t a;
        if (str.compareTo(this.f2966b) == 0 && (p = this.f2972k.get(Long.valueOf(j))) != null && (a = p.mo11526a()) != null) {
            a.mo11510a(j, str, str2, bArr, i);
        }
    }

    private void onRegisterResCallback(String str, String str2, int i, String str3, int i2, String str4) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onRegisterResCallback: ");
            sb.append(str4);
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, sb.toString());
            AbstractC0804s sVar = this.f2974m.get(new JSONObject(str4).getString("targetId"));
            if (sVar != null) {
                sVar.mo11530b(str, str2, i, str3, i2, str4);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private int onTransferCheckThrow(long j) {
        return this.f2972k.get(Long.valueOf(j)) != null ? 1 : 0;
    }

    /* renamed from: a */
    public int mo53743a(long j) {
        if (!this.f2979r.get()) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
            return -1;
        }
        if (this.f2972k.get(Long.valueOf(j)) != null) {
            synchronized (this.f2977p) {
                this.f2976o.add(Long.valueOf(j));
            }
        }
        return 0;
    }

    /* renamed from: a */
    public void mo53744a(int i) {
        C0785ga gaVar;
        if (i < this.f2971j.size() && (gaVar = this.f2971j.get(i)) != null) {
            String a = gaVar.mo11782a();
            int b = gaVar.mo11783b();
            String c = gaVar.mo11784c();
            m3273a().mo53750a(String.format("%s:%d", a, Integer.valueOf(b)), new C0741T(this));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", 0);
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, m3273a().mo53756c());
            linkedHashMap.put("verify", "");
            linkedHashMap.put("data", c);
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            Log.d(LogUtil.TAG_IPFS_SDK, "JsonStr: " + jSONObject.toString());
            m3273a().mo53753a(jSONObject.toString().getBytes(), a, b);
            m3273a().mo53753a(jSONObject.toString().getBytes(), a, b);
            m3273a().mo53753a(jSONObject.toString().getBytes(), a, b);
        }
    }

    /* renamed from: a */
    public synchronized void mo53745a(long j, C0735M m, int i, long j2, byte[] bArr, AbstractC0805t tVar) {
        String str = m.f400a;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "new taskId: " + j + ConstantUtils.PLACEHOLDER_STR_ONE + i + ConstantUtils.PLACEHOLDER_STR_ONE + j2);
        this.f2972k.put(Long.valueOf(j), new C0738P(j, str, i, j2, tVar));
        if (mo53754a(m)) {
            mo53749a(str, j, i, j2, bArr);
        }
    }

    /* renamed from: a */
    public void mo53746a(long j, byte[] bArr) {
        if (!this.f2979r.get()) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
        } else {
            nativeSendTaskMsg(j, bArr);
        }
    }

    /* renamed from: a */
    public void mo53747a(String str, int i) {
        if (str != null && i != 0) {
            nativeSetTarget(str, i);
        }
    }

    /* renamed from: a */
    public void mo53748a(String str, int i, String str2, int i2) {
        synchronized (this) {
            LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, String.format("IPAddrInfo: %s:%d %s:%d", str, Integer.valueOf(i), str2, Integer.valueOf(i2)));
            this.f2967e = str;
            this.f2968f = i;
            this.f2969g = str2;
            this.f2970h = i2;
            new Date().getTime();
            notify();
        }
    }

    /* renamed from: a */
    public void mo53749a(String str, long j, int i, long j2, byte[] bArr) {
        if (!this.f2979r.get()) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
            return;
        }
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Send Request!");
        nativeSendRequest(j, str, this.f2966b, i, j2, bArr);
    }

    /* renamed from: a */
    public void mo53750a(String str, AbstractC0804s sVar) {
        this.f2973l.put(str, sVar);
    }

    /* renamed from: a */
    public void mo53751a(String str, String str2, int i) {
        this.f2966b = str;
        C0749a.m517a().onIniting();
        if (this.f2979r.compareAndSet(false, true) && nativeInit(this.f2966b, str2, i) >= 0) {
            this.f2980s.set(true);
            this.f2978q.start();
            synchronized (this) {
                this.f2971j.clear();
                int i2 = 0;
                while (this.f2971j.size() == 0) {
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "QueryRelaySrv retryCount: " + i2);
                    i2++;
                    mo53759e();
                    try {
                        Thread.sleep((long) (i2 * 50));
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                int i3 = 0;
                while (true) {
                    if (this.f2969g == null || this.f2970h == 0) {
                        if (i3 > 0) {
                            C0749a.m517a().onException(new CodeState(2000, CodeState.MSGS.MSG_NATIVE_RESPONSE_TIMEOUT, null));
                        }
                        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "GetIPAddrInfo retryCount: " + i3);
                        for (int i4 = 0; i4 < this.f2971j.size(); i4++) {
                            mo53744a(i4);
                        }
                        i3++;
                        try {
                            wait(5000);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
            C0749a.m517a().onInitted();
        }
    }

    /* renamed from: a */
    public void mo53752a(byte[] bArr, C0735M m) {
        String str;
        int i;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "sendRegisterToPeer---->" + m.toString());
        synchronized (this) {
            if (this.f2969g == null) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "No natIP, return directly!");
                return;
            }
            if (m.f403d.compareTo(this.f2969g) == 0) {
                str = m.f401b;
                i = m.f402c;
            } else {
                str = m.f403d;
                i = m.f404e;
            }
            mo53753a(bArr, str, i);
        }
    }

    /* renamed from: a */
    public void mo53753a(byte[] bArr, String str, int i) {
        if (!this.f2979r.get()) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
        } else {
            nativeSendRegisterToPeer(this.f2966b, bArr, str, i);
        }
    }

    /* renamed from: a */
    public boolean mo53754a(C0735M m) {
        int i;
        String str;
        synchronized (this) {
            if (this.f2969g != null) {
                if (this.f2970h != 0) {
                    if (this.f2969g.compareTo(m.f403d) == 0) {
                        str = m.f401b;
                        i = m.f402c;
                    } else {
                        str = m.f403d;
                        i = m.f404e;
                    }
                    mo53747a(str, i);
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: b */
    public C0735M mo53755b() {
        synchronized (this) {
            if (this.f2969g == null || this.f2970h == 0) {
                return null;
            }
            return new C0735M(this.f2966b, this.f2967e, this.f2968f, this.f2969g, this.f2970h, null, null);
        }
    }

    /* renamed from: c */
    public String mo53756c() {
        return this.f2966b;
    }

    /* renamed from: d */
    public void mo53757d() {
        synchronized (this) {
            this.f2971j.clear();
            int i = 0;
            while (this.f2971j.size() == 0) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "QueryRelaySrv retryCount: " + i);
                i++;
                mo53759e();
                try {
                    Thread.sleep((long) (i * 50));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            this.f2970h = 0;
            this.f2969g = null;
            int i2 = 0;
            while (this.f2969g == null && this.f2970h == 0) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "GetIPAddrInfo retryCount: " + i2);
                i2++;
                for (int i3 = 0; i3 < this.f2971j.size(); i3++) {
                    mo53744a(i3);
                }
                try {
                    wait(5000);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void deRegisterMsgHandler(String str) {
        this.f2973l.remove(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0078 A[SYNTHETIC, Splitter:B:12:0x0078] */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    public void mo53759e() {
        String str;
        CodeState codeState;
        C0749a aVar;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "---------------------------------->queryRelaySrv!");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
        String jSONObject = new JSONObject(linkedHashMap).toString();
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=UTF-8");
        hashMap.put("Connection", MainFragment.CLOSE_EVENT);
        try {
            str = C0801p.m798a().mo11821a(C0730H.f365a, "POST", hashMap, jSONObject);
        } catch (IOException e) {
            e.printStackTrace();
            aVar = C0749a.m517a();
            codeState = new CodeState(1000, CodeState.MSGS.MSG_HTTP_REQUEST_ERROR, e);
            aVar.onException(codeState);
            str = null;
            if (str == null) {
            }
        } catch (ServerInnerException e2) {
            e2.printStackTrace();
            aVar = C0749a.m517a();
            codeState = new CodeState(1000, CodeState.MSGS.MSG_HTTP_RESPONSE_500, e2);
            aVar.onException(codeState);
            str = null;
            if (str == null) {
            }
        } catch (UrlNotExsitsException e3) {
            e3.printStackTrace();
            aVar = C0749a.m517a();
            codeState = new CodeState(CodeState.CODES.CODE_URL_NOT_EXSITS, CodeState.MSGS.MSG_URL_NOT_EXSITS, e3);
            aVar.onException(codeState);
            str = null;
            if (str == null) {
            }
        }
        if (str == null) {
            try {
                String a = C0748a.m515a(new JSONObject(str).getString("data"), "3db0EuK9w31LPs".getBytes());
                Log.d(LogUtil.TAG_IPFS_SDK, "QueryRelaySrv Response: " + a);
                JSONObject jSONObject2 = new JSONObject(a).getJSONObject("data");
                String string = jSONObject2.getString("token");
                JSONArray jSONArray = jSONObject2.getJSONArray("relaySrv");
                Log.d(LogUtil.TAG_IPFS_SDK, "Token is " + string);
                Log.d(LogUtil.TAG_IPFS_SDK, "Srv Count:" + jSONArray.length());
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f2971j.add(new C0785ga(jSONArray2.getString(0), jSONArray2.getInt(1), string));
                    }
                    return;
                }
                C0749a.m517a().onException(new CodeState(1000, CodeState.MSGS.MSG_HTTP_RESPONSE_EMPTY, null));
            } catch (JSONException e4) {
                e4.printStackTrace();
                C0749a.m517a().onException(new CodeState(1000, CodeState.MSGS.MSG_JSON_PARSE_ERROR, e4));
            }
        }
    }

    public final native int nativeCloseTaskSync(long j);

    public final native int nativeInit(String str, String str2, int i);

    public final native void nativeSendRegisterToPeer(String str, byte[] bArr, String str2, int i);

    public final native void nativeSendRequest(long j, String str, String str2, int i, long j2, byte[] bArr);

    public final native void nativeSendTaskMsg(long j, byte[] bArr);

    public final native void nativeSetTarget(String str, int i);
}
