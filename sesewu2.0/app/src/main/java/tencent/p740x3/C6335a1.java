package tencent.p740x3;

import android.util.Log;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6359c1;

/* renamed from: tencent.x3.a1 */
/* loaded from: classes.dex */
public final class C6335a1 {

    /* renamed from: c */
    public static final Integer f24112c = 50;

    /* renamed from: a */
    public String f24113a;

    /* renamed from: b */
    public LinkedHashMap<String, List<String>> f24114b = new LinkedHashMap<>();

    /* renamed from: tencent.x3.a1$a */
    /* loaded from: classes.dex */
    public class C6336a implements AbstractC6418g2<List<C6359c1>> {
        public C6336a(C6335a1 a1Var) {
        }

        @Override // tencent.p740x3.AbstractC6418g2
        /* renamed from: a */
        public final AbstractC6380d2<List<C6359c1>> mo1469a(int i) {
            return new C6363c2(new C6359c1.C6360a());
        }
    }

    /* renamed from: tencent.x3.a1$b */
    /* loaded from: classes.dex */
    public class C6337b implements AbstractC6418g2<List<C6359c1>> {
        public C6337b(C6335a1 a1Var) {
        }

        @Override // tencent.p740x3.AbstractC6418g2
        /* renamed from: a */
        public final AbstractC6380d2<List<C6359c1>> mo1469a(int i) {
            return new C6363c2(new C6359c1.C6360a());
        }
    }

    public C6335a1(String str) {
        this.f24113a = outline.m3662D(str, "Main");
    }

    /* renamed from: e */
    public static void m1617e(String str) {
        C5708a.m2895g();
        String str2 = "Deleting Index File for " + str + " file name:" + C6431h0.f24264a.getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        File fileStreamPath = C6431h0.f24264a.getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        if (fileStreamPath.exists()) {
            fileStreamPath.delete();
        }
    }

    /* renamed from: f */
    public static String m1616f(String str) {
        return ".YFlurrySenderIndex.info.".concat(String.valueOf(str));
    }

