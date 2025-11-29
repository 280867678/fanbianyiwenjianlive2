package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    public ColorStateList f1356A;

    /* renamed from: B */
    public boolean f1357B;

    /* renamed from: C */
    public boolean f1358C;

    /* renamed from: D */
    public final ArrayList<View> f1359D;

    /* renamed from: E */
    public final ArrayList<View> f1360E;

    /* renamed from: F */
    public final int[] f1361F;

    /* renamed from: G */
    public OnMenuItemClickListener f1362G;

    /* renamed from: H */
    public final ActionMenuView.OnMenuItemClickListener f1363H;

    /* renamed from: I */
    public ToolbarWidgetWrapper f1364I;

    /* renamed from: J */
    public ActionMenuPresenter f1365J;

    /* renamed from: K */
    public ExpandedActionViewMenuPresenter f1366K;

    /* renamed from: L */
    public MenuPresenter.Callback f1367L;

    /* renamed from: M */
    public MenuBuilder.Callback f1368M;

    /* renamed from: N */
    public boolean f1369N;

    /* renamed from: O */
    public final Runnable f1370O;

    /* renamed from: a */
    public ActionMenuView f1371a;

    /* renamed from: b */
    public TextView f1372b;

    /* renamed from: c */
    public TextView f1373c;

    /* renamed from: d */
    public ImageButton f1374d;

    /* renamed from: e */
    public ImageView f1375e;

    /* renamed from: f */
    public Drawable f1376f;

    /* renamed from: g */
    public CharSequence f1377g;

    /* renamed from: h */
    public ImageButton f1378h;

    /* renamed from: i */
    public View f1379i;

    /* renamed from: j */
    public Context f1380j;

    /* renamed from: k */
    public int f1381k;

    /* renamed from: l */
    public int f1382l;

    /* renamed from: m */
    public int f1383m;

    /* renamed from: n */
    public int f1384n;

    /* renamed from: o */
    public int f1385o;

    /* renamed from: p */
    public int f1386p;

    /* renamed from: q */
    public int f1387q;

    /* renamed from: r */
    public int f1388r;

    /* renamed from: s */
    public int f1389s;

    /* renamed from: t */
    public RtlSpacingHelper f1390t;

    /* renamed from: u */
    public int f1391u;

    /* renamed from: v */
    public int f1392v;

    /* renamed from: w */
    public int f1393w;

    /* renamed from: x */
    public CharSequence f1394x;

    /* renamed from: y */
    public CharSequence f1395y;

    /* renamed from: z */
    public ColorStateList f1396z;

    /* loaded from: classes.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    /* renamed from: a */
    public void m41654a(MenuBuilder menuBuilder, ActionMenuPresenter actionMenuPresenter) {
        if (menuBuilder != null || this.f1371a != null) {
            m41636i();
            MenuBuilder h = this.f1371a.m42124h();
            if (h != menuBuilder) {
                if (h != null) {
                    h.m42286b(this.f1365J);
                    h.m42286b(this.f1366K);
                }
                if (this.f1366K == null) {
                    this.f1366K = new ExpandedActionViewMenuPresenter();
                }
                actionMenuPresenter.m42150c(true);
                if (menuBuilder != null) {
                    menuBuilder.m42295a(actionMenuPresenter, this.f1380j);
                    menuBuilder.m42295a(this.f1366K, this.f1380j);
                } else {
                    actionMenuPresenter.mo20437a(this.f1380j, (MenuBuilder) null);
                    this.f1366K.mo20437a(this.f1380j, (MenuBuilder) null);
                    actionMenuPresenter.mo20431a(true);
                    this.f1366K.mo20431a(true);
                }
                this.f1371a.setPopupTheme(this.f1381k);
                this.f1371a.setPresenter(actionMenuPresenter);
                this.f1365J = actionMenuPresenter;
            }
        }
    }

    /* renamed from: b */
    public boolean m41650b() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1371a) != null && actionMenuView.m42125g();
    }

    /* renamed from: c */
    public void m41645c() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f1366K;
        MenuItemImpl menuItemImpl = expandedActionViewMenuPresenter == null ? null : expandedActionViewMenuPresenter.f1398b;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    /* renamed from: d */
    public void m41642d() {
        ActionMenuView actionMenuView = this.f1371a;
        if (actionMenuView != null) {
            actionMenuView.m42133b();
        }
    }

    /* renamed from: e */
    public void m41640e() {
        if (this.f1378h == null) {
            this.f1378h = new AppCompatImageButton(getContext(), null, C0072R.attr.toolbarNavigationButtonStyle);
            this.f1378h.setImageDrawable(this.f1376f);
            this.f1378h.setContentDescription(this.f1377g);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f110a = 8388611 | (this.f1384n & 112);
            generateDefaultLayoutParams.f1399b = 2;
            this.f1378h.setLayoutParams(generateDefaultLayoutParams);
            this.f1378h.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.Toolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Toolbar.this.m41645c();
                }
            });
        }
    }

    /* renamed from: f */
    public final void m41639f() {
        if (this.f1390t == null) {
            this.f1390t = new RtlSpacingHelper();
        }
    }

    /* renamed from: g */
    public final void m41638g() {
        if (this.f1375e == null) {
            this.f1375e = new AppCompatImageView(getContext());
        }
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1378h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1378h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper rtlSpacingHelper = this.f1390t;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m41795a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1392v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper rtlSpacingHelper = this.f1390t;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m41792b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper rtlSpacingHelper = this.f1390t;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m41790c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        RtlSpacingHelper rtlSpacingHelper = this.f1390t;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m41789d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f1391u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuBuilder h;
        ActionMenuView actionMenuView = this.f1371a;
        if ((actionMenuView == null || (h = actionMenuView.m42124h()) == null || !h.hasVisibleItems()) ? false : true) {
            return Math.max(getContentInsetEnd(), Math.max(this.f1392v, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (ViewCompat.m39591r(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (ViewCompat.m39591r(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f1391u, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1375e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1375e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m41637h();
        return this.f1371a.getMenu();
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1374d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1374d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f1365J;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        m41637h();
        return this.f1371a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f1380j;
    }

    public int getPopupTheme() {
        return this.f1381k;
    }

    public CharSequence getSubtitle() {
        return this.f1395y;
    }

    @Nullable
    public final TextView getSubtitleTextView() {
        return this.f1373c;
    }

    public CharSequence getTitle() {
        return this.f1394x;
    }

    public int getTitleMarginBottom() {
        return this.f1389s;
    }

    public int getTitleMarginEnd() {
        return this.f1387q;
    }

    public int getTitleMarginStart() {
        return this.f1386p;
    }

    public int getTitleMarginTop() {
        return this.f1388r;
    }

    @Nullable
    public final TextView getTitleTextView() {
        return this.f1372b;
    }

    public DecorToolbar getWrapper() {
        if (this.f1364I == null) {
            this.f1364I = new ToolbarWidgetWrapper(this, true);
        }
        return this.f1364I;
    }

    /* renamed from: h */
    public final void m41637h() {
        m41636i();
        if (this.f1371a.m42124h() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.f1371a.getMenu();
            if (this.f1366K == null) {
                this.f1366K = new ExpandedActionViewMenuPresenter();
            }
            this.f1371a.setExpandedActionViewsExclusive(true);
            menuBuilder.m42295a(this.f1366K, this.f1380j);
        }
    }

    /* renamed from: i */
    public final void m41636i() {
        if (this.f1371a == null) {
            this.f1371a = new ActionMenuView(getContext());
            this.f1371a.setPopupTheme(this.f1381k);
            this.f1371a.setOnMenuItemClickListener(this.f1363H);
            this.f1371a.m42134a(this.f1367L, this.f1368M);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f110a = 8388613 | (this.f1384n & 112);
            this.f1371a.setLayoutParams(generateDefaultLayoutParams);
            m41655a((View) this.f1371a, false);
        }
    }

    /* renamed from: j */
    public final void m41635j() {
        if (this.f1374d == null) {
            this.f1374d = new AppCompatImageButton(getContext(), null, C0072R.attr.toolbarNavigationButtonStyle);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f110a = 8388611 | (this.f1384n & 112);
            this.f1374d.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    /* renamed from: k */
    public boolean m41634k() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f1366K;
        return (expandedActionViewMenuPresenter == null || expandedActionViewMenuPresenter.f1398b == null) ? false : true;
    }

    /* renamed from: l */
    public boolean m41633l() {
        ActionMenuView actionMenuView = this.f1371a;
        return actionMenuView != null && actionMenuView.m42130d();
    }

    /* renamed from: m */
    public boolean m41632m() {
        ActionMenuView actionMenuView = this.f1371a;
        return actionMenuView != null && actionMenuView.m42128e();
    }

    /* renamed from: n */
    public boolean m41631n() {
        ActionMenuView actionMenuView = this.f1371a;
        return actionMenuView != null && actionMenuView.m42126f();
    }

    /* renamed from: o */
    public final void m41630o() {
        removeCallbacks(this.f1370O);
        post(this.f1370O);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1370O);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1358C = false;
        }
        if (!this.f1358C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1358C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1358C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02a6 A[LOOP:0: B:103:0x02a4->B:104:0x02a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c8 A[LOOP:1: B:106:0x02c6->B:107:0x02c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0302 A[LOOP:2: B:114:0x0300->B:115:0x0302, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr = this.f1361F;
        if (ViewUtils.m41570a(this)) {
            c2 = 1;
            c = 0;
        } else {
            c2 = 0;
            c = 1;
        }
        if (m41641d(this.f1374d)) {
            m41658a(this.f1374d, i, 0, i2, 0, this.f1385o);
            i5 = this.f1374d.getMeasuredWidth() + m41660a(this.f1374d);
            i4 = Math.max(0, this.f1374d.getMeasuredHeight() + m41647b(this.f1374d));
            i3 = View.combineMeasuredStates(0, this.f1374d.getMeasuredState());
        } else {
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (m41641d(this.f1378h)) {
            m41658a(this.f1378h, i, 0, i2, 0, this.f1385o);
            i5 = this.f1378h.getMeasuredWidth() + m41660a(this.f1378h);
            i4 = Math.max(i4, this.f1378h.getMeasuredHeight() + m41647b(this.f1378h));
            i3 = View.combineMeasuredStates(i3, this.f1378h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i5);
        iArr[c2] = Math.max(0, currentContentInsetStart - i5);
        if (m41641d(this.f1371a)) {
            m41658a(this.f1371a, i, max, i2, 0, this.f1385o);
            i6 = this.f1371a.getMeasuredWidth() + m41660a(this.f1371a);
            i4 = Math.max(i4, this.f1371a.getMeasuredHeight() + m41647b(this.f1371a));
            i3 = View.combineMeasuredStates(i3, this.f1371a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (m41641d(this.f1379i)) {
            max2 += m41657a(this.f1379i, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1379i.getMeasuredHeight() + m41647b(this.f1379i));
            i3 = View.combineMeasuredStates(i3, this.f1379i.getMeasuredState());
        }
        if (m41641d(this.f1375e)) {
            max2 += m41657a(this.f1375e, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1375e.getMeasuredHeight() + m41647b(this.f1375e));
            i3 = View.combineMeasuredStates(i3, this.f1375e.getMeasuredState());
        }
        int childCount = getChildCount();
        int i10 = i4;
        int i11 = max2;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((LayoutParams) childAt.getLayoutParams()).f1399b == 0 && m41641d(childAt)) {
                i11 += m41657a(childAt, i, i11, i2, 0, iArr);
                i10 = Math.max(i10, childAt.getMeasuredHeight() + m41647b(childAt));
                i3 = View.combineMeasuredStates(i3, childAt.getMeasuredState());
            }
        }
        int i13 = this.f1388r + this.f1389s;
        int i14 = this.f1386p + this.f1387q;
        if (m41641d(this.f1372b)) {
            m41657a(this.f1372b, i, i11 + i14, i2, i13, iArr);
            i8 = this.f1372b.getMeasuredWidth() + m41660a(this.f1372b);
            i7 = this.f1372b.getMeasuredHeight() + m41647b(this.f1372b);
            i9 = View.combineMeasuredStates(i3, this.f1372b.getMeasuredState());
        } else {
            i9 = i3;
            i8 = 0;
            i7 = 0;
        }
        if (m41641d(this.f1373c)) {
            i8 = Math.max(i8, m41657a(this.f1373c, i, i11 + i14, i2, i7 + i13, iArr));
            i7 += this.f1373c.getMeasuredHeight() + m41647b(this.f1373c);
            i9 = View.combineMeasuredStates(i9, this.f1373c.getMeasuredState());
        }
        int max3 = Math.max(i10, i7);
        int paddingLeft = i11 + i8 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, i9 << 16);
        if (m41628q()) {
            resolveSizeAndState2 = 0;
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        ActionMenuView actionMenuView = this.f1371a;
        MenuBuilder h = actionMenuView != null ? actionMenuView.m42124h() : null;
        int i = savedState.f1400c;
        if (!(i == 0 || this.f1366K == null || h == null || (findItem = h.findItem(i)) == null)) {
            findItem.expandActionView();
        }
        if (savedState.f1401d) {
            m41630o();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m41639f();
        RtlSpacingHelper rtlSpacingHelper = this.f1390t;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        rtlSpacingHelper.m41793a(z);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        MenuItemImpl menuItemImpl;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f1366K;
        if (!(expandedActionViewMenuPresenter == null || (menuItemImpl = expandedActionViewMenuPresenter.f1398b) == null)) {
            savedState.f1400c = menuItemImpl.getItemId();
        }
        savedState.f1401d = m41631n();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1357B = false;
        }
        if (!this.f1357B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1357B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1357B = false;
        }
        return true;
    }

    /* renamed from: p */
    public void m41629p() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((LayoutParams) childAt.getLayoutParams()).f1399b == 2 || childAt == this.f1371a)) {
                removeViewAt(childCount);
                this.f1360E.add(childAt);
            }
        }
    }

    /* renamed from: q */
    public final boolean m41628q() {
        if (!this.f1369N) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m41641d(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public boolean m41627r() {
        ActionMenuView actionMenuView = this.f1371a;
        return actionMenuView != null && actionMenuView.m42123i();
    }

    public void setCollapseContentDescription(@StringRes int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(@DrawableRes int i) {
        setCollapseIcon(AppCompatResources.m42475c(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.f1369N = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1392v) {
            this.f1392v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1391u) {
            this.f1391u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(@DrawableRes int i) {
        setLogo(AppCompatResources.m42475c(getContext(), i));
    }

    public void setLogoDescription(@StringRes int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(@StringRes int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(@DrawableRes int i) {
        setNavigationIcon(AppCompatResources.m42475c(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m41635j();
        this.f1374d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.f1362G = onMenuItemClickListener;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        m41637h();
        this.f1371a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@StyleRes int i) {
        if (this.f1381k != i) {
            this.f1381k = i;
            if (i == 0) {
                this.f1380j = getContext();
            } else {
                this.f1380j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(@StringRes int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(@ColorInt int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(@StringRes int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f1389s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f1387q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f1386p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f1388r = i;
        requestLayout();
    }

    public void setTitleTextColor(@ColorInt int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ActionBar.LayoutParams {

        /* renamed from: b */
        public int f1399b;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1399b = 0;
        }

        /* renamed from: a */
        public void m41626a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1399b = 0;
            this.f110a = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f1399b = 0;
            this.f1399b = layoutParams.f1399b;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1399b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1399b = 0;
            m41626a(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1399b = 0;
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.toolbarStyle);
    }

    /* renamed from: b */
    public void m41648b(Context context, @StyleRes int i) {
        this.f1382l = i;
        TextView textView = this.f1372b;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m41640e();
        }
        ImageButton imageButton = this.f1378h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m41640e();
            this.f1378h.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1378h;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f1376f);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m41638g();
            if (!m41643c(this.f1375e)) {
                m41655a((View) this.f1375e, true);
            }
        } else {
            ImageView imageView = this.f1375e;
            if (imageView != null && m41643c(imageView)) {
                removeView(this.f1375e);
                this.f1360E.remove(this.f1375e);
            }
        }
        ImageView imageView2 = this.f1375e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m41638g();
        }
        ImageView imageView = this.f1375e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m41635j();
        }
        ImageButton imageButton = this.f1374d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m41635j();
            if (!m41643c(this.f1374d)) {
                m41655a((View) this.f1374d, true);
            }
        } else {
            ImageButton imageButton = this.f1374d;
            if (imageButton != null && m41643c(imageButton)) {
                removeView(this.f1374d);
                this.f1360E.remove(this.f1374d);
            }
        }
        ImageButton imageButton2 = this.f1374d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1373c == null) {
                Context context = getContext();
                this.f1373c = new AppCompatTextView(context);
                this.f1373c.setSingleLine();
                this.f1373c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1383m;
                if (i != 0) {
                    this.f1373c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1356A;
                if (colorStateList != null) {
                    this.f1373c.setTextColor(colorStateList);
                }
            }
            if (!m41643c(this.f1373c)) {
                m41655a((View) this.f1373c, true);
            }
        } else {
            TextView textView = this.f1373c;
            if (textView != null && m41643c(textView)) {
                removeView(this.f1373c);
                this.f1360E.remove(this.f1373c);
            }
        }
        TextView textView2 = this.f1373c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1395y = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1356A = colorStateList;
        TextView textView = this.f1373c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1372b == null) {
                Context context = getContext();
                this.f1372b = new AppCompatTextView(context);
                this.f1372b.setSingleLine();
                this.f1372b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1382l;
                if (i != 0) {
                    this.f1372b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1396z;
                if (colorStateList != null) {
                    this.f1372b.setTextColor(colorStateList);
                }
            }
            if (!m41643c(this.f1372b)) {
                m41655a((View) this.f1372b, true);
            }
        } else {
            TextView textView = this.f1372b;
            if (textView != null && m41643c(textView)) {
                removeView(this.f1372b);
                this.f1360E.remove(this.f1372b);
            }
        }
        TextView textView2 = this.f1372b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1394x = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1396z = colorStateList;
        TextView textView = this.f1372b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ExpandedActionViewMenuPresenter implements MenuPresenter {

        /* renamed from: a */
        public MenuBuilder f1397a;

        /* renamed from: b */
        public MenuItemImpl f1398b;

        public ExpandedActionViewMenuPresenter() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public Parcelable mo20439a() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo20437a(Context context, MenuBuilder menuBuilder) {
            MenuItemImpl menuItemImpl;
            MenuBuilder menuBuilder2 = this.f1397a;
            if (!(menuBuilder2 == null || (menuItemImpl = this.f1398b) == null)) {
                menuBuilder2.mo42202a(menuItemImpl);
            }
            this.f1397a = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo20436a(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo20430b() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo20429b(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            View view = Toolbar.this.f1379i;
            if (view instanceof CollapsibleActionView) {
                ((CollapsibleActionView) view).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1379i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1378h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1379i = null;
            toolbar3.m41664a();
            this.f1398b = null;
            Toolbar.this.requestLayout();
            menuItemImpl.m42253a(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo20431a(boolean z) {
            if (this.f1398b != null) {
                MenuBuilder menuBuilder = this.f1397a;
                boolean z2 = false;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.f1397a.getItem(i) == this.f1398b) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!z2) {
                    mo20429b(this.f1397a, this.f1398b);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo20435a(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            Toolbar.this.m41640e();
            ViewParent parent = Toolbar.this.f1378h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1378h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1378h);
            }
            Toolbar.this.f1379i = menuItemImpl.getActionView();
            this.f1398b = menuItemImpl;
            ViewParent parent2 = Toolbar.this.f1379i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1379i);
                }
                LayoutParams generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f110a = 8388611 | (toolbar4.f1384n & 112);
                generateDefaultLayoutParams.f1399b = 2;
                toolbar4.f1379i.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1379i);
            }
            Toolbar.this.m41629p();
            Toolbar.this.requestLayout();
            menuItemImpl.m42253a(true);
            View view = Toolbar.this.f1379i;
            if (view instanceof CollapsibleActionView) {
                ((CollapsibleActionView) view).onActionViewExpanded();
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.Toolbar.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* renamed from: c */
        public int f1400c;

        /* renamed from: d */
        public boolean f1401d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1400c = parcel.readInt();
            this.f1401d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1400c);
            parcel.writeInt(this.f1401d ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1393w = 8388627;
        this.f1359D = new ArrayList<>();
        this.f1360E = new ArrayList<>();
        this.f1361F = new int[2];
        this.f1363H = new ActionMenuView.OnMenuItemClickListener() { // from class: androidx.appcompat.widget.Toolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                OnMenuItemClickListener onMenuItemClickListener = Toolbar.this.f1362G;
                if (onMenuItemClickListener != null) {
                    return onMenuItemClickListener.onMenuItemClick(menuItem);
                }
                return false;
            }
        };
        this.f1370O = new Runnable() { // from class: androidx.appcompat.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.m41627r();
            }
        };
        TintTypedArray a = TintTypedArray.m41679a(getContext(), attributeSet, C0072R.styleable.Toolbar, i, 0);
        ViewCompat.m39649a(this, context, C0072R.styleable.Toolbar, attributeSet, a.m41687a(), i, 0);
        this.f1382l = a.m41665g(C0072R.styleable.Toolbar_titleTextAppearance, 0);
        this.f1383m = a.m41665g(C0072R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.f1393w = a.m41669e(C0072R.styleable.Toolbar_android_gravity, this.f1393w);
        this.f1384n = a.m41669e(C0072R.styleable.Toolbar_buttonGravity, 48);
        int b = a.m41675b(C0072R.styleable.Toolbar_titleMargin, 0);
        b = a.m41666g(C0072R.styleable.Toolbar_titleMargins) ? a.m41675b(C0072R.styleable.Toolbar_titleMargins, b) : b;
        this.f1389s = b;
        this.f1388r = b;
        this.f1387q = b;
        this.f1386p = b;
        int b2 = a.m41675b(C0072R.styleable.Toolbar_titleMarginStart, -1);
        if (b2 >= 0) {
            this.f1386p = b2;
        }
        int b3 = a.m41675b(C0072R.styleable.Toolbar_titleMarginEnd, -1);
        if (b3 >= 0) {
            this.f1387q = b3;
        }
        int b4 = a.m41675b(C0072R.styleable.Toolbar_titleMarginTop, -1);
        if (b4 >= 0) {
            this.f1388r = b4;
        }
        int b5 = a.m41675b(C0072R.styleable.Toolbar_titleMarginBottom, -1);
        if (b5 >= 0) {
            this.f1389s = b5;
        }
        this.f1385o = a.m41673c(C0072R.styleable.Toolbar_maxButtonHeight, -1);
        int b6 = a.m41675b(C0072R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int b7 = a.m41675b(C0072R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int c = a.m41673c(C0072R.styleable.Toolbar_contentInsetLeft, 0);
        int c2 = a.m41673c(C0072R.styleable.Toolbar_contentInsetRight, 0);
        m41639f();
        this.f1390t.m41794a(c, c2);
        if (!(b6 == Integer.MIN_VALUE && b7 == Integer.MIN_VALUE)) {
            this.f1390t.m41791b(b6, b7);
        }
        this.f1391u = a.m41675b(C0072R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f1392v = a.m41675b(C0072R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1376f = a.m41677b(C0072R.styleable.Toolbar_collapseIcon);
        this.f1377g = a.m41670e(C0072R.styleable.Toolbar_collapseContentDescription);
        CharSequence e = a.m41670e(C0072R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(e)) {
            setTitle(e);
        }
        CharSequence e2 = a.m41670e(C0072R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(e2)) {
            setSubtitle(e2);
        }
        this.f1380j = getContext();
        setPopupTheme(a.m41665g(C0072R.styleable.Toolbar_popupTheme, 0));
        Drawable b8 = a.m41677b(C0072R.styleable.Toolbar_navigationIcon);
        if (b8 != null) {
            setNavigationIcon(b8);
        }
        CharSequence e3 = a.m41670e(C0072R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(e3)) {
            setNavigationContentDescription(e3);
        }
        Drawable b9 = a.m41677b(C0072R.styleable.Toolbar_logo);
        if (b9 != null) {
            setLogo(b9);
        }
        CharSequence e4 = a.m41670e(C0072R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(e4)) {
            setLogoDescription(e4);
        }
        if (a.m41666g(C0072R.styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(a.m41686a(C0072R.styleable.Toolbar_titleTextColor));
        }
        if (a.m41666g(C0072R.styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(a.m41686a(C0072R.styleable.Toolbar_subtitleTextColor));
        }
        if (a.m41666g(C0072R.styleable.Toolbar_menu)) {
            m41644c(a.m41665g(C0072R.styleable.Toolbar_menu, 0));
        }
        a.m41678b();
    }

    /* renamed from: d */
    public final boolean m41641d(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: c */
    public void m41644c(@MenuRes int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ActionBar.LayoutParams) {
            return new LayoutParams((ActionBar.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* renamed from: b */
    public final int m41646b(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int a = m41659a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, a, max, view.getMeasuredHeight() + a);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    /* renamed from: c */
    public final boolean m41643c(View view) {
        return view.getParent() == this || this.f1360E.contains(view);
    }

    /* renamed from: b */
    public final int m41649b(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f1393w & 112;
    }

    /* renamed from: b */
    public final int m41647b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public void m41661a(Context context, @StyleRes int i) {
        this.f1383m = i;
        TextView textView = this.f1373c;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* renamed from: a */
    public void m41662a(int i, int i2) {
        m41639f();
        this.f1390t.m41791b(i, i2);
    }

    /* renamed from: a */
    public final void m41655a(View view, boolean z) {
        LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams2)) {
            layoutParams = generateLayoutParams(layoutParams2);
        } else {
            layoutParams = (LayoutParams) layoutParams2;
        }
        layoutParams.f1399b = 1;
        if (!z || this.f1379i == null) {
            addView(view, layoutParams);
            return;
        }
        view.setLayoutParams(layoutParams);
        this.f1360E.add(view);
    }

    /* renamed from: a */
    public final void m41658a(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: a */
    public final int m41657a(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: a */
    public final int m41651a(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = i2;
        int i4 = i;
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            View view = list.get(i5);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i4;
            int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i3;
            int max = Math.max(0, i7);
            int max2 = Math.max(0, i8);
            int max3 = Math.max(0, -i7);
            int max4 = Math.max(0, -i8);
            i6 += max + view.getMeasuredWidth() + max2;
            i5++;
            i3 = max4;
            i4 = max3;
        }
        return i6;
    }

    /* renamed from: a */
    public final int m41656a(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int a = m41659a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, a, max + measuredWidth, view.getMeasuredHeight() + a);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    /* renamed from: a */
    public final int m41659a(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int b = m41649b(layoutParams.f110a);
        if (b == 48) {
            return getPaddingTop() - i2;
        }
        if (b == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i3 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (i3 < i4) {
            i3 = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - i3) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i5 < i6) {
                i3 = Math.max(0, i3 - (i6 - i5));
            }
        }
        return paddingTop + i3;
    }

    /* renamed from: a */
    public final void m41652a(List<View> list, int i) {
        boolean z = ViewCompat.m39591r(this) == 1;
        int childCount = getChildCount();
        int a = GravityCompat.m39734a(i, ViewCompat.m39591r(this));
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f1399b == 0 && m41641d(childAt) && m41663a(layoutParams.f110a) == a) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f1399b == 0 && m41641d(childAt2) && m41663a(layoutParams2.f110a) == a) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: a */
    public final int m41663a(int i) {
        int r = ViewCompat.m39591r(this);
        int a = GravityCompat.m39734a(i, r) & 7;
        return (a == 1 || a == 3 || a == 5) ? a : r == 1 ? 5 : 3;
    }

    /* renamed from: a */
    public final int m41660a(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m39722b(marginLayoutParams) + MarginLayoutParamsCompat.m39724a(marginLayoutParams);
    }

    /* renamed from: a */
    public void m41664a() {
        for (int size = this.f1360E.size() - 1; size >= 0; size--) {
            addView(this.f1360E.get(size));
        }
        this.f1360E.clear();
    }

    /* renamed from: a */
    public void m41653a(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f1367L = callback;
        this.f1368M = callback2;
        ActionMenuView actionMenuView = this.f1371a;
        if (actionMenuView != null) {
            actionMenuView.m42134a(callback, callback2);
        }
    }
}
