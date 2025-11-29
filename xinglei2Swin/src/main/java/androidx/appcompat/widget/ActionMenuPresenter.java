package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.MenuView.ItemView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView.ActionMenuChildView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ActionProvider;
import androidx.core.view.ActionProvider.SubUiVisibilityListener;
import androidx.core.view.GravityCompat;

class ActionMenuPresenter extends BaseMenuPresenter implements SubUiVisibilityListener {
    private static final String TAG = "ActionMenuPresenter";
    private final SparseBooleanArray mActionButtonGroups = new SparseBooleanArray();
    ActionButtonSubmenu mActionButtonPopup;
    private int mActionItemWidthLimit;
    private boolean mExpandedActionViewsExclusive;
    private int mMaxItems;
    private boolean mMaxItemsSet;
    private int mMinCellSize;
    int mOpenSubMenuId;
    OverflowMenuButton mOverflowButton;
    OverflowPopup mOverflowPopup;
    private Drawable mPendingOverflowIcon;
    private boolean mPendingOverflowIconSet;
    private ActionMenuPopupCallback mPopupCallback;
    final PopupPresenterCallback mPopupPresenterCallback = new PopupPresenterCallback();
    OpenOverflowRunnable mPostedOpenRunnable;
    private boolean mReserveOverflow;
    private boolean mReserveOverflowSet;
    private boolean mStrictWidthLimit;
    private int mWidthLimit;
    private boolean mWidthLimitSet;

    private class ActionButtonSubmenu extends MenuPopupHelper {
        public ActionButtonSubmenu(Context context, SubMenuBuilder subMenuBuilder, View view) {
            super(context, subMenuBuilder, view, false, R.attr.actionOverflowMenuStyle);
            if (((MenuItemImpl) subMenuBuilder.getItem()).isActionButton() == null) {
                context = ActionMenuPresenter.this.mOverflowButton;
                if (context == null) {
                    context = (View) ActionMenuPresenter.this.mMenuView;
                }
                setAnchorView(context);
            }
            setPresenterCallback(ActionMenuPresenter.this.mPopupPresenterCallback);
        }