    /* renamed from: a */
    public final synchronized List<String> m1621a(String str) {
        ArrayList arrayList;
        Throwable th;
        DataInputStream dataInputStream;
        int readUnsignedShort;
        C5708a.m2895g();
        String str2 = "Reading Index File for " + str + " file name:" + C6431h0.f24264a.getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        File fileStreamPath = C6431h0.f24264a.getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        ArrayList arrayList2 = null;
        DataInputStream dataInputStream2 = null;
        if (fileStreamPath.exists()) {
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    readUnsignedShort = dataInputStream.readUnsignedShort();
                } catch (Throwable th2) {
                    th = th2;
                    arrayList = null;
                }
            } catch (Throwable th3) {
                th = th3;
                arrayList = null;
            }
            if (readUnsignedShort == 0) {
                C5708a.m2891i(dataInputStream);
                return null;
            }
            arrayList = new ArrayList(readUnsignedShort);
            for (int i = 0; i < readUnsignedShort; i++) {
                try {
                    byte[] bArr = new byte[dataInputStream.readUnsignedShort()];
                    dataInputStream.readFully(bArr);
                    arrayList.add(new String(bArr));
                } catch (Throwable th4) {
                    th = th4;
                    dataInputStream2 = dataInputStream;
                    Log.getStackTraceString(th);
                    C5708a.m2891i(dataInputStream2);
                    arrayList2 = arrayList;
                    return arrayList2;
                }
            }
            dataInputStream.readUnsignedShort();
            C5708a.m2891i(dataInputStream);
            arrayList2 = arrayList;
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:4:0x0041, B:6:0x0047, B:14:0x006d, B:29:0x0092, B:31:0x0097, B:37:0x00a2, B:38:0x00a5), top: B:43:0x0001 }] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void m1620b(java.lang.String r5, java.util.List<java.lang.String> r6, java.lang.String r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            tencent.p676v1.C5708a.m2895g()     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "Saving Index File for "
            r0.<init>(r1)     // Catch: java.lang.Throwable -> La6
            r0.append(r5)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = " file name:"
            r0.append(r1)     // Catch: java.lang.Throwable -> La6
            android.content.Context r1 = tencent.p740x3.C6431h0.f24264a     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = m1616f(r5)     // Catch: java.lang.Throwable -> La6
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch: java.lang.Throwable -> La6
            r0.append(r1)     // Catch: java.lang.Throwable -> La6
            r0.toString()     // Catch: java.lang.Throwable -> La6
            android.content.Context r0 = tencent.p740x3.C6431h0.f24264a     // Catch: java.lang.Throwable -> La6
            java.lang.String r5 = m1616f(r5)     // Catch: java.lang.Throwable -> La6
            java.io.File r5 = r0.getFileStreamPath(r5)     // Catch: java.lang.Throwable -> La6
            tencent.x3.a1$b r0 = new tencent.x3.a1$b     // Catch: java.lang.Throwable -> La6
            r0.<init>(r4)     // Catch: java.lang.Throwable -> La6
            tencent.x3.f2 r1 = new tencent.x3.f2     // Catch: java.lang.Throwable -> La6
            r2 = 1
            r1.<init>(r7, r2, r0)     // Catch: java.lang.Throwable -> La6
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La6
            r7.<init>()     // Catch: java.lang.Throwable -> La6
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> La6
        L41:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L56
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La6
            tencent.x3.c1 r3 = new tencent.x3.c1     // Catch: java.lang.Throwable -> La6
            r3.<init>(r0)     // Catch: java.lang.Throwable -> La6
            r7.add(r3)     // Catch: java.lang.Throwable -> La6
            goto L41
        L56:
            r6 = 0
            boolean r0 = tencent.p740x3.C6462j2.m1585a(r5)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            if (r0 == 0) goto L7f
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L7a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L7a
            r1.mo1468a(r3, r7)     // Catch: java.lang.Throwable -> L76
            tencent.p676v1.C5708a.m2891i(r3)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L74
            tencent.p676v1.C5708a.m2891i(r0)     // Catch: java.lang.Throwable -> La6
            r2 = 0
            goto L95
        L72:
            r5 = move-exception
            goto La2
        L74:
            r6 = move-exception
            goto L8c
        L76:
            r6 = move-exception
            r7 = r6
            r6 = r3
            goto L7b
        L7a:
            r7 = move-exception
        L7b:
            tencent.p676v1.C5708a.m2891i(r6)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L74
            throw r7     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L74
        L7f:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            java.lang.String r0 = "Cannot create parent directory!"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            throw r7     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
        L87:
            r5 = move-exception
            goto La1
        L89:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L8c:
            r5.getName()     // Catch: java.lang.Throwable -> L9f
            android.util.Log.getStackTraceString(r6)     // Catch: java.lang.Throwable -> L9f
            tencent.p676v1.C5708a.m2891i(r0)     // Catch: java.lang.Throwable -> La6
        L95:
            if (r2 == 0) goto L9d
            r5.getName()     // Catch: java.lang.Throwable -> La6
            r5.delete()     // Catch: java.lang.Throwable -> La6
        L9d:
            monitor-exit(r4)
            return
        L9f:
            r5 = move-exception
            r6 = r0
        La1:
            r0 = r6
        La2:
            tencent.p676v1.C5708a.m2891i(r0)     // Catch: java.lang.Throwable -> La6
            throw r5     // Catch: java.lang.Throwable -> La6
        La6:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6335a1.m1620b(java.lang.String, java.util.List, java.lang.String):void");
    }

    /* renamed from: c */
    public final boolean m1619c(String str, String str2) {
        boolean z;
        List<String> list = this.f24114b.get(str2);
        if (list != null) {
            C6672z0.m1470b(str).m1602c();
            z = list.remove(str);
        } else {
            z = false;
        }
        if (list == null || list.isEmpty()) {
            synchronized (this) {
                C5708a.m2895g();
                File fileStreamPath = C6431h0.f24264a.getFileStreamPath(m1616f(str2));
                List<String> g = m1615g(str2);
                if (g != null && !g.isEmpty()) {
                    g.size();
                    for (String str3 : g) {
                        C6672z0.m1470b(str3).m1602c();
                        "discardOutdatedBlocksForDataKey: removed block = ".concat(String.valueOf(str3));
                    }
                }
                this.f24114b.remove(str2);
                if (fileStreamPath != null) {
                    fileStreamPath.delete();
                }
                m1618d();
            }
        } else {
            this.f24114b.put(str2, list);
            m1620b(str2, list, ".YFlurrySenderIndex.info.");
        }
        return z;
    }

    /* renamed from: d */
    public final synchronized void m1618d() {
        LinkedList linkedList = new LinkedList(this.f24114b.keySet());
        File fileStreamPath = C6431h0.f24264a.getFileStreamPath(m1616f(this.f24113a));
        if (fileStreamPath != null) {
            fileStreamPath.delete();
        }
        if (!linkedList.isEmpty()) {
            String str = this.f24113a;
            m1620b(str, linkedList, str);
        }
    }

    /* renamed from: g */
    public final List<String> m1615g(String str) {
        List<String> list = this.f24114b.get(str);
        if (list == null) {
            return Collections.emptyList();
        }
        return new ArrayList(list);
    }
}
