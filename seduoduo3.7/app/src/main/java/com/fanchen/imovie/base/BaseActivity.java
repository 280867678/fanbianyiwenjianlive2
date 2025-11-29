package com.fanchen.imovie.base;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDelegate;
import butterknife.ButterKnife;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.IMovieAppliction;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes.dex */
public abstract class BaseActivity extends SwipeBackActivity {

    /* renamed from: t */
    public View f12776t;
    public IMovieAppliction appliction = AbstractMovieApplication.app;

    /* renamed from: u */
    public long f12777u = System.currentTimeMillis();

    /* renamed from: v */
    public boolean f12778v = false;

    /* renamed from: w */
    public List<BroadcastReceiver> f12779w = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class InflaterRunnable implements Runnable {

        /* renamed from: a */
        public View f12787a;

        /* renamed from: b */
        public Bundle f12788b;

        /* renamed from: c */
        public LayoutInflater f12789c;

        /* renamed from: d */
        public SoftReference<BaseActivity> f12790d;

        public InflaterRunnable(BaseActivity baseActivity, View view, Bundle bundle, LayoutInflater layoutInflater) {
            this.f12790d = new SoftReference<>(baseActivity);
            this.f12787a = view;
            this.f12788b = bundle;
            this.f12789c = layoutInflater;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseActivity baseActivity = this.f12790d.get();
            if (baseActivity != null && !baseActivity.f12778v) {
                baseActivity.m31611a(this.f12787a);
                baseActivity.mo10678a(this.f12788b, this.f12789c);
                baseActivity.mo31586j();
            }
        }
    }

    /* renamed from: a */
    public void mo10678a(Bundle bundle, LayoutInflater layoutInflater) {
    }

    /* renamed from: a */
    public void m31611a(View view) {
    }

    @Override // android.app.Activity
    public void finish() {
        long currentTimeMillis = System.currentTimeMillis();
        if (!m31605h() || currentTimeMillis - this.f12777u <= 2000) {
            super.finish();
            overridePendingTransition(R.anim.tran_pre_in, R.anim.tran_pre_out);
            return;
        }
        showToast(getString(R.string.finish_hit));
        this.f12777u = currentTimeMillis;
    }

    /* renamed from: g */
    public abstract int mo10656g();

    public String getEditTextString(EditText editText) {
        return editText == null ? "" : editText.getText().toString().trim();
    }

    /* renamed from: h */
    public boolean m31605h() {
        return false;
    }

    /* renamed from: i */
    public boolean m31604i() {
        return false;
    }

    /* renamed from: j */
    public void mo31586j() {
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IMovieAppliction iMovieAppliction = AbstractMovieApplication.app;
        if (iMovieAppliction == null) {
            iMovieAppliction = (IMovieAppliction) getApplication();
        }
        this.appliction = iMovieAppliction;
        IMovieAppliction iMovieAppliction2 = this.appliction;
        if (iMovieAppliction2 != null) {
            iMovieAppliction2.addActivity(this);
        }
        this.f12778v = false;
        m31613a(bundle);
        int i = 1;
        try {
            AppCompatDelegate.m42671d(1);
            getWindow().getDecorView().setSystemUiVisibility(8192);
            if (!PreferenceManager.getDefaultSharedPreferences(this).getBoolean("swith_mode", true)) {
                i = 2;
            }
            AppCompatDelegate.m42671d(i);
        } catch (NoSuchMethodError unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f12778v = true;
        for (BroadcastReceiver broadcastReceiver : this.f12779w) {
            try {
                super.unregisterReceiver(broadcastReceiver);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f12779w.clear();
        if (m31604i()) {
            EventBus.m420a().m404c(this);
        }
        IMovieAppliction iMovieAppliction = this.appliction;
        if (iMovieAppliction != null) {
            iMovieAppliction.removeActivity(this);
        }
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        onNewIntent(new Intent());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        onNewIntent(new Intent());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            if (this.f12779w.contains(broadcastReceiver)) {
                return null;
            }
            this.f12779w.add(broadcastReceiver);
            return super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void showSnackbar(View view, CharSequence charSequence, int i) {
        showSnackbar(view, charSequence, i, null, null);
    }

    public void showToast(int i) {
        showToast(getResources().getString(i));
    }

    public void startActivity(Class<?> cls) {
        startActivity(new Intent(this, cls));
    }

    public void startService(Class<?> cls) {
        startService(new Intent(this, cls));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        try {
            if (this.f12779w.contains(broadcastReceiver)) {
                this.f12779w.remove(broadcastReceiver);
                super.unregisterReceiver(broadcastReceiver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showSnackbar(View view, CharSequence charSequence) {
        showSnackbar(view, charSequence, -1, null, null);
    }

    public void startActivity(Class<?> cls, Bundle bundle) {
        Intent intent = new Intent(this, cls);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void startService(Class<?> cls, Bundle bundle) {
        Intent intent = new Intent(this, cls);
        intent.putExtras(bundle);
        startService(intent);
    }

    public void showSnackbar(CharSequence charSequence) {
        View view = this.f12776t;
        if (view != null) {
            showSnackbar(view, charSequence, -1, null, null);
        }
    }

    public void showToast(CharSequence charSequence) {
        showToast(charSequence, 0);
    }

    /* renamed from: a */
    public final void m31613a(Bundle bundle) {
        LayoutInflater layoutInflater = getLayoutInflater();
        this.f12776t = m31612a(layoutInflater, mo10656g());
        View view = this.f12776t;
        if (view != null) {
            setContentView(view);
            ButterKnife.m36115a(this);
            View view2 = this.f12776t;
            view2.post(new InflaterRunnable(this, view2, bundle, layoutInflater));
        }
    }

    public void showToast(int i, int i2) {
        showToast(getResources().getString(i), i2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        try {
            if (this.f12779w.contains(broadcastReceiver)) {
                return null;
            }
            this.f12779w.add(broadcastReceiver);
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void showSnackbar(View view, CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        showSnackbar(view, charSequence, -1, charSequence2, onClickListener);
    }

    public void showSnackbar(final View view, final CharSequence charSequence, final int i, final CharSequence charSequence2, final View.OnClickListener onClickListener) {
        if ("main".equals(Thread.currentThread().getName())) {
            m31610a(view, charSequence, i, charSequence2, onClickListener);
        } else {
            runOnUiThread(new Runnable() { // from class: com.fanchen.imovie.base.BaseActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    BaseActivity.this.m31610a(view, charSequence, i, charSequence2, onClickListener);
                }
            });
        }
    }

    public void showToast(final CharSequence charSequence, final int i) {
        if ("main".equals(Thread.currentThread().getName())) {
            m31606a(charSequence, i);
        } else {
            runOnUiThread(new Runnable() { // from class: com.fanchen.imovie.base.BaseActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    BaseActivity.this.m31606a(charSequence, i);
                }
            });
        }
    }

    /* renamed from: a */
    public View m31612a(LayoutInflater layoutInflater, int i) {
        if (i <= 0) {
            return null;
        }
        return layoutInflater.inflate(i, (ViewGroup) null, false);
    }

    /* renamed from: a */
    public final void m31606a(CharSequence charSequence, int i) {
        Toast.makeText(this, charSequence, i).show();
    }

    /* renamed from: a */
    public final void m31610a(View view, CharSequence charSequence, int i, CharSequence charSequence2, View.OnClickListener onClickListener) {
        Snackbar.m19862a(view, charSequence, i).m19860a(charSequence2, onClickListener).mo19857r();
    }
}
