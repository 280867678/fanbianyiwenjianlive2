package com.seven.movie.user.mvp.p113ui.activity;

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
import cn.bertsir.zbar.view.ScanView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.util.C1050l;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ScanIdentifyCardContract;
import com.seven.movie.user.mvp.presenter.ScanIdentifyCardPresenter;
import com.seven.movie.user.mvp.utils.QRUtils;
import com.seven.movie.user.p112di.component.DaggerScanIdentifyCardComponent;
import com.seven.movie.user.p112di.module.ScanIdentifyCardModule;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_SCAN_IDENTIFY_CARD)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0014J\b\u0010\u0013\u001a\u00020\rH\u0014J\b\u0010\u0014\u001a\u00020\rH\u0014J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\rH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0017H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/ScanIdentifyCardActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/ScanIdentifyCardPresenter;", "Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$View;", "()V", "qrConfig", "Lcn/bertsir/zbar/QrConfig;", C1050l.f661c, "Lcn/bertsir/zbar/ScanCallback;", "configQr", "getLayoutId", "", "hiddenLoading", "", "initConfig", "initTitleBarView", "initWidget", "killMyself", "onDestroy", "onPause", "onResume", C1065j.f695d, "title", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLoadingView", "showMessage", EventBusHub.RED.MESSAGE, "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.ScanIdentifyCardActivity */
/* loaded from: classes6.dex */
public final class ScanIdentifyCardActivity extends HLWBaseActivity<ScanIdentifyCardPresenter> implements ScanIdentifyCardContract.View {
    private HashMap _$_findViewCache;
    private QrConfig qrConfig;
    private final ScanCallback result = new ScanCallback() { // from class: com.seven.movie.user.mvp.ui.activity.ScanIdentifyCardActivity$result$1
        @Override // cn.bertsir.zbar.ScanCallback
        public final void onScanResult(final ScanResult scanResult) {
            if (((CameraPreview) ScanIdentifyCardActivity.this._$_findCachedViewById(C5753R.C5758id.cp_preview)) != null) {
                ((CameraPreview) ScanIdentifyCardActivity.this._$_findCachedViewById(C5753R.C5758id.cp_preview)).setFlash(false);
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.seven.movie.user.mvp.ui.activity.ScanIdentifyCardActivity$result$1.1
                @Override // java.lang.Runnable
                public final void run() {
                    ScanIdentifyCardPresenter access$getMPresenter$p = ScanIdentifyCardActivity.access$getMPresenter$p(ScanIdentifyCardActivity.this);
                    if (access$getMPresenter$p != null) {
                        String str = scanResult.result;
                        Intrinsics.checkNotNullExpressionValue(str, "it.result");
                        ScanIdentifyCardPresenter access$getMPresenter$p2 = ScanIdentifyCardActivity.access$getMPresenter$p(ScanIdentifyCardActivity.this);
                        access$getMPresenter$p.identifyInfo(str, access$getMPresenter$p2 != null ? access$getMPresenter$p2.isIdentify() : false);
                    }
                }
            });
        }
    };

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

    public static final /* synthetic */ ScanIdentifyCardPresenter access$getMPresenter$p(ScanIdentifyCardActivity scanIdentifyCardActivity) {
        return (ScanIdentifyCardPresenter) scanIdentifyCardActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerScanIdentifyCardComponent.builder().appComponent(appComponent).scanIdentifyCardModule(new ScanIdentifyCardModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        initConfig();
        return C5753R.C5760layout.activity_scan_identify_card;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        ImageView imageView = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_scan_back);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ScanIdentifyCardActivity$initWidget$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScanIdentifyCardActivity.this.onBackPressed();
                }
            });
        }
        QrConfig qrConfig = this.qrConfig;
        if (qrConfig != null) {
            int i = qrConfig.scan_view_type;
            ScanView scanView = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
            if (scanView != null) {
                scanView.setType(i);
            }
        }
        QrConfig qrConfig2 = this.qrConfig;
        if (qrConfig2 != null) {
            int i2 = qrConfig2.CORNER_COLOR;
            ScanView scanView2 = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
            if (scanView2 != null) {
                scanView2.setCornerColor(i2);
            }
        }
        QrConfig qrConfig3 = this.qrConfig;
        if (qrConfig3 != null) {
            int i3 = qrConfig3.line_speed;
            ScanView scanView3 = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
            if (scanView3 != null) {
                scanView3.setLineSpeed(i3);
            }
        }
        QrConfig qrConfig4 = this.qrConfig;
        if (qrConfig4 != null) {
            int line_color = qrConfig4.getLINE_COLOR();
            ScanView scanView4 = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
            if (scanView4 != null) {
                scanView4.setLineColor(line_color);
            }
        }
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5753R.C5758id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.setScanCallback(this.result);
        }
        ScanView scanView5 = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
        if (scanView5 != null) {
            scanView5.startScan();
        }
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_album)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ScanIdentifyCardActivity$initWidget$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanIdentifyCardPresenter access$getMPresenter$p = ScanIdentifyCardActivity.access$getMPresenter$p(ScanIdentifyCardActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.initPic();
                }
            }
        });
    }

    @Override // com.seven.movie.user.mvp.contract.ScanIdentifyCardContract.View
    public void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView tv_title = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        tv_title.setText(title);
    }

    private final QrConfig configQr() {
        ArrayList arrayList = new ArrayList();
        BarcodeFormat barcodeFormat = BarcodeFormat.I25;
        Intrinsics.checkNotNullExpressionValue(barcodeFormat, "BarcodeFormat.I25");
        arrayList.add(barcodeFormat);
        int color = ContextCompat.getColor(this, C5753R.C5756color.scan_login_color);
        return new QrConfig.Builder().setDesText("(识别二维码)").setShowDes(false).setShowLight(true).setShowTitle(false).setShowAlbum(false).setCornerColor(color).setLineColor(ContextCompat.getColor(this, C5753R.C5756color.scan_login_border)).setLineSpeed(3000).setScanType(BarcodeType.ALL).setScanViewType(1).setCustomBarcodeFormatList(arrayList).setPlaySound(true).setNeedCrop(false).setDingPath(C5753R.raw.qrcode).setIsOnlyCenter(true).setTitleText("扫描二维码").setTitleBackgroudColor(-1).setTitleTextColor(-16777216).setShowZoom(false).setAutoZoom(false).setFingerZoom(false).setScreenOrientation(1).setDoubleEngine(false).setOpenAlbumText("选择要识别的图片").setLooperScan(true).setLooperWaitTime((int) 1500.0d).create();
    }

    private final void initConfig() {
        QRUtils.getInstance().loadLibrariesOnce();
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
        Symbol.screenWidth = cn.bertsir.zbar.utils.QRUtils.getInstance().getScreenWidth(this);
        Symbol.screenHeight = cn.bertsir.zbar.utils.QRUtils.getInstance().getScreenHeight(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5753R.C5758id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.start();
        }
        ScanView scanView = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
        if (scanView != null) {
            scanView.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5753R.C5758id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.stop();
        }
        ScanView scanView = (ScanView) _$_findCachedViewById(C5753R.C5758id.sv_scan);
        if (scanView != null) {
            scanView.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = (CameraPreview) _$_findCachedViewById(C5753R.C5758id.cp_preview);
        if (cameraPreview != null) {
            cameraPreview.setFlash(false);
        }
        CameraPreview cameraPreview2 = (CameraPreview) _$_findCachedViewById(C5753R.C5758id.cp_preview);
        if (cameraPreview2 != null) {
            cameraPreview2.stop();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Toast.makeText(this, message, 0).show();
    }
}
