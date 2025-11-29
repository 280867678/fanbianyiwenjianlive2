package cd;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.support.p019v4.view.ActionProvider;
import android.support.p022v7.widget.ActivityChooserView;
import android.util.TypedValue;
import android.view.SubMenu;
import android.view.View;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̙̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22613 extends ActionProvider {
    public static final String DEFAULT_SHARE_HISTORY_FILE_NAME = "share_history.xml";

    /* renamed from: ̙̙̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68478 = 4;
    final Context mContext;

    /* renamed from: ̖̖̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private AbstractC22727 f68479;

    /* renamed from: ̖̖̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    AbstractC22619 f68480;

    /* renamed from: ̖̙̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68481 = 4;

    /* renamed from: ̙̙̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    private final MenuItem$OnMenuItemClickListenerC22617 f68483 = new MenuItem$OnMenuItemClickListenerC22617(this);

    /* renamed from: ̙̙̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    String f68482 = CryptoBox.decrypt("F448DA97A74D29BB4CEAB393E05DDB9A26145C00F494B7D9");

    @Override // android.support.p019v4.view.ActionProvider
    public boolean hasSubMenu() {
        return true;
    }

    public C22613(Context context) {
        super(context);
        this.mContext = context;
    }

    /* renamed from: ̗ */
    public void m69297(AbstractC22619 r1) {
        this.f68480 = r1;
        m72967();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public View onCreateActionView() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.mContext);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(C22719.m69160(this.mContext, this.f68482));
        }
        TypedValue typedValue = new TypedValue();
        this.mContext.getTheme().resolveAttribute(C22897.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(C22835.getDrawable(this.mContext, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(C22832.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(C22832.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    @Override // android.support.p019v4.view.ActionProvider
    public void onPrepareSubMenu(SubMenu subMenu) {
        subMenu.clear();
        C22719 r0 = C22719.m69160(this.mContext, this.f68482);
        PackageManager packageManager = this.mContext.getPackageManager();
        int i = r0.m73129();
        int min = Math.min(i, this.f68481);
        for (int i2 = 0; i2 < min; i2++) {
            ResolveInfo resolveInfo = r0.m73130(i2);
            subMenu.add(0, i2, i2, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setOnMenuItemClickListener(this.f68483);
        }
        if (min < i) {
            SubMenu addSubMenu = subMenu.addSubMenu(0, min, min, this.mContext.getString(C22832.abc_activity_chooser_view_see_all));
            for (int i3 = 0; i3 < i; i3++) {
                ResolveInfo resolveInfo2 = r0.m73130(i3);
                addSubMenu.add(0, i3, i3, resolveInfo2.loadLabel(packageManager)).setIcon(resolveInfo2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f68483);
            }
        }
    }

    public void setShareHistoryFileName(String str) {
        this.f68482 = str;
        m72967();
    }

    public void setShareIntent(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672CC883835ACD83E891AD3799AF97A67F7").equals(action) || CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672CC883835ACD83E893F4CDB3C3CBF06C7FC7B4DD16AA7CF4F").equals(action)) {
                m69296(intent);
            }
        }
        C22719.m69160(this.mContext, this.f68482).setIntent(intent);
    }

    /* renamed from: ̗̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private void m72967() {
        if (this.f68480 != null) {
            if (this.f68479 == null) {
                this.f68479 = new C22618(this);
            }
            C22719.m69160(this.mContext, this.f68482).m69157(this.f68479);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗ */
    public void m69296(Intent intent) {
        if (Build.VERSION.SDK_INT >= 21) {
            intent.addFlags(134742016);
        } else {
            intent.addFlags(524288);
        }
    }
}
