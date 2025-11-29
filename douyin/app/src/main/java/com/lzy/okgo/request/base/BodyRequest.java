package com.lzy.okgo.request.base;

import android.text.TextUtils;
import c.f.a.i.b;
import c.f.a.i.d;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.base.BodyRequest;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.x;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class BodyRequest<T, R extends BodyRequest> extends Request<T, R> implements a<R> {
    private static final long serialVersionUID = -6459175248476927501L;
    protected byte[] bs;
    protected String content;
    protected boolean isMultipart = false;
    protected boolean isSpliceUrl = false;
    protected c0 requestBody;
    protected transient x w0;
    protected transient File x0;

    public BodyRequest(String str) {
        super(str);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (!TextUtils.isEmpty(str)) {
            this.w0 = x.b(str);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        x xVar = this.w0;
        objectOutputStream.writeObject(xVar == null ? "" : xVar.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b0.a a(c0 c0Var) {
        try {
            headers(HttpHeaders.HEAD_KEY_CONTENT_LENGTH, String.valueOf(c0Var.a()));
        } catch (IOException e) {
            d.a(e);
        }
        return b.a(new b0.a(), this.headers);
    }

    @Override // com.lzy.okgo.request.base.Request
    public c0 generateRequestBody() {
        x xVar;
        x xVar2;
        x xVar3;
        if (this.isSpliceUrl) {
            this.url = b.a(this.baseUrl, this.params.urlParamsMap);
        }
        c0 c0Var = this.requestBody;
        if (c0Var != null) {
            return c0Var;
        }
        String str = this.content;
        if (str != null && (xVar3 = this.w0) != null) {
            return c0.a(xVar3, str);
        }
        byte[] bArr = this.bs;
        if (bArr != null && (xVar2 = this.w0) != null) {
            return c0.a(xVar2, bArr);
        }
        File file = this.x0;
        return (file == null || (xVar = this.w0) == null) ? b.a(this.params, this.isMultipart) : c0.a(xVar, file);
    }

    @Override // com.lzy.okgo.request.base.a
    public R addFileParams(String str, List<File> list) {
        this.params.putFileParams(str, list);
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R addFileWrapperParams(String str, List<HttpParams.FileWrapper> list) {
        this.params.putFileWrapperParams(str, list);
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R isMultipart(boolean z) {
        this.isMultipart = z;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R isSpliceUrl(boolean z) {
        this.isSpliceUrl = z;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upRequestBody(c0 c0Var) {
        this.requestBody = c0Var;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upBytes(byte[] bArr) {
        this.bs = bArr;
        this.w0 = HttpParams.MEDIA_TYPE_STREAM;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upFile(File file) {
        this.x0 = file;
        this.w0 = b.d(file.getName());
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upString(String str) {
        this.content = str;
        this.w0 = HttpParams.MEDIA_TYPE_PLAIN;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R params(String str, File file) {
        this.params.put(str, file);
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upJson(String str) {
        this.content = str;
        this.w0 = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R params(String str, File file, String str2) {
        this.params.put(str, file, str2);
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upBytes(byte[] bArr, x xVar) {
        this.bs = bArr;
        this.w0 = xVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upFile(File file, x xVar) {
        this.x0 = file;
        this.w0 = xVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upString(String str, x xVar) {
        this.content = str;
        this.w0 = xVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R params(String str, File file, String str2, x xVar) {
        this.params.put(str, file, str2, xVar);
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upJson(JSONObject jSONObject) {
        this.content = jSONObject.toString();
        this.w0 = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.base.a
    public R upJson(JSONArray jSONArray) {
        this.content = jSONArray.toString();
        this.w0 = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }
}
