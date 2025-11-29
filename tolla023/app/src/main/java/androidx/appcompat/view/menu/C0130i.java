package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.core.graphics.drawable.C0485a;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import p006b.p007a.C0878h;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1042b;
import p006b.p028g.p038l.AbstractC1097b;

/* renamed from: androidx.appcompat.view.menu.i */
/* loaded from: classes.dex */
public final class C0130i implements AbstractMenuItemC1042b {

    /* renamed from: A */
    private View f568A;

    /* renamed from: B */
    private AbstractC1097b f569B;

    /* renamed from: C */
    private MenuItem.OnActionExpandListener f570C;

    /* renamed from: E */
    private ContextMenu.ContextMenuInfo f572E;

    /* renamed from: a */
    private final int f573a;

    /* renamed from: b */
    private final int f574b;

    /* renamed from: c */
    private final int f575c;

    /* renamed from: d */
    private final int f576d;

    /* renamed from: e */
    private CharSequence f577e;

    /* renamed from: f */
    private CharSequence f578f;

    /* renamed from: g */
    private Intent f579g;

    /* renamed from: h */
    private char f580h;

    /* renamed from: j */
    private char f582j;

    /* renamed from: l */
    private Drawable f584l;

    /* renamed from: n */
    C0126g f586n;

    /* renamed from: o */
    private SubMenuC0150r f587o;

    /* renamed from: p */
    private Runnable f588p;

    /* renamed from: q */
    private MenuItem.OnMenuItemClickListener f589q;

    /* renamed from: r */
    private CharSequence f590r;

    /* renamed from: s */
    private CharSequence f591s;

    /* renamed from: z */
    private int f598z;

    /* renamed from: i */
    private int f581i = 4096;

    /* renamed from: k */
    private int f583k = 4096;

    /* renamed from: m */
    private int f585m = 0;

    /* renamed from: t */
    private ColorStateList f592t = null;

    /* renamed from: u */
    private PorterDuff.Mode f593u = null;

    /* renamed from: v */
    private boolean f594v = false;

    /* renamed from: w */
    private boolean f595w = false;

    /* renamed from: x */
    private boolean f596x = false;

    /* renamed from: y */
    private int f597y = 16;

    /* renamed from: D */
    private boolean f571D = false;

    /* renamed from: androidx.appcompat.view.menu.i$a */
    /* loaded from: classes.dex */
    class C0131a implements AbstractC1097b.AbstractC1099b {
        C0131a() {
            C0130i.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1097b.AbstractC1099b
        /* renamed from: onActionProviderVisibilityChanged */
        public void mo22857xc27331dc(boolean z) {
            C0130i c0130i = C0130i.this;
            c0130i.f586n.m27221L(c0130i);
        }
    }

    public C0130i(C0126g c0126g, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f598z = 0;
        this.f586n = c0126g;
        this.f573a = i2;
        this.f574b = i;
        this.f575c = i3;
        this.f576d = i4;
        this.f577e = charSequence;
        this.f598z = i5;
    }

