package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;
import tencent.p457o.MenuAdapter;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p488p.C4251y;
import tencent.p488p.DropDownListView;
import tencent.p488p.MenuItemHoverListener;

/* loaded from: classes.dex */
public class MenuPopupWindow extends C4251y implements MenuItemHoverListener {

    /* renamed from: D */
    public static Method f325D;

    /* renamed from: C */
    public MenuItemHoverListener f326C;

    /* loaded from: classes.dex */
    public static class MenuDropDownListView extends DropDownListView {

        /* renamed from: n */
        public final int f327n;

        /* renamed from: o */
        public final int f328o;

        /* renamed from: p */
        public MenuItemHoverListener f329p;

        /* renamed from: q */
        public MenuItem f330q;

        public MenuDropDownListView(Context context, boolean z) {
            super(context, z);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f327n = 21;
                this.f328o = 22;
                return;
            }
            this.f327n = 22;
            this.f328o = 21;
        }

        @Override // tencent.p488p.DropDownListView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            MenuAdapter fVar;
            int pointToPosition;
            int i2;
            if (this.f329p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i = headerViewListAdapter.getHeadersCount();
                    fVar = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    i = 0;
                    fVar = (MenuAdapter) adapter;
                }
                MenuItemImpl iVar = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < fVar.getCount()) {
                    iVar = fVar.getItem(i2);
                }
                MenuItem menuItem = this.f330q;
                if (menuItem != iVar) {
                    MenuBuilder gVar = fVar.f15119a;
                    if (menuItem != null) {
                        this.f329p.mo5060c(gVar, menuItem);
                    }
                    this.f330q = iVar;
                    if (iVar != null) {
                        this.f329p.mo5061b(gVar, iVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            MenuAdapter fVar;
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.f327n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.f328o) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    fVar = (MenuAdapter) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    fVar = (MenuAdapter) adapter;
                }
                fVar.f15119a.m6670c(false);
                return true;
            }
        }

        public void setHoverListener(MenuItemHoverListener zVar) {
            this.f329p = zVar;
        }

        @Override // tencent.p488p.DropDownListView, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f325D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, null, i, i2);
    }

    @Override // tencent.p488p.MenuItemHoverListener
    /* renamed from: b */
    public void mo5061b(MenuBuilder gVar, MenuItem menuItem) {
        MenuItemHoverListener zVar = this.f326C;
        if (zVar != null) {
            zVar.mo5061b(gVar, menuItem);
        }
    }

    @Override // tencent.p488p.MenuItemHoverListener
    /* renamed from: c */
    public void mo5060c(MenuBuilder gVar, MenuItem menuItem) {
        MenuItemHoverListener zVar = this.f326C;
        if (zVar != null) {
            zVar.mo5060c(gVar, menuItem);
        }
    }

    @Override // tencent.p488p.C4251y
    /* renamed from: o */
    public DropDownListView mo5064o(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }
}
