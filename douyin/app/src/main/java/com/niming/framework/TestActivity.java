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
import com.bumptech.glide.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class TestActivity extends AppCompatActivity {
    ImageView o0;
    Handler p0 = new a();
    InputStream q0;

    /* loaded from: classes2.dex */
    class a extends Handler {

        /* renamed from: com.niming.framework.TestActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class RunnableC0286a implements Runnable {
            RunnableC0286a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.a((FragmentActivity) TestActivity.this).a((Object) TestActivity.this.q0).a(TestActivity.this.o0);
            }
        }

        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                TestActivity.this.runOnUiThread(new RunnableC0286a());
            }
        }
    }

    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputStream b2 = com.niming.framework.b.a.b(TestActivity.this.getAssets().open("aaaassss.jpg"));
                TestActivity.this.a(b2, new File(Environment.getExternalStorageDirectory() + "/download/xx.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private InputStream b(String str) {
        try {
            return new FileInputStream(new File(str));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(InputStream inputStream, File file) {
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
            LogUtils.b("inputstreamtofile file dsa  = " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test);
        this.o0 = (ImageView) findViewById(R.id.ivTest);
        HandlerThread handlerThread = new HandlerThread("test");
        handlerThread.start();
        this.p0 = new Handler(handlerThread.getLooper());
        new Thread(new b()).run();
    }
}
