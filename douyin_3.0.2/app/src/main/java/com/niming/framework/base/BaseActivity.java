package com.niming.framework.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.niming.framework.net.NetLoadingListener;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.smartcity.commonbase.widget.pagestatus.Builder;
import com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener;
import com.smartcity.commonbase.widget.pagestatus.PageStatusHelper;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public abstract class BaseActivity extends AppCompatActivity implements IActivity, IStatus, NetLoadingListener, OnErrorClickListener {
    protected Activity activity;
    private LoadingDialogFragment loadingDialogFragment;
    protected PageStatusHelper pageStatusHelper;
    protected final String TAG = getClass().getSimpleName();
    protected int currentPage = 1;

    protected abstract Builder getPageBuilder();

    @Override // com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(Object obj) {
    }

    @Override // com.niming.framework.base.IActivity
    public boolean useEventBus() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        supportRequestWindowFeature(1);
        int viewRes = getViewRes();
        if (viewRes != 0) {
            setContentView(viewRes);
        }
        this.activity = this;
        this.loadingDialogFragment = new LoadingDialogFragment.C4797a().m9194a(true).m9198a();
        this.pageStatusHelper = new PageStatusHelper(this, getPageBuilder());
        this.pageStatusHelper.m5028a((OnErrorClickListener) this);
        init();
        initView(bundle);
    }

    public void showDialog() {
        this.loadingDialogFragment.m9200c(this.activity);
    }

    public void showDialog(String str) {
        this.loadingDialogFragment.m9205a(this.activity, str);
    }

    public void dismissDialog() {
        this.loadingDialogFragment.dismissAllowingStateLoss();
    }

    @Override // com.niming.framework.net.NetLoadingListener
    public void onNetStart(String str) {
        showDialog(str);
    }

    @Override // com.niming.framework.net.NetLoadingListener
    public void onNetFinish() {
        dismissDialog();
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusLoading(View view) {
        this.pageStatusHelper.m5034a(view);
        this.pageStatusHelper.m5036a(2);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusComplete() {
        this.pageStatusHelper.m5036a(5);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusError() {
        this.pageStatusHelper.m5036a(0);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusEmpty() {
        this.pageStatusHelper.m5036a(4);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusNetworkError() {
        this.pageStatusHelper.m5036a(3);
    }
}
