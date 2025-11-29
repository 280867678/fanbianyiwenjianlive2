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
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.view.menu.MenuItemC0122j;
import androidx.appcompat.widget.C0231g0;
import androidx.appcompat.widget.C0257r;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p007a.C0854j;
import p006b.p028g.p030e.p031a.AbstractMenuC1015a;
import p006b.p028g.p038l.AbstractC1071b;
import p006b.p028g.p038l.C1118i;

/* renamed from: b.a.o.g */
/* loaded from: classes.dex */
public class C0883g extends MenuInflater {

    /* renamed from: a */
    static final Class<?>[] f4786a;

    /* renamed from: b */
    static final Class<?>[] f4787b;

    /* renamed from: c */
    final Object[] f4788c;

    /* renamed from: d */
    final Object[] f4789d;

    /* renamed from: e */
    Context f4790e;

    /* renamed from: f */
    private Object f4791f;

    /* renamed from: b.a.o.g$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC0884a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private static final Class<?>[] f4792a = {MenuItem.class};

        /* renamed from: b */
        private Object f4793b;

        /* renamed from: c */
        private Method f4794c;

        public MenuItem$OnMenuItemClickListenerC0884a(Object obj, String str) {
            this.f4793b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f4794c = cls.getMethod(str, f4792a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f4794c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f4794c.invoke(this.f4793b, menuItem)).booleanValue();
                }
                this.f4794c.invoke(this.f4793b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: b.a.o.g$b */
    /* loaded from: classes.dex */
    public class C0885b {

        /* renamed from: A */
        AbstractC1071b f4795A;

        /* renamed from: B */
        private CharSequence f4796B;

        /* renamed from: C */
        private CharSequence f4797C;

        /* renamed from: D */
        private ColorStateList f4798D = null;

        /* renamed from: E */
        private PorterDuff.Mode f4799E = null;

        /* renamed from: a */
        private Menu f4801a;

        /* renamed from: b */
        private int f4802b;

        /* renamed from: c */
        private int f4803c;

        /* renamed from: d */
        private int f4804d;

        /* renamed from: e */
        private int f4805e;

        /* renamed from: f */
        private boolean f4806f;

        /* renamed from: g */
        private boolean f4807g;

        /* renamed from: h */
        private boolean f4808h;

        /* renamed from: i */
        private int f4809i;

        /* renamed from: j */
        private int f4810j;

        /* renamed from: k */
        private CharSequence f4811k;

        /* renamed from: l */
        private CharSequence f4812l;

        /* renamed from: m */
        private int f4813m;

        /* renamed from: n */
        private char f4814n;

        /* renamed from: o */
        private int f4815o;

        /* renamed from: p */
        private char f4816p;

        /* renamed from: q */
        private int f4817q;

        /* renamed from: r */
        private int f4818r;

        /* renamed from: s */
        private boolean f4819s;

        /* renamed from: t */
        private boolean f4820t;

        /* renamed from: u */
        private boolean f4821u;

        /* renamed from: v */
        private int f4822v;

        /* renamed from: w */
        private int f4823w;

        /* renamed from: x */
        private String f4824x;

        /* renamed from: y */
        private String f4825y;

        /* renamed from: z */
        private String f4826z;

        public C0885b(Menu menu) {
            C0883g.this = r1;
            this.f4801a = menu;
            mo5194h();
        }

        /* renamed from: c */
        private char m5006c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: e */
        private <T> T m5007e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C0883g.this.f4790e.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        /* renamed from: i */
        private void m5008i(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f4819s).setVisible(this.f4820t).setEnabled(this.f4821u).setCheckable(this.f4818r >= 1).setTitleCondensed(this.f4812l).setIcon(this.f4813m);
            int i = this.f4822v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f4826z != null) {
                if (C0883g.this.f4790e.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC0884a(C0883g.this.mo5186b(), this.f4826z));
            }
            if (this.f4818r >= 2) {
                if (menuItem instanceof C0120i) {
                    ((C0120i) menuItem).mo735t(true);
                } else if (menuItem instanceof MenuItemC0122j) {
                    ((MenuItemC0122j) menuItem).mo765h(true);
                }
            }
            String str = this.f4824x;
            if (str != null) {
                menuItem.setActionView((View) m5007e(str, C0883g.f4786a, C0883g.this.f4788c));
                z = true;
            }
            int i2 = this.f4823w;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            AbstractC1071b abstractC1071b = this.f4795A;
            if (abstractC1071b != null) {
                C1118i.m6199a(menuItem, abstractC1071b);
            }
            C1118i.m6201c(menuItem, this.f4796B);
            C1118i.m6205g(menuItem, this.f4797C);
            C1118i.m6200b(menuItem, this.f4814n, this.f4815o);
            C1118i.m6204f(menuItem, this.f4816p, this.f4817q);
            PorterDuff.Mode mode = this.f4799E;
            if (mode != null) {
                C1118i.m6203e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f4798D;
            if (colorStateList != null) {
                C1118i.m6202d(menuItem, colorStateList);
            }
        }

        /* renamed from: a */
        public void mo5189a() {
            this.f4808h = true;
            m5008i(this.f4801a.add(this.f4802b, this.f4809i, this.f4810j, this.f4811k));
        }

        /* renamed from: b */
        public SubMenu mo5190b() {
            this.f4808h = true;
            SubMenu addSubMenu = this.f4801a.addSubMenu(this.f4802b, this.f4809i, this.f4810j, this.f4811k);
            m5008i(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean mo5191d() {
            return this.f4808h;
        }

        /* renamed from: f */
        public void mo5192f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = C0883g.this.f4790e.obtainStyledAttributes(attributeSet, C0854j.f4635t1);
            this.f4802b = obtainStyledAttributes.getResourceId(C0854j.f4645v1, 0);
            this.f4803c = obtainStyledAttributes.getInt(C0854j.f4655x1, 0);
            this.f4804d = obtainStyledAttributes.getInt(C0854j.f4660y1, 0);
            this.f4805e = obtainStyledAttributes.getInt(C0854j.f4665z1, 0);
            this.f4806f = obtainStyledAttributes.getBoolean(C0854j.f4650w1, true);
            this.f4807g = obtainStyledAttributes.getBoolean(C0854j.f4640u1, true);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public void mo5193g(AttributeSet attributeSet) {
            C0231g0 m1192u = C0231g0.m1192u(C0883g.this.f4790e, attributeSet, C0854j.f4409A1);
            this.f4809i = m1192u.mo1713n(C0854j.f4424D1, 0);
            this.f4810j = (m1192u.mo1710k(C0854j.f4439G1, this.f4803c) & (-65536)) | (m1192u.mo1710k(C0854j.f4444H1, this.f4804d) & 65535);
            this.f4811k = m1192u.mo1715p(C0854j.f4449I1);
            this.f4812l = m1192u.mo1715p(C0854j.f4454J1);
            this.f4813m = m1192u.mo1713n(C0854j.f4414B1, 0);
            this.f4814n = m5006c(m1192u.mo1714o(C0854j.f4459K1));
            this.f4815o = m1192u.mo1710k(C0854j.f4494R1, 4096);
            this.f4816p = m5006c(m1192u.mo1714o(C0854j.f4464L1));
            this.f4817q = m1192u.mo1710k(C0854j.f4514V1, 4096);
            int i = C0854j.f4469M1;
            this.f4818r = m1192u.mo1718s(i) ? m1192u.mo1700a(i, false) : this.f4805e;
            this.f4819s = m1192u.mo1700a(C0854j.f4429E1, false);
            this.f4820t = m1192u.mo1700a(C0854j.f4434F1, this.f4806f);
            this.f4821u = m1192u.mo1700a(C0854j.f4419C1, this.f4807g);
            this.f4822v = m1192u.mo1710k(C0854j.f4519W1, -1);
            this.f4826z = m1192u.mo1714o(C0854j.f4474N1);
            this.f4823w = m1192u.mo1713n(C0854j.f4479O1, 0);
            this.f4824x = m1192u.mo1714o(C0854j.f4489Q1);
            String mo1714o = m1192u.mo1714o(C0854j.f4484P1);
            this.f4825y = mo1714o;
            boolean z = mo1714o != null;
            if (z && this.f4823w == 0 && this.f4824x == null) {
                this.f4795A = (AbstractC1071b) m5007e(mo1714o, C0883g.f4787b, C0883g.this.f4789d);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f4795A = null;
            }
            this.f4796B = m1192u.mo1715p(C0854j.f4499S1);
            this.f4797C = m1192u.mo1715p(C0854j.f4524X1);
            int i2 = C0854j.f4509U1;
            if (m1192u.mo1718s(i2)) {
                this.f4799E = C0257r.m1404e(m1192u.mo1710k(i2, -1), this.f4799E);
            } else {
                this.f4799E = null;
            }
            int i3 = C0854j.f4504T1;
            if (m1192u.mo1718s(i3)) {
                this.f4798D = m1192u.mo1702c(i3);
            } else {
                this.f4798D = null;
            }
            m1192u.mo1719w();
            this.f4808h = false;
        }

        /* renamed from: h */
        public void mo5194h() {
            this.f4802b = 0;
            this.f4803c = 0;
            this.f4804d = 0;
            this.f4805e = 0;
            this.f4806f = true;
            this.f4807g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f4786a = clsArr;
        f4787b = clsArr;
    }

    public C0883g(Context context) {
        super(context);
        this.f4790e = context;
        Object[] objArr = {context};
        this.f4788c = objArr;
        this.f4789d = objArr;
    }

    /* renamed from: a */
    private Object m5003a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m5003a(((ContextWrapper) obj).getBaseContext()) : obj;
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
        r0.mo5194h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
        if (r0.mo5191d() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        r15 = r0.f4795A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
        if (r15 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
        if (r15.mo799a() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
        r0.mo5190b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        r0.mo5189a();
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
        r0.mo5192f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
        if (r15.equals("item") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
        r0.mo5193g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
        if (r15.equals("menu") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
        m5004c(r13, r14, r0.mo5190b());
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
    private void m5004c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        C0885b c0885b = new C0885b(menu);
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
    Object mo5186b() {
        if (this.f4791f == null) {
            this.f4791f = m5003a(this.f4790e);
        }
        return this.f4791f;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof AbstractMenuC1015a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f4790e.getResources().getLayout(i);
                    m5004c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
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
