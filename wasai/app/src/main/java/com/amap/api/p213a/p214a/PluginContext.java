package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: com.amap.api.a.a.fo */
/* loaded from: classes.dex */
public class PluginContext extends ContextThemeWrapper {

    /* renamed from: d */
    private static final String[] f9707d = {"android.widget", "android.webkit", "android.app"};

    /* renamed from: b */
    private LayoutInflater f9709b;

    /* renamed from: c */
    private ClassLoader f9710c;

    /* renamed from: e */
    private C2082a f9711e = new C2082a();

    /* renamed from: f */
    private LayoutInflater.Factory f9712f = new LayoutInflater.Factory() { // from class: com.amap.api.a.a.fo.1
        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return PluginContext.this.m15127a(str, context, attributeSet);
        }
    };

    /* renamed from: a */
    private Resources f9708a = ServiceUtils.m15126a();

    public PluginContext(Context context, int i, ClassLoader classLoader) {
        super(context, i);
        this.f9710c = classLoader;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.f9708a;
        return resources != null ? resources : super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.f9709b == null) {
            LayoutInflater layoutInflater = (LayoutInflater) super.getSystemService(str);
            if (layoutInflater != null) {
                this.f9709b = layoutInflater.cloneInContext(this);
            }
            this.f9709b.setFactory(this.f9712f);
            this.f9709b = this.f9709b.cloneInContext(this);
        }
        return this.f9709b;
    }

    /* compiled from: PluginContext.java */
    /* renamed from: com.amap.api.a.a.fo$a */
    /* loaded from: classes.dex */
    public class C2082a {

        /* renamed from: a */
        public HashSet<String> f9714a = new HashSet<>();

        /* renamed from: b */
        public HashMap<String, Constructor<?>> f9715b = new HashMap<>();

        public C2082a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m15127a(java.lang.String r12, android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r11 = this;
            com.amap.api.a.a.fo$a r0 = r11.f9711e
            java.util.HashSet<java.lang.String> r0 = r0.f9714a
            boolean r0 = r0.contains(r12)
            r1 = 0
            if (r0 == 0) goto L_0x000c
            return r1
        L_0x000c:
            com.amap.api.a.a.fo$a r0 = r11.f9711e
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<?>> r0 = r0.f9715b
            java.lang.Object r0 = r0.get(r12)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L_0x008b
            java.lang.String r5 = "api.navi"
            boolean r5 = r12.contains(r5)     // Catch: Throwable -> 0x0067
            if (r5 == 0) goto L_0x002a
            java.lang.ClassLoader r5 = r11.f9710c     // Catch: Throwable -> 0x0067
            java.lang.Class r5 = r5.loadClass(r12)     // Catch: Throwable -> 0x0067
            goto L_0x0051
        L_0x002a:
            java.lang.String[] r5 = com.amap.api.p213a.p214a.PluginContext.f9707d     // Catch: Throwable -> 0x0067
            int r6 = r5.length     // Catch: Throwable -> 0x0067
            r7 = 0
        L_0x002e:
            if (r7 >= r6) goto L_0x0050
            r8 = r5[r7]     // Catch: Throwable -> 0x0067
            java.lang.ClassLoader r9 = r11.f9710c     // Catch: Throwable -> 0x004d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: Throwable -> 0x004d
            r10.<init>()     // Catch: Throwable -> 0x004d
            r10.append(r8)     // Catch: Throwable -> 0x004d
            java.lang.String r8 = "."
            r10.append(r8)     // Catch: Throwable -> 0x004d
            r10.append(r12)     // Catch: Throwable -> 0x004d
            java.lang.String r8 = r10.toString()     // Catch: Throwable -> 0x004d
            java.lang.Class r5 = r9.loadClass(r8)     // Catch: Throwable -> 0x004d
            goto L_0x0051
        L_0x004d:
            int r7 = r7 + 1
            goto L_0x002e
        L_0x0050:
            r5 = r1
        L_0x0051:
            if (r5 != 0) goto L_0x0054
            goto L_0x0061
        L_0x0054:
            java.lang.Class<android.view.ViewStub> r6 = android.view.ViewStub.class
            if (r5 != r6) goto L_0x0059
            goto L_0x0061
        L_0x0059:
            java.lang.ClassLoader r6 = r5.getClassLoader()     // Catch: Throwable -> 0x0068
            java.lang.ClassLoader r7 = r11.f9710c     // Catch: Throwable -> 0x0068
            if (r6 == r7) goto L_0x0064
        L_0x0061:
            r6 = r5
            r5 = 0
            goto L_0x006a
        L_0x0064:
            r6 = r5
            r5 = 1
            goto L_0x006a
        L_0x0067:
            r5 = r1
        L_0x0068:
            r6 = r5
            r5 = 0
        L_0x006a:
            if (r5 != 0) goto L_0x0074
            com.amap.api.a.a.fo$a r13 = r11.f9711e
            java.util.HashSet<java.lang.String> r13 = r13.f9714a
            r13.add(r12)
            return r1
        L_0x0074:
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: Throwable -> 0x008a
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            r5[r4] = r7     // Catch: Throwable -> 0x008a
            java.lang.Class<android.util.AttributeSet> r7 = android.util.AttributeSet.class
            r5[r3] = r7     // Catch: Throwable -> 0x008a
            java.lang.reflect.Constructor r0 = r6.getConstructor(r5)     // Catch: Throwable -> 0x008a
            com.amap.api.a.a.fo$a r5 = r11.f9711e     // Catch: Throwable -> 0x008a
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<?>> r5 = r5.f9715b     // Catch: Throwable -> 0x008a
            r5.put(r12, r0)     // Catch: Throwable -> 0x008a
            goto L_0x008b
        L_0x008a:
        L_0x008b:
            if (r0 == 0) goto L_0x009b
            java.lang.Object[] r12 = new java.lang.Object[r2]     // Catch: Throwable -> 0x009a
            r12[r4] = r13     // Catch: Throwable -> 0x009a
            r12[r3] = r14     // Catch: Throwable -> 0x009a
            java.lang.Object r12 = r0.newInstance(r12)     // Catch: Throwable -> 0x009a
            android.view.View r12 = (android.view.View) r12     // Catch: Throwable -> 0x009a
            goto L_0x009c
        L_0x009a:
            return r1
        L_0x009b:
            r12 = r1
        L_0x009c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.PluginContext.m15127a(java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }
}