        protected void onDismiss() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.mActionButtonPopup = null;
            actionMenuPresenter.mOpenSubMenuId = 0;
            super.onDismiss();
        }
    }

    private class ActionMenuPopupCallback extends PopupCallback {
        ActionMenuPopupCallback() {
        }

        public ShowableListMenu getPopup() {
            MenuPopupHelper menuPopupHelper = ActionMenuPresenter.this.mActionButtonPopup;
            return menuPopupHelper != null ? menuPopupHelper.getPopup() : null;
        }
    }

    private class OpenOverflowRunnable implements Runnable {
        private OverflowPopup mPopup;

        public OpenOverflowRunnable(OverflowPopup overflowPopup) {
            this.mPopup = overflowPopup;
        }

        public void run() {
            if (ActionMenuPresenter.this.mMenu != null) {
                ActionMenuPresenter.this.mMenu.changeMenuMode();
            }
            View view = (View) ActionMenuPresenter.this.mMenuView;
            if (!(view == null || view.getWindowToken() == null || !this.mPopup.tryShow())) {
                ActionMenuPresenter.this.mOverflowPopup = this.mPopup;
            }
            ActionMenuPresenter.this.mPostedOpenRunnable = null;
        }
    }

    private class OverflowMenuButton extends AppCompatImageView implements ActionMenuChildView {
        public boolean needsDividerAfter() {
            return false;
        }

        public boolean needsDividerBefore() {
            return false;
        }

        public OverflowMenuButton(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.setTooltipText(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this, ActionMenuPresenter.this) {
                public ShowableListMenu getPopup() {
                    MenuPopupHelper menuPopupHelper = ActionMenuPresenter.this.mOverflowPopup;
                    if (menuPopupHelper == null) {
                        return null;
                    }
                    return menuPopupHelper.getPopup();
                }

                public boolean onForwardingStarted() {
                    ActionMenuPresenter.this.showOverflowMenu();
                    return true;
                }

                public boolean onForwardingStopped() {
                    ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                    if (actionMenuPresenter.mPostedOpenRunnable != null) {
                        return false;
                    }
                    actionMenuPresenter.hideOverflowMenu();
                    return true;
                }
            });
        }

        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.showOverflowMenu();
            return true;
        }

        protected boolean setFrame(int i, int i2, int i3, int i4) {
            i = super.setFrame(i, i2, i3, i4);
            i2 = getDrawable();
            i3 = getBackground();
            if (!(i2 == 0 || i3 == 0)) {
                i2 = getWidth();
                i4 = getHeight();
                int max = Math.max(i2, i4) / 2;
                i2 = (i2 + (getPaddingLeft() - getPaddingRight())) / 2;
                i4 = (i4 + (getPaddingTop() - getPaddingBottom())) / 2;
                DrawableCompat.setHotspotBounds(i3, i2 - max, i4 - max, i2 + max, i4 + max);
            }
            return i;
        }
    }

    private class OverflowPopup extends MenuPopupHelper {
        public OverflowPopup(Context context, MenuBuilder menuBuilder, View view, boolean z) {
            super(context, menuBuilder, view, z, R.attr.actionOverflowMenuStyle);
            setGravity(GravityCompat.END);
            setPresenterCallback(ActionMenuPresenter.this.mPopupPresenterCallback);
        }

        protected void onDismiss() {
            if (ActionMenuPresenter.this.mMenu != null) {
                ActionMenuPresenter.this.mMenu.close();
            }
            ActionMenuPresenter.this.mOverflowPopup = null;
            super.onDismiss();
        }
    }

    private class PopupPresenterCallback implements Callback {
        PopupPresenterCallback() {
        }

        public boolean onOpenSubMenu(@NonNull MenuBuilder menuBuilder) {
            boolean z = false;
            if (menuBuilder == ActionMenuPresenter.this.mMenu) {
                return false;
            }
            ActionMenuPresenter.this.mOpenSubMenuId = ((SubMenuBuilder) menuBuilder).getItem().getItemId();
            Callback callback = ActionMenuPresenter.this.getCallback();
            if (callback != null) {
                z = callback.onOpenSubMenu(menuBuilder);
            }
            return z;
        }

        public void onCloseMenu(@NonNull MenuBuilder menuBuilder, boolean z) {
            if (menuBuilder instanceof SubMenuBuilder) {
                menuBuilder.getRootMenu().close(false);
            }
            Callback callback = ActionMenuPresenter.this.getCallback();
            if (callback != null) {
                callback.onCloseMenu(menuBuilder, z);
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Creator<SavedState> CREATOR = new Creator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        public int openSubMenuId;

        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.openSubMenuId = parcel.readInt();
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.openSubMenuId);
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    public void initForMenu(@NonNull Context context, @Nullable MenuBuilder menuBuilder) {
        super.initForMenu(context, menuBuilder);
        menuBuilder = context.getResources();
        context = ActionBarPolicy.get(context);
        if (!this.mReserveOverflowSet) {
            this.mReserveOverflow = context.showsOverflowMenuButton();
        }
        if (!this.mWidthLimitSet) {
            this.mWidthLimit = context.getEmbeddedMenuWidthLimit();
        }
        if (!this.mMaxItemsSet) {
            this.mMaxItems = context.getMaxActionButtons();
        }
        context = this.mWidthLimit;
        if (this.mReserveOverflow) {
            if (this.mOverflowButton == null) {
                this.mOverflowButton = new OverflowMenuButton(this.mSystemContext);
                if (this.mPendingOverflowIconSet) {
                    this.mOverflowButton.setImageDrawable(this.mPendingOverflowIcon);
                    this.mPendingOverflowIcon = null;
                    this.mPendingOverflowIconSet = false;
                }
                int makeMeasureSpec = MeasureSpec.makeMeasureSpec(0, 0);
                this.mOverflowButton.measure(makeMeasureSpec, makeMeasureSpec);
            }
            context -= this.mOverflowButton.getMeasuredWidth();
        } else {
            this.mOverflowButton = null;
        }
        this.mActionItemWidthLimit = context;
        this.mMinCellSize = (int) (menuBuilder.getDisplayMetrics().density * 1113587712);
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (this.mMaxItemsSet == null) {
            this.mMaxItems = ActionBarPolicy.get(this.mContext).getMaxActionButtons();
        }
        configuration = this.mMenu;
        if (configuration != null) {
            configuration.onItemsChanged(true);
        }
    }

    public void setWidthLimit(int i, boolean z) {
        this.mWidthLimit = i;
        this.mStrictWidthLimit = z;
        this.mWidthLimitSet = true;
    }

    public void setReserveOverflow(boolean z) {
        this.mReserveOverflow = z;
        this.mReserveOverflowSet = true;
    }

    public void setItemLimit(int i) {
        this.mMaxItems = i;
        this.mMaxItemsSet = true;
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.mExpandedActionViewsExclusive = z;
    }

    public void setOverflowIcon(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.mOverflowButton;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
            return;
        }
        this.mPendingOverflowIconSet = true;
        this.mPendingOverflowIcon = drawable;
    }

    public Drawable getOverflowIcon() {
        ImageView imageView = this.mOverflowButton;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return this.mPendingOverflowIconSet ? this.mPendingOverflowIcon : null;
    }

    public MenuView getMenuView(ViewGroup viewGroup) {
        MenuView menuView = this.mMenuView;
        MenuView menuView2 = super.getMenuView(viewGroup);
        if (menuView != menuView2) {
            ((ActionMenuView) menuView2).setPresenter(this);
        }
        return menuView2;
    }

    public View getItemView(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        View actionView = menuItemImpl.getActionView();
        if (actionView == null || menuItemImpl.hasCollapsibleActionView()) {
            actionView = super.getItemView(menuItemImpl, view, viewGroup);
        }
        actionView.setVisibility(menuItemImpl.isActionViewExpanded() != null ? 8 : null);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        LayoutParams layoutParams = actionView.getLayoutParams();
        if (actionMenuView.checkLayoutParams(layoutParams) == null) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    public void bindItemView(MenuItemImpl menuItemImpl, ItemView itemView) {
        itemView.initialize(menuItemImpl, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.mMenuView);
        if (this.mPopupCallback == null) {
            this.mPopupCallback = new ActionMenuPopupCallback();
        }
        actionMenuItemView.setPopupCallback(this.mPopupCallback);
    }

    public boolean shouldIncludeItem(int i, MenuItemImpl menuItemImpl) {
        return menuItemImpl.isActionButton();
    }

    public void updateMenuView(boolean z) {
        int size;
        super.updateMenuView(z);
        ((View) this.mMenuView).requestLayout();
        z = this.mMenu;
        int i = 0;
        if (z) {
            z = z.getActionItems();
            size = z.size();
            for (int i2 = 0; i2 < size; i2++) {
                ActionProvider supportActionProvider = ((MenuItemImpl) z.get(i2)).getSupportActionProvider();
                if (supportActionProvider != null) {
                    supportActionProvider.setSubUiVisibilityListener(this);
                }
            }
        }
        z = this.mMenu;
        z = z ? z.getNonActionItems() : false;
        if (this.mReserveOverflow && z) {
            size = z.size();
            if (size == 1) {
                i = ((MenuItemImpl) z.get(0)).isActionViewExpanded() ^ 1;
            } else if (size > 0) {
                i = 1;
            }
        }
        if (i != 0) {
            if (!this.mOverflowButton) {
                this.mOverflowButton = new OverflowMenuButton(this.mSystemContext);
            }
            ViewGroup viewGroup = (ViewGroup) this.mOverflowButton.getParent();
            if (viewGroup != this.mMenuView) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.mOverflowButton);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.mMenuView;
                actionMenuView.addView(this.mOverflowButton, actionMenuView.generateOverflowButtonLayoutParams());
            }
        } else {
            z = this.mOverflowButton;
            if (z) {
                z = z.getParent();
                MenuView menuView = this.mMenuView;
                if (z == menuView) {
                    ((ViewGroup) menuView).removeView(this.mOverflowButton);
                }
            }
        }
        ((ActionMenuView) this.mMenuView).setOverflowReserved(this.mReserveOverflow);
    }

    public boolean filterLeftoverView(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.mOverflowButton) {
            return null;
        }
        return super.filterLeftoverView(viewGroup, i);
    }

    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        boolean z = false;
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
        while (subMenuBuilder2.getParentMenu() != this.mMenu) {
            subMenuBuilder2 = (SubMenuBuilder) subMenuBuilder2.getParentMenu();
        }
        View findViewForItem = findViewForItem(subMenuBuilder2.getItem());
        if (findViewForItem == null) {
            return false;
        }
        this.mOpenSubMenuId = subMenuBuilder.getItem().getItemId();
        int size = subMenuBuilder.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = subMenuBuilder.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        this.mActionButtonPopup = new ActionButtonSubmenu(this.mContext, subMenuBuilder, findViewForItem);
        this.mActionButtonPopup.setForceShowIcon(z);
        this.mActionButtonPopup.show();
        super.onSubMenuSelected(subMenuBuilder);
        return true;
    }

    private View findViewForItem(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.mMenuView;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof ItemView) && ((ItemView) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean showOverflowMenu() {
        if (this.mReserveOverflow && !isOverflowMenuShowing()) {
            MenuBuilder menuBuilder = this.mMenu;
            if (!(menuBuilder == null || this.mMenuView == null || this.mPostedOpenRunnable != null || menuBuilder.getNonActionItems().isEmpty())) {
                this.mPostedOpenRunnable = new OpenOverflowRunnable(new OverflowPopup(this.mContext, this.mMenu, this.mOverflowButton, true));
                ((View) this.mMenuView).post(this.mPostedOpenRunnable);
                return true;
            }
        }
        return false;
    }

    public boolean hideOverflowMenu() {
        Runnable runnable = this.mPostedOpenRunnable;
        if (runnable != null) {
            MenuView menuView = this.mMenuView;
            if (menuView != null) {
                ((View) menuView).removeCallbacks(runnable);
                this.mPostedOpenRunnable = null;
                return true;
            }
        }
        MenuPopupHelper menuPopupHelper = this.mOverflowPopup;
        if (menuPopupHelper == null) {
            return false;
        }
        menuPopupHelper.dismiss();
        return true;
    }

    public boolean dismissPopupMenus() {
        return hideOverflowMenu() | hideSubMenus();
    }

    public boolean hideSubMenus() {
        MenuPopupHelper menuPopupHelper = this.mActionButtonPopup;
        if (menuPopupHelper == null) {
            return false;
        }
        menuPopupHelper.dismiss();
        return true;
    }

    public boolean isOverflowMenuShowing() {
        MenuPopupHelper menuPopupHelper = this.mOverflowPopup;
        return menuPopupHelper != null && menuPopupHelper.isShowing();
    }

    public boolean isOverflowMenuShowPending() {
        if (this.mPostedOpenRunnable == null) {
            if (!isOverflowMenuShowing()) {
                return false;
            }
        }
        return true;
    }

    public boolean isOverflowReserved() {
        return this.mReserveOverflow;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean flagActionItems() {
        /*
        r20 = this;
        r0 = r20;
        r1 = r0.mMenu;
        r2 = 0;
        r3 = 0;
        if (r1 == 0) goto L_0x0011;
    L_0x0008:
        r1 = r1.getVisibleItems();
        r4 = r1.size();
        goto L_0x0013;
    L_0x0011:
        r1 = r2;
        r4 = 0;
    L_0x0013:
        r5 = r0.mMaxItems;
        r6 = r0.mActionItemWidthLimit;
        r7 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3);
        r8 = r0.mMenuView;
        r8 = (android.view.ViewGroup) r8;
        r12 = r5;
        r5 = 0;
        r9 = 0;
        r10 = 0;
        r11 = 0;
    L_0x0024:
        if (r5 >= r4) goto L_0x004d;
    L_0x0026:
        r14 = r1.get(r5);
        r14 = (androidx.appcompat.view.menu.MenuItemImpl) r14;
        r15 = r14.requiresActionButton();
        if (r15 == 0) goto L_0x0035;
    L_0x0032:
        r10 = r10 + 1;
        goto L_0x003f;
    L_0x0035:
        r15 = r14.requestsActionButton();
        if (r15 == 0) goto L_0x003e;
    L_0x003b:
        r11 = r11 + 1;
        goto L_0x003f;
    L_0x003e:
        r9 = 1;
    L_0x003f:
        r13 = r0.mExpandedActionViewsExclusive;
        if (r13 == 0) goto L_0x004a;
    L_0x0043:
        r13 = r14.isActionViewExpanded();
        if (r13 == 0) goto L_0x004a;
    L_0x0049:
        r12 = 0;
    L_0x004a:
        r5 = r5 + 1;
        goto L_0x0024;
    L_0x004d:
        r5 = r0.mReserveOverflow;
        if (r5 == 0) goto L_0x0058;
    L_0x0051:
        if (r9 != 0) goto L_0x0056;
    L_0x0053:
        r11 = r11 + r10;
        if (r11 <= r12) goto L_0x0058;
    L_0x0056:
        r12 = r12 + -1;
    L_0x0058:
        r12 = r12 - r10;
        r5 = r0.mActionButtonGroups;
        r5.clear();
        r9 = r0.mStrictWidthLimit;
        if (r9 == 0) goto L_0x006b;
    L_0x0062:
        r9 = r0.mMinCellSize;
        r10 = r6 / r9;
        r11 = r6 % r9;
        r11 = r11 / r10;
        r9 = r9 + r11;
        goto L_0x006d;
    L_0x006b:
        r9 = 0;
        r10 = 0;
    L_0x006d:
        r11 = r6;
        r6 = 0;
        r14 = 0;
    L_0x0070:
        if (r6 >= r4) goto L_0x014a;
    L_0x0072:
        r15 = r1.get(r6);
        r15 = (androidx.appcompat.view.menu.MenuItemImpl) r15;
        r16 = r15.requiresActionButton();
        if (r16 == 0) goto L_0x00ab;
    L_0x007e:
        r13 = r0.getItemView(r15, r2, r8);
        r2 = r0.mStrictWidthLimit;
        if (r2 == 0) goto L_0x008c;
    L_0x0086:
        r2 = androidx.appcompat.widget.ActionMenuView.measureChildForCells(r13, r9, r10, r7, r3);
        r10 = r10 - r2;
        goto L_0x008f;
    L_0x008c:
        r13.measure(r7, r7);
    L_0x008f:
        r2 = r13.getMeasuredWidth();
        r11 = r11 - r2;
        if (r14 != 0) goto L_0x0097;
    L_0x0096:
        goto L_0x0098;
    L_0x0097:
        r2 = r14;
    L_0x0098:
        r13 = r15.getGroupId();
        r14 = 1;
        if (r13 == 0) goto L_0x00a2;
    L_0x009f:
        r5.put(r13, r14);
    L_0x00a2:
        r15.setIsActionButton(r14);
        r14 = r2;
        r17 = r4;
    L_0x00a8:
        r0 = 0;
        goto L_0x0140;
    L_0x00ab:
        r2 = r15.requestsActionButton();
        if (r2 == 0) goto L_0x013a;
    L_0x00b1:
        r2 = r15.getGroupId();
        r13 = r5.get(r2);
        if (r12 > 0) goto L_0x00bd;
    L_0x00bb:
        if (r13 == 0) goto L_0x00c7;
    L_0x00bd:
        if (r11 <= 0) goto L_0x00c7;
    L_0x00bf:
        r3 = r0.mStrictWidthLimit;
        if (r3 == 0) goto L_0x00c5;
    L_0x00c3:
        if (r10 <= 0) goto L_0x00c7;
    L_0x00c5:
        r3 = 1;
        goto L_0x00c8;
    L_0x00c7:
        r3 = 0;
    L_0x00c8:
        r18 = r3;
        r17 = r4;
        if (r3 == 0) goto L_0x0102;
    L_0x00ce:
        r3 = 0;
        r4 = r0.getItemView(r15, r3, r8);
        r3 = r0.mStrictWidthLimit;
        if (r3 == 0) goto L_0x00e7;
    L_0x00d7:
        r3 = 0;
        r19 = androidx.appcompat.widget.ActionMenuView.measureChildForCells(r4, r9, r10, r7, r3);
        r10 = r10 - r19;
        if (r19 != 0) goto L_0x00e2;
    L_0x00e0:
        r3 = 0;
        goto L_0x00e4;
    L_0x00e2:
        r3 = r18;
    L_0x00e4:
        r18 = r3;
        goto L_0x00ea;
    L_0x00e7:
        r4.measure(r7, r7);
    L_0x00ea:
        r3 = r4.getMeasuredWidth();
        r11 = r11 - r3;
        if (r14 != 0) goto L_0x00f2;
    L_0x00f1:
        r14 = r3;
    L_0x00f2:
        r3 = r0.mStrictWidthLimit;
        if (r3 == 0) goto L_0x00f9;
    L_0x00f6:
        if (r11 < 0) goto L_0x00ff;
    L_0x00f8:
        goto L_0x00fd;
    L_0x00f9:
        r3 = r11 + r14;
        if (r3 <= 0) goto L_0x00ff;
    L_0x00fd:
        r3 = 1;
        goto L_0x0100;
    L_0x00ff:
        r3 = 0;
    L_0x0100:
        r3 = r18 & r3;
    L_0x0102:
        if (r3 == 0) goto L_0x010b;
    L_0x0104:
        if (r2 == 0) goto L_0x010b;
    L_0x0106:
        r4 = 1;
        r5.put(r2, r4);
        goto L_0x0131;
    L_0x010b:
        if (r13 == 0) goto L_0x0131;
    L_0x010d:
        r4 = 0;
        r5.put(r2, r4);
        r4 = 0;
    L_0x0112:
        if (r4 >= r6) goto L_0x0131;
    L_0x0114:
        r13 = r1.get(r4);
        r13 = (androidx.appcompat.view.menu.MenuItemImpl) r13;
        r0 = r13.getGroupId();
        if (r0 != r2) goto L_0x012c;
    L_0x0120:
        r0 = r13.isActionButton();
        if (r0 == 0) goto L_0x0128;
    L_0x0126:
        r12 = r12 + 1;
    L_0x0128:
        r0 = 0;
        r13.setIsActionButton(r0);
    L_0x012c:
        r4 = r4 + 1;
        r0 = r20;
        goto L_0x0112;
    L_0x0131:
        if (r3 == 0) goto L_0x0135;
    L_0x0133:
        r12 = r12 + -1;
    L_0x0135:
        r15.setIsActionButton(r3);
        goto L_0x00a8;
    L_0x013a:
        r17 = r4;
        r0 = 0;
        r15.setIsActionButton(r0);
    L_0x0140:
        r6 = r6 + 1;
        r4 = r17;
        r2 = 0;
        r3 = 0;
        r0 = r20;
        goto L_0x0070;
    L_0x014a:
        r2 = 1;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuPresenter.flagActionItems():boolean");
    }

    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        dismissPopupMenus();
        super.onCloseMenu(menuBuilder, z);
    }

    public Parcelable onSaveInstanceState() {
        Parcelable savedState = new SavedState();
        savedState.openSubMenuId = this.mOpenSubMenuId;
        return savedState;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            parcelable = ((SavedState) parcelable).openSubMenuId;
            if (parcelable > null) {
                parcelable = this.mMenu.findItem(parcelable);
                if (parcelable != null) {
                    onSubMenuSelected((SubMenuBuilder) parcelable.getSubMenu());
                }
            }
        }
    }

    public void onSubUiVisibilityChanged(boolean z) {
        if (z) {
            super.onSubMenuSelected(false);
            return;
        }
        z = this.mMenu;
        if (z) {
            z.close(false);
        }
    }

    public void setMenuView(ActionMenuView actionMenuView) {
        this.mMenuView = actionMenuView;
        actionMenuView.initialize(this.mMenu);
    }
}