    /* renamed from: d */
    private static void m27174d(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* renamed from: e */
    private Drawable m27173e(Drawable drawable) {
        if (drawable != null && this.f596x && (this.f594v || this.f595w)) {
            drawable = C0485a.m25572r(drawable).mutate();
            if (this.f594v) {
                C0485a.m25575o(drawable, this.f592t);
            }
            if (this.f595w) {
                C0485a.m25574p(drawable, this.f593u);
            }
            this.f596x = false;
        }
        return drawable;
    }

    /* renamed from: A */
    public boolean m27177A() {
        return this.f586n.mo27117J() && m27171g() != 0;
    }

    /* renamed from: B */
    public boolean m27176B() {
        return (this.f598z & 4) == 4;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b
    /* renamed from: a */
    public AbstractMenuItemC1042b mo22995a(AbstractC1097b abstractC1097b) {
        AbstractC1097b abstractC1097b2 = this.f569B;
        if (abstractC1097b2 != null) {
            abstractC1097b2.m22862h();
        }
        this.f568A = null;
        this.f569B = abstractC1097b;
        this.f586n.mo10255M(true);
        AbstractC1097b abstractC1097b3 = this.f569B;
        if (abstractC1097b3 != null) {
            abstractC1097b3.mo22860j(new C0131a());
        }
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b
    /* renamed from: b */
    public AbstractC1097b mo22994b() {
        return this.f569B;
    }

    /* renamed from: c */
    public void m27175c() {
        this.f586n.m27222K(this);
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f598z & 8) == 0) {
            return false;
        }
        if (this.f568A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f570C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f586n.mo27115f(this);
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m27168j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f570C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
            return false;
        }
        return this.f586n.mo27112m(this);
    }

    /* renamed from: f */
    public int m27172f() {
        return this.f576d;
    }

    /* renamed from: g */
    public char m27171g() {
        return this.f586n.mo27118I() ? this.f582j : this.f580h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public View getActionView() {
        View view = this.f568A;
        if (view != null) {
            return view;
        }
        AbstractC1097b abstractC1097b = this.f569B;
        if (abstractC1097b == null) {
            return null;
        }
        View mo22866d = abstractC1097b.mo22866d(this);
        this.f568A = mo22866d;
        return mo22866d;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f583k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f582j;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f590r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f574b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f584l;
        if (drawable != null) {
            return m27173e(drawable);
        }
        if (this.f585m == 0) {
            return null;
        }
        Drawable m23785d = C0881a.m23785d(this.f586n.m27183w(), this.f585m);
        this.f585m = 0;
        this.f584l = m23785d;
        return m27173e(m23785d);
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f592t;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f593u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f579g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f573a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f572E;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f581i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f580h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f575c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f587o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f577e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f578f;
        if (charSequence == null) {
            charSequence = this.f577e;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f591s;
    }

    /* renamed from: h */
    public String m27170h() {
        int i;
        char m27171g = m27171g();
        if (m27171g == 0) {
            return "";
        }
        Resources resources = this.f586n.m27183w().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f586n.m27183w()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C0878h.f4391m));
        }
        int i2 = this.f586n.mo27118I() ? this.f583k : this.f581i;
        m27174d(sb, i2, BufferedRandomAccessFile.BuffSz_, resources.getString(C0878h.f4387i));
        m27174d(sb, i2, 4096, resources.getString(C0878h.f4383e));
        m27174d(sb, i2, 2, resources.getString(C0878h.f4382d));
        m27174d(sb, i2, 1, resources.getString(C0878h.f4388j));
        m27174d(sb, i2, 4, resources.getString(C0878h.f4390l));
        m27174d(sb, i2, 8, resources.getString(C0878h.f4386h));
        if (m27171g == '\b') {
            i = C0878h.f4384f;
        } else if (m27171g == '\n') {
            i = C0878h.f4385g;
        } else if (m27171g != ' ') {
            sb.append(m27171g);
            return sb.toString();
        } else {
            i = C0878h.f4389k;
        }
        sb.append(resources.getString(i));
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f587o != null;
    }

    /* renamed from: i */
    public CharSequence m27169i(AbstractC0143n.AbstractC0144a abstractC0144a) {
        return (abstractC0144a == null || !abstractC0144a.mo10381d()) ? getTitle() : getTitleCondensed();
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f571D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f597y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f597y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f597y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1097b abstractC1097b = this.f569B;
        return (abstractC1097b == null || !abstractC1097b.mo22863g()) ? (this.f597y & 8) == 0 : (this.f597y & 8) == 0 && this.f569B.mo22868b();
    }

    /* renamed from: j */
    public boolean m27168j() {
        AbstractC1097b abstractC1097b;
        if ((this.f598z & 8) != 0) {
            if (this.f568A == null && (abstractC1097b = this.f569B) != null) {
                this.f568A = abstractC1097b.mo22866d(this);
            }
            return this.f568A != null;
        }
        return false;
    }

