package com.slzhibo.library.p018ui.activity.home;

import android.os.Build;
import android.os.Bundle;
import android.support.p004v7.app.AppCompatActivity;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: com.slzhibo.library.ui.activity.home.TransparentDialogActivity */
/* loaded from: classes2.dex */
public class TransparentDialogActivity extends AppCompatActivity {

    /* renamed from: b */
    public BaseDialogFragment f4758b;

    /* renamed from: com.slzhibo.library.ui.activity.home.TransparentDialogActivity$a */
    /* loaded from: classes2.dex */
    public class C1998a implements BaseRxDialogFragment.AbstractC2793a {
        public C1998a() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment.AbstractC2793a
        /* renamed from: a */
        public void mo4312a(BaseRxDialogFragment baseRxDialogFragment) {
            TransparentDialogActivity.this.finish();
        }
    }

    /* renamed from: c */
    public final BaseDialogFragment m18263c(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != 2688678) {
            if (hashCode == 695832093 && str.equals("AnchorAuth")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("Warn")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            return AnchorAuthDialog.newInstance();
        }
        if (c != 1) {
            return null;
        }
        return WarnDialog.m14685a("FROZEN_TIP");
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 16) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(67108864);
        setContentView(R$layout.fq_activity_transparent_dialog);
        this.f4758b = m18263c(getIntent().getStringExtra(ConstantUtils.RESULT_FLAG));
        BaseDialogFragment baseDialogFragment = this.f4758b;
        if (baseDialogFragment != null) {
            baseDialogFragment.show(getSupportFragmentManager());
            this.f4758b.setOnDismissListener(new C1998a());
        }
    }
}
