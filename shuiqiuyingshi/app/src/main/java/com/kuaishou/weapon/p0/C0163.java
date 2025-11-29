package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.kuaishou.weapon.p0.ʾ */
/* loaded from: classes6.dex */
public class C0163 {

    /* renamed from: ʿ */
    public static C0163 f351 = null;

    /* renamed from: ˆ */
    public static final int f352 = 3;

    /* renamed from: ˈ */
    public static final String f353 = "1";

    /* renamed from: ʻ */
    public volatile boolean f354 = false;

    /* renamed from: ʼ */
    public C0161 f355;

    /* renamed from: ʽ */
    public Context f356;

    /* renamed from: ʾ */
    public C0171 f357;

    /* renamed from: com.kuaishou.weapon.p0.ʾ$ʻ */
    /* loaded from: classes6.dex */
    public class RunnableC0164 implements Runnable {

        /* renamed from: ʻ */
        public final /* synthetic */ String f358;

        /* renamed from: com.kuaishou.weapon.p0.ʾ$ʻ$ʻ */
        /* loaded from: classes6.dex */
        public class C0165 extends TimerTask {

            /* renamed from: ʻ */
            public final /* synthetic */ C0167 f360;

            /* renamed from: ʼ */
            public final /* synthetic */ C0169 f361;

            public C0165(C0167 c0167, C0169 c0169) {
                RunnableC0164.this = r1;
                this.f360 = c0167;
                this.f361 = c0169;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.f360.m1832(RunnableC0164.this.f358);
                C0163.this.f357.m1849(RunnableC0164.this.f358);
                File file = new File(this.f361.f378);
                if (file.exists()) {
                    file.delete();
                }
            }
        }