    /* renamed from: k */
    public boolean m27167k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f589q;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(this)) {
            C0126g c0126g = this.f586n;
            if (c0126g.mo27114h(c0126g, this)) {
                return true;
            }
            Runnable runnable = this.f588p;
            if (runnable != null) {
                runnable.run();
                return true;
            }
            if (this.f579g != null) {
                try {
                    this.f586n.m27183w().startActivity(this.f579g);
                    return true;
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                }
            }
            AbstractC1097b abstractC1097b = this.f569B;
            return abstractC1097b != null && abstractC1097b.mo22865e();
        }
        return true;
    }

    /* renamed from: l */
    public boolean m27166l() {
        return (this.f597y & 32) == 32;
    }

    /* renamed from: m */
    public boolean m27165m() {
        return (this.f597y & 4) != 0;
    }

    /* renamed from: n */
    public boolean m27164n() {
        return (this.f598z & 1) == 1;
    }

    /* renamed from: o */
    public boolean m27163o() {
        return (this.f598z & 2) == 2;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: p */
    public AbstractMenuItemC1042b setActionView(int i) {
        Context m27183w = this.f586n.m27183w();
        setActionView(LayoutInflater.from(m27183w).inflate(i, (ViewGroup) new LinearLayout(m27183w), false));
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: q */
    public AbstractMenuItemC1042b setActionView(View view) {
        int i;
        this.f568A = view;
        this.f569B = null;
        if (view != null && view.getId() == -1 && (i = this.f573a) > 0) {
            view.setId(i);
        }
        this.f586n.m27222K(this);
        return this;
    }

    /* renamed from: r */
    public void m27160r(boolean z) {
        this.f571D = z;
        this.f586n.mo10255M(false);
    }

    /* renamed from: s */
    public void m27159s(boolean z) {
        int i = this.f597y;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.f597y = i2;
        if (i != i2) {
            this.f586n.mo10255M(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f582j == c) {
            return this;
        }
        this.f582j = Character.toLowerCase(c);
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f582j == c && this.f583k == i) {
            return this;
        }
        this.f582j = Character.toLowerCase(c);
        this.f583k = KeyEvent.normalizeMetaState(i);
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f597y;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f597y = i2;
        if (i != i2) {
            this.f586n.mo10255M(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f597y & 4) != 0) {
            this.f586n.m27211X(this);
        } else {
            m27159s(z);
        }
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: setContentDescription */
    public AbstractMenuItemC1042b mo27599setContentDescription(CharSequence charSequence) {
        this.f590r = charSequence;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f597y = z ? this.f597y | 16 : this.f597y & (-17);
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f584l = null;
        this.f585m = i;
        this.f596x = true;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f585m = 0;
        this.f584l = drawable;
        this.f596x = true;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f592t = colorStateList;
        this.f594v = true;
        this.f596x = true;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f593u = mode;
        this.f595w = true;
        this.f596x = true;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f579g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f580h == c) {
            return this;
        }
        this.f580h = c;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f580h == c && this.f581i == i) {
            return this;
        }
        this.f580h = c;
        this.f581i = KeyEvent.normalizeMetaState(i);
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f570C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f589q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f580h = c;
        this.f582j = Character.toLowerCase(c2);
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f580h = c;
        this.f581i = KeyEvent.normalizeMetaState(i);
        this.f582j = Character.toLowerCase(c2);
        this.f583k = KeyEvent.normalizeMetaState(i2);
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            this.f598z = i;
            this.f586n.m27222K(this);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f586n.m27183w().getString(i));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f577e = charSequence;
        this.f586n.mo10255M(false);
        SubMenuC0150r subMenuC0150r = this.f587o;
        if (subMenuC0150r != null) {
            subMenuC0150r.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f578f = charSequence;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: setTooltipText */
    public AbstractMenuItemC1042b mo27600setTooltipText(CharSequence charSequence) {
        this.f591s = charSequence;
        this.f586n.mo10255M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m27153y(z)) {
            this.f586n.m27221L(this);
        }
        return this;
    }

    /* renamed from: t */
    public void m27158t(boolean z) {
        this.f597y = (z ? 4 : 0) | (this.f597y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f577e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: u */
    public void m27157u(boolean z) {
        this.f597y = z ? this.f597y | 32 : this.f597y & (-33);
    }

    /* renamed from: v */
    public void m27156v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f572E = contextMenuInfo;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: w */
    public AbstractMenuItemC1042b setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    /* renamed from: x */
    public void m27154x(SubMenuC0150r subMenuC0150r) {
        this.f587o = subMenuC0150r;
        subMenuC0150r.setHeaderTitle(getTitle());
    }

    /* renamed from: y */
    public boolean m27153y(boolean z) {
        int i = this.f597y;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f597y = i2;
        return i != i2;
    }

    /* renamed from: z */
    public boolean m27152z() {
        return this.f586n.m27226C();
    }
}
