package com.tencent.bugly.crashreport.crash;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.C3874b;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.AbstractC3957o;
import com.tencent.bugly.proguard.C3930ah;
import com.tencent.bugly.proguard.C3932aj;
import com.tencent.bugly.proguard.C3933ak;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3961r;
import com.tencent.bugly.proguard.C3965u;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.qcloud.core.util.IOUtils;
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

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.b */
/* loaded from: classes.dex */
public final class C3908b {

    /* renamed from: a */
    private static int f18258a;

    /* renamed from: b */
    private Context f18259b;

    /* renamed from: c */
    private C3965u f18260c;

    /* renamed from: d */
    private C3958p f18261d;

    /* renamed from: e */
    private C3891a f18262e;

    /* renamed from: f */
    private AbstractC3957o f18263f;

    /* renamed from: g */
    private BuglyStrategy.C3872a f18264g;

    public C3908b(int i, Context context, C3965u uVar, C3958p pVar, C3891a aVar, BuglyStrategy.C3872a aVar2, AbstractC3957o oVar) {
        f18258a = i;
        this.f18259b = context;
        this.f18260c = uVar;
        this.f18261d = pVar;
        this.f18262e = aVar;
        this.f18264g = aVar2;
        this.f18263f = oVar;
    }

    /* renamed from: a */
    private static List<C3895a> m6144a(List<C3895a> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (C3895a aVar : list) {
            if (aVar.f18219d && aVar.f18217b <= currentTimeMillis - JConstants.DAY) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private CrashDetailBean m6142a(List<C3895a> list, CrashDetailBean crashDetailBean) {
        List<CrashDetailBean> b;
        String[] split;
        if (list == null || list.size() == 0) {
            return crashDetailBean;
        }
        CrashDetailBean crashDetailBean2 = null;
        ArrayList arrayList = new ArrayList(10);
        for (C3895a aVar : list) {
            if (aVar.f18220e) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.size() > 0 && (b = m6137b(arrayList)) != null && b.size() > 0) {
            Collections.sort(b);
            CrashDetailBean crashDetailBean3 = null;
            for (int i = 0; i < b.size(); i++) {
                CrashDetailBean crashDetailBean4 = b.get(i);
                if (i == 0) {
                    crashDetailBean3 = crashDetailBean4;
                } else if (!(crashDetailBean4.f18208s == null || (split = crashDetailBean4.f18208s.split(IOUtils.LINE_SEPARATOR_UNIX)) == null)) {
                    for (String str : split) {
                        if (!crashDetailBean3.f18208s.contains(str)) {
                            crashDetailBean3.f18209t++;
                            crashDetailBean3.f18208s += str + IOUtils.LINE_SEPARATOR_UNIX;
                        }
                    }
                }
            }
            crashDetailBean2 = crashDetailBean3;
        }
        if (crashDetailBean2 == null) {
            crashDetailBean.f18199j = true;
            crashDetailBean.f18209t = 0;
            crashDetailBean.f18208s = "";
            crashDetailBean2 = crashDetailBean;
        }
        for (C3895a aVar2 : list) {
            if (!aVar2.f18220e && !aVar2.f18219d) {
                String str2 = crashDetailBean2.f18208s;
                StringBuilder sb = new StringBuilder();
                sb.append(aVar2.f18217b);
                if (!str2.contains(sb.toString())) {
                    crashDetailBean2.f18209t++;
                    crashDetailBean2.f18208s += aVar2.f18217b + IOUtils.LINE_SEPARATOR_UNIX;
                }
            }
        }
        if (crashDetailBean2.f18207r != crashDetailBean.f18207r) {
            String str3 = crashDetailBean2.f18208s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f18207r);
            if (!str3.contains(sb2.toString())) {
                crashDetailBean2.f18209t++;
                crashDetailBean2.f18208s += crashDetailBean.f18207r + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return crashDetailBean2;
    }

    /* renamed from: a */
    public final boolean m6148a(CrashDetailBean crashDetailBean) {
        return m6138b(crashDetailBean);
    }

    /* renamed from: b */
    public final boolean m6138b(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return true;
        }
        if (C3910c.f18280n != null && !C3910c.f18280n.isEmpty()) {
            C3971x.m5866c("Crash filter for crash stack is: %s", C3910c.f18280n);
            if (crashDetailBean.f18206q.contains(C3910c.f18280n)) {
                C3971x.m5865d("This crash contains the filter string set. It will not be record and upload.", new Object[0]);
                return true;
            }
        }
        if (C3910c.f18281o != null && !C3910c.f18281o.isEmpty()) {
            C3971x.m5866c("Crash regular filter for crash stack is: %s", C3910c.f18281o);
            if (Pattern.compile(C3910c.f18281o).matcher(crashDetailBean.f18206q).find()) {
                C3971x.m5865d("This crash matches the regular filter string set. It will not be record and upload.", new Object[0]);
                return true;
            }
        }
        if (crashDetailBean.f18191b != 2) {
            C3961r rVar = new C3961r();
            rVar.f18563b = 1;
            rVar.f18564c = crashDetailBean.f18166A;
            rVar.f18565d = crashDetailBean.f18167B;
            rVar.f18566e = crashDetailBean.f18207r;
            this.f18261d.m5914b(1);
            this.f18261d.m5922a(rVar);
            C3971x.m5868b("[crash] a crash occur, handling...", new Object[0]);
        } else {
            C3971x.m5868b("[crash] a caught exception occur, handling...", new Object[0]);
        }
        List<C3895a> b = m6140b();
        ArrayList arrayList = null;
        if (b != null && b.size() > 0) {
            arrayList = new ArrayList(10);
            ArrayList arrayList2 = new ArrayList(10);
            arrayList.addAll(m6144a(b));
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
                    C3971x.m5866c("deleted first record %s data %d", "t_cr", Integer.valueOf(C3958p.m5937a().m5918a("t_cr", sb2, (String[]) null, (AbstractC3957o) null, true)));
                } catch (Throwable th) {
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                }
            }
            int i = crashDetailBean.f18191b;
            if (!C3874b.f18001c && ((!(i == 3) && !(i == 0 || i == 1)) || C3910c.f18270d)) {
                boolean z = false;
                for (C3895a aVar : b) {
                    if (crashDetailBean.f18210u.equals(aVar.f18218c)) {
                        if (aVar.f18220e) {
                            z = true;
                        }
                        arrayList2.add(aVar);
                    }
                }
                if (z || arrayList2.size() >= C3910c.f18269c) {
                    C3971x.m5871a("same crash occur too much do merged!", new Object[0]);
                    CrashDetailBean a = m6142a(arrayList2, crashDetailBean);
                    for (C3895a aVar2 : arrayList2) {
                        if (aVar2.f18216a != a.f18190a) {
                            arrayList.add(aVar2);
                        }
                    }
                    m6132e(a);
                    m6135c(arrayList);
                    C3971x.m5868b("[crash] save crash success. For this device crash many times, it will not upload crashes immediately", new Object[0]);
                    return true;
                }
            }
        }
        m6132e(crashDetailBean);
        if (arrayList != null && !arrayList.isEmpty()) {
            m6135c(arrayList);
        }
        C3971x.m5868b("[crash] save crash success", new Object[0]);
        return false;
    }

