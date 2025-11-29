package tencent.p426n;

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
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tencent.p271i.C2348b;
import tencent.p303j0.SupportMenu;
import tencent.p303j0.SupportMenuItem;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuItemWrapperICS;
import tencent.p458o0.ActionProvider;
import tencent.p488p.DrawableUtils;
import tencent.p488p.TintTypedArray;
import tencent.p583s1.outline;

/* renamed from: tencent.n.f */
/* loaded from: classes.dex */
public class SupportMenuInflater extends MenuInflater {

    /* renamed from: e */
    public static final Class<?>[] f14094e;

    /* renamed from: f */
    public static final Class<?>[] f14095f;

    /* renamed from: a */
    public final Object[] f14096a;

    /* renamed from: b */
    public final Object[] f14097b;

    /* renamed from: c */
    public Context f14098c;

    /* renamed from: d */
    public Object f14099d;

    /* compiled from: SupportMenuInflater.java */
    /* renamed from: tencent.n.f$a */
    /* loaded from: classes.dex */
    public static class MenuItem$OnMenuItemClickListenerC3326a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c */
        public static final Class<?>[] f14100c = {MenuItem.class};

        /* renamed from: a */
        public Object f14101a;

        /* renamed from: b */
        public Method f14102b;

        public MenuItem$OnMenuItemClickListenerC3326a(Object obj, String str) {
            this.f14101a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f14102b = cls.getMethod(str, f14100c);
            } catch (Exception e) {
                StringBuilder W = outline.m3643W("Couldn't resolve menu item onClick handler ", str, " in class ");
                W.append(cls.getName());
                InflateException inflateException = new InflateException(W.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f14102b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f14102b.invoke(this.f14101a, menuItem)).booleanValue();
                }
                this.f14102b.invoke(this.f14101a, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* compiled from: SupportMenuInflater.java */
    /* renamed from: tencent.n.f$b */
    /* loaded from: classes.dex */
    public class C3327b {

        /* renamed from: A */
        public ActionProvider f14103A;

        /* renamed from: B */
        public CharSequence f14104B;

        /* renamed from: C */
        public CharSequence f14105C;

        /* renamed from: a */
        public Menu f14108a;

        /* renamed from: h */
        public boolean f14115h;

        /* renamed from: i */
        public int f14116i;

        /* renamed from: j */
        public int f14117j;

        /* renamed from: k */
        public CharSequence f14118k;

        /* renamed from: l */
        public CharSequence f14119l;

        /* renamed from: m */
        public int f14120m;

        /* renamed from: n */
        public char f14121n;

        /* renamed from: o */
        public int f14122o;

        /* renamed from: p */
        public char f14123p;

        /* renamed from: q */
        public int f14124q;

        /* renamed from: r */
        public int f14125r;

        /* renamed from: s */
        public boolean f14126s;

        /* renamed from: t */
        public boolean f14127t;

        /* renamed from: u */
        public boolean f14128u;

        /* renamed from: v */
        public int f14129v;

        /* renamed from: w */
        public int f14130w;

        /* renamed from: x */
        public String f14131x;

        /* renamed from: y */
        public String f14132y;

        /* renamed from: z */
        public String f14133z;

        /* renamed from: D */
        public ColorStateList f14106D = null;

        /* renamed from: E */
        public PorterDuff.Mode f14107E = null;

        /* renamed from: b */
        public int f14109b = 0;

        /* renamed from: c */
        public int f14110c = 0;

        /* renamed from: d */
        public int f14111d = 0;

        /* renamed from: e */
        public int f14112e = 0;

        /* renamed from: f */
        public boolean f14113f = true;

        /* renamed from: g */
        public boolean f14114g = true;

        public C3327b(Menu menu) {
            this.f14108a = menu;
        }

        /* renamed from: a */
        public SubMenu m6916a() {
            this.f14115h = true;
            SubMenu addSubMenu = this.f14108a.addSubMenu(this.f14109b, this.f14116i, this.f14117j, this.f14118k);
            m6914c(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: b */
        public final <T> T m6915b(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.f14098c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        /* renamed from: c */
        public final void m6914c(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f14126s).setVisible(this.f14127t).setEnabled(this.f14128u).setCheckable(this.f14125r >= 1).setTitleCondensed(this.f14119l).setIcon(this.f14120m);
            int i = this.f14129v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f14133z != null) {
                if (!SupportMenuInflater.this.f14098c.isRestricted()) {
                    SupportMenuInflater fVar = SupportMenuInflater.this;
                    if (fVar.f14099d == null) {
                        fVar.f14099d = fVar.m6918a(fVar.f14098c);
                    }
                    menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC3326a(fVar.f14099d, this.f14133z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f14125r >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    ((MenuItemImpl) menuItem).m6641k(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    MenuItemWrapperICS jVar = (MenuItemWrapperICS) menuItem;
                    try {
                        if (jVar.f15184e == null) {
                            jVar.f15184e = jVar.f15183d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        jVar.f15184e.invoke(jVar.f15183d, Boolean.TRUE);
                    } catch (Exception e) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
                    }
                }
            }
            String str = this.f14131x;
            if (str != null) {
                menuItem.setActionView((View) m6915b(str, SupportMenuInflater.f14094e, SupportMenuInflater.this.f14096a));
                z = true;
            }
            int i2 = this.f14130w;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider bVar = this.f14103A;
            if (bVar != null) {
                if (menuItem instanceof SupportMenuItem) {
                    ((SupportMenuItem) menuItem).mo6651a(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.f14104B;
            boolean z2 = menuItem instanceof SupportMenuItem;
            if (z2) {
                ((SupportMenuItem) menuItem).mo12773setContentDescription(charSequence);
            } else {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.f14105C;
            if (z2) {
                ((SupportMenuItem) menuItem).mo12774setTooltipText(charSequence2);
            } else {
                menuItem.setTooltipText(charSequence2);
            }
            char c = this.f14121n;
            int i3 = this.f14122o;
            if (z2) {
                ((SupportMenuItem) menuItem).setAlphabeticShortcut(c, i3);
            } else {
                menuItem.setAlphabeticShortcut(c, i3);
            }
            char c2 = this.f14123p;
            int i4 = this.f14124q;
            if (z2) {
                ((SupportMenuItem) menuItem).setNumericShortcut(c2, i4);
            } else {
                menuItem.setNumericShortcut(c2, i4);
            }
            PorterDuff.Mode mode = this.f14107E;
            if (mode != null) {
                if (z2) {
                    ((SupportMenuItem) menuItem).setIconTintMode(mode);
                } else {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.f14106D;
            if (colorStateList == null) {
                return;
            }
            if (z2) {
                ((SupportMenuItem) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f14094e = clsArr;
        f14095f = clsArr;
    }

    public SupportMenuInflater(Context context) {
        super(context);
        this.f14098c = context;
        Object[] objArr = {context};
        this.f14096a = objArr;
        this.f14097b = objArr;
    }

    /* renamed from: a */
    public final Object m6918a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m6918a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* renamed from: b */
    public final void m6917b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        ColorStateList colorStateList;
        C3327b bVar = new C3327b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException(outline.m3662D("Expecting menu, got ", name));
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType != 1) {
                z = z;
                z = z;
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z2 && name2.equals(str)) {
                            str = null;
                            z2 = false;
                            eventType = xmlPullParser.next();
                            z = z;
                            z2 = z2;
                        } else if (name2.equals("group")) {
                            bVar.f14109b = 0;
                            bVar.f14110c = 0;
                            bVar.f14111d = 0;
                            bVar.f14112e = 0;
                            bVar.f14113f = true;
                            bVar.f14114g = true;
                            z = z;
                        } else if (name2.equals("item")) {
                            z = z;
                            if (!bVar.f14115h) {
                                ActionProvider bVar2 = bVar.f14103A;
                                if (bVar2 == null || !bVar2.mo6601a()) {
                                    bVar.f14115h = true;
                                    bVar.m6914c(bVar.f14108a.add(bVar.f14109b, bVar.f14116i, bVar.f14117j, bVar.f14118k));
                                    z = z;
                                } else {
                                    bVar.m6916a();
                                    z = z;
                                }
                            }
                        } else {
                            z = z;
                            if (name2.equals("menu")) {
                                z = true;
                            }
                        }
                    }
                    eventType = xmlPullParser.next();
                    z = z;
                    z2 = z2;
                } else {
                    if (!z2) {
                        String name3 = xmlPullParser.getName();
                        if (name3.equals("group")) {
                            TypedArray obtainStyledAttributes = SupportMenuInflater.this.f14098c.obtainStyledAttributes(attributeSet, C2348b.f10455p);
                            bVar.f14109b = obtainStyledAttributes.getResourceId(1, 0);
                            bVar.f14110c = obtainStyledAttributes.getInt(3, 0);
                            bVar.f14111d = obtainStyledAttributes.getInt(4, 0);
                            bVar.f14112e = obtainStyledAttributes.getInt(5, 0);
                            bVar.f14113f = obtainStyledAttributes.getBoolean(2, true);
                            bVar.f14114g = obtainStyledAttributes.getBoolean(0, true);
                            obtainStyledAttributes.recycle();
                            z = z;
                        } else if (name3.equals("item")) {
                            TintTypedArray q = TintTypedArray.m5158q(SupportMenuInflater.this.f14098c, attributeSet, C2348b.f10456q);
                            bVar.f14116i = q.m5162m(2, 0);
                            bVar.f14117j = (q.m5165j(5, bVar.f14110c) & TBinaryProtocol.f4197a) | (q.m5165j(6, bVar.f14111d) & 65535);
                            bVar.f14118k = q.m5160o(7);
                            bVar.f14119l = q.m5160o(8);
                            bVar.f14120m = q.m5162m(0, 0);
                            String n = q.m5161n(9);
                            bVar.f14121n = n == null ? (char) 0 : n.charAt(0);
                            bVar.f14122o = q.m5165j(16, RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
                            String n2 = q.m5161n(10);
                            bVar.f14123p = n2 == null ? (char) 0 : n2.charAt(0);
                            bVar.f14124q = q.m5165j(20, RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
                            if (q.m5159p(11)) {
                                bVar.f14125r = q.m5174a(11, false) ? 1 : 0;
                            } else {
                                bVar.f14125r = bVar.f14112e;
                            }
                            bVar.f14126s = q.m5174a(3, false);
                            bVar.f14127t = q.m5174a(4, bVar.f14113f);
                            bVar.f14128u = q.m5174a(1, bVar.f14114g);
                            bVar.f14129v = q.m5165j(21, -1);
                            bVar.f14133z = q.m5161n(12);
                            bVar.f14130w = q.m5162m(13, 0);
                            bVar.f14131x = q.m5161n(15);
                            String n3 = q.m5161n(14);
                            bVar.f14132y = n3;
                            boolean z3 = n3 != null;
                            if (z3 && bVar.f14130w == 0 && bVar.f14131x == null) {
                                bVar.f14103A = (ActionProvider) bVar.m6915b(n3, f14095f, SupportMenuInflater.this.f14097b);
                            } else {
                                if (z3) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                bVar.f14103A = null;
                            }
                            bVar.f14104B = q.m5160o(17);
                            bVar.f14105C = q.m5160o(22);
                            if (q.m5159p(19)) {
                                bVar.f14107E = DrawableUtils.m5081c(q.m5165j(19, -1), bVar.f14107E);
                                colorStateList = null;
                            } else {
                                colorStateList = null;
                                bVar.f14107E = null;
                            }
                            if (q.m5159p(18)) {
                                bVar.f14106D = q.m5172c(18);
                            } else {
                                bVar.f14106D = colorStateList;
                            }
                            q.f16731b.recycle();
                            bVar.f14115h = false;
                            z = z;
                        } else {
                            if (name3.equals("menu")) {
                                m6917b(xmlPullParser, attributeSet, bVar.m6916a());
                            } else {
                                str = name3;
                                z2 = true;
                            }
                            eventType = xmlPullParser.next();
                            z = z;
                            z2 = z2;
                        }
                    }
                    eventType = xmlPullParser.next();
                    z = z;
                    z2 = z2;
                }
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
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
                    xmlResourceParser = this.f14098c.getResources().getLayout(i);
                    m6917b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (XmlPullParserException e) {
                    throw new InflateException("Error inflating menu XML", e);
                }
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
