package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import cn.bertsir.zbar.CameraPreview;
import cn.bertsir.zbar.QrConfig;
import cn.bertsir.zbar.ScanCallback;
import cn.bertsir.zbar.format_control.BarcodeFormat;
import cn.bertsir.zbar.format_control.BarcodeType;
import cn.bertsir.zbar.p006Qr.ScanResult;
import cn.bertsir.zbar.p006Qr.Symbol;
import cn.bertsir.zbar.utils.QRUtils;
import cn.bertsir.zbar.view.ScanView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.util.C1050l;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.ScanLoginContract;
import com.seven.movie.user.mvp.presenter.ScanLoginPresenter;
import com.seven.movie.user.p112di.component.DaggerScanLoginComponent;
import com.seven.movie.user.p112di.module.ScanLoginModule;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_SCAN_LOGIN)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0014J\b\u0010\u0015\u001a\u00020\fH\u0002J\b\u0010\u0016\u001a\u00020\fH\u0014J\b\u0010\u0017\u001a\u00020\fH\u0014J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\nH\u0016J\"\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\fH\u0014J\b\u0010 \u001a\u00020\fH\u0014J\b\u0010!\u001a\u00020\fH\u0014J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0012H\u0016J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0012H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m231d2 = {"Lcom/seven/movie/user/mvp/ui/activity/ScanLoginActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/ScanLoginPresenter;", "Lcom/seven/movie/user/mvp/contract/ScanLoginContract$View;", "()V", "qrConfig", "Lcn/bertsir/zbar/QrConfig;", C1050l.f661c, "Lcn/bertsir/zbar/ScanCallback;", "startScan", "", "clearAndRest", "", "configQr", "decodeFinish", "brand", "", "token", "", "finish", "getLayoutId", "initConfig", "initTitleBarView", "initWidget", "loginSuccess", "isLogin", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onPause", "onResume", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showMessage", EventBusHub.RED.MESSAGE, "startWithWeb", "url", "module_user_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.ScanLoginActivity */
/* loaded from: classes6.dex */
public final class ScanLoginActivity extends HLWBaseActivity<ScanLoginPresenter> implements ScanLoginContract.View {
    private HashMap _$_findViewCache;
    private QrConfig qrConfig;
    private final ScanCallback result = new ScanCallback() { // from class: com.seven.movie.user.mvp.ui.activity.ScanLoginActivity$result$1
        @Override // cn.bertsir.zbar.ScanCallback
        public final void onScanResult(final ScanResult scanResult) {
            boolean z;
            z = ScanLoginActivity.this.startScan;
            if (!z) {
                ScanLoginActivity.this.startScan = true;
                if (((CameraPreview) ScanLoginActivity.this._$_findCachedViewById(C5749R.C5754id.cp_preview)) != null) {
                    ((CameraPreview) ScanLoginActivity.this._$_findCachedViewById(C5749R.C5754id.cp_preview)).setFlash(false);
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.seven.movie.user.mvp.ui.activity.ScanLoginActivity$result$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScanLoginPresenter access$getMPresenter$p = ScanLoginActivity.access$getMPresenter$p(ScanLoginActivity.this);
                        if (access$getMPresenter$p != null) {
                            String str = scanResult.result;
                            Intrinsics.checkNotNullExpressionValue(str, "it.result");
                            access$getMPresenter$p.handleResult(str);
                        }
                    }
                });
            }
        }
    };
    private boolean startScan;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public static final /* synthetic */ ScanLoginPresenter access$getMPresenter$p(ScanLoginActivity scanLoginActivity) {
        return (ScanLoginPresenter) scanLoginActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerScanLoginComponent.builder().appComponent(appComponent).scanLoginModule(new ScanLoginModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        initConfig();
        return C5749R.C5756layout.activity_scan_login;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        TitleTheme titleTheme = this.mTitleBarView;
        if (titleTheme != null) {
            titleTheme.hasNoTitle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        TextView textView;
        super.initWidget();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        String str = null;
        String name = sessionBrand != null ? sessionBrand.getName() : null;
        TextView textView2 = (TextView) _$_findCachedViewById(C5749R.C5754id.tv_up_tips);
        if (textView2 != null) {
            textView2.setText("扫描二维码,登录" + name + "上传系统");
        }
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "SessionManager.getDefault()");
        SessionBrand sessionBrand2 = sessionManager2.getSessionBrand();
        if (sessionBrand2 != null) {
            str = sessionBrand2.getWebUpVideoDomain();
        }
        if (str != null) {
            if ((str.length() > 0) && (textView = (TextView) _$_findCachedViewById(C5749R.C5754id.tv_up_tips2)) != null) {
                textView.setText("在电脑浏览器输入网址: " + str);
            }
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(C5749R.C5754id.iv_scan_back);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ScanLoginActivity$initWidget$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScanLoginActivity.this.onBackPressed();
                }
            });
        }
        QrConfig qrConfig = this.qrConfig;
        if (qrConfig != null) {
            int i = qrConfig.scan_view_type;
            ScanView scanView = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
            if (scanView != null) {
                scanView.setType(i);
            }
        }
        QrConfig qrConfig2 = this.qrConfig;
        if (qrConfig2 != null) {
            int i2 = qrConfig2.CORNER_COLOR;
            ScanView scanView2 = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
            if (scanView2 != null) {
                scanView2.setCornerColor(i2);
            }
        }
        QrConfig qrConfig3 = this.qrConfig;
        if (qrConfig3 != null) {
            int i3 = qrConfig3.line_speed;
            ScanView scanView3 = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
            if (scanView3 != null) {
                scanView3.setLineSpeed(i3);
            }
        }
        QrConfig qrConfig4 = this.qrConfig;
        if (qrConfig4 != null) {
            int line_color = qrConfig4.getLINE_COLOR();
            ScanView scanView4 = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
            if (scanView4 != null) {
                scanView4.setLineColor(line_color);
            }
        }
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5749R.C5754id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.setScanCallback(this.result);
        }
        ScanView scanView5 = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
        if (scanView5 != null) {
            scanView5.startScan();
        }
        ((TextView) _$_findCachedViewById(C5749R.C5754id.tv_album)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ScanLoginActivity$initWidget$7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanLoginPresenter access$getMPresenter$p = ScanLoginActivity.access$getMPresenter$p(ScanLoginActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.selectPic();
                }
            }
        });
    }

    private final QrConfig configQr() {
        ArrayList arrayList = new ArrayList();
        BarcodeFormat barcodeFormat = BarcodeFormat.I25;
        Intrinsics.checkNotNullExpressionValue(barcodeFormat, "BarcodeFormat.I25");
        arrayList.add(barcodeFormat);
        int color = ContextCompat.getColor(this, C5749R.C5752color.scan_login_color);
        return new QrConfig.Builder().setDesText("(识别二维码)").setShowDes(false).setShowLight(true).setShowTitle(true).setShowAlbum(false).setCornerColor(color).setLineColor(ContextCompat.getColor(this, C5749R.C5752color.scan_login_border)).setLineSpeed(3000).setScanType(BarcodeType.ALL).setScanViewType(1).setCustomBarcodeFormatList(arrayList).setPlaySound(true).setNeedCrop(false).setDingPath(C5749R.C5758raw.qrcode).setIsOnlyCenter(true).setTitleText("扫描二维码").setTitleBackgroudColor(-1).setTitleTextColor(-16777216).setShowZoom(false).setAutoZoom(false).setFingerZoom(false).setScreenOrientation(1).setDoubleEngine(false).setOpenAlbumText("选择要识别的图片").setLooperScan(true).setLooperWaitTime((int) 1500.0d).create();
    }

    private final void initConfig() {
        this.qrConfig = configQr();
        QrConfig qrConfig = this.qrConfig;
        Integer num = null;
        Symbol.scanType = qrConfig != null ? qrConfig.scan_type : null;
        QrConfig qrConfig2 = this.qrConfig;
        Symbol.scanFormat = qrConfig2 != null ? qrConfig2.customBarcodeFormatList : null;
        QrConfig qrConfig3 = this.qrConfig;
        Boolean valueOf = qrConfig3 != null ? Boolean.valueOf(qrConfig3.isOnly_center()) : null;
        Intrinsics.checkNotNull(valueOf);
        Symbol.is_only_scan_center = valueOf.booleanValue();
        QrConfig qrConfig4 = this.qrConfig;
        Boolean valueOf2 = qrConfig4 != null ? Boolean.valueOf(qrConfig4.isAuto_zoom()) : null;
        Intrinsics.checkNotNull(valueOf2);
        Symbol.is_auto_zoom = valueOf2.booleanValue();
        QrConfig qrConfig5 = this.qrConfig;
        Boolean valueOf3 = qrConfig5 != null ? Boolean.valueOf(qrConfig5.double_engine) : null;
        Intrinsics.checkNotNull(valueOf3);
        Symbol.doubleEngine = valueOf3.booleanValue();
        QrConfig qrConfig6 = this.qrConfig;
        Boolean valueOf4 = qrConfig6 != null ? Boolean.valueOf(qrConfig6.loop_scan) : null;
        Intrinsics.checkNotNull(valueOf4);
        Symbol.looperScan = valueOf4.booleanValue();
        QrConfig qrConfig7 = this.qrConfig;
        if (qrConfig7 != null) {
            num = Integer.valueOf(qrConfig7.loop_wait_time);
        }
        Intrinsics.checkNotNull(num);
        Symbol.looperWaitTime = num.intValue();
        Symbol.screenWidth = QRUtils.getInstance().getScreenWidth(this);
        Symbol.screenHeight = QRUtils.getInstance().getScreenHeight(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5749R.C5754id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.start();
        }
        ScanView scanView = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
        if (scanView != null) {
            scanView.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5749R.C5754id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.stop();
        }
        ScanView scanView = (ScanView) _$_findCachedViewById(C5749R.C5754id.sv_scan);
        if (scanView != null) {
            scanView.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5749R.C5754id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.setFlash(false);
        }
        CameraPreview cameraPreview2 = (CameraPreview) _$_findCachedViewById(C5749R.C5754id.cp_preview);
        if (cameraPreview2 != null) {
            cameraPreview2.stop();
        }
    }

    @Override // com.seven.movie.user.mvp.contract.ScanLoginContract.View
    public void decodeFinish(int i, @NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.startScan = false;
        Bundle bundle = new Bundle();
        bundle.putInt(LoginConfirmActivityKt.LOGIN_PARAMS_BRAND, i);
        bundle.putString(LoginConfirmActivityKt.LOGIN_PARAMS_TOKEN, token);
        Utils.navigation(this, RouterHub.USER_LOGIN_CONFIRM, bundle, (int) ScanLoginActivityKt.LOGIN_REQUEST_CODE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        ScanLoginPresenter scanLoginPresenter = (ScanLoginPresenter) this.mPresenter;
        if (scanLoginPresenter != null) {
            scanLoginPresenter.checkResult(i, i2, intent);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.ScanLoginContract.View
    public void startWithWeb(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.startScan = false;
        Bundle bundle = new Bundle();
        bundle.putString(ApiConstant.WEB_URL, url);
        bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
        StartActivityUtils.normalWebviewActivity(bundle);
    }

    @Override // com.seven.movie.user.mvp.contract.ScanLoginContract.View
    public void loginSuccess(boolean z) {
        if (z) {
            Toast.makeText(this, "授权成功", 0).show();
        }
        finish();
    }

    @Override // android.app.Activity, com.seven.movie.user.mvp.contract.ScanLoginContract.View
    public void finish() {
        super.finish();
    }

    @Override // com.seven.movie.user.mvp.contract.ScanLoginContract.View
    public void clearAndRest() {
        this.startScan = false;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Toast.makeText(this, message, 0).show();
    }
}
