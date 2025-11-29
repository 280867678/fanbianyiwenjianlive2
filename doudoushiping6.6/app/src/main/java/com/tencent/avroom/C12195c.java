package com.tencent.avroom;

import android.content.Context;
import android.view.TextureView;
import com.tencent.liteav.C12785k;
import com.tencent.rtmp.p392ui.TXCloudVideoView;

/* renamed from: com.tencent.avroom.c */
/* loaded from: classes5.dex */
public class C12195c extends C12785k {

    /* renamed from: a */
    TXCloudVideoView f41293a;

    /* renamed from: b */
    private C12189a f41294b = null;

    public C12195c(Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public void m31073a(TXCloudVideoView tXCloudVideoView) {
        if (tXCloudVideoView != null) {
            this.f41293a = tXCloudVideoView;
        }
        TXCloudVideoView tXCloudVideoView2 = this.f41293a;
        if (tXCloudVideoView2 != null) {
            tXCloudVideoView2.setVisibility(0);
            TextureView textureView = new TextureView(this.f41293a.getContext());
            this.f41293a.addVideoView(textureView);
            m28384q().m27890a(textureView);
        }
    }

    /* renamed from: a */
    public C12189a m31075a() {
        return this.f41294b;
    }

    /* renamed from: a */
    public void m31074a(C12189a aVar) {
        this.f41294b = aVar;
    }
}
