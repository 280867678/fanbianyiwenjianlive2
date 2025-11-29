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
import androidx.appcompat.view.menu.C0125f;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class MenuPopupWindow extends C0277v implements AbstractC0285w {

    /* renamed from: L */
    private static Method f849L;

    /* renamed from: M */
    private AbstractC0285w f850M;

    /* loaded from: classes.dex */
    public static class MenuDropDownListView extends C0269s {

        /* renamed from: o */
        final int f851o;

        /* renamed from: p */
        final int f852p;

        /* renamed from: q */
        private AbstractC0285w f853q;

        /* renamed from: r */
        private MenuItem f854r;

        public MenuDropDownListView(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.f851o = 22;
                this.f852p = 21;
                return;
            }
            this.f851o = 21;
            this.f852p = 22;
        }

        @Override // androidx.appcompat.widget.C0269s
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo25537d(int i, int i2, int i3, int i4, int i5) {
            return super.mo25537d(i, i2, i3, i4, i5);
        }

        @Override // androidx.appcompat.widget.C0269s
        /* renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo25536e(MotionEvent motionEvent, int i) {
            return super.mo25536e(motionEvent, i);
        }

        @Override // androidx.appcompat.widget.C0269s, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.C0269s, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.C0269s, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.C0269s, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.C0269s, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            int pointToPosition;
            int i2;
            if (this.f853q != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i = headerViewListAdapter.getHeadersCount();
                    adapter = headerViewListAdapter.getWrappedAdapter();
                } else {
                    i = 0;
                }
                C0125f c0125f = (C0125f) adapter;
                C0130i c0130i = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < c0125f.getCount()) {
                    c0130i = c0125f.getItem(i2);
                }
                MenuItem menuItem = this.f854r;
                if (menuItem != c0130i) {
                    C0126g m26196b = c0125f.m26196b();
                    if (menuItem != null) {
                        this.f853q.mo25479g(m26196b, menuItem);
                    }
                    this.f854r = c0130i;
                    if (c0130i != null) {
                        this.f853q.mo25480d(m26196b, c0130i);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.f851o) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.f852p) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ((C0125f) getAdapter()).m26196b().m26166e(false);
                return true;
            }
        }

        @Override // androidx.appcompat.widget.C0269s, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(AbstractC0285w abstractC0285w) {
            this.f853q = abstractC0285w;
        }

        @Override // androidx.appcompat.widget.C0269s, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            f849L = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* renamed from: Q */
    public void m25957Q(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1291K.setEnterTransition((Transition) obj);
        }
    }

    /* renamed from: R */
    public void m25956R(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1291K.setExitTransition((Transition) obj);
        }
    }

    /* renamed from: S */
    public void m25955S(AbstractC0285w abstractC0285w) {
        this.f850M = abstractC0285w;
    }

    /* renamed from: T */
    public void m25954T(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            this.f1291K.setTouchModal(z);
            return;
        }
        Method method = f849L;
        if (method == null) {
            return;
        }
        try {
            method.invoke(this.f1291K, Boolean.valueOf(z));
        } catch (Exception unused) {
            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0285w
    /* renamed from: d */
    public void mo25480d(C0126g c0126g, MenuItem menuItem) {
        AbstractC0285w abstractC0285w = this.f850M;
        if (abstractC0285w != null) {
            abstractC0285w.mo25480d(c0126g, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0285w
    /* renamed from: g */
    public void mo25479g(C0126g c0126g, MenuItem menuItem) {
        AbstractC0285w abstractC0285w = this.f850M;
        if (abstractC0285w != null) {
            abstractC0285w.mo25479g(c0126g, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.C0277v
    /* renamed from: r */
    C0269s mo25489r(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }
}
