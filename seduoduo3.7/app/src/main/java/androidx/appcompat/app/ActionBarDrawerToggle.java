package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBarDrawerToggleHoneycomb;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* loaded from: classes.dex */
public class ActionBarDrawerToggle implements DrawerLayout.DrawerListener {

    /* renamed from: a */
    public final Delegate f111a;

    /* renamed from: b */
    public final DrawerLayout f112b;

    /* renamed from: c */
    public DrawerArrowDrawable f113c;

    /* renamed from: d */
    public boolean f114d;

    /* renamed from: e */
    public boolean f115e;

    /* renamed from: f */
    public final int f116f;

    /* renamed from: g */
    public final int f117g;

    /* renamed from: h */
    public View.OnClickListener f118h;

    /* renamed from: androidx.appcompat.app.ActionBarDrawerToggle$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC00801 implements View.OnClickListener {
        public final /* synthetic */ ActionBarDrawerToggle this$0;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActionBarDrawerToggle actionBarDrawerToggle = this.this$0;
            if (actionBarDrawerToggle.f115e) {
                actionBarDrawerToggle.m42720a();
                return;
            }
            View.OnClickListener onClickListener = actionBarDrawerToggle.f118h;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Delegate {
        /* renamed from: a */
        void mo42585a(@StringRes int i);
    }

    /* loaded from: classes.dex */
    public interface DelegateProvider {
    }

    /* loaded from: classes.dex */
    private static class FrameworkActionBarDelegate implements Delegate {

        /* renamed from: a */
        public final Activity f119a;

        /* renamed from: b */
        public ActionBarDrawerToggleHoneycomb.SetIndicatorInfo f120b;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* renamed from: a */
        public void mo42585a(int i) {
            if (Build.VERSION.SDK_INT >= 18) {
                ActionBar actionBar = this.f119a.getActionBar();
                if (actionBar != null) {
                    actionBar.setHomeActionContentDescription(i);
                    return;
                }
                return;
            }
            this.f120b = ActionBarDrawerToggleHoneycomb.m42717a(this.f120b, this.f119a, i);
        }
    }

    /* loaded from: classes.dex */
    static class ToolbarCompatDelegate implements Delegate {

        /* renamed from: a */
        public final Toolbar f121a;

        /* renamed from: b */
        public final CharSequence f122b;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* renamed from: a */
        public void mo42585a(@StringRes int i) {
            if (i == 0) {
                this.f121a.setNavigationContentDescription(this.f122b);
            } else {
                this.f121a.setNavigationContentDescription(i);
            }
        }
    }

    /* renamed from: a */
    public void m42720a() {
        int c = this.f112b.m39026c(8388611);
        if (this.f112b.m39015f(8388611) && c != 2) {
            this.f112b.m39048a(8388611);
        } else if (c != 1) {
            this.f112b.m39012g(8388611);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: a */
    public void mo38276a(int i) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: b */
    public void mo38272b(View view) {
        m42719a(0.0f);
        if (this.f115e) {
            m42718b(this.f116f);
        }
    }

    /* renamed from: b */
    public void m42718b(int i) {
        this.f111a.mo42585a(i);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: a */
    public void mo38274a(View view, float f) {
        if (this.f114d) {
            m42719a(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            m42719a(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: a */
    public void mo38275a(View view) {
        m42719a(1.0f);
        if (this.f115e) {
            m42718b(this.f117g);
        }
    }

    /* renamed from: a */
    public final void m42719a(float f) {
        if (f == 1.0f) {
            this.f113c.m42410a(true);
        } else if (f == 0.0f) {
            this.f113c.m42410a(false);
        }
        this.f113c.m42412a(f);
    }
}
