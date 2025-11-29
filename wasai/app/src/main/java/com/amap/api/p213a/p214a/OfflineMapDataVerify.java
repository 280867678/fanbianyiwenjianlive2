package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.amap.api.a.a.ak */
/* loaded from: classes.dex */
public class OfflineMapDataVerify extends Thread {

    /* renamed from: a */
    private Context f8661a;

    /* renamed from: b */
    private OfflineDBOperation f8662b;

    public OfflineMapDataVerify(Context context) {
        this.f8661a = context;
        this.f8662b = OfflineDBOperation.m16043a(context);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        m16114a();
    }

    /* renamed from: a */
    private UpdateItem m16113a(File file) {
        String a = C2044en.m15409a(file);
        UpdateItem arVar = new UpdateItem();
        arVar.m16060b(a);
        return arVar;
    }

    /* renamed from: a */
    private void m16114a() {
        UpdateItem a;
        String c;
        int indexOf;
        String c2;
        int indexOf2;
        String c3;
        int indexOf3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<UpdateItem> a2 = this.f8662b.m16044a();
        m16110a(arrayList, "vmap/");
        m16110a(arrayList, "map/");
        m16108b(arrayList, "map/");
        ArrayList<String> b = m16109b();
        Iterator<UpdateItem> it2 = a2.iterator();
        while (it2.hasNext()) {
            UpdateItem next = it2.next();
            if (!(next == null || next.m16054d() == null)) {
                if (next.f8698l == 4 || next.f8698l == 7) {
                    boolean contains = arrayList.contains(next.m16046i());
                    if (!(contains || (c = Utility.m15965c(next.m16048g())) == null || (indexOf = arrayList.indexOf(c)) == -1)) {
                        arrayList.set(indexOf, next.m16046i());
                        contains = true;
                    }
                    if (!contains) {
                        this.f8662b.m16034b(next);
                    }
                } else {
                    boolean z = false;
                    if (next.f8698l == 0 || next.f8698l == 1) {
                        if (b.contains(next.m16050f()) || b.contains(next.m16046i())) {
                            z = true;
                        }
                        if (!(z || (c2 = Utility.m15965c(next.m16048g())) == null || (indexOf2 = b.indexOf(c2)) == -1)) {
                            b.set(indexOf2, next.m16046i());
                            z = true;
                        }
                        if (!z) {
                            this.f8662b.m16034b(next);
                        }
                    } else if (next.f8698l == 3 && next.m16047h() != 0) {
                        if (b.contains(next.m16050f()) || b.contains(next.m16046i())) {
                            z = true;
                        }
                        if (!(z || (c3 = Utility.m15965c(next.m16048g())) == null || (indexOf3 = b.indexOf(c3)) == -1)) {
                            b.set(indexOf3, next.m16046i());
                            z = true;
                        }
                        if (!z) {
                            this.f8662b.m16034b(next);
                        }
                    }
                }
            }
        }
        Iterator<String> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            if (!m16111a(next2, a2) && (a = m16112a(next2)) != null) {
                this.f8662b.m16042a(a);
            }
        }
        OfflineDownloadManager a3 = OfflineDownloadManager.m16157a(this.f8661a);
        if (a3 != null) {
            a3.m16147a((ArrayList<UpdateItem>) null);
        }
    }

    /* renamed from: a */
    private UpdateItem m16112a(String str) {
        if (str.equals("quanguo")) {
            str = "quanguogaiyaotu";
        }
        OfflineDownloadManager a = OfflineDownloadManager.m16157a(this.f8661a);
        if (a == null) {
            return null;
        }
        String f = a.m16128f(str);
        File[] listFiles = new File(C2044en.m15379c(this.f8661a)).listFiles();
        if (listFiles == null) {
            return null;
        }
        UpdateItem arVar = null;
        for (File file : listFiles) {
            if (!(!((file.getName().contains(f) || file.getName().contains(str)) && file.getName().endsWith(".zip.tmp.dt")) || (arVar = m16113a(file)) == null || arVar.m16054d() == null)) {
                return arVar;
            }
        }
        return arVar;
    }

    /* renamed from: a */
    private boolean m16111a(String str, ArrayList<UpdateItem> arrayList) {
        Iterator<UpdateItem> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (str.equals(it2.next().m16046i())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m16110a(ArrayList<String> arrayList, String str) {
        File[] listFiles;
        String name;
        int lastIndexOf;
        File file = new File(C2044en.m15389b(this.f8661a) + str);
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.getName().endsWith(".dat") && (lastIndexOf = (name = file2.getName()).lastIndexOf(46)) > -1 && lastIndexOf < name.length()) {
                    String substring = name.substring(0, lastIndexOf);
                    if (!arrayList.contains(substring)) {
                        arrayList.add(substring);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m16108b(ArrayList<String> arrayList, String str) {
        File[] listFiles;
        String[] list;
        File file = new File(C2044en.m15434a(this.f8661a) + str);
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    if (!TextUtils.isEmpty(name) && (list = file2.list()) != null) {
                        boolean z = true;
                        if (list.length >= 1 && !arrayList.contains(name)) {
                            if (name.equals("a0")) {
                                int length = list.length;
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        z = false;
                                        break;
                                    } else if ("m1.ans".equals(list[i])) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            } else {
                                boolean z2 = false;
                                boolean z3 = false;
                                for (String str2 : list) {
                                    if ("m1.ans".equals(str2)) {
                                        z2 = true;
                                    }
                                    if ("m3.ans".equals(str2)) {
                                        z3 = true;
                                    }
                                }
                                if (!z2 || !z3) {
                                    z = false;
                                }
                            }
                            if (z) {
                                arrayList.add(name);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private ArrayList<String> m16109b() {
        File[] listFiles;
        String name;
        int lastIndexOf;
        ArrayList<String> arrayList = new ArrayList<>();
        File file = new File(C2044en.m15379c(this.f8661a));
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return arrayList;
        }
        for (File file2 : listFiles) {
            if (file2.getName().endsWith(".zip") && (lastIndexOf = (name = file2.getName()).lastIndexOf(46)) > -1 && lastIndexOf < name.length()) {
                arrayList.add(name.substring(0, lastIndexOf));
            }
        }
        return arrayList;
    }
}
