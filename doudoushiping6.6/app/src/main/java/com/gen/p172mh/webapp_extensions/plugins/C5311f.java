package com.gen.p172mh.webapp_extensions.plugins;

import android.content.Intent;
import android.net.Uri;
import com.gen.p172mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.p172mh.webapps.Plugin;
import com.google.gson.Gson;

/* renamed from: com.gen.mh.webapp_extensions.plugins.f */
/* loaded from: classes4.dex */
public class C5311f extends Plugin {
    public C5311f() {
        super("open");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        String str2 = (String) new Gson().fromJson(str, (Class<Object>) String.class);
        if (str2.startsWith("http")) {
            Intent intent = new Intent(getWebViewFragment().getContext(), OpenWebActivity.class);
            intent.putExtra("open_url", str2);
            getWebViewFragment().getFragment().startActivity(intent);
        } else if (str2.startsWith("wapp:")) {
            Uri parse = Uri.parse(str2);
            if (parse != null) {
                getWebViewFragment().gotoNewWebApp(parse, -1);
            }
        } else if (str2 != null) {
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.VIEW");
            intent2.setData(Uri.parse(str2));
            getWebViewFragment().getFragment().startActivity(intent2);
        }
        bVar.response(null);
    }
}
