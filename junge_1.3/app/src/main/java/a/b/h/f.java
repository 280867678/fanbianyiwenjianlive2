package a.b.h;

import a.b.h.i.i;
import a.b.h.i.j;
import a.b.i.e0;
import a.b.i.x0;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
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

/* loaded from: classes.dex */
public class f extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    public static final Class<?>[] f172e;

    /* renamed from: f  reason: collision with root package name */
    public static final Class<?>[] f173f;

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f174a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f175b;

    /* renamed from: c  reason: collision with root package name */
    public Context f176c;

    /* renamed from: d  reason: collision with root package name */
    public Object f177d;

    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        public static final Class<?>[] f178c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        public Object f179a;

        /* renamed from: b  reason: collision with root package name */
        public Method f180b;

        public a(Object obj, String str) {
            this.f179a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f180b = cls.getMethod(str, f178c);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f180b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f180b.invoke(this.f179a, menuItem)).booleanValue();
                }
                this.f180b.invoke(this.f179a, menuItem);
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b {
        public a.h.j.b A;
        public CharSequence B;
        public CharSequence C;

        /* renamed from: a  reason: collision with root package name */
        public Menu f181a;
        public boolean h;
        public int i;
        public int j;
        public CharSequence k;
        public CharSequence l;
        public int m;
        public char n;
        public int o;
        public char p;
        public int q;
        public int r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public String x;
        public String y;
        public String z;
        public ColorStateList D = null;
        public PorterDuff.Mode E = null;

        /* renamed from: b  reason: collision with root package name */
        public int f182b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f183c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f184d = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f185e = 0;

        /* renamed from: f  reason: collision with root package name */
        public boolean f186f = true;

        /* renamed from: g  reason: collision with root package name */
        public boolean f187g = true;

        public b(Menu menu) {
            this.f181a = menu;
        }

        public SubMenu a() {
            this.h = true;
            SubMenu addSubMenu = this.f181a.addSubMenu(this.f182b, this.i, this.j, this.k);
            c(addSubMenu.getItem());
            return addSubMenu;
        }

        public final <T> T b(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f176c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
                return null;
            }
        }

        public final void c(MenuItem menuItem) {
            int i = Build.VERSION.SDK_INT;
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i2 = this.v;
            if (i2 >= 0) {
                menuItem.setShowAsAction(i2);
            }
            if (this.z != null) {
                if (!f.this.f176c.isRestricted()) {
                    f fVar = f.this;
                    if (fVar.f177d == null) {
                        fVar.f177d = fVar.a(fVar.f176c);
                    }
                    menuItem.setOnMenuItemClickListener(new a(fVar.f177d, this.z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            boolean z2 = menuItem instanceof i;
            if (z2) {
                i iVar = (i) menuItem;
            }
            if (this.r >= 2) {
                if (z2) {
                    ((i) menuItem).k(true);
                } else if (menuItem instanceof j) {
                    j jVar = (j) menuItem;
                    try {
                        if (jVar.f262e == null) {
                            jVar.f262e = jVar.f261d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        jVar.f262e.invoke(jVar.f261d, Boolean.TRUE);
                    } catch (Exception e2) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                    }
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) b(str, f.f172e, f.this.f174a));
                z = true;
            }
            int i3 = this.w;
            if (i3 > 0) {
                if (!z) {
                    menuItem.setActionView(i3);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            a.h.j.b bVar = this.A;
            if (bVar != null) {
                if (menuItem instanceof a.h.e.a.b) {
                    ((a.h.e.a.b) menuItem).a(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.B;
            boolean z3 = menuItem instanceof a.h.e.a.b;
            if (z3) {
                ((a.h.e.a.b) menuItem).mo2setContentDescription(charSequence);
            } else if (i >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.C;
            if (z3) {
                ((a.h.e.a.b) menuItem).mo3setTooltipText(charSequence2);
            } else if (i >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c2 = this.n;
            int i4 = this.o;
            if (z3) {
                ((a.h.e.a.b) menuItem).setAlphabeticShortcut(c2, i4);
            } else if (i >= 26) {
                menuItem.setAlphabeticShortcut(c2, i4);
            }
            char c3 = this.p;
            int i5 = this.q;
            if (z3) {
                ((a.h.e.a.b) menuItem).setNumericShortcut(c3, i5);
            } else if (i >= 26) {
                menuItem.setNumericShortcut(c3, i5);
            }
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                if (z3) {
                    ((a.h.e.a.b) menuItem).setIconTintMode(mode);
                } else if (i >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList == null) {
                return;
            }
            if (z3) {
                ((a.h.e.a.b) menuItem).setIconTintList(colorStateList);
            } else if (i >= 26) {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f172e = clsArr;
        f173f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f176c = context;
        Object[] objArr = {context};
        this.f174a = objArr;
        this.f175b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        a.h.j.b bVar;
        ColorStateList colorStateList;
        b bVar2 = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException(b.a.a.a.a.e("Expecting menu, got ", name));
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            } else if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar2.f182b = 0;
                        bVar2.f183c = 0;
                        bVar2.f184d = 0;
                        bVar2.f185e = 0;
                        bVar2.f186f = true;
                        bVar2.f187g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.h) {
                            a.h.j.b bVar3 = bVar2.A;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.h = true;
                                bVar2.c(bVar2.f181a.add(bVar2.f182b, bVar2.i, bVar2.j, bVar2.k));
                            } else {
                                bVar2.a();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                    eventType = xmlPullParser.next();
                }
                eventType = xmlPullParser.next();
            } else {
                if (!z2) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals("group")) {
                        TypedArray obtainStyledAttributes = f.this.f176c.obtainStyledAttributes(attributeSet, a.b.b.q);
                        bVar2.f182b = obtainStyledAttributes.getResourceId(1, 0);
                        bVar2.f183c = obtainStyledAttributes.getInt(3, 0);
                        bVar2.f184d = obtainStyledAttributes.getInt(4, 0);
                        bVar2.f185e = obtainStyledAttributes.getInt(5, 0);
                        bVar2.f186f = obtainStyledAttributes.getBoolean(2, true);
                        bVar2.f187g = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                    } else if (name3.equals("item")) {
                        x0 p = x0.p(f.this.f176c, attributeSet, a.b.b.r);
                        bVar2.i = p.l(2, 0);
                        bVar2.j = (p.j(5, bVar2.f183c) & (-65536)) | (p.j(6, bVar2.f184d) & 65535);
                        bVar2.k = p.n(7);
                        bVar2.l = p.n(8);
                        bVar2.m = p.l(0, 0);
                        String m = p.m(9);
                        bVar2.n = m == null ? (char) 0 : m.charAt(0);
                        bVar2.o = p.j(16, 4096);
                        String m2 = p.m(10);
                        bVar2.p = m2 == null ? (char) 0 : m2.charAt(0);
                        bVar2.q = p.j(20, 4096);
                        bVar2.r = p.o(11) ? p.a(11, false) : bVar2.f185e;
                        bVar2.s = p.a(3, false);
                        bVar2.t = p.a(4, bVar2.f186f);
                        bVar2.u = p.a(1, bVar2.f187g);
                        bVar2.v = p.j(21, -1);
                        bVar2.z = p.m(12);
                        bVar2.w = p.l(13, 0);
                        bVar2.x = p.m(15);
                        String m3 = p.m(14);
                        bVar2.y = m3;
                        boolean z3 = m3 != null;
                        if (z3 && bVar2.w == 0 && bVar2.x == null) {
                            bVar = (a.h.j.b) bVar2.b(m3, f173f, f.this.f175b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            bVar = null;
                        }
                        bVar2.A = bVar;
                        bVar2.B = p.n(17);
                        bVar2.C = p.n(22);
                        if (p.o(19)) {
                            bVar2.E = e0.d(p.j(19, -1), bVar2.E);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            bVar2.E = null;
                        }
                        if (p.o(18)) {
                            colorStateList = p.c(18);
                        }
                        bVar2.D = colorStateList;
                        p.f490b.recycle();
                        bVar2.h = false;
                    } else {
                        if (name3.equals("menu")) {
                            b(xmlPullParser, attributeSet, bVar2.a());
                        } else {
                            z2 = true;
                            str = name3;
                        }
                        eventType = xmlPullParser.next();
                    }
                }
                eventType = xmlPullParser.next();
            }
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof a.h.e.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f176c.getResources().getLayout(i);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
