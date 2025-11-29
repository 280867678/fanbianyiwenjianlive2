package android.support.p036v7.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.support.p025v4.p026a.p027a.SupportMenu;
import android.support.p025v4.view.ActionProvider;
import android.support.p025v4.view.MenuItemCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuItemImpl;
import android.support.p036v7.view.menu.MenuItemWrapperICS;
import android.support.p036v7.widget.DrawableUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.v7.view.g */
/* loaded from: classes.dex */
public class SupportMenuInflater extends MenuInflater {

    /* renamed from: a */
    static final Class<?>[] f3056a = {Context.class};

    /* renamed from: b */
    static final Class<?>[] f3057b = f3056a;

    /* renamed from: c */
    final Object[] f3058c;

    /* renamed from: d */
    final Object[] f3059d;

    /* renamed from: e */
    Context f3060e;

    /* renamed from: f */
    private Object f3061f;

    public SupportMenuInflater(Context context) {
        super(context);
        this.f3060e = context;
        this.f3058c = new Object[]{context};
        this.f3059d = this.f3058c;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f3060e.getResources().getLayout(i);
                    m23075a(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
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
    private void m23075a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        C0595b bVar = new C0595b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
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
                        if (!name2.equals("group")) {
                            if (!name2.equals("item")) {
                                if (!name2.equals("menu")) {
                                    str = name2;
                                    z2 = true;
                                    break;
                                } else {
                                    m23075a(xmlPullParser, attributeSet, bVar.m23067c());
                                    break;
                                }
                            } else {
                                bVar.m23068b(attributeSet);
                                break;
                            }
                        } else {
                            bVar.m23073a(attributeSet);
                            break;
                        }
                    } else {
                        break;
                    }
                case 3:
                    String name3 = xmlPullParser.getName();
                    if (!z2 || !name3.equals(str)) {
                        if (!name3.equals("group")) {
                            if (!name3.equals("item")) {
                                if (!name3.equals("menu")) {
                                    break;
                                } else {
                                    z = true;
                                    break;
                                }
                            } else if (!bVar.m23066d()) {
                                if (bVar.f3071a != null && bVar.f3071a.mo22934e()) {
                                    bVar.m23067c();
                                    break;
                                } else {
                                    bVar.m23069b();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            bVar.m23074a();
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
    Object m23077a() {
        if (this.f3061f == null) {
            this.f3061f = m23076a(this.f3060e);
        }
        return this.f3061f;
    }

    /* renamed from: a */
    private Object m23076a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m23076a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* renamed from: android.support.v7.view.g$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC0594a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private static final Class<?>[] f3062a = {MenuItem.class};

        /* renamed from: b */
        private Object f3063b;

        /* renamed from: c */
        private Method f3064c;

        public MenuItem$OnMenuItemClickListenerC0594a(Object obj, String str) {
            this.f3063b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3064c = cls.getMethod(str, f3062a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f3064c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f3064c.invoke(this.f3063b, menuItem)).booleanValue();
                }
                this.f3064c.invoke(this.f3063b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* renamed from: android.support.v7.view.g$b */
    /* loaded from: classes.dex */
    public class C0595b {

        /* renamed from: A */
        private String f3065A;

        /* renamed from: B */
        private String f3066B;

        /* renamed from: C */
        private CharSequence f3067C;

        /* renamed from: D */
        private CharSequence f3068D;

        /* renamed from: E */
        private ColorStateList f3069E = null;

        /* renamed from: F */
        private PorterDuff.Mode f3070F = null;

        /* renamed from: a */
        ActionProvider f3071a;

        /* renamed from: c */
        private Menu f3073c;

        /* renamed from: d */
        private int f3074d;

        /* renamed from: e */
        private int f3075e;

        /* renamed from: f */
        private int f3076f;

        /* renamed from: g */
        private int f3077g;

        /* renamed from: h */
        private boolean f3078h;

        /* renamed from: i */
        private boolean f3079i;

        /* renamed from: j */
        private boolean f3080j;

        /* renamed from: k */
        private int f3081k;

        /* renamed from: l */
        private int f3082l;

        /* renamed from: m */
        private CharSequence f3083m;

        /* renamed from: n */
        private CharSequence f3084n;

        /* renamed from: o */
        private int f3085o;

        /* renamed from: p */
        private char f3086p;

        /* renamed from: q */
        private int f3087q;

        /* renamed from: r */
        private char f3088r;

        /* renamed from: s */
        private int f3089s;

        /* renamed from: t */
        private int f3090t;

        /* renamed from: u */
        private boolean f3091u;

        /* renamed from: v */
        private boolean f3092v;

        /* renamed from: w */
        private boolean f3093w;

        /* renamed from: x */
        private int f3094x;

        /* renamed from: y */
        private int f3095y;

        /* renamed from: z */
        private String f3096z;

        public C0595b(Menu menu) {
            this.f3073c = menu;
            m23074a();
        }

        /* renamed from: a */
        public void m23074a() {
            this.f3074d = 0;
            this.f3075e = 0;
            this.f3076f = 0;
            this.f3077g = 0;
            this.f3078h = true;
            this.f3079i = true;
        }

        /* renamed from: a */
        public void m23073a(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = SupportMenuInflater.this.f3060e.obtainStyledAttributes(attributeSet, C0512a.C0522j.MenuGroup);
            this.f3074d = obtainStyledAttributes.getResourceId(C0512a.C0522j.MenuGroup_android_id, 0);
            this.f3075e = obtainStyledAttributes.getInt(C0512a.C0522j.MenuGroup_android_menuCategory, 0);
            this.f3076f = obtainStyledAttributes.getInt(C0512a.C0522j.MenuGroup_android_orderInCategory, 0);
            this.f3077g = obtainStyledAttributes.getInt(C0512a.C0522j.MenuGroup_android_checkableBehavior, 0);
            this.f3078h = obtainStyledAttributes.getBoolean(C0512a.C0522j.MenuGroup_android_visible, true);
            this.f3079i = obtainStyledAttributes.getBoolean(C0512a.C0522j.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: b */
        public void m23068b(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = SupportMenuInflater.this.f3060e.obtainStyledAttributes(attributeSet, C0512a.C0522j.MenuItem);
            this.f3081k = obtainStyledAttributes.getResourceId(C0512a.C0522j.MenuItem_android_id, 0);
            this.f3082l = (obtainStyledAttributes.getInt(C0512a.C0522j.MenuItem_android_menuCategory, this.f3075e) & (-65536)) | (obtainStyledAttributes.getInt(C0512a.C0522j.MenuItem_android_orderInCategory, this.f3076f) & 65535);
            this.f3083m = obtainStyledAttributes.getText(C0512a.C0522j.MenuItem_android_title);
            this.f3084n = obtainStyledAttributes.getText(C0512a.C0522j.MenuItem_android_titleCondensed);
            this.f3085o = obtainStyledAttributes.getResourceId(C0512a.C0522j.MenuItem_android_icon, 0);
            this.f3086p = m23071a(obtainStyledAttributes.getString(C0512a.C0522j.MenuItem_android_alphabeticShortcut));
            this.f3087q = obtainStyledAttributes.getInt(C0512a.C0522j.MenuItem_alphabeticModifiers, 4096);
            this.f3088r = m23071a(obtainStyledAttributes.getString(C0512a.C0522j.MenuItem_android_numericShortcut));
            this.f3089s = obtainStyledAttributes.getInt(C0512a.C0522j.MenuItem_numericModifiers, 4096);
            if (obtainStyledAttributes.hasValue(C0512a.C0522j.MenuItem_android_checkable)) {
                this.f3090t = obtainStyledAttributes.getBoolean(C0512a.C0522j.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f3090t = this.f3077g;
            }
            this.f3091u = obtainStyledAttributes.getBoolean(C0512a.C0522j.MenuItem_android_checked, false);
            this.f3092v = obtainStyledAttributes.getBoolean(C0512a.C0522j.MenuItem_android_visible, this.f3078h);
            this.f3093w = obtainStyledAttributes.getBoolean(C0512a.C0522j.MenuItem_android_enabled, this.f3079i);
            this.f3094x = obtainStyledAttributes.getInt(C0512a.C0522j.MenuItem_showAsAction, -1);
            this.f3066B = obtainStyledAttributes.getString(C0512a.C0522j.MenuItem_android_onClick);
            this.f3095y = obtainStyledAttributes.getResourceId(C0512a.C0522j.MenuItem_actionLayout, 0);
            this.f3096z = obtainStyledAttributes.getString(C0512a.C0522j.MenuItem_actionViewClass);
            this.f3065A = obtainStyledAttributes.getString(C0512a.C0522j.MenuItem_actionProviderClass);
            boolean z = this.f3065A != null;
            if (z && this.f3095y == 0 && this.f3096z == null) {
                this.f3071a = (ActionProvider) m23070a(this.f3065A, SupportMenuInflater.f3057b, SupportMenuInflater.this.f3059d);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f3071a = null;
            }
            this.f3067C = obtainStyledAttributes.getText(C0512a.C0522j.MenuItem_contentDescription);
            this.f3068D = obtainStyledAttributes.getText(C0512a.C0522j.MenuItem_tooltipText);
            if (obtainStyledAttributes.hasValue(C0512a.C0522j.MenuItem_iconTintMode)) {
                this.f3070F = DrawableUtils.m22304a(obtainStyledAttributes.getInt(C0512a.C0522j.MenuItem_iconTintMode, -1), this.f3070F);
            } else {
                this.f3070F = null;
            }
            if (obtainStyledAttributes.hasValue(C0512a.C0522j.MenuItem_iconTint)) {
                this.f3069E = obtainStyledAttributes.getColorStateList(C0512a.C0522j.MenuItem_iconTint);
            } else {
                this.f3069E = null;
            }
            obtainStyledAttributes.recycle();
            this.f3080j = false;
        }

        /* renamed from: a */
        private char m23071a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: a */
        private void m23072a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f3091u).setVisible(this.f3092v).setEnabled(this.f3093w).setCheckable(this.f3090t >= 1).setTitleCondensed(this.f3084n).setIcon(this.f3085o);
            int i = this.f3094x;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f3066B != null) {
                if (!SupportMenuInflater.this.f3060e.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC0594a(SupportMenuInflater.this.m23077a(), this.f3066B));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            boolean z2 = menuItem instanceof MenuItemImpl;
            if (z2) {
                MenuItemImpl jVar = (MenuItemImpl) menuItem;
            }
            if (this.f3090t >= 2) {
                if (z2) {
                    ((MenuItemImpl) menuItem).m22959a(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m22938a(true);
                }
            }
            String str = this.f3096z;
            if (str != null) {
                menuItem.setActionView((View) m23070a(str, SupportMenuInflater.f3056a, SupportMenuInflater.this.f3058c));
                z = true;
            }
            int i2 = this.f3095y;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider cVar = this.f3071a;
            if (cVar != null) {
                MenuItemCompat.m23737a(menuItem, cVar);
            }
            MenuItemCompat.m23736a(menuItem, this.f3067C);
            MenuItemCompat.m23734b(menuItem, this.f3068D);
            MenuItemCompat.m23735b(menuItem, this.f3086p, this.f3087q);
            MenuItemCompat.m23740a(menuItem, this.f3088r, this.f3089s);
            PorterDuff.Mode mode = this.f3070F;
            if (mode != null) {
                MenuItemCompat.m23738a(menuItem, mode);
            }
            ColorStateList colorStateList = this.f3069E;
            if (colorStateList != null) {
                MenuItemCompat.m23739a(menuItem, colorStateList);
            }
        }

        /* renamed from: b */
        public void m23069b() {
            this.f3080j = true;
            m23072a(this.f3073c.add(this.f3074d, this.f3081k, this.f3082l, this.f3083m));
        }

        /* renamed from: c */
        public SubMenu m23067c() {
            this.f3080j = true;
            SubMenu addSubMenu = this.f3073c.addSubMenu(this.f3074d, this.f3081k, this.f3082l, this.f3083m);
            m23072a(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean m23066d() {
            return this.f3080j;
        }

        /* renamed from: a */
        private <T> T m23070a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = SupportMenuInflater.this.f3060e.getClassLoader().loadClass(str).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }
}
