package com.slzhibo.library.ui.activity.home;

import android.os.Build.VERSION;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.slzhibo.library.utils.ConstantUtils;

public class TransparentDialogActivity extends AppCompatActivity {
    public static final String DIALOG_TYPE_AUTH = "AnchorAuth";
    public static final String DIALOG_TYPE_WARN = "Warn";
    private BaseDialogFragment baseDialogFragment;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        setContentView(R.layout.fq_activity_transparent_dialog);
        this.baseDialogFragment = getBaseDialogFragment(getIntent().getStringExtra(ConstantUtils.RESULT_FLAG));
        bundle = this.baseDialogFragment;
        if (bundle != null) {
            bundle.show(getSupportFragmentManager());
            this.baseDialogFragment.setOnDismissListener(new DialogDismissListener() {
                public void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
                    TransparentDialogActivity.this.finish();
                }
            });
        }
    }

    public void finish() {
        super.finish();
        if (VERSION.SDK_INT >= 16) {
            overridePendingTransition(0, 0);
        }
    }

    private BaseDialogFragment getBaseDialogFragment(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 2688678) {
            if (hashCode == 695832093) {
                if (str.equals(DIALOG_TYPE_AUTH) != null) {
                    str = null;
                    if (str != null) {
                        return AnchorAuthDialog.newInstance();
                    }
                    if (str != 1) {
                        return null;
                    }
                    return WarnDialog.newInstance(WarnDialog.FROZEN_TIP);
                }
            }
        } else if (str.equals(DIALOG_TYPE_WARN) != null) {
            str = true;
            if (str != null) {
                return AnchorAuthDialog.newInstance();
            }
            if (str != 1) {
                return WarnDialog.newInstance(WarnDialog.FROZEN_TIP);
            }
            return null;
        }
        str = -1;
        if (str != null) {
            return AnchorAuthDialog.newInstance();
        }
        if (str != 1) {
            return null;
        }
        return WarnDialog.newInstance(WarnDialog.FROZEN_TIP);
    }
}
