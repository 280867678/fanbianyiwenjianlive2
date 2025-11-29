package com.lzy.okgo.request.base;

import com.lzy.okgo.model.HttpParams;
import java.io.File;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.lzy.okgo.request.base.a */
/* loaded from: classes2.dex */
public interface HasBody<R> {
    R addFileParams(String str, List<File> list);

    R addFileWrapperParams(String str, List<HttpParams.FileWrapper> list);

    R isMultipart(boolean z);

    R isSpliceUrl(boolean z);

    R params(String str, File file);

    R params(String str, File file, String str2);

    R params(String str, File file, String str2, MediaType xVar);

    R upBytes(byte[] bArr);

    R upBytes(byte[] bArr, MediaType xVar);

    R upFile(File file);

    R upFile(File file, MediaType xVar);

    R upJson(String str);

    R upJson(JSONArray jSONArray);

    R upJson(JSONObject jSONObject);

    R upRequestBody(RequestBody acVar);

    R upString(String str);

    R upString(String str, MediaType xVar);
}
