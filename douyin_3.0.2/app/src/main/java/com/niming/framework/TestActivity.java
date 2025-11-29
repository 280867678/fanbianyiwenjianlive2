package com.niming.framework;

import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.Glide;
import com.niming.framework.p267a.AESImageUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class TestActivity extends AppCompatActivity {

    /* renamed from: a */
    ImageView f26484a;

    /* renamed from: b */
    Handler f26485b = new Handler() { // from class: com.niming.framework.TestActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                TestActivity.this.runOnUiThread(new Runnable() { // from class: com.niming.framework.TestActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Glide.m25515a((FragmentActivity) TestActivity.this).mo9437a(TestActivity.this.f26486c).m25366a(TestActivity.this.f26484a);
                    }
                });
            }
        }
    };

    /* renamed from: c */
    InputStream f26486c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4728R.C4731layout.activity_test);
        this.f26484a = (ImageView) findViewById(C4728R.C4730id.ivTest);
        HandlerThread handlerThread = new HandlerThread("test");
        handlerThread.start();
        this.f26485b = new Handler(handlerThread.getLooper());
        new Thread(new Runnable() { // from class: com.niming.framework.TestActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InputStream c = AESImageUtils.m9805c(TestActivity.this.getAssets().open("aaaassss.jpg"));
                    TestActivity.this.m9813a(c, new File(Environment.getExternalStorageDirectory() + "/download/xx.png"));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }).run();
    }

    /* renamed from: a */
    public void m9813a(InputStream inputStream, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr, 0, 8192);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    inputStream.close();
                    fileOutputStream.close();
                    return;
                }
            }
        } catch (Exception e) {
            LogUtils.m27671b("inputstreamtofile file dsa  = " + e.getMessage());
        }
    }

    /* renamed from: a */
    private InputStream m9812a(String str) {
        try {
            return new FileInputStream(new File(str));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
