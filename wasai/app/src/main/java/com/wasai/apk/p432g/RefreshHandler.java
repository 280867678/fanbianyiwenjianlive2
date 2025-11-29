package com.wasai.apk.p432g;

import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;

/* renamed from: com.wasai.apk.g.g */
/* loaded from: classes2.dex */
public class RefreshHandler implements OnLoadMoreListener, OnRefreshListener {

    /* renamed from: a */
    private PageRequester f22961a;

    public RefreshHandler(PageRequester fVar) {
        this.f22961a = fVar;
    }

    @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4011a(RefreshLayout iVar) {
        this.f22961a.m4019b();
    }

    /* renamed from: b */
    public void mo4010b(RefreshLayout iVar) {
        this.f22961a.m4030a();
    }
}
