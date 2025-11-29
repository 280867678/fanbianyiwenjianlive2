package com.wasai.apk.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.support.p036v7.app.AppCompatActivity;
import com.cjt2325.cameralibrary.JCameraView;
import com.cjt2325.cameralibrary.p261a.ClickListener;
import com.cjt2325.cameralibrary.p261a.ErrorListener;
import com.cjt2325.cameralibrary.p261a.JCameraListener;
import com.wasai.apk.R;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.ToastUtil;
import java.io.File;

/* loaded from: classes2.dex */
public class CameraActivity extends AppCompatActivity {

    /* renamed from: a */
    protected JCameraView f20465a;

    /* renamed from: a */
    protected int mo4571a() {
        return R.layout.activity_camera;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setRequestedOrientation(-1);
        setContentView(mo4571a());
        this.f20465a = (JCameraView) findViewById(R.id.jcameraview);
        JCameraView jCameraView = this.f20465a;
        jCameraView.setSaveVideoPath(Environment.getExternalStorageDirectory().getPath() + File.separator + "JCamera");
        this.f20465a.setFeatures(259);
        this.f20465a.setMediaQuality(com.tencent.qcloud.tim.uikit.component.video.JCameraView.MEDIA_QUALITY_MIDDLE);
        this.f20465a.setErrorLisenter(new ErrorListener() { // from class: com.wasai.apk.activity.CameraActivity.1
            @Override // com.cjt2325.cameralibrary.p261a.ErrorListener
            /* renamed from: a */
            public void mo4747a() {
                ToastUtil.m3822a(CameraActivity.this.getApplicationContext(), (int) R.string.get_permission_fail);
                CameraActivity.this.setResult(103, new Intent());
                CameraActivity.this.finish();
            }

            @Override // com.cjt2325.cameralibrary.p261a.ErrorListener
            /* renamed from: b */
            public void mo4746b() {
                ToastUtil.m3822a(CameraActivity.this.getApplicationContext(), (int) R.string.get_permission_fail);
            }
        });
        this.f20465a.setJCameraLisenter(new JCameraListener() { // from class: com.wasai.apk.activity.CameraActivity.2
            @Override // com.cjt2325.cameralibrary.p261a.JCameraListener
            /* renamed from: a */
            public void mo4745a(Bitmap bitmap) {
                File file = new File(C6043h.f23064b);
                if (file.exists() || file.mkdir()) {
                    File file2 = new File(Constant.f21970i);
                    if (file2.exists() || file2.mkdir()) {
                        File a = C6041c.m3889a(bitmap, Constant.f21970i + File.separator + System.currentTimeMillis() + ".jpg");
                        if (a != null) {
                            Intent intent = new Intent();
                            intent.putExtra("imagePath", a.getAbsolutePath());
                            CameraActivity.this.setResult(101, intent);
                            CameraActivity.this.finish();
                        }
                    }
                }
            }

            @Override // com.cjt2325.cameralibrary.p261a.JCameraListener
            /* renamed from: a */
            public void mo4744a(String str, Bitmap bitmap) {
                File file = new File(C6043h.f23064b);
                if (file.exists() || file.mkdir()) {
                    File file2 = new File(Constant.f21970i);
                    if (file2.exists() || file2.mkdir()) {
                        File a = C6041c.m3889a(bitmap, Constant.f21970i + File.separator + System.currentTimeMillis() + ".jpg");
                        if (a != null) {
                            Intent intent = new Intent();
                            intent.putExtra("imagePath", a.getAbsolutePath());
                            intent.putExtra("videoUrl", str);
                            CameraActivity.this.setResult(102, intent);
                            CameraActivity.this.finish();
                        }
                    }
                }
            }
        });
        this.f20465a.setLeftClickListener(new ClickListener() { // from class: com.wasai.apk.activity.CameraActivity.3
            @Override // com.cjt2325.cameralibrary.p261a.ClickListener
            /* renamed from: a */
            public void mo4743a() {
                CameraActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f20465a.m10387b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f20465a.m10384c();
    }
}
