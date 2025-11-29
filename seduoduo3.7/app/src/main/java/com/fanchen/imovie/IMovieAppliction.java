package com.fanchen.imovie;

import com.hex.wanshiwu.util.RouterUtil;
import com.leon.channel.helper.ChannelReaderUtil;
import com.tencent.smtt.sdk.QbSdk;

/* loaded from: classes.dex */
public class IMovieAppliction extends AbstractMovieApplication implements QbSdk.PreInitCallback {
    static {
        System.loadLibrary("baidutool");
    }

    @Override // com.fanchen.imovie.AbstractMovieApplication
    /* renamed from: s */
    public String mo31614s() {
        try {
            String b = ChannelReaderUtil.m8632b(getApplicationContext());
            if (b != null && !b.equals("")) {
                if (b.contains(";")) {
                    RouterUtil.f28737a = b.substring(b.indexOf(";") + 1, b.length());
                    RouterUtil.f28738b = b.substring(0, b.indexOf(";"));
                } else {
                    RouterUtil.f28737a = b;
                }
                return b;
            }
            RouterUtil.f28737a = "aaa";
            return "aaa";
        } catch (Exception unused) {
            RouterUtil.f28737a = "aaa";
            return "aaa";
        }
    }
}
