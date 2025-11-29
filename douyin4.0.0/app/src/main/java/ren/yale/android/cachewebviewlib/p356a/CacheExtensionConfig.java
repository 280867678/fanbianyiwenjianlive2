package ren.yale.android.cachewebviewlib.p356a;

import android.text.TextUtils;
import java.util.HashSet;

/* renamed from: ren.yale.android.cachewebviewlib.a.a */
/* loaded from: classes2.dex */
public class CacheExtensionConfig {

    /* renamed from: a */
    private static HashSet f37544a = new HashSet() { // from class: ren.yale.android.cachewebviewlib.a.a.1
        {
            add("js");
            add("ico");
            add("css");
            add("png");
            add("jpg");
            add("jpeg");
            add("gif");
            add("bmp");
            add("ttf");
            add("woff");
            add("woff2");
            add("otf");
            add("eot");
            add("svg");
            add("xml");
            add("swf");
            add("txt");
            add("text");
            add("conf");
            add("webp");
        }
    };

    /* renamed from: b */
    private static HashSet f37545b = new HashSet() { // from class: ren.yale.android.cachewebviewlib.a.a.2
        {
            add("mp4");
            add("mp3");
            add("ogg");
            add("avi");
            add("wmv");
            add("flv");
            add("rmvb");
            add("3gp");
        }
    };

    /* renamed from: c */
    private HashSet f37546c = new HashSet(f37544a);

    /* renamed from: d */
    private HashSet f37547d = new HashSet(f37545b);

    /* renamed from: a */
    public static void m574a(String str) {
        m573a(f37544a, str);
    }

    /* renamed from: b */
    public static void m571b(String str) {
        m570b(f37544a, str);
    }

    /* renamed from: a */
    private static void m573a(HashSet hashSet, String str) {
        if (!TextUtils.isEmpty(str)) {
            hashSet.add(str.replace(".", "").toLowerCase().trim());
        }
    }

    /* renamed from: b */
    private static void m570b(HashSet hashSet, String str) {
        if (!TextUtils.isEmpty(str)) {
            hashSet.remove(str.replace(".", "").toLowerCase().trim());
        }
    }

    /* renamed from: c */
    public boolean m569c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f37545b.contains(str)) {
            return true;
        }
        return this.f37547d.contains(str.toLowerCase().trim());
    }

    /* renamed from: d */
    public boolean m568d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.toLowerCase().trim();
        if (f37544a.contains(trim)) {
            return true;
        }
        return this.f37546c.contains(trim);
    }

    /* renamed from: e */
    public CacheExtensionConfig m567e(String str) {
        m573a(this.f37546c, str);
        return this;
    }

    /* renamed from: f */
    public CacheExtensionConfig m566f(String str) {
        m570b(this.f37546c, str);
        return this;
    }

    /* renamed from: g */
    public boolean m565g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("html") || str.toLowerCase().contains("htm");
    }

    /* renamed from: a */
    public void m575a() {
        m572b();
    }

    /* renamed from: b */
    public void m572b() {
        this.f37546c.clear();
    }
}
