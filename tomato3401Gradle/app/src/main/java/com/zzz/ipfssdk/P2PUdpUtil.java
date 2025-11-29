package com.zzz.ipfssdk;

import android.util.Log;
import b.c.a.AbstractC0146s;
import b.c.a.AbstractC0147t;
import b.c.a.C0129a;
import b.c.a.C0144p;
import b.c.a.H;
import b.c.a.M;
import b.c.a.P;
import b.c.a.Q;
import b.c.a.S;
import b.c.a.T;
import b.c.a.a.a;
import b.c.a.ga;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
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

/* loaded from: classes4.dex */
public class P2PUdpUtil {

    /* renamed from: a  reason: collision with root package name */
    public static P2PUdpUtil f2038a;

    /* renamed from: b  reason: collision with root package name */
    public String f2039b;
    public String e;
    public int f;
    public String g;
    public int h;
    public Thread q;
    public List<ga> j = new ArrayList();
    public AtomicBoolean r = new AtomicBoolean(false);
    public ConcurrentHashMap<Long, P> k = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, AbstractC0146s> l = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, AbstractC0146s> m = new ConcurrentHashMap<>();
    public BlockingQueue<Q> n = new LinkedBlockingQueue();
    public Set o = new HashSet();
    public Object p = new Object();
    public AtomicBoolean s = new AtomicBoolean(false);

    public P2PUdpUtil() {
        S s = new S(this);
        this.q = new Thread(s);
    }

    public static P2PUdpUtil a() {
        if (f2038a == null) {
            f2038a = new P2PUdpUtil();
        }
        return f2038a;
    }

    private void onCloseTaskCallback(long j) {
    }

    private void onCreateTaskCallback(long j) {
        P p = this.k.get(Long.valueOf(j));
        if (p != null && p.a() != null) {
            p.a().a(j);
        }
    }

    private void onRecvDataCallback(long j, byte[] bArr) {
        if (this.k.get(Long.valueOf(j)) != null) {
            this.n.add(new Q(j, bArr, bArr.length));
        }
    }

    private void onRecvKCPTaskMsgCallback(long j, String str, int i, byte[] bArr, int i2) {
        AbstractC0147t a2;
        P p = this.k.get(Long.valueOf(j));
        if (p != null && (a2 = p.a()) != null) {
            a2.a(j, str, i, bArr, i2);
        }
    }

