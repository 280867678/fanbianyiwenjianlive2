package com.tencent.bugly.crashreport.crash;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.C12198b;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.AbstractC12282o;
import com.tencent.bugly.proguard.C12255ak;
import com.tencent.bugly.proguard.C12257am;
import com.tencent.bugly.proguard.C12258an;
import com.tencent.bugly.proguard.C12283p;
import com.tencent.bugly.proguard.C12286r;
import com.tencent.bugly.proguard.C12289u;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.tencent.bugly.crashreport.crash.b */
/* loaded from: classes5.dex */
public final class C12229b {

    /* renamed from: a */
    private static int f41593a;

    /* renamed from: b */
    private Context f41594b;

    /* renamed from: c */
    private C12289u f41595c;

    /* renamed from: d */
    private C12283p f41596d;

    /* renamed from: e */
    private C12216a f41597e;

    /* renamed from: f */
    private AbstractC12282o f41598f;

    /* renamed from: g */
    private BuglyStrategy.C12196a f41599g;

    public C12229b(int i, Context context, C12289u uVar, C12283p pVar, C12216a aVar, BuglyStrategy.C12196a aVar2, AbstractC12282o oVar) {
        f41593a = i;
        this.f41594b = context;
        this.f41595c = uVar;
        this.f41596d = pVar;
        this.f41597e = aVar;
        this.f41599g = aVar2;
        this.f41598f = oVar;
    }

    /* renamed from: a */
    private static List<C12220a> m30870a(List<C12220a> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (C12220a aVar : list) {
            if (aVar.f41559d && aVar.f41557b <= currentTimeMillis - 86400000) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private CrashDetailBean m30868a(List<C12220a> list, CrashDetailBean crashDetailBean) {
        List<CrashDetailBean> b;
        String[] split;
        if (list == null || list.size() == 0) {
            return crashDetailBean;
        }
        CrashDetailBean crashDetailBean2 = null;
        ArrayList arrayList = new ArrayList(10);
        for (C12220a aVar : list) {
            if (aVar.f41560e) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.size() > 0 && (b = m30863b(arrayList)) != null && b.size() > 0) {
            Collections.sort(b);
            CrashDetailBean crashDetailBean3 = null;
            for (int i = 0; i < b.size(); i++) {
                CrashDetailBean crashDetailBean4 = b.get(i);
                if (i == 0) {
                    crashDetailBean3 = crashDetailBean4;
                } else if (!(crashDetailBean4.f41548s == null || (split = crashDetailBean4.f41548s.split("\n")) == null)) {
                    for (String str : split) {
                        if (!crashDetailBean3.f41548s.contains(str)) {
                            crashDetailBean3.f41549t++;
                            crashDetailBean3.f41548s += str + "\n";
                        }
                    }
                }
            }
            crashDetailBean2 = crashDetailBean3;
        }
        if (crashDetailBean2 == null) {
            crashDetailBean.f41539j = true;
            crashDetailBean.f41549t = 0;
            crashDetailBean.f41548s = "";
            crashDetailBean2 = crashDetailBean;
        }
        for (C12220a aVar2 : list) {
            if (!aVar2.f41560e && !aVar2.f41559d) {
                String str2 = crashDetailBean2.f41548s;
                StringBuilder sb = new StringBuilder();
                sb.append(aVar2.f41557b);
                if (!str2.contains(sb.toString())) {
                    crashDetailBean2.f41549t++;
                    crashDetailBean2.f41548s += aVar2.f41557b + "\n";
                }
            }
        }
        if (crashDetailBean2.f41547r != crashDetailBean.f41547r) {
            String str3 = crashDetailBean2.f41548s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f41547r);
            if (!str3.contains(sb2.toString())) {
                crashDetailBean2.f41549t++;
                crashDetailBean2.f41548s += crashDetailBean.f41547r + "\n";
            }
        }
        return crashDetailBean2;
    }

    /* renamed from: a */
    public final boolean m30874a(CrashDetailBean crashDetailBean) {
        return m30864b(crashDetailBean);
    }

    /* renamed from: b */
    public final boolean m30864b(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return true;
        }
        if (C12231c.f41615n != null && !C12231c.f41615n.isEmpty()) {
            C12296x.m30571c("Crash filter for crash stack is: %s", C12231c.f41615n);
            if (crashDetailBean.f41546q.contains(C12231c.f41615n)) {
                C12296x.m30570d("This crash contains the filter string set. It will not be record and upload.", new Object[0]);
                return true;
            }
        }
        if (C12231c.f41616o != null && !C12231c.f41616o.isEmpty()) {
            C12296x.m30571c("Crash regular filter for crash stack is: %s", C12231c.f41616o);
            if (Pattern.compile(C12231c.f41616o).matcher(crashDetailBean.f41546q).find()) {
                C12296x.m30570d("This crash matches the regular filter string set. It will not be record and upload.", new Object[0]);
                return true;
            }
        }
        if (crashDetailBean.f41531b != 2) {
            C12286r rVar = new C12286r();
            rVar.f41898b = 1;
            rVar.f41899c = crashDetailBean.f41506A;
            rVar.f41900d = crashDetailBean.f41507B;
            rVar.f41901e = crashDetailBean.f41547r;
            this.f41596d.m30637b(1);
            this.f41596d.m30645a(rVar);
            C12296x.m30573b("[crash] a crash occur, handling...", new Object[0]);
        } else {
            C12296x.m30573b("[crash] a caught exception occur, handling...", new Object[0]);
        }
        List<C12220a> b = m30866b();
        ArrayList arrayList = null;
        if (b != null && b.size() > 0) {
            arrayList = new ArrayList(10);
            ArrayList arrayList2 = new ArrayList(10);
            arrayList.addAll(m30870a(b));
            b.removeAll(arrayList);
            if (b.size() > 20) {
                StringBuilder sb = new StringBuilder();
                sb.append("_id in ");
                sb.append("(");
                sb.append("SELECT _id");
                sb.append(" FROM t_cr");
                sb.append(" order by _id");
                sb.append(" limit 5");
                sb.append(")");
                String sb2 = sb.toString();
                sb.setLength(0);
                try {
                    C12296x.m30571c("deleted first record %s data %d", "t_cr", Integer.valueOf(C12283p.m30661a().m30641a("t_cr", sb2, (String[]) null, (AbstractC12282o) null, true)));
                } catch (Throwable th) {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                }
            }
            if (!C12198b.f41323c && C12231c.f41605d) {
                boolean z = false;
                for (C12220a aVar : b) {
                    if (crashDetailBean.f41550u.equals(aVar.f41558c)) {
                        if (aVar.f41560e) {
                            z = true;
                        }
                        arrayList2.add(aVar);
                    }
                }
                if (z || arrayList2.size() >= C12231c.f41604c) {
                    C12296x.m30576a("same crash occur too much do merged!", new Object[0]);
                    CrashDetailBean a = m30868a(arrayList2, crashDetailBean);
                    for (C12220a aVar2 : arrayList2) {
                        if (aVar2.f41556a != a.f41530a) {
                            arrayList.add(aVar2);
                        }
                    }
                    m30858e(a);
                    m30861c(arrayList);
                    C12296x.m30573b("[crash] save crash success. For this device crash many times, it will not upload crashes immediately", new Object[0]);
                    return true;
                }
            }
        }
        m30858e(crashDetailBean);
        if (arrayList != null && !arrayList.isEmpty()) {
            m30861c(arrayList);
        }
        C12296x.m30573b("[crash] save crash success", new Object[0]);
        return false;
    }

