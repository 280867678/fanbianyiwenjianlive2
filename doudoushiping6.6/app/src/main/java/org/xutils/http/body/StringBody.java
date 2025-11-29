package org.xutils.http.body;

import android.text.TextUtils;
import com.one.cucumber.utils.C10680c;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.xutils.C21620x;

/* loaded from: classes.dex */
public class StringBody implements RequestBody {

    /* renamed from: a */
    private byte[] f66963a;

    /* renamed from: b */
    private String f66964b;

    /* renamed from: c */
    private String f66965c;
    public final int decodeResponseKey = C10680c.f36274b;

    public StringBody(String str, String str2) throws UnsupportedEncodingException {
        this.f66965c = "UTF-8";
        if (!TextUtils.isEmpty(str2)) {
            this.f66965c = str2;
        }
        this.f66963a = (!C21620x.wearefamily() ? decodeResponse(str) : str).getBytes(this.f66965c);
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.f66963a.length;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String str) {
        this.f66964b = str;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        if (!TextUtils.isEmpty(this.f66964b)) {
            return this.f66964b;
        }
        return "application/json;charset=" + this.f66965c;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.f66963a);
        outputStream.flush();
    }

    public String decodeResponse(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 5013);
        }
        return String.valueOf(charArray);
    }
}