    private void onRecvMsgCallback(String str, byte[] bArr, String str2, int i) {
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "onRecvMsgCallback: " + str);
        String format = String.format("%s:%d", str2, Integer.valueOf(i));
        AbstractC0146s sVar = this.l.get(str);
        if (sVar == null) {
            sVar = this.l.get(format);
        }
        if (sVar != null) {
            sVar.a(str, bArr, str2, i);
        }
    }

    private int onRecvRegisterCallback(String str, String str2, int i, String str3, int i2, String str4, int i3) {
        AbstractC0146s sVar = this.m.get(str);
        if (sVar == null) {
            return 0;
        }
        sVar.a(str, str2, i, str3, i2, str4);
        return 0;
    }

    private void onRecvTaskMsgCallback(long j, String str, String str2, byte[] bArr, int i) {
        P p;
        AbstractC0147t a2;
        if (str.compareTo(this.f2039b) == 0 && (p = this.k.get(Long.valueOf(j))) != null && (a2 = p.a()) != null) {
            a2.a(j, str, str2, bArr, i);
        }
    }

    private void onRegisterResCallback(String str, String str2, int i, String str3, int i2, String str4) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onRegisterResCallback: ");
            sb.append(str4);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
            AbstractC0146s sVar = this.m.get(new JSONObject(str4).getString("targetId"));
            if (sVar != null) {
                sVar.b(str, str2, i, str3, i2, str4);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private int onTransferCheckThrow(long j) {
        return this.k.get(Long.valueOf(j)) != null ? 1 : 0;
    }

    public int a(long j) {
        if (!this.r.get()) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
            return -1;
        }
        if (this.k.get(Long.valueOf(j)) != null) {
            synchronized (this.p) {
                this.o.add(Long.valueOf(j));
            }
        }
        return 0;
    }

    public void a(int i) {
        ga gaVar;
        if (i < this.j.size() && (gaVar = this.j.get(i)) != null) {
            String a2 = gaVar.a();
            int b2 = gaVar.b();
            String c = gaVar.c();
            a().a(String.format("%s:%d", a2, Integer.valueOf(b2)), new T(this));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", 0);
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, a().c());
            linkedHashMap.put("verify", "");
            linkedHashMap.put(AopConstants.APP_PROPERTIES_KEY, c);
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            Log.d(LogUtil.TAG_IPFS_SDK, "JsonStr: " + jSONObject.toString());
            a().a(jSONObject.toString().getBytes(), a2, b2);
            a().a(jSONObject.toString().getBytes(), a2, b2);
            a().a(jSONObject.toString().getBytes(), a2, b2);
        }
    }

    public synchronized void a(long j, M m, int i, long j2, byte[] bArr, AbstractC0147t tVar) {
        String str = m.f156a;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "new taskId: " + j + ConstantUtils.PLACEHOLDER_STR_ONE + i + ConstantUtils.PLACEHOLDER_STR_ONE + j2);
        this.k.put(Long.valueOf(j), new P(j, str, i, j2, tVar));
        if (a(m)) {
            a(str, j, i, j2, bArr);
        }
    }

    public void a(long j, byte[] bArr) {
        if (!this.r.get()) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
        } else {
            nativeSendTaskMsg(j, bArr);
        }
    }

    public void a(String str, int i) {
        if (str != null && i != 0) {
            nativeSetTarget(str, i);
        }
    }

    public void a(String str, int i, String str2, int i2) {
        synchronized (this) {
            LogUtil.i(LogUtil.TAG_IPFS_SDK, String.format("IPAddrInfo: %s:%d %s:%d", str, Integer.valueOf(i), str2, Integer.valueOf(i2)));
            this.e = str;
            this.f = i;
            this.g = str2;
            this.h = i2;
            new Date().getTime();
            notify();
        }
    }

    public void a(String str, long j, int i, long j2, byte[] bArr) {
        if (!this.r.get()) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
            return;
        }
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "Send Request!");
        nativeSendRequest(j, str, this.f2039b, i, j2, bArr);
    }

    public void a(String str, AbstractC0146s sVar) {
        this.l.put(str, sVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
        b.c.a.a.a.a().onException(new com.zzz.ipfssdk.callback.exception.CodeState(2000, com.zzz.ipfssdk.callback.exception.CodeState.MSGS.MSG_NATIVE_RESPONSE_TIMEOUT, null));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(String str, String str2, int i) {
        this.f2039b = str;
        a.a().onIniting();
        if (this.r.compareAndSet(false, true)) {
            this.s.set(true);
            this.q.start();
            nativeInit(this.f2039b, str2, i);
            synchronized (this) {
                this.j.clear();
                int i2 = 0;
                while (this.j.size() == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("QueryRelaySrv retryCount: ");
                    sb.append(i2);
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                    i2++;
                    e();
                    try {
                        Thread.sleep(i2 * 50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                int i3 = 0;
                while (true) {
                    if (!(this.g == null || this.h == 0)) {
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("GetIPAddrInfo retryCount: ");
                    sb2.append(i3);
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
                    for (int i4 = 0; i4 < this.j.size(); i4++) {
                        a(i4);
                    }
                    i3++;
                    try {
                        wait(5000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            a.a().onInitted();
        }
    }

    public void a(byte[] bArr, M m) {
        String str;
        int i;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "sendRegisterToPeer---->" + m.toString());
        synchronized (this) {
            if (this.g == null) {
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "No natIP, return directly!");
                return;
            }
            if (m.d.compareTo(this.g) == 0) {
                str = m.f157b;
                i = m.c;
            } else {
                str = m.d;
                i = m.e;
            }
            a(bArr, str, i);
        }
    }

    public void a(byte[] bArr, String str, int i) {
        if (!this.r.get()) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "IpfsSDK hasn't started!");
        } else {
            nativeSendRegisterToPeer(this.f2039b, bArr, str, i);
        }
    }

    public boolean a(M m) {
        int i;
        String str;
        synchronized (this) {
            if (!(this.g == null || this.h == 0)) {
                if (this.g.compareTo(m.d) == 0) {
                    str = m.f157b;
                    i = m.c;
                } else {
                    str = m.d;
                    i = m.e;
                }
                a(str, i);
                return true;
            }
            return false;
        }
    }

    public M b() {
        synchronized (this) {
            if (this.g == null || this.h == 0) {
                return null;
            }
            return new M(this.f2039b, this.e, this.f, this.g, this.h, null, null);
        }
    }

    public String c() {
        return this.f2039b;
    }

    public void d() {
        synchronized (this) {
            this.j.clear();
            int i = 0;
            while (this.j.size() == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("QueryRelaySrv retryCount: ");
                sb.append(i);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                i++;
                e();
                try {
                    Thread.sleep(i * 50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            this.h = 0;
            this.g = null;
            int i2 = 0;
            while (this.g == null && this.h == 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("GetIPAddrInfo retryCount: ");
                sb2.append(i2);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
                i2++;
                for (int i3 = 0; i3 < this.j.size(); i3++) {
                    a(i3);
                }
                try {
                    wait(5000L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void deRegisterMsgHandler(String str) {
        this.l.remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e() {
        String str;
        CodeState codeState;
        a aVar;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "---------------------------------->queryRelaySrv!");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
        String jSONObject = new JSONObject(linkedHashMap).toString();
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=UTF-8");
        hashMap.put("Connection", MainFragment.CLOSE_EVENT);
        try {
            str = C0144p.a().a(H.f146a, "POST", hashMap, jSONObject);
        } catch (ServerInnerException e) {
            e.printStackTrace();
            aVar = a.a();
            codeState = new CodeState(1000, CodeState.MSGS.MSG_HTTP_RESPONSE_500, e);
            aVar.onException(codeState);
            str = null;
            if (str == null) {
            }
        } catch (UrlNotExsitsException e2) {
            e2.printStackTrace();
            aVar = a.a();
            codeState = new CodeState(CodeState.CODES.CODE_URL_NOT_EXSITS, CodeState.MSGS.MSG_URL_NOT_EXSITS, e2);
            aVar.onException(codeState);
            str = null;
            if (str == null) {
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            aVar = a.a();
            codeState = new CodeState(1000, CodeState.MSGS.MSG_HTTP_REQUEST_ERROR, e3);
            aVar.onException(codeState);
            str = null;
            if (str == null) {
            }
        }
        if (str == null) {
            try {
                String a2 = C0129a.a(new JSONObject(str).getString(AopConstants.APP_PROPERTIES_KEY), "3db0EuK9w31LPs".getBytes());
                StringBuilder sb = new StringBuilder();
                sb.append("QueryRelaySrv Response: ");
                sb.append(a2);
                Log.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                JSONObject jSONObject2 = new JSONObject(a2).getJSONObject(AopConstants.APP_PROPERTIES_KEY);
                String string = jSONObject2.getString("token");
                JSONArray jSONArray = jSONObject2.getJSONArray("relaySrv");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Token is ");
                sb2.append(string);
                Log.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Srv Count:");
                sb3.append(jSONArray.length());
                Log.d(LogUtil.TAG_IPFS_SDK, sb3.toString());
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.j.add(new ga(jSONArray2.getString(0), jSONArray2.getInt(1), string));
                    }
                    return;
                }
                a.a().onException(new CodeState(1000, CodeState.MSGS.MSG_HTTP_RESPONSE_EMPTY, null));
            } catch (JSONException e4) {
                e4.printStackTrace();
                a.a().onException(new CodeState(1000, CodeState.MSGS.MSG_JSON_PARSE_ERROR, e4));
            }
        }
    }

    public final native int nativeCloseTaskSync(long j);

    public final native void nativeInit(String str, String str2, int i);

    public final native void nativeSendRegisterToPeer(String str, byte[] bArr, String str2, int i);

    public final native void nativeSendRequest(long j, String str, String str2, int i, long j2, byte[] bArr);

    public final native void nativeSendTaskMsg(long j, byte[] bArr);

    public final native void nativeSetTarget(String str, int i);
}
