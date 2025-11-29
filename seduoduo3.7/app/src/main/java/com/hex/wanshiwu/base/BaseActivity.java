package com.hex.wanshiwu.base;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.appcompat.app.AppCompatDelegate;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.aiyouni.sdd67.R;
import java.lang.ref.WeakReference;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;

/* loaded from: classes2.dex */
public abstract class BaseActivity extends SwipeBackActivity {

    /* renamed from: t */
    public BaseActivity f28529t;

    /* renamed from: u */
    public Unbinder f28530u;

    /* renamed from: v */
    public WeakReference<BaseActivity> f28531v;

    /* renamed from: w */
    public ProgressDialog f28532w;

    /* renamed from: b */
    public int mo14975b(int i) {
        if (i != -1) {
            setContentView(i);
        }
        return i;
    }

    public void dismissProgressDialog() {
        ProgressDialog progressDialog = this.f28532w;
        if (progressDialog != null && progressDialog.isShowing()) {
            try {
                this.f28532w.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: g */
    public abstract int mo14862g();

    public BaseActivity getContext() {
        WeakReference<BaseActivity> weakReference = this.f28531v;
        if (weakReference != null && weakReference.get() != null) {
            return this.f28531v.get();
        }
        this.f28531v = new WeakReference<>(this.f28529t);
        return this.f28531v.get();
    }

    /* renamed from: h */
    public abstract void mo14861h();

    /* renamed from: i */
    public abstract void mo14860i();

    /* renamed from: j */
    public final void m14976j() {
        WeakReference<BaseActivity> weakReference = this.f28531v;
        if (weakReference != null) {
            weakReference.clear();
            this.f28531v.enqueue();
            this.f28531v = null;
        }
        this.f28529t = null;
        System.gc();
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i = 1;
        if (!PreferenceManager.getDefaultSharedPreferences(this).getBoolean("swith_mode", true)) {
            i = 2;
        }
        AppCompatDelegate.m42671d(i);
        super.onCreate(bundle);
        this.f28529t = this;
        mo14975b(mo14862g());
        this.f28530u = ButterKnife.m36115a(this);
        mo14860i();
        mo14861h();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f28530u.mo8934a();
        m14976j();
        super.onDestroy();
    }

    public void showProgressDialog(String str) {
        try {
            if (this.f28532w == null) {
                this.f28532w = new ProgressDialog(this, R.style.AlertDialogCustom);
                this.f28532w.setProgressStyle(0);
                this.f28532w.setIndeterminate(false);
                this.f28532w.setCancelable(false);
            }
            this.f28532w.setMessage(str);
            if (!isFinishing()) {
                this.f28532w.show();
            }
        } catch (Exception unused) {
        }
    }

    public void showProgressDialog() {
        showProgressDialog("请稍候...");
    }
}
