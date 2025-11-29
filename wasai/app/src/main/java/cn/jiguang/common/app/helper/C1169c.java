package cn.jiguang.common.app.helper;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.C1162c;
import cn.jiguang.common.app.entity.ControlGroup;
import cn.jiguang.common.app.helper.AndroidAppProcess;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p136z.C1297e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* renamed from: cn.jiguang.common.app.helper.c */
/* loaded from: classes.dex */
public class C1169c {

    /* renamed from: a */
    private static final Pattern f6067a = Pattern.compile("^zygote[0-9]*$");

    /* renamed from: a */
    private static int m19601a(LinkedList<String> linkedList, String str, int i) {
        int indexOf = linkedList.indexOf(str);
        int indexOf2 = indexOf == -1 ? linkedList.indexOf(str.toLowerCase(Locale.ENGLISH)) : indexOf;
        return indexOf2 == -1 ? i : indexOf2;
    }

    /* renamed from: a */
    private static C1162c m19602a(String str, Map<String, Integer> map) {
        String[] split;
        int length;
        String str2;
        if (TextUtils.isEmpty(str) || (length = (split = str.split("\\s+")).length) < 3) {
            return null;
        }
        try {
            C1162c cVar = new C1162c();
            if (map != null && !map.isEmpty()) {
                cVar.f6025a = split[map.get(HttpProxyConstants.USER_PROPERTY).intValue()];
                cVar.f6026b = split[map.get("PID").intValue()];
                cVar.f6027c = split[map.get("PPID").intValue()];
                str2 = split[map.get("NAME").intValue()];
                cVar.f6028d = str2;
                return cVar;
            }
            cVar.f6025a = split[0];
            cVar.f6026b = split[1];
            cVar.f6027c = split[2];
            str2 = split[length - 1];
            cVar.f6028d = str2;
            return cVar;
        } catch (Throwable th) {
            C0972a.m20675e("JProcessHelper", "parseCommandResult throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static List<C1162c> m19605a(int i) {
        boolean z;
        try {
            List<String> a = C1297e.m18803a(new String[]{"ps"}, 1);
            if (a != null && !a.isEmpty()) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Map<String, Integer> a2 = m19603a(a.remove(0));
                for (String str : a) {
                    C1162c a3 = m19602a(str, a2);
                    if (a3 != null) {
                        if (i == 3 || !m19600b(a3.f6027c)) {
                            if (!"ps".equals(a3.f6028d)) {
                                m19604a(a3);
                                arrayList.add(a3);
                            }
                        } else if (m19599c(a3.f6028d)) {
                            hashSet.add(a3.f6026b);
                        }
                    }
                }
                if (i != 1 || hashSet.isEmpty()) {
                    return arrayList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (boolean z2 = false; !z2; z2 = z) {
                    Iterator it2 = arrayList.iterator();
                    z = true;
                    while (it2.hasNext()) {
                        C1162c cVar = (C1162c) it2.next();
                        if (hashSet.contains(cVar.f6027c)) {
                            arrayList2.add(cVar);
                            hashSet.add(cVar.f6026b);
                            it2.remove();
                            z = false;
                        }
                    }
                }
                return arrayList2;
            }
            C0972a.m20678b("JProcessHelper", "execute command failed");
            return null;
        } catch (Throwable th) {
            C0972a.m20675e("JProcessHelper", "getRunningProcessInfo throwable:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static Map<String, Integer> m19603a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Collections.addAll(linkedList, str.split("\\s+"));
        int size = linkedList.size() - 1;
        HashMap hashMap = new HashMap();
        int a = m19601a(linkedList, HttpProxyConstants.USER_PROPERTY, 0);
        int a2 = m19601a(linkedList, "PID", 1);
        int a3 = m19601a(linkedList, "PPID", 2);
        int a4 = m19601a(linkedList, "NAME", size);
        if (a == 0 && a2 == 1 && a3 == 2 && a4 == size) {
            return null;
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m19604a(C1162c cVar) {
        String str;
        String str2;
        if (Build.VERSION.SDK_INT < 24 && cVar != null) {
            try {
                AndroidAppProcess androidAppProcess = new AndroidAppProcess(Integer.parseInt(cVar.f6026b));
                cVar.f6029e = androidAppProcess.f6054a ? 1 : 0;
                cVar.f6030f = String.valueOf(androidAppProcess.m19651f().m19689b());
                long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                long j = androidAppProcess.m19651f().m19681j();
                Long.signum(j);
                cVar.f6031g = currentTimeMillis + (j * 10);
                cVar.f6032h = androidAppProcess.m19651f().m19683h();
                cVar.f6033i = androidAppProcess.m19651f().m19682i();
                cVar.f6034j = androidAppProcess.m19651f().m19680k();
                cVar.f6035k = androidAppProcess.m19651f().m19688c();
                try {
                    ControlGroup a = androidAppProcess.m19655b().m19699a("cpuacct");
                    ControlGroup a2 = androidAppProcess.m19655b().m19699a("cpu");
                    cVar.f6036l = a != null ? a.toString() : "";
                    cVar.f6037m = a2 != null ? a2.toString() : "";
                } catch (Throwable unused) {
                }
                cVar.f6038n = androidAppProcess.m19651f().m19687d();
                cVar.f6039o = androidAppProcess.m19651f().m19686e();
                cVar.f6040p = androidAppProcess.m19651f().m19685f();
                cVar.f6041q = androidAppProcess.m19651f().m19684g();
                cVar.f6042r = androidAppProcess.m19651f().m19679l();
                cVar.f6043s = androidAppProcess.m19654c();
                cVar.f6044t = androidAppProcess.m19653d();
                cVar.f6045u = androidAppProcess.m19652e();
            } catch (AndroidAppProcess.C1164a unused2) {
            } catch (IOException unused3) {
                str = "JProcessHelper";
                str2 = "Error reading from /proc/pid.";
                C0972a.m20675e(str, str2);
            } catch (Throwable unused4) {
                str = "JProcessHelper";
                str2 = "process detail info from /proc file failed.";
                C0972a.m20675e(str, str2);
            }
        }
    }

    /* renamed from: b */
    private static boolean m19600b(String str) {
        return str.equals("0") || str.equals("1") || str.equals("2");
    }

    /* renamed from: c */
    private static boolean m19599c(String str) {
        return f6067a.matcher(str).matches();
    }
}
