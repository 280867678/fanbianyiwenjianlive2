package org.xutils.http.body;

import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import org.xutils.common.util.KeyValue;

/* loaded from: classes.dex */
public class UrlEncodedParamsBody implements RequestBody {

    /* renamed from: a */
    private byte[] f66966a;

    /* renamed from: b */
    private String f66967b;

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String str) {
    }

    public UrlEncodedParamsBody(List<KeyValue> list, String str) throws IOException {
        this.f66967b = "UTF-8";
        if (!TextUtils.isEmpty(str)) {
            this.f66967b = str;
        }
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (KeyValue keyValue : list) {
                String str2 = keyValue.key;
                String valueStr = keyValue.getValueStr();
                if (!TextUtils.isEmpty(str2) && valueStr != null) {
                    if (sb.length() > 0) {
                        sb.append(C2773a.f5664b);
                    }
                    sb.append(Uri.encode(str2, this.f66967b));
                    sb.append("=");
                    sb.append(Uri.encode(valueStr, this.f66967b));
                }
            }
        }
        this.f66966a = sb.toString().getBytes(this.f66967b);
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.f66966a.length;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return "application/x-www-form-urlencoded;charset=" + this.f66967b;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.f66966a);
        outputStream.flush();
    }
}
