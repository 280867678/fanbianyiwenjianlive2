package p477jc.cameralibrary;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.util.Log;
import android.widget.Toast;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreApplication;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p477jc.cameralibrary.listener.ClickListener;
import p477jc.cameralibrary.listener.ErrorListener;
import p477jc.cameralibrary.listener.JCameraListener;

/* renamed from: jc.cameralibrary.CameraActivity */
/* loaded from: classes.dex */
public class CameraActivity extends AppCompatActivity {
    JCameraView jCameraView;
    File takePhotoFile;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1908R.C1912layout.jccore_tcameral);
        this.takePhotoFile = new File(getIntent().getStringExtra("output"));
        if (!this.takePhotoFile.getParentFile().exists()) {
            finish();
            return;
        }
        this.jCameraView = (JCameraView) findViewById(C1908R.C1911id.jcameraview);
        this.jCameraView.setFeatures(257);
        this.jCameraView.setMediaQuality(JCameraView.MEDIA_QUALITY_HIGH);
        this.jCameraView.setErrorLisenter(new ErrorListener() { // from class: jc.cameralibrary.CameraActivity.1
            @Override // p477jc.cameralibrary.listener.ErrorListener
            public void onError() {
                Log.i("CJT", "open camera error");
            }

            @Override // p477jc.cameralibrary.listener.ErrorListener
            public void AudioPermissionError() {
                Log.i("CJT", "AudioPermissionError");
            }
        });
        this.jCameraView.setJCameraLisenter(new JCameraListener() { // from class: jc.cameralibrary.CameraActivity.2
            @Override // p477jc.cameralibrary.listener.JCameraListener
            public void captureSuccess(Bitmap bitmap) {
                Log.i("JCameraView", "bitmap = " + bitmap.getWidth() + " 是否原图" + CameraActivity.this.jCameraView.isSource());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(CameraActivity.this.takePhotoFile);
                    if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                    Intent intent = new Intent();
                    intent.putExtra("issource", CameraActivity.this.jCameraView.isSource());
                    CameraActivity.this.setResult(-1, intent);
                    CameraActivity.this.finish();
                } catch (IOException e) {
                    e.printStackTrace();
                    JCCoreApplication.showJcToast("拍照异常，请重试！");
                    CameraActivity.this.finish();
                }
            }

            @Override // p477jc.cameralibrary.listener.JCameraListener
            public void recordSuccess(String str, Bitmap bitmap) {
                Log.i("CJT", "url = " + str);
            }
        });
        this.jCameraView.setLeftClickListener(new ClickListener() { // from class: jc.cameralibrary.CameraActivity.3
            @Override // p477jc.cameralibrary.listener.ClickListener
            public void onClick() {
                CameraActivity.this.finish();
            }
        });
        this.jCameraView.setRightClickListener(new ClickListener() { // from class: jc.cameralibrary.CameraActivity.4
            @Override // p477jc.cameralibrary.listener.ClickListener
            public void onClick() {
                Toast.makeText(CameraActivity.this, "Right", 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.jCameraView.onResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.jCameraView.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(4);
        }
    }
}
