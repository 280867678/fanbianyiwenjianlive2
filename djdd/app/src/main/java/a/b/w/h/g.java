package a.b.w.h;

import a.b.a.b0;
import a.b.a.o0;
import a.b.w.a.a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.support.v4.view.m;
import android.support.v7.view.menu.k;
import android.support.v7.view.menu.l;
import android.support.v7.widget.x;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.heytap.mcssdk.n.d;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: SupportMenuInflater.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    static final String f870e = "SupportMenuInflater";

    /* renamed from: f  reason: collision with root package name */
    private static final String f871f = "menu";

    /* renamed from: g  reason: collision with root package name */
    private static final String f872g = "group";

    /* renamed from: h  reason: collision with root package name */
    private static final String f873h = "item";

    /* renamed from: i  reason: collision with root package name */
    static final int f874i = 0;

    /* renamed from: j  reason: collision with root package name */
    static final Class<?>[] f875j = {Context.class};

    /* renamed from: k  reason: collision with root package name */
    static final Class<?>[] f876k = f875j;

    /* renamed from: a  reason: collision with root package name */
    final Object[] f877a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f878b;

    /* renamed from: c  reason: collision with root package name */
    Context f879c;

    /* renamed from: d  reason: collision with root package name */
    private Object f880d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f881c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f882a;

        /* renamed from: b  reason: collision with root package name */
        private Method f883b;

        public a(Object obj, String str) {
            this.f882a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f883b = cls.getMethod(str, f881c);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f883b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f883b.invoke(this.f882a, menuItem)).booleanValue();
                }
                this.f883b.invoke(this.f882a, menuItem);
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public g(Context context) {
        super(context);
        this.f879c = context;
        this.f877a = new Object[]{context};
        this.f878b = this.f877a;
    }

    private void a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals(f871f)) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z2 && name2.equals(str)) {
                            str = null;
                            z2 = false;
                        } else if (name2.equals(f872g)) {
                            bVar.d();
                        } else if (name2.equals(f873h)) {
                            if (!bVar.c()) {
                                android.support.v4.view.b bVar2 = bVar.A;
                                if (bVar2 == null || !bVar2.b()) {
                                    bVar.a();
                                } else {
                                    bVar.b();
                                }
                            }
                        } else if (name2.equals(f871f)) {
                            z = true;
                        }
                    }
                } else if (!z2) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals(f872g)) {
                        bVar.a(attributeSet);
                    } else if (name3.equals(f873h)) {
                        bVar.b(attributeSet);
                    } else if (name3.equals(f871f)) {
                        a(xmlPullParser, attributeSet, bVar.b());
                    } else {
                        str = name3;
                        z2 = true;
                    }
                }
                eventType = xmlPullParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(@b0 int i2, Menu menu) {
        if (!(menu instanceof a.b.v.f.a.a)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f879c.getResources().getLayout(i2);
                    a(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* loaded from: classes.dex */
    public class b {
        private static final int G = 0;
        private static final int H = 0;
        private static final int I = 0;
        private static final int J = 0;
        private static final int K = 0;
        private static final boolean L = false;
        private static final boolean M = true;
        private static final boolean N = true;
        android.support.v4.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a  reason: collision with root package name */
        private Menu f884a;

        /* renamed from: b  reason: collision with root package name */
        private int f885b;

        /* renamed from: c  reason: collision with root package name */
        private int f886c;

        /* renamed from: d  reason: collision with root package name */
        private int f887d;

        /* renamed from: e  reason: collision with root package name */
        private int f888e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f889f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f890g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f891h;

        /* renamed from: i  reason: collision with root package name */
        private int f892i;

        /* renamed from: j  reason: collision with root package name */
        private int f893j;

        /* renamed from: k  reason: collision with root package name */
        private CharSequence f894k;
        private CharSequence l;
        private int m;
        private char n;
        private int o;
        private char p;
        private int q;
        private int r;
        private boolean s;
        private boolean t;
        private boolean u;
        private int v;
        private int w;
        private String x;
        private String y;
        private String z;

        public b(Menu menu) {
            this.f884a = menu;
            d();
        }

        public void a(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f879c.obtainStyledAttributes(attributeSet, a.l.MenuGroup);
            this.f885b = obtainStyledAttributes.getResourceId(a.l.MenuGroup_android_id, 0);
            this.f886c = obtainStyledAttributes.getInt(a.l.MenuGroup_android_menuCategory, 0);
            this.f887d = obtainStyledAttributes.getInt(a.l.MenuGroup_android_orderInCategory, 0);
            this.f888e = obtainStyledAttributes.getInt(a.l.MenuGroup_android_checkableBehavior, 0);
            this.f889f = obtainStyledAttributes.getBoolean(a.l.MenuGroup_android_visible, true);
            this.f890g = obtainStyledAttributes.getBoolean(a.l.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        public void b(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f879c.obtainStyledAttributes(attributeSet, a.l.MenuItem);
            this.f892i = obtainStyledAttributes.getResourceId(a.l.MenuItem_android_id, 0);
            this.f893j = (obtainStyledAttributes.getInt(a.l.MenuItem_android_menuCategory, this.f886c) & a.b.v.f.a.a.CATEGORY_MASK) | (obtainStyledAttributes.getInt(a.l.MenuItem_android_orderInCategory, this.f887d) & a.b.v.f.a.a.USER_MASK);
            this.f894k = obtainStyledAttributes.getText(a.l.MenuItem_android_title);
            this.l = obtainStyledAttributes.getText(a.l.MenuItem_android_titleCondensed);
            this.m = obtainStyledAttributes.getResourceId(a.l.MenuItem_android_icon, 0);
            this.n = a(obtainStyledAttributes.getString(a.l.MenuItem_android_alphabeticShortcut));
            this.o = obtainStyledAttributes.getInt(a.l.MenuItem_alphabeticModifiers, d.MESSAGE_BASE);
            this.p = a(obtainStyledAttributes.getString(a.l.MenuItem_android_numericShortcut));
            this.q = obtainStyledAttributes.getInt(a.l.MenuItem_numericModifiers, d.MESSAGE_BASE);
            if (obtainStyledAttributes.hasValue(a.l.MenuItem_android_checkable)) {
                this.r = obtainStyledAttributes.getBoolean(a.l.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.r = this.f888e;
            }
            this.s = obtainStyledAttributes.getBoolean(a.l.MenuItem_android_checked, false);
            this.t = obtainStyledAttributes.getBoolean(a.l.MenuItem_android_visible, this.f889f);
            this.u = obtainStyledAttributes.getBoolean(a.l.MenuItem_android_enabled, this.f890g);
            this.v = obtainStyledAttributes.getInt(a.l.MenuItem_showAsAction, -1);
            this.z = obtainStyledAttributes.getString(a.l.MenuItem_android_onClick);
            this.w = obtainStyledAttributes.getResourceId(a.l.MenuItem_actionLayout, 0);
            this.x = obtainStyledAttributes.getString(a.l.MenuItem_actionViewClass);
            this.y = obtainStyledAttributes.getString(a.l.MenuItem_actionProviderClass);
            boolean z = this.y != null;
            if (z && this.w == 0 && this.x == null) {
                this.A = (android.support.v4.view.b) a(this.y, g.f876k, g.this.f878b);
            } else {
                if (z) {
                    Log.w(g.f870e, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = obtainStyledAttributes.getText(a.l.MenuItem_contentDescription);
            this.C = obtainStyledAttributes.getText(a.l.MenuItem_tooltipText);
            if (obtainStyledAttributes.hasValue(a.l.MenuItem_iconTintMode)) {
                this.E = x.a(obtainStyledAttributes.getInt(a.l.MenuItem_iconTintMode, -1), this.E);
            } else {
                this.E = null;
            }
            if (obtainStyledAttributes.hasValue(a.l.MenuItem_iconTint)) {
                this.D = obtainStyledAttributes.getColorStateList(a.l.MenuItem_iconTint);
            } else {
                this.D = null;
            }
            obtainStyledAttributes.recycle();
            this.f891h = false;
        }

        public boolean c() {
            return this.f891h;
        }

        public void d() {
            this.f885b = 0;
            this.f886c = 0;
            this.f887d = 0;
            this.f888e = 0;
            this.f889f = true;
            this.f890g = true;
        }

        private char a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private void a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i2 = this.v;
            if (i2 >= 0) {
                menuItem.setShowAsAction(i2);
            }
            if (this.z != null) {
                if (!g.this.f879c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(g.this.a(), this.z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            boolean z2 = menuItem instanceof k;
            if (z2) {
                k kVar = (k) menuItem;
            }
            if (this.r >= 2) {
                if (z2) {
                    ((k) menuItem).c(true);
                } else if (menuItem instanceof l) {
                    ((l) menuItem).a(true);
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) a(str, g.f875j, g.this.f877a));
                z = true;
            }
            int i3 = this.w;
            if (i3 > 0) {
                if (!z) {
                    menuItem.setActionView(i3);
                } else {
                    Log.w(g.f870e, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            android.support.v4.view.b bVar = this.A;
            if (bVar != null) {
                m.a(menuItem, bVar);
            }
            m.a(menuItem, this.B);
            m.b(menuItem, this.C);
            m.a(menuItem, this.n, this.o);
            m.b(menuItem, this.p, this.q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                m.a(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                m.a(menuItem, colorStateList);
            }
        }

        public SubMenu b() {
            this.f891h = true;
            SubMenu addSubMenu = this.f884a.addSubMenu(this.f885b, this.f892i, this.f893j, this.f894k);
            a(addSubMenu.getItem());
            return addSubMenu;
        }

        public void a() {
            this.f891h = true;
            a(this.f884a.add(this.f885b, this.f892i, this.f893j, this.f894k));
        }

        private <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = g.this.f879c.getClassLoader().loadClass(str).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w(g.f870e, "Cannot instantiate class: " + str, e2);
                return null;
            }
        }
    }

    Object a() {
        if (this.f880d == null) {
            this.f880d = a(this.f879c);
        }
        return this.f880d;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }
}
