package com.hex.wanshiwu.v2.nidongde.lsj.util;

import android.text.TextUtils;
import android.util.Pair;
import com.hex.wanshiwu.v2.config.AppConst;
import java.util.HashMap;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.util.LSJRequestHandler */
/* loaded from: classes2.dex */
public class LSJRequestHandler {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static HashMap<String, String> m12454a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("Content-Type", "application/json");
        hashMap.put("Accept", "application/json");
        hashMap.put("accept-language", "zh-CN,zh;q=0.8");
        hashMap.put("deviceId", AppConst.LSJConfig.f28816a);
        Pair<String, String> b = LSJUtil.m12449b();
        hashMap.put("t", b.first);
        hashMap.put("s", b.second);
        if (!TextUtils.isEmpty(AppConst.LSJConfig.f28817b)) {
            hashMap.put("Authorization", AppConst.LSJConfig.f28817b);
        }
        hashMap.put("User-Agent", AppConst.LSJConfig.m14668b());
        return hashMap;
    }
}
