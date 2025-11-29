package com.gen.p172mh.webapp_extensions.task;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.gen.p172mh.webapp_extensions.p173a.C5214a;
import com.gen.p172mh.webapps.utils.Request;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: com.gen.mh.webapp_extensions.task.a */
/* loaded from: classes4.dex */
public class C5349a extends Task {

    /* renamed from: a */
    String f15745a;

    public C5349a(String str, String str2) {
        super(str);
        this.f15745a = str2;
    }

    @Override // com.gen.p172mh.webapp_extensions.task.Task
    /* renamed from: a */
    public void mo52139a() {
        Request request = new Request();
        try {
            request.setUrl(new URL(this.f15745a));
            request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapp_extensions.task.a.1
                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str) {
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onProgress(long j, long j2) {
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public boolean onReceiveResponse(Request.Response response) {
                    return true;
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onComplete(int i, byte[] bArr) {
                    C5214a.m52322a().m52318a(C5349a.this.f15740c, bArr);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    if (C5349a.this.f15739b != null) {
                        C5349a.this.f15739b.onComplete(decodeByteArray.getWidth(), decodeByteArray.getHeight());
                    }
                    decodeByteArray.recycle();
                    C5349a.this.m52142c();
                }
            });
            request.start();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        m52142c();
    }
}
