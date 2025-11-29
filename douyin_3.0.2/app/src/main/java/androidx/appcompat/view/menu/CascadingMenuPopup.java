package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class CascadingMenuPopup extends MenuPopup implements View.OnKeyListener, PopupWindow.OnDismissListener, MenuPresenter {

    /* renamed from: a */
    static final int f652a = 0;

    /* renamed from: b */
    static final int f653b = 1;

    /* renamed from: c */
    static final int f654c = 200;

    /* renamed from: j */
    private static final int f655j = C0060R.C0063layout.abc_cascading_menu_item_layout;

    /* renamed from: B */
    private boolean f657B;

    /* renamed from: C */
    private MenuPresenter.AbstractC0159a f658C;

    /* renamed from: D */
    private PopupWindow.OnDismissListener f659D;

    /* renamed from: g */
    View f663g;

    /* renamed from: h */
    ViewTreeObserver f664h;

    /* renamed from: i */
    boolean f665i;

    /* renamed from: k */
    private final Context f666k;

    /* renamed from: l */
    private final int f667l;

    /* renamed from: m */
    private final int f668m;

    /* renamed from: n */
    private final int f669n;

    /* renamed from: o */
    private final boolean f670o;

    /* renamed from: u */
    private View f676u;

    /* renamed from: w */
    private boolean f678w;

    /* renamed from: x */
    private boolean f679x;

    /* renamed from: y */
    private int f680y;

    /* renamed from: z */
    private int f681z;

    /* renamed from: p */
    private final List<MenuBuilder> f671p = new ArrayList();

    /* renamed from: e */
    final List<C0148a> f661e = new ArrayList();

    /* renamed from: f */
    final ViewTreeObserver.OnGlobalLayoutListener f662f = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.mo38008e() && CascadingMenuPopup.this.f661e.size() > 0 && !CascadingMenuPopup.this.f661e.get(0).f689a.m37998j()) {
                View view = CascadingMenuPopup.this.f663g;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.mo38012d();
                    return;
                }
                for (C0148a aVar : CascadingMenuPopup.this.f661e) {
                    aVar.f689a.mo38025a_();
                }
            }
        }
    };

    /* renamed from: q */
    private final View.OnAttachStateChangeListener f672q = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (CascadingMenuPopup.this.f664h != null) {
                if (!CascadingMenuPopup.this.f664h.isAlive()) {
                    CascadingMenuPopup.this.f664h = view.getViewTreeObserver();
                }
                CascadingMenuPopup.this.f664h.removeGlobalOnLayoutListener(CascadingMenuPopup.this.f662f);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: r */
    private final MenuItemHoverListener f673r = new MenuItemHoverListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3
        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* renamed from: a */
        public void mo37486a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
            CascadingMenuPopup.this.f660d.removeCallbacksAndMessages(fVar);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* renamed from: b */
        public void mo37485b(@NonNull final MenuBuilder fVar, @NonNull final MenuItem menuItem) {
            final C0148a aVar = null;
            CascadingMenuPopup.this.f660d.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f661e.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (fVar == CascadingMenuPopup.this.f661e.get(i).f690b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < CascadingMenuPopup.this.f661e.size()) {
                    aVar = CascadingMenuPopup.this.f661e.get(i2);
                }
                CascadingMenuPopup.this.f660d.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (aVar != null) {
                            CascadingMenuPopup.this.f665i = true;
                            aVar.f690b.m38287b(false);
                            CascadingMenuPopup.this.f665i = false;
                        }
                        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                            fVar.m38301a(menuItem, 4);
                        }
                    }
                }, fVar, SystemClock.uptimeMillis() + 200);
            }
        }
    };

    /* renamed from: s */
    private int f674s = 0;

    /* renamed from: t */
    private int f675t = 0;

    /* renamed from: A */
    private boolean f656A = false;

    /* renamed from: v */
    private int f677v = m38346k();

    /* renamed from: d */
    final Handler f660d = new Handler();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HorizPosition {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14689a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo14667f() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: h */
    protected boolean mo38222h() {
        return false;
    }

    public CascadingMenuPopup(@NonNull Context context, @NonNull View view, @AttrRes int i, @StyleRes int i2, boolean z) {
        this.f666k = context;
        this.f676u = view;
        this.f668m = i;
        this.f669n = i2;
        this.f670o = z;
        Resources resources = context.getResources();
        this.f667l = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0060R.dimen.abc_config_prefDialogWidth));
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo38199b(boolean z) {
        this.f656A = z;
    }

    /* renamed from: j */
    private MenuPopupWindow m38347j() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f666k, null, this.f668m, this.f669n);
        menuPopupWindow.m37973a(this.f673r);
        menuPopupWindow.m38030a((AdapterView.OnItemClickListener) this);
        menuPopupWindow.m38027a((PopupWindow.OnDismissListener) this);
        menuPopupWindow.m38020b(this.f676u);
        menuPopupWindow.m38003g(this.f675t);
        menuPopupWindow.m38026a(true);
        menuPopupWindow.m37993l(2);
        return menuPopupWindow;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: a_ */
    public void mo38025a_() {
        if (!mo38008e()) {
            for (MenuBuilder fVar : this.f671p) {
                m38350c(fVar);
            }
            this.f671p.clear();
            this.f663g = this.f676u;
            if (this.f663g != null) {
                boolean z = this.f664h == null;
                this.f664h = this.f663g.getViewTreeObserver();
                if (z) {
                    this.f664h.addOnGlobalLayoutListener(this.f662f);
                }
                this.f663g.addOnAttachStateChangeListener(this.f672q);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: d */
    public void mo38012d() {
        int size = this.f661e.size();
        if (size > 0) {
            C0148a[] aVarArr = (C0148a[]) this.f661e.toArray(new C0148a[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0148a aVar = aVarArr[i];
                if (aVar.f689a.mo38008e()) {
                    aVar.f689a.mo38012d();
                }
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        mo38012d();
        return true;
    }

    /* renamed from: k */
    private int m38346k() {
        return ViewCompat.m35191p(this.f676u) == 1 ? 0 : 1;
    }

    /* renamed from: d */
    private int m38349d(int i) {
        List<C0148a> list = this.f661e;
        ListView a = list.get(list.size() - 1).m38345a();
        int[] iArr = new int[2];
        a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f663g.getWindowVisibleDisplayFrame(rect);
        return this.f677v == 1 ? (iArr[0] + a.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38201a(MenuBuilder fVar) {
        fVar.m38296a(this, this.f666k);
        if (mo38008e()) {
            m38350c(fVar);
        } else {
            this.f671p.add(fVar);
        }
    }

    /* renamed from: c */
    private void m38350c(@NonNull MenuBuilder fVar) {
        View view;
        C0148a aVar;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.f666k);
        MenuAdapter eVar = new MenuAdapter(fVar, from, this.f670o, f655j);
        if (!mo38008e() && this.f656A) {
            eVar.m38314a(true);
        } else if (mo38008e()) {
            eVar.m38314a(MenuPopup.m38223b(fVar));
        }
        int a = m38224a(eVar, null, this.f666k, this.f667l);
        MenuPopupWindow j = m38347j();
        j.mo38028a((ListAdapter) eVar);
        j.m37999i(a);
        j.m38003g(this.f675t);
        if (this.f661e.size() > 0) {
            List<C0148a> list = this.f661e;
            aVar = list.get(list.size() - 1);
            view = m38352a(aVar, fVar);
        } else {
            aVar = null;
            view = null;
        }
        if (view != null) {
            j.m37970e(false);
            j.m37972a((Object) null);
            int d = m38349d(a);
            boolean z = d == 1;
            this.f677v = d;
            if (Build.VERSION.SDK_INT >= 26) {
                j.m38020b(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f676u.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f675t & 7) == 5) {
                    iArr[0] = iArr[0] + this.f676u.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f675t & 5) == 5) {
                i3 = z ? i + a : i - view.getWidth();
            } else {
                i3 = z ? i + view.getWidth() : i - a;
            }
            j.m38023b(i3);
            j.m38009d(true);
            j.m38035a(i2);
        } else {
            if (this.f678w) {
                j.m38023b(this.f680y);
            }
            if (this.f679x) {
                j.m38035a(this.f681z);
            }
            j.m38033a(m38221i());
        }
        this.f661e.add(new C0148a(j, fVar, this.f677v));
        j.mo38025a_();
        ListView b_ = j.mo38018b_();
        b_.setOnKeyListener(this);
        if (aVar == null && this.f657B && fVar.m38263o() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(C0060R.C0063layout.abc_popup_menu_header_item_layout, (ViewGroup) b_, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(fVar.m38263o());
            b_.addHeaderView(frameLayout, null, false);
            j.mo38025a_();
        }
    }

    /* renamed from: a */
    private MenuItem m38351a(@NonNull MenuBuilder fVar, @NonNull MenuBuilder fVar2) {
        int size = fVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = fVar.getItem(i);
            if (item.hasSubMenu() && fVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    private View m38352a(@NonNull C0148a aVar, @NonNull MenuBuilder fVar) {
        int i;
        MenuAdapter eVar;
        int firstVisiblePosition;
        MenuItem a = m38351a(aVar.f690b, fVar);
        if (a == null) {
            return null;
        }
        ListView a2 = aVar.m38345a();
        ListAdapter adapter = a2.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            eVar = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            eVar = (MenuAdapter) adapter;
            i = 0;
        }
        int count = eVar.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (a == eVar.getItem(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1 && (firstVisiblePosition = (i2 + i) - a2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a2.getChildCount()) {
            return a2.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public boolean mo38008e() {
        return this.f661e.size() > 0 && this.f661e.get(0).f689a.mo38008e();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0148a aVar;
        int size = this.f661e.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f661e.get(i);
            if (!aVar.f689a.mo38008e()) {
                break;
            }
            i++;
        }
        if (aVar != null) {
            aVar.f690b.m38287b(false);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        for (C0148a aVar : this.f661e) {
            m38225a(aVar.m38345a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
        this.f658C = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        for (C0148a aVar : this.f661e) {
            if (rVar == aVar.f690b) {
                aVar.m38345a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        mo38201a((MenuBuilder) rVar);
        MenuPresenter.AbstractC0159a aVar2 = this.f658C;
        if (aVar2 != null) {
            aVar2.mo38109a(rVar);
        }
        return true;
    }

    /* renamed from: d */
    private int m38348d(@NonNull MenuBuilder fVar) {
        int size = this.f661e.size();
        for (int i = 0; i < size; i++) {
            if (fVar == this.f661e.get(i).f690b) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14685a(MenuBuilder fVar, boolean z) {
        int d = m38348d(fVar);
        if (d >= 0) {
            int i = d + 1;
            if (i < this.f661e.size()) {
                this.f661e.get(i).f690b.m38287b(false);
            }
            C0148a remove = this.f661e.remove(d);
            remove.f690b.m38288b(this);
            if (this.f665i) {
                remove.f689a.m37971b((Object) null);
                remove.f689a.m38004f(0);
            }
            remove.f689a.mo38012d();
            int size = this.f661e.size();
            if (size > 0) {
                this.f677v = this.f661e.get(size - 1).f691c;
            } else {
                this.f677v = m38346k();
            }
            if (size == 0) {
                mo38012d();
                MenuPresenter.AbstractC0159a aVar = this.f658C;
                if (aVar != null) {
                    aVar.mo38108a(fVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f664h;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f664h.removeGlobalOnLayoutListener(this.f662f);
                    }
                    this.f664h = null;
                }
                this.f663g.removeOnAttachStateChangeListener(this.f672q);
                this.f659D.onDismiss();
            } else if (z) {
                this.f661e.get(0).f690b.m38287b(false);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38204a(int i) {
        if (this.f674s != i) {
            this.f674s = i;
            this.f675t = GravityCompat.m34702a(i, ViewCompat.m35191p(this.f676u));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38203a(@NonNull View view) {
        if (this.f676u != view) {
            this.f676u = view;
            this.f675t = GravityCompat.m34702a(this.f674s, ViewCompat.m35191p(this.f676u));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38202a(PopupWindow.OnDismissListener onDismissListener) {
        this.f659D = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: b_ */
    public ListView mo38018b_() {
        if (this.f661e.isEmpty()) {
            return null;
        }
        List<C0148a> list = this.f661e;
        return list.get(list.size() - 1).m38345a();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo38200b(int i) {
        this.f678w = true;
        this.f680y = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo38198c(int i) {
        this.f679x = true;
        this.f681z = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo38197c(boolean z) {
        this.f657B = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$a */
    /* loaded from: classes.dex */
    public static class C0148a {

        /* renamed from: a */
        public final MenuPopupWindow f689a;

        /* renamed from: b */
        public final MenuBuilder f690b;

        /* renamed from: c */
        public final int f691c;

        public C0148a(@NonNull MenuPopupWindow menuPopupWindow, @NonNull MenuBuilder fVar, int i) {
            this.f689a = menuPopupWindow;
            this.f690b = fVar;
            this.f691c = i;
        }

        /* renamed from: a */
        public ListView m38345a() {
            return this.f689a.mo38018b_();
        }
    }
}
