package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import com.niming.framework.p291a.AESImageUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: com.niming.weipa.ui.vip.widget.MyImageView */
/* loaded from: classes2.dex */
public class MyImageView extends AppCompatImageView {

    /* renamed from: a */
    public static final int f32343a = 1;

    /* renamed from: b */
    public static final int f32344b = 2;

    /* renamed from: c */
    public static final int f32345c = 3;

    /* renamed from: d */
    private Handler f32346d = new Handler() { // from class: com.niming.weipa.ui.vip.widget.MyImageView.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    MyImageView.this.setImageBitmap((Bitmap) message.obj);
                    return;
                case 2:
                    Toast.makeText(MyImageView.this.getContext(), "网络连接失败", 0).show();
                    return;
                case 3:
                    Toast.makeText(MyImageView.this.getContext(), "服务器发生错误", 0).show();
                    return;
                default:
                    return;
            }
        }
    };

    public MyImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MyImageView(Context context) {
        super(context);
    }

    public MyImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.niming.weipa.ui.vip.widget.MyImageView$2] */
    public void setImageURL(final String str) {
        new Thread() { // from class: com.niming.weipa.ui.vip.widget.MyImageView.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Bitmap bitmap;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(10000);
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        if (str.endsWith(".ceb")) {
                            bitmap = BitmapFactory.decodeStream(AESImageUtils.m12198b(inputStream));
                        } else {
                            bitmap = BitmapFactory.decodeStream(inputStream);
                        }
                        Message obtain = Message.obtain();
                        obtain.obj = bitmap;
                        obtain.what = 1;
                        MyImageView.this.f32346d.sendMessage(obtain);
                        inputStream.close();
                        return;
                    }
                    MyImageView.this.f32346d.sendEmptyMessage(3);
                } catch (IOException e) {
                    e.printStackTrace();
                    MyImageView.this.f32346d.sendEmptyMessage(2);
                }
            }
        }.start();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
