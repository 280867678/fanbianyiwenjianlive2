package com.gen.p172mh.webapps.pugins;

import com.amazonaws.services.p092s3.internal.Constants;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.googlecode.mp4parser.p235b.p237b.C7343ax;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.b */
/* loaded from: classes4.dex */
public class C5762b extends Plugin {

    /* renamed from: a */
    final String[] f16779a = {".json", ".js", ".wxml"};

    /* renamed from: b */
    final String[] f16780b = {".css", ".wxss"};

    public C5762b() {
        super("commonJS");
    }

    /* renamed from: a */
    void m51487a(File file, HashMap<String, HashMap> hashMap, String str) {
        File[] listFiles;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                m51487a(file2, hashMap, str + "/" + file2.getName());
            } else {
                String str2 = str + "/" + file2.getName();
                HashMap hashMap2 = new HashMap();
                hashMap2.put("path", str);
                hashMap2.put("target", str2);
                hashMap2.put(C16398a.f51310e, str2);
                hashMap.put(str2, hashMap2);
            }
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        String str2;
        Logger.m51441i(str);
        if (str == null || str.equals("") || str.equals(Constants.f8361n)) {
            HashMap<String, HashMap> hashMap = new HashMap<>();
            m51487a(new File(getWebViewFragment().getWorkPath()), hashMap, "");
            bVar.response(hashMap);
            return;
        }
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String valueOf = String.valueOf(map.get("action"));
        char c = 65535;
        if (valueOf.hashCode() == 3327206 && valueOf.equals(C7343ax.f24458a)) {
            c = 0;
        }
        if (c == 0 && (str2 = (String) map.get("path")) != null) {
            try {
                byte[] loadData = Utils.loadData(getWebViewFragment().getWorkPath() + str2, Utils.ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto());
                HashMap hashMap2 = new HashMap();
                hashMap2.put(C16398a.f51290X, true);
                hashMap2.put("result", new String(loadData));
                bVar.response(hashMap2);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put(C16398a.f51290X, false);
        bVar.response(hashMap3);
    }
}
