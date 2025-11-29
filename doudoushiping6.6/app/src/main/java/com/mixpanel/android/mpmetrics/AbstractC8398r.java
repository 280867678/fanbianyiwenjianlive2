package com.mixpanel.android.mpmetrics;

import android.R;
import android.content.Context;
import android.util.SparseArray;
import com.mixpanel.android.util.C8435f;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mixpanel.android.mpmetrics.r */
/* loaded from: classes3.dex */
public abstract class AbstractC8398r implements AbstractC8397q {

    /* renamed from: d */
    private static final String f27138d = "MixpanelAPI.RsrcReader";

    /* renamed from: a */
    private final Context f27139a;

    /* renamed from: b */
    private final Map<String, Integer> f27140b = new HashMap();

    /* renamed from: c */
    private final SparseArray<String> f27141c = new SparseArray<>();

    /* renamed from: a */
    protected abstract Class<?> mo42501a();

    /* renamed from: a */
    protected abstract String mo42500a(Context context);

    /* renamed from: com.mixpanel.android.mpmetrics.r$b */
    /* loaded from: classes3.dex */
    public static class C8400b extends AbstractC8398r {

        /* renamed from: a */
        private final String f27143a;

        public C8400b(String str, Context context) {
            super(context);
            this.f27143a = str;
            m42503b();
        }

        @Override // com.mixpanel.android.mpmetrics.AbstractC8398r
        /* renamed from: a */
        protected Class<?> mo42501a() {
            return R.id.class;
        }

        @Override // com.mixpanel.android.mpmetrics.AbstractC8398r
        /* renamed from: a */
        protected String mo42500a(Context context) {
            return this.f27143a + ".R$id";
        }
    }

    /* renamed from: com.mixpanel.android.mpmetrics.r$a */
    /* loaded from: classes4.dex */
    public static class C8399a extends AbstractC8398r {

        /* renamed from: a */
        private final String f27142a;

        /* JADX INFO: Access modifiers changed from: protected */
        public C8399a(String str, Context context) {
            super(context);
            this.f27142a = str;
            m42503b();
        }

        @Override // com.mixpanel.android.mpmetrics.AbstractC8398r
        /* renamed from: a */
        protected Class<?> mo42501a() {
            return R.drawable.class;
        }

        @Override // com.mixpanel.android.mpmetrics.AbstractC8398r
        /* renamed from: a */
        protected String mo42500a(Context context) {
            return this.f27142a + ".R$drawable";
        }
    }

    protected AbstractC8398r(Context context) {
        this.f27139a = context;
    }

    @Override // com.mixpanel.android.mpmetrics.AbstractC8397q
    /* renamed from: a */
    public boolean mo42504a(String str) {
        return this.f27140b.containsKey(str);
    }

    @Override // com.mixpanel.android.mpmetrics.AbstractC8397q
    /* renamed from: b */
    public int mo42502b(String str) {
        return this.f27140b.get(str).intValue();
    }

    @Override // com.mixpanel.android.mpmetrics.AbstractC8397q
    /* renamed from: a */
    public String mo42506a(int i) {
        return this.f27141c.get(i);
    }

    /* renamed from: a */
    private static void m42505a(Class<?> cls, String str, Map<String, Integer> map) {
        Field[] fields;
        try {
            for (Field field : cls.getFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == Integer.TYPE) {
                    try {
                        String name = field.getName();
                        int i = field.getInt(null);
                        if (str != null) {
                            name = str + C16737c.f52579I + name;
                        }
                        map.put(name, Integer.valueOf(i));
                    } catch (ArrayIndexOutOfBoundsException e) {
                        C8435f.m42384e(f27138d, "Can't read built-in id name from " + cls.getName(), e);
                    }
                }
            }
        } catch (IllegalAccessException e2) {
            C8435f.m42384e(f27138d, "Can't read built-in id names from " + cls.getName(), e2);
        }
    }

    /* renamed from: b */
    protected void m42503b() {
        this.f27140b.clear();
        this.f27141c.clear();
        m42505a(mo42501a(), "android", this.f27140b);
        String a = mo42500a(this.f27139a);
        try {
            m42505a(Class.forName(a), null, this.f27140b);
        } catch (ClassNotFoundException unused) {
            C8435f.m42387d(f27138d, "Can't load names for Android view ids from '" + a + "', ids by name will not be available in the events editor.");
            C8435f.m42389c(f27138d, "You may be missing a Resources class for your package due to your proguard configuration, or you may be using an applicationId in your build that isn't the same as the package declared in your AndroidManifest.xml file.\nIf you're using proguard, you can fix this issue by adding the following to your proguard configuration:\n\n-keep class **.R$* {\n    <fields>;\n}\n\nIf you're not using proguard, or if your proguard configuration already contains the directive above, you can add the following to your AndroidManifest.xml file to explicitly point the Mixpanel library to the appropriate library for your resources class:\n\n<meta-data android:name=\"com.mixpanel.android.MPConfig.ResourcePackageName\" android:value=\"YOUR_PACKAGE_NAME\" />\n\nwhere YOUR_PACKAGE_NAME is the same string you use for the \"package\" attribute in your <manifest> tag.");
        }
        for (Map.Entry<String, Integer> entry : this.f27140b.entrySet()) {
            this.f27141c.put(entry.getValue().intValue(), entry.getKey());
        }
    }
}
