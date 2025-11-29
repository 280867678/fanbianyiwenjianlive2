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
import com.niming.framework.p291a.AESImageUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class TestActivity extends AppCompatActivity {

    /* renamed from: a */
    ImageView f28690a;

    /* renamed from: b */
    Handler f28691b = new Handler() { // from class: com.niming.framework.TestActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                TestActivity.this.runOnUiThread(new Runnable() { // from class: com.niming.framework.TestActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Glide.m28648a((FragmentActivity) TestActivity.this).mo11817a(TestActivity.this.f28692c).m28499a(TestActivity.this.f28690a);
                    }
                });
            }
        }
    };

    /* renamed from: c */
    InputStream f28692c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5124R.C5127layout.activity_test);
        this.f28690a = (ImageView) findViewById(C5124R.C5126id.ivTest);
        HandlerThread handlerThread = new HandlerThread("test");
        handlerThread.start();
        this.f28691b = new Handler(handlerThread.getLooper());
        new Thread(new Runnable() { // from class: com.niming.framework.TestActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InputStream c = AESImageUtils.m12195c(TestActivity.this.getAssets().open("aaaassss.jpg"));
                    TestActivity.this.m12203a(c, new File(Environment.getExternalStorageDirectory() + "/download/xx.png"));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }).run();
    }

    /* renamed from: a */
    public void m12203a(InputStream inputStream, File file) {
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
            LogUtils.m31413b("inputstreamtofile file dsa  = " + e.getMessage());
        }
    }

    /* renamed from: a */
    private InputStream m12202a(String str) {
        try {
            return new FileInputStream(new File(str));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
