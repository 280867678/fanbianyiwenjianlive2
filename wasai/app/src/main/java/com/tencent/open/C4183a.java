package com.tencent.open;

import android.net.Uri;
import android.webkit.WebView;
import com.tencent.open.p413a.C4195f;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a */
/* loaded from: classes.dex */
public class C4183a {

    /* renamed from: a */
    protected HashMap<String, C4185b> f18854a = new HashMap<>();

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.a$a */
    /* loaded from: classes.dex */
    public static class C4184a {

        /* renamed from: a */
        protected WeakReference<WebView> f18855a;

        /* renamed from: b */
        protected long f18856b;

        /* renamed from: c */
        protected String f18857c;

        public C4184a(WebView webView, long j, String str) {
            this.f18855a = new WeakReference<>(webView);
            this.f18856b = j;
            this.f18857c = str;
        }

        /* renamed from: a */
        public void mo5427a(Object obj) {
            WebView webView = this.f18855a.get();
            if (webView != null) {
                String str = "'undefined'";
                if (obj instanceof String) {
                    String replace = ((String) obj).replace("\\", "\\\\").replace("'", "\\'");
                    str = "'" + ((Object) replace) + "'";
                } else if ((obj instanceof Number) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Float)) {
                    str = obj.toString();
                } else if (obj instanceof Boolean) {
                    str = obj.toString();
                }
                webView.loadUrl("javascript:window.JsBridge&&JsBridge.callback(" + this.f18856b + ",{'r':0,'result':" + str + "});");
            }
        }

        /* renamed from: a */
        public void mo5428a() {
            WebView webView = this.f18855a.get();
            if (webView != null) {
                webView.loadUrl("javascript:window.JsBridge&&JsBridge.callback(" + this.f18856b + ",{'r':1,'result':'no such method'})");
            }
        }

        /* renamed from: a */
        public void mo5426a(String str) {
            WebView webView = this.f18855a.get();
            if (webView != null) {
                webView.loadUrl("javascript:" + str);
            }
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.a$b */
    /* loaded from: classes.dex */
    public static class C4185b {
        public boolean customCallback() {
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0135, code lost:
            r12.mo5427a((java.lang.Object) null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0138, code lost:
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void call(java.lang.String r10, java.util.List<java.lang.String> r11, com.tencent.open.C4183a.C4184a r12) {
            /*
                Method dump skipped, instructions count: 364
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.C4183a.C4185b.call(java.lang.String, java.util.List, com.tencent.open.a$a):void");
        }
    }

    /* renamed from: a */
    public void m5636a(C4185b bVar, String str) {
        this.f18854a.put(str, bVar);
    }

    /* renamed from: a */
    public void mo5429a(String str, String str2, List<String> list, C4184a aVar) {
        C4195f.m5597a("openSDK_LOG.JsBridge", "getResult---objName = " + str + " methodName = " + str2);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                list.set(i, URLDecoder.decode(list.get(i), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        C4185b bVar = this.f18854a.get(str);
        if (bVar != null) {
            C4195f.m5594b("openSDK_LOG.JsBridge", "call----");
            bVar.call(str2, list, aVar);
            return;
        }
        C4195f.m5594b("openSDK_LOG.JsBridge", "not call----objName NOT FIND");
        if (aVar != null) {
            aVar.mo5428a();
        }
    }

    /* renamed from: a */
    public boolean mo5430a(WebView webView, String str) {
        C4195f.m5597a("openSDK_LOG.JsBridge", "-->canHandleUrl---url = " + str);
        if (str == null || !Uri.parse(str).getScheme().equals("jsbridge")) {
            return false;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList((str + "/#").split("/")));
        if (arrayList.size() < 6) {
            return false;
        }
        List<String> subList = arrayList.subList(4, arrayList.size() - 1);
        C4184a aVar = new C4184a(webView, 4L, str);
        webView.getUrl();
        mo5429a((String) arrayList.get(2), (String) arrayList.get(3), subList, aVar);
        return true;
    }
}