    /* renamed from: a */
    public final List<CrashDetailBean> m30877a() {
        StrategyBean c = C12216a.m30917a().m30907c();
        if (c == null) {
            C12296x.m30570d("have not synced remote!", new Object[0]);
            return null;
        } else if (!c.f41471g) {
            C12296x.m30570d("Crashreport remote closed, please check your APP ID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            C12296x.m30573b("[init] WARNING! Crashreport closed by server, please check your APP ID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            return null;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long b = C12300z.m30521b();
            List<C12220a> b2 = m30866b();
            C12296x.m30571c("Size of crash list loaded from DB: %s", Integer.valueOf(b2.size()));
            if (b2 == null || b2.size() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(m30870a(b2));
            b2.removeAll(arrayList);
            Iterator<C12220a> it2 = b2.iterator();
            while (it2.hasNext()) {
                C12220a next = it2.next();
                if (next.f41557b < b - C12231c.f41608g) {
                    it2.remove();
                    arrayList.add(next);
                } else if (next.f41559d) {
                    if (next.f41557b >= currentTimeMillis - 86400000) {
                        it2.remove();
                    } else if (!next.f41560e) {
                        it2.remove();
                        arrayList.add(next);
                    }
                } else if (next.f41561f >= 3 && next.f41557b < currentTimeMillis - 86400000) {
                    it2.remove();
                    arrayList.add(next);
                }
            }
            if (arrayList.size() > 0) {
                m30861c(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            List<CrashDetailBean> b3 = m30863b(b2);
            if (b3 != null && b3.size() > 0) {
                String str = C12213a.m30989b().f41444k;
                Iterator<CrashDetailBean> it3 = b3.iterator();
                while (it3.hasNext()) {
                    CrashDetailBean next2 = it3.next();
                    if (!str.equals(next2.f41535f)) {
                        it3.remove();
                        arrayList2.add(next2);
                    }
                }
            }
            if (arrayList2.size() > 0) {
                m30859d(arrayList2);
            }
            return b3;
        }
    }

    /* renamed from: c */
    public final void m30862c(CrashDetailBean crashDetailBean) {
        int i = crashDetailBean.f41531b;
        if (i != 0) {
            if (i != 1) {
                if (i == 3 && !C12231c.m30856a().m30831p()) {
                    return;
                }
            } else if (!C12231c.m30856a().m30832o()) {
                return;
            }
        } else if (!C12231c.m30856a().m30832o()) {
            return;
        }
        if (this.f41598f != null) {
            C12296x.m30571c("Calling 'onCrashHandleEnd' of RQD crash listener.", new Object[0]);
            AbstractC12282o oVar = this.f41598f;
            int i2 = crashDetailBean.f41531b;
        }
    }

    /* renamed from: a */
    public final void m30873a(CrashDetailBean crashDetailBean, long j, boolean z) {
        if (C12231c.f41613l) {
            C12296x.m30576a("try to upload right now", new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(crashDetailBean);
            m30869a(arrayList, 3000L, z, crashDetailBean.f41531b == 7, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7 A[Catch: Throwable -> 0x00e9, TryCatch #0 {Throwable -> 0x00e9, blocks: (B:19:0x0041, B:21:0x0047, B:22:0x004a, B:23:0x004c, B:25:0x0053, B:26:0x0056, B:27:0x0058, B:31:0x0064, B:34:0x006e, B:38:0x0077, B:39:0x0087, B:41:0x008d, B:42:0x009d, B:44:0x00a7, B:46:0x00af, B:48:0x00b5, B:50:0x00bd, B:52:0x00c5, B:54:0x00cd, B:56:0x00d4, B:57:0x00e0), top: B:64:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af A[Catch: Throwable -> 0x00e9, TryCatch #0 {Throwable -> 0x00e9, blocks: (B:19:0x0041, B:21:0x0047, B:22:0x004a, B:23:0x004c, B:25:0x0053, B:26:0x0056, B:27:0x0058, B:31:0x0064, B:34:0x006e, B:38:0x0077, B:39:0x0087, B:41:0x008d, B:42:0x009d, B:44:0x00a7, B:46:0x00af, B:48:0x00b5, B:50:0x00bd, B:52:0x00c5, B:54:0x00cd, B:56:0x00d4, B:57:0x00e0), top: B:64:0x0041 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m30869a(final java.util.List<com.tencent.bugly.crashreport.crash.CrashDetailBean> r15, long r16, boolean r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.C12229b.m30869a(java.util.List, long, boolean, boolean, boolean):void");
    }

    /* renamed from: a */
    public static void m30867a(boolean z, List<CrashDetailBean> list) {
        if (list != null && list.size() > 0) {
            C12296x.m30571c("up finish update state %b", Boolean.valueOf(z));
            for (CrashDetailBean crashDetailBean : list) {
                C12296x.m30571c("pre uid:%s uc:%d re:%b me:%b", crashDetailBean.f41532c, Integer.valueOf(crashDetailBean.f41541l), Boolean.valueOf(crashDetailBean.f41533d), Boolean.valueOf(crashDetailBean.f41539j));
                crashDetailBean.f41541l++;
                crashDetailBean.f41533d = z;
                C12296x.m30571c("set uid:%s uc:%d re:%b me:%b", crashDetailBean.f41532c, Integer.valueOf(crashDetailBean.f41541l), Boolean.valueOf(crashDetailBean.f41533d), Boolean.valueOf(crashDetailBean.f41539j));
            }
            for (CrashDetailBean crashDetailBean2 : list) {
                C12231c.m30856a().m30851a(crashDetailBean2);
            }
            C12296x.m30571c("update state size %d", Integer.valueOf(list.size()));
        }
        if (!z) {
            C12296x.m30573b("[crash] upload fail.", new Object[0]);
        }
    }

    /* renamed from: d */
    public final void m30860d(CrashDetailBean crashDetailBean) {
        int i;
        Map<String, String> map;
        String str;
        HashMap hashMap;
        if (crashDetailBean != null) {
            if (this.f41599g != null || this.f41598f != null) {
                try {
                    switch (crashDetailBean.f41531b) {
                        case 0:
                            if (C12231c.m30856a().m30832o()) {
                                i = 0;
                                break;
                            } else {
                                return;
                            }
                        case 1:
                            if (C12231c.m30856a().m30832o()) {
                                i = 2;
                                break;
                            } else {
                                return;
                            }
                        case 2:
                            i = 1;
                            break;
                        case 3:
                            i = 4;
                            if (!C12231c.m30856a().m30831p()) {
                                return;
                            }
                            break;
                        case 4:
                            i = 3;
                            if (!C12231c.m30856a().m30830q()) {
                                return;
                            }
                            break;
                        case 5:
                            i = 5;
                            if (!C12231c.m30856a().m30829r()) {
                                return;
                            }
                            break;
                        case 6:
                            i = 6;
                            if (!C12231c.m30856a().m30828s()) {
                                return;
                            }
                            break;
                        case 7:
                            i = 7;
                            break;
                        default:
                            return;
                    }
                    int i2 = crashDetailBean.f41531b;
                    String str2 = crashDetailBean.f41543n;
                    String str3 = crashDetailBean.f41545p;
                    String str4 = crashDetailBean.f41546q;
                    long j = crashDetailBean.f41547r;
                    byte[] bArr = null;
                    if (this.f41598f != null) {
                        C12296x.m30571c("Calling 'onCrashHandleStart' of RQD crash listener.", new Object[0]);
                        AbstractC12282o oVar = this.f41598f;
                        C12296x.m30571c("Calling 'getCrashExtraMessage' of RQD crash listener.", new Object[0]);
                        String b = this.f41598f.m30663b();
                        if (b != null) {
                            hashMap = new HashMap(1);
                            hashMap.put("userData", b);
                        } else {
                            hashMap = null;
                        }
                        map = hashMap;
                    } else if (this.f41599g != null) {
                        C12296x.m30571c("Calling 'onCrashHandleStart' of Bugly crash listener.", new Object[0]);
                        map = this.f41599g.onCrashHandleStart(i, crashDetailBean.f41543n, crashDetailBean.f41544o, crashDetailBean.f41546q);
                    } else {
                        map = null;
                    }
                    if (map != null && map.size() > 0) {
                        crashDetailBean.f41520O = new LinkedHashMap(map.size());
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            if (!C12300z.m30532a(entry.getKey())) {
                                String key = entry.getKey();
                                if (key.length() > 100) {
                                    key = key.substring(0, 100);
                                    C12296x.m30570d("setted key length is over limit %d substring to %s", 100, key);
                                }
                                if (C12300z.m30532a(entry.getValue()) || entry.getValue().length() <= 30000) {
                                    str = entry.getValue();
                                } else {
                                    str = entry.getValue().substring(entry.getValue().length() - BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
                                    C12296x.m30570d("setted %s value length is over limit %d substring", key, Integer.valueOf((int) BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH));
                                }
                                crashDetailBean.f41520O.put(key, str);
                                C12296x.m30576a("add setted key %s value size:%d", key, Integer.valueOf(str.length()));
                            }
                        }
                    }
                    C12296x.m30576a("[crash callback] start user's callback:onCrashHandleStart2GetExtraDatas()", new Object[0]);
                    if (this.f41598f != null) {
                        C12296x.m30571c("Calling 'getCrashExtraData' of RQD crash listener.", new Object[0]);
                        bArr = this.f41598f.m30664a();
                    } else if (this.f41599g != null) {
                        C12296x.m30571c("Calling 'onCrashHandleStart2GetExtraDatas' of Bugly crash listener.", new Object[0]);
                        bArr = this.f41599g.onCrashHandleStart2GetExtraDatas(i, crashDetailBean.f41543n, crashDetailBean.f41544o, crashDetailBean.f41546q);
                    }
                    crashDetailBean.f41526U = bArr;
                    if (bArr != null) {
                        if (bArr.length > 30000) {
                            C12296x.m30570d("extra bytes size %d is over limit %d will drop over part", Integer.valueOf(bArr.length), Integer.valueOf((int) BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH));
                            crashDetailBean.f41526U = Arrays.copyOf(bArr, (int) BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
                        }
                        C12296x.m30576a("add extra bytes %d ", Integer.valueOf(bArr.length));
                    }
                    if (this.f41598f != null) {
                        C12296x.m30571c("Calling 'onCrashSaving' of RQD crash listener.", new Object[0]);
                        AbstractC12282o oVar2 = this.f41598f;
                        String str5 = crashDetailBean.f41544o;
                        String str6 = crashDetailBean.f41542m;
                        String str7 = crashDetailBean.f41534e;
                        String str8 = crashDetailBean.f41532c;
                        String str9 = crashDetailBean.f41506A;
                        String str10 = crashDetailBean.f41507B;
                        if (!oVar2.m30662c()) {
                            C12296x.m30570d("Crash listener 'onCrashSaving' return 'false' thus will not handle this crash.", new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    C12296x.m30570d("crash handle callback something wrong! %s", th.getClass().getName());
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private static ContentValues m30857f(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (crashDetailBean.f41530a > 0) {
                contentValues.put(TransferTable.f7658b, Long.valueOf(crashDetailBean.f41530a));
            }
            contentValues.put("_tm", Long.valueOf(crashDetailBean.f41547r));
            contentValues.put("_s1", crashDetailBean.f41550u);
            int i = 1;
            contentValues.put("_up", Integer.valueOf(crashDetailBean.f41533d ? 1 : 0));
            if (!crashDetailBean.f41539j) {
                i = 0;
            }
            contentValues.put("_me", Integer.valueOf(i));
            contentValues.put("_uc", Integer.valueOf(crashDetailBean.f41541l));
            contentValues.put("_dt", C12300z.m30540a(crashDetailBean));
            return contentValues;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static CrashDetailBean m30875a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b));
            CrashDetailBean crashDetailBean = (CrashDetailBean) C12300z.m30522a(blob, CrashDetailBean.CREATOR);
            if (crashDetailBean != null) {
                crashDetailBean.f41530a = j;
            }
            return crashDetailBean;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: e */
    public final void m30858e(CrashDetailBean crashDetailBean) {
        ContentValues f;
        if (crashDetailBean != null && (f = m30857f(crashDetailBean)) != null) {
            long a = C12283p.m30661a().m30643a("t_cr", f, (AbstractC12282o) null, true);
            if (a >= 0) {
                C12296x.m30571c("insert %s success!", "t_cr");
                crashDetailBean.f41530a = a;
            }
        }
    }

    /* renamed from: b */
    private List<CrashDetailBean> m30863b(List<C12220a> list) {
        Throwable th;
        Cursor cursor;
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("_id in ");
        sb.append("(");
        for (C12220a aVar : list) {
            sb.append(aVar.f41556a);
            sb.append(C16737c.f52602r);
        }
        StringBuilder sb2 = sb.toString().contains(C16737c.f52602r) ? new StringBuilder(sb.substring(0, sb.lastIndexOf(C16737c.f52602r))) : sb;
        sb2.append(")");
        String sb3 = sb2.toString();
        sb2.setLength(0);
        try {
            cursor = C12283p.m30661a().m30640a("t_cr", null, sb3, null, null, true);
            if (cursor == null) {
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                sb2.append("_id in ");
                sb2.append("(");
                int i = 0;
                while (cursor.moveToNext()) {
                    CrashDetailBean a = m30875a(cursor);
                    if (a != null) {
                        arrayList.add(a);
                    } else {
                        sb2.append(cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b)));
                        sb2.append(C16737c.f52602r);
                        i++;
                    }
                }
                if (sb2.toString().contains(C16737c.f52602r)) {
                    sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf(C16737c.f52602r)));
                }
                sb2.append(")");
                String sb4 = sb2.toString();
                if (i > 0) {
                    C12296x.m30570d("deleted %s illegal data %d", "t_cr", Integer.valueOf(C12283p.m30661a().m30641a("t_cr", sb4, (String[]) null, (AbstractC12282o) null, true)));
                }
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    /* renamed from: b */
    private static C12220a m30865b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C12220a aVar = new C12220a();
            aVar.f41556a = cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b));
            aVar.f41557b = cursor.getLong(cursor.getColumnIndex("_tm"));
            aVar.f41558c = cursor.getString(cursor.getColumnIndex("_s1"));
            boolean z = false;
            aVar.f41559d = cursor.getInt(cursor.getColumnIndex("_up")) == 1;
            if (cursor.getInt(cursor.getColumnIndex("_me")) == 1) {
                z = true;
            }
            aVar.f41560e = z;
            aVar.f41561f = cursor.getInt(cursor.getColumnIndex("_uc"));
            return aVar;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    private List<C12220a> m30866b() {
        Throwable th;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor a = C12283p.m30661a().m30640a("t_cr", new String[]{TransferTable.f7658b, "_tm", "_s1", "_up", "_me", "_uc"}, null, null, null, true);
            if (a == null) {
                if (a != null) {
                    a.close();
                }
                return null;
            }
            try {
                if (a.getCount() <= 0) {
                    if (a != null) {
                        a.close();
                    }
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("_id in ");
                sb.append("(");
                int i = 0;
                while (a.moveToNext()) {
                    C12220a b = m30865b(a);
                    if (b != null) {
                        arrayList.add(b);
                    } else {
                        sb.append(a.getLong(a.getColumnIndex(TransferTable.f7658b)));
                        sb.append(C16737c.f52602r);
                        i++;
                    }
                }
                if (sb.toString().contains(C16737c.f52602r)) {
                    sb = new StringBuilder(sb.substring(0, sb.lastIndexOf(C16737c.f52602r)));
                }
                sb.append(")");
                String sb2 = sb.toString();
                sb.setLength(0);
                if (i > 0) {
                    C12296x.m30570d("deleted %s illegal data %d", "t_cr", Integer.valueOf(C12283p.m30661a().m30641a("t_cr", sb2, (String[]) null, (AbstractC12282o) null, true)));
                }
                if (a != null) {
                    a.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = a;
                try {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                } catch (Throwable th3) {
                    Cursor cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: c */
    private static void m30861c(List<C12220a> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("_id in ");
            sb.append("(");
            for (C12220a aVar : list) {
                sb.append(aVar.f41556a);
                sb.append(C16737c.f52602r);
            }
            StringBuilder sb2 = new StringBuilder(sb.substring(0, sb.lastIndexOf(C16737c.f52602r)));
            sb2.append(")");
            String sb3 = sb2.toString();
            sb2.setLength(0);
            try {
                C12296x.m30571c("deleted %s data %d", "t_cr", Integer.valueOf(C12283p.m30661a().m30641a("t_cr", sb3, (String[]) null, (AbstractC12282o) null, true)));
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: d */
    private static void m30859d(List<CrashDetailBean> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (CrashDetailBean crashDetailBean : list) {
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(crashDetailBean.f41530a);
                    }
                    String sb2 = sb.toString();
                    if (sb2.length() > 0) {
                        sb2 = sb2.substring(4);
                    }
                    sb.setLength(0);
                    C12296x.m30571c("deleted %s data %d", "t_cr", Integer.valueOf(C12283p.m30661a().m30641a("t_cr", sb2, (String[]) null, (AbstractC12282o) null, true)));
                }
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private static C12258an m30876a(Context context, CrashDetailBean crashDetailBean, C12213a aVar) {
        C12257am a;
        C12257am a2;
        C12257am amVar;
        boolean z = false;
        if (context == null || crashDetailBean == null || aVar == null) {
            C12296x.m30570d("enExp args == null", new Object[0]);
            return null;
        }
        C12258an anVar = new C12258an();
        switch (crashDetailBean.f41531b) {
            case 0:
                anVar.f41734a = crashDetailBean.f41539j ? "200" : "100";
                break;
            case 1:
                anVar.f41734a = crashDetailBean.f41539j ? ConstantUtils.QM_TASK_STATUS_201 : ConstantUtils.QM_TASK_STATUS_101;
                break;
            case 2:
                anVar.f41734a = crashDetailBean.f41539j ? ConstantUtils.QM_TASK_STATUS_202 : ConstantUtils.QM_TASK_STATUS_102;
                break;
            case 3:
                anVar.f41734a = crashDetailBean.f41539j ? ConstantUtils.QM_TASK_STATUS_203 : ConstantUtils.QM_TASK_STATUS_103;
                break;
            case 4:
                anVar.f41734a = crashDetailBean.f41539j ? ConstantUtils.QM_TASK_STATUS_204 : ConstantUtils.QM_TASK_STATUS_104;
                break;
            case 5:
                anVar.f41734a = crashDetailBean.f41539j ? "207" : "107";
                break;
            case 6:
                anVar.f41734a = crashDetailBean.f41539j ? "206" : "106";
                break;
            case 7:
                anVar.f41734a = crashDetailBean.f41539j ? "208" : "108";
                break;
            default:
                C12296x.m30569e("crash type error! %d", Integer.valueOf(crashDetailBean.f41531b));
                break;
        }
        anVar.f41735b = crashDetailBean.f41547r;
        anVar.f41736c = crashDetailBean.f41543n;
        anVar.f41737d = crashDetailBean.f41544o;
        anVar.f41738e = crashDetailBean.f41545p;
        anVar.f41740g = crashDetailBean.f41546q;
        anVar.f41741h = crashDetailBean.f41555z;
        anVar.f41742i = crashDetailBean.f41532c;
        anVar.f41743j = null;
        anVar.f41745l = crashDetailBean.f41542m;
        anVar.f41746m = crashDetailBean.f41534e;
        anVar.f41739f = crashDetailBean.f41507B;
        anVar.f41753t = C12213a.m30989b().m30972i();
        anVar.f41747n = null;
        if (crashDetailBean.f41538i != null && crashDetailBean.f41538i.size() > 0) {
            anVar.f41748o = new ArrayList<>();
            for (Map.Entry<String, PlugInBean> entry : crashDetailBean.f41538i.entrySet()) {
                C12255ak akVar = new C12255ak();
                akVar.f41714a = entry.getValue().f41377a;
                akVar.f41716c = entry.getValue().f41379c;
                akVar.f41717d = entry.getValue().f41378b;
                akVar.f41715b = aVar.m30963r();
                anVar.f41748o.add(akVar);
            }
        }
        if (crashDetailBean.f41537h != null && crashDetailBean.f41537h.size() > 0) {
            anVar.f41749p = new ArrayList<>();
            for (Map.Entry<String, PlugInBean> entry2 : crashDetailBean.f41537h.entrySet()) {
                C12255ak akVar2 = new C12255ak();
                akVar2.f41714a = entry2.getValue().f41377a;
                akVar2.f41716c = entry2.getValue().f41379c;
                akVar2.f41717d = entry2.getValue().f41378b;
                anVar.f41749p.add(akVar2);
            }
        }
        if (crashDetailBean.f41539j) {
            anVar.f41744k = crashDetailBean.f41549t;
            if (crashDetailBean.f41548s != null && crashDetailBean.f41548s.length() > 0) {
                if (anVar.f41750q == null) {
                    anVar.f41750q = new ArrayList<>();
                }
                try {
                    anVar.f41750q.add(new C12257am((byte) 1, "alltimes.txt", crashDetailBean.f41548s.getBytes("utf-8")));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    anVar.f41750q = null;
                }
            }
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(anVar.f41744k);
            objArr[1] = Integer.valueOf(anVar.f41750q != null ? anVar.f41750q.size() : 0);
            C12296x.m30571c("crashcount:%d sz:%d", objArr);
        }
        if (crashDetailBean.f41552w != null) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            try {
                anVar.f41750q.add(new C12257am((byte) 1, "log.txt", crashDetailBean.f41552w.getBytes("utf-8")));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                anVar.f41750q = null;
            }
        }
        if (crashDetailBean.f41553x != null) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            try {
                anVar.f41750q.add(new C12257am((byte) 1, "jniLog.txt", crashDetailBean.f41553x.getBytes("utf-8")));
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
                anVar.f41750q = null;
            }
        }
        if (!C12300z.m30532a(crashDetailBean.f41527V)) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            try {
                amVar = new C12257am((byte) 1, "crashInfos.txt", crashDetailBean.f41527V.getBytes("utf-8"));
            } catch (UnsupportedEncodingException e4) {
                e4.printStackTrace();
                amVar = null;
            }
            if (amVar != null) {
                C12296x.m30571c("attach crash infos", new Object[0]);
                anVar.f41750q.add(amVar);
            }
        }
        if (crashDetailBean.f41528W != null) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            C12257am a3 = m30872a("backupRecord.zip", context, crashDetailBean.f41528W);
            if (a3 != null) {
                C12296x.m30571c("attach backup record", new Object[0]);
                anVar.f41750q.add(a3);
            }
        }
        if (crashDetailBean.f41554y != null && crashDetailBean.f41554y.length > 0) {
            C12257am amVar2 = new C12257am((byte) 2, "buglylog.zip", crashDetailBean.f41554y);
            C12296x.m30571c("attach user log", new Object[0]);
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            anVar.f41750q.add(amVar2);
        }
        if (crashDetailBean.f41531b == 3) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            C12296x.m30571c("crashBean.anrMessages:%s", crashDetailBean.f41521P);
            if (crashDetailBean.f41521P != null && crashDetailBean.f41521P.containsKey("BUGLY_CR_01")) {
                try {
                    if (!TextUtils.isEmpty(crashDetailBean.f41521P.get("BUGLY_CR_01"))) {
                        anVar.f41750q.add(new C12257am((byte) 1, "anrMessage.txt", crashDetailBean.f41521P.get("BUGLY_CR_01").getBytes("utf-8")));
                        C12296x.m30571c("attach anr message", new Object[0]);
                    }
                } catch (UnsupportedEncodingException e5) {
                    e5.printStackTrace();
                    anVar.f41750q = null;
                }
                crashDetailBean.f41521P.remove("BUGLY_CR_01");
            }
            if (!(crashDetailBean.f41551v == null || (a2 = m30872a("trace.zip", context, crashDetailBean.f41551v)) == null)) {
                C12296x.m30571c("attach traces", new Object[0]);
                anVar.f41750q.add(a2);
            }
        }
        if (crashDetailBean.f41531b == 1) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            if (!(crashDetailBean.f41551v == null || (a = m30872a("tomb.zip", context, crashDetailBean.f41551v)) == null)) {
                C12296x.m30571c("attach tombs", new Object[0]);
                anVar.f41750q.add(a);
            }
        }
        if (aVar.f41385E != null && !aVar.f41385E.isEmpty()) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            StringBuilder sb = new StringBuilder();
            for (String str : aVar.f41385E) {
                sb.append(str);
            }
            try {
                anVar.f41750q.add(new C12257am((byte) 1, "martianlog.txt", sb.toString().getBytes("utf-8")));
                C12296x.m30571c("attach pageTracingList", new Object[0]);
            } catch (UnsupportedEncodingException e6) {
                e6.printStackTrace();
            }
        }
        if (crashDetailBean.f41526U != null && crashDetailBean.f41526U.length > 0) {
            if (anVar.f41750q == null) {
                anVar.f41750q = new ArrayList<>();
            }
            anVar.f41750q.add(new C12257am((byte) 1, "userExtraByteData", crashDetailBean.f41526U));
            C12296x.m30571c("attach extraData", new Object[0]);
        }
        anVar.f41751r = new HashMap();
        Map<String, String> map = anVar.f41751r;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(crashDetailBean.f41508C);
        map.put("A9", sb2.toString());
        Map<String, String> map2 = anVar.f41751r;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(crashDetailBean.f41509D);
        map2.put("A11", sb3.toString());
        Map<String, String> map3 = anVar.f41751r;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(crashDetailBean.f41510E);
        map3.put("A10", sb4.toString());
        anVar.f41751r.put("A23", crashDetailBean.f41535f);
        anVar.f41751r.put("A7", aVar.f41440g);
        anVar.f41751r.put("A6", aVar.m30962s());
        anVar.f41751r.put("A5", aVar.m30963r());
        anVar.f41751r.put("A22", aVar.m30973h());
        Map<String, String> map4 = anVar.f41751r;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(crashDetailBean.f41512G);
        map4.put("A2", sb5.toString());
        Map<String, String> map5 = anVar.f41751r;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(crashDetailBean.f41511F);
        map5.put("A1", sb6.toString());
        anVar.f41751r.put("A24", aVar.f41442i);
        Map<String, String> map6 = anVar.f41751r;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(crashDetailBean.f41513H);
        map6.put("A17", sb7.toString());
        anVar.f41751r.put("A3", aVar.m30970k());
        anVar.f41751r.put("A16", aVar.m30968m());
        anVar.f41751r.put("A25", aVar.m30967n());
        anVar.f41751r.put("A14", aVar.m30969l());
        anVar.f41751r.put("A15", aVar.m30958w());
        Map<String, String> map7 = anVar.f41751r;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(aVar.m30957x());
        map7.put("A13", sb8.toString());
        anVar.f41751r.put("A34", crashDetailBean.f41506A);
        if (aVar.f41458y != null) {
            anVar.f41751r.put("productIdentify", aVar.f41458y);
        }
        try {
            anVar.f41751r.put("A26", URLEncoder.encode(crashDetailBean.f41514I, "utf-8"));
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
        }
        if (crashDetailBean.f41531b == 1) {
            anVar.f41751r.put("A27", crashDetailBean.f41516K);
            anVar.f41751r.put("A28", crashDetailBean.f41515J);
            Map<String, String> map8 = anVar.f41751r;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(crashDetailBean.f41540k);
            map8.put("A29", sb9.toString());
        }
        anVar.f41751r.put("A30", crashDetailBean.f41517L);
        Map<String, String> map9 = anVar.f41751r;
        StringBuilder sb10 = new StringBuilder();
        sb10.append(crashDetailBean.f41518M);
        map9.put("A18", sb10.toString());
        Map<String, String> map10 = anVar.f41751r;
        StringBuilder sb11 = new StringBuilder();
        sb11.append(!crashDetailBean.f41519N);
        map10.put("A36", sb11.toString());
        Map<String, String> map11 = anVar.f41751r;
        StringBuilder sb12 = new StringBuilder();
        sb12.append(aVar.f41451r);
        map11.put("F02", sb12.toString());
        Map<String, String> map12 = anVar.f41751r;
        StringBuilder sb13 = new StringBuilder();
        sb13.append(aVar.f41452s);
        map12.put("F03", sb13.toString());
        anVar.f41751r.put("F04", aVar.m30979e());
        Map<String, String> map13 = anVar.f41751r;
        StringBuilder sb14 = new StringBuilder();
        sb14.append(aVar.f41453t);
        map13.put("F05", sb14.toString());
        anVar.f41751r.put("F06", aVar.f41450q);
        anVar.f41751r.put("F08", aVar.f41456w);
        anVar.f41751r.put("F09", aVar.f41457x);
        Map<String, String> map14 = anVar.f41751r;
        StringBuilder sb15 = new StringBuilder();
        sb15.append(aVar.f41454u);
        map14.put("F10", sb15.toString());
        if (crashDetailBean.f41522Q >= 0) {
            Map<String, String> map15 = anVar.f41751r;
            StringBuilder sb16 = new StringBuilder();
            sb16.append(crashDetailBean.f41522Q);
            map15.put("C01", sb16.toString());
        }
        if (crashDetailBean.f41523R >= 0) {
            Map<String, String> map16 = anVar.f41751r;
            StringBuilder sb17 = new StringBuilder();
            sb17.append(crashDetailBean.f41523R);
            map16.put("C02", sb17.toString());
        }
        if (crashDetailBean.f41524S != null && crashDetailBean.f41524S.size() > 0) {
            for (Map.Entry<String, String> entry3 : crashDetailBean.f41524S.entrySet()) {
                anVar.f41751r.put("C03_" + entry3.getKey(), entry3.getValue());
            }
        }
        if (crashDetailBean.f41525T != null && crashDetailBean.f41525T.size() > 0) {
            for (Map.Entry<String, String> entry4 : crashDetailBean.f41525T.entrySet()) {
                anVar.f41751r.put("C04_" + entry4.getKey(), entry4.getValue());
            }
        }
        anVar.f41752s = null;
        if (crashDetailBean.f41520O != null && crashDetailBean.f41520O.size() > 0) {
            anVar.f41752s = crashDetailBean.f41520O;
            C12296x.m30576a("setted message size %d", Integer.valueOf(anVar.f41752s.size()));
        }
        Object[] objArr2 = new Object[12];
        objArr2[0] = crashDetailBean.f41543n;
        objArr2[1] = crashDetailBean.f41532c;
        objArr2[2] = aVar.m30979e();
        objArr2[3] = Long.valueOf((crashDetailBean.f41547r - crashDetailBean.f41518M) / 1000);
        objArr2[4] = Boolean.valueOf(crashDetailBean.f41540k);
        objArr2[5] = Boolean.valueOf(crashDetailBean.f41519N);
        objArr2[6] = Boolean.valueOf(crashDetailBean.f41539j);
        if (crashDetailBean.f41531b == 1) {
            z = true;
        }
        objArr2[7] = Boolean.valueOf(z);
        objArr2[8] = Integer.valueOf(crashDetailBean.f41549t);
        objArr2[9] = crashDetailBean.f41548s;
        objArr2[10] = Boolean.valueOf(crashDetailBean.f41533d);
        objArr2[11] = Integer.valueOf(anVar.f41751r.size());
        C12296x.m30571c("%s rid:%s sess:%s ls:%ds isR:%b isF:%b isM:%b isN:%b mc:%d ,%s ,isUp:%b ,vm:%d", objArr2);
        return anVar;
    }

    /* renamed from: a */
    private static C12257am m30872a(String str, Context context, String str2) {
        FileInputStream fileInputStream;
        Throwable th;
        if (str2 == null || context == null) {
            C12296x.m30570d("rqdp{  createZipAttachment sourcePath == null || context == null ,pls check}", new Object[0]);
            return null;
        }
        C12296x.m30571c("zip %s", str2);
        File file = new File(str2);
        File file2 = new File(context.getCacheDir(), str);
        if (!C12300z.m30537a(file, file2, 5000)) {
            C12296x.m30570d("zip fail!", new Object[0]);
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fileInputStream = new FileInputStream(file2);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                byteArrayOutputStream.flush();
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C12296x.m30571c("read bytes :%d", Integer.valueOf(byteArray.length));
            C12257am amVar = new C12257am((byte) 2, file2.getName(), byteArray);
            try {
                fileInputStream.close();
            } catch (IOException e) {
                if (!C12296x.m30575a(e)) {
                    e.printStackTrace();
                }
            }
            if (file2.exists()) {
                C12296x.m30571c("del tmp", new Object[0]);
                file2.delete();
            }
            return amVar;
        } catch (Throwable th3) {
            th = th3;
            try {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        if (!C12296x.m30575a(e2)) {
                            e2.printStackTrace();
                        }
                    }
                }
                if (file2.exists()) {
                    C12296x.m30571c("del tmp", new Object[0]);
                    file2.delete();
                }
                return null;
            } catch (Throwable th4) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        if (!C12296x.m30575a(e3)) {
                            e3.printStackTrace();
                        }
                    }
                }
                if (file2.exists()) {
                    C12296x.m30571c("del tmp", new Object[0]);
                    file2.delete();
                }
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public static void m30871a(String str, String str2, String str3, String str4, String str5, CrashDetailBean crashDetailBean) {
        String str6;
        C12213a b = C12213a.m30989b();
        if (b != null) {
            C12296x.m30569e("#++++++++++Record By Bugly++++++++++#", new Object[0]);
            C12296x.m30569e("# You can use Bugly(http:\\\\bugly.qq.com) to get more Crash Detail!", new Object[0]);
            C12296x.m30569e("# PKG NAME: %s", b.f41436c);
            C12296x.m30569e("# APP VER: %s", b.f41444k);
            C12296x.m30569e("# SDK VER: %s", b.f41439f);
            C12296x.m30569e("# LAUNCH TIME: %s", C12300z.m30527a(new Date(C12213a.m30989b().f41407a)));
            C12296x.m30569e("# CRASH TYPE: %s", str);
            C12296x.m30569e("# CRASH TIME: %s", str2);
            C12296x.m30569e("# CRASH PROCESS: %s", str3);
            C12296x.m30569e("# CRASH THREAD: %s", str4);
            if (crashDetailBean != null) {
                C12296x.m30569e("# REPORT ID: %s", crashDetailBean.f41532c);
                Object[] objArr = new Object[2];
                objArr[0] = b.f41441h;
                objArr[1] = b.m30957x().booleanValue() ? "ROOTED" : "UNROOT";
                C12296x.m30569e("# CRASH DEVICE: %s %s", objArr);
                C12296x.m30569e("# RUNTIME AVAIL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.f41508C), Long.valueOf(crashDetailBean.f41509D), Long.valueOf(crashDetailBean.f41510E));
                C12296x.m30569e("# RUNTIME TOTAL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.f41511F), Long.valueOf(crashDetailBean.f41512G), Long.valueOf(crashDetailBean.f41513H));
                if (!C12300z.m30532a(crashDetailBean.f41516K)) {
                    C12296x.m30569e("# EXCEPTION FIRED BY %s %s", crashDetailBean.f41516K, crashDetailBean.f41515J);
                } else if (crashDetailBean.f41531b == 3) {
                    Object[] objArr2 = new Object[1];
                    if (crashDetailBean.f41521P == null) {
                        str6 = Constants.f8361n;
                    } else {
                        str6 = crashDetailBean.f41521P.get("BUGLY_CR_01");
                    }
                    objArr2[0] = str6;
                    C12296x.m30569e("# EXCEPTION ANR MESSAGE:\n %s", objArr2);
                }
            }
            if (!C12300z.m30532a(str5)) {
                C12296x.m30569e("# CRASH STACK: ", new Object[0]);
                C12296x.m30569e(str5, new Object[0]);
            }
            C12296x.m30569e("#++++++++++++++++++++++++++++++++++++++++++#", new Object[0]);
        }
    }
}
