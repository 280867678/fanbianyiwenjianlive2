package com.gen.p172mh.webapp_extensions.plugins;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import com.gen.p172mh.webapps.Plugin;
import com.one.cucumber.utils.C10723w;
import com.p262mh.webappStart.util.C8229c;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapp_extensions.plugins.j */
/* loaded from: classes4.dex */
public class C5326j extends Plugin {
    public C5326j() {
        super("screenshot");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Exception e;
        boolean z = false;
        try {
            try {
                View decorView = getWebViewFragment().getActivity().getWindow().getDecorView();
                decorView.setDrawingCacheEnabled(true);
                decorView.buildDrawingCache();
                Bitmap drawingCache = decorView.getDrawingCache();
                File file = new File(C8229c.f26458a + File.separator + System.currentTimeMillis() + C10723w.f36402a);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                boolean compress = drawingCache.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent.setData(Uri.fromFile(file));
                    getWebViewFragment().getContext().sendBroadcast(intent);
                    z = compress;
                } catch (Exception e2) {
                    e = e2;
                    z = compress;
                    e.printStackTrace();
                    HashMap hashMap = new HashMap();
                    hashMap.put(C16398a.f51290X, Boolean.valueOf(z));
                    bVar.response(hashMap);
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (FileNotFoundException e4) {
            e4.printStackTrace();
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, Boolean.valueOf(z));
        bVar.response(hashMap2);
    }
}
