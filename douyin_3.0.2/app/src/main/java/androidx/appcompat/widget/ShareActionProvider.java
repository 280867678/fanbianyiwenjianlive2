package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;

/* renamed from: androidx.appcompat.widget.y */
/* loaded from: classes.dex */
public class ShareActionProvider extends ActionProvider {

    /* renamed from: a */
    public static final String f1719a = "share_history.xml";

    /* renamed from: e */
    private static final int f1720e = 4;

    /* renamed from: b */
    final Context f1721b;

    /* renamed from: d */
    AbstractC0270a f1723d;

    /* renamed from: h */
    private ActivityChooserModel.AbstractC0248f f1726h;

    /* renamed from: f */
    private int f1724f = 4;

    /* renamed from: g */
    private final MenuItem$OnMenuItemClickListenerC0272c f1725g = new MenuItem$OnMenuItemClickListenerC0272c();

    /* renamed from: c */
    String f1722c = f1719a;

    /* compiled from: ShareActionProvider.java */
    /* renamed from: androidx.appcompat.widget.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC0270a {
        /* renamed from: a */
        boolean m37421a(ShareActionProvider yVar, Intent intent);
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: c */
    public boolean mo34762c() {
        return true;
    }

    public ShareActionProvider(Context context) {
        super(context);
        this.f1721b = context;
    }

    /* renamed from: a */
    public void m37425a(AbstractC0270a aVar) {
        this.f1723d = aVar;
        m37422i();
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: a */
    public View mo34769a() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1721b);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.m37734a(this.f1721b, this.f1722c));
        }
        TypedValue typedValue = new TypedValue();
        this.f1721b.getTheme().resolveAttribute(C0060R.attr.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.m38901b(this.f1721b, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(C0060R.string.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(C0060R.string.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: a */
    public void mo34767a(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel a = ActivityChooserModel.m37734a(this.f1721b, this.f1722c);
        PackageManager packageManager = this.f1721b.getPackageManager();
        int b = a.m37728b();
        int min = Math.min(b, this.f1724f);
        for (int i = 0; i < min; i++) {
            ResolveInfo a2 = a.m37735a(i);
            subMenu.add(0, i, i, a2.loadLabel(packageManager)).setIcon(a2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1725g);
        }
        if (min < b) {
            SubMenu addSubMenu = subMenu.addSubMenu(0, min, min, this.f1721b.getString(C0060R.string.abc_activity_chooser_view_see_all));
            for (int i2 = 0; i2 < b; i2++) {
                ResolveInfo a3 = a.m37735a(i2);
                addSubMenu.add(0, i2, i2, a3.loadLabel(packageManager)).setIcon(a3.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1725g);
            }
        }
    }

    /* renamed from: a */
    public void m37424a(String str) {
        this.f1722c = str;
        m37422i();
    }

    /* renamed from: a */
    public void m37426a(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                m37423b(intent);
            }
        }
        ActivityChooserModel.m37734a(this.f1721b, this.f1722c).m37733a(intent);
    }

    /* compiled from: ShareActionProvider.java */
    /* renamed from: androidx.appcompat.widget.y$c */
    /* loaded from: classes.dex */
    private class MenuItem$OnMenuItemClickListenerC0272c implements MenuItem.OnMenuItemClickListener {
        MenuItem$OnMenuItemClickListenerC0272c() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            Intent b = ActivityChooserModel.m37734a(ShareActionProvider.this.f1721b, ShareActionProvider.this.f1722c).m37727b(menuItem.getItemId());
            if (b == null) {
                return true;
            }
            String action = b.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                ShareActionProvider.this.m37423b(b);
            }
            ShareActionProvider.this.f1721b.startActivity(b);
            return true;
        }
    }

    /* renamed from: i */
    private void m37422i() {
        if (this.f1723d != null) {
            if (this.f1726h == null) {
                this.f1726h = new C0271b();
            }
            ActivityChooserModel.m37734a(this.f1721b, this.f1722c).m37729a(this.f1726h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ShareActionProvider.java */
    /* renamed from: androidx.appcompat.widget.y$b */
    /* loaded from: classes.dex */
    public class C0271b implements ActivityChooserModel.AbstractC0248f {
        C0271b() {
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.AbstractC0248f
        /* renamed from: a */
        public boolean mo37420a(ActivityChooserModel cVar, Intent intent) {
            if (ShareActionProvider.this.f1723d == null) {
                return false;
            }
            ShareActionProvider.this.f1723d.m37421a(ShareActionProvider.this, intent);
            return false;
        }
    }

    /* renamed from: b */
    void m37423b(Intent intent) {
        if (Build.VERSION.SDK_INT >= 21) {
            intent.addFlags(134742016);
        } else {
            intent.addFlags(524288);
        }
    }
}
