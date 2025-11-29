package co.tinode.tinodesdk.basic;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.basic.LoadingDialog;
import co.tinode.tinodesdk.basic.network.NetBroadcastReceiver;

/* loaded from: classes2.dex */
public abstract class JCCoreBasicActivity extends AppCompatActivity implements NetBroadcastReceiver.NetChangeListener {
    private LoadingDialog loadingDialog;
    private int netType;
    private Toast toast;
    private WaitDialog waitDialog;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppManager.getInst().pushActivity(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AppManager.getInst().popActivity(this);
    }

    public void showWaitDialog() {
        if (this.waitDialog == null) {
            this.waitDialog = new WaitDialog(this);
        }
        runOnUiThread(new Runnable() { // from class: co.tinode.tinodesdk.basic.JCCoreBasicActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JCCoreBasicActivity.this.waitDialog.showDialog();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void hideWwatDialog() {
        if (this.waitDialog != null) {
            runOnUiThread(new Runnable() { // from class: co.tinode.tinodesdk.basic.JCCoreBasicActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JCCoreBasicActivity.this.waitDialog.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public void showLoadingDialog(final LoadingDialog.LoadingType loadingType, final String str) {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this);
        }
        runOnUiThread(new Runnable() { // from class: co.tinode.tinodesdk.basic.JCCoreBasicActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JCCoreBasicActivity.this.loadingDialog.showDialog(loadingType, str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void hideLoadingDialog() {
        if (this.loadingDialog != null) {
            runOnUiThread(new Runnable() { // from class: co.tinode.tinodesdk.basic.JCCoreBasicActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JCCoreBasicActivity.this.loadingDialog.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public void showToast(String str) {
        if (this.toast == null) {
            this.toast = Toast.makeText(this, "", 0);
        }
        Toast toast = this.toast;
        toast.setText("" + str);
        this.toast.show();
    }

    public void listenerNetwork() {
        NetBroadcastReceiver.setListener(this);
    }

    public void onChangeListener(int i) {
        this.netType = i;
        Log.i("netType", "netType:" + i);
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (configuration.fontScale != 1.0f) {
            getResources();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        if (resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        return resources;
    }

    public void hideSoftInput() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
        }
    }

    public void hideSoftInput(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        JCCoreApplication.setCurrentContext(this);
    }
}
