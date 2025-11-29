package ren.yale.android.cachewebviewlib.i;

import android.text.TextUtils;
import java.util.HashSet;

/* compiled from: CacheExtensionConfig.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static HashSet f10621c = new C0399a();

    /* renamed from: d  reason: collision with root package name */
    private static HashSet f10622d = new b();

    /* renamed from: a  reason: collision with root package name */
    private HashSet f10623a = new HashSet(f10621c);

    /* renamed from: b  reason: collision with root package name */
    private HashSet f10624b = new HashSet(f10622d);

    /* compiled from: CacheExtensionConfig.java */
    /* renamed from: ren.yale.android.cachewebviewlib.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static class C0399a extends HashSet {
        C0399a() {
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
    }

    /* compiled from: CacheExtensionConfig.java */
    /* loaded from: classes2.dex */
    static class b extends HashSet {
        b() {
            add("mp4");
            add("mp3");
            add("ogg");
            add("avi");
            add("wmv");
            add("flv");
            add("rmvb");
            add("3gp");
        }
    }

    private static void a(HashSet hashSet, String str) {
        if (!TextUtils.isEmpty(str)) {
            hashSet.add(str.replace(".", "").toLowerCase().trim());
        }
    }

    private static void b(HashSet hashSet, String str) {
        if (!TextUtils.isEmpty(str)) {
            hashSet.remove(str.replace(".", "").toLowerCase().trim());
        }
    }

    public static void f(String str) {
        a(f10621c, str);
    }

    public static void g(String str) {
        b(f10621c, str);
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("html") || str.toLowerCase().contains("htm");
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f10622d.contains(str)) {
            return true;
        }
        return this.f10624b.contains(str.toLowerCase().trim());
    }

    public a e(String str) {
        b(this.f10623a, str);
        return this;
    }

    public a a(String str) {
        a(this.f10623a, str);
        return this;
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.toLowerCase().trim();
        if (f10621c.contains(trim)) {
            return true;
        }
        return this.f10623a.contains(trim);
    }

    public void a() {
        b();
    }

    public void b() {
        this.f10623a.clear();
    }
}
