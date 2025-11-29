package ren.yale.android.cachewebviewlib;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: ren.yale.android.cachewebviewlib.a */
/* loaded from: classes2.dex */
class AssetsLoader {

    /* renamed from: a */
    private static volatile AssetsLoader f34019a;

    /* renamed from: b */
    private Context f34020b;

    /* renamed from: c */
    private CopyOnWriteArraySet<String> f34021c;

    /* renamed from: d */
    private String f34022d = "";

    /* renamed from: e */
    private boolean f34023e = false;

    /* renamed from: f */
    private boolean f34024f = false;

    AssetsLoader() {
    }

    /* renamed from: a */
    public static AssetsLoader m588a() {
        if (f34019a == null) {
            synchronized (AssetsLoader.class) {
                if (f34019a == null) {
                    f34019a = new AssetsLoader();
                }
            }
        }
        return f34019a;
    }

    /* renamed from: a */
    public AssetsLoader m583a(boolean z) {
        this.f34024f = z;
        return this;
    }

    /* renamed from: a */
    public AssetsLoader m587a(Context context) {
        this.f34020b = context;
        this.f34021c = new CopyOnWriteArraySet<>();
        this.f34023e = false;
        return this;
    }

    /* renamed from: d */
    private String m578d(String str) {
        try {
            String path = new URL(str).getPath();
            return (!path.startsWith("/") || path.length() == 1) ? path : path.substring(1);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public InputStream m586a(String str) {
        String d = m578d(str);
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        if (this.f34024f) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.f34021c;
            if (copyOnWriteArraySet != null) {
                Iterator<String> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (d.endsWith(next)) {
                        if (TextUtils.isEmpty(this.f34022d)) {
                            return m579c(next);
                        }
                        return m579c(this.f34022d + File.separator + next);
                    }
                }
            }
            return null;
        } else if (TextUtils.isEmpty(this.f34022d)) {
            return m579c(d);
        } else {
            return m579c(this.f34022d + File.separator + d);
        }
    }

    /* renamed from: b */
    public AssetsLoader m581b(String str) {
        this.f34022d = str;
        return this;
    }

    /* renamed from: b */
    public AssetsLoader m582b() {
        if (this.f34024f && this.f34021c.size() == 0) {
            new Thread(new Runnable() { // from class: ren.yale.android.cachewebviewlib.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AssetsLoader aVar = AssetsLoader.this;
                    aVar.m576f(aVar.f34022d);
                }
            }).start();
        }
        return this;
    }

    /* renamed from: c */
    public void m580c() {
        this.f34023e = true;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = this.f34021c;
        if (copyOnWriteArraySet != null && copyOnWriteArraySet.size() > 0) {
            this.f34021c.clear();
        }
    }

    /* renamed from: e */
    private void m577e(String str) {
        int indexOf;
        String str2 = this.f34022d + File.separator;
        if (!TextUtils.isEmpty(this.f34022d) && (indexOf = str.indexOf(str2)) >= 0) {
            str = str.substring(indexOf + str2.length());
        }
        this.f34021c.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public AssetsLoader m576f(String str) {
        try {
            LinkedList linkedList = new LinkedList();
            for (String str2 : this.f34020b.getAssets().list(str)) {
                String str3 = str + File.separator + str2;
                if (this.f34020b.getAssets().list(str3).length == 0) {
                    m577e(str3);
                } else {
                    linkedList.add(str3);
                }
            }
            while (!linkedList.isEmpty() && !this.f34023e) {
                String str4 = (String) linkedList.removeFirst();
                String[] list = this.f34020b.getAssets().list(str4);
                if (list.length == 0) {
                    m577e(str4);
                } else {
                    for (String str5 : list) {
                        if (this.f34020b.getAssets().list(str4 + File.separator + str5).length == 0) {
                            m577e(str4 + File.separator + str5);
                        } else {
                            linkedList.add(str4 + File.separator + str5);
                        }
                    }
                }
            }
        } catch (IOException unused) {
        }
        return this;
    }

    /* renamed from: c */
    public InputStream m579c(String str) {
        try {
            return this.f34020b.getAssets().open(str);
        } catch (IOException unused) {
            return null;
        }
    }
}
