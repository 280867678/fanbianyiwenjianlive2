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
import p006b.p007a.C0880j;
import p006b.p028g.p030e.p031a.AbstractMenuC1041a;
import p006b.p028g.p038l.AbstractC1097b;
import p006b.p028g.p038l.C1144i;

/* renamed from: b.a.o.g */
/* loaded from: classes.dex */
public class C0909g extends MenuInflater {

    /* renamed from: a */
    static final Class<?>[] f4777a;

    /* renamed from: b */
    static final Class<?>[] f4778b;

    /* renamed from: c */
    final Object[] f4779c;

    /* renamed from: d */
    final Object[] f4780d;

    /* renamed from: e */
    Context f4781e;

    /* renamed from: f */
    private Object f4782f;

    /* renamed from: b.a.o.g$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC0910a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private static final Class<?>[] f4783a = {MenuItem.class};

        /* renamed from: b */
        private Object f4784b;

        /* renamed from: c */
        private Method f4785c;

        public MenuItem$OnMenuItemClickListenerC0910a(Object obj, String str) {
            this.f4784b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f4785c = cls.getMethod(str, f4783a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f4785c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f4785c.invoke(this.f4784b, menuItem)).booleanValue();
                }
                this.f4785c.invoke(this.f4784b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: b.a.o.g$b */
    /* loaded from: classes.dex */
    public class C0911b {

        /* renamed from: A */
        AbstractC1097b f4786A;

        /* renamed from: B */
        private CharSequence f4787B;

        /* renamed from: C */
        private CharSequence f4788C;

        /* renamed from: D */
        private ColorStateList f4789D = null;

        /* renamed from: E */
        private PorterDuff.Mode f4790E = null;

        /* renamed from: a */
        private Menu f4792a;

        /* renamed from: b */
        private int f4793b;

        /* renamed from: c */
        private int f4794c;

        /* renamed from: d */
        private int f4795d;

        /* renamed from: e */
        private int f4796e;

        /* renamed from: f */
        private boolean f4797f;

        /* renamed from: g */
        private boolean f4798g;

        /* renamed from: h */
        private boolean f4799h;

        /* renamed from: i */
        private int f4800i;

        /* renamed from: j */
        private int f4801j;

        /* renamed from: k */
        private CharSequence f4802k;

        /* renamed from: l */
        private CharSequence f4803l;

        /* renamed from: m */
        private int f4804m;

        /* renamed from: n */
        private char f4805n;

        /* renamed from: o */
        private int f4806o;

        /* renamed from: p */
        private char f4807p;

        /* renamed from: q */
        private int f4808q;

        /* renamed from: r */
        private int f4809r;

        /* renamed from: s */
        private boolean f4810s;

        /* renamed from: t */
        private boolean f4811t;

        /* renamed from: u */
        private boolean f4812u;

        /* renamed from: v */
        private int f4813v;

        /* renamed from: w */
        private int f4814w;

        /* renamed from: x */
        private String f4815x;

        /* renamed from: y */
        private String f4816y;

        /* renamed from: z */
        private String f4817z;

        public C0911b(Menu menu) {
            C0909g.this = r1;
            this.f4792a = menu;
            m23668h();
        }

        /* renamed from: c */
        private char m23673c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: e */
        private <T> T m23671e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C0909g.this.f4781e.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        /* renamed from: i */
        private void m23667i(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f4810s).setVisible(this.f4811t).setEnabled(this.f4812u).setCheckable(this.f4809r >= 1).setTitleCondensed(this.f4803l).setIcon(this.f4804m);
            int i = this.f4813v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f4817z != null) {
                if (C0909g.this.f4781e.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC0910a(C0909g.this.m23677b(), this.f4817z));
            }
            if (this.f4809r >= 2) {
                if (menuItem instanceof C0130i) {
                    ((C0130i) menuItem).m27158t(true);
                } else if (menuItem instanceof MenuItemC0132j) {
                    ((MenuItemC0132j) menuItem).m27151h(true);
                }
            }
            String str = this.f4815x;
            if (str != null) {
                menuItem.setActionView((View) m23671e(str, C0909g.f4777a, C0909g.this.f4779c));
                z = true;
            }
            int i2 = this.f4814w;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            AbstractC1097b abstractC1097b = this.f4786A;
            if (abstractC1097b != null) {
                C1144i.m22693a(menuItem, abstractC1097b);
            }
            C1144i.m22691c(menuItem, this.f4787B);
            C1144i.m22687g(menuItem, this.f4788C);
            C1144i.m22692b(menuItem, this.f4805n, this.f4806o);
            C1144i.m22688f(menuItem, this.f4807p, this.f4808q);
            PorterDuff.Mode mode = this.f4790E;
            if (mode != null) {
                C1144i.m22689e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f4789D;
            if (colorStateList != null) {
                C1144i.m22690d(menuItem, colorStateList);
            }
        }

        /* renamed from: a */
        public void m23675a() {
            this.f4799h = true;
            m23667i(this.f4792a.add(this.f4793b, this.f4800i, this.f4801j, this.f4802k));
        }

        /* renamed from: b */
        public SubMenu m23674b() {
            this.f4799h = true;
            SubMenu addSubMenu = this.f4792a.addSubMenu(this.f4793b, this.f4800i, this.f4801j, this.f4802k);
            m23667i(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean m23672d() {
            return this.f4799h;
        }

        /* renamed from: f */
        public void m23670f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = C0909g.this.f4781e.obtainStyledAttributes(attributeSet, C0880j.f4626t1);
            this.f4793b = obtainStyledAttributes.getResourceId(C0880j.f4636v1, 0);
            this.f4794c = obtainStyledAttributes.getInt(C0880j.f4646x1, 0);
            this.f4795d = obtainStyledAttributes.getInt(C0880j.f4651y1, 0);
            this.f4796e = obtainStyledAttributes.getInt(C0880j.f4656z1, 0);
            this.f4797f = obtainStyledAttributes.getBoolean(C0880j.f4641w1, true);
            this.f4798g = obtainStyledAttributes.getBoolean(C0880j.f4631u1, true);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public void m23669g(AttributeSet attributeSet) {
            C0242g0 m26736u = C0242g0.m26736u(C0909g.this.f4781e, attributeSet, C0880j.f4400A1);
            this.f4800i = m26736u.m26743n(C0880j.f4415D1, 0);
            this.f4801j = (m26736u.m26746k(C0880j.f4430G1, this.f4794c) & (-65536)) | (m26736u.m26746k(C0880j.f4435H1, this.f4795d) & 65535);
            this.f4802k = m26736u.m26741p(C0880j.f4440I1);
            this.f4803l = m26736u.m26741p(C0880j.f4445J1);
            this.f4804m = m26736u.m26743n(C0880j.f4405B1, 0);
            this.f4805n = m23673c(m26736u.m26742o(C0880j.f4450K1));
            this.f4806o = m26736u.m26746k(C0880j.f4485R1, 4096);
            this.f4807p = m23673c(m26736u.m26742o(C0880j.f4455L1));
            this.f4808q = m26736u.m26746k(C0880j.f4505V1, 4096);
            int i = C0880j.f4460M1;
            this.f4809r = m26736u.m26738s(i) ? m26736u.m26756a(i, false) : this.f4796e;
            this.f4810s = m26736u.m26756a(C0880j.f4420E1, false);
            this.f4811t = m26736u.m26756a(C0880j.f4425F1, this.f4797f);
            this.f4812u = m26736u.m26756a(C0880j.f4410C1, this.f4798g);
            this.f4813v = m26736u.m26746k(C0880j.f4510W1, -1);
            this.f4817z = m26736u.m26742o(C0880j.f4465N1);
            this.f4814w = m26736u.m26743n(C0880j.f4470O1, 0);
            this.f4815x = m26736u.m26742o(C0880j.f4480Q1);
            String m26742o = m26736u.m26742o(C0880j.f4475P1);
            this.f4816y = m26742o;
            boolean z = m26742o != null;
            if (z && this.f4814w == 0 && this.f4815x == null) {
                this.f4786A = (AbstractC1097b) m23671e(m26742o, C0909g.f4778b, C0909g.this.f4780d);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f4786A = null;
            }
            this.f4787B = m26736u.m26741p(C0880j.f4490S1);
            this.f4788C = m26736u.m26741p(C0880j.f4515X1);
            int i2 = C0880j.f4500U1;
            if (m26736u.m26738s(i2)) {
                this.f4790E = C0268r.m26576e(m26736u.m26746k(i2, -1), this.f4790E);
            } else {
                this.f4790E = null;
            }
            int i3 = C0880j.f4495T1;
            if (m26736u.m26738s(i3)) {
                this.f4789D = m26736u.m26754c(i3);
            } else {
                this.f4789D = null;
            }
            m26736u.m26734w();
            this.f4799h = false;
        }

        /* renamed from: h */
        public void m23668h() {
            this.f4793b = 0;
            this.f4794c = 0;
            this.f4795d = 0;
            this.f4796e = 0;
            this.f4797f = true;
            this.f4798g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f4777a = clsArr;
        f4778b = clsArr;
    }

    public C0909g(Context context) {
        super(context);
        this.f4781e = context;
        Object[] objArr = {context};
        this.f4779c = objArr;
        this.f4780d = objArr;
    }

    /* renamed from: a */
    private Object m23678a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m23678a(((ContextWrapper) obj).getBaseContext()) : obj;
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
        r0.m23668h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
        if (r0.m23672d() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        r15 = r0.f4786A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
        if (r15 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
        if (r15.mo22869a() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
        r0.m23674b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        r0.m23675a();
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
        r0.m23670f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
        if (r15.equals("item") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
        r0.m23669g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
        if (r15.equals("menu") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
        m23676c(r13, r14, r0.m23674b());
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
    private void m23676c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        C0911b c0911b = new C0911b(menu);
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
    Object m23677b() {
        if (this.f4782f == null) {
            this.f4782f = m23678a(this.f4781e);
        }
        return this.f4782f;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof AbstractMenuC1041a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f4781e.getResources().getLayout(i);
                    m23676c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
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
