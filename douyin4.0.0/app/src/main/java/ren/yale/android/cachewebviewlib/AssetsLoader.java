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
    private static volatile AssetsLoader f37537a;

    /* renamed from: b */
    private Context f37538b;

    /* renamed from: c */
    private CopyOnWriteArraySet<String> f37539c;

    /* renamed from: d */
    private String f37540d = "";

    /* renamed from: e */
    private boolean f37541e = false;

    /* renamed from: f */
    private boolean f37542f = false;

    AssetsLoader() {
    }

    /* renamed from: a */
    public static AssetsLoader m588a() {
        if (f37537a == null) {
            synchronized (AssetsLoader.class) {
                if (f37537a == null) {
                    f37537a = new AssetsLoader();
                }
            }
        }
        return f37537a;
    }

    /* renamed from: a */
    public AssetsLoader m583a(boolean z) {
        this.f37542f = z;
        return this;
    }

    /* renamed from: a */
    public AssetsLoader m587a(Context context) {
        this.f37538b = context;
        this.f37539c = new CopyOnWriteArraySet<>();
        this.f37541e = false;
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
        if (this.f37542f) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.f37539c;
            if (copyOnWriteArraySet != null) {
                Iterator<String> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (d.endsWith(next)) {
                        if (TextUtils.isEmpty(this.f37540d)) {
                            return m579c(next);
                        }
                        return m579c(this.f37540d + File.separator + next);
                    }
                }
            }
            return null;
        } else if (TextUtils.isEmpty(this.f37540d)) {
            return m579c(d);
        } else {
            return m579c(this.f37540d + File.separator + d);
        }
    }

    /* renamed from: b */
    public AssetsLoader m581b(String str) {
        this.f37540d = str;
        return this;
    }

    /* renamed from: b */
    public AssetsLoader m582b() {
        if (this.f37542f && this.f37539c.size() == 0) {
            new Thread(new Runnable() { // from class: ren.yale.android.cachewebviewlib.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AssetsLoader aVar = AssetsLoader.this;
                    aVar.m576f(aVar.f37540d);
                }
            }).start();
        }
        return this;
    }

    /* renamed from: c */
    public void m580c() {
        this.f37541e = true;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = this.f37539c;
        if (copyOnWriteArraySet != null && copyOnWriteArraySet.size() > 0) {
            this.f37539c.clear();
        }
    }

    /* renamed from: e */
    private void m577e(String str) {
        int indexOf;
        String str2 = this.f37540d + File.separator;
        if (!TextUtils.isEmpty(this.f37540d) && (indexOf = str.indexOf(str2)) >= 0) {
            str = str.substring(indexOf + str2.length());
        }
        this.f37539c.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public AssetsLoader m576f(String str) {
        try {
            LinkedList linkedList = new LinkedList();
            for (String str2 : this.f37538b.getAssets().list(str)) {
                String str3 = str + File.separator + str2;
                if (this.f37538b.getAssets().list(str3).length == 0) {
                    m577e(str3);
                } else {
                    linkedList.add(str3);
                }
            }
            while (!linkedList.isEmpty() && !this.f37541e) {
                String str4 = (String) linkedList.removeFirst();
                String[] list = this.f37538b.getAssets().list(str4);
                if (list.length == 0) {
                    m577e(str4);
                } else {
                    for (String str5 : list) {
                        if (this.f37538b.getAssets().list(str4 + File.separator + str5).length == 0) {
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
            return this.f37538b.getAssets().open(str);
        } catch (IOException unused) {
            return null;
        }
    }
}
