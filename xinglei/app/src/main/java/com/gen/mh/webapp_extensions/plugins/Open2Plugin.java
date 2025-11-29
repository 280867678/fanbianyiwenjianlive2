package com.gen.mh.webapp_extensions.plugins;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import com.alipay.sdk.util.l;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.WebViewLaunchFragment;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class Open2Plugin extends Plugin {
    public static int Open2PluginId = 1;
    public static Map<Integer, Open2Plugin> openerMap = new HashMap();
    public int currentId;
    public int webOpenId;

    private void close(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
    }

    public Open2Plugin() {
        super("open2");
        int i = Open2PluginId + 1;
        Open2PluginId = i;
        this.currentId = i;
        Logger.i("Open2Plugin", Integer.valueOf(this.currentId));
        openerMap.put(Integer.valueOf(this.currentId), this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
        if (r3.equals("open") != false) goto L_0x0091;
     */
    @Override // com.gen.mh.webapps.Plugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void process(java.lang.String r7, com.gen.mh.webapps.Plugin.PluginCallback r8) {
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
            com.gen.mh.webapps.utils.Logger.e(r0, r7)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.Class<java.util.HashMap> r1 = java.util.HashMap.class
            java.lang.Object r7 = r0.fromJson(r7, r1)
            java.util.HashMap r7 = (java.util.HashMap) r7
            java.lang.String r0 = "success"
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            if (r7 == 0) goto L_0x00c7
            java.lang.String r3 = "action"
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 3417674: goto L_0x0087;
                case 3556498: goto L_0x007d;
                case 94756344: goto L_0x0073;
                case 1490029383: goto L_0x0069;
                case 1609155497: goto L_0x005f;
                case 1671672458: goto L_0x0055;
                case 1671764162: goto L_0x004b;
                case 1807816594: goto L_0x0041;
                default: goto L_0x0040;
            }
        L_0x0040:
            goto L_0x0090
        L_0x0041:
            java.lang.String r1 = "postToOpener"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 4
            goto L_0x0091
        L_0x004b:
            java.lang.String r1 = "display"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 6
            goto L_0x0091
        L_0x0055:
            java.lang.String r1 = "dismiss"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 7
            goto L_0x0091
        L_0x005f:
            java.lang.String r1 = "testOpener"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 1
            goto L_0x0091
        L_0x0069:
            java.lang.String r1 = "postMessage"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 3
            goto L_0x0091
        L_0x0073:
            java.lang.String r1 = "close"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 5
            goto L_0x0091
        L_0x007d:
            java.lang.String r1 = "test"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0090
            r1 = 2
            goto L_0x0091
        L_0x0087:
            java.lang.String r5 = "open"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0090
            goto L_0x0091
        L_0x0090:
            r1 = -1
        L_0x0091:
            switch(r1) {
                case 0: goto L_0x00c3;
                case 1: goto L_0x00bf;
                case 2: goto L_0x00bb;
                case 3: goto L_0x00b7;
                case 4: goto L_0x00b3;
                case 5: goto L_0x00af;
                case 6: goto L_0x00ab;
                case 7: goto L_0x00a7;
                default: goto L_0x0094;
            }
        L_0x0094:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r7.put(r0, r2)
            java.lang.String r0 = "msg"
            java.lang.String r1 = "can not find the action"
            r7.put(r0, r1)
            r8.response(r7)
            goto L_0x00d2
        L_0x00a7:
            r6.dismiss(r7, r8)
            goto L_0x00d2
        L_0x00ab:
            r6.display(r7, r8)
            goto L_0x00d2
        L_0x00af:
            r6.close(r7, r8)
            goto L_0x00d2
        L_0x00b3:
            r6.postToOpener(r7, r8)
            goto L_0x00d2
        L_0x00b7:
            r6.postMessage(r7, r8)
            goto L_0x00d2
        L_0x00bb:
            r6.test(r7, r8)
            goto L_0x00d2
        L_0x00bf:
            r6.hasOpener(r8)
            goto L_0x00d2
        L_0x00c3:
            r6.openWebApp(r7, r8)
            goto L_0x00d2
        L_0x00c7:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r7.put(r0, r2)
            r8.response(r7)
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.plugins.Open2Plugin.process(java.lang.String, com.gen.mh.webapps.Plugin$PluginCallback):void");
    }

    private void display(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        if (!map.containsKey("id") || !openerMap.containsKey(Integer.valueOf(((Number) map.get("id")).intValue()))) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            pluginCallback.response(hashMap);
            return;
        }
        doDisplay(openerMap.get(Integer.valueOf(((Number) map.get("id")).intValue())).getWebViewFragment().getFragment());
        HashMap hashMap2 = new HashMap();
        hashMap2.put("success", false);
        pluginCallback.response(hashMap2);
    }

    private void dismiss(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        if (!map.containsKey("id") || !openerMap.containsKey(Integer.valueOf(((Number) map.get("id")).intValue()))) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            pluginCallback.response(hashMap);
            return;
        }
        openerMap.get(Integer.valueOf(((Number) map.get("id")).intValue())).doDismiss(getWebViewFragment().getFragment());
        HashMap hashMap2 = new HashMap();
        hashMap2.put("success", false);
        pluginCallback.response(hashMap2);
    }

    private void doDismiss(WebViewLaunchFragment webViewLaunchFragment) {
        getWebViewFragment().dismiss(webViewLaunchFragment);
    }

    private void doDisplay(WebViewLaunchFragment webViewLaunchFragment) {
        getWebViewFragment().display(webViewLaunchFragment);
    }

    private void test(Map map, Plugin.PluginCallback pluginCallback) {
        String str = (String) map.get("url");
        boolean z = true;
        if (str.startsWith("wapp:")) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", true);
            hashMap.put(l.c, true);
            pluginCallback.response(hashMap);
        } else if (str.startsWith("http")) {
            if (new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(getWebViewFragment().getContext().getPackageManager()) == null) {
                z = false;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("success", true);
            hashMap2.put(l.c, Boolean.valueOf(z));
            pluginCallback.response(hashMap2);
        } else {
            HashMap hashMap3 = new HashMap();
            hashMap3.put("success", false);
            hashMap3.put(l.c, Boolean.valueOf(checkSchemeInstalled(getWebViewFragment().getContext(), str)));
            pluginCallback.response(hashMap3);
        }
    }

    public boolean checkSchemeInstalled(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        boolean z = new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(context.getPackageManager()) != null;
        if (z) {
            return z;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return false;
        }
        try {
            return launchIntentForPackage.resolveActivity(packageManager) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    private void hasOpener(Plugin.PluginCallback pluginCallback) {
        int i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        HashMap hashMap = new HashMap();
        boolean z = true;
        hashMap.put("success", true);
        if (i == -1 || !openerMap.containsKey(Integer.valueOf(i))) {
            z = false;
        }
        hashMap.put("hasOpener", Boolean.valueOf(z));
        pluginCallback.response(hashMap);
    }

    public void postToOpener(Map map, Plugin.PluginCallback pluginCallback) {
        int i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        if (i == -1 || !openerMap.containsKey(Integer.valueOf(i))) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            hashMap.put("msg", "can not find opener");
            pluginCallback.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", EventBusHub.RED.MESSAGE);
        hashMap2.put(ApiConstant.FROM, "subwindow");
        hashMap2.put(UriUtil.LOCAL_CONTENT_SCHEME, map.get(UriUtil.LOCAL_CONTENT_SCHEME));
        hashMap2.put("id", Integer.valueOf(this.currentId));
        openerMap.get(Integer.valueOf(i)).executor.executeEvent("open2.event", hashMap2, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.plugins.Open2Plugin.1
            @Override // com.gen.mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.i(obj);
            }
        });
        HashMap hashMap3 = new HashMap();
        hashMap3.put("success", true);
        pluginCallback.response(hashMap3);
    }

    public void postMessage(Map map, Plugin.PluginCallback pluginCallback) {
        int intValue = ((Number) map.get("id")).intValue();
        if (intValue == -1 || !openerMap.containsKey(Integer.valueOf(intValue))) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            hashMap.put("msg", "can not find opener");
            pluginCallback.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", EventBusHub.RED.MESSAGE);
        hashMap2.put(ApiConstant.FROM, "opener");
        hashMap2.put(UriUtil.LOCAL_CONTENT_SCHEME, map.get(UriUtil.LOCAL_CONTENT_SCHEME));
        hashMap2.put("id", Integer.valueOf(intValue));
        openerMap.get(Integer.valueOf(intValue)).executor.executeEvent("open2.event", hashMap2, null);
        HashMap hashMap3 = new HashMap();
        hashMap3.put("success", true);
        pluginCallback.response(hashMap3);
    }

    private void openWebApp(HashMap<String, Object> hashMap, Plugin.PluginCallback pluginCallback) {
        String str = (String) hashMap.get("url");
        boolean z = true;
        if (hashMap.containsKey("app") && ((Boolean) hashMap.get("app")).booleanValue()) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("success", true);
            hashMap2.put("id", Integer.valueOf(Open2PluginId + 1));
            pluginCallback.response(hashMap2);
            getWebViewFragment().gotoNewWebApp(hashMap, this.currentId);
        } else if (hashMap.get("androidPackage") != null && ((Boolean) hashMap.get("androidPackage")).booleanValue()) {
            PackageManager packageManager = getWebViewFragment().getContext().getPackageManager();
            final Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            if (launchIntentForPackage.resolveActivity(packageManager) == null) {
                z = false;
            }
            if (z) {
                try {
                    checkData(launchIntentForPackage, (Map) hashMap.get("params"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                launchIntentForPackage.addFlags(268435456);
                getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.plugins.-$$Lambda$Open2Plugin$aKSDRxjN7C60ww0Tkp1VRX86o1g
                    @Override // java.lang.Runnable
                    public final void run() {
                        Open2Plugin.this.lambda$openWebApp$0$Open2Plugin(launchIntentForPackage);
                    }
                });
            } else {
                Toast.makeText(getWebViewFragment().getContext(), "未安装相关应用", 0).show();
            }
            HashMap hashMap3 = new HashMap();
            hashMap3.put("success", Boolean.valueOf(z));
            pluginCallback.response(hashMap3);
        } else if (str.startsWith("wapp:")) {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                HashMap hashMap4 = new HashMap();
                hashMap4.put("success", true);
                hashMap4.put("id", Integer.valueOf(Open2PluginId + 1));
                pluginCallback.response(hashMap4);
                getWebViewFragment().gotoNewWebApp(parse, this.currentId);
            }
        } else if (hashMap.get("system") != null && ((Boolean) hashMap.get("system")).booleanValue()) {
            HashMap hashMap5 = new HashMap();
            hashMap5.put("success", true);
            pluginCallback.response(hashMap5);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            getWebViewFragment().getFragment().startActivity(intent);
        } else if (str.startsWith("http")) {
            Intent intent2 = new Intent(getWebViewFragment().getContext(), OpenWebActivity.class);
            intent2.putExtra("open_url", str);
            intent2.putExtra("webapp_opener_id", this.webOpenId);
            intent2.putExtra("open_option", hashMap);
            getWebViewFragment().getFragment().startActivity(intent2);
            HashMap hashMap6 = new HashMap();
            hashMap6.put("success", true);
            hashMap6.put("id", Integer.valueOf(this.webOpenId));
            pluginCallback.response(hashMap6);
        } else {
            Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent3.resolveActivity(getWebViewFragment().getContext().getPackageManager()) == null) {
                z = false;
            }
            HashMap hashMap7 = new HashMap();
            hashMap7.put("success", true);
            pluginCallback.response(hashMap7);
            if (z) {
                intent3.addFlags(268435456);
                getWebViewFragment().getFragment().startActivity(intent3);
                return;
            }
            Toast.makeText(getWebViewFragment().getContext(), "未安装相关应用", 0).show();
        }
    }

    public /* synthetic */ void lambda$openWebApp$0$Open2Plugin(Intent intent) {
        getWebViewFragment().getContext().startActivity(intent);
    }

    private void checkData(Intent intent, Map<String, String> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                if (map.get(str) != null) {
                    intent.putExtra(str, map.get(str));
                }
            }
        }
    }

    @Override // com.gen.mh.webapps.Plugin
    public void unload() {
        super.unload();
        int i = (getWebViewFragment() == null || getWebViewFragment().getFragment() == null || getWebViewFragment().getFragment().getArguments() == null) ? -1 : getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        openerMap.remove(Integer.valueOf(this.currentId));
        if (i != -1 && openerMap.containsKey(Integer.valueOf(i))) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "unload");
            hashMap.put(ApiConstant.FROM, "subwindow");
            hashMap.put("id", Integer.valueOf(this.currentId));
            openerMap.get(Integer.valueOf(i)).executor.executeEvent("open2.event", hashMap, null);
        }
    }
}