    /* renamed from: a */
    public final List<CrashDetailBean> m6151a() {
        StrategyBean c = C3891a.m6196a().m6186c();
        if (c == null) {
            C3971x.m5865d("have not synced remote!", new Object[0]);
            return null;
        } else if (!c.f18132e) {
            C3971x.m5865d("Crashreport remote closed, please check your APP ID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            C3971x.m5868b("[init] WARNING! Crashreport closed by server, please check your APP ID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            return null;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long b = C3975z.m5819b();
            List<C3895a> b2 = m6140b();
            C3971x.m5866c("Size of crash list loaded from DB: %s", Integer.valueOf(b2.size()));
            if (b2 == null || b2.size() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(m6144a(b2));
            b2.removeAll(arrayList);
            Iterator<C3895a> it2 = b2.iterator();
            while (it2.hasNext()) {
                C3895a next = it2.next();
                if (next.f18217b < b - C3910c.f18273g) {
                    it2.remove();
                    arrayList.add(next);
                } else if (next.f18219d) {
                    if (next.f18217b >= currentTimeMillis - JConstants.DAY) {
                        it2.remove();
                    } else if (!next.f18220e) {
                        it2.remove();
                        arrayList.add(next);
                    }
                } else if (next.f18221f >= 3 && next.f18217b < currentTimeMillis - JConstants.DAY) {
                    it2.remove();
                    arrayList.add(next);
                }
            }
            if (arrayList.size() > 0) {
                m6135c(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            List<CrashDetailBean> b3 = m6137b(b2);
            if (b3 != null && b3.size() > 0) {
                String str = C3888a.m6258b().f18108j;
                Iterator<CrashDetailBean> it3 = b3.iterator();
                while (it3.hasNext()) {
                    CrashDetailBean next2 = it3.next();
                    if (!str.equals(next2.f18195f)) {
                        it3.remove();
                        arrayList2.add(next2);
                    }
                }
            }
            if (arrayList2.size() > 0) {
                m6133d(arrayList2);
            }
            return b3;
        }
    }

    /* renamed from: c */
    public final void m6136c(CrashDetailBean crashDetailBean) {
        int i = crashDetailBean.f18191b;
        if (i != 3) {
            switch (i) {
                case 0:
                    if (!C3910c.m6130a().m6104q()) {
                        return;
                    }
                    break;
                case 1:
                    if (!C3910c.m6130a().m6104q()) {
                        return;
                    }
                    break;
            }
        } else if (!C3910c.m6130a().m6103r()) {
            return;
        }
        if (this.f18263f != null) {
            C3971x.m5866c("Calling 'onCrashHandleEnd' of RQD crash listener.", new Object[0]);
            AbstractC3957o oVar = this.f18263f;
            int i2 = crashDetailBean.f18191b;
        }
    }

    /* renamed from: a */
    public final void m6147a(CrashDetailBean crashDetailBean, long j, boolean z) {
        if (C3910c.f18278l) {
            C3971x.m5871a("try to upload right now", new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(crashDetailBean);
            m6143a(arrayList, 3000L, z, crashDetailBean.f18191b == 7, z);
            return;
        }
        C3971x.m5871a("do not upload spot crash right now, crash would be uploaded when app next start", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009d A[Catch: Throwable -> 0x00e1, TryCatch #0 {Throwable -> 0x00e1, blocks: (B:22:0x0056, B:25:0x0064, B:29:0x006d, B:30:0x007d, B:32:0x0083, B:33:0x0093, B:35:0x009d, B:37:0x00a5, B:39:0x00ab, B:41:0x00b3, B:43:0x00bd, B:45:0x00c5, B:47:0x00cc, B:48:0x00d8), top: B:57:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[Catch: Throwable -> 0x00e1, TryCatch #0 {Throwable -> 0x00e1, blocks: (B:22:0x0056, B:25:0x0064, B:29:0x006d, B:30:0x007d, B:32:0x0083, B:33:0x0093, B:35:0x009d, B:37:0x00a5, B:39:0x00ab, B:41:0x00b3, B:43:0x00bd, B:45:0x00c5, B:47:0x00cc, B:48:0x00d8), top: B:57:0x0056 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6143a(final java.util.List<com.tencent.bugly.crashreport.crash.CrashDetailBean> r15, long r16, boolean r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.C3908b.m6143a(java.util.List, long, boolean, boolean, boolean):void");
    }

    /* renamed from: a */
    public static void m6141a(boolean z, List<CrashDetailBean> list) {
        if (list != null && list.size() > 0) {
            C3971x.m5866c("up finish update state %b", Boolean.valueOf(z));
            for (CrashDetailBean crashDetailBean : list) {
                C3971x.m5866c("pre uid:%s uc:%d re:%b me:%b", crashDetailBean.f18192c, Integer.valueOf(crashDetailBean.f18201l), Boolean.valueOf(crashDetailBean.f18193d), Boolean.valueOf(crashDetailBean.f18199j));
                crashDetailBean.f18201l++;
                crashDetailBean.f18193d = z;
                C3971x.m5866c("set uid:%s uc:%d re:%b me:%b", crashDetailBean.f18192c, Integer.valueOf(crashDetailBean.f18201l), Boolean.valueOf(crashDetailBean.f18193d), Boolean.valueOf(crashDetailBean.f18199j));
            }
            for (CrashDetailBean crashDetailBean2 : list) {
                C3910c.m6130a().m6125a(crashDetailBean2);
            }
            C3971x.m5866c("update state size %d", Integer.valueOf(list.size()));
        }
        if (!z) {
            C3971x.m5868b("[crash] upload fail.", new Object[0]);
        }
    }

    /* renamed from: d */
    public final void m6134d(CrashDetailBean crashDetailBean) {
        int i;
        Map<String, String> map;
        String str;
        if (crashDetailBean != null) {
            if (this.f18264g != null || this.f18263f != null) {
                try {
                    switch (crashDetailBean.f18191b) {
                        case 0:
                            if (C3910c.m6130a().m6104q()) {
                                i = 0;
                                break;
                            } else {
                                return;
                            }
                        case 1:
                            if (C3910c.m6130a().m6104q()) {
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
                            if (!C3910c.m6130a().m6103r()) {
                                return;
                            }
                            break;
                        case 4:
                            i = 3;
                            if (!C3910c.m6130a().m6102s()) {
                                return;
                            }
                            break;
                        case 5:
                            i = 5;
                            if (!C3910c.m6130a().m6101t()) {
                                return;
                            }
                            break;
                        case 6:
                            i = 6;
                            if (!C3910c.m6130a().m6100u()) {
                                return;
                            }
                            break;
                        case 7:
                            i = 7;
                            break;
                        default:
                            return;
                    }
                    int i2 = crashDetailBean.f18191b;
                    String str2 = crashDetailBean.f18203n;
                    String str3 = crashDetailBean.f18205p;
                    String str4 = crashDetailBean.f18206q;
                    long j = crashDetailBean.f18207r;
                    byte[] bArr = null;
                    if (this.f18263f != null) {
                        C3971x.m5866c("Calling 'onCrashHandleStart' of RQD crash listener.", new Object[0]);
                        AbstractC3957o oVar = this.f18263f;
                        C3971x.m5866c("Calling 'getCrashExtraMessage' of RQD crash listener.", new Object[0]);
                        String b = this.f18263f.m5939b();
                        if (b != null) {
                            map = new HashMap<>(1);
                            map.put("userData", b);
                        } else {
                            map = null;
                        }
                    } else if (this.f18264g != null) {
                        C3971x.m5866c("Calling 'onCrashHandleStart' of Bugly crash listener.", new Object[0]);
                        map = this.f18264g.onCrashHandleStart(i, crashDetailBean.f18203n, crashDetailBean.f18204o, crashDetailBean.f18206q);
                    } else {
                        map = null;
                    }
                    if (map != null && map.size() > 0) {
                        crashDetailBean.f18180O = new LinkedHashMap(map.size());
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            if (!C3975z.m5828a(entry.getKey())) {
                                String key = entry.getKey();
                                if (key.length() > 100) {
                                    key = key.substring(0, 100);
                                    C3971x.m5865d("setted key length is over limit %d substring to %s", 100, key);
                                }
                                if (C3975z.m5828a(entry.getValue()) || entry.getValue().length() <= 100000) {
                                    str = entry.getValue();
                                } else {
                                    str = entry.getValue().substring(entry.getValue().length() - BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH);
                                    C3971x.m5865d("setted %s value length is over limit %d substring", key, Integer.valueOf((int) BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH));
                                }
                                crashDetailBean.f18180O.put(key, str);
                                C3971x.m5871a("add setted key %s value size:%d", key, Integer.valueOf(str.length()));
                            }
                        }
                    }
                    C3971x.m5871a("[crash callback] start user's callback:onCrashHandleStart2GetExtraDatas()", new Object[0]);
                    if (this.f18263f != null) {
                        C3971x.m5866c("Calling 'getCrashExtraData' of RQD crash listener.", new Object[0]);
                        bArr = this.f18263f.m5940a();
                    } else if (this.f18264g != null) {
                        C3971x.m5866c("Calling 'onCrashHandleStart2GetExtraDatas' of Bugly crash listener.", new Object[0]);
                        bArr = this.f18264g.onCrashHandleStart2GetExtraDatas(i, crashDetailBean.f18203n, crashDetailBean.f18204o, crashDetailBean.f18206q);
                    }
                    crashDetailBean.f18186U = bArr;
                    if (bArr != null) {
                        if (bArr.length > 100000) {
                            C3971x.m5865d("extra bytes size %d is over limit %d will drop over part", Integer.valueOf(bArr.length), Integer.valueOf((int) BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH));
                            crashDetailBean.f18186U = Arrays.copyOf(bArr, (int) BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH);
                        }
                        C3971x.m5871a("add extra bytes %d ", Integer.valueOf(bArr.length));
                    }
                    if (this.f18263f != null) {
                        C3971x.m5866c("Calling 'onCrashSaving' of RQD crash listener.", new Object[0]);
                        AbstractC3957o oVar2 = this.f18263f;
                        String str5 = crashDetailBean.f18204o;
                        String str6 = crashDetailBean.f18202m;
                        String str7 = crashDetailBean.f18194e;
                        String str8 = crashDetailBean.f18192c;
                        String str9 = crashDetailBean.f18166A;
                        String str10 = crashDetailBean.f18167B;
                        if (!oVar2.m5938c()) {
                            C3971x.m5865d("Crash listener 'onCrashSaving' return 'false' thus will not handle this crash.", new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    C3971x.m5865d("crash handle callback something wrong! %s", th.getClass().getName());
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private static ContentValues m6131f(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (crashDetailBean.f18190a > 0) {
                contentValues.put("_id", Long.valueOf(crashDetailBean.f18190a));
            }
            contentValues.put("_tm", Long.valueOf(crashDetailBean.f18207r));
            contentValues.put("_s1", crashDetailBean.f18210u);
            int i = 1;
            contentValues.put("_up", Integer.valueOf(crashDetailBean.f18193d ? 1 : 0));
            if (!crashDetailBean.f18199j) {
                i = 0;
            }
            contentValues.put("_me", Integer.valueOf(i));
            contentValues.put("_uc", Integer.valueOf(crashDetailBean.f18201l));
            contentValues.put("_dt", C3975z.m5836a(crashDetailBean));
            return contentValues;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static CrashDetailBean m6149a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex("_id"));
            CrashDetailBean crashDetailBean = (CrashDetailBean) C3975z.m5820a(blob, CrashDetailBean.CREATOR);
            if (crashDetailBean != null) {
                crashDetailBean.f18190a = j;
            }
            return crashDetailBean;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: e */
    public final void m6132e(CrashDetailBean crashDetailBean) {
        ContentValues f;
        if (crashDetailBean != null && (f = m6131f(crashDetailBean)) != null) {
            long a = C3958p.m5937a().m5920a("t_cr", f, (AbstractC3957o) null, true);
            if (a >= 0) {
                C3971x.m5866c("insert %s success!", "t_cr");
                crashDetailBean.f18190a = a;
            }
        }
    }

    /* renamed from: b */
    private List<CrashDetailBean> m6137b(List<C3895a> list) {
        Throwable th;
        Cursor cursor;
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("_id in ");
        sb.append("(");
        for (C3895a aVar : list) {
            sb.append(aVar.f18216a);
            sb.append(",");
        }
        StringBuilder sb2 = sb.toString().contains(",") ? new StringBuilder(sb.substring(0, sb.lastIndexOf(","))) : sb;
        sb2.append(")");
        String sb3 = sb2.toString();
        sb2.setLength(0);
        try {
            cursor = C3958p.m5937a().m5917a("t_cr", null, sb3, null, null, true);
            if (cursor == null) {
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                sb2.append("_id in ");
                sb2.append("(");
                int i = 0;
                while (cursor.moveToNext()) {
                    CrashDetailBean a = m6149a(cursor);
                    if (a != null) {
                        arrayList.add(a);
                    } else {
                        sb2.append(cursor.getLong(cursor.getColumnIndex("_id")));
                        sb2.append(",");
                        i++;
                    }
                }
                if (sb2.toString().contains(",")) {
                    sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf(",")));
                }
                sb2.append(")");
                String sb4 = sb2.toString();
                if (i > 0) {
                    C3971x.m5865d("deleted %s illegal data %d", "t_cr", Integer.valueOf(C3958p.m5937a().m5918a("t_cr", sb4, (String[]) null, (AbstractC3957o) null, true)));
                }
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!C3971x.m5870a(th)) {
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
    private static C3895a m6139b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C3895a aVar = new C3895a();
            aVar.f18216a = cursor.getLong(cursor.getColumnIndex("_id"));
            aVar.f18217b = cursor.getLong(cursor.getColumnIndex("_tm"));
            aVar.f18218c = cursor.getString(cursor.getColumnIndex("_s1"));
            boolean z = false;
            aVar.f18219d = cursor.getInt(cursor.getColumnIndex("_up")) == 1;
            if (cursor.getInt(cursor.getColumnIndex("_me")) == 1) {
                z = true;
            }
            aVar.f18220e = z;
            aVar.f18221f = cursor.getInt(cursor.getColumnIndex("_uc"));
            return aVar;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    private List<C3895a> m6140b() {
        Throwable th;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor a = C3958p.m5937a().m5917a("t_cr", new String[]{"_id", "_tm", "_s1", "_up", "_me", "_uc"}, null, null, null, true);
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
                    return arrayList;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("_id in ");
                sb.append("(");
                int i = 0;
                while (a.moveToNext()) {
                    C3895a b = m6139b(a);
                    if (b != null) {
                        arrayList.add(b);
                    } else {
                        sb.append(a.getLong(a.getColumnIndex("_id")));
                        sb.append(",");
                        i++;
                    }
                }
                if (sb.toString().contains(",")) {
                    sb = new StringBuilder(sb.substring(0, sb.lastIndexOf(",")));
                }
                sb.append(")");
                String sb2 = sb.toString();
                sb.setLength(0);
                if (i > 0) {
                    C3971x.m5865d("deleted %s illegal data %d", "t_cr", Integer.valueOf(C3958p.m5937a().m5918a("t_cr", sb2, (String[]) null, (AbstractC3957o) null, true)));
                }
                if (a != null) {
                    a.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = a;
                try {
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                } catch (Throwable th3) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: c */
    private static void m6135c(List<C3895a> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("_id in ");
            sb.append("(");
            for (C3895a aVar : list) {
                sb.append(aVar.f18216a);
                sb.append(",");
            }
            StringBuilder sb2 = new StringBuilder(sb.substring(0, sb.lastIndexOf(",")));
            sb2.append(")");
            String sb3 = sb2.toString();
            sb2.setLength(0);
            try {
                C3971x.m5866c("deleted %s data %d", "t_cr", Integer.valueOf(C3958p.m5937a().m5918a("t_cr", sb3, (String[]) null, (AbstractC3957o) null, true)));
            } catch (Throwable th) {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: d */
    private static void m6133d(List<CrashDetailBean> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (CrashDetailBean crashDetailBean : list) {
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(crashDetailBean.f18190a);
                    }
                    String sb2 = sb.toString();
                    String substring = sb2.length() > 0 ? sb2.substring(4) : sb2;
                    sb.setLength(0);
                    C3971x.m5866c("deleted %s data %d", "t_cr", Integer.valueOf(C3958p.m5937a().m5918a("t_cr", substring, (String[]) null, (AbstractC3957o) null, true)));
                }
            } catch (Throwable th) {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private static C3933ak m6150a(Context context, CrashDetailBean crashDetailBean, C3888a aVar) {
        C3932aj a;
        C3932aj a2;
        C3932aj ajVar;
        boolean z = false;
        if (context == null || crashDetailBean == null || aVar == null) {
            C3971x.m5865d("enExp args == null", new Object[0]);
            return null;
        }
        C3933ak akVar = new C3933ak();
        switch (crashDetailBean.f18191b) {
            case 0:
                akVar.f18399a = crashDetailBean.f18199j ? "200" : "100";
                break;
            case 1:
                akVar.f18399a = crashDetailBean.f18199j ? "201" : "101";
                break;
            case 2:
                akVar.f18399a = crashDetailBean.f18199j ? "202" : "102";
                break;
            case 3:
                akVar.f18399a = crashDetailBean.f18199j ? "203" : "103";
                break;
            case 4:
                akVar.f18399a = crashDetailBean.f18199j ? "204" : "104";
                break;
            case 5:
                akVar.f18399a = crashDetailBean.f18199j ? "207" : "107";
                break;
            case 6:
                akVar.f18399a = crashDetailBean.f18199j ? "206" : "106";
                break;
            case 7:
                akVar.f18399a = crashDetailBean.f18199j ? "208" : "108";
                break;
            default:
                C3971x.m5864e("crash type error! %d", Integer.valueOf(crashDetailBean.f18191b));
                break;
        }
        akVar.f18400b = crashDetailBean.f18207r;
        akVar.f18401c = crashDetailBean.f18203n;
        akVar.f18402d = crashDetailBean.f18204o;
        akVar.f18403e = crashDetailBean.f18205p;
        akVar.f18405g = crashDetailBean.f18206q;
        akVar.f18406h = crashDetailBean.f18215z;
        akVar.f18407i = crashDetailBean.f18192c;
        akVar.f18408j = null;
        akVar.f18410l = crashDetailBean.f18202m;
        akVar.f18411m = crashDetailBean.f18194e;
        akVar.f18404f = crashDetailBean.f18167B;
        akVar.f18412n = null;
        C3971x.m5866c("libInfo %s", akVar.f18413o);
        if (crashDetailBean.f18197h != null && crashDetailBean.f18197h.size() > 0) {
            akVar.f18414p = new ArrayList<>();
            for (Map.Entry<String, PlugInBean> entry : crashDetailBean.f18197h.entrySet()) {
                C3930ah ahVar = new C3930ah();
                ahVar.f18379a = entry.getValue().f18055a;
                ahVar.f18380b = entry.getValue().f18057c;
                ahVar.f18381c = entry.getValue().f18056b;
                akVar.f18414p.add(ahVar);
            }
        }
        if (crashDetailBean.f18199j) {
            akVar.f18409k = crashDetailBean.f18209t;
            if (crashDetailBean.f18208s != null && crashDetailBean.f18208s.length() > 0) {
                if (akVar.f18415q == null) {
                    akVar.f18415q = new ArrayList<>();
                }
                try {
                    akVar.f18415q.add(new C3932aj((byte) 1, "alltimes.txt", crashDetailBean.f18208s.getBytes("utf-8")));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    akVar.f18415q = null;
                }
            }
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(akVar.f18409k);
            objArr[1] = Integer.valueOf(akVar.f18415q != null ? akVar.f18415q.size() : 0);
            C3971x.m5866c("crashcount:%d sz:%d", objArr);
        }
        if (crashDetailBean.f18212w != null) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            try {
                akVar.f18415q.add(new C3932aj((byte) 1, "log.txt", crashDetailBean.f18212w.getBytes("utf-8")));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                akVar.f18415q = null;
            }
        }
        if (crashDetailBean.f18213x != null) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            try {
                akVar.f18415q.add(new C3932aj((byte) 1, "jniLog.txt", crashDetailBean.f18213x.getBytes("utf-8")));
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
                akVar.f18415q = null;
            }
        }
        if (!C3975z.m5828a(crashDetailBean.f18187V)) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            try {
                ajVar = new C3932aj((byte) 1, "crashInfos.txt", crashDetailBean.f18187V.getBytes("utf-8"));
            } catch (UnsupportedEncodingException e4) {
                e4.printStackTrace();
                ajVar = null;
            }
            if (ajVar != null) {
                C3971x.m5866c("attach crash infos", new Object[0]);
                akVar.f18415q.add(ajVar);
            }
        }
        if (crashDetailBean.f18188W != null) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            C3932aj a3 = m6146a("backupRecord.zip", context, crashDetailBean.f18188W);
            if (a3 != null) {
                C3971x.m5866c("attach backup record", new Object[0]);
                akVar.f18415q.add(a3);
            }
        }
        if (crashDetailBean.f18214y != null && crashDetailBean.f18214y.length > 0) {
            C3932aj ajVar2 = new C3932aj((byte) 2, "buglylog.zip", crashDetailBean.f18214y);
            C3971x.m5866c("attach user log", new Object[0]);
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            akVar.f18415q.add(ajVar2);
        }
        if (crashDetailBean.f18191b == 3) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            C3971x.m5866c("crashBean.anrMessages:%s", crashDetailBean.f18181P);
            if (crashDetailBean.f18181P != null && crashDetailBean.f18181P.containsKey("BUGLY_CR_01")) {
                try {
                    if (!TextUtils.isEmpty(crashDetailBean.f18181P.get("BUGLY_CR_01"))) {
                        akVar.f18415q.add(new C3932aj((byte) 1, "anrMessage.txt", crashDetailBean.f18181P.get("BUGLY_CR_01").getBytes("utf-8")));
                        C3971x.m5866c("attach anr message", new Object[0]);
                    }
                } catch (UnsupportedEncodingException e5) {
                    e5.printStackTrace();
                    akVar.f18415q = null;
                }
                crashDetailBean.f18181P.remove("BUGLY_CR_01");
            }
            if (!(crashDetailBean.f18211v == null || !NativeCrashHandler.getInstance().isEnableCatchAnrTrace() || (a2 = m6146a("trace.zip", context, crashDetailBean.f18211v)) == null)) {
                C3971x.m5866c("attach traces", new Object[0]);
                akVar.f18415q.add(a2);
            }
        }
        if (crashDetailBean.f18191b == 1) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            if (!(crashDetailBean.f18211v == null || (a = m6146a("tomb.zip", context, crashDetailBean.f18211v)) == null)) {
                C3971x.m5866c("attach tombs", new Object[0]);
                akVar.f18415q.add(a);
            }
        }
        if (aVar.f18061C != null && !aVar.f18061C.isEmpty()) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            StringBuilder sb = new StringBuilder();
            for (String str : aVar.f18061C) {
                sb.append(str);
            }
            try {
                akVar.f18415q.add(new C3932aj((byte) 1, "martianlog.txt", sb.toString().getBytes("utf-8")));
                C3971x.m5866c("attach pageTracingList", new Object[0]);
            } catch (UnsupportedEncodingException e6) {
                e6.printStackTrace();
            }
        }
        if (crashDetailBean.f18186U != null && crashDetailBean.f18186U.length > 0) {
            if (akVar.f18415q == null) {
                akVar.f18415q = new ArrayList<>();
            }
            akVar.f18415q.add(new C3932aj((byte) 1, "userExtraByteData", crashDetailBean.f18186U));
            C3971x.m5866c("attach extraData", new Object[0]);
        }
        akVar.f18416r = new HashMap();
        Map<String, String> map = akVar.f18416r;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(crashDetailBean.f18168C);
        map.put("A9", sb2.toString());
        Map<String, String> map2 = akVar.f18416r;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(crashDetailBean.f18169D);
        map2.put("A11", sb3.toString());
        Map<String, String> map3 = akVar.f18416r;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(crashDetailBean.f18170E);
        map3.put("A10", sb4.toString());
        akVar.f18416r.put("A23", crashDetailBean.f18195f);
        akVar.f18416r.put("A7", aVar.f18105g);
        akVar.f18416r.put("A6", aVar.m6234o());
        akVar.f18416r.put("A5", aVar.m6235n());
        akVar.f18416r.put("A22", aVar.m6242h());
        Map<String, String> map4 = akVar.f18416r;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(crashDetailBean.f18172G);
        map4.put("A2", sb5.toString());
        Map<String, String> map5 = akVar.f18416r;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(crashDetailBean.f18171F);
        map5.put("A1", sb6.toString());
        akVar.f18416r.put("A24", aVar.f18106h);
        Map<String, String> map6 = akVar.f18416r;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(crashDetailBean.f18173H);
        map6.put("A17", sb7.toString());
        akVar.f18416r.put("A25", aVar.m6242h());
        akVar.f18416r.put("A15", aVar.m6231r());
        Map<String, String> map7 = akVar.f18416r;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(aVar.m6230s());
        map7.put("A13", sb8.toString());
        akVar.f18416r.put("A34", crashDetailBean.f18166A);
        if (aVar.f18122x != null) {
            akVar.f18416r.put("productIdentify", aVar.f18122x);
        }
        try {
            akVar.f18416r.put("A26", URLEncoder.encode(crashDetailBean.f18174I, "utf-8"));
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
        }
        if (crashDetailBean.f18191b == 1) {
            akVar.f18416r.put("A27", crashDetailBean.f18176K);
            akVar.f18416r.put("A28", crashDetailBean.f18175J);
            Map<String, String> map8 = akVar.f18416r;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(crashDetailBean.f18200k);
            map8.put("A29", sb9.toString());
        }
        akVar.f18416r.put("A30", crashDetailBean.f18177L);
        Map<String, String> map9 = akVar.f18416r;
        StringBuilder sb10 = new StringBuilder();
        sb10.append(crashDetailBean.f18178M);
        map9.put("A18", sb10.toString());
        Map<String, String> map10 = akVar.f18416r;
        StringBuilder sb11 = new StringBuilder();
        sb11.append(!crashDetailBean.f18179N);
        map10.put("A36", sb11.toString());
        Map<String, String> map11 = akVar.f18416r;
        StringBuilder sb12 = new StringBuilder();
        sb12.append(aVar.f18115q);
        map11.put("F02", sb12.toString());
        Map<String, String> map12 = akVar.f18416r;
        StringBuilder sb13 = new StringBuilder();
        sb13.append(aVar.f18116r);
        map12.put("F03", sb13.toString());
        akVar.f18416r.put("F04", aVar.m6248e());
        Map<String, String> map13 = akVar.f18416r;
        StringBuilder sb14 = new StringBuilder();
        sb14.append(aVar.f18117s);
        map13.put("F05", sb14.toString());
        akVar.f18416r.put("F06", aVar.f18114p);
        akVar.f18416r.put("F08", aVar.f18120v);
        akVar.f18416r.put("F09", aVar.f18121w);
        Map<String, String> map14 = akVar.f18416r;
        StringBuilder sb15 = new StringBuilder();
        sb15.append(aVar.f18118t);
        map14.put("F10", sb15.toString());
        if (crashDetailBean.f18182Q >= 0) {
            Map<String, String> map15 = akVar.f18416r;
            StringBuilder sb16 = new StringBuilder();
            sb16.append(crashDetailBean.f18182Q);
            map15.put("C01", sb16.toString());
        }
        if (crashDetailBean.f18183R >= 0) {
            Map<String, String> map16 = akVar.f18416r;
            StringBuilder sb17 = new StringBuilder();
            sb17.append(crashDetailBean.f18183R);
            map16.put("C02", sb17.toString());
        }
        if (crashDetailBean.f18184S != null && crashDetailBean.f18184S.size() > 0) {
            for (Map.Entry<String, String> entry2 : crashDetailBean.f18184S.entrySet()) {
                akVar.f18416r.put("C03_" + entry2.getKey(), entry2.getValue());
            }
        }
        if (crashDetailBean.f18185T != null && crashDetailBean.f18185T.size() > 0) {
            for (Map.Entry<String, String> entry3 : crashDetailBean.f18185T.entrySet()) {
                akVar.f18416r.put("C04_" + entry3.getKey(), entry3.getValue());
            }
        }
        akVar.f18417s = null;
        if (crashDetailBean.f18180O != null && crashDetailBean.f18180O.size() > 0) {
            akVar.f18417s = crashDetailBean.f18180O;
            C3971x.m5871a("setted message size %d", Integer.valueOf(akVar.f18417s.size()));
        }
        Object[] objArr2 = new Object[12];
        objArr2[0] = crashDetailBean.f18203n;
        objArr2[1] = crashDetailBean.f18192c;
        objArr2[2] = aVar.m6248e();
        objArr2[3] = Long.valueOf((crashDetailBean.f18207r - crashDetailBean.f18178M) / 1000);
        objArr2[4] = Boolean.valueOf(crashDetailBean.f18200k);
        objArr2[5] = Boolean.valueOf(crashDetailBean.f18179N);
        objArr2[6] = Boolean.valueOf(crashDetailBean.f18199j);
        if (crashDetailBean.f18191b == 1) {
            z = true;
        }
        objArr2[7] = Boolean.valueOf(z);
        objArr2[8] = Integer.valueOf(crashDetailBean.f18209t);
        objArr2[9] = crashDetailBean.f18208s;
        objArr2[10] = Boolean.valueOf(crashDetailBean.f18193d);
        objArr2[11] = Integer.valueOf(akVar.f18416r.size());
        C3971x.m5866c("%s rid:%s sess:%s ls:%ds isR:%b isF:%b isM:%b isN:%b mc:%d ,%s ,isUp:%b ,vm:%d", objArr2);
        return akVar;
    }

    /* renamed from: a */
    private static C3932aj m6146a(String str, Context context, String str2) {
        FileInputStream fileInputStream;
        Throwable th;
        if (str2 == null || context == null) {
            C3971x.m5865d("rqdp{  createZipAttachment sourcePath == null || context == null ,pls check}", new Object[0]);
            return null;
        }
        C3971x.m5866c("zip %s", str2);
        File file = new File(str2);
        File file2 = new File(context.getCacheDir(), str);
        if (!C3975z.m5833a(file, file2, (int) GLMapStaticValue.TMC_REFRESH_TIMELIMIT)) {
            C3971x.m5865d("zip fail!", new Object[0]);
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
            C3971x.m5866c("read bytes :%d", Integer.valueOf(byteArray.length));
            C3932aj ajVar = new C3932aj((byte) 2, file2.getName(), byteArray);
            try {
                fileInputStream.close();
            } catch (IOException e) {
                if (!C3971x.m5870a(e)) {
                    e.printStackTrace();
                }
            }
            if (file2.exists()) {
                C3971x.m5866c("del tmp", new Object[0]);
                file2.delete();
            }
            return ajVar;
        } catch (Throwable th3) {
            th = th3;
            try {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        if (!C3971x.m5870a(e2)) {
                            e2.printStackTrace();
                        }
                    }
                }
                if (file2.exists()) {
                    C3971x.m5866c("del tmp", new Object[0]);
                    file2.delete();
                }
                return null;
            } catch (Throwable th4) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        if (!C3971x.m5870a(e3)) {
                            e3.printStackTrace();
                        }
                    }
                }
                if (file2.exists()) {
                    C3971x.m5866c("del tmp", new Object[0]);
                    file2.delete();
                }
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public static void m6145a(String str, String str2, String str3, String str4, String str5, CrashDetailBean crashDetailBean) {
        String str6;
        C3888a b = C3888a.m6258b();
        if (b != null) {
            C3971x.m5864e("#++++++++++Record By Bugly++++++++++#", new Object[0]);
            C3971x.m5864e("# You can use Bugly(http:\\\\bugly.qq.com) to get more Crash Detail!", new Object[0]);
            C3971x.m5864e("# PKG NAME: %s", b.f18101c);
            C3971x.m5864e("# APP VER: %s", b.f18108j);
            C3971x.m5864e("# SDK VER: %s", b.f18104f);
            C3971x.m5864e("# LAUNCH TIME: %s", C3975z.m5823a(new Date(C3888a.m6258b().f18084a)));
            C3971x.m5864e("# CRASH TYPE: %s", str);
            C3971x.m5864e("# CRASH TIME: %s", str2);
            C3971x.m5864e("# CRASH PROCESS: %s", str3);
            C3971x.m5864e("# CRASH THREAD: %s", str4);
            if (crashDetailBean != null) {
                C3971x.m5864e("# REPORT ID: %s", crashDetailBean.f18192c);
                Object[] objArr = new Object[2];
                objArr[0] = b.m6240i();
                objArr[1] = b.m6230s().booleanValue() ? "ROOTED" : "UNROOT";
                C3971x.m5864e("# CRASH DEVICE: %s %s", objArr);
                C3971x.m5864e("# RUNTIME AVAIL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.f18168C), Long.valueOf(crashDetailBean.f18169D), Long.valueOf(crashDetailBean.f18170E));
                C3971x.m5864e("# RUNTIME TOTAL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.f18171F), Long.valueOf(crashDetailBean.f18172G), Long.valueOf(crashDetailBean.f18173H));
                if (!C3975z.m5828a(crashDetailBean.f18176K)) {
                    C3971x.m5864e("# EXCEPTION FIRED BY %s %s", crashDetailBean.f18176K, crashDetailBean.f18175J);
                } else if (crashDetailBean.f18191b == 3) {
                    Object[] objArr2 = new Object[1];
                    if (crashDetailBean.f18181P == null) {
                        str6 = "null";
                    } else {
                        str6 = crashDetailBean.f18181P.get("BUGLY_CR_01");
                    }
                    objArr2[0] = str6;
                    C3971x.m5864e("# EXCEPTION ANR MESSAGE:\n %s", objArr2);
                }
            }
            if (!C3975z.m5828a(str5)) {
                C3971x.m5864e("# CRASH STACK: ", new Object[0]);
                C3971x.m5864e(str5, new Object[0]);
            }
            C3971x.m5864e("#++++++++++++++++++++++++++++++++++++++++++#", new Object[0]);
        }
    }
}
