package com.wasai.apk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.cjt2325.cameralibrary.CaptureButton;
import com.cjt2325.cameralibrary.CaptureLayout;
import com.cjt2325.cameralibrary.JCameraView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class VideoRecordActivity extends CameraActivity {
    @Override // com.wasai.apk.activity.CameraActivity
    /* renamed from: a */
    protected int mo4571a() {
        return R.layout.activity_camera_apply_video;
    }

    /* renamed from: a */
    public static void m4570a(Activity activity) {
        activity.startActivityForResult(new Intent(activity, VideoRecordActivity.class), 1010);
    }

    @Override // com.wasai.apk.activity.CameraActivity, android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f20465a.setFeatures(258);
        m4569b();
        ((TextView) findViewById(R.id.info_tv)).setText(String.format("请正对摄像头，大声朗读以下内容：\n你好，我在哇塞的ID是%s，快来找我聊天吧！", Integer.valueOf(AppManager.m4489h().m4491f().getIdCard())));
    }

    /* renamed from: b */
    private void m4569b() {
        try {
            Field declaredField = JCameraView.class.getDeclaredField("k");
            declaredField.setAccessible(true);
            Field declaredField2 = CaptureLayout.class.getDeclaredField("f");
            declaredField2.setAccessible(true);
            CaptureButton bVar = (CaptureButton) declaredField2.get((CaptureLayout) declaredField.get(this.f20465a));
            bVar.setMinDuration(GLMapStaticValue.TMC_REFRESH_TIMELIMIT);
            bVar.setDuration(15000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
