package com.niming.framework.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.github.anzewei.parallaxbacklayout.ParallaxHelper;
import com.github.anzewei.parallaxbacklayout.p176a.ITransform;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;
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

    public boolean enableSlideClose() {
        return true;
    }

    public int getEdgeDirection() {
        return 1;
    }

    protected abstract Builder getPageBuilder();

    public int getSlideLayoutType() {
        return 0;
    }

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
        if (enableSlideClose()) {
            ParallaxBackLayout a = ParallaxHelper.m26507a(this, true);
            a.setEdgeMode(1);
            a.setEdgeFlag(getEdgeDirection());
            a.m26441a(getSlideLayoutType(), (ITransform) null);
            a.setSlideCallback(new ParallaxBackLayout.AbstractC2413b() { // from class: com.niming.framework.base.BaseActivity.1
                @Override // com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.AbstractC2413b
                /* renamed from: a */
                public void mo12132a(float f) {
                }

                @Override // com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.AbstractC2413b
                /* renamed from: a */
                public void mo12131a(int i) {
                    KeyboardUtils.m30787b(BaseActivity.this.getWindow().getDecorView());
                }
            });
        }
        int viewRes = getViewRes();
        if (viewRes != 0) {
            setContentView(viewRes);
        }
        this.activity = this;
        this.loadingDialogFragment = new LoadingDialogFragment.C5202a().m11549a(true).m11553a();
        this.pageStatusHelper = new PageStatusHelper(this, getPageBuilder());
        this.pageStatusHelper.m4944a((OnErrorClickListener) this);
        init();
        initView(bundle);
    }

    public void showDialog() {
        this.loadingDialogFragment.m11560a(this.activity);
    }

    public void showDialog(String str) {
        this.loadingDialogFragment.m11559a(this.activity, str);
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
        this.pageStatusHelper.m4950a(view);
        this.pageStatusHelper.m4952a(2);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusComplete() {
        this.pageStatusHelper.m4952a(5);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusError() {
        this.pageStatusHelper.m4952a(0);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusEmpty() {
        this.pageStatusHelper.m4952a(4);
    }

    @Override // com.niming.framework.base.IStatus
    public void setStatusNetworkError() {
        this.pageStatusHelper.m4952a(3);
    }
}
