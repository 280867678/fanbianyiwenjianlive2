package com.gen.mh.webapp_extensions.plugins;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import com.alipay.sdk.util.l;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.WebViewLaunchFragment;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.HashMap;
import java.util.Map;

public class Open2Plugin extends Plugin {
    public static int Open2PluginId = 1;
    public static Map<Integer, Open2Plugin> openerMap = new HashMap();
    public int currentId;
    public int webOpenId;

    private void close(Map<String, Object> map, PluginCallback pluginCallback) {
    }

    public Open2Plugin() {
        super("open2");
        int i = Open2PluginId + 1;
        Open2PluginId = i;
        this.currentId = i;
        Logger.i("Open2Plugin", Integer.valueOf(this.currentId));
        openerMap.put(Integer.valueOf(this.currentId), this);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void process(java.lang.String r7, com.gen.mh.webapps.Plugin.PluginCallback r8) {
        /*
        r6 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Open2Plugin id:";
        r0.append(r1);
        r1 = r6.webViewFragment;
        r1 = r1.getAppID();
        r0.append(r1);
        r0 = r0.toString();
        com.gen.mh.webapps.utils.Logger.e(r0, r7);
        r0 = new com.google.gson.Gson;
        r0.<init>();
        r1 = java.util.HashMap.class;
        r7 = r0.fromJson(r7, r1);
        r7 = (java.util.HashMap) r7;
        r0 = "success";
        r1 = 0;
        r2 = java.lang.Boolean.valueOf(r1);
        if (r7 == 0) goto L_0x00c7;
    L_0x0030:
        r3 = "action";
        r3 = r7.get(r3);
        r3 = (java.lang.String) r3;
        r4 = -1;
        r5 = r3.hashCode();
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
        };
    L_0x0040:
        goto L_0x0090;
    L_0x0041:
        r1 = "postToOpener";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x0049:
        r1 = 4;
        goto L_0x0091;
    L_0x004b:
        r1 = "display";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x0053:
        r1 = 6;
        goto L_0x0091;
    L_0x0055:
        r1 = "dismiss";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x005d:
        r1 = 7;
        goto L_0x0091;
    L_0x005f:
        r1 = "testOpener";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x0067:
        r1 = 1;
        goto L_0x0091;
    L_0x0069:
        r1 = "postMessage";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x0071:
        r1 = 3;
        goto L_0x0091;
    L_0x0073:
        r1 = "close";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x007b:
        r1 = 5;
        goto L_0x0091;
    L_0x007d:
        r1 = "test";
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0090;
    L_0x0085:
        r1 = 2;
        goto L_0x0091;
    L_0x0087:
        r5 = "open";
        r3 = r3.equals(r5);
        if (r3 == 0) goto L_0x0090;
    L_0x008f:
        goto L_0x0091;
    L_0x0090:
        r1 = -1;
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
        };
    L_0x0094:
        r7 = new java.util.HashMap;
        r7.<init>();
        r7.put(r0, r2);
        r0 = "msg";
        r1 = "can not find the action";
        r7.put(r0, r1);
        r8.response(r7);
        goto L_0x00d2;
    L_0x00a7:
        r6.dismiss(r7, r8);
        goto L_0x00d2;
    L_0x00ab:
        r6.display(r7, r8);
        goto L_0x00d2;
    L_0x00af:
        r6.close(r7, r8);
        goto L_0x00d2;
    L_0x00b3:
        r6.postToOpener(r7, r8);
        goto L_0x00d2;
    L_0x00b7:
        r6.postMessage(r7, r8);
        goto L_0x00d2;
    L_0x00bb:
        r6.test(r7, r8);
        goto L_0x00d2;
    L_0x00bf:
        r6.hasOpener(r8);
        goto L_0x00d2;
    L_0x00c3:
        r6.openWebApp(r7, r8);
        goto L_0x00d2;
    L_0x00c7:
        r7 = new java.util.HashMap;
        r7.<init>();
        r7.put(r0, r2);
        r8.response(r7);
    L_0x00d2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.plugins.Open2Plugin.process(java.lang.String, com.gen.mh.webapps.Plugin$PluginCallback):void");
    }

    private void display(Map<String, Object> map, PluginCallback pluginCallback) {
        String str = "id";
        boolean containsKey = map.containsKey(str);
        Boolean valueOf = Boolean.valueOf(false);
        String str2 = "success";
        if (containsKey && openerMap.containsKey(Integer.valueOf(((Number) map.get(str)).intValue()))) {
            doDisplay(((Open2Plugin) openerMap.get(Integer.valueOf(((Number) map.get(str)).intValue()))).getWebViewFragment().getFragment());
            map = new HashMap();
            map.put(str2, valueOf);
            pluginCallback.response(map);
            return;
        }
        map = new HashMap();
        map.put(str2, valueOf);
        pluginCallback.response(map);
    }

    private void dismiss(Map<String, Object> map, PluginCallback pluginCallback) {
        String str = "id";
        boolean containsKey = map.containsKey(str);
        Boolean valueOf = Boolean.valueOf(false);
        String str2 = "success";
        if (containsKey && openerMap.containsKey(Integer.valueOf(((Number) map.get(str)).intValue()))) {
            ((Open2Plugin) openerMap.get(Integer.valueOf(((Number) map.get(str)).intValue()))).doDismiss(getWebViewFragment().getFragment());
            map = new HashMap();
            map.put(str2, valueOf);
            pluginCallback.response(map);
            return;
        }
        map = new HashMap();
        map.put(str2, valueOf);
        pluginCallback.response(map);
    }

    private void doDismiss(WebViewLaunchFragment webViewLaunchFragment) {
        getWebViewFragment().dismiss(webViewLaunchFragment);
    }

    private void doDisplay(WebViewLaunchFragment webViewLaunchFragment) {
        getWebViewFragment().display(webViewLaunchFragment);
    }

    private void test(Map map, PluginCallback pluginCallback) {
        String str = (String) map.get("url");
        boolean startsWith = str.startsWith("wapp:");
        String str2 = l.c;
        String str3 = "success";
        boolean z = true;
        Boolean valueOf = Boolean.valueOf(true);
        if (startsWith) {
            map = new HashMap();
            map.put(str3, valueOf);
            map.put(str2, valueOf);
            pluginCallback.response(map);
        } else if (str.startsWith("http")) {
            if (new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(getWebViewFragment().getContext().getPackageManager()) == null) {
                z = false;
            }
            map = new HashMap();
            map.put(str3, valueOf);
            map.put(str2, Boolean.valueOf(z));
            pluginCallback.response(map);
        } else {
            Map hashMap = new HashMap();
            hashMap.put(str3, Boolean.valueOf(false));
            hashMap.put(str2, Boolean.valueOf(checkSchemeInstalled(getWebViewFragment().getContext(), str)));
            pluginCallback.response(hashMap);
        }
    }

    public boolean checkSchemeInstalled(android.content.Context r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r5.getPackageManager();
        r1 = android.net.Uri.parse(r6);
        r2 = new android.content.Intent;
        r3 = "android.intent.action.VIEW";
        r2.<init>(r3, r1);
        r5 = r5.getPackageManager();
        r5 = r2.resolveActivity(r5);
        r1 = 1;
        r2 = 0;
        if (r5 == 0) goto L_0x001d;
    L_0x001b:
        r5 = 1;
        goto L_0x001e;
    L_0x001d:
        r5 = 0;
    L_0x001e:
        if (r5 != 0) goto L_0x002e;
    L_0x0020:
        r5 = r0.getLaunchIntentForPackage(r6);
        if (r5 == 0) goto L_0x002f;
    L_0x0026:
        r5 = r5.resolveActivity(r0);	 Catch:{ Exception -> 0x002f }
        if (r5 == 0) goto L_0x002f;
    L_0x002c:
        r2 = 1;
        goto L_0x002f;
    L_0x002e:
        r2 = r5;
    L_0x002f:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.plugins.Open2Plugin.checkSchemeInstalled(android.content.Context, java.lang.String):boolean");
    }

    private void hasOpener(PluginCallback pluginCallback) {
        int i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        Map hashMap = new HashMap();
        boolean z = true;
        hashMap.put("success", Boolean.valueOf(true));
        if (i == -1 || !openerMap.containsKey(Integer.valueOf(i))) {
            z = false;
        }
        hashMap.put("hasOpener", Boolean.valueOf(z));
        pluginCallback.response(hashMap);
    }

    public void postToOpener(Map map, PluginCallback pluginCallback) {
        int i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
        String str = "success";
        if (i == -1 || !openerMap.containsKey(Integer.valueOf(i))) {
            map = new HashMap();
            map.put(str, Boolean.valueOf(false));
            map.put("msg", "can not find opener");
            pluginCallback.response(map);
            return;
        }
        Open2Plugin open2Plugin = (Open2Plugin) openerMap.get(Integer.valueOf(i));
        Map hashMap = new HashMap();
        hashMap.put("type", RED.MESSAGE);
        hashMap.put(ApiConstant.FROM, "subwindow");
        String str2 = UriUtil.LOCAL_CONTENT_SCHEME;
        hashMap.put(str2, map.get(str2));
        hashMap.put("id", Integer.valueOf(this.currentId));
        open2Plugin.executor.executeEvent("open2.event", hashMap, new JSResponseListener() {
            public void onResponse(Object obj) {
                Logger.i(obj);
            }
        });
        map = new HashMap();
        map.put(str, Boolean.valueOf(true));
        pluginCallback.response(map);
    }

    public void postMessage(Map map, PluginCallback pluginCallback) {
        String str = "id";
        int intValue = ((Number) map.get(str)).intValue();
        String str2 = "success";
        if (intValue == -1 || !openerMap.containsKey(Integer.valueOf(intValue))) {
            map = new HashMap();
            map.put(str2, Boolean.valueOf(false));
            map.put("msg", "can not find opener");
            pluginCallback.response(map);
            return;
        }
        Open2Plugin open2Plugin = (Open2Plugin) openerMap.get(Integer.valueOf(intValue));
        Map hashMap = new HashMap();
        hashMap.put("type", RED.MESSAGE);
        hashMap.put(ApiConstant.FROM, "opener");
        String str3 = UriUtil.LOCAL_CONTENT_SCHEME;
        hashMap.put(str3, map.get(str3));
        hashMap.put(str, Integer.valueOf(intValue));
        open2Plugin.executor.executeEvent("open2.event", hashMap, null);
        map = new HashMap();
        map.put(str2, Boolean.valueOf(true));
        pluginCallback.response(map);
    }

    private void openWebApp(HashMap<String, Object> hashMap, PluginCallback pluginCallback) {
        String str = (String) hashMap.get("url");
        String str2 = "app";
        boolean containsKey = hashMap.containsKey(str2);
        String str3 = "id";
        String str4 = "success";
        boolean z = true;
        Boolean valueOf = Boolean.valueOf(true);
        if (containsKey && ((Boolean) hashMap.get(str2)).booleanValue()) {
            Map hashMap2 = new HashMap();
            hashMap2.put(str4, valueOf);
            hashMap2.put(str3, Integer.valueOf(Open2PluginId + 1));
            pluginCallback.response(hashMap2);
            getWebViewFragment().gotoNewWebApp(hashMap, this.currentId);
            return;
        }
        str2 = "androidPackage";
        CharSequence charSequence = "未安装相关应用";
        if (hashMap.get(str2) != null && ((Boolean) hashMap.get(str2)).booleanValue()) {
            PackageManager packageManager = getWebViewFragment().getContext().getPackageManager();
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            if (launchIntentForPackage.resolveActivity(packageManager) == null) {
                z = false;
            }
            if (z) {
                try {
                    checkData(launchIntentForPackage, (Map) hashMap.get("params"));
                } catch (HashMap<String, Object> hashMap3) {
                    hashMap3.printStackTrace();
                }
                launchIntentForPackage.addFlags(268435456);
                getWebViewFragment().getActivity().runOnUiThread(new -$$Lambda$Open2Plugin$aKSDRxjN7C60ww0Tkp1VRX86o1g(this, launchIntentForPackage));
            } else {
                Toast.makeText(getWebViewFragment().getContext(), charSequence, 0).show();
            }
            hashMap3 = new HashMap();
            hashMap3.put(str4, Boolean.valueOf(z));
            pluginCallback.response(hashMap3);
        } else if (str.startsWith("wapp:")) {
            hashMap3 = Uri.parse(str);
            if (hashMap3 != null) {
                hashMap2 = new HashMap();
                hashMap2.put(str4, valueOf);
                hashMap2.put(str3, Integer.valueOf(Open2PluginId + 1));
                pluginCallback.response(hashMap2);
                getWebViewFragment().gotoNewWebApp(hashMap3, this.currentId);
            }
        } else {
            str2 = "system";
            String str5 = "android.intent.action.VIEW";
            if (hashMap3.get(str2) != null && ((Boolean) hashMap3.get(str2)).booleanValue()) {
                hashMap3 = new HashMap();
                hashMap3.put(str4, valueOf);
                pluginCallback.response(hashMap3);
                hashMap3 = new Intent();
                hashMap3.setAction(str5);
                hashMap3.setData(Uri.parse(str));
                getWebViewFragment().getFragment().startActivity(hashMap3);
            } else if (str.startsWith("http")) {
                Intent intent = new Intent(getWebViewFragment().getContext(), OpenWebActivity.class);
                intent.putExtra("open_url", str);
                intent.putExtra("webapp_opener_id", this.webOpenId);
                intent.putExtra("open_option", hashMap3);
                getWebViewFragment().getFragment().startActivity(intent);
                hashMap3 = new HashMap();
                hashMap3.put(str4, valueOf);
                hashMap3.put(str3, Integer.valueOf(this.webOpenId));
                pluginCallback.response(hashMap3);
            } else {
                hashMap3 = new Intent(str5, Uri.parse(str));
                if (hashMap3.resolveActivity(getWebViewFragment().getContext().getPackageManager()) == null) {
                    z = false;
                }
                hashMap2 = new HashMap();
                hashMap2.put(str4, valueOf);
                pluginCallback.response(hashMap2);
                if (z) {
                    hashMap3.addFlags(268435456);
                    getWebViewFragment().getFragment().startActivity(hashMap3);
                } else {
                    Toast.makeText(getWebViewFragment().getContext(), charSequence, 0).show();
                }
            }
        }
    }

    public /* synthetic */ void lambda$openWebApp$0$Open2Plugin(Intent intent) {
        getWebViewFragment().getContext().startActivity(intent);
    }

    private void checkData(Intent intent, Map<String, String> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                if (map.get(str) != null) {
                    intent.putExtra(str, (String) map.get(str));
                }
            }
        }
    }

    public void unload() {
        int i;
        super.unload();
        if (!(getWebViewFragment() == null || getWebViewFragment().getFragment() == null)) {
            if (getWebViewFragment().getFragment().getArguments() != null) {
                i = getWebViewFragment().getFragment().getArguments().getInt("webapp_opener_id", -1);
                openerMap.remove(Integer.valueOf(this.currentId));
                if (i != -1 && openerMap.containsKey(Integer.valueOf(i))) {
                    Open2Plugin open2Plugin = (Open2Plugin) openerMap.get(Integer.valueOf(i));
                    Map hashMap = new HashMap();
                    hashMap.put("type", "unload");
                    hashMap.put(ApiConstant.FROM, "subwindow");
                    hashMap.put("id", Integer.valueOf(this.currentId));
                    open2Plugin.executor.executeEvent("open2.event", hashMap, null);
                    return;
                }
            }
        }
        i = -1;
        openerMap.remove(Integer.valueOf(this.currentId));
        if (i != -1) {
        }
    }
}
