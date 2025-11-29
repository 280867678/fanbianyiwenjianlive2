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
import androidx.appcompat.C0072R;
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
public final class CascadingMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: b */
    public static final int f610b = C0072R.C0078layout.abc_cascading_menu_item_layout;

    /* renamed from: A */
    public PopupWindow.OnDismissListener f611A;

    /* renamed from: B */
    public boolean f612B;

    /* renamed from: c */
    public final Context f613c;

    /* renamed from: d */
    public final int f614d;

    /* renamed from: e */
    public final int f615e;

    /* renamed from: f */
    public final int f616f;

    /* renamed from: g */
    public final boolean f617g;

    /* renamed from: p */
    public View f626p;

    /* renamed from: q */
    public View f627q;

    /* renamed from: s */
    public boolean f629s;

    /* renamed from: t */
    public boolean f630t;

    /* renamed from: u */
    public int f631u;

    /* renamed from: v */
    public int f632v;

    /* renamed from: x */
    public boolean f634x;

    /* renamed from: y */
    public MenuPresenter.Callback f635y;

    /* renamed from: z */
    public ViewTreeObserver f636z;

    /* renamed from: i */
    public final List<MenuBuilder> f619i = new ArrayList();

    /* renamed from: j */
    public final List<CascadingMenuInfo> f620j = new ArrayList();

    /* renamed from: k */
    public final ViewTreeObserver.OnGlobalLayoutListener f621k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.isShowing() && CascadingMenuPopup.this.f620j.size() > 0 && !CascadingMenuPopup.this.f620j.get(0).f640a.m41843o()) {
                View view = CascadingMenuPopup.this.f627q;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.dismiss();
                    return;
                }
                for (CascadingMenuInfo cascadingMenuInfo : CascadingMenuPopup.this.f620j) {
                    cascadingMenuInfo.f640a.show();
                }
            }
        }
    };

    /* renamed from: l */
    public final View.OnAttachStateChangeListener f622l = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.f636z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.f636z = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.f636z.removeGlobalOnLayoutListener(cascadingMenuPopup.f621k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: m */
    public final MenuItemHoverListener f623m = new MenuItemHoverListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3
        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* renamed from: a */
        public void mo41840a(@NonNull final MenuBuilder menuBuilder, @NonNull final MenuItem menuItem) {
            final CascadingMenuInfo cascadingMenuInfo = null;
            CascadingMenuPopup.this.f618h.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f620j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (menuBuilder == CascadingMenuPopup.this.f620j.get(i).f641b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < CascadingMenuPopup.this.f620j.size()) {
                    cascadingMenuInfo = CascadingMenuPopup.this.f620j.get(i2);
                }
                CascadingMenuPopup.this.f618h.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CascadingMenuInfo cascadingMenuInfo2 = cascadingMenuInfo;
                        if (cascadingMenuInfo2 != null) {
                            CascadingMenuPopup.this.f612B = true;
                            cascadingMenuInfo2.f641b.m42290a(false);
                            CascadingMenuPopup.this.f612B = false;
                        }
                        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                            menuBuilder.m42299a(menuItem, 4);
                        }
                    }
                }, menuBuilder, SystemClock.uptimeMillis() + 200);
            }
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* renamed from: b */
        public void mo41837b(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
            CascadingMenuPopup.this.f618h.removeCallbacksAndMessages(menuBuilder);
        }
    };

    /* renamed from: n */
    public int f624n = 0;

    /* renamed from: o */
    public int f625o = 0;

    /* renamed from: w */
    public boolean f633w = false;

    /* renamed from: r */
    public int f628r = m42325g();

    /* renamed from: h */
    public final Handler f618h = new Handler();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CascadingMenuInfo {

        /* renamed from: a */
        public final MenuPopupWindow f640a;

        /* renamed from: b */
        public final MenuBuilder f641b;

        /* renamed from: c */
        public final int f642c;

        public CascadingMenuInfo(@NonNull MenuPopupWindow menuPopupWindow, @NonNull MenuBuilder menuBuilder, int i) {
            this.f640a = menuPopupWindow;
            this.f641b = menuBuilder;
            this.f642c = i;
        }

        /* renamed from: a */
        public ListView m42324a() {
            return this.f640a.mo41859e();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HorizPosition {
    }

    public CascadingMenuPopup(@NonNull Context context, @NonNull View view, @AttrRes int i, @StyleRes int i2, boolean z) {
        this.f613c = context;
        this.f626p = view;
        this.f615e = i;
        this.f616f = i2;
        this.f617g = z;
        Resources resources = context.getResources();
        this.f614d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0072R.dimen.abc_config_prefDialogWidth));
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public Parcelable mo20439a() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20436a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42211a(MenuBuilder menuBuilder) {
        menuBuilder.m42295a(this, this.f613c);
        if (isShowing()) {
            m42327d(menuBuilder);
        } else {
            this.f619i.add(menuBuilder);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo42208b(boolean z) {
        this.f633w = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        return false;
    }

    /* renamed from: c */
    public final int m42329c(@NonNull MenuBuilder menuBuilder) {
        int size = this.f620j.size();
        for (int i = 0; i < size; i++) {
            if (menuBuilder == this.f620j.get(i).f641b) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public boolean mo42229c() {
        return false;
    }

    /* renamed from: d */
    public final int m42328d(int i) {
        List<CascadingMenuInfo> list = this.f620j;
        ListView a = list.get(list.size() - 1).m42324a();
        int[] iArr = new int[2];
        a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f627q.getWindowVisibleDisplayFrame(rect);
        return this.f628r == 1 ? (iArr[0] + a.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        int size = this.f620j.size();
        if (size > 0) {
            CascadingMenuInfo[] cascadingMenuInfoArr = (CascadingMenuInfo[]) this.f620j.toArray(new CascadingMenuInfo[size]);
            for (int i = size - 1; i >= 0; i--) {
                CascadingMenuInfo cascadingMenuInfo = cascadingMenuInfoArr[i];
                if (cascadingMenuInfo.f640a.isShowing()) {
                    cascadingMenuInfo.f640a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public ListView mo41859e() {
        if (this.f620j.isEmpty()) {
            return null;
        }
        List<CascadingMenuInfo> list = this.f620j;
        return list.get(list.size() - 1).m42324a();
    }

    /* renamed from: f */
    public final MenuPopupWindow m42326f() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f613c, null, this.f615e, this.f616f);
        menuPopupWindow.m41839a(this.f623m);
        menuPopupWindow.m41869a((AdapterView.OnItemClickListener) this);
        menuPopupWindow.m41867a((PopupWindow.OnDismissListener) this);
        menuPopupWindow.m41871a(this.f626p);
        menuPopupWindow.m41856f(this.f625o);
        menuPopupWindow.m41866a(true);
        menuPopupWindow.m41854g(2);
        return menuPopupWindow;
    }

    /* renamed from: g */
    public final int m42325g() {
        return ViewCompat.m39591r(this.f626p) == 1 ? 0 : 1;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean isShowing() {
        return this.f620j.size() > 0 && this.f620j.get(0).f640a.isShowing();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        CascadingMenuInfo cascadingMenuInfo;
        int size = this.f620j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cascadingMenuInfo = null;
                break;
            }
            cascadingMenuInfo = this.f620j.get(i);
            if (!cascadingMenuInfo.f640a.isShowing()) {
                break;
            }
            i++;
        }
        if (cascadingMenuInfo != null) {
            cascadingMenuInfo.f641b.m42290a(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        if (!isShowing()) {
            for (MenuBuilder menuBuilder : this.f619i) {
                m42327d(menuBuilder);
            }
            this.f619i.clear();
            this.f627q = this.f626p;
            if (this.f627q != null) {
                boolean z = this.f636z == null;
                this.f636z = this.f627q.getViewTreeObserver();
                if (z) {
                    this.f636z.addOnGlobalLayoutListener(this.f621k);
                }
                this.f627q.addOnAttachStateChangeListener(this.f622l);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo42209b(int i) {
        this.f629s = true;
        this.f631u = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo42207c(int i) {
        this.f630t = true;
        this.f632v = i;
    }

    /* renamed from: a */
    public final MenuItem m42330a(@NonNull MenuBuilder menuBuilder, @NonNull MenuBuilder menuBuilder2) {
        int size = menuBuilder.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menuBuilder.getItem(i);
            if (item.hasSubMenu() && menuBuilder2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo42206c(boolean z) {
        this.f634x = z;
    }

    @Nullable
    /* renamed from: a */
    public final View m42331a(@NonNull CascadingMenuInfo cascadingMenuInfo, @NonNull MenuBuilder menuBuilder) {
        int i;
        MenuAdapter menuAdapter;
        int firstVisiblePosition;
        MenuItem a = m42330a(cascadingMenuInfo.f641b, menuBuilder);
        if (a == null) {
            return null;
        }
        ListView a2 = cascadingMenuInfo.m42324a();
        ListAdapter adapter = a2.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            menuAdapter = (MenuAdapter) adapter;
            i = 0;
        }
        int count = menuAdapter.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (a == menuAdapter.getItem(i2)) {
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

    /* renamed from: d */
    public final void m42327d(@NonNull MenuBuilder menuBuilder) {
        View view;
        CascadingMenuInfo cascadingMenuInfo;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.f613c);
        MenuAdapter menuAdapter = new MenuAdapter(menuBuilder, from, this.f617g, f610b);
        if (!isShowing() && this.f633w) {
            menuAdapter.m42311a(true);
        } else if (isShowing()) {
            menuAdapter.m42311a(MenuPopup.m42230b(menuBuilder));
        }
        int a = MenuPopup.m42231a(menuAdapter, null, this.f613c, this.f614d);
        MenuPopupWindow f = m42326f();
        f.mo41868a((ListAdapter) menuAdapter);
        f.m41858e(a);
        f.m41856f(this.f625o);
        if (this.f620j.size() > 0) {
            List<CascadingMenuInfo> list = this.f620j;
            cascadingMenuInfo = list.get(list.size() - 1);
            view = m42331a(cascadingMenuInfo, menuBuilder);
        } else {
            cascadingMenuInfo = null;
            view = null;
        }
        if (view != null) {
            f.m41835d(false);
            f.m41838a((Object) null);
            int d = m42328d(a);
            boolean z = d == 1;
            this.f628r = d;
            if (Build.VERSION.SDK_INT >= 26) {
                f.m41871a(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f626p.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f625o & 7) == 5) {
                    iArr[0] = iArr[0] + this.f626p.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f625o & 5) == 5) {
                if (!z) {
                    a = view.getWidth();
                    i3 = i - a;
                }
                i3 = i + a;
            } else {
                if (z) {
                    a = view.getWidth();
                    i3 = i + a;
                }
                i3 = i - a;
            }
            f.m41874a(i3);
            f.m41864b(true);
            f.m41865b(i2);
        } else {
            if (this.f629s) {
                f.m41874a(this.f631u);
            }
            if (this.f630t) {
                f.m41865b(this.f632v);
            }
            f.m41873a(m42228d());
        }
        this.f620j.add(new CascadingMenuInfo(f, menuBuilder, this.f628r));
        f.show();
        ListView e = f.mo41859e();
        e.setOnKeyListener(this);
        if (cascadingMenuInfo == null && this.f634x && menuBuilder.m42268h() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(C0072R.C0078layout.abc_popup_menu_header_item_layout, (ViewGroup) e, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(menuBuilder.m42268h());
            e.addHeaderView(frameLayout, null, false);
            f.show();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        for (CascadingMenuInfo cascadingMenuInfo : this.f620j) {
            MenuPopup.m42232a(cascadingMenuInfo.m42324a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo42210a(MenuPresenter.Callback callback) {
        this.f635y = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
        for (CascadingMenuInfo cascadingMenuInfo : this.f620j) {
            if (subMenuBuilder == cascadingMenuInfo.f641b) {
                cascadingMenuInfo.m42324a().requestFocus();
                return true;
            }
        }
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        mo42211a((MenuBuilder) subMenuBuilder);
        MenuPresenter.Callback callback = this.f635y;
        if (callback != null) {
            callback.mo42120a(subMenuBuilder);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        int c = m42329c(menuBuilder);
        if (c >= 0) {
            int i = c + 1;
            if (i < this.f620j.size()) {
                this.f620j.get(i).f641b.m42290a(false);
            }
            CascadingMenuInfo remove = this.f620j.remove(c);
            remove.f641b.m42286b(this);
            if (this.f612B) {
                remove.f640a.m41836b((Object) null);
                remove.f640a.m41860d(0);
            }
            remove.f640a.dismiss();
            int size = this.f620j.size();
            if (size > 0) {
                this.f628r = this.f620j.get(size - 1).f642c;
            } else {
                this.f628r = m42325g();
            }
            if (size == 0) {
                dismiss();
                MenuPresenter.Callback callback = this.f635y;
                if (callback != null) {
                    callback.mo42119a(menuBuilder, true);
                }
                ViewTreeObserver viewTreeObserver = this.f636z;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f636z.removeGlobalOnLayoutListener(this.f621k);
                    }
                    this.f636z = null;
                }
                this.f627q.removeOnAttachStateChangeListener(this.f622l);
                this.f611A.onDismiss();
            } else if (z) {
                this.f620j.get(0).f641b.m42290a(false);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42214a(int i) {
        if (this.f624n != i) {
            this.f624n = i;
            this.f625o = GravityCompat.m39734a(i, ViewCompat.m39591r(this.f626p));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42213a(@NonNull View view) {
        if (this.f626p != view) {
            this.f626p = view;
            this.f625o = GravityCompat.m39734a(this.f624n, ViewCompat.m39591r(this.f626p));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42212a(PopupWindow.OnDismissListener onDismissListener) {
        this.f611A = onDismissListener;
    }
}
