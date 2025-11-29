package com.umeng.socialize.p418c;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.umeng.socialize.utils.C16508g;
import com.umeng.socialize.utils.C16509h;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.socialize.c.b */
/* loaded from: classes5.dex */
public final class C16308b {

    /* renamed from: a */
    private static C16308b f50870a = null;

    /* renamed from: e */
    private static String f50871e = "";

    /* renamed from: b */
    private Map<String, Integer> f50872b = new HashMap();

    /* renamed from: c */
    private Context f50873c;

    /* renamed from: d */
    private Map<String, C16309a> f50874d;

    private C16308b(Context context) {
        this.f50873c = null;
        this.f50873c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static synchronized C16308b m23283a(Context context) {
        C16308b bVar;
        synchronized (C16308b.class) {
            if (f50870a == null) {
                f50870a = new C16308b(context);
            }
            bVar = f50870a;
        }
        return bVar;
    }

    /* renamed from: a */
    public int m23280a(String str) {
        return m23281a(this.f50873c, C6639b.f21514j, str);
    }

    /* renamed from: b */
    public int m23278b(String str) {
        return m23281a(this.f50873c, "id", str);
    }

    /* renamed from: c */
    public int m23276c(String str) {
        return m23281a(this.f50873c, "drawable", str);
    }

    /* renamed from: d */
    public int m23275d(String str) {
        return m23281a(this.f50873c, C6639b.f21512h, str);
    }

    /* renamed from: e */
    public int m23274e(String str) {
        return m23281a(this.f50873c, "string", str);
    }

    /* renamed from: f */
    public int m23273f(String str) {
        return m23281a(this.f50873c, C6639b.f21530z, str);
    }

    /* renamed from: g */
    public int m23272g(String str) {
        return m23281a(this.f50873c, "dimen", str);
    }

    /* renamed from: h */
    public int m23271h(String str) {
        return m23281a(this.f50873c, ShareConstants.DEXMODE_RAW, str);
    }

    /* renamed from: i */
    public int m23270i(String str) {
        return m23281a(this.f50873c, "anim", str);
    }

    /* renamed from: j */
    public int m23269j(String str) {
        return m23281a(this.f50873c, "styleable", str);
    }

    public C16308b(Context context, Map<String, C16309a> map) {
        this.f50873c = null;
        this.f50874d = map;
        this.f50873c = context;
    }

    /* renamed from: a */
    public static int m23281a(Context context, String str, String str2) {
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(f50871e)) {
            f50871e = context.getPackageName();
        }
        int identifier = resources.getIdentifier(str2, str, f50871e);
        if (identifier > 0) {
            return identifier;
        }
        throw new RuntimeException(C16508g.m22510a(C16508g.m22509a(f50871e, str, str2), C16509h.f51798E));
    }

    /* renamed from: a */
    public static String m23282a(Context context, String str) {
        return context.getString(m23281a(context, "string", str));
    }

    /* renamed from: a */
    public synchronized Map<String, C16309a> m23284a() {
        if (this.f50874d == null) {
            return this.f50874d;
        }
        for (String str : this.f50874d.keySet()) {
            C16309a aVar = this.f50874d.get(str);
            aVar.f50878d = m23281a(this.f50873c, aVar.f50875a, aVar.f50876b);
            aVar.f50877c = true;
        }
        return this.f50874d;
    }

    /* renamed from: com.umeng.socialize.c.b$a */
    /* loaded from: classes5.dex */
    public static class C16309a {

        /* renamed from: a */
        public String f50875a;

        /* renamed from: b */
        public String f50876b;

        /* renamed from: c */
        public boolean f50877c = false;

        /* renamed from: d */
        public int f50878d;

        public C16309a(String str, String str2) {
            this.f50875a = str;
            this.f50876b = str2;
        }
    }

    /* renamed from: b */
    public static int[] m23279b(Context context, String str) {
        return m23277c(context, str);
    }

    /* renamed from: c */
    private static final int[] m23277c(Context context, String str) {
        Field[] fields;
        try {
            for (Field field : Class.forName(context.getPackageName() + ".R$styleable").getFields()) {
                if (field.getName().equals(str)) {
                    return (int[]) field.get(null);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }
}
