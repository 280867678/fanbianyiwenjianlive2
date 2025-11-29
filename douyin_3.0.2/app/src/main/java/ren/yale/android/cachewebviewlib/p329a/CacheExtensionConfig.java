package ren.yale.android.cachewebviewlib.p329a;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashSet;

/* renamed from: ren.yale.android.cachewebviewlib.a.a */
/* loaded from: classes2.dex */
public class CacheExtensionConfig {

    /* renamed from: a */
    private static HashSet f34026a = new HashSet() { // from class: ren.yale.android.cachewebviewlib.a.a.1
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
            add(MimeTypes.f18429c);
            add("conf");
            add("webp");
        }
    };

    /* renamed from: b */
    private static HashSet f34027b = new HashSet() { // from class: ren.yale.android.cachewebviewlib.a.a.2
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
    private HashSet f34028c = new HashSet(f34026a);

    /* renamed from: d */
    private HashSet f34029d = new HashSet(f34027b);

    /* renamed from: a */
    public static void m574a(String str) {
        m573a(f34026a, str);
    }

    /* renamed from: b */
    public static void m571b(String str) {
        m570b(f34026a, str);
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
        if (f34027b.contains(str)) {
            return true;
        }
        return this.f34029d.contains(str.toLowerCase().trim());
    }

    /* renamed from: d */
    public boolean m568d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.toLowerCase().trim();
        if (f34026a.contains(trim)) {
            return true;
        }
        return this.f34028c.contains(trim);
    }

    /* renamed from: e */
    public CacheExtensionConfig m567e(String str) {
        m573a(this.f34028c, str);
        return this;
    }

    /* renamed from: f */
    public CacheExtensionConfig m566f(String str) {
        m570b(this.f34028c, str);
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
        this.f34028c.clear();
    }
}
