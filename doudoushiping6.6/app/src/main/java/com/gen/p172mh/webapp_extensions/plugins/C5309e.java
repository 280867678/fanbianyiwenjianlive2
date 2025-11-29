package com.gen.p172mh.webapp_extensions.plugins;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.WebViewLaunchFragment;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.utils.Logger;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.e */
/* loaded from: classes4.dex */
public class C5309e extends Plugin {

    /* renamed from: a */
    public static int f15691a = 1;

    /* renamed from: b */
    public static Map<Integer, C5309e> f15692b = new HashMap();

    /* renamed from: c */
    public int f15693c;

    /* renamed from: d */
    public int f15694d;

    /* renamed from: c */
    private void m52174c(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
    }

    public C5309e() {
        super("open2");
        int i = f15691a + 1;
        f15691a = i;
        this.f15693c = i;
        Logger.m51440i("Open2Plugin", Integer.valueOf(this.f15693c));
        f15692b.put(Integer.valueOf(this.f15693c), this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
        if (r3.equals("open") != false) goto L30;
     */
    @Override // com.gen.p172mh.webapps.Plugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void process(java.lang.String r7, com.gen.p172mh.webapps.Plugin.AbstractC5681b r8) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Open2Plugin id:"
            r0.append(r1)
            com.gen.mh.webapps.listener.IWebFragmentController r1 = r6.webViewFragment
            java.lang.String r1 = r1.getAppID()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.gen.p172mh.webapps.utils.Logger.m51440i(r0, r7)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.Class<java.util.HashMap> r1 = java.util.HashMap.class
            java.lang.Object r7 = r0.fromJson(r7, r1)
            java.util.HashMap r7 = (java.util.HashMap) r7
            java.lang.String r0 = "success"
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            if (r7 == 0) goto Lc7
            java.lang.String r3 = "action"
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 3417674: goto L87;
                case 3556498: goto L7d;
                case 94756344: goto L73;
                case 1490029383: goto L69;
                case 1609155497: goto L5f;
                case 1671672458: goto L55;
                case 1671764162: goto L4b;
                case 1807816594: goto L41;
                default: goto L40;
            }
        L40:
            goto L90
        L41:
            java.lang.String r1 = "postToOpener"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 4
            goto L91
        L4b:
            java.lang.String r1 = "display"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 6
            goto L91
        L55:
            java.lang.String r1 = "dismiss"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 7
            goto L91
        L5f:
            java.lang.String r1 = "testOpener"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 1
            goto L91
        L69:
            java.lang.String r1 = "postMessage"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 3
            goto L91
        L73:
            java.lang.String r1 = "close"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 5
            goto L91
        L7d:
            java.lang.String r1 = "test"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L90
            r1 = 2
            goto L91
        L87:
            java.lang.String r5 = "open"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L90
            goto L91
        L90:
            r1 = -1
        L91:
            switch(r1) {
                case 0: goto Lc3;
                case 1: goto Lbf;
                case 2: goto Lbb;
                case 3: goto Lb7;
                case 4: goto Lb3;
                case 5: goto Laf;
                case 6: goto Lab;
                case 7: goto La7;
                default: goto L94;
            }
        L94:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r7.put(r0, r2)
            java.lang.String r0 = "msg"
            java.lang.String r1 = "can not find the action"
            r7.put(r0, r1)
            r8.response(r7)
            goto Ld2
        La7:
            r6.m52172e(r7, r8)
            goto Ld2
        Lab:
            r6.m52173d(r7, r8)
            goto Ld2
        Laf:
            r6.m52174c(r7, r8)
            goto Ld2
        Lb3:
            r6.m52177a(r7, r8)
            goto Ld2
        Lb7:
            r6.m52175b(r7, r8)
            goto Ld2
        Lbb:
            r6.m52171f(r7, r8)
            goto Ld2
        Lbf:
            r6.m52180a(r8)
            goto Ld2
        Lc3:
            r6.m52178a(r7, r8)
            goto Ld2
        Lc7:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r7.put(r0, r2)
            r8.response(r7)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapp_extensions.plugins.C5309e.process(java.lang.String, com.gen.mh.webapps.Plugin$b):void");
    }

