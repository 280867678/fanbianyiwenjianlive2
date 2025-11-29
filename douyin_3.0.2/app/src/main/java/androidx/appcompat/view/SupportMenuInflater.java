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
import androidx.core.p023d.p024a.SupportMenu;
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
    static final String f574a = "SupportMenuInflater";

    /* renamed from: b */
    static final int f575b = 0;

    /* renamed from: c */
    static final Class<?>[] f576c = {Context.class};

    /* renamed from: d */
    static final Class<?>[] f577d = f576c;

    /* renamed from: h */
    private static final String f578h = "menu";

    /* renamed from: i */
    private static final String f579i = "group";

    /* renamed from: j */
    private static final String f580j = "item";

    /* renamed from: e */
    final Object[] f581e;

    /* renamed from: f */
    final Object[] f582f;

    /* renamed from: g */
    Context f583g;

    /* renamed from: k */
    private Object f584k;

    public SupportMenuInflater(Context context) {
        super(context);
        this.f583g = context;
        this.f581e = new Object[]{context};
        this.f582f = this.f581e;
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
                    xmlResourceParser = this.f583g.getResources().getLayout(i);
                    m38375a(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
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
    private void m38375a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        C0140b bVar = new C0140b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals(f578h)) {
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
                        if (!name2.equals(f579i)) {
                            if (!name2.equals(f580j)) {
                                if (!name2.equals(f578h)) {
                                    str = name2;
                                    z2 = true;
                                    break;
                                } else {
                                    m38375a(xmlPullParser, attributeSet, bVar.m38367c());
                                    break;
                                }
                            } else {
                                bVar.m38368b(attributeSet);
                                break;
                            }
                        } else {
                            bVar.m38373a(attributeSet);
                            break;
                        }
                    } else {
                        break;
                    }
                case 3:
                    String name3 = xmlPullParser.getName();
                    if (!z2 || !name3.equals(str)) {
                        if (!name3.equals(f579i)) {
                            if (!name3.equals(f580j)) {
                                if (!name3.equals(f578h)) {
                                    break;
                                } else {
                                    z = true;
                                    break;
                                }
                            } else if (!bVar.m38366d()) {
                                if (bVar.f602a != null && bVar.f602a.mo34762c()) {
                                    bVar.m38367c();
                                    break;
                                } else {
                                    bVar.m38369b();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            bVar.m38374a();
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
    Object m38377a() {
        if (this.f584k == null) {
            this.f584k = m38376a(this.f583g);
        }
        return this.f584k;
    }

    /* renamed from: a */
    private Object m38376a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m38376a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SupportMenuInflater.java */
    /* renamed from: androidx.appcompat.view.g$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC0139a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private static final Class<?>[] f585a = {MenuItem.class};

        /* renamed from: b */
        private Object f586b;

        /* renamed from: c */
        private Method f587c;

        public MenuItem$OnMenuItemClickListenerC0139a(Object obj, String str) {
            this.f586b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f587c = cls.getMethod(str, f585a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f587c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f587c.invoke(this.f586b, menuItem)).booleanValue();
                }
                this.f587c.invoke(this.f586b, menuItem);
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
    public class C0140b {

        /* renamed from: G */
        private static final int f588G = 0;

        /* renamed from: H */
        private static final int f589H = 0;

        /* renamed from: I */
        private static final int f590I = 0;

        /* renamed from: J */
        private static final int f591J = 0;

        /* renamed from: K */
        private static final int f592K = 0;

        /* renamed from: L */
        private static final boolean f593L = false;

        /* renamed from: M */
        private static final boolean f594M = true;

        /* renamed from: N */
        private static final boolean f595N = true;

        /* renamed from: A */
        private String f596A;

        /* renamed from: B */
        private String f597B;

        /* renamed from: C */
        private CharSequence f598C;

        /* renamed from: D */
        private CharSequence f599D;

        /* renamed from: E */
        private ColorStateList f600E = null;

        /* renamed from: F */
        private PorterDuff.Mode f601F = null;

        /* renamed from: a */
        ActionProvider f602a;

        /* renamed from: c */
        private Menu f604c;

        /* renamed from: d */
        private int f605d;

        /* renamed from: e */
        private int f606e;

        /* renamed from: f */
        private int f607f;

        /* renamed from: g */
        private int f608g;

        /* renamed from: h */
        private boolean f609h;

        /* renamed from: i */
        private boolean f610i;

        /* renamed from: j */
        private boolean f611j;

        /* renamed from: k */
        private int f612k;

        /* renamed from: l */
        private int f613l;

        /* renamed from: m */
        private CharSequence f614m;

        /* renamed from: n */
        private CharSequence f615n;

        /* renamed from: o */
        private int f616o;

        /* renamed from: p */
        private char f617p;

        /* renamed from: q */
        private int f618q;

        /* renamed from: r */
        private char f619r;

        /* renamed from: s */
        private int f620s;

        /* renamed from: t */
        private int f621t;

        /* renamed from: u */
        private boolean f622u;

        /* renamed from: v */
        private boolean f623v;

        /* renamed from: w */
        private boolean f624w;

        /* renamed from: x */
        private int f625x;

        /* renamed from: y */
        private int f626y;

        /* renamed from: z */
        private String f627z;

        public C0140b(Menu menu) {
            this.f604c = menu;
            m38374a();
        }

        /* renamed from: a */
        public void m38374a() {
            this.f605d = 0;
            this.f606e = 0;
            this.f607f = 0;
            this.f608g = 0;
            this.f609h = true;
            this.f610i = true;
        }

        /* renamed from: a */
        public void m38373a(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = SupportMenuInflater.this.f583g.obtainStyledAttributes(attributeSet, C0060R.styleable.MenuGroup);
            this.f605d = obtainStyledAttributes.getResourceId(C0060R.styleable.MenuGroup_android_id, 0);
            this.f606e = obtainStyledAttributes.getInt(C0060R.styleable.MenuGroup_android_menuCategory, 0);
            this.f607f = obtainStyledAttributes.getInt(C0060R.styleable.MenuGroup_android_orderInCategory, 0);
            this.f608g = obtainStyledAttributes.getInt(C0060R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f609h = obtainStyledAttributes.getBoolean(C0060R.styleable.MenuGroup_android_visible, true);
            this.f610i = obtainStyledAttributes.getBoolean(C0060R.styleable.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: b */
        public void m38368b(AttributeSet attributeSet) {
            TintTypedArray a = TintTypedArray.m37788a(SupportMenuInflater.this.f583g, attributeSet, C0060R.styleable.MenuItem);
            this.f612k = a.m37769g(C0060R.styleable.MenuItem_android_id, 0);
            this.f613l = (a.m37795a(C0060R.styleable.MenuItem_android_menuCategory, this.f606e) & SupportMenu.f3362f) | (a.m37795a(C0060R.styleable.MenuItem_android_orderInCategory, this.f607f) & 65535);
            this.f614m = a.m37778d(C0060R.styleable.MenuItem_android_title);
            this.f615n = a.m37778d(C0060R.styleable.MenuItem_android_titleCondensed);
            this.f616o = a.m37769g(C0060R.styleable.MenuItem_android_icon, 0);
            this.f617p = m38371a(a.m37775e(C0060R.styleable.MenuItem_android_alphabeticShortcut));
            this.f618q = a.m37795a(C0060R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.f619r = m38371a(a.m37775e(C0060R.styleable.MenuItem_android_numericShortcut));
            this.f620s = a.m37795a(C0060R.styleable.MenuItem_numericModifiers, 4096);
            if (a.m37766j(C0060R.styleable.MenuItem_android_checkable)) {
                this.f621t = a.m37790a(C0060R.styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f621t = this.f608g;
            }
            this.f622u = a.m37790a(C0060R.styleable.MenuItem_android_checked, false);
            this.f623v = a.m37790a(C0060R.styleable.MenuItem_android_visible, this.f609h);
            this.f624w = a.m37790a(C0060R.styleable.MenuItem_android_enabled, this.f610i);
            this.f625x = a.m37795a(C0060R.styleable.MenuItem_showAsAction, -1);
            this.f597B = a.m37775e(C0060R.styleable.MenuItem_android_onClick);
            this.f626y = a.m37769g(C0060R.styleable.MenuItem_actionLayout, 0);
            this.f627z = a.m37775e(C0060R.styleable.MenuItem_actionViewClass);
            this.f596A = a.m37775e(C0060R.styleable.MenuItem_actionProviderClass);
            boolean z = this.f596A != null;
            if (z && this.f626y == 0 && this.f627z == null) {
                this.f602a = (ActionProvider) m38370a(this.f596A, SupportMenuInflater.f577d, SupportMenuInflater.this.f582f);
            } else {
                if (z) {
                    Log.w(SupportMenuInflater.f574a, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f602a = null;
            }
            this.f598C = a.m37778d(C0060R.styleable.MenuItem_contentDescription);
            this.f599D = a.m37778d(C0060R.styleable.MenuItem_tooltipText);
            if (a.m37766j(C0060R.styleable.MenuItem_iconTintMode)) {
                this.f601F = DrawableUtils.m37514a(a.m37795a(C0060R.styleable.MenuItem_iconTintMode, -1), this.f601F);
            } else {
                this.f601F = null;
            }
            if (a.m37766j(C0060R.styleable.MenuItem_iconTint)) {
                this.f600E = a.m37770g(C0060R.styleable.MenuItem_iconTint);
            } else {
                this.f600E = null;
            }
            a.m37776e();
            this.f611j = false;
        }

        /* renamed from: a */
        private char m38371a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: a */
        private void m38372a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f622u).setVisible(this.f623v).setEnabled(this.f624w).setCheckable(this.f621t >= 1).setTitleCondensed(this.f615n).setIcon(this.f616o);
            int i = this.f625x;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f597B != null) {
                if (!SupportMenuInflater.this.f583g.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC0139a(SupportMenuInflater.this.m38377a(), this.f597B));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            boolean z2 = menuItem instanceof MenuItemImpl;
            if (z2) {
                MenuItemImpl iVar = (MenuItemImpl) menuItem;
            }
            if (this.f621t >= 2) {
                if (z2) {
                    ((MenuItemImpl) menuItem).m38246a(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m38228a(true);
                }
            }
            String str = this.f627z;
            if (str != null) {
                menuItem.setActionView((View) m38370a(str, SupportMenuInflater.f576c, SupportMenuInflater.this.f581e));
                z = true;
            }
            int i2 = this.f626y;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w(SupportMenuInflater.f574a, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider bVar = this.f602a;
            if (bVar != null) {
                MenuItemCompat.m34670a(menuItem, bVar);
            }
            MenuItemCompat.m34668a(menuItem, this.f598C);
            MenuItemCompat.m34664b(menuItem, this.f599D);
            MenuItemCompat.m34666b(menuItem, this.f617p, this.f618q);
            MenuItemCompat.m34675a(menuItem, this.f619r, this.f620s);
            PorterDuff.Mode mode = this.f601F;
            if (mode != null) {
                MenuItemCompat.m34672a(menuItem, mode);
            }
            ColorStateList colorStateList = this.f600E;
            if (colorStateList != null) {
                MenuItemCompat.m34673a(menuItem, colorStateList);
            }
        }

        /* renamed from: b */
        public void m38369b() {
            this.f611j = true;
            m38372a(this.f604c.add(this.f605d, this.f612k, this.f613l, this.f614m));
        }

        /* renamed from: c */
        public SubMenu m38367c() {
            this.f611j = true;
            SubMenu addSubMenu = this.f604c.addSubMenu(this.f605d, this.f612k, this.f613l, this.f614m);
            m38372a(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean m38366d() {
            return this.f611j;
        }

        /* renamed from: a */
        private <T> T m38370a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.f583g.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w(SupportMenuInflater.f574a, "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }
}
