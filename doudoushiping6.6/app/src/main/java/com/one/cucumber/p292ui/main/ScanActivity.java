package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.p292ui.mine.UploadLoginActivity;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C11019c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.uuzuche.lib_zxing.activity.C16568a;
import com.uuzuche.lib_zxing.activity.CaptureFragment;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.ui.main.ScanActivity */
/* loaded from: classes4.dex */
public class ScanActivity extends BaseActivity {

    /* renamed from: a */
    C16568a.AbstractC16569a f32634a = new C97742();

    /* renamed from: b */
    private CaptureFragment f32635b;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m39320a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, ScanActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m39321a();
        this.f32635b = new CaptureFragment();
        String a = C8915i.m41417a(1015);
        C16568a.m22339a(this.f32635b, C8607R.C8611layout.scan_camera_view, "访问" + a + "，扫面登录丁丁视频上传助手网页版");
        this.f32635b.m22346a(this.f32634a);
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fl_my_container, this.f32635b).commit();
    }

    /* renamed from: a */
    private void m39321a() {
        C7741b.m44002a((Activity) this);
        C7741b.m44000a(this, -16777216, 0);
        C7741b.m43971f(this);
        setBlackNavigationBarColor();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT >= 23) {
            new RxPermissions(this).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.main.ScanActivity.1
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                /* renamed from: a */
                public void onNext(Boolean bool) {
                    if (!bool.booleanValue()) {
                        C10650ay.m36467a("请打开拍照和存储权限");
                        ScanActivity.this.finish();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m39319a(String str) {
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fl_my_container, this.f32635b).commit();
        if (!TextUtils.isEmpty(str)) {
            C10650ay.m36467a(str);
        }
    }

    /* renamed from: com.one.cucumber.ui.main.ScanActivity$2 */
    /* loaded from: classes4.dex */
    class C97742 implements C16568a.AbstractC16569a {
        C97742() {
        }

        @Override // com.uuzuche.lib_zxing.activity.C16568a.AbstractC16569a
        /* renamed from: a */
        public void mo22334a(Bitmap bitmap, String str) {
            if (str.startsWith("login-")) {
                UploadLoginActivity.m38772a(ScanActivity.this, str);
                ScanActivity.this.finish();
                return;
            }
            final C11019c cVar = new C11019c(ScanActivity.this, DensityUtil.dip2px(239.0f));
            cVar.setHeight(-2);
            cVar.m35009a(C8607R.C8611layout.pop_scan_fail);
            String a = C8915i.m41417a(1015);
            int i = C8607R.C8610id.tv_scan_hint;
            cVar.m35007a(i, "二维码错误，请访问" + a + "网页进行扫描登录");
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$ScanActivity$2$RL8YuuInEUu7WUaiCUt8WlPQEMY
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C11019c.this.dismiss();
                }
            }, C8607R.C8610id.tv_sure);
            cVar.m35011a();
        }

        @Override // com.uuzuche.lib_zxing.activity.C16568a.AbstractC16569a
        /* renamed from: a */
        public void mo22335a() {
            C10650ay.m36467a(ScanActivity.this.getResources().getString(C8607R.string.unrecognizable_two_dimensional_code));
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_scan;
    }
}
