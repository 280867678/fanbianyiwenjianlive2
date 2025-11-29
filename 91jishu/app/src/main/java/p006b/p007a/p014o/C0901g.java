package p006b.p007a.p014o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.MenuItemC0132j;
import androidx.appcompat.widget.C0242g0;
import androidx.appcompat.widget.C0268r;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p007a.C0872j;
import p006b.p028g.p030e.p031a.AbstractMenuC1033a;
import p006b.p028g.p038l.AbstractC1089b;
import p006b.p028g.p038l.C1136i;

/* renamed from: b.a.o.g */
/* loaded from: classes.dex */
public class C0901g extends MenuInflater {

    /* renamed from: a */
    static final Class<?>[] f4792a;

    /* renamed from: b */
    static final Class<?>[] f4793b;

    /* renamed from: c */
    final Object[] f4794c;

    /* renamed from: d */
    final Object[] f4795d;

    /* renamed from: e */
    Context f4796e;

    /* renamed from: f */
    private Object f4797f;

    /* renamed from: b.a.o.g$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC0902a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private static final Class<?>[] f4798a = {MenuItem.class};

        /* renamed from: b */
        private Object f4799b;

        /* renamed from: c */
        private Method f4800c;

        public MenuItem$OnMenuItemClickListenerC0902a(Object obj, String str) {
            this.f4799b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f4800c = cls.getMethod(str, f4798a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f4800c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f4800c.invoke(this.f4799b, menuItem)).booleanValue();
                }
                this.f4800c.invoke(this.f4799b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: b.a.o.g$b */
    /* loaded from: classes.dex */
    public class C0903b {

        /* renamed from: A */
        AbstractC1089b f4801A;

        /* renamed from: B */
        private CharSequence f4802B;

        /* renamed from: C */
        private CharSequence f4803C;

        /* renamed from: D */
        private ColorStateList f4804D = null;

        /* renamed from: E */
        private PorterDuff.Mode f4805E = null;

        /* renamed from: a */
        private Menu f4807a;

        /* renamed from: b */
        private int f4808b;

        /* renamed from: c */
        private int f4809c;

        /* renamed from: d */
        private int f4810d;

        /* renamed from: e */
        private int f4811e;

        /* renamed from: f */
        private boolean f4812f;

        /* renamed from: g */
        private boolean f4813g;

        /* renamed from: h */
        private boolean f4814h;

        /* renamed from: i */
        private int f4815i;

        /* renamed from: j */
        private int f4816j;

        /* renamed from: k */
        private CharSequence f4817k;

        /* renamed from: l */
        private CharSequence f4818l;

        /* renamed from: m */
        private int f4819m;

        /* renamed from: n */
        private char f4820n;

        /* renamed from: o */
        private int f4821o;

        /* renamed from: p */
        private char f4822p;

        /* renamed from: q */
        private int f4823q;

        /* renamed from: r */
        private int f4824r;

        /* renamed from: s */
        private boolean f4825s;

        /* renamed from: t */
        private boolean f4826t;

        /* renamed from: u */
        private boolean f4827u;

        /* renamed from: v */
        private int f4828v;

        /* renamed from: w */
        private int f4829w;

        /* renamed from: x */
        private String f4830x;

        /* renamed from: y */
        private String f4831y;

        /* renamed from: z */
        private String f4832z;

        public C0903b(Menu menu) {
            C0901g.this = r1;
            this.f4807a = menu;
            m22623h();
        }

        /* renamed from: c */
        private char m22628c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: e */
        private <T> T m22626e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C0901g.this.f4796e.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        /* renamed from: i */
        private void m22622i(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f4825s).setVisible(this.f4826t).setEnabled(this.f4827u).setCheckable(this.f4824r >= 1).setTitleCondensed(this.f4818l).setIcon(this.f4819m);
            int i = this.f4828v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f4832z != null) {
                if (C0901g.this.f4796e.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC0902a(C0901g.this.m22632b(), this.f4832z));
            }
            if (this.f4824r >= 2) {
                if (menuItem instanceof C0130i) {
                    ((C0130i) menuItem).m26123t(true);
                } else if (menuItem instanceof MenuItemC0132j) {
                    ((MenuItemC0132j) menuItem).m26116h(true);
                }
            }
            String str = this.f4830x;
            if (str != null) {
                menuItem.setActionView((View) m22626e(str, C0901g.f4792a, C0901g.this.f4794c));
                z = true;
            }
            int i2 = this.f4829w;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            AbstractC1089b abstractC1089b = this.f4801A;
            if (abstractC1089b != null) {
                C1136i.m21648a(menuItem, abstractC1089b);
            }
            C1136i.m21646c(menuItem, this.f4802B);
            C1136i.m21642g(menuItem, this.f4803C);
            C1136i.m21647b(menuItem, this.f4820n, this.f4821o);
            C1136i.m21643f(menuItem, this.f4822p, this.f4823q);
            PorterDuff.Mode mode = this.f4805E;
            if (mode != null) {
                C1136i.m21644e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f4804D;
            if (colorStateList != null) {
                C1136i.m21645d(menuItem, colorStateList);
            }
        }

        /* renamed from: a */
        public void m22630a() {
            this.f4814h = true;
            m22622i(this.f4807a.add(this.f4808b, this.f4815i, this.f4816j, this.f4817k));
        }

        /* renamed from: b */
        public SubMenu m22629b() {
            this.f4814h = true;
            SubMenu addSubMenu = this.f4807a.addSubMenu(this.f4808b, this.f4815i, this.f4816j, this.f4817k);
            m22622i(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean m22627d() {
            return this.f4814h;
        }

        /* renamed from: f */
        public void m22625f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = C0901g.this.f4796e.obtainStyledAttributes(attributeSet, C0872j.f4641t1);
            this.f4808b = obtainStyledAttributes.getResourceId(C0872j.f4651v1, 0);
            this.f4809c = obtainStyledAttributes.getInt(C0872j.f4661x1, 0);
            this.f4810d = obtainStyledAttributes.getInt(C0872j.f4666y1, 0);
            this.f4811e = obtainStyledAttributes.getInt(C0872j.f4671z1, 0);
            this.f4812f = obtainStyledAttributes.getBoolean(C0872j.f4656w1, true);
            this.f4813g = obtainStyledAttributes.getBoolean(C0872j.f4646u1, true);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public void m22624g(AttributeSet attributeSet) {
            C0242g0 m25701u = C0242g0.m25701u(C0901g.this.f4796e, attributeSet, C0872j.f4415A1);
            this.f4815i = m25701u.m25708n(C0872j.f4430D1, 0);
            this.f4816j = (m25701u.m25711k(C0872j.f4445G1, this.f4809c) & (-65536)) | (m25701u.m25711k(C0872j.f4450H1, this.f4810d) & 65535);
            this.f4817k = m25701u.m25706p(C0872j.f4455I1);
            this.f4818l = m25701u.m25706p(C0872j.f4460J1);
            this.f4819m = m25701u.m25708n(C0872j.f4420B1, 0);
            this.f4820n = m22628c(m25701u.m25707o(C0872j.f4465K1));
            this.f4821o = m25701u.m25711k(C0872j.f4500R1, 4096);
            this.f4822p = m22628c(m25701u.m25707o(C0872j.f4470L1));
            this.f4823q = m25701u.m25711k(C0872j.f4520V1, 4096);
            int i = C0872j.f4475M1;
            this.f4824r = m25701u.m25703s(i) ? m25701u.m25721a(i, false) : this.f4811e;
            this.f4825s = m25701u.m25721a(C0872j.f4435E1, false);
            this.f4826t = m25701u.m25721a(C0872j.f4440F1, this.f4812f);
            this.f4827u = m25701u.m25721a(C0872j.f4425C1, this.f4813g);
            this.f4828v = m25701u.m25711k(C0872j.f4525W1, -1);
            this.f4832z = m25701u.m25707o(C0872j.f4480N1);
            this.f4829w = m25701u.m25708n(C0872j.f4485O1, 0);
            this.f4830x = m25701u.m25707o(C0872j.f4495Q1);
            String m25707o = m25701u.m25707o(C0872j.f4490P1);
            this.f4831y = m25707o;
            boolean z = m25707o != null;
            if (z && this.f4829w == 0 && this.f4830x == null) {
                this.f4801A = (AbstractC1089b) m22626e(m25707o, C0901g.f4793b, C0901g.this.f4795d);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f4801A = null;
            }
            this.f4802B = m25701u.m25706p(C0872j.f4505S1);
            this.f4803C = m25701u.m25706p(C0872j.f4530X1);
            int i2 = C0872j.f4515U1;
            if (m25701u.m25703s(i2)) {
                this.f4805E = C0268r.m25541e(m25701u.m25711k(i2, -1), this.f4805E);
            } else {
                this.f4805E = null;
            }
            int i3 = C0872j.f4510T1;
            if (m25701u.m25703s(i3)) {
                this.f4804D = m25701u.m25719c(i3);
            } else {
                this.f4804D = null;
            }
            m25701u.m25699w();
            this.f4814h = false;
        }

        /* renamed from: h */
        public void m22623h() {
            this.f4808b = 0;
            this.f4809c = 0;
            this.f4810d = 0;
            this.f4811e = 0;
            this.f4812f = true;
            this.f4813g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f4792a = clsArr;
        f4793b = clsArr;
    }

    public C0901g(Context context) {
        super(context);
        this.f4796e = context;
        Object[] objArr = {context};
        this.f4794c = objArr;
        this.f4795d = objArr;
    }

    /* renamed from: a */
    private Object m22633a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m22633a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
        if (r15 == 2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
        if (r15 == 3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
        if (r7 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        if (r15.equals(r8) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        r8 = null;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        if (r15.equals("group") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        r0.m22623h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
        if (r0.m22627d() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        r15 = r0.f4801A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
        if (r15 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
        if (r15.mo21824a() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
        r0.m22629b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        r0.m22630a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
        if (r15.equals("menu") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
        if (r7 == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
        if (r15.equals("group") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
        r0.m22625f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
        if (r15.equals("item") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
        r0.m22624g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
        if (r15.equals("menu") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
        m22631c(r13, r14, r0.m22629b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
        r8 = null;
        r6 = false;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
        if (r6 != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
        if (r15 == 1) goto L60;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m22631c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        C0903b c0903b = new C0903b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            }
        }
    }

    /* renamed from: b */
    Object m22632b() {
        if (this.f4797f == null) {
            this.f4797f = m22633a(this.f4796e);
        }
        return this.f4797f;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof AbstractMenuC1033a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f4796e.getResources().getLayout(i);
                    m22631c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (XmlPullParserException e) {
                    throw new InflateException("Error inflating menu XML", e);
                }
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }
}