    /* renamed from: d */
    private void m52173d(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        if (!map.containsKey("id") || !f15692b.containsKey(Integer.valueOf(((Number) map.get("id")).intValue()))) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            bVar.response(hashMap);
            return;
        }
        m52176b(f15692b.get(Integer.valueOf(((Number) map.get("id")).intValue())).getWebViewFragment().getFragment());
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, false);
        bVar.response(hashMap2);
    }

    /* renamed from: e */
    private void m52172e(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        if (!map.containsKey("id") || !f15692b.containsKey(Integer.valueOf(((Number) map.get("id")).intValue()))) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            bVar.response(hashMap);
            return;
        }
        f15692b.get(Integer.valueOf(((Number) map.get("id")).intValue())).m52179a(getWebViewFragment().getFragment());
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, false);
        bVar.response(hashMap2);
    }

    /* renamed from: a */
    private void m52179a(WebViewLaunchFragment webViewLaunchFragment) {
        getWebViewFragment().dismiss(webViewLaunchFragment);
    }

    /* renamed from: b */
    private void m52176b(WebViewLaunchFragment webViewLaunchFragment) {
        getWebViewFragment().display(webViewLaunchFragment);
    }

    /* renamed from: f */
    private void m52171f(Map map, Plugin.AbstractC5681b bVar) {
        String str = (String) map.get("url");
        boolean z = true;
        if (str.startsWith("wapp:")) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            hashMap.put("result", true);
            bVar.response(hashMap);
        } else if (str.startsWith("http")) {
            if (new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(getWebViewFragment().getContext().getPackageManager()) == null) {
                z = false;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, true);
            hashMap2.put("result", Boolean.valueOf(z));
            bVar.response(hashMap2);
        } else {
            HashMap hashMap3 = new HashMap();
            hashMap3.put(C16398a.f51290X, false);
            hashMap3.put("result", Boolean.valueOf(m52181a(getWebViewFragment().getContext(), str)));
            bVar.response(hashMap3);
        }
    }

    /* renamed from: a */
    public boolean m52181a(Context context, String str) {
        return new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(context.getPackageManager()) != null;
    }

    /* renamed from: a */
    private void m52180a(Plugin.AbstractC5681b bVar) {
        int i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        HashMap hashMap = new HashMap();
        boolean z = true;
        hashMap.put(C16398a.f51290X, true);
        if (i == -1 || !f15692b.containsKey(Integer.valueOf(i))) {
            z = false;
        }
        hashMap.put("hasOpener", Boolean.valueOf(z));
        bVar.response(hashMap);
    }

    /* renamed from: a */
    public void m52177a(Map map, Plugin.AbstractC5681b bVar) {
        int i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        if (i == -1 || !f15692b.containsKey(Integer.valueOf(i))) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("msg", "can not find opener");
            bVar.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", C17720u.f56325aw);
        hashMap2.put("from", "subwindow");
        hashMap2.put(C16398a.f51310e, map.get(C16398a.f51310e));
        hashMap2.put("id", Integer.valueOf(this.f15693c));
        f15692b.get(Integer.valueOf(i)).executor.executeEvent("open2.event", hashMap2, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.plugins.e.1
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.m51441i(obj);
            }
        });
        HashMap hashMap3 = new HashMap();
        hashMap3.put(C16398a.f51290X, true);
        bVar.response(hashMap3);
    }

    /* renamed from: b */
    public void m52175b(Map map, Plugin.AbstractC5681b bVar) {
        int intValue = ((Number) map.get("id")).intValue();
        if (intValue == -1 || !f15692b.containsKey(Integer.valueOf(intValue))) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("msg", "can not find opener");
            bVar.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", C17720u.f56325aw);
        hashMap2.put("from", "opener");
        hashMap2.put(C16398a.f51310e, map.get(C16398a.f51310e));
        hashMap2.put("id", Integer.valueOf(intValue));
        f15692b.get(Integer.valueOf(intValue)).executor.executeEvent("open2.event", hashMap2, null);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(C16398a.f51290X, true);
        bVar.response(hashMap3);
    }

    /* renamed from: a */
    private void m52178a(HashMap<String, Object> hashMap, Plugin.AbstractC5681b bVar) {
        String str = (String) hashMap.get("url");
        boolean z = true;
        if (hashMap.containsKey(C17720u.f56329b) && ((Boolean) hashMap.get(C17720u.f56329b)).booleanValue()) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, true);
            hashMap2.put("id", Integer.valueOf(f15691a + 1));
            bVar.response(hashMap2);
            getWebViewFragment().gotoNewWebApp(hashMap, this.f15693c);
        } else if (str.startsWith("wapp:")) {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put(C16398a.f51290X, true);
                hashMap3.put("id", Integer.valueOf(f15691a + 1));
                bVar.response(hashMap3);
                getWebViewFragment().gotoNewWebApp(parse, this.f15693c);
            }
        } else if (hashMap.get("system") != null && ((Boolean) hashMap.get("system")).booleanValue()) {
            HashMap hashMap4 = new HashMap();
            hashMap4.put(C16398a.f51290X, true);
            bVar.response(hashMap4);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            getWebViewFragment().getFragment().startActivity(intent);
        } else if (str.startsWith("http")) {
            Intent intent2 = new Intent(getWebViewFragment().getContext(), OpenWebActivity.class);
            intent2.putExtra("open_url", str);
            intent2.putExtra("webapp_opener_id", this.f15694d);
            intent2.putExtra("open_option", hashMap);
            getWebViewFragment().getFragment().startActivity(intent2);
            HashMap hashMap5 = new HashMap();
            hashMap5.put(C16398a.f51290X, true);
            hashMap5.put("id", Integer.valueOf(this.f15694d));
            bVar.response(hashMap5);
        } else {
            Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent3.resolveActivity(getWebViewFragment().getContext().getPackageManager()) == null) {
                z = false;
            }
            HashMap hashMap6 = new HashMap();
            hashMap6.put(C16398a.f51290X, true);
            bVar.response(hashMap6);
            if (z) {
                getWebViewFragment().getFragment().startActivity(intent3);
            } else {
                Toast.makeText(getWebViewFragment().getContext(), "未安装相关应用", 0).show();
            }
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        super.unload();
        int i = (getWebViewFragment() == null || getWebViewFragment().getFragment() == null || getWebViewFragment().getFragment().getArguments() == null) ? -1 : getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        f15692b.remove(Integer.valueOf(this.f15693c));
        if (i != -1 && f15692b.containsKey(Integer.valueOf(i))) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "unload");
            hashMap.put("from", "subwindow");
            hashMap.put("id", Integer.valueOf(this.f15693c));
            f15692b.get(Integer.valueOf(i)).executor.executeEvent("open2.event", hashMap, null);
        }
    }
}
