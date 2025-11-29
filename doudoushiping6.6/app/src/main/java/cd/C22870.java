package cd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.Toolbar;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SpinnerAdapter;
import java.util.ArrayList;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22870 extends ActionBar {

    /* renamed from: ̗̙̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    AbstractC22696 f69435;

    /* renamed from: ̗̙̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69437;

    /* renamed from: ̗̙̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    boolean f69440;

    /* renamed from: ̙̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    private boolean f69441;

    /* renamed from: ̙̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    Window.Callback f69442;

    /* renamed from: ̗̙̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    private ArrayList<AbstractC23029> f69439 = new ArrayList<>();

    /* renamed from: ̗̙̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    private final Runnable f69438 = new RunnableC22876(this);

    /* renamed from: ̗̙̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private final AbstractC22561 f69436 = new C22875(this);

    @Override // android.support.p022v7.app.ActionBar
    public int getNavigationItemCount() {
        return 0;
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getNavigationMode() {
        return 0;
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getSelectedNavigationIndex() {
        return -1;
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getTabCount() {
        return 0;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setStackedBackgroundDrawable(Drawable drawable) {
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public void m73316(boolean z) {
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73317(boolean z) {
    }

    public C22870(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        this.f69435 = new C22565(toolbar, false);
        this.f69442 = new C22880(this, callback);
        this.f69435.setWindowCallback(this.f69442);
        toolbar.setOnMenuItemClickListener(this.f69436);
        this.f69435.setWindowTitle(charSequence);
    }

    /* renamed from: ̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    public Window.Callback m73322() {
        return this.f69442;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setCustomView(View view) {
        m68888(view, new ActionBar.LayoutParams(-2, -2));
    }

    /* renamed from: ̗ */
    public void m68888(View view, ActionBar.LayoutParams layoutParams) {
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        this.f69435.setCustomView(view);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setCustomView(int i) {
        setCustomView(LayoutInflater.from(this.f69435.getContext()).inflate(i, this.f69435.mo72949(), false));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setIcon(int i) {
        this.f69435.setIcon(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setIcon(Drawable drawable) {
        this.f69435.setIcon(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setLogo(int i) {
        this.f69435.setLogo(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setLogo(Drawable drawable) {
        this.f69435.setLogo(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setElevation(float f) {
        ViewCompat.setElevation(this.f69435.mo72949(), f);
    }

    @Override // android.support.p022v7.app.ActionBar
    public float getElevation() {
        return ViewCompat.getElevation(this.f69435.mo72949());
    }

    @Override // android.support.p022v7.app.ActionBar
    public Context getThemedContext() {
        return this.f69435.getContext();
    }

    /* renamed from: ̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    public boolean m73313() {
        return super.̖̙̖̗̗();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeAsUpIndicator(Drawable drawable) {
        this.f69435.setNavigationIcon(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeAsUpIndicator(int i) {
        this.f69435.setNavigationIcon(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeActionContentDescription(CharSequence charSequence) {
        this.f69435.setNavigationContentDescription(charSequence);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setHomeActionContentDescription(int i) {
        this.f69435.setNavigationContentDescription(i);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* renamed from: ̗ */
    public void m68887(SpinnerAdapter spinnerAdapter, AbstractC23025 r4) {
        this.f69435.mo69179(spinnerAdapter, new C22872(r4));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSelectedNavigationItem(int i) {
        if (this.f69435.getNavigationMode() == 1) {
            this.f69435.mo72952(i);
            return;
        }
        throw new IllegalStateException(CryptoBox.decrypt("FADF994C1217B34DBFDA5828AB809945F5838BE8E4DF53B043FFF12C110E8B8A0886F335BF06880D7458334321C7A4E6FCD663510756C38E3233504B570CFB7007670070C7B5856E"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setTitle(CharSequence charSequence) {
        this.f69435.setTitle(charSequence);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setTitle(int i) {
        AbstractC22696 r0 = this.f69435;
        r0.setTitle(i != 0 ? r0.getContext().getText(i) : null);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setWindowTitle(CharSequence charSequence) {
        this.f69435.setWindowTitle(charSequence);
    }

    public boolean requestFocus() {
        ViewGroup viewGroup = this.f69435.mo72949();
        if (viewGroup == null || viewGroup.hasFocus()) {
            return false;
        }
        viewGroup.requestFocus();
        return true;
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSubtitle(CharSequence charSequence) {
        this.f69435.setSubtitle(charSequence);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setSubtitle(int i) {
        AbstractC22696 r0 = this.f69435;
        r0.setSubtitle(i != 0 ? r0.getContext().getText(i) : null);
    }

    @Override // android.support.p022v7.app.ActionBar
    @SuppressLint({"WrongConstant"})
    public void setDisplayOptions(int i) {
        setDisplayOptions(i, -1);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setDisplayOptions(int i, int i2) {
        this.f69435.setDisplayOptions((i & i2) | ((i2 ^ (-1)) & this.f69435.getDisplayOptions()));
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
    public void setBackgroundDrawable(@AbstractC22926 Drawable drawable) {
        this.f69435.setBackgroundDrawable(drawable);
    }

    @Override // android.support.p022v7.app.ActionBar
    public View getCustomView() {
        return this.f69435.getCustomView();
    }

    @Override // android.support.p022v7.app.ActionBar
    public CharSequence getTitle() {
        return this.f69435.getTitle();
    }

    @Override // android.support.p022v7.app.ActionBar
    public CharSequence getSubtitle() {
        return this.f69435.getSubtitle();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void setNavigationMode(int i) {
        if (i != 2) {
            this.f69435.setNavigationMode(i);
            return;
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("359ECA37896C534DDF035AF21D2FB663CDBFAE5B203D76B1CAF97E7CF00B4133A9CBE1B3E6023BD95F7E9E2BFF9E8573"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getDisplayOptions() {
        return this.f69435.getDisplayOptions();
    }

    /* renamed from: ̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 m73314() {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̗ */
    public void m68885(AbstractC23042 r2) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̗ */
    public void m68882(AbstractC23042 r1, boolean z) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̗ */
    public void m68884(AbstractC23042 r1, int i) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̗ */
    public void m68883(AbstractC23042 r1, int i, boolean z) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̖ */
    public void m68891(AbstractC23042 r2) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void removeTabAt(int i) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public void removeAllTabs() {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̗̙ */
    public void m68881(AbstractC23042 r2) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 m73315() {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    /* renamed from: ̗̖̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC23042 m73318(int i) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("40B9491BED3CB767CA8C071F600609E6B8BC7A23940E6AE4C4F17D33B8628879091C80FB420625D380C17F629800C41A"));
    }

    @Override // android.support.p022v7.app.ActionBar
    public int getHeight() {
        return this.f69435.getHeight();
    }

    @Override // android.support.p022v7.app.ActionBar
    public void show() {
        this.f69435.setVisibility(0);
    }

    @Override // android.support.p022v7.app.ActionBar
    public void hide() {
        this.f69435.setVisibility(8);
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean isShowing() {
        return this.f69435.getVisibility() == 0;
    }

    /* renamed from: ̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    public boolean m73312() {
        return this.f69435.showOverflowMenu();
    }

    /* renamed from: ̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73320() {
        return this.f69435.hideOverflowMenu();
    }

    /* renamed from: ̙̙̖̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73321() {
        this.f69435.mo72949().removeCallbacks(this.f69438);
        ViewCompat.postOnAnimation(this.f69435.mo72949(), this.f69438);
        return true;
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean collapseActionView() {
        if (!this.f69435.hasExpandedActionView()) {
            return false;
        }
        this.f69435.collapseActionView();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̖̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73319() {
        Menu menu = getMenu();
        C22807 r1 = menu instanceof C22807 ? (C22807) menu : null;
        if (r1 != null) {
            r1.m73212();
        }
        try {
            menu.clear();
            if (!this.f69442.onCreatePanelMenu(0, menu) || !this.f69442.onPreparePanel(0, null, menu)) {
                menu.clear();
            }
        } finally {
            if (r1 != null) {
                r1.m73217();
            }
        }
    }

    /* renamed from: ̗ */
    public boolean m68889(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            m73312();
        }
        return true;
    }

    @Override // android.support.p022v7.app.ActionBar
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        Menu menu = getMenu();
        if (menu == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        menu.setQwertyMode(z);
        return menu.performShortcut(i, keyEvent, 0);
    }

    public void onDestroy() {
        this.f69435.mo72949().removeCallbacks(this.f69438);
    }

    /* renamed from: ̗ */
    public void m68886(AbstractC23029 r2) {
        this.f69439.add(r2);
    }

    /* renamed from: ̖ */
    public void m68892(AbstractC23029 r2) {
        this.f69439.remove(r2);
    }

    /* renamed from: ̖̗ */
    public void m68890(boolean z) {
        if (z != this.f69437) {
            this.f69437 = z;
            int size = this.f69439.size();
            for (int i = 0; i < size; i++) {
                this.f69439.get(i).onMenuVisibilityChanged(z);
            }
        }
    }

    private Menu getMenu() {
        if (!this.f69441) {
            this.f69435.mo69178(new C22874(this), new C22881(this));
            this.f69441 = true;
        }
        return this.f69435.getMenu();
    }
}
