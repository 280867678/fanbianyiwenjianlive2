package tencent.p457o;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p303j0.SupportMenuItem;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.ActionProvider;

/* renamed from: tencent.o.i */
/* loaded from: classes.dex */
public final class MenuItemImpl implements SupportMenuItem {

    /* renamed from: A */
    public ActionProvider f15153A;

    /* renamed from: B */
    public MenuItem.OnActionExpandListener f15154B;

    /* renamed from: D */
    public ContextMenu.ContextMenuInfo f15156D;

    /* renamed from: a */
    public final int f15157a;

    /* renamed from: b */
    public final int f15158b;

    /* renamed from: c */
    public final int f15159c;

    /* renamed from: d */
    public final int f15160d;

    /* renamed from: e */
    public CharSequence f15161e;

    /* renamed from: f */
    public CharSequence f15162f;

    /* renamed from: g */
    public Intent f15163g;

    /* renamed from: h */
    public char f15164h;

    /* renamed from: j */
    public char f15166j;

    /* renamed from: l */
    public Drawable f15168l;

    /* renamed from: n */
    public MenuBuilder f15170n;

    /* renamed from: o */
    public SubMenuBuilder f15171o;

    /* renamed from: p */
    public MenuItem.OnMenuItemClickListener f15172p;

    /* renamed from: q */
    public CharSequence f15173q;

    /* renamed from: r */
    public CharSequence f15174r;

    /* renamed from: y */
    public int f15181y;

    /* renamed from: z */
    public View f15182z;

    /* renamed from: i */
    public int f15165i = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;

    /* renamed from: k */
    public int f15167k = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;

    /* renamed from: m */
    public int f15169m = 0;

    /* renamed from: s */
    public ColorStateList f15175s = null;

    /* renamed from: t */
    public PorterDuff.Mode f15176t = null;

    /* renamed from: u */
    public boolean f15177u = false;

    /* renamed from: v */
    public boolean f15178v = false;

    /* renamed from: w */
    public boolean f15179w = false;

    /* renamed from: x */
    public int f15180x = 16;

    /* renamed from: C */
    public boolean f15155C = false;

    /* compiled from: MenuItemImpl.java */
    /* renamed from: tencent.o.i$a */
    /* loaded from: classes.dex */
    public class C3574a implements ActionProvider.AbstractC3587b {
        public C3574a() {
        }
    }

    public MenuItemImpl(MenuBuilder gVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f15181y = 0;
        this.f15170n = gVar;
        this.f15157a = i2;
        this.f15158b = i;
        this.f15159c = i3;
        this.f15160d = i4;
        this.f15161e = charSequence;
        this.f15181y = i5;
    }

