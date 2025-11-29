package com.niming.weipa.p274ui.scan;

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
import com.bilibili.boxing_impl.p130ui.BoxingActivity;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.find_account.dialog_fragment.FindAccountResultDialogFragment;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.L;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.niming.weipa.ui.scan.ScanQrCodeActivity */
/* loaded from: classes2.dex */
public class ScanQrCodeActivity extends BaseActivity implements QRCodeView.AbstractC1302a {

    /* renamed from: a */
    private static final int f28497a = 1;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.zxingview)
    CustomZXingView zxingview;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_scan_qr_code;
    }

    /* renamed from: a */
    public static void m7122a(Context context) {
        context.startActivity(new Intent(context, ScanQrCodeActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "用身份卡找回");
        this.titleView.m9353a("相册", new View.OnClickListener() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
                boxingConfig.m27986d(1).m27984e(R.drawable.icon_img_placeholder).m27978h(R.drawable.icon_img_placeholder);
                Boxing.m28055a(boxingConfig).m28064a(ScanQrCodeActivity.this.activity, BoxingActivity.class).m28068a(ScanQrCodeActivity.this.activity, 1);
            }
        });
        this.titleView.getRightText().setTextColor(Color.rgb(235, 217, 3));
        this.zxingview.setDelegate(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.zxingview.m29705d();
        this.zxingview.m29700i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.zxingview.m29704e();
        super.onStop();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.zxingview.m29697l();
        super.onDestroy();
    }

    /* renamed from: b */
    private void m7118b() {
        ((Vibrator) getSystemService("vibrator")).vibrate(200L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1) {
            ArrayList<BaseMedia> a = Boxing.m28060a(intent);
            if (!ObjectUtils.m27083a((Collection) a)) {
                this.zxingview.m29714a(a.get(0).m27944d());
            }
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC1302a
    /* renamed from: a */
    public void mo7120a(String str) {
        String str2 = this.TAG;
        Log.i(str2, "result:" + str);
        LogUtils.m27672b("onScanQRCodeSuccess", "====扫描结果为：" + str);
        m7118b();
        if (!TextUtils.isEmpty(str)) {
            String b = m7116b(str);
            LogUtils.m27672b("onScanQRCodeSuccess", "====解密扫描结果为：" + b);
            if (b.startsWith("dyqra/")) {
                m7113c(b.substring(6));
            } else {
                m7113c(str);
            }
        }
    }

    /* renamed from: b */
    public static String m7116b(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 'e');
        }
        return String.valueOf(charArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7115c() {
        HttpHelper2.m8877a().m8862a(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), "", "", new AbsHttpCallback() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                String str = ScanQrCodeActivity.this.TAG;
                L.m6387a(str, "authLoginDevice = " + result.getData());
                if (result.isOk()) {
                    ConfigUtil.m9667a().m9663a(AbstractC4806a.f26850f, ((AuthLoginDeviceModel) JSONUtil.m9779a(result.getData(), AuthLoginDeviceModel.class)).getAuth().getToken());
                    ScanQrCodeActivity.this.m7112d();
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        }.setLoadingListener(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7112d() {
        HttpHelper2.m8877a().m8857b(new AbsHttpCallback() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, (UserInfo2) JSONUtil.m9779a(result.getData(), UserInfo2.class));
                    new FindAccountResultDialogFragment.C4969a().m8502a(result.isOk()).m8505a(2).m8500b(result.isOk() ? "" : result.getMessage()).m8507a().m8511a(new FindAccountResultDialogFragment.AbstractC4970b() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.3.1
                        @Override // com.niming.weipa.p274ui.find_account.dialog_fragment.FindAccountResultDialogFragment.AbstractC4970b
                        /* renamed from: a */
                        public void mo7107a(boolean z) {
                            if (z) {
                                EventUtils.m9790c(new RefreshEvent(11));
                                ScanQrCodeActivity.this.finish();
                            }
                            ScanQrCodeActivity.this.zxingview.m29703f();
                        }
                    }).m8508c(ScanQrCodeActivity.this.activity);
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* renamed from: c */
    private void m7113c(String str) {
        HttpHelper2.m8877a().m8854b(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    FireBaseUtil.m6407a().m6401b("通过身份卡找回账号");
                    ScanQrCodeActivity.this.m7115c();
                    return;
                }
                new FindAccountResultDialogFragment.C4969a().m8502a(result.isOk()).m8505a(2).m8500b(result.isOk() ? "" : result.getMessage()).m8507a().m8511a(new FindAccountResultDialogFragment.AbstractC4970b() { // from class: com.niming.weipa.ui.scan.ScanQrCodeActivity.4.1
                    @Override // com.niming.weipa.p274ui.find_account.dialog_fragment.FindAccountResultDialogFragment.AbstractC4970b
                    /* renamed from: a */
                    public void mo7107a(boolean z) {
                        if (z) {
                            EventUtils.m9790c(new RefreshEvent(11));
                            ScanQrCodeActivity.this.finish();
                        }
                        ScanQrCodeActivity.this.zxingview.m29703f();
                    }
                }).m8508c(ScanQrCodeActivity.this.activity);
            }
        }.setLoadingListener(this, "找回账号中"));
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC1302a
    /* renamed from: a */
    public void mo7119a(boolean z) {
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

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.AbstractC1302a
    /* renamed from: a */
    public void mo7123a() {
        Log.e(this.TAG, "打开相机出错");
    }
}
