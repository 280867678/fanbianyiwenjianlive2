package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.danikula.videocache.p149b.C4401a;
import com.danikula.videocache.p149b.C4403c;
import com.danikula.videocache.p150c.AbstractC4405a;
import com.danikula.videocache.p150c.AbstractC4427c;
import com.danikula.videocache.p150c.C4434g;
import com.danikula.videocache.p150c.C4436i;
import com.danikula.videocache.p150c.C4437j;
import com.danikula.videocache.p150c.p151a.C4415h;
import com.danikula.videocache.p152d.AbstractC4441b;
import com.danikula.videocache.p152d.C4440a;
import com.danikula.videocache.p153e.C4443a;
import com.danikula.videocache.p156h.AbstractC4460c;
import com.danikula.videocache.p156h.C4461d;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.File;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* renamed from: com.danikula.videocache.i */
/* loaded from: classes2.dex */
public class C4462i {

    /* renamed from: d */
    private static final String f13014d = "0.0.0.0";

    /* renamed from: a */
    public C4445f f13015a;

    /* renamed from: e */
    private final Object f13016e;

    /* renamed from: f */
    private final ExecutorService f13017f;

    /* renamed from: g */
    private final Map<String, C4467j> f13018g;

    /* renamed from: h */
    private Map<String, Object> f13019h;

    /* renamed from: i */
    private final ServerSocket f13020i;

    /* renamed from: j */
    private final int f13021j;

    /* renamed from: k */
    private final Thread f13022k;

    /* renamed from: l */
    private final C4472n f13023l;

    /* renamed from: m */
    private String f13024m;

    /* renamed from: n */
    private AbstractC4442e f13025n;

    /* renamed from: o */
    private List<C4401a> f13026o;

    /* renamed from: p */
    private AbstractC4471m f13027p;

    /* renamed from: q */
    private int f13028q;

    /* renamed from: r */
    private String f13029r;

    /* renamed from: s */
    private Map<String, Map<String, Object>> f13030s;

    /* renamed from: c */
    private static final AbstractC21529c f13013c = C21530d.m1120a("HttpProxyCacheServer");

    /* renamed from: b */
    public static long f13012b = 0;

    public C4462i(Context context) {
        this(new C4464a(context).m55644b());
    }

