package androidx.appcompat.c;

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
import androidx.annotation.LayoutRes;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.p;
import androidx.core.view.o;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: SupportMenuInflater.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class g extends MenuInflater {
    static final String e = "SupportMenuInflater";
    private static final String f = "menu";
    private static final String g = "group";
    private static final String h = "item";
    static final int i = 0;
    static final Class<?>[] j = {Context.class};
    static final Class<?>[] k = j;

    /* renamed from: a  reason: collision with root package name */
    final Object[] f131a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f132b;

    /* renamed from: c  reason: collision with root package name */
    Context f133c;

    /* renamed from: d  reason: collision with root package name */
    private Object f134d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f135c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f136a;

        /* renamed from: b  reason: collision with root package name */
        private Method f137b;

        public a(Object obj, String str) {
            this.f136a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f137b = cls.getMethod(str, f135c);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f137b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f137b.invoke(this.f136a, menuItem)).booleanValue();
                }
                this.f137b.invoke(this.f136a, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public g(Context context) {
        super(context);
        this.f133c = context;
        this.f131a = new Object[]{context};
        this.f132b = this.f131a;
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
                if (name.equals(f)) {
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
                        } else if (name2.equals(g)) {
                            bVar.d();
                        } else if (name2.equals(h)) {
                            if (!bVar.c()) {
                                androidx.core.view.b bVar2 = bVar.A;
                                if (bVar2 == null || !bVar2.b()) {
                                    bVar.a();
                                } else {
                                    bVar.b();
                                }
                            }
                        } else if (name2.equals(f)) {
                            z = true;
                        }
                    }
                } else if (!z2) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals(g)) {
                        bVar.a(attributeSet);
                    } else if (name3.equals(h)) {
                        bVar.b(attributeSet);
                    } else if (name3.equals(f)) {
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
    public void inflate(@LayoutRes int i2, Menu menu) {
        if (!(menu instanceof androidx.core.d.b.a)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f133c.getResources().getLayout(i2);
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
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a  reason: collision with root package name */
        private Menu f138a;

        /* renamed from: b  reason: collision with root package name */
        private int f139b;

        /* renamed from: c  reason: collision with root package name */
        private int f140c;

        /* renamed from: d  reason: collision with root package name */
        private int f141d;
        private int e;
        private boolean f;
        private boolean g;
        private boolean h;
        private int i;
        private int j;
        private CharSequence k;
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
            this.f138a = menu;
            d();
        }

        public void a(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f133c.obtainStyledAttributes(attributeSet, R.styleable.MenuGroup);
            this.f139b = obtainStyledAttributes.getResourceId(R.styleable.MenuGroup_android_id, 0);
            this.f140c = obtainStyledAttributes.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
            this.f141d = obtainStyledAttributes.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
            this.e = obtainStyledAttributes.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f = obtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_visible, true);
            this.g = obtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        public void b(AttributeSet attributeSet) {
            f0 a2 = f0.a(g.this.f133c, attributeSet, R.styleable.MenuItem);
            this.i = a2.g(R.styleable.MenuItem_android_id, 0);
            this.j = (a2.d(R.styleable.MenuItem_android_menuCategory, this.f140c) & androidx.core.d.b.a.f878c) | (a2.d(R.styleable.MenuItem_android_orderInCategory, this.f141d) & 65535);
            this.k = a2.g(R.styleable.MenuItem_android_title);
            this.l = a2.g(R.styleable.MenuItem_android_titleCondensed);
            this.m = a2.g(R.styleable.MenuItem_android_icon, 0);
            this.n = a(a2.f(R.styleable.MenuItem_android_alphabeticShortcut));
            this.o = a2.d(R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.p = a(a2.f(R.styleable.MenuItem_android_numericShortcut));
            this.q = a2.d(R.styleable.MenuItem_numericModifiers, 4096);
            if (a2.j(R.styleable.MenuItem_android_checkable)) {
                this.r = a2.a(R.styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.r = this.e;
            }
            this.s = a2.a(R.styleable.MenuItem_android_checked, false);
            this.t = a2.a(R.styleable.MenuItem_android_visible, this.f);
            this.u = a2.a(R.styleable.MenuItem_android_enabled, this.g);
            this.v = a2.d(R.styleable.MenuItem_showAsAction, -1);
            this.z = a2.f(R.styleable.MenuItem_android_onClick);
            this.w = a2.g(R.styleable.MenuItem_actionLayout, 0);
            this.x = a2.f(R.styleable.MenuItem_actionViewClass);
            this.y = a2.f(R.styleable.MenuItem_actionProviderClass);
            boolean z = this.y != null;
            if (z && this.w == 0 && this.x == null) {
                this.A = (androidx.core.view.b) a(this.y, g.k, g.this.f132b);
            } else {
                if (z) {
                    Log.w(g.e, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = a2.g(R.styleable.MenuItem_contentDescription);
            this.C = a2.g(R.styleable.MenuItem_tooltipText);
            if (a2.j(R.styleable.MenuItem_iconTintMode)) {
                this.E = p.a(a2.d(R.styleable.MenuItem_iconTintMode, -1), this.E);
            } else {
                this.E = null;
            }
            if (a2.j(R.styleable.MenuItem_iconTint)) {
                this.D = a2.a(R.styleable.MenuItem_iconTint);
            } else {
                this.D = null;
            }
            a2.g();
            this.h = false;
        }

        public boolean c() {
            return this.h;
        }

        public void d() {
            this.f139b = 0;
            this.f140c = 0;
            this.f141d = 0;
            this.e = 0;
            this.f = true;
            this.g = true;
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
            int i = this.v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.z != null) {
                if (!g.this.f133c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(g.this.a(), this.z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).c(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).a(true);
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) a(str, g.j, g.this.f131a));
                z = true;
            }
            int i2 = this.w;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w(g.e, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                o.a(menuItem, bVar);
            }
            o.a(menuItem, this.B);
            o.b(menuItem, this.C);
            o.a(menuItem, this.n, this.o);
            o.b(menuItem, this.p, this.q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                o.a(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                o.a(menuItem, colorStateList);
            }
        }

        public SubMenu b() {
            this.h = true;
            SubMenu addSubMenu = this.f138a.addSubMenu(this.f139b, this.i, this.j, this.k);
            a(addSubMenu.getItem());
            return addSubMenu;
        }

        public void a() {
            this.h = true;
            a(this.f138a.add(this.f139b, this.i, this.j, this.k));
        }

        private <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f133c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w(g.e, "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }

    Object a() {
        if (this.f134d == null) {
            this.f134d = a(this.f133c);
        }
        return this.f134d;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }
}
