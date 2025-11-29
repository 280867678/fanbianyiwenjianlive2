package com.hex.wanshiwu.v2.nidongde.videolist.page;

import com.hex.wanshiwu.v2.repository.SPRepo;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.page.PageManager */
/* loaded from: classes2.dex */
public class PageManager {
    /* renamed from: a */
    public static int m10722a(ChannelPageKey channelPageKey) {
        return 1;
    }

    /* renamed from: a */
    public static void m10721a(ChannelPageKey channelPageKey, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        SPRepo.m9034S().m9022a(channelPageKey.m10724a(), i + "@" + currentTimeMillis);
    }
}
