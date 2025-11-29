package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.widget.MenuPopupWindow;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̖̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class View$OnKeyListenerC22795 extends AbstractC22746 implements View.OnKeyListener, PopupWindow.OnDismissListener, AbstractC22750 {

    /* renamed from: ̗̖̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    static final int f68955 = 1;

    /* renamed from: ̗̙̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    static final int f68956 = 0;

    /* renamed from: ̗̙̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    static final int f68957 = 200;
    private final Context mContext;

    /* renamed from: ̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private View f68958;

    /* renamed from: ̖̗̙̗̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68959;

    /* renamed from: ̗̖̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private final int f68962;

    /* renamed from: ̗̖̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    boolean f68963;

    /* renamed from: ̗̖̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private PopupWindow.OnDismissListener f68964;

    /* renamed from: ̗̖̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68965;

    /* renamed from: ̗̖̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private boolean f68970;

    /* renamed from: ̗̙̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    private int f68971;

    /* renamed from: ̗̙̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private final int f68972;

    /* renamed from: ̗̙̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private ViewTreeObserver f68973;

    /* renamed from: ̗̙̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    private boolean f68975;

    /* renamed from: ̗̙̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private final boolean f68976;

    /* renamed from: ̗̙̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    View f68977;

    /* renamed from: ̗̙̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private final int f68979;

    /* renamed from: ̗̙̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC22756 f68980;

    /* renamed from: ̗̙̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    private final List<C22807> f68982 = new ArrayList();

    /* renamed from: ̗̖̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    final List<C22805> f68967 = new ArrayList();

    /* renamed from: ̗̖̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    private final ViewTreeObserver.OnGlobalLayoutListener f68961 = new ViewTreeObserver$OnGlobalLayoutListenerC22794(this);

    /* renamed from: ̗̙̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private final View.OnAttachStateChangeListener f68978 = new View$OnAttachStateChangeListenerC22801(this);

    /* renamed from: ̗̖̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    private final AbstractC22648 f68968 = new C22800(this);

    /* renamed from: ̗̖̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private int f68960 = 0;

    /* renamed from: ̗̖̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private int f68966 = 0;

    /* renamed from: ̗̙̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68981 = false;

    /* renamed from: ̗̙̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private int f68974 = m73194();

    /* renamed from: ̗̖̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    final Handler f68969 = new Handler();

    @Override // cd.AbstractC22750
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // cd.AbstractC22750
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // cd.AbstractC22746
    /* renamed from: ̖̗̗̗̗ */
    protected boolean mo73149() {
        return false;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̙̗̖̖̖ */
    public boolean mo72932() {
        return false;
    }

    public View$OnKeyListenerC22795(@AbstractC22905 Context context, @AbstractC22905 View view, @AbstractC22377 int i, @AbstractC22958 int i2, boolean z) {
        this.mContext = context;
        this.f68958 = view;
        this.f68962 = i;
        this.f68972 = i2;
        this.f68976 = z;
        Resources resources = context.getResources();
        this.f68979 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C22901.abc_config_prefDialogWidth));
    }

    @Override // cd.AbstractC22746
    public void setForceShowIcon(boolean z) {
        this.f68981 = z;
    }

    /* renamed from: ̙̗̙̙̖  reason: not valid java name and contains not printable characters */
    private MenuPopupWindow m73195() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.mContext, null, this.f68962, this.f68972);
        menuPopupWindow.setHoverListener(this.f68968);
        menuPopupWindow.setOnItemClickListener(this);
        menuPopupWindow.setOnDismissListener(this);
        menuPopupWindow.setAnchorView(this.f68958);
        menuPopupWindow.setDropDownGravity(this.f68966);
        menuPopupWindow.setModal(true);
        menuPopupWindow.setInputMethodMode(2);
        return menuPopupWindow;
    }

    @Override // cd.AbstractC22759
    public void show() {
        if (!isShowing()) {
            for (C22807 r1 : this.f68982) {
                m69084(r1);
            }
            this.f68982.clear();
            this.f68977 = this.f68958;
            if (this.f68977 != null) {
                boolean z = this.f68973 == null;
                this.f68973 = this.f68977.getViewTreeObserver();
                if (z) {
                    this.f68973.addOnGlobalLayoutListener(this.f68961);
                }
                this.f68977.addOnAttachStateChangeListener(this.f68978);
            }
        }
    }

    @Override // cd.AbstractC22759
    public void dismiss() {
        int size = this.f68967.size();
        if (size > 0) {
            C22805[] r1 = (C22805[]) this.f68967.toArray(new C22805[size]);
            for (int i = size - 1; i >= 0; i--) {
                C22805 r2 = r1[i];
                if (r2.f68999.isShowing()) {
                    r2.f68999.dismiss();
                }
            }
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

    /* renamed from: ̙̗̖̗̗  reason: not valid java name and contains not printable characters */
    private int m73194() {
        return ViewCompat.getLayoutDirection(this.f68958) == 1 ? 0 : 1;
    }

    /* renamed from: ̖̙̖̖  reason: not valid java name and contains not printable characters */
    private int m73193(int i) {
        List<C22805> list = this.f68967;
        ListView listView = list.get(list.size() - 1).getListView();
        int[] iArr = new int[2];
        listView.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f68977.getWindowVisibleDisplayFrame(rect);
        return this.f68974 == 1 ? (iArr[0] + listView.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // cd.AbstractC22746
    /* renamed from: ̗̖ */
    public void mo69085(C22807 r2) {
        r2.m69061(this, this.mContext);
        if (isShowing()) {
            m69084(r2);
        } else {
            this.f68982.add(r2);
        }
    }

    /* renamed from: ̙̙ */
    private void m69084(@AbstractC22905 C22807 r15) {
        View view;
        C22805 r1;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.mContext);
        C22808 r12 = new C22808(r15, from, this.f68976);
        if (!isShowing() && this.f68981) {
            r12.setForceShowIcon(true);
        } else if (isShowing()) {
            r12.setForceShowIcon(AbstractC22746.m69124(r15));
        }
        int i4 = m69122(r12, null, this.mContext, this.f68979);
        MenuPopupWindow menuPopupWindow = m73195();
        menuPopupWindow.setAdapter(r12);
        menuPopupWindow.setContentWidth(i4);
        menuPopupWindow.setDropDownGravity(this.f68966);
        if (this.f68967.size() > 0) {
            List<C22805> list = this.f68967;
            r1 = list.get(list.size() - 1);
            view = m69087(r1, r15);
        } else {
            r1 = null;
            view = null;
        }
        if (view != null) {
            menuPopupWindow.̗̗̙̙(false);
            menuPopupWindow.setEnterTransition(null);
            int i5 = m73193(i4);
            boolean z = i5 == 1;
            this.f68974 = i5;
            if (Build.VERSION.SDK_INT >= 26) {
                menuPopupWindow.setAnchorView(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f68958.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f68966 & 7) == 5) {
                    iArr[0] = iArr[0] + this.f68958.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f68966 & 5) == 5) {
                i3 = z ? i + i4 : i - view.getWidth();
            } else {
                i3 = z ? i + view.getWidth() : i - i4;
            }
            menuPopupWindow.setHorizontalOffset(i3);
            menuPopupWindow.setOverlapAnchor(true);
            menuPopupWindow.setVerticalOffset(i2);
        } else {
            if (this.f68970) {
                menuPopupWindow.setHorizontalOffset(this.f68971);
            }
            if (this.f68975) {
                menuPopupWindow.setVerticalOffset(this.f68965);
            }
            menuPopupWindow.̗̗(m73150());
        }
        this.f68967.add(new C22805(menuPopupWindow, r15, this.f68974));
        menuPopupWindow.show();
        ListView listView = menuPopupWindow.getListView();
        listView.setOnKeyListener(this);
        if (r1 == null && this.f68959 && r15.m73222() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(C22826.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(r15.m73222());
            listView.addHeaderView(frameLayout, null, false);
            menuPopupWindow.show();
        }
    }

    /* renamed from: ̗ */
    private MenuItem m69086(@AbstractC22905 C22807 r5, @AbstractC22905 C22807 r6) {
        int size = r5.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = r5.getItem(i);
            if (item.hasSubMenu() && r6 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @AbstractC22926
    /* renamed from: ̗ */
    private View m69087(@AbstractC22905 C22805 r8, @AbstractC22905 C22807 r9) {
        int i;
        C22808 r1;
        int firstVisiblePosition;
        MenuItem menuItem = m69086(r8.f68998, r9);
        if (menuItem == null) {
            return null;
        }
        ListView listView = r8.getListView();
        ListAdapter adapter = listView.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            r1 = (C22808) headerViewListAdapter.getWrappedAdapter();
        } else {
            r1 = (C22808) adapter;
            i = 0;
        }
        int count = r1.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (menuItem == r1.getItem(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1 && (firstVisiblePosition = (i2 + i) - listView.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listView.getChildCount()) {
            return listView.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // cd.AbstractC22759
    public boolean isShowing() {
        return this.f68967.size() > 0 && this.f68967.get(0).f68999.isShowing();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C22805 r3;
        int size = this.f68967.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                r3 = null;
                break;
            }
            r3 = this.f68967.get(i);
            if (!r3.f68999.isShowing()) {
                break;
            }
            i++;
        }
        if (r3 != null) {
            r3.f68998.m73214(false);
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̖̙ */
    public void mo72931(boolean z) {
        for (C22805 r0 : this.f68967) {
            m69123(r0.getListView().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69081(AbstractC22756 r1) {
        this.f68980 = r1;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69076(SubMenuC22769 r5) {
        for (C22805 r1 : this.f68967) {
            if (r5 == r1.f68998) {
                r1.getListView().requestFocus();
                return true;
            }
        }
        if (!r5.hasVisibleItems()) {
            return false;
        }
        mo69085(r5);
        AbstractC22756 r0 = this.f68980;
        if (r0 != null) {
            r0.mo68777(r5);
        }
        return true;
    }

    /* renamed from: ̖̙ */
    private int m69090(@AbstractC22905 C22807 r4) {
        int size = this.f68967.size();
        for (int i = 0; i < size; i++) {
            if (r4 == this.f68967.get(i).f68998) {
                return i;
            }
        }
        return -1;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69079(C22807 r6, boolean z) {
        int i = m69090(r6);
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < this.f68967.size()) {
                this.f68967.get(i2).f68998.m73214(false);
            }
            C22805 remove = this.f68967.remove(i);
            remove.f68998.m69073(this);
            if (this.f68963) {
                remove.f68999.setExitTransition(null);
                remove.f68999.setAnimationStyle(0);
            }
            remove.f68999.dismiss();
            int size = this.f68967.size();
            if (size > 0) {
                this.f68974 = this.f68967.get(size - 1).position;
            } else {
                this.f68974 = m73194();
            }
            if (size == 0) {
                dismiss();
                AbstractC22756 r7 = this.f68980;
                if (r7 != null) {
                    r7.mo68778(r6, true);
                }
                ViewTreeObserver viewTreeObserver = this.f68973;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f68973.removeGlobalOnLayoutListener(this.f68961);
                    }
                    this.f68973 = null;
                }
                this.f68977.removeOnAttachStateChangeListener(this.f68978);
                this.f68964.onDismiss();
            } else if (z) {
                this.f68967.get(0).f68998.m73214(false);
            }
        }
    }

    @Override // cd.AbstractC22746
    public void setGravity(int i) {
        if (this.f68960 != i) {
            this.f68960 = i;
            this.f68966 = GravityCompat.getAbsoluteGravity(i, ViewCompat.getLayoutDirection(this.f68958));
        }
    }

    @Override // cd.AbstractC22746
    public void setAnchorView(@AbstractC22905 View view) {
        if (this.f68958 != view) {
            this.f68958 = view;
            this.f68966 = GravityCompat.getAbsoluteGravity(this.f68960, ViewCompat.getLayoutDirection(this.f68958));
        }
    }

    @Override // cd.AbstractC22746
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f68964 = onDismissListener;
    }

    @Override // cd.AbstractC22759
    public ListView getListView() {
        if (this.f68967.isEmpty()) {
            return null;
        }
        List<C22805> list = this.f68967;
        return list.get(list.size() - 1).getListView();
    }

    @Override // cd.AbstractC22746
    public void setHorizontalOffset(int i) {
        this.f68970 = true;
        this.f68971 = i;
    }

    @Override // cd.AbstractC22746
    public void setVerticalOffset(int i) {
        this.f68975 = true;
        this.f68965 = i;
    }

    @Override // cd.AbstractC22746
    /* renamed from: ̙̗̗ */
    public void mo73151(boolean z) {
        this.f68959 = z;
    }
}
