package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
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

import com.qq.ssw6.R;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p302j.ActionBar;
import tencent.p333k.AppCompatResources;
import tencent.p426n.CollapsibleActionView;
import tencent.p426n.SupportMenuInflater;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuPresenter;
import tencent.p457o.SubMenuBuilder;
import tencent.p458o0.ViewCompat;
import tencent.p488p.ActionMenuPresenter;
import tencent.p488p.C4239m0;
import tencent.p488p.DecorToolbar;
import tencent.p488p.RtlSpacingHelper;
import tencent.p488p.TintTypedArray;
import tencent.p613t0.AbsSavedState;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    public ColorStateList f451A;

    /* renamed from: B */
    public boolean f452B;

    /* renamed from: C */
    public boolean f453C;

    /* renamed from: D */
    public final ArrayList<View> f454D;

    /* renamed from: O */
    public final ArrayList<View> f455O;

    /* renamed from: P */
    public final int[] f456P;

    /* renamed from: Q */
    public AbstractC0083f f457Q;

    /* renamed from: R */
    public final ActionMenuView.AbstractC0036e f458R;

    /* renamed from: S */
    public C4239m0 f459S;

    /* renamed from: T */
    public ActionMenuPresenter f460T;

    /* renamed from: U */
    public C0081d f461U;

    /* renamed from: V */
    public MenuPresenter.AbstractC3581a f462V;

    /* renamed from: W */
    public MenuBuilder.AbstractC3572a f463W;

    /* renamed from: a */
    public ActionMenuView f464a;

    /* renamed from: a0 */
    public boolean f465a0;

    /* renamed from: b */
    public TextView f466b;

    /* renamed from: b0 */
    public final Runnable f467b0;

    /* renamed from: c */
    public TextView f468c;

    /* renamed from: d */
    public ImageButton f469d;

    /* renamed from: e */
    public ImageView f470e;

    /* renamed from: f */
    public Drawable f471f;

    /* renamed from: g */
    public CharSequence f472g;

    /* renamed from: h */
    public ImageButton f473h;

    /* renamed from: i */
    public View f474i;

    /* renamed from: j */
    public Context f475j;

    /* renamed from: k */
    public int f476k;

    /* renamed from: l */
    public int f477l;

    /* renamed from: m */
    public int f478m;

    /* renamed from: n */
    public int f479n;

    /* renamed from: o */
    public int f480o;

    /* renamed from: p */
    public int f481p;

    /* renamed from: q */
    public int f482q;

    /* renamed from: r */
    public int f483r;

    /* renamed from: s */
    public int f484s;

    /* renamed from: t */
    public RtlSpacingHelper f485t;

    /* renamed from: u */
    public int f486u;

    /* renamed from: v */
    public int f487v;

    /* renamed from: w */
    public int f488w;

    /* renamed from: x */
    public CharSequence f489x;

    /* renamed from: y */
    public CharSequence f490y;

    /* renamed from: z */
    public ColorStateList f491z;

    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    /* loaded from: classes.dex */
    public class C0078a implements ActionMenuView.AbstractC0036e {
        public C0078a() {
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    /* loaded from: classes.dex */
    public class RunnableC0079b implements Runnable {
        public RunnableC0079b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m12437v();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0080c implements View.OnClickListener {
        public View$OnClickListenerC0080c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0081d dVar = Toolbar.this.f461U;
            MenuItemImpl iVar = dVar == null ? null : dVar.f493b;
            if (iVar != null) {
                iVar.collapseActionView();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$d */
    /* loaded from: classes.dex */
    public class C0081d implements MenuPresenter {

        /* renamed from: a */
        public MenuBuilder f492a;

        /* renamed from: b */
        public MenuItemImpl f493b;

        public C0081d() {
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: a */
        public void mo5232a(MenuBuilder gVar, boolean z) {
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: b */
        public void mo5231b(Context context, MenuBuilder gVar) {
            MenuItemImpl iVar;
            MenuBuilder gVar2 = this.f492a;
            if (!(gVar2 == null || (iVar = this.f493b) == null)) {
                gVar2.mo6614d(iVar);
            }
            this.f492a = gVar;
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: c */
        public void mo5230c(Parcelable parcelable) {
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: d */
        public boolean mo5229d(SubMenuBuilder rVar) {
            return false;
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: f */
        public void mo5227f(boolean z) {
            if (this.f493b != null) {
                MenuBuilder gVar = this.f492a;
                boolean z2 = false;
                if (gVar != null) {
                    int size = gVar.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.f492a.getItem(i) == this.f493b) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!z2) {
                    mo6627i(this.f492a, this.f493b);
                }
            }
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: g */
        public boolean mo5226g() {
            return false;
        }

        @Override // tencent.p457o.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: h */
        public Parcelable mo5225h() {
            return null;
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: i */
        public boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar) {
            View view = Toolbar.this.f474i;
            if (view instanceof CollapsibleActionView) {
                ((CollapsibleActionView) view).mo6636e();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f474i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f473h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f474i = null;
            int size = toolbar3.f455O.size();
            while (true) {
                size--;
                if (size >= 0) {
                    toolbar3.addView(toolbar3.f455O.get(size));
                } else {
                    toolbar3.f455O.clear();
                    this.f493b = null;
                    Toolbar.this.requestLayout();
                    iVar.f15155C = false;
                    iVar.f15170n.mo6664q(false);
                    return true;
                }
            }
        }

        @Override // tencent.p457o.MenuPresenter
        /* renamed from: j */
        public boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar) {
            Toolbar.this.m12456c();
            ViewParent parent = Toolbar.this.f473h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f473h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f473h);
            }
            Toolbar.this.f474i = iVar.getActionView();
            this.f493b = iVar;
            ViewParent parent2 = Toolbar.this.f474i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f474i);
                }
                C0082e h = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                h.f11002a = 8388611 | (toolbar4.f479n & UMErrorCode.E_UM_BE_DEFLATE_FAILED);
                h.f494b = 2;
                toolbar4.f474i.setLayoutParams(h);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f474i);
            }
            Toolbar toolbar6 = Toolbar.this;
            int childCount = toolbar6.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar6.getChildAt(childCount);
                if (!(((C0082e) childAt.getLayoutParams()).f494b == 2 || childAt == toolbar6.f464a)) {
                    toolbar6.removeViewAt(childCount);
                    toolbar6.f455O.add(childAt);
                }
            }
            Toolbar.this.requestLayout();
            iVar.f15155C = true;
            iVar.f15170n.mo6664q(false);
            View view = Toolbar.this.f474i;
            if (view instanceof CollapsibleActionView) {
                ((CollapsibleActionView) view).mo6637c();
            }
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$f */
    /* loaded from: classes.dex */
    public interface AbstractC0083f {
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    /* renamed from: a */
    public final void m12458a(List<View> list, int i) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                C0082e eVar = (C0082e) childAt.getLayoutParams();
                if (eVar.f494b == 0 && m12438u(childAt) && m12449j(eVar.f11002a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            C0082e eVar2 = (C0082e) childAt2.getLayoutParams();
            if (eVar2.f494b == 0 && m12438u(childAt2) && m12449j(eVar2.f11002a) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: b */
    public final void m12457b(View view, boolean z) {
        C0082e eVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVar = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams)) {
            eVar = generateLayoutParams(layoutParams);
        } else {
            eVar = (C0082e) layoutParams;
        }
        eVar.f494b = 1;
        if (!z || this.f474i == null) {
            addView(view, eVar);
            return;
        }
        view.setLayoutParams(eVar);
        this.f455O.add(view);
    }

    /* renamed from: c */
    public void m12456c() {
        if (this.f473h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f473h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f471f);
            this.f473h.setContentDescription(this.f472g);
            C0082e h = generateDefaultLayoutParams();
            h.f11002a = 8388611 | (this.f479n & UMErrorCode.E_UM_BE_DEFLATE_FAILED);
            h.f494b = 2;
            this.f473h.setLayoutParams(h);
            this.f473h.setOnClickListener(new View$OnClickListenerC0080c());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0082e);
    }

    /* renamed from: d */
    public final void m12455d() {
        if (this.f485t == null) {
            this.f485t = new RtlSpacingHelper();
        }
    }

    /* renamed from: e */
    public final void m12454e() {
        m12453f();
        ActionMenuView actionMenuView = this.f464a;
        if (actionMenuView.f207p == null) {
            MenuBuilder gVar = (MenuBuilder) actionMenuView.getMenu();
            if (this.f461U == null) {
                this.f461U = new C0081d();
            }
            this.f464a.setExpandedActionViewsExclusive(true);
            gVar.m6671b(this.f461U, this.f475j);
        }
    }

    /* renamed from: f */
    public final void m12453f() {
        if (this.f464a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f464a = actionMenuView;
            actionMenuView.setPopupTheme(this.f476k);
            this.f464a.setOnMenuItemClickListener(this.f458R);
            ActionMenuView actionMenuView2 = this.f464a;
            MenuPresenter.AbstractC3581a aVar = this.f462V;
            MenuBuilder.AbstractC3572a aVar2 = this.f463W;
            actionMenuView2.f212u = aVar;
            actionMenuView2.f213v = aVar2;
            C0082e h = generateDefaultLayoutParams();
            h.f11002a = 8388613 | (this.f479n & UMErrorCode.E_UM_BE_DEFLATE_FAILED);
            this.f464a.setLayoutParams(h);
            m12457b(this.f464a, false);
        }
    }

    /* renamed from: g */
    public final void m12452g() {
        if (this.f469d == null) {
            this.f469d = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            C0082e h = generateDefaultLayoutParams();
            h.f11002a = 8388611 | (this.f479n & UMErrorCode.E_UM_BE_DEFLATE_FAILED);
            this.f469d.setLayoutParams(h);
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f473h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f473h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper c0Var = this.f485t;
        if (c0Var != null) {
            return c0Var.f16668g ? c0Var.f16662a : c0Var.f16663b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f487v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper c0Var = this.f485t;
        if (c0Var != null) {
            return c0Var.f16662a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper c0Var = this.f485t;
        if (c0Var != null) {
            return c0Var.f16663b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        RtlSpacingHelper c0Var = this.f485t;
        if (c0Var != null) {
            return c0Var.f16668g ? c0Var.f16663b : c0Var.f16662a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f486u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuBuilder gVar;
        ActionMenuView actionMenuView = this.f464a;
        if ((actionMenuView == null || (gVar = actionMenuView.f207p) == null || !gVar.hasVisibleItems()) ? false : true) {
            return Math.max(getContentInsetEnd(), Math.max(this.f487v, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f486u, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f470e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f470e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m12454e();
        return this.f464a.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f469d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f469d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f460T;
    }

    public Drawable getOverflowIcon() {
        m12454e();
        return this.f464a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f475j;
    }

    public int getPopupTheme() {
        return this.f476k;
    }

    public CharSequence getSubtitle() {
        return this.f490y;
    }

    public final TextView getSubtitleTextView() {
        return this.f468c;
    }

    public CharSequence getTitle() {
        return this.f489x;
    }

    public int getTitleMarginBottom() {
        return this.f484s;
    }

    public int getTitleMarginEnd() {
        return this.f482q;
    }

    public int getTitleMarginStart() {
        return this.f481p;
    }

    public int getTitleMarginTop() {
        return this.f483r;
    }

    public final TextView getTitleTextView() {
        return this.f466b;
    }

    public DecorToolbar getWrapper() {
        if (this.f459S == null) {
            this.f459S = new C4239m0(this, true);
        }
        return this.f459S;
    }

    /* renamed from: h */
    public C0082e generateDefaultLayoutParams() {
        return new C0082e(-2, -2);
    }

    /* renamed from: i */
    public C0082e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0082e) {
            return new C0082e((C0082e) layoutParams);
        }
        if (layoutParams instanceof ActionBar.C2496a) {
            return new C0082e((ActionBar.C2496a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0082e((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0082e(layoutParams);
    }

    /* renamed from: j */
    public final int m12449j(int i) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    /* renamed from: k */
    public final int m12448k(View view, int i) {
        C0082e eVar = (C0082e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = eVar.f11002a & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (!(i3 == 16 || i3 == 48 || i3 == 80)) {
            i3 = this.f488w & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    /* renamed from: l */
    public final int m12447l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    /* renamed from: m */
    public final int m12446m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: n */
    public void m12445n(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    /* renamed from: o */
    public final boolean m12444o(View view) {
        return view.getParent() == this || this.f455O.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f467b0);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f453C = false;
        }
        if (!this.f453C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f453C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f453C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02a1 A[LOOP:0: B:103:0x029f->B:104:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c3 A[LOOP:1: B:106:0x02c1->B:107:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e8 A[LOOP:2: B:109:0x02e6->B:110:0x02e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x033d A[LOOP:3: B:117:0x033b->B:118:0x033d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0227  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0297  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C0084g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0084g gVar = (C0084g) parcelable;
        super.onRestoreInstanceState(gVar.f20428a);
        ActionMenuView actionMenuView = this.f464a;
        MenuBuilder gVar2 = actionMenuView != null ? actionMenuView.f207p : null;
        int i = gVar.f495c;
        if (!(i == 0 || this.f461U == null || gVar2 == null || (findItem = gVar2.findItem(i)) == null)) {
            findItem.expandActionView();
        }
        if (gVar.f496d) {
            removeCallbacks(this.f467b0);
            post(this.f467b0);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        m12455d();
        RtlSpacingHelper c0Var = this.f485t;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        if (z != c0Var.f16668g) {
            c0Var.f16668g = z;
            if (!c0Var.f16669h) {
                c0Var.f16662a = c0Var.f16666e;
                c0Var.f16663b = c0Var.f16667f;
            } else if (z) {
                int i2 = c0Var.f16665d;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = c0Var.f16666e;
                }
                c0Var.f16662a = i2;
                int i3 = c0Var.f16664c;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = c0Var.f16667f;
                }
                c0Var.f16663b = i3;
            } else {
                int i4 = c0Var.f16664c;
                if (i4 == Integer.MIN_VALUE) {
                    i4 = c0Var.f16666e;
                }
                c0Var.f16662a = i4;
                int i5 = c0Var.f16665d;
                if (i5 == Integer.MIN_VALUE) {
                    i5 = c0Var.f16667f;
                }
                c0Var.f16663b = i5;
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        MenuItemImpl iVar;
        C0084g gVar = new C0084g(super.onSaveInstanceState());
        C0081d dVar = this.f461U;
        if (!(dVar == null || (iVar = dVar.f493b) == null)) {
            gVar.f495c = iVar.f15157a;
        }
        gVar.f496d = m12443p();
        return gVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f452B = false;
        }
        if (!this.f452B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f452B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f452B = false;
        }
        return true;
    }

    /* renamed from: p */
    public boolean m12443p() {
        ActionMenuView actionMenuView = this.f464a;
        if (actionMenuView != null) {
            ActionMenuPresenter cVar = actionMenuView.f211t;
            if (cVar != null && cVar.m5221o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public final int m12442q(View view, int i, int[] iArr, int i2) {
        C0082e eVar = (C0082e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int k = m12448k(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, k, max + measuredWidth, view.getMeasuredHeight() + k);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + max;
    }

    /* renamed from: r */
    public final int m12441r(View view, int i, int[] iArr, int i2) {
        C0082e eVar = (C0082e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int k = m12448k(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, k, max, view.getMeasuredHeight() + k);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    /* renamed from: s */
    public final int m12440s(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(AppCompatResources.m7561a(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.f465a0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f487v) {
            this.f487v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f486u) {
            this.f486u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(AppCompatResources.m7561a(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(AppCompatResources.m7561a(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m12452g();
        this.f469d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(AbstractC0083f fVar) {
        this.f457Q = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        m12454e();
        this.f464a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f476k != i) {
            this.f476k = i;
            if (i == 0) {
                this.f475j = getContext();
            } else {
                this.f475j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f484s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f482q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f481p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f483r = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* renamed from: t */
    public final void m12439t(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: u */
    public final boolean m12438u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: v */
    public boolean m12437v() {
        ActionMenuView actionMenuView = this.f464a;
        if (actionMenuView != null) {
            ActionMenuPresenter cVar = actionMenuView.f211t;
            if (cVar != null && cVar.m5220p()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$e */
    /* loaded from: classes.dex */
    public static class C0082e extends ActionBar.C2496a {

        /* renamed from: b */
        public int f494b;

        public C0082e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f494b = 0;
        }

        public C0082e(int i, int i2) {
            super(i, i2);
            this.f494b = 0;
            this.f11002a = 8388627;
        }

        public C0082e(C0082e eVar) {
            super((ActionBar.C2496a) eVar);
            this.f494b = 0;
            this.f494b = eVar.f494b;
        }

        public C0082e(ActionBar.C2496a aVar) {
            super(aVar);
            this.f494b = 0;
        }

        public C0082e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f494b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C0082e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f494b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0082e(getContext(), attributeSet);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m12456c();
        }
        ImageButton imageButton = this.f473h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m12456c();
            this.f473h.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f473h;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f471f);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f470e == null) {
                this.f470e = new AppCompatImageView(getContext());
            }
            if (!m12444o(this.f470e)) {
                m12457b(this.f470e, true);
            }
        } else {
            ImageView imageView = this.f470e;
            if (imageView != null && m12444o(imageView)) {
                removeView(this.f470e);
                this.f455O.remove(this.f470e);
            }
        }
        ImageView imageView2 = this.f470e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f470e == null) {
            this.f470e = new AppCompatImageView(getContext());
        }
        ImageView imageView = this.f470e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m12452g();
        }
        ImageButton imageButton = this.f469d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m12452g();
            if (!m12444o(this.f469d)) {
                m12457b(this.f469d, true);
            }
        } else {
            ImageButton imageButton = this.f469d;
            if (imageButton != null && m12444o(imageButton)) {
                removeView(this.f469d);
                this.f455O.remove(this.f469d);
            }
        }
        ImageButton imageButton2 = this.f469d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f468c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f468c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f468c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f478m;
                if (i != 0) {
                    this.f468c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f451A;
                if (colorStateList != null) {
                    this.f468c.setTextColor(colorStateList);
                }
            }
            if (!m12444o(this.f468c)) {
                m12457b(this.f468c, true);
            }
        } else {
            TextView textView = this.f468c;
            if (textView != null && m12444o(textView)) {
                removeView(this.f468c);
                this.f455O.remove(this.f468c);
            }
        }
        TextView textView2 = this.f468c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f490y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f451A = colorStateList;
        TextView textView = this.f468c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f466b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f466b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f466b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f477l;
                if (i != 0) {
                    this.f466b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f491z;
                if (colorStateList != null) {
                    this.f466b.setTextColor(colorStateList);
                }
            }
            if (!m12444o(this.f466b)) {
                m12457b(this.f466b, true);
            }
        } else {
            TextView textView = this.f466b;
            if (textView != null && m12444o(textView)) {
                removeView(this.f466b);
                this.f455O.remove(this.f466b);
            }
        }
        TextView textView2 = this.f466b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f489x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f491z = colorStateList;
        TextView textView = this.f466b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$g */
    /* loaded from: classes.dex */
    public static class C0084g extends AbsSavedState {
        public static final Parcelable.Creator<C0084g> CREATOR = new C0085a();

        /* renamed from: c */
        public int f495c;

        /* renamed from: d */
        public boolean f496d;

        /* renamed from: androidx.appcompat.widget.Toolbar$g$a */
        /* loaded from: classes.dex */
        public class C0085a implements Parcelable.ClassLoaderCreator<C0084g> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0084g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0084g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0084g[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0084g(parcel, null);
            }
        }

        public C0084g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f495c = parcel.readInt();
            this.f496d = parcel.readInt() != 0;
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f495c);
            parcel.writeInt(this.f496d ? 1 : 0);
        }

        public C0084g(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f488w = 8388627;
        this.f454D = new ArrayList<>();
        this.f455O = new ArrayList<>();
        this.f456P = new int[2];
        this.f458R = new C0078a();
        this.f467b0 = new RunnableC0079b();
        Context context2 = getContext();
        int[] iArr = C2348b.f10464y;
        TintTypedArray r = TintTypedArray.m5157r(context2, attributeSet, iArr, i, 0);
        ViewCompat.m6523p(this, context, iArr, attributeSet, r.f16731b, i, 0);
        this.f477l = r.m5162m(28, 0);
        this.f478m = r.m5162m(19, 0);
        this.f488w = r.m5164k(0, this.f488w);
        this.f479n = r.m5164k(2, 48);
        int e = r.m5170e(22, 0);
        e = r.m5159p(27) ? r.m5170e(27, e) : e;
        this.f484s = e;
        this.f483r = e;
        this.f482q = e;
        this.f481p = e;
        int e2 = r.m5170e(25, -1);
        if (e2 >= 0) {
            this.f481p = e2;
        }
        int e3 = r.m5170e(24, -1);
        if (e3 >= 0) {
            this.f482q = e3;
        }
        int e4 = r.m5170e(26, -1);
        if (e4 >= 0) {
            this.f483r = e4;
        }
        int e5 = r.m5170e(23, -1);
        if (e5 >= 0) {
            this.f484s = e5;
        }
        this.f480o = r.m5169f(13, -1);
        int e6 = r.m5170e(9, Integer.MIN_VALUE);
        int e7 = r.m5170e(5, Integer.MIN_VALUE);
        int f = r.m5169f(7, 0);
        int f2 = r.m5169f(8, 0);
        m12455d();
        RtlSpacingHelper c0Var = this.f485t;
        c0Var.f16669h = false;
        if (f != Integer.MIN_VALUE) {
            c0Var.f16666e = f;
            c0Var.f16662a = f;
        }
        if (f2 != Integer.MIN_VALUE) {
            c0Var.f16667f = f2;
            c0Var.f16663b = f2;
        }
        if (!(e6 == Integer.MIN_VALUE && e7 == Integer.MIN_VALUE)) {
            c0Var.m5214a(e6, e7);
        }
        this.f486u = r.m5170e(10, Integer.MIN_VALUE);
        this.f487v = r.m5170e(6, Integer.MIN_VALUE);
        this.f471f = r.m5168g(4);
        this.f472g = r.m5160o(3);
        CharSequence o = r.m5160o(21);
        if (!TextUtils.isEmpty(o)) {
            setTitle(o);
        }
        CharSequence o2 = r.m5160o(18);
        if (!TextUtils.isEmpty(o2)) {
            setSubtitle(o2);
        }
        this.f475j = getContext();
        setPopupTheme(r.m5162m(17, 0));
        Drawable g = r.m5168g(16);
        if (g != null) {
            setNavigationIcon(g);
        }
        CharSequence o3 = r.m5160o(15);
        if (!TextUtils.isEmpty(o3)) {
            setNavigationContentDescription(o3);
        }
        Drawable g2 = r.m5168g(11);
        if (g2 != null) {
            setLogo(g2);
        }
        CharSequence o4 = r.m5160o(12);
        if (!TextUtils.isEmpty(o4)) {
            setLogoDescription(o4);
        }
        if (r.m5159p(29)) {
            setTitleTextColor(r.m5172c(29));
        }
        if (r.m5159p(20)) {
            setSubtitleTextColor(r.m5172c(20));
        }
        if (r.m5159p(14)) {
            getMenuInflater().inflate(r.m5162m(14, 0), getMenu());
        }
        r.f16731b.recycle();
    }
}
