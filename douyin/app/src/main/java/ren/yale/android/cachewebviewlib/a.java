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

/* compiled from: AssetsLoader.java */
/* loaded from: classes2.dex */
class a {
    private static volatile a f;

    /* renamed from: a  reason: collision with root package name */
    private Context f10601a;

    /* renamed from: b  reason: collision with root package name */
    private CopyOnWriteArraySet<String> f10602b;

    /* renamed from: c  reason: collision with root package name */
    private String f10603c = "";

    /* renamed from: d  reason: collision with root package name */
    private boolean f10604d = false;
    private boolean e = false;

    /* compiled from: AssetsLoader.java */
    /* renamed from: ren.yale.android.cachewebviewlib.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0398a implements Runnable {
        RunnableC0398a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.f(aVar.f10603c);
        }
    }

    a() {
    }

    public static a c() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private void d(String str) {
        int indexOf;
        String str2 = this.f10603c + File.separator;
        if (!TextUtils.isEmpty(this.f10603c) && (indexOf = str.indexOf(str2)) >= 0) {
            str = str.substring(indexOf + str2.length());
        }
        this.f10602b.add(str);
    }

    private String e(String str) {
        try {
            String path = new URL(str).getPath();
            return (!path.startsWith("/") || path.length() == 1) ? path : path.substring(1);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a f(String str) {
        try {
            LinkedList linkedList = new LinkedList();
            for (String str2 : this.f10601a.getAssets().list(str)) {
                String str3 = str + File.separator + str2;
                if (this.f10601a.getAssets().list(str3).length == 0) {
                    d(str3);
                } else {
                    linkedList.add(str3);
                }
            }
            while (!linkedList.isEmpty() && !this.f10604d) {
                String str4 = (String) linkedList.removeFirst();
                String[] list = this.f10601a.getAssets().list(str4);
                if (list.length == 0) {
                    d(str4);
                } else {
                    for (String str5 : list) {
                        if (this.f10601a.getAssets().list(str4 + File.separator + str5).length == 0) {
                            d(str4 + File.separator + str5);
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

    public InputStream b(String str) {
        String e = e(str);
        if (TextUtils.isEmpty(e)) {
            return null;
        }
        if (this.e) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.f10602b;
            if (copyOnWriteArraySet != null) {
                Iterator<String> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (e.endsWith(next)) {
                        if (TextUtils.isEmpty(this.f10603c)) {
                            return a(next);
                        }
                        return a(this.f10603c + File.separator + next);
                    }
                }
            }
            return null;
        } else if (TextUtils.isEmpty(this.f10603c)) {
            return a(e);
        } else {
            return a(this.f10603c + File.separator + e);
        }
    }

    public a a(boolean z) {
        this.e = z;
        return this;
    }

    public a a(Context context) {
        this.f10601a = context;
        this.f10602b = new CopyOnWriteArraySet<>();
        this.f10604d = false;
        return this;
    }

    public void a() {
        this.f10604d = true;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = this.f10602b;
        if (copyOnWriteArraySet != null && copyOnWriteArraySet.size() > 0) {
            this.f10602b.clear();
        }
    }

    public a c(String str) {
        this.f10603c = str;
        return this;
    }

    public InputStream a(String str) {
        try {
            return this.f10601a.getAssets().open(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public a b() {
        if (this.e && this.f10602b.size() == 0) {
            new Thread(new RunnableC0398a()).start();
        }
        return this;
    }
}
