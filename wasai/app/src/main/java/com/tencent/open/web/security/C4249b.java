package com.tencent.open.web.security;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.tencent.open.C4183a;
import com.tencent.open.p413a.C4195f;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.web.security.b */
/* loaded from: classes.dex */
public class C4249b extends C4183a {
    @Override // com.tencent.open.C4183a
    /* renamed from: a */
    public void mo5429a(String str, String str2, List<String> list, C4183a.C4184a aVar) {
        C4195f.m5597a("openSDK_LOG.SecureJsBridge", "-->getResult, objectName: " + str + " | methodName: " + str2);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                list.set(i, URLDecoder.decode(list.get(i), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        C4183a.C4185b bVar = this.f18854a.get(str);
        if (bVar != null) {
            C4195f.m5594b("openSDK_LOG.SecureJsBridge", "-->handler != null");
            bVar.call(str2, list, aVar);
            return;
        }
        C4195f.m5594b("openSDK_LOG.SecureJsBridge", "-->handler == null");
        if (aVar != null) {
            aVar.mo5428a();
        }
    }

    @Override // com.tencent.open.C4183a
    /* renamed from: a */
    public boolean mo5430a(WebView webView, String str) {
        C4195f.m5597a("openSDK_LOG.SecureJsBridge", "-->canHandleUrl---url = " + str);
        if (str == null || !Uri.parse(str).getScheme().equals("jsbridge")) {
            return false;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList((str + "/#").split("/")));
        if (arrayList.size() < 7) {
            return false;
        }
        String str2 = (String) arrayList.get(2);
        String str3 = (String) arrayList.get(3);
        String str4 = (String) arrayList.get(4);
        String str5 = (String) arrayList.get(5);
        C4195f.m5597a("openSDK_LOG.SecureJsBridge", "-->canHandleUrl, objectName: " + str2 + " | methodName: " + str3 + " | snStr: " + str4);
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return false;
        }
        try {
            mo5429a(str2, str3, arrayList.subList(6, arrayList.size() - 1), new C4250c(webView, Long.parseLong(str4), str, str5));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
