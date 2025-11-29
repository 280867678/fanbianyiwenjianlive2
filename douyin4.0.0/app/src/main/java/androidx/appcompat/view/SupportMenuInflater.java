package androidx.appcompat.view;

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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.g */
/* loaded from: classes.dex */
public class SupportMenuInflater extends MenuInflater {

    /* renamed from: a */
    static final String f572a = "SupportMenuInflater";

    /* renamed from: b */
    static final int f573b = 0;

    /* renamed from: c */
    static final Class<?>[] f574c = {Context.class};

    /* renamed from: d */
    static final Class<?>[] f575d = f574c;

    /* renamed from: h */
    private static final String f576h = "menu";

    /* renamed from: i */
    private static final String f577i = "group";

    /* renamed from: j */
    private static final String f578j = "item";

    /* renamed from: e */
    final Object[] f579e;

    /* renamed from: f */
    final Object[] f580f;

    /* renamed from: g */
    Context f581g;

    /* renamed from: k */
    private Object f582k;

    public SupportMenuInflater(Context context) {
        super(context);
        this.f581g = context;
        this.f579e = new Object[]{context};
        this.f580f = this.f579e;
    }

    @Override // android.view.MenuInflater
    public void inflate(@LayoutRes int i, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f581g.getResources().getLayout(i);
                    m43299a(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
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

    /* renamed from: a */
    private void m43299a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        C0144b bVar = new C0144b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals(f576h)) {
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
            switch (eventType) {
                case 1:
                    throw new RuntimeException("Unexpected end of document");
                case 2:
                    if (!z2) {
                        String name2 = xmlPullParser.getName();
                        if (!name2.equals(f577i)) {
                            if (!name2.equals(f578j)) {
                                if (!name2.equals(f576h)) {
                                    str = name2;
                                    z2 = true;
                                    break;
                                } else {
                                    m43299a(xmlPullParser, attributeSet, bVar.m43291c());
                                    break;
                                }
                            } else {
                                bVar.m43292b(attributeSet);
                                break;
                            }
                        } else {
                            bVar.m43297a(attributeSet);
                            break;
                        }
                    } else {
                        break;
                    }
                case 3:
                    String name3 = xmlPullParser.getName();
                    if (!z2 || !name3.equals(str)) {
                        if (!name3.equals(f577i)) {
                            if (!name3.equals(f578j)) {
                                if (!name3.equals(f576h)) {
                                    break;
                                } else {
                                    z = true;
                                    break;
                                }
                            } else if (!bVar.m43290d()) {
                                if (bVar.f600a != null && bVar.f600a.mo38479c()) {
                                    bVar.m43291c();
                                    break;
                                } else {
                                    bVar.m43293b();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            bVar.m43298a();
                            break;
                        }
                    } else {
                        str = null;
                        z2 = false;
                        break;
                    }
            }
            eventType = xmlPullParser.next();
        }
    }

    /* renamed from: a */
    Object m43301a() {
        if (this.f582k == null) {
            this.f582k = m43300a(this.f581g);
        }
        return this.f582k;
    }

    /* renamed from: a */
    private Object m43300a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m43300a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* renamed from: androidx.appcompat.view.g$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC0143a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private static final Class<?>[] f583a = {MenuItem.class};

        /* renamed from: b */
        private Object f584b;

        /* renamed from: c */
        private Method f585c;

        public MenuItem$OnMenuItemClickListenerC0143a(Object obj, String str) {
            this.f584b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f585c = cls.getMethod(str, f583a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f585c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f585c.invoke(this.f584b, menuItem)).booleanValue();
                }
                this.f585c.invoke(this.f584b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* renamed from: androidx.appcompat.view.g$b */
    /* loaded from: classes.dex */
    public class C0144b {

        /* renamed from: G */
        private static final int f586G = 0;

        /* renamed from: H */
        private static final int f587H = 0;

        /* renamed from: I */
        private static final int f588I = 0;

        /* renamed from: J */
        private static final int f589J = 0;

        /* renamed from: K */
        private static final int f590K = 0;

        /* renamed from: L */
        private static final boolean f591L = false;

        /* renamed from: M */
        private static final boolean f592M = true;

        /* renamed from: N */
        private static final boolean f593N = true;

        /* renamed from: A */
        private String f594A;

        /* renamed from: B */
        private String f595B;

        /* renamed from: C */
        private CharSequence f596C;

        /* renamed from: D */
        private CharSequence f597D;

        /* renamed from: E */
        private ColorStateList f598E = null;

        /* renamed from: F */
        private PorterDuff.Mode f599F = null;

        /* renamed from: a */
        ActionProvider f600a;

        /* renamed from: c */
        private Menu f602c;

        /* renamed from: d */
        private int f603d;

        /* renamed from: e */
        private int f604e;

        /* renamed from: f */
        private int f605f;

        /* renamed from: g */
        private int f606g;

        /* renamed from: h */
        private boolean f607h;

        /* renamed from: i */
        private boolean f608i;

        /* renamed from: j */
        private boolean f609j;

        /* renamed from: k */
        private int f610k;

        /* renamed from: l */
        private int f611l;

        /* renamed from: m */
        private CharSequence f612m;

        /* renamed from: n */
        private CharSequence f613n;

        /* renamed from: o */
        private int f614o;

        /* renamed from: p */
        private char f615p;

        /* renamed from: q */
        private int f616q;

        /* renamed from: r */
        private char f617r;

        /* renamed from: s */
        private int f618s;

        /* renamed from: t */
        private int f619t;

        /* renamed from: u */
        private boolean f620u;

        /* renamed from: v */
        private boolean f621v;

        /* renamed from: w */
        private boolean f622w;

        /* renamed from: x */
        private int f623x;

        /* renamed from: y */
        private int f624y;

        /* renamed from: z */
        private String f625z;

        public C0144b(Menu menu) {
            this.f602c = menu;
            m43298a();
        }

        /* renamed from: a */
        public void m43298a() {
            this.f603d = 0;
            this.f604e = 0;
            this.f605f = 0;
            this.f606g = 0;
            this.f607h = true;
            this.f608i = true;
        }

        /* renamed from: a */
        public void m43297a(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = SupportMenuInflater.this.f581g.obtainStyledAttributes(attributeSet, C0060R.styleable.MenuGroup);
            this.f603d = obtainStyledAttributes.getResourceId(C0060R.styleable.MenuGroup_android_id, 0);
            this.f604e = obtainStyledAttributes.getInt(C0060R.styleable.MenuGroup_android_menuCategory, 0);
            this.f605f = obtainStyledAttributes.getInt(C0060R.styleable.MenuGroup_android_orderInCategory, 0);
            this.f606g = obtainStyledAttributes.getInt(C0060R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f607h = obtainStyledAttributes.getBoolean(C0060R.styleable.MenuGroup_android_visible, true);
            this.f608i = obtainStyledAttributes.getBoolean(C0060R.styleable.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: b */
        public void m43292b(AttributeSet attributeSet) {
            TintTypedArray a = TintTypedArray.m42709a(SupportMenuInflater.this.f581g, attributeSet, C0060R.styleable.MenuItem);
            this.f610k = a.m42689g(C0060R.styleable.MenuItem_android_id, 0);
            this.f611l = (a.m42716a(C0060R.styleable.MenuItem_android_menuCategory, this.f604e) & SupportMenu.f4723f) | (a.m42716a(C0060R.styleable.MenuItem_android_orderInCategory, this.f605f) & 65535);
            this.f612m = a.m42699d(C0060R.styleable.MenuItem_android_title);
            this.f613n = a.m42699d(C0060R.styleable.MenuItem_android_titleCondensed);
            this.f614o = a.m42689g(C0060R.styleable.MenuItem_android_icon, 0);
            this.f615p = m43295a(a.m42696e(C0060R.styleable.MenuItem_android_alphabeticShortcut));
            this.f616q = a.m42716a(C0060R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.f617r = m43295a(a.m42696e(C0060R.styleable.MenuItem_android_numericShortcut));
            this.f618s = a.m42716a(C0060R.styleable.MenuItem_numericModifiers, 4096);
            if (a.m42686j(C0060R.styleable.MenuItem_android_checkable)) {
                this.f619t = a.m42711a(C0060R.styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f619t = this.f606g;
            }
            this.f620u = a.m42711a(C0060R.styleable.MenuItem_android_checked, false);
            this.f621v = a.m42711a(C0060R.styleable.MenuItem_android_visible, this.f607h);
            this.f622w = a.m42711a(C0060R.styleable.MenuItem_android_enabled, this.f608i);
            this.f623x = a.m42716a(C0060R.styleable.MenuItem_showAsAction, -1);
            this.f595B = a.m42696e(C0060R.styleable.MenuItem_android_onClick);
            this.f624y = a.m42689g(C0060R.styleable.MenuItem_actionLayout, 0);
            this.f625z = a.m42696e(C0060R.styleable.MenuItem_actionViewClass);
            this.f594A = a.m42696e(C0060R.styleable.MenuItem_actionProviderClass);
            boolean z = this.f594A != null;
            if (z && this.f624y == 0 && this.f625z == null) {
                this.f600a = (ActionProvider) m43294a(this.f594A, SupportMenuInflater.f575d, SupportMenuInflater.this.f580f);
            } else {
                if (z) {
                    Log.w(SupportMenuInflater.f572a, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f600a = null;
            }
            this.f596C = a.m42699d(C0060R.styleable.MenuItem_contentDescription);
            this.f597D = a.m42699d(C0060R.styleable.MenuItem_tooltipText);
            if (a.m42686j(C0060R.styleable.MenuItem_iconTintMode)) {
                this.f599F = DrawableUtils.m42434a(a.m42716a(C0060R.styleable.MenuItem_iconTintMode, -1), this.f599F);
            } else {
                this.f599F = null;
            }
            if (a.m42686j(C0060R.styleable.MenuItem_iconTint)) {
                this.f598E = a.m42690g(C0060R.styleable.MenuItem_iconTint);
            } else {
                this.f598E = null;
            }
            a.m42694f();
            this.f609j = false;
        }

        /* renamed from: a */
        private char m43295a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: a */
        private void m43296a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f620u).setVisible(this.f621v).setEnabled(this.f622w).setCheckable(this.f619t >= 1).setTitleCondensed(this.f613n).setIcon(this.f614o);
            int i = this.f623x;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f595B != null) {
                if (!SupportMenuInflater.this.f581g.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC0143a(SupportMenuInflater.this.m43301a(), this.f595B));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f619t >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    ((MenuItemImpl) menuItem).m43170a(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m43152a(true);
                }
            }
            String str = this.f625z;
            if (str != null) {
                menuItem.setActionView((View) m43294a(str, SupportMenuInflater.f574c, SupportMenuInflater.this.f579e));
                z = true;
            }
            int i2 = this.f624y;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w(SupportMenuInflater.f572a, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider bVar = this.f600a;
            if (bVar != null) {
                MenuItemCompat.m38374a(menuItem, bVar);
            }
            MenuItemCompat.m38372a(menuItem, this.f596C);
            MenuItemCompat.m38368b(menuItem, this.f597D);
            MenuItemCompat.m38370b(menuItem, this.f615p, this.f616q);
            MenuItemCompat.m38379a(menuItem, this.f617r, this.f618s);
            PorterDuff.Mode mode = this.f599F;
            if (mode != null) {
                MenuItemCompat.m38376a(menuItem, mode);
            }
            ColorStateList colorStateList = this.f598E;
            if (colorStateList != null) {
                MenuItemCompat.m38377a(menuItem, colorStateList);
            }
        }

        /* renamed from: b */
        public void m43293b() {
            this.f609j = true;
            m43296a(this.f602c.add(this.f603d, this.f610k, this.f611l, this.f612m));
        }

        /* renamed from: c */
        public SubMenu m43291c() {
            this.f609j = true;
            SubMenu addSubMenu = this.f602c.addSubMenu(this.f603d, this.f610k, this.f611l, this.f612m);
            m43296a(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean m43290d() {
            return this.f609j;
        }

        /* renamed from: a */
        private <T> T m43294a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.f581g.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w(SupportMenuInflater.f572a, "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }
}
