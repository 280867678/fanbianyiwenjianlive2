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
    public static final String f1712a = "share_history.xml";

    /* renamed from: e */
    private static final int f1713e = 4;

    /* renamed from: b */
    final Context f1714b;

    /* renamed from: d */
    AbstractC0275a f1716d;

    /* renamed from: h */
    private ActivityChooserModel.AbstractC0252f f1719h;

    /* renamed from: f */
    private int f1717f = 4;

    /* renamed from: g */
    private final MenuItem$OnMenuItemClickListenerC0277c f1718g = new MenuItem$OnMenuItemClickListenerC0277c();

    /* renamed from: c */
    String f1715c = f1712a;

    /* compiled from: ShareActionProvider.java */
    /* renamed from: androidx.appcompat.widget.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC0275a {
        /* renamed from: a */
        boolean m42343a(ShareActionProvider yVar, Intent intent);
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: c */
    public boolean mo38479c() {
        return true;
    }

    public ShareActionProvider(Context context) {
        super(context);
        this.f1714b = context;
    }

    /* renamed from: a */
    public void m42347a(AbstractC0275a aVar) {
        this.f1716d = aVar;
        m42344i();
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: a */
    public View mo38486a() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1714b);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.m42654a(this.f1714b, this.f1715c));
        }
        TypedValue typedValue = new TypedValue();
        this.f1714b.getTheme().resolveAttribute(C0060R.attr.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.m43834b(this.f1714b, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(C0060R.string.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(C0060R.string.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: a */
    public void mo38484a(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel a = ActivityChooserModel.m42654a(this.f1714b, this.f1715c);
        PackageManager packageManager = this.f1714b.getPackageManager();
        int b = a.m42648b();
        int min = Math.min(b, this.f1717f);
        for (int i = 0; i < min; i++) {
            ResolveInfo a2 = a.m42655a(i);
            subMenu.add(0, i, i, a2.loadLabel(packageManager)).setIcon(a2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1718g);
        }
        if (min < b) {
            SubMenu addSubMenu = subMenu.addSubMenu(0, min, min, this.f1714b.getString(C0060R.string.abc_activity_chooser_view_see_all));
            for (int i2 = 0; i2 < b; i2++) {
                ResolveInfo a3 = a.m42655a(i2);
                addSubMenu.add(0, i2, i2, a3.loadLabel(packageManager)).setIcon(a3.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1718g);
            }
        }
    }

    /* renamed from: a */
    public void m42346a(String str) {
        this.f1715c = str;
        m42344i();
    }

    /* renamed from: a */
    public void m42348a(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                m42345b(intent);
            }
        }
        ActivityChooserModel.m42654a(this.f1714b, this.f1715c).m42653a(intent);
    }

    /* compiled from: ShareActionProvider.java */
    /* renamed from: androidx.appcompat.widget.y$c */
    /* loaded from: classes.dex */
    private class MenuItem$OnMenuItemClickListenerC0277c implements MenuItem.OnMenuItemClickListener {
        MenuItem$OnMenuItemClickListenerC0277c() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            Intent b = ActivityChooserModel.m42654a(ShareActionProvider.this.f1714b, ShareActionProvider.this.f1715c).m42647b(menuItem.getItemId());
            if (b == null) {
                return true;
            }
            String action = b.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                ShareActionProvider.this.m42345b(b);
            }
            ShareActionProvider.this.f1714b.startActivity(b);
            return true;
        }
    }

    /* renamed from: i */
    private void m42344i() {
        if (this.f1716d != null) {
            if (this.f1719h == null) {
                this.f1719h = new C0276b();
            }
            ActivityChooserModel.m42654a(this.f1714b, this.f1715c).m42649a(this.f1719h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ShareActionProvider.java */
    /* renamed from: androidx.appcompat.widget.y$b */
    /* loaded from: classes.dex */
    public class C0276b implements ActivityChooserModel.AbstractC0252f {
        C0276b() {
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.AbstractC0252f
        /* renamed from: a */
        public boolean mo42342a(ActivityChooserModel cVar, Intent intent) {
            if (ShareActionProvider.this.f1716d == null) {
                return false;
            }
            ShareActionProvider.this.f1716d.m42343a(ShareActionProvider.this, intent);
            return false;
        }
    }

    /* renamed from: b */
    void m42345b(Intent intent) {
        if (Build.VERSION.SDK_INT >= 21) {
            intent.addFlags(134742016);
        } else {
            intent.addFlags(524288);
        }
    }
}
