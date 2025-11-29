package com.wasai.apk.activity;

import android.os.Bundle;
import android.support.p025v4.app.ActivityCompat;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.content.ContextCompat;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.p436j.SavePhoto;
import java.text.ParseException;

/* loaded from: classes2.dex */
public class WXPublicAccountsActivity extends BaseActivity {
    Button btnSaveQr;
    String imgUrl = "https://wasa1-1306294050.file.myqcloud.com/images/qrcode_e6d149288a16.jpg";
    ImageView ivBack;
    ImageView ivQr;
    ImageView ivQr2;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return null;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wx_public_accounts);
        this.ivQr = (ImageView) findViewById(R.id.iv_qr);
        this.ivQr2 = (ImageView) findViewById(R.id.iv_qr2);
        Glide.m11477a((FragmentActivity) this).m11132a(this.imgUrl).m11406a((int) R.drawable.default_back).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(this.ivQr);
        Glide.m11477a((FragmentActivity) this).m11132a(this.imgUrl).m11406a((int) R.drawable.default_back).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(this.ivQr2);
        this.ivBack = (ImageView) findViewById(R.id.back_black_iv);
        this.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.WXPublicAccountsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WXPublicAccountsActivity.this.finish();
            }
        });
        this.btnSaveQr = (Button) findViewById(R.id.btn_save_qr);
        this.btnSaveQr.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.WXPublicAccountsActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
                if (ContextCompat.m24400b(WXPublicAccountsActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    ActivityCompat.m24857a(WXPublicAccountsActivity.this, strArr, 1);
                }
                try {
                    new SavePhoto(WXPublicAccountsActivity.this).m3833a(WXPublicAccountsActivity.this.ivQr, "哇塞社交");
                    Toast.makeText(WXPublicAccountsActivity.this, "保存成功", 0).show();
                } catch (ParseException e) {
                    e.printStackTrace();
                    Toast.makeText(WXPublicAccountsActivity.this, "保存失败", 0).show();
                }
            }
        });
    }
}
