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
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class SupportMenuInflater extends MenuInflater {

    /* renamed from: a */
    public static final Class<?>[] f517a = {Context.class};

    /* renamed from: b */
    public static final Class<?>[] f518b = f517a;

    /* renamed from: c */
    public final Object[] f519c;

    /* renamed from: d */
    public final Object[] f520d;

    /* renamed from: e */
    public Context f521e;

    /* renamed from: f */
    public Object f522f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class InflatedOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public static final Class<?>[] f523a = {MenuItem.class};

        /* renamed from: b */
        public Object f524b;

        /* renamed from: c */
        public Method f525c;

        public InflatedOnMenuItemClickListener(Object obj, String str) {
            this.f524b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f525c = cls.getMethod(str, f523a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f525c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f525c.invoke(this.f524b, menuItem)).booleanValue();
                }
                this.f525c.invoke(this.f524b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public SupportMenuInflater(Context context) {
        super(context);
        this.f521e = context;
        this.f519c = new Object[]{context};
        this.f520d = this.f519c;
    }

    /* renamed from: a */
    public final void m42364a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        MenuState menuState = new MenuState(menu);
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
        int i = eventType;
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z2 && name2.equals(str)) {
                            str = null;
                            z2 = false;
                        } else if (name2.equals("group")) {
                            menuState.m42355d();
                        } else if (name2.equals("item")) {
                            if (!menuState.m42356c()) {
                                ActionProvider actionProvider = menuState.f526A;
                                if (actionProvider == null || !actionProvider.mo39770a()) {
                                    menuState.m42363a();
                                } else {
                                    menuState.m42358b();
                                }
                            }
                        } else if (name2.equals("menu")) {
                            z = true;
                        }
                    }
                } else if (!z2) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals("group")) {
                        menuState.m42362a(attributeSet);
                    } else if (name3.equals("item")) {
                        menuState.m42357b(attributeSet);
                    } else if (name3.equals("menu")) {
                        m42364a(xmlPullParser, attributeSet, menuState.m42358b());
                    } else {
                        str = name3;
                        z2 = true;
                    }
                }
                i = xmlPullParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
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
                    xmlResourceParser = this.f521e.getResources().getLayout(i);
                    m42364a(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class MenuState {

        /* renamed from: A */
        public ActionProvider f526A;

        /* renamed from: B */
        public CharSequence f527B;

        /* renamed from: C */
        public CharSequence f528C;

        /* renamed from: D */
        public ColorStateList f529D = null;

        /* renamed from: E */
        public PorterDuff.Mode f530E = null;

        /* renamed from: a */
        public Menu f531a;

        /* renamed from: b */
        public int f532b;

        /* renamed from: c */
        public int f533c;

        /* renamed from: d */
        public int f534d;

        /* renamed from: e */
        public int f535e;

        /* renamed from: f */
        public boolean f536f;

        /* renamed from: g */
        public boolean f537g;

        /* renamed from: h */
        public boolean f538h;

        /* renamed from: i */
        public int f539i;

        /* renamed from: j */
        public int f540j;

        /* renamed from: k */
        public CharSequence f541k;

        /* renamed from: l */
        public CharSequence f542l;

        /* renamed from: m */
        public int f543m;

        /* renamed from: n */
        public char f544n;

        /* renamed from: o */
        public int f545o;

        /* renamed from: p */
        public char f546p;

        /* renamed from: q */
        public int f547q;

        /* renamed from: r */
        public int f548r;

        /* renamed from: s */
        public boolean f549s;

        /* renamed from: t */
        public boolean f550t;

        /* renamed from: u */
        public boolean f551u;

        /* renamed from: v */
        public int f552v;

        /* renamed from: w */
        public int f553w;

        /* renamed from: x */
        public String f554x;

        /* renamed from: y */
        public String f555y;

        /* renamed from: z */
        public String f556z;

        public MenuState(Menu menu) {
            this.f531a = menu;
            m42355d();
        }

        /* renamed from: a */
        public void m42362a(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = SupportMenuInflater.this.f521e.obtainStyledAttributes(attributeSet, C0072R.styleable.MenuGroup);
            this.f532b = obtainStyledAttributes.getResourceId(C0072R.styleable.MenuGroup_android_id, 0);
            this.f533c = obtainStyledAttributes.getInt(C0072R.styleable.MenuGroup_android_menuCategory, 0);
            this.f534d = obtainStyledAttributes.getInt(C0072R.styleable.MenuGroup_android_orderInCategory, 0);
            this.f535e = obtainStyledAttributes.getInt(C0072R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f536f = obtainStyledAttributes.getBoolean(C0072R.styleable.MenuGroup_android_visible, true);
            this.f537g = obtainStyledAttributes.getBoolean(C0072R.styleable.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: b */
        public void m42357b(AttributeSet attributeSet) {
            TintTypedArray a = TintTypedArray.m41680a(SupportMenuInflater.this.f521e, attributeSet, C0072R.styleable.MenuItem);
            this.f539i = a.m41665g(C0072R.styleable.MenuItem_android_id, 0);
            this.f540j = (a.m41671d(C0072R.styleable.MenuItem_android_menuCategory, this.f533c) & (-65536)) | (a.m41671d(C0072R.styleable.MenuItem_android_orderInCategory, this.f534d) & 65535);
            this.f541k = a.m41670e(C0072R.styleable.MenuItem_android_title);
            this.f542l = a.m41670e(C0072R.styleable.MenuItem_android_titleCondensed);
            this.f543m = a.m41665g(C0072R.styleable.MenuItem_android_icon, 0);
            this.f544n = m42360a(a.m41672d(C0072R.styleable.MenuItem_android_alphabeticShortcut));
            this.f545o = a.m41671d(C0072R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.f546p = m42360a(a.m41672d(C0072R.styleable.MenuItem_android_numericShortcut));
            this.f547q = a.m41671d(C0072R.styleable.MenuItem_numericModifiers, 4096);
            if (a.m41666g(C0072R.styleable.MenuItem_android_checkable)) {
                this.f548r = a.m41682a(C0072R.styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f548r = this.f535e;
            }
            this.f549s = a.m41682a(C0072R.styleable.MenuItem_android_checked, false);
            this.f550t = a.m41682a(C0072R.styleable.MenuItem_android_visible, this.f536f);
            this.f551u = a.m41682a(C0072R.styleable.MenuItem_android_enabled, this.f537g);
            this.f552v = a.m41671d(C0072R.styleable.MenuItem_showAsAction, -1);
            this.f556z = a.m41672d(C0072R.styleable.MenuItem_android_onClick);
            this.f553w = a.m41665g(C0072R.styleable.MenuItem_actionLayout, 0);
            this.f554x = a.m41672d(C0072R.styleable.MenuItem_actionViewClass);
            this.f555y = a.m41672d(C0072R.styleable.MenuItem_actionProviderClass);
            boolean z = this.f555y != null;
            if (z && this.f553w == 0 && this.f554x == null) {
                this.f526A = (ActionProvider) m42359a(this.f555y, SupportMenuInflater.f518b, SupportMenuInflater.this.f520d);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f526A = null;
            }
            this.f527B = a.m41670e(C0072R.styleable.MenuItem_contentDescription);
            this.f528C = a.m41670e(C0072R.styleable.MenuItem_tooltipText);
            if (a.m41666g(C0072R.styleable.MenuItem_iconTintMode)) {
                this.f530E = DrawableUtils.m41920a(a.m41671d(C0072R.styleable.MenuItem_iconTintMode, -1), this.f530E);
            } else {
                this.f530E = null;
            }
            if (a.m41666g(C0072R.styleable.MenuItem_iconTint)) {
                this.f529D = a.m41686a(C0072R.styleable.MenuItem_iconTint);
            } else {
                this.f529D = null;
            }
            a.m41678b();
            this.f538h = false;
        }

        /* renamed from: c */
        public boolean m42356c() {
            return this.f538h;
        }

        /* renamed from: d */
        public void m42355d() {
            this.f532b = 0;
            this.f533c = 0;
            this.f534d = 0;
            this.f535e = 0;
            this.f536f = true;
            this.f537g = true;
        }

        /* renamed from: a */
        public final char m42360a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: a */
        public final void m42361a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f549s).setVisible(this.f550t).setEnabled(this.f551u).setCheckable(this.f548r >= 1).setTitleCondensed(this.f542l).setIcon(this.f543m);
            int i = this.f552v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f556z != null) {
                if (!SupportMenuInflater.this.f521e.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new InflatedOnMenuItemClickListener(SupportMenuInflater.this.m42366a(), this.f556z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f548r >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    ((MenuItemImpl) menuItem).m42249c(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m42235a(true);
                }
            }
            String str = this.f554x;
            if (str != null) {
                menuItem.setActionView((View) m42359a(str, SupportMenuInflater.f517a, SupportMenuInflater.this.f519c));
                z = true;
            }
            int i2 = this.f553w;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider actionProvider = this.f526A;
            if (actionProvider != null) {
                MenuItemCompat.m39717a(menuItem, actionProvider);
            }
            MenuItemCompat.m39716a(menuItem, this.f527B);
            MenuItemCompat.m39714b(menuItem, this.f528C);
            MenuItemCompat.m39720a(menuItem, this.f544n, this.f545o);
            MenuItemCompat.m39715b(menuItem, this.f546p, this.f547q);
            PorterDuff.Mode mode = this.f530E;
            if (mode != null) {
                MenuItemCompat.m39718a(menuItem, mode);
            }
            ColorStateList colorStateList = this.f529D;
            if (colorStateList != null) {
                MenuItemCompat.m39719a(menuItem, colorStateList);
            }
        }

        /* renamed from: b */
        public SubMenu m42358b() {
            this.f538h = true;
            SubMenu addSubMenu = this.f531a.addSubMenu(this.f532b, this.f539i, this.f540j, this.f541k);
            m42361a(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: a */
        public void m42363a() {
            this.f538h = true;
            m42361a(this.f531a.add(this.f532b, this.f539i, this.f540j, this.f541k));
        }

        /* renamed from: a */
        public final <T> T m42359a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.f521e.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }

    /* renamed from: a */
    public Object m42366a() {
        if (this.f522f == null) {
            this.f522f = m42365a(this.f521e);
        }
        return this.f522f;
    }

    /* renamed from: a */
    public final Object m42365a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m42365a(((ContextWrapper) obj).getBaseContext()) : obj;
    }
}