    /* renamed from: c */
    public static void m6649c(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // tencent.p303j0.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo6651a(ActionProvider bVar) {
        ActionProvider bVar2 = this.f15153A;
        if (bVar2 != null) {
            bVar2.f15232b = null;
            bVar2.f15231a = null;
        }
        this.f15182z = null;
        this.f15153A = bVar;
        this.f15170n.mo6664q(true);
        ActionProvider bVar3 = this.f15153A;
        if (bVar3 != null) {
            bVar3.mo6594h(new C3574a());
        }
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem
    /* renamed from: b */
    public ActionProvider mo6650b() {
        return this.f15153A;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f15181y & 8) == 0) {
            return false;
        }
        if (this.f15182z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f15154B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f15170n.mo6614d(this);
        }
        return false;
    }

    /* renamed from: d */
    public final Drawable m6648d(Drawable drawable) {
        if (drawable != null && this.f15179w && (this.f15177u || this.f15178v)) {
            drawable = drawable.mutate();
            if (this.f15177u) {
                drawable.setTintList(this.f15175s);
            }
            if (this.f15178v) {
                drawable.setTintMode(this.f15176t);
            }
            this.f15179w = false;
        }
        return drawable;
    }

    /* renamed from: e */
    public char m6647e() {
        return this.f15170n.mo6608n() ? this.f15166j : this.f15164h;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m6646f()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f15154B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f15170n.mo6612f(this);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m6646f() {
        ActionProvider bVar;
        if ((this.f15181y & 8) == 0) {
            return false;
        }
        if (this.f15182z == null && (bVar = this.f15153A) != null) {
            this.f15182z = bVar.mo6598d(this);
        }
        return this.f15182z != null;
    }

    /* renamed from: g */
    public boolean m6645g() {
        return (this.f15180x & 32) == 32;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f15182z;
        if (view != null) {
            return view;
        }
        ActionProvider bVar = this.f15153A;
        if (bVar == null) {
            return null;
        }
        View d = bVar.mo6598d(this);
        this.f15182z = d;
        return d;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f15167k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f15166j;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f15173q;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f15158b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f15168l;
        if (drawable != null) {
            return m6648d(drawable);
        }
        int i = this.f15169m;
        if (i == 0) {
            return null;
        }
        Drawable a = AppCompatResources.m7561a(this.f15170n.f15126a, i);
        this.f15169m = 0;
        this.f15168l = a;
        return m6648d(a);
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f15175s;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f15176t;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f15163g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f15157a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f15156D;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f15165i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f15164h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f15159c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f15171o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f15161e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f15162f;
        return charSequence != null ? charSequence : this.f15161e;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f15174r;
    }

    /* renamed from: h */
    public boolean m6644h() {
        return (this.f15180x & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f15171o != null;
    }

    /* renamed from: i */
    public SupportMenuItem m6643i(View view) {
        int i;
        this.f15182z = view;
        this.f15153A = null;
        if (view != null && view.getId() == -1 && (i = this.f15157a) > 0) {
            view.setId(i);
        }
        this.f15170n.m6665p();
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f15155C;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f15180x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f15180x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f15180x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider bVar = this.f15153A;
        return (bVar == null || !bVar.mo6595g()) ? (this.f15180x & 8) == 0 : (this.f15180x & 8) == 0 && this.f15153A.mo6600b();
    }

    /* renamed from: j */
    public void m6642j(boolean z) {
        int i = this.f15180x;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.f15180x = i2;
        if (i != i2) {
            this.f15170n.mo6664q(false);
        }
    }

    /* renamed from: k */
    public void m6641k(boolean z) {
        this.f15180x = (z ? 4 : 0) | (this.f15180x & (-5));
    }

    /* renamed from: l */
    public void m6640l(boolean z) {
        if (z) {
            this.f15180x |= 32;
        } else {
            this.f15180x &= -33;
        }
    }

    /* renamed from: m */
    public boolean m6639m(boolean z) {
        int i = this.f15180x;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f15180x = i2;
        return i != i2;
    }

    /* renamed from: n */
    public boolean m6638n() {
        return this.f15170n.mo6607o() && m6647e() != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        m6643i(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f15166j == c) {
            return this;
        }
        this.f15166j = Character.toLowerCase(c);
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f15180x;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f15180x = i2;
        if (i != i2) {
            this.f15170n.mo6664q(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f15180x & 4) != 0) {
            MenuBuilder gVar = this.f15170n;
            Objects.requireNonNull(gVar);
            int groupId = getGroupId();
            int size = gVar.f15131f.size();
            gVar.m6673B();
            for (int i = 0; i < size; i++) {
                MenuItemImpl iVar = gVar.f15131f.get(i);
                if (iVar.f15158b == groupId && iVar.m6644h() && iVar.isCheckable()) {
                    iVar.m6642j(iVar == this);
                }
            }
            gVar.m6674A();
        } else {
            m6642j(z);
        }
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setContentDescription */
    public MenuItem mo12773setContentDescription(CharSequence charSequence) {
        this.f15173q = charSequence;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f15180x |= 16;
        } else {
            this.f15180x &= -17;
        }
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f15169m = 0;
        this.f15168l = drawable;
        this.f15179w = true;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f15175s = colorStateList;
        this.f15177u = true;
        this.f15179w = true;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f15176t = mode;
        this.f15178v = true;
        this.f15179w = true;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f15163g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f15164h == c) {
            return this;
        }
        this.f15164h = c;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f15154B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f15172p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f15164h = c;
        this.f15166j = Character.toLowerCase(c2);
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            this.f15181y = i;
            this.f15170n.m6665p();
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f15161e = charSequence;
        this.f15170n.mo6664q(false);
        SubMenuBuilder rVar = this.f15171o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f15162f = charSequence;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setTooltipText */
    public MenuItem mo12774setTooltipText(CharSequence charSequence) {
        this.f15174r = charSequence;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m6639m(z)) {
            MenuBuilder gVar = this.f15170n;
            gVar.f15133h = true;
            gVar.mo6664q(true);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f15161e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setActionView(int i) {
        Context context = this.f15170n.f15126a;
        m6643i(LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setContentDescription  reason: collision with other method in class */
    public SupportMenuItem mo12773setContentDescription(CharSequence charSequence) {
        this.f15173q = charSequence;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setTooltipText  reason: collision with other method in class */
    public SupportMenuItem mo12774setTooltipText(CharSequence charSequence) {
        this.f15174r = charSequence;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f15166j == c && this.f15167k == i) {
            return this;
        }
        this.f15166j = Character.toLowerCase(c);
        this.f15167k = KeyEvent.normalizeMetaState(i);
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f15164h == c && this.f15165i == i) {
            return this;
        }
        this.f15164h = c;
        this.f15165i = KeyEvent.normalizeMetaState(i);
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f15164h = c;
        this.f15165i = KeyEvent.normalizeMetaState(i);
        this.f15166j = Character.toLowerCase(c2);
        this.f15167k = KeyEvent.normalizeMetaState(i2);
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f15168l = null;
        this.f15169m = i;
        this.f15179w = true;
        this.f15170n.mo6664q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        setTitle(this.f15170n.f15126a.getString(i));
        return this;
    }
}
