package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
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
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.c.g;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.ViewCompat;
import androidx.core.view.h;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    private static final String d1 = "Toolbar";
    private int A0;
    int B0;
    private int C0;
    private int D0;
    private int E0;
    private int F0;
    private int G0;
    private x H0;
    private int I0;
    private int J0;
    private int K0;
    private CharSequence L0;
    private CharSequence M0;
    private ColorStateList N0;
    private ColorStateList O0;
    private boolean P0;
    private boolean Q0;
    private final ArrayList<View> R0;
    private final ArrayList<View> S0;
    private final int[] T0;
    e U0;
    private final ActionMenuView.d V0;
    private g0 W0;
    private ActionMenuPresenter X0;
    private d Y0;
    private m.a Z0;
    private f.a a1;
    private boolean b1;
    private final Runnable c1;
    private ActionMenuView o0;
    private TextView p0;
    private TextView q0;
    private ImageButton r0;
    private ImageView s0;
    private Drawable t0;
    private CharSequence u0;
    ImageButton v0;
    View w0;
    private Context x0;
    private int y0;
    private int z0;

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;
        boolean p0;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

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
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0);
            parcel.writeInt(this.p0 ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = parcel.readInt();
            this.p0 = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    class a implements ActionMenuView.d {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.d
        public boolean onMenuItemClick(MenuItem menuItem) {
            e eVar = Toolbar.this.U0;
            if (eVar != null) {
                return eVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.c();
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        return new g(getContext());
    }

    private void m() {
        if (this.H0 == null) {
            this.H0 = new x();
        }
    }

    private void n() {
        if (this.s0 == null) {
            this.s0 = new AppCompatImageView(getContext());
        }
    }

    private void o() {
        p();
        if (this.o0.m() == null) {
            f fVar = (f) this.o0.getMenu();
            if (this.Y0 == null) {
                this.Y0 = new d();
            }
            this.o0.setExpandedActionViewsExclusive(true);
            fVar.a(this.Y0, this.x0);
        }
    }

    private void p() {
        if (this.o0 == null) {
            this.o0 = new ActionMenuView(getContext());
            this.o0.setPopupTheme(this.y0);
            this.o0.setOnMenuItemClickListener(this.V0);
            this.o0.a(this.Z0, this.a1);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f42a = 8388613 | (this.B0 & 112);
            this.o0.setLayoutParams(generateDefaultLayoutParams);
            a((View) this.o0, false);
        }
    }

    private void q() {
        if (this.r0 == null) {
            this.r0 = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f42a = 8388611 | (this.B0 & 112);
            this.r0.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private void r() {
        removeCallbacks(this.c1);
        post(this.c1);
    }

    private boolean s() {
        if (!this.b1) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (d(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    public void a(int i, int i2, int i3, int i4) {
        this.D0 = i;
        this.F0 = i2;
        this.E0 = i3;
        this.G0 = i4;
        requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean b() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.o0) != null && actionMenuView.l();
    }

    public void c() {
        d dVar = this.Y0;
        i iVar = dVar == null ? null : dVar.p0;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public void d() {
        ActionMenuView actionMenuView = this.o0;
        if (actionMenuView != null) {
            actionMenuView.g();
        }
    }

    void e() {
        if (this.v0 == null) {
            this.v0 = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.v0.setImageDrawable(this.t0);
            this.v0.setContentDescription(this.u0);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f42a = 8388611 | (this.B0 & 112);
            generateDefaultLayoutParams.f198b = 2;
            this.v0.setLayoutParams(generateDefaultLayoutParams);
            this.v0.setOnClickListener(new c());
        }
    }

    public boolean f() {
        d dVar = this.Y0;
        return (dVar == null || dVar.p0 == null) ? false : true;
    }

    public boolean g() {
        ActionMenuView actionMenuView = this.o0;
        return actionMenuView != null && actionMenuView.i();
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.v0;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.v0;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        x xVar = this.H0;
        if (xVar != null) {
            return xVar.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.J0;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        x xVar = this.H0;
        if (xVar != null) {
            return xVar.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        x xVar = this.H0;
        if (xVar != null) {
            return xVar.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        x xVar = this.H0;
        if (xVar != null) {
            return xVar.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.I0;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        f m;
        ActionMenuView actionMenuView = this.o0;
        if ((actionMenuView == null || (m = actionMenuView.m()) == null || !m.hasVisibleItems()) ? false : true) {
            return Math.max(getContentInsetEnd(), Math.max(this.J0, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (ViewCompat.y(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (ViewCompat.y(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.I0, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.s0;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.s0;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        o();
        return this.o0.getMenu();
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.r0;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.r0;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.X0;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        o();
        return this.o0.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.x0;
    }

    public int getPopupTheme() {
        return this.y0;
    }

    public CharSequence getSubtitle() {
        return this.M0;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    final TextView getSubtitleTextView() {
        return this.q0;
    }

    public CharSequence getTitle() {
        return this.L0;
    }

    public int getTitleMarginBottom() {
        return this.G0;
    }

    public int getTitleMarginEnd() {
        return this.E0;
    }

    public int getTitleMarginStart() {
        return this.D0;
    }

    public int getTitleMarginTop() {
        return this.F0;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    final TextView getTitleTextView() {
        return this.p0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public o getWrapper() {
        if (this.W0 == null) {
            this.W0 = new g0(this, true);
        }
        return this.W0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean h() {
        ActionMenuView actionMenuView = this.o0;
        return actionMenuView != null && actionMenuView.j();
    }

    public boolean i() {
        ActionMenuView actionMenuView = this.o0;
        return actionMenuView != null && actionMenuView.k();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean j() {
        Layout layout;
        TextView textView = this.p0;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            if (layout.getEllipsisCount(i) > 0) {
                return true;
            }
        }
        return false;
    }

    void k() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((LayoutParams) childAt.getLayoutParams()).f198b == 2 || childAt == this.o0)) {
                removeViewAt(childCount);
                this.S0.add(childAt);
            }
        }
    }

    public boolean l() {
        ActionMenuView actionMenuView = this.o0;
        return actionMenuView != null && actionMenuView.n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.c1);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.Q0 = false;
        }
        if (!this.Q0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.Q0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.Q0 = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
    protected void onMeasure(int i, int i2) {
        char c2;
        char c3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr = this.T0;
        if (l0.a(this)) {
            c3 = 1;
            c2 = 0;
        } else {
            c3 = 0;
            c2 = 1;
        }
        if (d(this.r0)) {
            a(this.r0, i, 0, i2, 0, this.C0);
            i5 = this.r0.getMeasuredWidth() + a(this.r0);
            i4 = Math.max(0, this.r0.getMeasuredHeight() + b(this.r0));
            i3 = View.combineMeasuredStates(0, this.r0.getMeasuredState());
        } else {
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (d(this.v0)) {
            a(this.v0, i, 0, i2, 0, this.C0);
            i5 = this.v0.getMeasuredWidth() + a(this.v0);
            i4 = Math.max(i4, this.v0.getMeasuredHeight() + b(this.v0));
            i3 = View.combineMeasuredStates(i3, this.v0.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i5);
        iArr[c3] = Math.max(0, currentContentInsetStart - i5);
        if (d(this.o0)) {
            a(this.o0, i, max, i2, 0, this.C0);
            i6 = this.o0.getMeasuredWidth() + a(this.o0);
            i4 = Math.max(i4, this.o0.getMeasuredHeight() + b(this.o0));
            i3 = View.combineMeasuredStates(i3, this.o0.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c2] = Math.max(0, currentContentInsetEnd - i6);
        if (d(this.w0)) {
            max2 += a(this.w0, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.w0.getMeasuredHeight() + b(this.w0));
            i3 = View.combineMeasuredStates(i3, this.w0.getMeasuredState());
        }
        if (d(this.s0)) {
            max2 += a(this.s0, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.s0.getMeasuredHeight() + b(this.s0));
            i3 = View.combineMeasuredStates(i3, this.s0.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (((LayoutParams) childAt.getLayoutParams()).f198b == 0 && d(childAt)) {
                max2 += a(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, childAt.getMeasuredHeight() + b(childAt));
                i3 = View.combineMeasuredStates(i3, childAt.getMeasuredState());
            }
        }
        int i11 = this.F0 + this.G0;
        int i12 = this.D0 + this.E0;
        if (d(this.p0)) {
            a(this.p0, i, max2 + i12, i2, i11, iArr);
            i8 = this.p0.getMeasuredWidth() + a(this.p0);
            i7 = this.p0.getMeasuredHeight() + b(this.p0);
            i9 = View.combineMeasuredStates(i3, this.p0.getMeasuredState());
        } else {
            i9 = i3;
            i8 = 0;
            i7 = 0;
        }
        if (d(this.q0)) {
            i8 = Math.max(i8, a(this.q0, i, max2 + i12, i2, i7 + i11, iArr));
            i7 += this.q0.getMeasuredHeight() + b(this.q0);
            i9 = View.combineMeasuredStates(i9, this.q0.getMeasuredState());
        }
        int max3 = Math.max(i4, i7);
        int paddingLeft = max2 + i8 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, i9 << 16);
        if (s()) {
            resolveSizeAndState2 = 0;
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ActionMenuView actionMenuView = this.o0;
        f m = actionMenuView != null ? actionMenuView.m() : null;
        int i = savedState.o0;
        if (!(i == 0 || this.Y0 == null || m == null || (findItem = m.findItem(i)) == null)) {
            findItem.expandActionView();
        }
        if (savedState.p0) {
            r();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m();
        x xVar = this.H0;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        xVar.a(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        d dVar = this.Y0;
        if (!(dVar == null || (iVar = dVar.p0) == null)) {
            savedState.o0 = iVar.getItemId();
        }
        savedState.p0 = i();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.P0 = false;
        }
        if (!this.P0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.P0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.P0 = false;
        }
        return true;
    }

    public void setCollapseContentDescription(@StringRes int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(@DrawableRes int i) {
        setCollapseIcon(androidx.appcompat.a.a.a.c(getContext(), i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setCollapsible(boolean z) {
        this.b1 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.J0) {
            this.J0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.I0) {
            this.I0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(@DrawableRes int i) {
        setLogo(androidx.appcompat.a.a.a.c(getContext(), i));
    }

    public void setLogoDescription(@StringRes int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(@StringRes int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(@DrawableRes int i) {
        setNavigationIcon(androidx.appcompat.a.a.a.c(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        q();
        this.r0.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.U0 = eVar;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        o();
        this.o0.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@StyleRes int i) {
        if (this.y0 != i) {
            this.y0 = i;
            if (i == 0) {
                this.x0 = getContext();
            } else {
                this.x0 = new ContextThemeWrapper(getContext(), i);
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
        this.G0 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.E0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.D0 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.F0 = i;
        requestLayout();
    }

    public void setTitleTextColor(@ColorInt int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ActionBar.LayoutParams {

        /* renamed from: c  reason: collision with root package name */
        static final int f196c = 0;

        /* renamed from: d  reason: collision with root package name */
        static final int f197d = 1;
        static final int e = 2;

        /* renamed from: b  reason: collision with root package name */
        int f198b;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f198b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f198b = 0;
            this.f42a = 8388627;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.f198b = 0;
            this.f42a = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f198b = 0;
            this.f198b = layoutParams.f198b;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f198b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f198b = 0;
            a(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f198b = 0;
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public void b(Context context, @StyleRes int i) {
        this.z0 = i;
        TextView textView = this.p0;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            e();
        }
        ImageButton imageButton = this.v0;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            e();
            this.v0.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.v0;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.t0);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            n();
            if (!c(this.s0)) {
                a((View) this.s0, true);
            }
        } else {
            ImageView imageView = this.s0;
            if (imageView != null && c(imageView)) {
                removeView(this.s0);
                this.S0.remove(this.s0);
            }
        }
        ImageView imageView2 = this.s0;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            n();
        }
        ImageView imageView = this.s0;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            q();
        }
        ImageButton imageButton = this.r0;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            q();
            if (!c(this.r0)) {
                a((View) this.r0, true);
            }
        } else {
            ImageButton imageButton = this.r0;
            if (imageButton != null && c(imageButton)) {
                removeView(this.r0);
                this.S0.remove(this.r0);
            }
        }
        ImageButton imageButton2 = this.r0;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.q0 == null) {
                Context context = getContext();
                this.q0 = new AppCompatTextView(context);
                this.q0.setSingleLine();
                this.q0.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.A0;
                if (i != 0) {
                    this.q0.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.O0;
                if (colorStateList != null) {
                    this.q0.setTextColor(colorStateList);
                }
            }
            if (!c(this.q0)) {
                a((View) this.q0, true);
            }
        } else {
            TextView textView = this.q0;
            if (textView != null && c(textView)) {
                removeView(this.q0);
                this.S0.remove(this.q0);
            }
        }
        TextView textView2 = this.q0;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.M0 = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.O0 = colorStateList;
        TextView textView = this.q0;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.p0 == null) {
                Context context = getContext();
                this.p0 = new AppCompatTextView(context);
                this.p0.setSingleLine();
                this.p0.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.z0;
                if (i != 0) {
                    this.p0.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.N0;
                if (colorStateList != null) {
                    this.p0.setTextColor(colorStateList);
                }
            }
            if (!c(this.p0)) {
                a((View) this.p0, true);
            }
        } else {
            TextView textView = this.p0;
            if (textView != null && c(textView)) {
                removeView(this.p0);
                this.S0.remove(this.p0);
            }
        }
        TextView textView2 = this.p0;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.L0 = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.N0 = colorStateList;
        TextView textView = this.p0;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements m {
        f o0;
        i p0;

        d() {
        }

        @Override // androidx.appcompat.view.menu.m
        public int a() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.m
        public n a(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.m
        public void a(Context context, f fVar) {
            i iVar;
            f fVar2 = this.o0;
            if (!(fVar2 == null || (iVar = this.p0) == null)) {
                fVar2.a(iVar);
            }
            this.o0 = fVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public void a(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.m
        public void a(f fVar, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.m
        public void a(m.a aVar) {
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean a(r rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean b(f fVar, i iVar) {
            Toolbar.this.e();
            ViewParent parent = Toolbar.this.v0.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.v0);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.v0);
            }
            Toolbar.this.w0 = iVar.getActionView();
            this.p0 = iVar;
            ViewParent parent2 = Toolbar.this.w0.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.w0);
                }
                LayoutParams generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f42a = 8388611 | (toolbar4.B0 & 112);
                generateDefaultLayoutParams.f198b = 2;
                toolbar4.w0.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.w0);
            }
            Toolbar.this.k();
            Toolbar.this.requestLayout();
            iVar.a(true);
            View view = Toolbar.this.w0;
            if (view instanceof androidx.appcompat.c.c) {
                ((androidx.appcompat.c.c) view).c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public Parcelable c() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public void a(boolean z) {
            if (this.p0 != null) {
                f fVar = this.o0;
                boolean z2 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.o0.getItem(i) == this.p0) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!z2) {
                    a(this.o0, this.p0);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean a(f fVar, i iVar) {
            View view = Toolbar.this.w0;
            if (view instanceof androidx.appcompat.c.c) {
                ((androidx.appcompat.c.c) view).d();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.w0);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.v0);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.w0 = null;
            toolbar3.a();
            this.p0 = null;
            Toolbar.this.requestLayout();
            iVar.a(false);
            return true;
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.K0 = 8388627;
        this.R0 = new ArrayList<>();
        this.S0 = new ArrayList<>();
        this.T0 = new int[2];
        this.V0 = new a();
        this.c1 = new b();
        f0 a2 = f0.a(getContext(), attributeSet, R.styleable.Toolbar, i, 0);
        ViewCompat.a(this, context, R.styleable.Toolbar, attributeSet, a2.e(), i, 0);
        this.z0 = a2.g(R.styleable.Toolbar_titleTextAppearance, 0);
        this.A0 = a2.g(R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.K0 = a2.e(R.styleable.Toolbar_android_gravity, this.K0);
        this.B0 = a2.e(R.styleable.Toolbar_buttonGravity, 48);
        int b2 = a2.b(R.styleable.Toolbar_titleMargin, 0);
        b2 = a2.j(R.styleable.Toolbar_titleMargins) ? a2.b(R.styleable.Toolbar_titleMargins, b2) : b2;
        this.G0 = b2;
        this.F0 = b2;
        this.E0 = b2;
        this.D0 = b2;
        int b3 = a2.b(R.styleable.Toolbar_titleMarginStart, -1);
        if (b3 >= 0) {
            this.D0 = b3;
        }
        int b4 = a2.b(R.styleable.Toolbar_titleMarginEnd, -1);
        if (b4 >= 0) {
            this.E0 = b4;
        }
        int b5 = a2.b(R.styleable.Toolbar_titleMarginTop, -1);
        if (b5 >= 0) {
            this.F0 = b5;
        }
        int b6 = a2.b(R.styleable.Toolbar_titleMarginBottom, -1);
        if (b6 >= 0) {
            this.G0 = b6;
        }
        this.C0 = a2.c(R.styleable.Toolbar_maxButtonHeight, -1);
        int b7 = a2.b(R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int b8 = a2.b(R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int c2 = a2.c(R.styleable.Toolbar_contentInsetLeft, 0);
        int c3 = a2.c(R.styleable.Toolbar_contentInsetRight, 0);
        m();
        this.H0.a(c2, c3);
        if (!(b7 == Integer.MIN_VALUE && b8 == Integer.MIN_VALUE)) {
            this.H0.b(b7, b8);
        }
        this.I0 = a2.b(R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.J0 = a2.b(R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.t0 = a2.b(R.styleable.Toolbar_collapseIcon);
        this.u0 = a2.g(R.styleable.Toolbar_collapseContentDescription);
        CharSequence g = a2.g(R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(g)) {
            setTitle(g);
        }
        CharSequence g2 = a2.g(R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(g2)) {
            setSubtitle(g2);
        }
        this.x0 = getContext();
        setPopupTheme(a2.g(R.styleable.Toolbar_popupTheme, 0));
        Drawable b9 = a2.b(R.styleable.Toolbar_navigationIcon);
        if (b9 != null) {
            setNavigationIcon(b9);
        }
        CharSequence g3 = a2.g(R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(g3)) {
            setNavigationContentDescription(g3);
        }
        Drawable b10 = a2.b(R.styleable.Toolbar_logo);
        if (b10 != null) {
            setLogo(b10);
        }
        CharSequence g4 = a2.g(R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(g4)) {
            setLogoDescription(g4);
        }
        if (a2.j(R.styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(a2.a(R.styleable.Toolbar_titleTextColor));
        }
        if (a2.j(R.styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(a2.a(R.styleable.Toolbar_subtitleTextColor));
        }
        if (a2.j(R.styleable.Toolbar_menu)) {
            a(a2.g(R.styleable.Toolbar_menu, 0));
        }
        a2.g();
    }

    private boolean d(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    private int c(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.K0 & 112;
    }

    /* JADX INFO: Access modifiers changed from: protected */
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

    private boolean c(View view) {
        return view.getParent() == this || this.S0.contains(view);
    }

    public void b(int i, int i2) {
        m();
        this.H0.b(i, i2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(f fVar, ActionMenuPresenter actionMenuPresenter) {
        if (fVar != null || this.o0 != null) {
            p();
            f m = this.o0.m();
            if (m != fVar) {
                if (m != null) {
                    m.b(this.X0);
                    m.b(this.Y0);
                }
                if (this.Y0 == null) {
                    this.Y0 = new d();
                }
                actionMenuPresenter.c(true);
                if (fVar != null) {
                    fVar.a(actionMenuPresenter, this.x0);
                    fVar.a(this.Y0, this.x0);
                } else {
                    actionMenuPresenter.a(this.x0, (f) null);
                    this.Y0.a(this.x0, (f) null);
                    actionMenuPresenter.a(true);
                    this.Y0.a(true);
                }
                this.o0.setPopupTheme(this.y0);
                this.o0.setPresenter(actionMenuPresenter);
                this.X0 = actionMenuPresenter;
            }
        }
    }

    private int b(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int a2 = a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, a2, max, view.getMeasuredHeight() + a2);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int b(int i) {
        int y = ViewCompat.y(this);
        int a2 = h.a(i, y) & 7;
        return (a2 == 1 || a2 == 3 || a2 == 5) ? a2 : y == 1 ? 5 : 3;
    }

    private int b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public void a(Context context, @StyleRes int i) {
        this.A0 = i;
        TextView textView = this.q0;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void a(@MenuRes int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public void a(int i, int i2) {
        m();
        this.H0.a(i, i2);
    }

    private void a(View view, boolean z) {
        LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams2)) {
            layoutParams = generateLayoutParams(layoutParams2);
        } else {
            layoutParams = (LayoutParams) layoutParams2;
        }
        layoutParams.f198b = 1;
        if (!z || this.w0 == null) {
            addView(view, layoutParams);
            return;
        }
        view.setLayoutParams(layoutParams);
        this.S0.add(view);
    }

    private void a(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private int a(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private int a(List<View> list, int[] iArr) {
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

    private int a(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int a2 = a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, a2, max + measuredWidth, view.getMeasuredHeight() + a2);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    private int a(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int c2 = c(layoutParams.f42a);
        if (c2 == 48) {
            return getPaddingTop() - i2;
        }
        if (c2 == 80) {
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

    private void a(List<View> list, int i) {
        boolean z = ViewCompat.y(this) == 1;
        int childCount = getChildCount();
        int a2 = h.a(i, ViewCompat.y(this));
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f198b == 0 && d(childAt) && b(layoutParams.f42a) == a2) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f198b == 0 && d(childAt2) && b(layoutParams2.f42a) == a2) {
                list.add(childAt2);
            }
        }
    }

    private int a(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.m.c(marginLayoutParams) + androidx.core.view.m.b(marginLayoutParams);
    }

    void a() {
        for (int size = this.S0.size() - 1; size >= 0; size--) {
            addView(this.S0.get(size));
        }
        this.S0.clear();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(m.a aVar, f.a aVar2) {
        this.Z0 = aVar;
        this.a1 = aVar2;
        ActionMenuView actionMenuView = this.o0;
        if (actionMenuView != null) {
            actionMenuView.a(aVar, aVar2);
        }
    }
}
