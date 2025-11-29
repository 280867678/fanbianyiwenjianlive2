package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapps.Plugin;

public class ScreenShotPlugin extends Plugin {
    public ScreenShotPlugin() {
        super("screenshot");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void process(java.lang.String r7, com.gen.mh.webapps.Plugin.PluginCallback r8) {
        /*
        r6 = this;
        r7 = 0;
        r0 = r6.getWebViewFragment();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r0 = r0.getActivity();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r0 = r0.getWindow();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r0 = r0.getDecorView();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r1 = 1;
        r0.setDrawingCacheEnabled(r1);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r0.buildDrawingCache();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r0 = r0.getDrawingCache();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r1 = new java.io.File;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2 = new java.lang.StringBuilder;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2.<init>();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r3 = com.mh.webappStart.util.Constants.GALLERY_PATH;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2.append(r3);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r3 = java.io.File.separator;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2.append(r3);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r3 = java.lang.System.currentTimeMillis();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2.append(r3);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r3 = ".jpg";
        r2.append(r3);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2 = r2.toString();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r1.<init>(r2);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2 = new java.io.FileOutputStream;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2.<init>(r1);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r3 = android.graphics.Bitmap.CompressFormat.PNG;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r4 = 80;
        r0 = r0.compress(r3, r4, r2);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x0073 }
        r2.flush();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r2.close();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r2 = new android.content.Intent;	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r3 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE";
        r2.<init>(r3);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r1 = android.net.Uri.fromFile(r1);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r2.setData(r1);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r1 = r6.getWebViewFragment();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r1 = r1.getContext();	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r1.sendBroadcast(r2);	 Catch:{ FileNotFoundException -> 0x007d, IOException -> 0x0078, Exception -> 0x006e }
        r7 = r0;
        goto L_0x0081;
    L_0x006e:
        r7 = move-exception;
        r5 = r0;
        r0 = r7;
        r7 = r5;
        goto L_0x0074;
    L_0x0073:
        r0 = move-exception;
    L_0x0074:
        r0.printStackTrace();
        goto L_0x0081;
    L_0x0078:
        r0 = move-exception;
        r0.printStackTrace();
        goto L_0x0081;
    L_0x007d:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x0081:
        r0 = new java.util.HashMap;
        r0.<init>();
        r7 = java.lang.Boolean.valueOf(r7);
        r1 = "success";
        r0.put(r1, r7);
        r8.response(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.plugins.ScreenShotPlugin.process(java.lang.String, com.gen.mh.webapps.Plugin$PluginCallback):void");
    }
}
