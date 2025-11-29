package com.hex.wanshiwu.v2.nidongde.avfan.util;

import android.text.TextUtils;
import android.util.Pair;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJUtil;
import java.util.HashMap;

/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.util.AVFRequestHandler */
/* loaded from: classes2.dex */
public class AVFRequestHandler {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static HashMap<String, String> m14097a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("Content-Type", "application/json");
        hashMap.put("Accept", "application/json");
        hashMap.put("accept-language", "zh-CN,zh;q=0.8");
        hashMap.put("deviceId", AppConst.AVFConfig.f28754b);
        Pair<String, String> b = LSJUtil.m12449b();
        hashMap.put("t", b.first);
        hashMap.put("s", b.second);
        if (!TextUtils.isEmpty(AppConst.AVFConfig.f28756d)) {
            hashMap.put("Authorization", AppConst.AVFConfig.f28756d);
        }
        hashMap.put("User-Agent", AppConst.AVFConfig.m14676a());
        return hashMap;
    }
}
