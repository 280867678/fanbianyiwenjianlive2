package com.lzy.okgo.request.base;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.p286f.HttpUtils;
import com.lzy.okgo.p286f.OkLogger;
import com.lzy.okgo.request.base.BodyRequest;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import okhttp3.C7478ab;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class BodyRequest<T, R extends BodyRequest> extends Request<T, R> implements HasBody<R> {
    private static final long serialVersionUID = -6459175248476927501L;

    /* renamed from: a */
    protected transient MediaType f28382a;

    /* renamed from: b */
    protected transient File f28383b;

    /* renamed from: bs */
    protected byte[] f28384bs;
    protected String content;
    protected boolean isMultipart = false;
    protected boolean isSpliceUrl = false;
    protected RequestBody requestBody;

    public BodyRequest(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R isMultipart(boolean z) {
        this.isMultipart = z;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R isSpliceUrl(boolean z) {
        this.isSpliceUrl = z;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R params(String str, File file) {
        this.params.put(str, file);
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R addFileParams(String str, List<File> list) {
        this.params.putFileParams(str, list);
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R addFileWrapperParams(String str, List<HttpParams.FileWrapper> list) {
        this.params.putFileWrapperParams(str, list);
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R params(String str, File file, String str2) {
        this.params.put(str, file, str2);
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R params(String str, File file, String str2, MediaType xVar) {
        this.params.put(str, file, str2, xVar);
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upRequestBody(RequestBody acVar) {
        this.requestBody = acVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upString(String str) {
        this.content = str;
        this.f28382a = HttpParams.MEDIA_TYPE_PLAIN;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upString(String str, MediaType xVar) {
        this.content = str;
        this.f28382a = xVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upJson(String str) {
        this.content = str;
        this.f28382a = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upJson(JSONObject jSONObject) {
        this.content = jSONObject.toString();
        this.f28382a = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upJson(JSONArray jSONArray) {
        this.content = jSONArray.toString();
        this.f28382a = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upBytes(byte[] bArr) {
        this.f28384bs = bArr;
        this.f28382a = HttpParams.MEDIA_TYPE_STREAM;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upBytes(byte[] bArr, MediaType xVar) {
        this.f28384bs = bArr;
        this.f28382a = xVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upFile(File file) {
        this.f28383b = file;
        this.f28382a = HttpUtils.m12614b(file.getName());
        return this;
    }

    @Override // com.lzy.okgo.request.base.HasBody
    public R upFile(File file, MediaType xVar) {
        this.f28383b = file;
        this.f28382a = xVar;
        return this;
    }

    @Override // com.lzy.okgo.request.base.Request
    public RequestBody generateRequestBody() {
        MediaType xVar;
        MediaType xVar2;
        MediaType xVar3;
        if (this.isSpliceUrl) {
            this.url = HttpUtils.m12618a(this.baseUrl, this.params.urlParamsMap);
        }
        RequestBody acVar = this.requestBody;
        if (acVar != null) {
            return acVar;
        }
        String str = this.content;
        if (str != null && (xVar3 = this.f28382a) != null) {
            return RequestBody.m1861a(xVar3, str);
        }
        byte[] bArr = this.f28384bs;
        if (bArr != null && (xVar2 = this.f28382a) != null) {
            return RequestBody.m1859a(xVar2, bArr);
        }
        File file = this.f28383b;
        return (file == null || (xVar = this.f28382a) == null) ? HttpUtils.m12622a(this.params, this.isMultipart) : RequestBody.m1862a(xVar, file);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C7478ab.C7479a m12504a(RequestBody acVar) {
        try {
            headers(HttpHeaders.HEAD_KEY_CONTENT_LENGTH, String.valueOf(acVar.mo930b()));
        } catch (IOException e) {
            OkLogger.m12547a(e);
        }
        return HttpUtils.m12617a(new C7478ab.C7479a(), this.headers);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        MediaType xVar = this.f28382a;
        objectOutputStream.writeObject(xVar == null ? "" : xVar.toString());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (!TextUtils.isEmpty(str)) {
            this.f28382a = MediaType.m937b(str);
        }
    }
}