    private C4462i(C4445f fVar) {
        this.f13016e = new Object();
        this.f13017f = Executors.newFixedThreadPool(8);
        this.f13018g = new ConcurrentHashMap();
        this.f13019h = new ConcurrentHashMap();
        this.f13028q = 1;
        this.f13030s = new HashMap();
        this.f13015a = (C4445f) C4475o.m55617a(fVar);
        try {
            this.f13020i = new ServerSocket(0, 8, InetAddress.getByName("0.0.0.0"));
            this.f13021j = this.f13020i.getLocalPort();
            C4470l.m55626a("0.0.0.0", this.f13021j);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f13022k = new Thread(new RunnableC4466c(countDownLatch));
            this.f13022k.start();
            countDownLatch.await();
            this.f13023l = new C4472n("0.0.0.0", this.f13021j);
            AbstractC21529c cVar = f13013c;
            cVar.info("Proxy cache server started. Is it alive? " + m55663c());
        } catch (IOException | InterruptedException e) {
            this.f13017f.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: a */
    public void m55672a(final List<C4401a> list, int i, AbstractC4471m mVar) {
        String str = "";
        for (C4401a aVar : list) {
            if (aVar.m55941c() == -1) {
                str = aVar.m55938e();
            } else if (aVar.m55938e().equals(str)) {
                this.f13028q = aVar.m55941c();
            }
        }
        this.f13027p = mVar;
        this.f13026o = null;
        final ArrayList arrayList = new ArrayList();
        for (C4401a aVar2 : list) {
            if (aVar2.m55941c() != 5) {
                try {
                    final C4457h d = m55677a(aVar2.m55938e(), "").m55636d();
                    d.m55713a(new AbstractC4442e() { // from class: com.danikula.videocache.i.1
                        @Override // com.danikula.videocache.AbstractC4442e
                        /* renamed from: a */
                        public void mo33121a(File file, String str2, int i2) {
                            Log.i("test", "onCacheAvailable : url:" + str2 + "   cacheFile:" + file);
                            try {
                                d.m55702a(C4443a.m55768c(file.getAbsolutePath()).getBytes());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            if (!file.getAbsolutePath().endsWith(".download")) {
                                for (C4401a aVar3 : list) {
                                    if (aVar3.m55938e().equals(str2)) {
                                        arrayList.add(file);
                                        aVar3.m55945a(file.getAbsolutePath());
                                    }
                                }
                                if (arrayList.size() == list.size()) {
                                    Log.i("test", "onCacheAvailable file?:" + file + "m3u8FileList.size():" + arrayList.size() + "   " + list.size());
                                    C4462i iVar = C4462i.this;
                                    iVar.m55673a(list, iVar.f13028q);
                                }
                            }
                        }

                        @Override // com.danikula.videocache.AbstractC4442e
                        /* renamed from: a */
                        public void mo33128a() {
                            Log.i("test ", "onCacheAvailable onFileLoadIsWrong");
                        }
                    });
                    if (d.m55604d()) {
                        File c = d.m55605c();
                        aVar2.m55945a(c.getAbsolutePath());
                        arrayList.add(c);
                        if (arrayList.size() == list.size()) {
                            m55673a(list, this.f13028q);
                        }
                        try {
                            d.m55702a(C4443a.m55768c(c.getAbsolutePath()).getBytes());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        Log.i("test", "onCacheAvailable file:" + c + "m3u8FileList.size():" + arrayList.size() + "   " + list.size());
                    }
                    Log.i("test", "onCacheAvailable url!!!:" + aVar2.m55939d() + "   " + aVar2.m55938e());
                    d.m55603e();
                } catch (ProxyCacheException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public void m55673a(List<C4401a> list, int i) {
        this.f13026o = new ArrayList();
        for (C4401a aVar : list) {
            try {
                aVar.m55944a(C4443a.m55771b(aVar.m55943b()));
                Log.i("test", "checkM3u8Files name:" + aVar.m55939d() + "   " + aVar.m55943b());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (i >= list.size()) {
            i = 0;
        }
        C4401a aVar2 = list.get(i);
        Map map = (Map) aVar2.m55947a().get("ts_list");
        for (C4401a aVar3 : list) {
            Map map2 = (Map) aVar3.m55947a().get("ts_list");
            if (map.size() != map2.size()) {
                Log.i("test", "checkM3u8Files size not equals defautClaritie:" + aVar2.m55939d() + "  size" + map.size() + ConstantUtils.PLACEHOLDER_STR_TWO + aVar3.m55939d() + " size:" + map2.size());
            } else {
                for (Map.Entry entry : map.entrySet()) {
                    ((String) entry.getValue()).equals((String) map2.get((String) entry.getKey()));
                }
                this.f13026o.add(aVar3);
                Log.i("test", "checkM3u8Files find one same style:" + aVar3.m55939d());
            }
        }
        Log.i("test", "checkM3u8Files allowAutoCheckClaritieList:" + this.f13026o);
    }

    /* renamed from: a */
    public String m55678a(String str) {
        return m55670a(true, str);
    }

    /* renamed from: a */
    public String m55670a(boolean z, String str) {
        this.f13029r = str.replace("/index.m3u8", "");
        this.f13026o = new ArrayList();
        C4415h.m55881a().m55876a(this.f13015a.f12955a, str);
        if (z) {
            C4403c.m55928b();
            Map<String, Object> map = this.f13019h;
            if (map != null) {
                map.clear();
            }
        }
        if (m55663c()) {
            int indexOf = str.indexOf("token=");
            if (indexOf != -1) {
                int i = indexOf - 1;
                String substring = str.substring(0, i);
                this.f13024m = str.substring(i, str.length());
                str = substring;
            } else {
                this.f13024m = "";
            }
            m55662c(str);
        }
        return str;
    }

    /* renamed from: a */
    public String m55676a(String str, boolean z) {
        if (!z || !m55666b(str)) {
            return m55663c() ? m55662c(str) : str;
        }
        File d = m55659d(str);
        m55679a(d);
        return Uri.fromFile(d).toString();
    }

    /* renamed from: a */
    public void m55682a(AbstractC4442e eVar, String str) {
        C4475o.m55613a(eVar, str);
        synchronized (this.f13016e) {
            try {
                this.f13025n = eVar;
                m55656e(str).m55642a(eVar);
            } catch (ProxyCacheException e) {
                f13013c.warn("Error registering cache listener", (Throwable) e);
            }
        }
    }

    /* renamed from: b */
    public void m55668b(AbstractC4442e eVar, String str) {
        C4475o.m55613a(eVar, str);
        synchronized (this.f13016e) {
            try {
                m55656e(str).m55638b(eVar);
            } catch (ProxyCacheException e) {
                f13013c.warn("Error registering cache listener", (Throwable) e);
            }
        }
    }

    /* renamed from: a */
    public void m55683a(AbstractC4442e eVar) {
        C4475o.m55617a(eVar);
        synchronized (this.f13016e) {
            for (C4467j jVar : this.f13018g.values()) {
                jVar.m55638b(eVar);
            }
        }
    }

    /* renamed from: b */
    public boolean m55666b(String str) {
        C4475o.m55616a(str, "Url can't be null!");
        return m55659d(str).exists();
    }

    /* renamed from: a */
    public void m55685a() {
        f13013c.info("Shutdown proxy server");
        m55660d();
        this.f13015a.f12958d.mo55688c();
        this.f13022k.interrupt();
        try {
            if (!this.f13020i.isClosed()) {
                this.f13020i.close();
            }
        } catch (IOException e) {
            m55675a(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    /* renamed from: c */
    private boolean m55663c() {
        return this.f13023l.m55624a(3, 70);
    }

    /* renamed from: c */
    private String m55662c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "0.0.0.0", Integer.valueOf(this.f13021j), C4479q.m55591b(str));
    }

    /* renamed from: d */
    private File m55659d(String str) {
        return new File(this.f13015a.f12955a, this.f13015a.f12956b.mo55805a(str));
    }

    /* renamed from: a */
    private void m55679a(File file) {
        try {
            this.f13015a.f12957c.mo55787a(file);
        } catch (IOException e) {
            AbstractC21529c cVar = f13013c;
            cVar.error("Error touching file " + file, (Throwable) e);
        }
    }

    /* renamed from: d */
    private void m55660d() {
        synchronized (this.f13016e) {
            for (C4467j jVar : this.f13018g.values()) {
                jVar.m55639b();
            }
            this.f13018g.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m55657e() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket accept = this.f13020i.accept();
                AbstractC21529c cVar = f13013c;
                cVar.debug("Accept new socket " + accept);
                if (!this.f13017f.isShutdown()) {
                    this.f13017f.submit(new RunnableC4465b(accept));
                }
            } catch (Exception e) {
                m55675a(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:2|(4:182|3|(1:7)|8)|(3:184|10|(18:16|(1:20)|21|22|(3:24|(6:26|27|190|28|(2:30|(3:196|32|33)(1:199))(2:34|198)|35)|197)|45|192|46|(1:(3:95|(1:97)|98))(8:52|(3:54|(4:57|(3:202|62|206)|203|55)|201)(2:63|(3:65|(3:67|(2:71|(1:207)(2:73|211))|75)|208))|76|77|(1:79)|(1:81)|(1:(2:84|(1:86))(1:88))(2:(1:92)|93)|87)|99|188|110|(1:112)|126|(4:128|129|194|130)(3:136|186|137)|138|165|177))|109|188|110|(0)|126|(0)(0)|138|165|177|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03b8, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03be, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03c4, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03c6, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03cc, code lost:
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0328 A[Catch: all -> 0x033f, Exception -> 0x0347, IOException -> 0x034f, ProxyCacheException -> 0x0351, SocketException -> 0x0359, TRY_ENTER, TRY_LEAVE, TryCatch #10 {ProxyCacheException -> 0x0351, SocketException -> 0x0359, IOException -> 0x034f, Exception -> 0x0347, all -> 0x033f, blocks: (B:46:0x0153, B:48:0x0157, B:50:0x015f, B:52:0x0167, B:63:0x0193, B:77:0x01c8, B:79:0x0204, B:81:0x0228, B:84:0x024e, B:86:0x0256, B:88:0x025d, B:90:0x0274, B:93:0x027f, B:95:0x02ba, B:97:0x02c2, B:98:0x02d1, B:112:0x0328, B:128:0x0384), top: B:192:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0384 A[Catch: all -> 0x033f, Exception -> 0x0347, IOException -> 0x034f, ProxyCacheException -> 0x0351, SocketException -> 0x0359, TRY_ENTER, TRY_LEAVE, TryCatch #10 {ProxyCacheException -> 0x0351, SocketException -> 0x0359, IOException -> 0x034f, Exception -> 0x0347, all -> 0x033f, blocks: (B:46:0x0153, B:48:0x0157, B:50:0x015f, B:52:0x0167, B:63:0x0193, B:77:0x01c8, B:79:0x0204, B:81:0x0228, B:84:0x024e, B:86:0x0256, B:88:0x025d, B:90:0x0274, B:93:0x027f, B:95:0x02ba, B:97:0x02c2, B:98:0x02d1, B:112:0x0328, B:128:0x0384), top: B:192:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0396  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m55674a(java.net.Socket r27) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.C4462i.m55674a(java.net.Socket):void");
    }

    /* renamed from: a */
    public int m55684a(long j) {
        int i = (int) (j / 200);
        if (i > 4) {
            return 4;
        }
        return i;
    }

    /* renamed from: e */
    private C4467j m55656e(String str) throws ProxyCacheException {
        C4467j jVar;
        synchronized (this.f13016e) {
            jVar = this.f13018g.get(str);
            if (jVar == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                String path = Uri.parse(str).getPath();
                String substring = path.substring(0, path.lastIndexOf("/"));
                if (m55653f(str)) {
                    C4467j jVar2 = new C4467j(str, this.f13015a, concurrentHashMap);
                    this.f13030s.put(substring, concurrentHashMap);
                    jVar = jVar2;
                } else {
                    jVar = new C4467j(str, this.f13015a, this.f13030s.get(substring));
                }
                this.f13018g.put(str, jVar);
                jVar.m55642a(this.f13025n);
                Log.i("test", "getClients: url" + str + "  clients:" + jVar + "  hlsPlayMap:" + this.f13019h);
            }
            this.f13019h = jVar.m55643a();
            if (jVar.m55643a() != null && this.f13019h.size() > 0) {
                C4403c.f12873a.putAll(jVar.m55643a());
            }
        }
        return jVar;
    }

    /* renamed from: a */
    private C4467j m55677a(String str, String str2) throws ProxyCacheException {
        C4467j jVar;
        synchronized (this.f13016e) {
            jVar = this.f13018g.get(str);
            if (jVar == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                String path = Uri.parse(str).getPath();
                String substring = path.substring(0, path.lastIndexOf("/"));
                if (m55653f(str)) {
                    C4467j jVar2 = new C4467j(str, this.f13015a, concurrentHashMap, str2);
                    this.f13030s.put(substring, concurrentHashMap);
                    jVar = jVar2;
                } else {
                    jVar = new C4467j(str, this.f13015a, this.f13030s.get(substring), str2);
                }
                this.f13018g.put(str, jVar);
                jVar.m55642a(this.f13025n);
                Log.i("test", "getClients: url" + str + "  clients:" + jVar + "  hlsPlayMap:" + this.f13019h);
            }
            this.f13019h = jVar.m55643a();
            if (jVar.m55643a() != null && this.f13019h.size() > 0) {
                C4403c.f12873a.putAll(jVar.m55643a());
            }
        }
        return jVar;
    }

    /* renamed from: b */
    private C4467j m55665b(String str, String str2) throws ProxyCacheException {
        C4467j jVar;
        synchronized (this.f13016e) {
            jVar = this.f13018g.get(str);
            if (jVar == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                String path = Uri.parse(str.substring(0, str.lastIndexOf("/"))).getPath();
                if (m55653f(str)) {
                    C4467j jVar2 = new C4467j(str, this.f13015a, concurrentHashMap, str2);
                    this.f13030s.put(path, concurrentHashMap);
                    jVar = jVar2;
                } else {
                    jVar = new C4467j(str, this.f13015a, this.f13030s.get(path), str2);
                }
                this.f13018g.put(str, jVar);
                jVar.m55642a(this.f13025n);
                Log.i("test", "getClients: url" + str + "  clients:" + jVar + "  hlsPlayMap:" + this.f13030s.get(path) + " allHlsPlayMap:" + this.f13030s);
            }
            this.f13019h = jVar.m55643a();
        }
        return jVar;
    }

    /* renamed from: f */
    private int m55654f() {
        int i;
        synchronized (this.f13016e) {
            i = 0;
            for (C4467j jVar : this.f13018g.values()) {
                i += jVar.m55637c();
            }
        }
        return i;
    }

    /* renamed from: b */
    private void m55664b(Socket socket) {
        synchronized (socket) {
            m55661c(socket);
            m55658d(socket);
            m55655e(socket);
        }
    }

    /* renamed from: c */
    private void m55661c(Socket socket) {
        synchronized (socket) {
            try {
                try {
                    if (!socket.isInputShutdown() && socket.isConnected()) {
                        socket.shutdownInput();
                    }
                } catch (SocketException unused) {
                    f13013c.debug("Releasing input stream… Socket is closed by client.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    private void m55658d(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            f13013c.warn("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: e */
    private void m55655e(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            m55675a(new ProxyCacheException("Error closing socket", e));
        }
    }

    /* renamed from: a */
    private void m55675a(Throwable th) {
        f13013c.error("HttpProxyCacheServer error", th);
    }

    /* renamed from: com.danikula.videocache.i$c */
    /* loaded from: classes2.dex */
    private final class RunnableC4466c implements Runnable {

        /* renamed from: b */
        private final CountDownLatch f13044b;

        public RunnableC4466c(CountDownLatch countDownLatch) {
            this.f13044b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13044b.countDown();
            C4462i.this.m55657e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.danikula.videocache.i$b */
    /* loaded from: classes2.dex */
    public final class RunnableC4465b implements Runnable {

        /* renamed from: b */
        private final Socket f13042b;

        public RunnableC4465b(Socket socket) {
            this.f13042b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                if (this.f13042b.isConnected()) {
                    C4462i.this.m55674a(this.f13042b);
                }
            }
        }
    }

    /* renamed from: b */
    public Map<String, Object> m55669b() {
        return this.f13019h;
    }

    /* renamed from: com.danikula.videocache.i$a */
    /* loaded from: classes2.dex */
    public static final class C4464a {

        /* renamed from: a */
        private static final long f13035a = 536870912;

        /* renamed from: b */
        private File f13036b;

        /* renamed from: e */
        private AbstractC4460c f13039e;

        /* renamed from: d */
        private AbstractC4405a f13038d = new C4437j(536870912);

        /* renamed from: c */
        private AbstractC4427c f13037c = new C4434g();

        /* renamed from: f */
        private AbstractC4441b f13040f = new C4440a();

        public C4464a(Context context) {
            this.f13039e = C4461d.m55686a(context);
            this.f13036b = C4482u.m55584a(context);
        }

        /* renamed from: a */
        public C4464a m55645a(File file) {
            this.f13036b = (File) C4475o.m55617a(file);
            return this;
        }

        /* renamed from: a */
        public C4464a m55648a(AbstractC4427c cVar) {
            this.f13037c = (AbstractC4427c) C4475o.m55617a(cVar);
            return this;
        }

        /* renamed from: a */
        public C4464a m55650a(long j) {
            this.f13038d = new C4437j(j);
            return this;
        }

        /* renamed from: a */
        public C4464a m55651a(int i) {
            this.f13038d = new C4436i(i);
            return this;
        }

        /* renamed from: a */
        public C4464a m55649a(AbstractC4405a aVar) {
            this.f13038d = (AbstractC4405a) C4475o.m55617a(aVar);
            return this;
        }

        /* renamed from: a */
        public C4464a m55647a(AbstractC4441b bVar) {
            this.f13040f = (AbstractC4441b) C4475o.m55617a(bVar);
            return this;
        }

        /* renamed from: a */
        public C4462i m55652a() {
            return new C4462i(m55644b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public C4445f m55644b() {
            return new C4445f(this.f13036b, this.f13037c, this.f13038d, this.f13039e, this.f13040f);
        }
    }

    /* renamed from: a */
    public static String m55671a(boolean z) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        boolean z2 = inetAddress instanceof Inet4Address;
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int indexOf = upperCase.indexOf(37);
                            return indexOf < 0 ? upperCase : upperCase.substring(0, indexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    private boolean m55653f(String str) {
        return str != null && (str.startsWith("http://") || str.startsWith("https://")) && str.contains(".m3u8");
    }
}
