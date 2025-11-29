package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p036v7.view.menu.ListMenuItemView;
import android.support.p036v7.view.menu.MenuAdapter;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuItemImpl;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* renamed from: android.support.v7.widget.ax */
/* loaded from: classes.dex */
public class MenuPopupWindow extends ListPopupWindow implements MenuItemHoverListener {

    /* renamed from: a */
    private static Method f4010a;

    /* renamed from: b */
    private MenuItemHoverListener f4011b;

    static {
        try {
            f4010a = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.support.p036v7.widget.ListPopupWindow
    /* renamed from: a */
    DropDownListView mo22169a(Context context, boolean z) {
        C0754a aVar = new C0754a(context, z);
        aVar.setHoverListener(this);
        return aVar;
    }

    /* renamed from: a */
    public void m22166a(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f3983g.setEnterTransition((Transition) obj);
        }
    }

    /* renamed from: b */
    public void m22164b(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f3983g.setExitTransition((Transition) obj);
        }
    }

    /* renamed from: a */
    public void m22167a(MenuItemHoverListener awVar) {
        this.f4011b = awVar;
    }

    /* renamed from: c */
    public void m22163c(boolean z) {
        Method method = f4010a;
        if (method != null) {
            try {
                method.invoke(this.f3983g, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // android.support.p036v7.widget.MenuItemHoverListener
    /* renamed from: b */
    public void mo22165b(MenuBuilder hVar, MenuItem menuItem) {
        MenuItemHoverListener awVar = this.f4011b;
        if (awVar != null) {
            awVar.mo22165b(hVar, menuItem);
        }
    }

    @Override // android.support.p036v7.widget.MenuItemHoverListener
    /* renamed from: a */
    public void mo22168a(MenuBuilder hVar, MenuItem menuItem) {
        MenuItemHoverListener awVar = this.f4011b;
        if (awVar != null) {
            awVar.mo22168a(hVar, menuItem);
        }
    }

    /* compiled from: MenuPopupWindow.java */
    /* renamed from: android.support.v7.widget.ax$a */
    /* loaded from: classes.dex */
    public static class C0754a extends DropDownListView {

        /* renamed from: b */
        final int f4012b;

        /* renamed from: c */
        final int f4013c;

        /* renamed from: d */
        private MenuItemHoverListener f4014d;

        /* renamed from: e */
        private MenuItem f4015e;

        @Override // android.support.p036v7.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo22162a(int i, int i2, int i3, int i4, int i5) {
            return super.mo22162a(i, i2, i3, i4, i5);
        }

        @Override // android.support.p036v7.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo22161a(MotionEvent motionEvent, int i) {
            return super.mo22161a(motionEvent, i);
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }

        public C0754a(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.f4012b = 22;
                this.f4013c = 21;
                return;
            }
            this.f4012b = 21;
            this.f4013c = 22;
        }

        public void setHoverListener(MenuItemHoverListener awVar) {
            this.f4014d = awVar;
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.f4012b) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.f4013c) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ((MenuAdapter) getAdapter()).m23022a().m22998a(false);
                return true;
            }
        }

        @Override // android.support.p036v7.widget.DropDownListView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            MenuAdapter gVar;
            int pointToPosition;
            int i2;
            if (this.f4014d != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i = headerViewListAdapter.getHeadersCount();
                    gVar = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    i = 0;
                    gVar = (MenuAdapter) adapter;
                }
                MenuItemImpl jVar = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < gVar.getCount()) {
                    jVar = gVar.getItem(i2);
                }
                MenuItem menuItem = this.f4015e;
                if (menuItem != jVar) {
                    MenuBuilder a = gVar.m23022a();
                    if (menuItem != null) {
                        this.f4014d.mo22168a(a, menuItem);
                    }
                    this.f4015e = jVar;
                    if (jVar != null) {
                        this.f4014d.mo22165b(a, jVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }
    }
}
