package cd;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.FragmentTransaction;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPropertyAnimatorCompat;
import android.support.p019v4.view.ViewPropertyAnimatorListener;
import android.support.p019v4.view.ViewPropertyAnimatorUpdateListener;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.ActionBarContainer;
import android.support.p022v7.widget.ActionBarContextView;
import android.support.p022v7.widget.ActionBarOverlayLayout;
import android.support.p022v7.widget.ScrollingTabContainerView;
import android.support.p022v7.widget.Toolbar;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import java.util.ArrayList;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̙̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22883 extends ActionBar implements AbstractC22781 {
    private static final int INVALID_POSITION = -1;
    private static final String TAG = "WindowDecorActionBar";

    /* renamed from: ̗̖̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    private static final long f69491 = 100;

    /* renamed from: ̗̖̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    private static final long f69493 = 200;
    private Activity mActivity;
    Context mContext;
    private Dialog mDialog;

    /* renamed from: ̗̖̖̖̖̖̗  reason: not valid java name and contains not printable characters */
    ActionBarContextView f69496;

    /* renamed from: ̗̖̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    View f69498;

    /* renamed from: ̗̖̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    boolean f69499;

    /* renamed from: ̗̖̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean f69500;

    /* renamed from: ̗̖̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    boolean f69503;

    /* renamed from: ̗̖̙̖̙̖̙  reason: not valid java name and contains not printable characters */
    ActionBarContainer f69504;

    /* renamed from: ̗̖̙̙̖̙̗  reason: not valid java name and contains not printable characters */
    boolean f69505;

    /* renamed from: ̗̙̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    AbstractC22848 f69506;

    /* renamed from: ̗̙̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    AbstractC22696 f69507;

    /* renamed from: ̗̙̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    C22861 f69508;

    /* renamed from: ̗̙̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    C22894 f69509;

    /* renamed from: ̗̙̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    ScrollingTabContainerView f69510;

    /* renamed from: ̗̙̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69511;

    /* renamed from: ̗̙̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69512;

    /* renamed from: ̗̙̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f69513;

    /* renamed from: ̗̙̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69514;

    /* renamed from: ̗̙̙̖̙̖̙  reason: not valid java name and contains not printable characters */
    AbstractC22849 f69518;

    /* renamed from: ̗̙̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    private C22893 f69521;

    /* renamed from: ̗̙̙̙̖̙̙  reason: not valid java name and contains not printable characters */
    private Context f69522;

    /* renamed from: ̗̙̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    ActionBarOverlayLayout f69523;

    /* renamed from: ̗̖̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    static final /* synthetic */ boolean f69494 = !C22883.class.desiredAssertionStatus();

    /* renamed from: ̗̙̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    private static final Interpolator f69495 = new AccelerateInterpolator();

    /* renamed from: ̗̖̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    private static final Interpolator f69492 = new DecelerateInterpolator();
    private ArrayList<C22893> mTabs = new ArrayList<>();

    /* renamed from: ̗̙̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    private int f69520 = -1;

    /* renamed from: ̗̙̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    private ArrayList<AbstractC23029> f69515 = new ArrayList<>();

    /* renamed from: ̗̙̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    private int f69519 = 0;

    /* renamed from: ̗̙̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    boolean f69517 = true;

    /* renamed from: ̗̙̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69516 = true;

    /* renamed from: ̗̖̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    final ViewPropertyAnimatorListener f69497 = new C22889(this);

    /* renamed from: ̗̖̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    final ViewPropertyAnimatorListener f69502 = new C22888(this);

    /* renamed from: ̗̖̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    final ViewPropertyAnimatorUpdateListener f69501 = new C22887(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static boolean m68825(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && !z2;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    @Override // cd.AbstractC22781
    /* renamed from: ̙̖̙̗̖ */
    public void mo73182() {
    }

    public C22883(Activity activity, boolean z) {
        this.mActivity = activity;
        View decorView = activity.getWindow().getDecorView();
        m68835(decorView);
        if (!z) {
            this.f69498 = decorView.findViewById(16908290);
        }
    }

    public C22883(Dialog dialog) {
        this.mDialog = dialog;
        m68835(dialog.getWindow().getDecorView());
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public C22883(View view) {
        if (f69494 || view.isInEditMode()) {
            m68835(view);
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: ̖̗ */
    private void m68835(View view) {
        this.f69523 = (ActionBarOverlayLayout) view.findViewById(C22828.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f69523;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f69507 = m73349(view.findViewById(C22828.action_bar));
        this.f69496 = (ActionBarContextView) view.findViewById(C22828.action_context_bar);
        this.f69504 = (ActionBarContainer) view.findViewById(C22828.action_bar_container);
        AbstractC22696 r6 = this.f69507;
        if (r6 == null || this.f69496 == null || this.f69504 == null) {
            throw new IllegalStateException(getClass().getSimpleName() + CryptoBox.decrypt("96144D07AA559ACDE8BC57BAB1071231B2EAFC442E66C9A9") + CryptoBox.decrypt("6F17F7FDFA3D436D0777BC9C2D19A0B46BC908408276AC372B7FB478ECCD3F37A903F7C009B393D6"));
        }
        this.mContext = r6.getContext();
        boolean z = (this.f69507.getDisplayOptions() & 4) != 0;
        if (z) {
            this.f69514 = true;
        }
        C22843 r2 = C22843.m68940(this.mContext);
        setHomeButtonEnabled(r2.m73292() || z);
        m73348(r2.m73290());
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(null, C22830.ActionBar, C22897.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(C22830.ActionBar_hideOnContentScroll, false)) {
            setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C22830.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            setElevation(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    private AbstractC22696 m73349(View view) {
        if (view instanceof AbstractC22696) {
            return (AbstractC22696) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view);
        throw new IllegalStateException(sb.toString() != null ? view.getClass().getSimpleName() : CryptoBox.decrypt("0F31533B38A6C55D"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setElevation(float f) {
        ViewCompat.setElevation(this.f69504, f);
    }

    @Override // android.support.p022v7.app.ActionBar
    public float getElevation() {
        return ViewCompat.getElevation(this.f69504);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void onConfigurationChanged(Configuration configuration) {
        m73348(C22843.m68940(this.mContext).m73290());
    }

    /* renamed from: ̖̙̙  reason: not valid java name and contains not printable characters */
    private void m73348(boolean z) {
        this.f69513 = z;
        if (!this.f69513) {
            this.f69507.mo69181(null);
            this.f69504.setTabContainer(this.f69510);
        } else {
            this.f69504.setTabContainer(null);
            this.f69507.mo69181(this.f69510);
        }
        boolean z2 = true;
        boolean z3 = getNavigationMode() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f69510;
        if (scrollingTabContainerView != null) {
            if (z3) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f69523;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.requestApplyInsets(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f69507.setCollapsible(!this.f69513 && z3);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f69523;
        if (this.f69513 || !z3) {
            z2 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z2);
    }

    /* renamed from: ̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private void m73344() {
        if (this.f69510 == null) {
            ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.mContext);
            if (this.f69513) {
                scrollingTabContainerView.setVisibility(0);
                this.f69507.mo69181(scrollingTabContainerView);
            } else {
                if (getNavigationMode() == 2) {
                    scrollingTabContainerView.setVisibility(0);
                    ActionBarOverlayLayout actionBarOverlayLayout = this.f69523;
                    if (actionBarOverlayLayout != null) {
                        ViewCompat.requestApplyInsets(actionBarOverlayLayout);
                    }
                } else {
                    scrollingTabContainerView.setVisibility(8);
                }
                this.f69504.setTabContainer(scrollingTabContainerView);
            }
            this.f69510 = scrollingTabContainerView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    public void m73360() {
        AbstractC22848 r0 = this.f69506;
        if (r0 != null) {
            r0.mo68779(this.f69518);
            this.f69518 = null;
            this.f69506 = null;
        }
    }

    @Override // cd.AbstractC22781
    public void onWindowVisibilityChanged(int i) {
        this.f69519 = i;
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public void m73356(boolean z) {
        C22861 r1;
        this.f69500 = z;
        if (!z && (r1 = this.f69508) != null) {
            r1.cancel();
        }
    }

    /* renamed from: ̗ */
    public void m68830(AbstractC23029 r2) {
        this.f69515.add(r2);
    }

    /* renamed from: ̖ */
    public void m68838(AbstractC23029 r2) {
        this.f69515.remove(r2);
    }

    /* renamed from: ̖̗ */
    public void m68834(boolean z) {
        if (z != this.f69511) {
            this.f69511 = z;
            int size = this.f69515.size();
            for (int i = 0; i < size; i++) {
                this.f69515.get(i).onMenuVisibilityChanged(z);
            }
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setCustomView(int i) {
        setCustomView(LayoutInflater.from(getThemedContext()).inflate(i, this.f69507.mo72949(), false));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayUseLogoEnabled(boolean z) {
        setDisplayOptions(z ? 1 : 0, 1);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayShowHomeEnabled(boolean z) {
        setDisplayOptions(z ? 2 : 0, 2);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayHomeAsUpEnabled(boolean z) {
        setDisplayOptions(z ? 4 : 0, 4);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayShowTitleEnabled(boolean z) {
        setDisplayOptions(z ? 8 : 0, 8);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayShowCustomEnabled(boolean z) {
        setDisplayOptions(z ? 16 : 0, 16);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeButtonEnabled(boolean z) {
        this.f69507.setHomeButtonEnabled(z);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setTitle(int i) {
        setTitle(this.mContext.getString(i));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSubtitle(int i) {
        setSubtitle(this.mContext.getString(i));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSelectedNavigationItem(int i) {
        switch (this.f69507.getNavigationMode()) {
            case 1:
                this.f69507.mo72952(i);
                return;
            case 2:
                m68824(this.mTabs.get(i));
                return;
            default:
                throw new IllegalStateException(CryptoBox.decrypt("FADF994C1217B34DBFDA5828AB809945F5838BE8E4DF53B043FFF12C110E8B8A0886F335BF06880D7458334321C7A4E6FCD663510756C38E3233504B570CFB7007670070C7B5856E"));
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public void removeAllTabs() {
        m73346();
    }

    /* renamed from: ̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private void m73346() {
        if (this.f69521 != null) {
            m68824(null);
        }
        this.mTabs.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.f69510;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.removeAllTabs();
        }
        this.f69520 = -1;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setTitle(CharSequence charSequence) {
        this.f69507.setTitle(charSequence);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setWindowTitle(CharSequence charSequence) {
        this.f69507.setWindowTitle(charSequence);
    }

    public boolean requestFocus() {
        ViewGroup viewGroup = this.f69507.mo72949();
        if (viewGroup == null || viewGroup.hasFocus()) {
            return false;
        }
        viewGroup.requestFocus();
        return true;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSubtitle(CharSequence charSequence) {
        this.f69507.setSubtitle(charSequence);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayOptions(int i) {
        if ((i & 4) != 0) {
            this.f69514 = true;
        }
        this.f69507.setDisplayOptions(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayOptions(int i, int i2) {
        int displayOptions = this.f69507.getDisplayOptions();
        if ((i2 & 4) != 0) {
            this.f69514 = true;
        }
        this.f69507.setDisplayOptions((i & i2) | ((i2 ^ (-1)) & displayOptions));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setBackgroundDrawable(Drawable drawable) {
        this.f69504.setPrimaryBackground(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setStackedBackgroundDrawable(Drawable drawable) {
        this.f69504.setStackedBackground(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public View getCustomView() {
        return this.f69507.getCustomView();
    }

    @Override // android.support.p022v7.app.ActionBar
    public CharSequence getTitle() {
        return this.f69507.getTitle();
    }

    @Override // android.support.p022v7.app.ActionBar
    public CharSequence getSubtitle() {
        return this.f69507.getSubtitle();
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getNavigationMode() {
        return this.f69507.getNavigationMode();
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getDisplayOptions() {
        return this.f69507.getDisplayOptions();
    }

    /* renamed from: ̗ */
    public AbstractC22849 m68831(AbstractC22848 r3) {
        C22894 r0 = this.f69509;
        if (r0 != null) {
            r0.finish();
        }
        this.f69523.setHideOnContentScrollEnabled(false);
        this.f69496.̗̙̖̙̙̗();
        C22894 r02 = new C22894(this, this.f69496.getContext(), r3);
        if (!r02.m73379()) {
            return null;
        }
        this.f69509 = r02;
        r02.invalidate();
        this.f69496.̗̖(r02);
        m73361(true);
        this.f69496.sendAccessibilityEvent(32);
        return r02;
    }

    /* renamed from: ̖ */
    private void m68836(AbstractC23042 r2, int i) {
        C22893 r22 = (C22893) r2;
        if (r22.m73377() != null) {
            r22.m73378(i);
            this.mTabs.add(i, r22);
            int size = this.mTabs.size();
            while (true) {
                i++;
                if (i < size) {
                    this.mTabs.get(i).m73378(i);
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException(CryptoBox.decrypt("E4B04BA2E9DA6DD24EC9FEAFDA56B7CFAB2FB07FFBA6E27B69575BF5FE15A173AA99FA113E4ED67B"));
        }
    }

    /* renamed from: ̗ */
    public void m68829(AbstractC23042 r2) {
        m68826(r2, this.mTabs.isEmpty());
    }

    /* renamed from: ̗ */
    public void m68828(AbstractC23042 r2, int i) {
        m68827(r2, i, this.mTabs.isEmpty());
    }

    /* renamed from: ̗ */
    public void m68826(AbstractC23042 r2, boolean z) {
        m73344();
        this.f69510.̗(r2, z);
        m68836(r2, this.mTabs.size());
        if (z) {
            m68824(r2);
        }
    }

    /* renamed from: ̗ */
    public void m68827(AbstractC23042 r2, int i, boolean z) {
        m73344();
        this.f69510.̗(r2, i, z);
        m68836(r2, i);
        if (z) {
            m68824(r2);
        }
    }

    /* renamed from: ̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 m73354() {
        return new C22893(this);
    }

    /* renamed from: ̖ */
    public void m68837(AbstractC23042 r1) {
        removeTabAt(r1.getPosition());
    }

    @Override // android.support.p022v7.app.ActionBar
    public void removeTabAt(int i) {
        if (this.f69510 != null) {
            C22893 r0 = this.f69521;
            int position = r0 != null ? r0.getPosition() : this.f69520;
            this.f69510.removeTabAt(i);
            C22893 remove = this.mTabs.remove(i);
            if (remove != null) {
                remove.m73378(-1);
            }
            int size = this.mTabs.size();
            for (int i2 = i; i2 < size; i2++) {
                this.mTabs.get(i2).m73378(i2);
            }
            if (position == i) {
                m68824(this.mTabs.isEmpty() ? null : this.mTabs.get(Math.max(0, i - 1)));
            }
        }
    }

    /* renamed from: ̗̙ */
    public void m68824(AbstractC23042 r4) {
        int i = -1;
        if (getNavigationMode() != 2) {
            if (r4 != null) {
                i = r4.getPosition();
            }
            this.f69520 = i;
            return;
        }
        FragmentTransaction disallowAddToBackStack = (!(this.mActivity instanceof FragmentActivity) || this.f69507.mo72949().isInEditMode()) ? null : ((FragmentActivity) this.mActivity).getSupportFragmentManager().beginTransaction().disallowAddToBackStack();
        C22893 r2 = this.f69521;
        if (r2 != r4) {
            ScrollingTabContainerView scrollingTabContainerView = this.f69510;
            if (r4 != null) {
                i = r4.getPosition();
            }
            scrollingTabContainerView.setTabSelected(i);
            C22893 r1 = this.f69521;
            if (r1 != null) {
                r1.m73377().m68681(this.f69521, disallowAddToBackStack);
            }
            this.f69521 = (C22893) r4;
            C22893 r42 = this.f69521;
            if (r42 != null) {
                r42.m73377().m68680(this.f69521, disallowAddToBackStack);
            }
        } else if (r2 != null) {
            r2.m73377().m68679(this.f69521, disallowAddToBackStack);
            this.f69510.̗̙̖̖̙(r4.getPosition());
        }
        if (disallowAddToBackStack != null && !disallowAddToBackStack.isEmpty()) {
            disallowAddToBackStack.commit();
        }
    }

    /* renamed from: ̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 m73355() {
        return this.f69521;
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getHeight() {
        return this.f69504.getHeight();
    }

    @Override // cd.AbstractC22781
    /* renamed from: ̖̙̗ */
    public void mo73178(boolean z) {
        this.f69517 = z;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void show() {
        if (this.f69499) {
            this.f69499 = false;
            m73347(false);
        }
    }

    /* renamed from: ̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    private void m73345() {
        if (!this.f69512) {
            this.f69512 = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f69523;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            m73347(false);
        }
    }

    @Override // cd.AbstractC22781
    /* renamed from: ̙̖̙̖̗ */
    public void mo73181() {
        if (this.f69505) {
            this.f69505 = false;
            m73347(true);
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public void hide() {
        if (!this.f69499) {
            this.f69499 = true;
            m73347(false);
        }
    }

    /* renamed from: ̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    private void m73351() {
        if (this.f69512) {
            this.f69512 = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f69523;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m73347(false);
        }
    }

    @Override // cd.AbstractC22781
    /* renamed from: ̙̖̖̗̗ */
    public void mo73179() {
        if (!this.f69505) {
            this.f69505 = true;
            m73347(true);
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHideOnContentScrollEnabled(boolean z) {
        if (!z || this.f69523.̗̙̙̖̖̗()) {
            this.f69503 = z;
            this.f69523.setHideOnContentScrollEnabled(z);
            return;
        }
        throw new IllegalStateException(CryptoBox.decrypt("3C443B7C792A18A8DE414EC7C59E3E911F39021058565B4D7CFA2055267E377D2EE1D0278ED2473033C0AC90B1E1F82A24F286FC8E0C0F6BA70272662FC36F5947930B8937DF6002140CC8E7B78C6F52B038C1CF694396A12834581389F26F34381685FCB2EC9CA5"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean isHideOnContentScrollEnabled() {
        return this.f69523.isHideOnContentScrollEnabled();
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getHideOffset() {
        return this.f69523.getActionBarHideOffset();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHideOffset(int i) {
        if (i == 0 || this.f69523.̗̙̙̖̖̗()) {
            this.f69523.setActionBarHideOffset(i);
            return;
        }
        throw new IllegalStateException(CryptoBox.decrypt("3C443B7C792A18A8DE414EC7C59E3E911F39021058565B4D7CFA2055267E377D2EE1D0278ED2473033C0AC90B1E1F82A24F286FC8E0C0F6BA70272662FC36F5947930B8937DF600247E43DE9128E3792703DDE413EF75F7774C02BF88FB801CFAF1D149AF0C8D51A"));
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    private void m73347(boolean z) {
        if (m68825(this.f69499, this.f69505, this.f69512)) {
            if (!this.f69516) {
                this.f69516 = true;
                m73352(z);
            }
        } else if (this.f69516) {
            this.f69516 = false;
            m73362(z);
        }
    }

    /* renamed from: ̖̗̙  reason: not valid java name and contains not printable characters */
    public void m73352(boolean z) {
        View view;
        View view2;
        int[] iArr;
        C22861 r0 = this.f69508;
        if (r0 != null) {
            r0.cancel();
        }
        this.f69504.setVisibility(0);
        if (this.f69519 != 0 || (!this.f69500 && !z)) {
            this.f69504.setAlpha(1.0f);
            this.f69504.setTranslationY(0.0f);
            if (this.f69517 && (view = this.f69498) != null) {
                view.setTranslationY(0.0f);
            }
            this.f69502.onAnimationEnd(null);
        } else {
            this.f69504.setTranslationY(0.0f);
            float f = -this.f69504.getHeight();
            if (z) {
                this.f69504.getLocationInWindow(new int[]{0, 0});
                f -= iArr[1];
            }
            this.f69504.setTranslationY(f);
            C22861 r5 = new C22861();
            ViewPropertyAnimatorCompat translationY = ViewCompat.animate(this.f69504).translationY(0.0f);
            translationY.setUpdateListener(this.f69501);
            r5.m68906(translationY);
            if (this.f69517 && (view2 = this.f69498) != null) {
                view2.setTranslationY(f);
                r5.m68906(ViewCompat.animate(this.f69498).translationY(0.0f));
            }
            r5.m68903(f69492);
            r5.m68907(250L);
            r5.m68904(this.f69502);
            this.f69508 = r5;
            r5.start();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f69523;
        if (actionBarOverlayLayout != null) {
            ViewCompat.requestApplyInsets(actionBarOverlayLayout);
        }
    }

    /* renamed from: ̙̙̗  reason: not valid java name and contains not printable characters */
    public void m73362(boolean z) {
        View view;
        int[] iArr;
        C22861 r0 = this.f69508;
        if (r0 != null) {
            r0.cancel();
        }
        if (this.f69519 != 0 || (!this.f69500 && !z)) {
            this.f69497.onAnimationEnd(null);
            return;
        }
        this.f69504.setAlpha(1.0f);
        this.f69504.setTransitioning(true);
        C22861 r02 = new C22861();
        float f = -this.f69504.getHeight();
        if (z) {
            this.f69504.getLocationInWindow(new int[]{0, 0});
            f -= iArr[1];
        }
        ViewPropertyAnimatorCompat translationY = ViewCompat.animate(this.f69504).translationY(f);
        translationY.setUpdateListener(this.f69501);
        r02.m68906(translationY);
        if (this.f69517 && (view = this.f69498) != null) {
            r02.m68906(ViewCompat.animate(view).translationY(f));
        }
        r02.m68903(f69495);
        r02.m68907(250L);
        r02.m68904(this.f69497);
        this.f69508 = r02;
        r02.start();
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean isShowing() {
        int height = getHeight();
        return this.f69516 && (height == 0 || getHideOffset() < height);
    }

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73361(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2;
        if (z) {
            m73345();
        } else {
            m73351();
        }
        if (m73350()) {
            if (z) {
                viewPropertyAnimatorCompat = this.f69507.mo69182(4, 100L);
                viewPropertyAnimatorCompat2 = this.f69496.̗(0, f69493);
            } else {
                viewPropertyAnimatorCompat2 = this.f69507.mo69182(0, f69493);
                viewPropertyAnimatorCompat = this.f69496.̗(8, 100L);
            }
            C22861 r1 = new C22861();
            r1.m68905(viewPropertyAnimatorCompat, viewPropertyAnimatorCompat2);
            r1.start();
        } else if (z) {
            this.f69507.setVisibility(4);
            this.f69496.setVisibility(0);
        } else {
            this.f69507.setVisibility(0);
            this.f69496.setVisibility(8);
        }
    }

    /* renamed from: ̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean m73350() {
        return ViewCompat.isLaidOut(this.f69504);
    }

    @Override // android.support.p022v7.app.ActionBar
    public Context getThemedContext() {
        if (this.f69522 == null) {
            TypedValue typedValue = new TypedValue();
            this.mContext.getTheme().resolveAttribute(C22897.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f69522 = new ContextThemeWrapper(this.mContext, i);
            } else {
                this.f69522 = this.mContext;
            }
        }
        return this.f69522;
    }

    /* renamed from: ̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    public boolean m73353() {
        AbstractC22696 r0 = this.f69507;
        return r0 != null && r0.mo72939();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeAsUpIndicator(Drawable drawable) {
        this.f69507.setNavigationIcon(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeAsUpIndicator(int i) {
        this.f69507.setNavigationIcon(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeActionContentDescription(CharSequence charSequence) {
        this.f69507.setNavigationContentDescription(charSequence);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeActionContentDescription(int i) {
        this.f69507.setNavigationContentDescription(i);
    }

    @Override // cd.AbstractC22781
    /* renamed from: ̙̖̙̖̖ */
    public void mo73180() {
        C22861 r0 = this.f69508;
        if (r0 != null) {
            r0.cancel();
            this.f69508 = null;
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean collapseActionView() {
        AbstractC22696 r0 = this.f69507;
        if (r0 == null || !r0.hasExpandedActionView()) {
            return false;
        }
        this.f69507.collapseActionView();
        return true;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setCustomView(View view) {
        this.f69507.setCustomView(view);
    }

    /* renamed from: ̗ */
    public void m68833(View view, ActionBar.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.f69507.setCustomView(view);
    }

    /* renamed from: ̗ */
    public void m68832(SpinnerAdapter spinnerAdapter, AbstractC23025 r4) {
        this.f69507.mo69179(spinnerAdapter, new C22872(r4));
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getSelectedNavigationIndex() {
        switch (this.f69507.getNavigationMode()) {
            case 1:
                return this.f69507.mo72942();
            case 2:
                C22893 r0 = this.f69521;
                if (r0 != null) {
                    return r0.getPosition();
                }
                return -1;
            default:
                return -1;
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getNavigationItemCount() {
        switch (this.f69507.getNavigationMode()) {
            case 1:
                return this.f69507.mo72946();
            case 2:
                return this.mTabs.size();
            default:
                return 0;
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getTabCount() {
        return this.mTabs.size();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setNavigationMode(int i) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int navigationMode = this.f69507.getNavigationMode();
        if (navigationMode == 2) {
            this.f69520 = getSelectedNavigationIndex();
            m68824(null);
            this.f69510.setVisibility(8);
        }
        if (!(navigationMode == i || this.f69513 || (actionBarOverlayLayout = this.f69523) == null)) {
            ViewCompat.requestApplyInsets(actionBarOverlayLayout);
        }
        this.f69507.setNavigationMode(i);
        boolean z = false;
        if (i == 2) {
            m73344();
            this.f69510.setVisibility(0);
            int i2 = this.f69520;
            if (i2 != -1) {
                setSelectedNavigationItem(i2);
                this.f69520 = -1;
            }
        }
        this.f69507.setCollapsible(i == 2 && !this.f69513);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f69523;
        if (i == 2 && !this.f69513) {
            z = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z);
    }

    /* renamed from: ̗̖̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 m73358(int i) {
        return this.mTabs.get(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setIcon(int i) {
        this.f69507.setIcon(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setIcon(Drawable drawable) {
        this.f69507.setIcon(drawable);
    }

    /* renamed from: ̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    public boolean m73359() {
        return this.f69507.mo72950();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setLogo(int i) {
        this.f69507.setLogo(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setLogo(Drawable drawable) {
        this.f69507.setLogo(drawable);
    }

    /* renamed from: ̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73363() {
        return this.f69507.mo72954();
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73357(boolean z) {
        if (!this.f69514) {
            setDisplayHomeAsUpEnabled(z);
        }
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        Menu menu;
        C22894 r0 = this.f69509;
        if (r0 == null || (menu = r0.getMenu()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        menu.setQwertyMode(z);
        return menu.performShortcut(i, keyEvent, 0);
    }
}
