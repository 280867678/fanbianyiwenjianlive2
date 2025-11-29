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
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class MenuPopupWindow extends ListPopupWindow implements t {
    private static final String i1 = "MenuPopupWindow";
    private static Method j1;
    private t h1;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class MenuDropDownListView extends q {
        final int E0;
        final int F0;
        private t G0;
        private MenuItem H0;

        public MenuDropDownListView(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.E0 = 22;
                this.F0 = 21;
                return;
            }
            this.E0 = 21;
            this.F0 = 22;
        }

        @Override // androidx.appcompat.widget.q
        public /* bridge */ /* synthetic */ int a(int i, boolean z) {
            return super.a(i, z);
        }

        @Override // androidx.appcompat.widget.q, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.q, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.q, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.q, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.q, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            e eVar;
            int pointToPosition;
            int i2;
            if (this.G0 != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    i = 0;
                    eVar = (e) adapter;
                }
                i iVar = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < eVar.getCount()) {
                    iVar = eVar.getItem(i2);
                }
                MenuItem menuItem = this.H0;
                if (menuItem != iVar) {
                    f b2 = eVar.b();
                    if (menuItem != null) {
                        this.G0.b(b2, menuItem);
                    }
                    this.H0 = iVar;
                    if (iVar != null) {
                        this.G0.a(b2, iVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.E0) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.F0) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ((e) getAdapter()).b().a(false);
                return true;
            }
        }

        @Override // androidx.appcompat.widget.q, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(t tVar) {
            this.G0 = tVar;
        }

        @Override // androidx.appcompat.widget.q, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }

        @Override // androidx.appcompat.widget.q
        public /* bridge */ /* synthetic */ int a(int i, int i2, int i3, int i4, int i5) {
            return super.a(i, i2, i3, i4, i5);
        }

        @Override // androidx.appcompat.widget.q
        public /* bridge */ /* synthetic */ boolean a(MotionEvent motionEvent, int i) {
            return super.a(motionEvent, i);
        }

        public void a() {
            setSelection(-1);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                j1 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i(i1, "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    @NonNull
    q a(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    public void b(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.T0.setExitTransition((Transition) obj);
        }
    }

    public void e(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = j1;
            if (method != null) {
                try {
                    method.invoke(this.T0, Boolean.valueOf(z));
                } catch (Exception unused) {
                    Log.i(i1, "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.T0.setTouchModal(z);
        }
    }

    public void a(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.T0.setEnterTransition((Transition) obj);
        }
    }

    @Override // androidx.appcompat.widget.t
    public void b(@NonNull f fVar, @NonNull MenuItem menuItem) {
        t tVar = this.h1;
        if (tVar != null) {
            tVar.b(fVar, menuItem);
        }
    }

    public void a(t tVar) {
        this.h1 = tVar;
    }

    @Override // androidx.appcompat.widget.t
    public void a(@NonNull f fVar, @NonNull MenuItem menuItem) {
        t tVar = this.h1;
        if (tVar != null) {
            tVar.a(fVar, menuItem);
        }
    }
}
