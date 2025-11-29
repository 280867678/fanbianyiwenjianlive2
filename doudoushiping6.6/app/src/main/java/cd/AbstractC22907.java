package cd;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.p022v7.app.ActionBar;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.Window;
import rxc.internal.operators.CryptoBox;

@AbstractC22935(14)
/* renamed from: cd.̗̙̖̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22907 extends AbstractC22981 {
    static final boolean DEBUG = false;

    /* renamed from: ̖̗̙̗̗̖  reason: not valid java name and contains not printable characters */
    private static final int[] f69558;

    /* renamed from: ̖̗̙̗̗̗  reason: not valid java name and contains not printable characters */
    private static final boolean f69559;

    /* renamed from: ̙̗̙̙̖̖  reason: not valid java name and contains not printable characters */
    static final String f69560 = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";

    /* renamed from: ̙̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    private static boolean f69561;
    protected final Context mContext;
    private CharSequence mTitle;

    /* renamed from: ̖̗̖̖̗̖  reason: not valid java name and contains not printable characters */
    protected final Window.Callback f69562;

    /* renamed from: ̖̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    private boolean f69563;

    /* renamed from: ̖̗̗̖̖̙  reason: not valid java name and contains not printable characters */
    protected final Window.Callback f69564;

    /* renamed from: ̖̗̗̖̙̙  reason: not valid java name and contains not printable characters */
    protected boolean f69565;

    /* renamed from: ̖̗̗̙̖̙  reason: not valid java name and contains not printable characters */
    protected MenuInflater f69566;

    /* renamed from: ̖̗̗̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean f69567;

    /* renamed from: ̖̗̗̙̙̙  reason: not valid java name and contains not printable characters */
    protected final AbstractC22982 f69568;

    /* renamed from: ̙̗̖̖̗̖  reason: not valid java name and contains not printable characters */
    protected boolean f69569;

    /* renamed from: ̙̗̖̖̙̖  reason: not valid java name and contains not printable characters */
    protected boolean f69570;

    /* renamed from: ̙̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    protected boolean f69571;

    /* renamed from: ̙̗̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f69572;

    /* renamed from: ̙̗̙̖̗̗  reason: not valid java name and contains not printable characters */
    protected boolean f69573;

    /* renamed from: ̙̗̙̗̙̙  reason: not valid java name and contains not printable characters */
    protected ActionBar f69574;

    /* renamed from: ̙̙̗̖̗̖  reason: not valid java name and contains not printable characters */
    protected final Window f69575;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean dispatchKeyEvent(KeyEvent keyEvent);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean onKeyShortcut(int i, KeyEvent keyEvent);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean onMenuOpened(int i, Menu menu);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void onPanelClosed(int i, Menu menu);

    @Override // cd.AbstractC22981
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // cd.AbstractC22981
    /* renamed from: ̖̖̖̙  reason: not valid java name and contains not printable characters */
    public void mo73380(int i) {
    }

    @Override // cd.AbstractC22981
    /* renamed from: ̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    public boolean mo73382() {
        return false;
    }

    @Override // cd.AbstractC22981
    /* renamed from: ̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    public boolean mo73383() {
        return false;
    }

    /* renamed from: ̗̖ */
    protected abstract void m68793(CharSequence charSequence);

    /* renamed from: ̗̗ */
    protected abstract AbstractC22849 m68792(AbstractC22848 r1);

    @Override // cd.AbstractC22981
    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public void mo73385(boolean z) {
    }

    /* renamed from: ̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    protected abstract void m73389();

    static {
        f69559 = Build.VERSION.SDK_INT < 21;
        if (f69559 && !f69561) {
            Thread.setDefaultUncaughtExceptionHandler(new C22906(Thread.getDefaultUncaughtExceptionHandler()));
            f69561 = true;
        }
        f69558 = new int[]{16842836};
    }

    protected AbstractC22907(Context context, Window window, AbstractC22982 r3) {
        this.mContext = context;
        this.f69575 = window;
        this.f69568 = r3;
        this.f69564 = this.f69575.getCallback();
        Window.Callback callback = this.f69564;
        if (!(callback instanceof C22911)) {
            this.f69562 = m68794(callback);
            this.f69575.setCallback(this.f69562);
            C22558 r1 = C22558.m69314(context, (AttributeSet) null, f69558);
            Drawable drawable = r1.m72930(0);
            if (drawable != null) {
                this.f69575.setBackgroundDrawable(drawable);
            }
            r1.recycle();
            return;
        }
        throw new IllegalStateException(CryptoBox.decrypt("8B3DC8AF4D499A7034FCF137F7FC223C490954A45680585CD407F74348BDC6AA1869C8C26E34DB6B54D32DA01B7561DB154DBEE34C445F70"));
    }

    /* renamed from: ̗ */
    Window.Callback m68794(Window.Callback callback) {
        return new C22911(this, callback);
    }

    @Override // cd.AbstractC22981
    /* renamed from: ̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    public ActionBar mo73384() {
        m73389();
        return this.f69574;
    }

    /* renamed from: ̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    protected final ActionBar m73381() {
        return this.f69574;
    }

    @Override // cd.AbstractC22981
    public MenuInflater getMenuInflater() {
        if (this.f69566 == null) {
            m73389();
            ActionBar actionBar = this.f69574;
            this.f69566 = new C22857(actionBar != null ? actionBar.getThemedContext() : this.mContext);
        }
        return this.f69566;
    }

    @Override // cd.AbstractC22981
    /* renamed from: ̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    public final AbstractC22947 mo73386() {
        return new C22912(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    public final Context m73387() {
        ActionBar actionBar = mo73384();
        Context themedContext = actionBar != null ? actionBar.getThemedContext() : null;
        return themedContext == null ? this.mContext : themedContext;
    }

    @Override // cd.AbstractC22981
    public void onStart() {
        this.f69572 = true;
    }

    @Override // cd.AbstractC22981
    public void onStop() {
        this.f69572 = false;
    }

    @Override // cd.AbstractC22981
    public void onDestroy() {
        this.f69567 = true;
    }

    protected final boolean isDestroyed() {
        return this.f69567;
    }

    final boolean isStarted() {
        return this.f69572;
    }

    /* renamed from: ̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    protected final Window.Callback m73388() {
        return this.f69575.getCallback();
    }

    @Override // cd.AbstractC22981
    public final void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        m68793(charSequence);
    }

    protected final CharSequence getTitle() {
        Window.Callback callback = this.f69564;
        if (callback instanceof Activity) {
            return ((Activity) callback).getTitle();
        }
        return this.mTitle;
    }
}
