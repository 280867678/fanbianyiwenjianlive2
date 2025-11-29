package com.niming.weipa.p298ui.scan;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import butterknife.BindView;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.core.ScanBoxView;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.find_account.dialog_fragment.FindAccountResultDialogFragment;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.niming.weipa.ui.scan.ScanQrCodeActivity */
/* loaded from: classes2.dex */
public class ScanQrCodeActivity extends BaseActivity implements QRCodeView.AbstractC1508a {

    /* renamed from: a */
    private static final int f31907a = 1;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.zxingview)
    CustomZXingView zxingview;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_scan_qr_code;
    }

    /* renamed from: a */
    public static void m7461a(Context context) {
        context.startActivity(new Intent(context, ScanQrCodeActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "用身份卡找回");
        this.titleView.m11733a("相册", new View.OnClickListener() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
                boxingConfig.m31833e(1).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
                Boxing.m31905a(boxingConfig).m31914a(ScanQrCodeActivity.this.activity, BoxingActivity.class).m31918a(ScanQrCodeActivity.this.activity, 1);
            }
        });
        this.titleView.getRightText().setTextColor(Color.rgb(235, 217, 3));
        this.zxingview.setDelegate(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.zxingview.m33562d();
        this.zxingview.m33557i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.zxingview.m33561e();
        super.onStop();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.zxingview.m33554l();
        super.onDestroy();
    }

    /* renamed from: b */
    private void m7457b() {
        ((Vibrator) getSystemService("vibrator")).vibrate(200L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a)) {
                this.zxingview.m33571a(a.get(0).getPath());
            }
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC1508a
    /* renamed from: a */
    public void mo7459a(String str) {
        String str2 = this.TAG;
        Log.i(str2, "result:" + str);
        LogUtils.m31414b("onScanQRCodeSuccess", "====扫描结果为：" + str);
        m7457b();
        if (!TextUtils.isEmpty(str)) {
            String b = m7455b(str);
            LogUtils.m31414b("onScanQRCodeSuccess", "====解密扫描结果为：" + b);
            if (b.startsWith("dyqra/")) {
                m7452c(b.substring(6));
            } else {
                m7452c(str);
            }
        }
    }

    /* renamed from: b */
    public static String m7455b(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 'e');
        }
        return String.valueOf(charArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7454c() {
        HttpHelper2.m11293a().m11260a(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a), "", "", new AbsHttpCallback() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.2
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                String str = ScanQrCodeActivity.this.TAG;
                L.m6439a(str, "authLoginDevice = " + result.getData());
                if (result.isOk()) {
                    ConfigUtil.m12047a().m12043a(AbstractC5211a.f29088f, ((AuthLoginDeviceModel) JSONUtil.m12169a(result.getData(), AuthLoginDeviceModel.class)).getAuth().getToken());
                    ScanQrCodeActivity.this.m7451d();
                    return;
                }
                ToastUtils.m30055a(result.getMessage());
            }
        }.setLoadingListener(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7451d() {
        HttpHelper2.m11293a().m11282a(new AbsHttpCallback() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.3
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class));
                    new FindAccountResultDialogFragment.C5453a().m10652a(result.isOk()).m10655a(2).m10650b(result.isOk() ? "" : result.getMessage()).m10657a().m10660a(new FindAccountResultDialogFragment.AbstractC5454b() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.3.1
                        @Override // com.niming.weipa.p298ui.find_account.dialog_fragment.FindAccountResultDialogFragment.AbstractC5454b
                        /* renamed from: a */
                        public void mo7446a(boolean z) {
                            if (z) {
                                EventUtils.m12180c(new RefreshEvent(11));
                                ScanQrCodeActivity.this.finish();
                            }
                            ScanQrCodeActivity.this.zxingview.m33560f();
                        }
                    }).m10662a(ScanQrCodeActivity.this.activity);
                    return;
                }
                ToastUtils.m30055a(result.getMessage());
            }
        });
    }

    /* renamed from: c */
    private void m7452c(String str) {
        HttpHelper2.m11293a().m11236c(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.4
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    FireBaseUtil.m6459a().m6453b("通过身份卡找回账号");
                    ScanQrCodeActivity.this.m7454c();
                    return;
                }
                new FindAccountResultDialogFragment.C5453a().m10652a(result.isOk()).m10655a(2).m10650b(result.isOk() ? "" : result.getMessage()).m10657a().m10660a(new FindAccountResultDialogFragment.AbstractC5454b() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.4.1
                    @Override // com.niming.weipa.p298ui.find_account.dialog_fragment.FindAccountResultDialogFragment.AbstractC5454b
                    /* renamed from: a */
                    public void mo7446a(boolean z) {
                        if (z) {
                            EventUtils.m12180c(new RefreshEvent(11));
                            ScanQrCodeActivity.this.finish();
                        }
                        ScanQrCodeActivity.this.zxingview.m33560f();
                    }
                }).m10662a(ScanQrCodeActivity.this.activity);
            }
        }.setLoadingListener(this, "找回账号中"));
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC1508a
    /* renamed from: a */
    public void mo7458a(boolean z) {
        String tipText = this.zxingview.getScanBoxView().getTipText();
        if (z) {
            if (!tipText.contains("\n环境过暗，请打开闪光灯")) {
                ScanBoxView scanBoxView = this.zxingview.getScanBoxView();
                scanBoxView.setTipText(tipText + "\n环境过暗，请打开闪光灯");
            }
        } else if (tipText.contains("\n环境过暗，请打开闪光灯")) {
            this.zxingview.getScanBoxView().setTipText(tipText.substring(0, tipText.indexOf("\n环境过暗，请打开闪光灯")));
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC1508a
    /* renamed from: a */
    public void mo7462a() {
        Log.e(this.TAG, "打开相机出错");
    }
}
