package com.uuzuche.lib_zxing.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.util.Log;
import com.uuzuche.lib_zxing.C16551R;
import com.uuzuche.lib_zxing.activity.C16568a;
import com.uuzuche.lib_zxing.activity.CaptureFragment;

/* loaded from: classes5.dex */
public class CaptureActivity extends AppCompatActivity {

    /* renamed from: a */
    C16568a.AbstractC16569a f52026a = new C16568a.AbstractC16569a() { // from class: com.uuzuche.lib_zxing.activity.CaptureActivity.2
        @Override // com.uuzuche.lib_zxing.activity.C16568a.AbstractC16569a
        /* renamed from: a */
        public void mo22334a(Bitmap bitmap, String str) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt(C16568a.f52048a, 1);
            bundle.putString(C16568a.f52049b, str);
            intent.putExtras(bundle);
            CaptureActivity.this.setResult(-1, intent);
            CaptureActivity.this.finish();
        }

        @Override // com.uuzuche.lib_zxing.activity.C16568a.AbstractC16569a
        /* renamed from: a */
        public void mo22335a() {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt(C16568a.f52048a, 2);
            bundle.putString(C16568a.f52049b, "");
            intent.putExtras(bundle);
            CaptureActivity.this.setResult(-1, intent);
            CaptureActivity.this.finish();
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C16551R.C16555layout.camera);
        CaptureFragment captureFragment = new CaptureFragment();
        captureFragment.m22346a(this.f52026a);
        getSupportFragmentManager().beginTransaction().replace(C16551R.C16554id.fl_zxing_container, captureFragment).commit();
        captureFragment.m22347a(new CaptureFragment.AbstractC16567a() { // from class: com.uuzuche.lib_zxing.activity.CaptureActivity.1
            @Override // com.uuzuche.lib_zxing.activity.CaptureFragment.AbstractC16567a
            /* renamed from: a */
            public void mo22341a(Exception exc) {
                if (exc != null) {
                    Log.e("TAG", "callBack: ", exc);
                }
            }
        });
    }
}
