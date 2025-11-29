package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class MenuPopupWindow extends ListPopupWindow implements MenuItemHoverListener {

    /* renamed from: a */
    private static final String f1217a = "MenuPopupWindow";

    /* renamed from: b */
    private static Method f1218b;

    /* renamed from: p */
    private MenuItemHoverListener f1219p;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f1218b = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i(f1217a, "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    /* renamed from: a */
    DropDownListView mo37974a(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    /* renamed from: a */
    public void m37972a(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1200h.setEnterTransition((Transition) obj);
        }
    }

    /* renamed from: b */
    public void m37971b(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1200h.setExitTransition((Transition) obj);
        }
    }

    /* renamed from: a */
    public void m37973a(MenuItemHoverListener tVar) {
        this.f1219p = tVar;
    }

    /* renamed from: e */
    public void m37970e(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1218b;
            if (method != null) {
                try {
                    method.invoke(this.f1200h, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i(f1217a, "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.f1200h.setTouchModal(z);
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    /* renamed from: b */
    public void mo37485b(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        MenuItemHoverListener tVar = this.f1219p;
        if (tVar != null) {
            tVar.mo37485b(fVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    /* renamed from: a */
    public void mo37486a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        MenuItemHoverListener tVar = this.f1219p;
        if (tVar != null) {
            tVar.mo37486a(fVar, menuItem);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class MenuDropDownListView extends DropDownListView {

        /* renamed from: d */
        final int f1220d;

        /* renamed from: e */
        final int f1221e;

        /* renamed from: f */
        private MenuItemHoverListener f1222f;

        /* renamed from: g */
        private MenuItem f1223g;

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo37508a(int i, int i2, int i3, int i4, int i5) {
            return super.mo37508a(i, i2, i3, i4, i5);
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo37505a(int i, boolean z) {
            return super.mo37505a(i, z);
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo37503a(MotionEvent motionEvent, int i) {
            return super.mo37503a(motionEvent, i);
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }

        public MenuDropDownListView(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.f1220d = 22;
                this.f1221e = 21;
                return;
            }
            this.f1220d = 21;
            this.f1221e = 22;
        }

        public void setHoverListener(MenuItemHoverListener tVar) {
            this.f1222f = tVar;
        }

        /* renamed from: a */
        public void m37969a() {
            setSelection(-1);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.f1220d) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.f1221e) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ((MenuAdapter) getAdapter()).m38313b().m38287b(false);
                return true;
            }
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            MenuAdapter eVar;
            int pointToPosition;
            int i2;
            if (this.f1222f != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i = headerViewListAdapter.getHeadersCount();
                    eVar = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    i = 0;
                    eVar = (MenuAdapter) adapter;
                }
                MenuItemImpl iVar = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < eVar.getCount()) {
                    iVar = eVar.getItem(i2);
                }
                MenuItem menuItem = this.f1223g;
                if (menuItem != iVar) {
                    MenuBuilder b = eVar.m38313b();
                    if (menuItem != null) {
                        this.f1222f.mo37486a(b, menuItem);
                    }
                    this.f1223g = iVar;
                    if (iVar != null) {
                        this.f1222f.mo37485b(b, iVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }
    }
}
