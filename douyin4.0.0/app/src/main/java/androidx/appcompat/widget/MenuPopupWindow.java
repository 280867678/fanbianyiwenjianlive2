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
import androidx.annotation.Nullable;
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
    private static final String f1210a = "MenuPopupWindow";

    /* renamed from: b */
    private static Method f1211b;

    /* renamed from: p */
    private MenuItemHoverListener f1212p;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f1211b = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i(f1210a, "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    @NonNull
    /* renamed from: a */
    DropDownListView mo42897a(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    /* renamed from: a */
    public void m42895a(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1193h.setEnterTransition((Transition) obj);
        }
    }

    /* renamed from: b */
    public void m42894b(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1193h.setExitTransition((Transition) obj);
        }
    }

    /* renamed from: a */
    public void m42896a(MenuItemHoverListener tVar) {
        this.f1212p = tVar;
    }

    /* renamed from: e */
    public void m42893e(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1211b;
            if (method != null) {
                try {
                    method.invoke(this.f1193h, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i(f1210a, "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.f1193h.setTouchModal(z);
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    /* renamed from: b */
    public void mo42405b(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        MenuItemHoverListener tVar = this.f1212p;
        if (tVar != null) {
            tVar.mo42405b(fVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.MenuItemHoverListener
    /* renamed from: a */
    public void mo42406a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        MenuItemHoverListener tVar = this.f1212p;
        if (tVar != null) {
            tVar.mo42406a(fVar, menuItem);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class MenuDropDownListView extends DropDownListView {

        /* renamed from: d */
        final int f1213d;

        /* renamed from: e */
        final int f1214e;

        /* renamed from: f */
        private MenuItemHoverListener f1215f;

        /* renamed from: g */
        private MenuItem f1216g;

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo42428a(int i, int i2, int i3, int i4, int i5) {
            return super.mo42428a(i, i2, i3, i4, i5);
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo42425a(int i, boolean z) {
            return super.mo42425a(i, z);
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo42423a(MotionEvent motionEvent, int i) {
            return super.mo42423a(motionEvent, i);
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
                this.f1213d = 22;
                this.f1214e = 21;
                return;
            }
            this.f1213d = 21;
            this.f1214e = 22;
        }

        public void setHoverListener(MenuItemHoverListener tVar) {
            this.f1215f = tVar;
        }

        /* renamed from: a */
        public void m42892a() {
            setSelection(-1);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.f1213d) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.f1214e) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ((MenuAdapter) getAdapter()).m43237b().m43211b(false);
                return true;
            }
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            MenuAdapter eVar;
            int pointToPosition;
            int i2;
            if (this.f1215f != null) {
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
                MenuItem menuItem = this.f1216g;
                if (menuItem != iVar) {
                    MenuBuilder b = eVar.m43237b();
                    if (menuItem != null) {
                        this.f1215f.mo42406a(b, menuItem);
                    }
                    this.f1216g = iVar;
                    if (iVar != null) {
                        this.f1215f.mo42405b(b, iVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }
    }
}
