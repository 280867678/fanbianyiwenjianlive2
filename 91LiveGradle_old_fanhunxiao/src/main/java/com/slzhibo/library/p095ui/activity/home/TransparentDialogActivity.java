package com.slzhibo.library.p095ui.activity.home;

import android.os.Build;
import android.os.Bundle;
import android.support.p005v7.app.AppCompatActivity;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p095ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.p095ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: com.slzhibo.library.ui.activity.home.TransparentDialogActivity */
public class TransparentDialogActivity extends AppCompatActivity {
    private BaseDialogFragment baseDialogFragment;

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.ComponentActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(67108864);
        setContentView(R$layout.fq_activity_transparent_dialog);
        this.baseDialogFragment = getBaseDialogFragment(getIntent().getStringExtra(ConstantUtils.RESULT_FLAG));
        BaseDialogFragment baseDialogFragment2 = this.baseDialogFragment;
        if (baseDialogFragment2 != null) {
            baseDialogFragment2.show(getSupportFragmentManager());
            this.baseDialogFragment.setOnDismissListener(new BaseRxDialogFragment.DialogDismissListener() {
                /* class com.slzhibo.library.p095ui.activity.home.TransparentDialogActivity.C29091 */

                @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener
                public void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                    TransparentDialogActivity.this.finish();
                }
            });
        }
    }

    public void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 16) {
            overridePendingTransition(0, 0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0035  */
    private BaseDialogFragment getBaseDialogFragment(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != 2688678) {
            if (hashCode == 695832093 && str.equals("AnchorAuth")) {
                c = 0;
                if (c == 0) {
                    return AnchorAuthDialog.newInstance();
                }
                if (c != 1) {
                    return null;
                }
                return WarnDialog.newInstance("FROZEN_TIP");
            }
        } else if (str.equals("Warn")) {
            c = 1;
            if (c == 0) {
            }
        }
        c = 65535;
        if (c == 0) {
        }
    }
}
