package cd;

import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22450 {

    /* renamed from: ̖̖̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    public static Map<String, String> f68102 = new Hashtable();

    /* renamed from: ̖̖̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private C22397 f68104;

    /* renamed from: ̖̙̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    private String f68106;

    /* renamed from: ̙̖̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private CountDownLatch f68107;

    /* renamed from: ̙̙̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    private String f68108;

    /* renamed from: ̖̖̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private String[] f68103 = new String[0];

    /* renamed from: ̖̖̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    private C22396 f68105 = new C22396();

    /* renamed from: ̖ */
    public void m69415(String[] strArr) {
        this.f68103 = strArr;
    }

    public void setHost(String str) {
        this.f68108 = str;
    }

    /* renamed from: ̖̗̙  reason: not valid java name and contains not printable characters */
    public void m72764(String str) {
        this.f68106 = str;
    }

    /* renamed from: ̗̗̙̖̗̙  reason: not valid java name and contains not printable characters */
    public void m72765() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f68107 = new CountDownLatch(2);
        new Thread(new Runnable() { // from class: cd.-$$Lambda$̖̗̖̗̗̙$ixGxknRuV0L1T2hP0TKF4S0mKms
            @Override // java.lang.Runnable
            public final void run() {
                C22450.this.m72762();
            }
        }).start();
        System.currentTimeMillis();
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(this.f68103.length);
        for (String str : this.f68103) {
            newFixedThreadPool.execute(new RunnableC22449(this, str, atomicBoolean, newFixedThreadPool, atomicInteger));
        }
        newFixedThreadPool.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̙̖̗̗  reason: not valid java name and contains not printable characters */
    public /* synthetic */ void m72762() {
        try {
            this.f68107.await();
        } catch (InterruptedException unused) {
        }
        if (this.f68108.equals(CryptoBox.decrypt("D831E7BB9E94ABF4"))) {
            App.m73471().m57178(App.m73469());
        } else if (this.f68108.equals(CryptoBox.decrypt("CEFDF5660E4D8517"))) {
            C22498.f68302 = false;
            C22498.m69372(App.m73469()).init();
        }
        f68102.remove(this.f68108);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̙̖̖̖  reason: not valid java name and contains not printable characters */
    public void m72761() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C22397 r3 : this.f68105.m72719()) {
            if (r3.m72721() == 0) {
                arrayList.add(r3);
            } else {
                arrayList2.add(r3);
            }
        }
        m69409(arrayList, new C22448(this, arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public void m69409(List<C22397> list, AbstractC22380<String> r13) {
        System.currentTimeMillis();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(list.size());
        for (C22397 r0 : list) {
            newFixedThreadPool.execute(new RunnableC22453(this, r0, r13, newFixedThreadPool, atomicInteger, list));
        }
        newFixedThreadPool.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    public C22396 m72763(String str) {
        String[] split;
        String str2 = m72760(str);
        if (str2 == null) {
            return null;
        }
        try {
            str2 = new C22411(CryptoBox.decrypt("1D186817FF6E4F9594857239CC26E52C")).decrypt(str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        C22396 r0 = new C22396();
        for (String str3 : str2.split("\n")) {
            if (str3.startsWith(CryptoBox.decrypt("0C0285679C042A08"))) {
                String[] split2 = str3.split(CryptoBox.decrypt("070250D9A74ACCE8"));
                if (split2.length == 2) {
                    C22397 r5 = new C22397();
                    r5.setHost(split2[0]);
                    r5.m72720(Integer.parseInt(split2[1]));
                    r0.m72719().add(r5);
                }
            }
        }
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* renamed from: ̖̗̗  reason: not valid java name and contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m72760(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            r3.<init>(r8)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.net.URLConnection r8 = r3.openConnection()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.lang.String r3 = "5AC33705718F0C53EC2EA497AC029F72"
            java.lang.String r3 = rxc.internal.operators.CryptoBox.decrypt(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r4 = "27895E8863E851F293BE90E15D4E6FD1091E1701CC5FCC563333396A4035ED2311BAF4326725EF6EB0A1268DB4943926C9449EEA750C6DF96351F450453CBF113874785DA92F0142718A8A0BED6C0463BC068B08B73D74A2A25226F4EADD07FA5BBFF98B69D40990DE414C0865923E1336B47F80DE6FB922DF55A684D96E7D4E"
            java.lang.String r4 = rxc.internal.operators.CryptoBox.decrypt(r4)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r8.setRequestProperty(r3, r4)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r3 = "DFF1B0DC9C8CD756"
            java.lang.String r3 = rxc.internal.operators.CryptoBox.decrypt(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r8.setRequestMethod(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r3 = 5000(0x1388, float:7.006E-42)
            r8.setConnectTimeout(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r8.setReadTimeout(r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.io.InputStream r5 = r8.getInputStream()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            r4.<init>()     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
        L41:
            java.lang.String r5 = r3.readLine()     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            if (r5 == 0) goto L50
            r4.append(r5)     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            r5 = 10
            r4.append(r5)     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            goto L41
        L50:
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            int r4 = r4.length()     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            int r4 = r4 - r2
            java.lang.String r0 = r5.substring(r1, r4)     // Catch: java.lang.Exception -> L6a java.lang.Throwable -> L88
            java.io.Closeable[] r2 = new java.io.Closeable[r2]
            r2[r1] = r3
            cd.C22407.m69548(r2)
            if (r8 == 0) goto L69
            r8.disconnect()
        L69:
            return r0
        L6a:
            r4 = move-exception
            goto L78
        L6c:
            r3 = move-exception
            goto L8c
        L6e:
            r4 = move-exception
            r3 = r0
            goto L78
        L71:
            r8 = move-exception
            r3 = r8
            r8 = r0
            goto L8c
        L75:
            r4 = move-exception
            r8 = r0
            r3 = r8
        L78:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L88
            java.io.Closeable[] r2 = new java.io.Closeable[r2]
            r2[r1] = r3
            cd.C22407.m69548(r2)
            if (r8 == 0) goto L87
            r8.disconnect()
        L87:
            return r0
        L88:
            r0 = move-exception
            r6 = r3
            r3 = r0
            r0 = r6
        L8c:
            java.io.Closeable[] r2 = new java.io.Closeable[r2]
            r2[r1] = r0
            cd.C22407.m69548(r2)
            if (r8 == 0) goto L98
            r8.disconnect()
        L98:
            throw r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22450.m72760(java.lang.String):java.lang.String");
    }
}