        public RunnableC0164(String str) {
            C0163.this = r1;
            this.f358 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0167 m1822;
            try {
                if (TextUtils.isEmpty(this.f358) || (m1822 = C0167.m1822(C0163.this.f356.getApplicationContext(), true)) == null) {
                    return;
                }
                C0169 m1828 = m1822.m1828(this.f358);
                if (m1828 == null) {
                    C0169 m1851 = C0163.this.f357.m1851(this.f358);
                    if (m1851 == null) {
                        return;
                    }
                    C0163.this.m1812(this.f358, m1851.f378);
                    return;
                }
                new Timer().schedule(new C0165(m1822, m1828), TTAdConstant.AD_MAX_EVENT_TIME);
                m1822.m1832(this.f358);
                C0163.this.f357.m1849(this.f358);
                File file = new File(m1828.f378);
                if (!file.exists()) {
                    return;
                }
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public C0163(Context context) {
        this.f356 = context;
        this.f355 = C0161.m1793(context);
        this.f357 = C0171.m1843(context);
    }

    /* renamed from: ʻ */
    public static synchronized C0163 m1806(Context context) {
        C0163 c0163;
        synchronized (C0163.class) {
            try {
                if (f351 == null) {
                    f351 = new C0163(context);
                }
                c0163 = f351;
            } catch (Exception unused) {
                return null;
            }
        }
        return c0163;
    }

    /* renamed from: ʻ */
    private synchronized boolean m1807(int i, String str, String str2, boolean z, PackageInfo packageInfo) {
        if (z) {
            if (this.f357.m1850(i) != 1) {
                return false;
            }
        }
        C0169 m1847 = this.f357.m1847(i);
        if (m1847 == null) {
            this.f357.m1853(i, -1);
            HashMap hashMap = new HashMap();
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            hashMap.put("pk", sb.toString());
            hashMap.put("pv", str);
            hashMap.put("e", C0102.f85);
            C0204.m2170(this.f356, "1002001", hashMap);
            return false;
        } else if (!C0154.m1775(new File(m1847.f378))) {
            this.f357.m1853(i, -1);
            HashMap hashMap2 = new HashMap();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            hashMap2.put("pk", sb2.toString());
            hashMap2.put("pv", str);
            hashMap2.put("e", C0102.f86);
            hashMap2.put(C0171.f406, "CBH");
            C0204.m2170(this.f356, "1002001", hashMap2);
            return false;
        } else {
            if (packageInfo != null) {
                m1847.f391 = packageInfo;
            }
            C0167 m1822 = C0167.m1822(this.f356.getApplicationContext(), true);
            if (m1822.m1830(m1847, false)) {
                C0169 m1831 = m1822.m1831(m1847.f378);
                m1831.f375 = 1;
                m1831.f389 = 1;
                this.f357.m1846(m1831);
                return true;
            }
            this.f357.m1853(i, -1);
            m1822.m1833(m1847.f378);
            HashMap hashMap3 = new HashMap();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i);
            hashMap3.put("pk", sb3.toString());
            hashMap3.put("pv", str);
            hashMap3.put("e", C0102.f87);
            hashMap3.put(C0171.f406, "CBH");
            C0204.m2170(this.f356, "1002001", hashMap3);
            return false;
        }
    }

    /* renamed from: ʾ */
    public static void m1809() {
        try {
            C0161 m1792 = C0161.m1792();
            if (m1792 == null) {
                return;
            }
            m1792.m1801("W_S_V", "1");
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʻ */
    public void m1810() {
        m1809();
        m1815();
    }

    /* renamed from: ʻ */
    public void m1811(String str) {
        try {
            C0129.m1680().m1681(new RunnableC0164(str));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ */
    public void m1812(String str, String str2) {
        this.f357.m1849(str);
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: ʻ */
    public synchronized boolean m1813(int i, String str, PackageInfo packageInfo) {
        return m1807(i, str, null, false, packageInfo);
    }

    /* renamed from: ʻ */
    public boolean m1814(C0169 c0169, String str, String str2) {
        C0169 c01692;
        C0167 m1822;
        HashMap hashMap;
        String str3;
        if (c0169 == null) {
            hashMap = new HashMap();
            str3 = C0102.f91;
        } else {
            File file = new File(c0169.f378);
            if (C0154.m1775(file)) {
                try {
                    if (!this.f357.m1858(c0169.f374)) {
                        this.f357.m1846(c0169);
                    }
                    m1822 = C0167.m1822(this.f356.getApplicationContext(), true);
                    this.f357.m1845(c0169.f374, 1);
                    m1816(c0169.f376);
                } catch (Throwable unused) {
                    c01692 = c0169;
                }
                if (!m1822.m1830(c0169, true)) {
                    file.delete();
                    m1807(c0169.f374, c0169.f377, null, true, null);
                    this.f357.m1845(c0169.f374, 0);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("e", C0102.f94);
                    hashMap2.put(C0171.f406, "CBH");
                    hashMap2.put("apk", c0169.toString());
                    C0204.m2170(this.f356, "1002001", hashMap2);
                    return false;
                }
                c01692 = m1822.m1831(c0169.f378);
                if (c01692 == null) {
                    try {
                        this.f357.m1845(c01692.f374, 0);
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("e", C0102.f92);
                        hashMap3.put(C0171.f406, "CBH");
                        C0204.m2170(this.f356, "1002001", hashMap3);
                        return false;
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    C0169 m1847 = this.f357.m1847(c01692.f374);
                    File file2 = null;
                    if (m1847 != null && !m1847.f377.equals(c01692.f377)) {
                        file2 = new File(m1847.f378);
                    }
                    c01692.f375 = 1;
                    c01692.f389 = 1;
                    if (this.f357.m1846(c01692) > 0 && file2 != null && file2.exists()) {
                        file2.delete();
                    }
                    this.f357.m1845(c01692.f374, 0);
                    return true;
                } catch (Throwable unused3) {
                    return false;
                }
            }
            hashMap = new HashMap();
            str3 = C0102.f93;
        }
        hashMap.put("e", str3);
        hashMap.put(C0171.f406, "CBH");
        C0204.m2170(this.f356, "1002001", hashMap);
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:25:0x007c
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:82)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:48)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:40)
        */
    /* renamed from: ʼ */
    public synchronized void m1815() {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.f354     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L7
            monitor-exit(r5)
            return
        L7:
            r0 = 1
            r5.f354 = r0     // Catch: java.lang.Throwable -> L95
            com.kuaishou.weapon.p0.ˈ r1 = r5.f357     // Catch: java.lang.Throwable -> L95
            java.util.List r1 = r1.m1852()     // Catch: java.lang.Throwable -> L95
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L95
        L14:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L63
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L95
            com.kuaishou.weapon.p0.ˆ r2 = (com.kuaishou.weapon.p0.C0169) r2     // Catch: java.lang.Throwable -> L95
            r3 = 0
            android.content.Context r4 = r5.f356     // Catch: java.lang.Throwable -> L2c
            java.io.File r4 = r4.getFilesDir()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = r4.getCanonicalPath()     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L2c:
        L2d:
            if (r3 == 0) goto L14
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r4.<init>()     // Catch: java.lang.Throwable -> L95
            r4.append(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.String r3 = "/."
            r4.append(r3)     // Catch: java.lang.Throwable -> L95
            int r3 = r2.f374     // Catch: java.lang.Throwable -> L95
            r4.append(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L95
            r2.f386 = r3     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r3.<init>()     // Catch: java.lang.Throwable -> L95
            java.lang.String r4 = r2.f386     // Catch: java.lang.Throwable -> L95
            r3.append(r4)     // Catch: java.lang.Throwable -> L95
            java.lang.String r4 = "/lib"
            r3.append(r4)     // Catch: java.lang.Throwable -> L95
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L95
            com.kuaishou.weapon.p0.C0154.m1778(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = r2.f386     // Catch: java.lang.Throwable -> L95
            com.kuaishou.weapon.p0.C0154.m1780(r2)     // Catch: java.lang.Throwable -> L95
            goto L14
        L63:
            com.kuaishou.weapon.p0.ˈ r1 = r5.f357     // Catch: java.lang.Throwable -> L95
            r1.m1848()     // Catch: java.lang.Throwable -> L95
            com.kuaishou.weapon.p0.ʽﹶ r1 = r5.f355     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = "wiipaot"
            boolean r1 = r1.m1799(r2)     // Catch: java.lang.Throwable -> L95
            if (r1 != 0) goto L7f
            com.kuaishou.weapon.p0.ʽﹶ r1 = r5.f355     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = "wiipaot"
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L95
            r1.m1798(r2, r3, r0)     // Catch: java.lang.Throwable -> L95
            goto L84
        L7c:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L7f:
            com.kuaishou.weapon.p0.ˈ r1 = r5.f357     // Catch: java.lang.Throwable -> L95
            r1.m1854()     // Catch: java.lang.Throwable -> L95
        L84:
            com.kuaishou.weapon.p0.ʽˆ r1 = com.kuaishou.weapon.p0.C0129.m1680()     // Catch: java.lang.Throwable -> L95
            com.kuaishou.weapon.p0.ˉ r2 = new com.kuaishou.weapon.p0.ˉ     // Catch: java.lang.Throwable -> L95
            android.content.Context r3 = r5.f356     // Catch: java.lang.Throwable -> L95
            r4 = 0
            r2.<init>(r3, r0, r4)     // Catch: java.lang.Throwable -> L95
            r1.m1681(r2)     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)
            return
        L95:
            monitor-exit(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.C0163.m1815():void");
    }

    /* renamed from: ʼ */
    public void m1816(String str) {
        C0167 m1826;
        try {
            if (TextUtils.isEmpty(str) || (m1826 = C0167.m1826()) == null) {
                return;
            }
            m1826.m1832(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʽ */
    public void m1817() {
        for (C0169 c0169 : this.f357.m1852()) {
            C0167 m1826 = C0167.m1826();
            if ((m1826 != null ? m1826.m1828(c0169.f376) : null) == null) {
                m1813(c0169.f374, c0169.f377, (PackageInfo) null);
            }
        }
    }
}
