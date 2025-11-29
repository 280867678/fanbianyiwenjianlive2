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
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;
import com.lody.virtual.helper.memory.SKWinNTUtils;

/* loaded from: classes.dex */
public class ShareActionProvider extends ActionProvider {

    /* renamed from: d */
    public int f1269d;

    /* renamed from: e */
    public final ShareMenuItemOnMenuItemClickListener f1270e;

    /* renamed from: f */
    public final Context f1271f;

    /* renamed from: g */
    public String f1272g;

    /* renamed from: h */
    public OnShareTargetSelectedListener f1273h;

    /* loaded from: classes.dex */
    public interface OnShareTargetSelectedListener {
        /* renamed from: a */
        boolean m41732a(ShareActionProvider shareActionProvider, Intent intent);
    }

    /* loaded from: classes.dex */
    private class ShareActivityChooserModelPolicy implements ActivityChooserModel.OnChooseActivityListener {
        public final /* synthetic */ ShareActionProvider this$0;

        @Override // androidx.appcompat.widget.ActivityChooserModel.OnChooseActivityListener
        /* renamed from: a */
        public boolean mo41731a(ActivityChooserModel activityChooserModel, Intent intent) {
            ShareActionProvider shareActionProvider = this.this$0;
            OnShareTargetSelectedListener onShareTargetSelectedListener = shareActionProvider.f1273h;
            if (onShareTargetSelectedListener == null) {
                return false;
            }
            onShareTargetSelectedListener.m41732a(shareActionProvider, intent);
            return false;
        }
    }

    /* loaded from: classes.dex */
    private class ShareMenuItemOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        public final /* synthetic */ ShareActionProvider this$0;

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ShareActionProvider shareActionProvider = this.this$0;
            Intent a = ActivityChooserModel.m42116a(shareActionProvider.f1271f, shareActionProvider.f1272g).m42117a(menuItem.getItemId());
            if (a == null) {
                return true;
            }
            String action = a.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                this.this$0.m41733a(a);
            }
            this.this$0.f1271f.startActivity(a);
            return true;
        }
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: a */
    public void mo39768a(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel a = ActivityChooserModel.m42116a(this.f1271f, this.f1272g);
        PackageManager packageManager = this.f1271f.getPackageManager();
        int b = a.m42113b();
        int min = Math.min(b, this.f1269d);
        for (int i = 0; i < min; i++) {
            ResolveInfo b2 = a.m42112b(i);
            subMenu.add(0, i, i, b2.loadLabel(packageManager)).setIcon(b2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1270e);
        }
        if (min < b) {
            SubMenu addSubMenu = subMenu.addSubMenu(0, min, min, this.f1271f.getString(C0072R.string.abc_activity_chooser_view_see_all));
            for (int i2 = 0; i2 < b; i2++) {
                ResolveInfo b3 = a.m42112b(i2);
                addSubMenu.add(0, i2, i2, b3.loadLabel(packageManager)).setIcon(b3.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1270e);
            }
        }
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: a */
    public boolean mo39770a() {
        return true;
    }

    @Override // androidx.core.view.ActionProvider
    /* renamed from: c */
    public View mo39763c() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1271f);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.m42116a(this.f1271f, this.f1272g));
        }
        TypedValue typedValue = new TypedValue();
        this.f1271f.getTheme().resolveAttribute(C0072R.attr.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.m42475c(this.f1271f, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(C0072R.string.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(C0072R.string.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    /* renamed from: a */
    public void m41733a(Intent intent) {
        if (Build.VERSION.SDK_INT >= 21) {
            intent.addFlags(134742016);
        } else {
            intent.addFlags(SKWinNTUtils.MEM_RESET);
        }
    }
}
