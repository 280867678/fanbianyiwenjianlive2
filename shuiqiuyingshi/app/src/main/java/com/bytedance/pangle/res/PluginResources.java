package com.bytedance.pangle.res;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.util.f;
import com.bytedance.pangle.util.i;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class PluginResources extends Resources {
    public String pluginPkg;

    public PluginResources(Resources resources, String str) {
        super(appendHostRes(resources), resources.getDisplayMetrics(), Zeus.getAppApplication().getResources().getConfiguration());
        this.pluginPkg = str;
    }

    public static AssetManager appendHostRes(Resources resources) {
        String a2 = f.a(Zeus.getAppApplication());
        String b2 = f.b(Zeus.getAppApplication());
        List<String> b3 = i.b();
        a aVar = new a();
        AssetManager assets = resources.getAssets();
        AssetManager assets2 = Zeus.getAppApplication().getAssets();
        HashSet hashSet = new HashSet(i.a(assets));
        List<String> a3 = i.a(assets2);
        for (String str : b3) {
            if (!hashSet.contains(str)) {
                assets = aVar.a(assets, str, true);
            }
        }
        for (String str2 : a3) {
            if (!isOtherPlugin(str2, a2, b2) && !hashSet.contains(str2) && !b3.contains(str2)) {
                assets = aVar.a(assets, str2, false);
            }
        }
        return assets;
    }

    private static boolean isOtherPlugin(String str, String str2, String str3) {
        if (str.contains("/tinker/patch-")) {
            return false;
        }
        if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
            return true;
        }
        return !TextUtils.isEmpty(str3) && str.contains(str3);
    }
}
