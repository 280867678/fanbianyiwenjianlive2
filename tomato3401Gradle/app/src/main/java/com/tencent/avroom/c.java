package com.tencent.avroom;

import android.content.Context;
import android.view.TextureView;
import com.tencent.liteav.k;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* compiled from: TXCAVRoomPlayer.java */
/* loaded from: classes3.dex */
public class c extends k {

    /* renamed from: a  reason: collision with root package name */
    TXCloudVideoView f692a;

    /* renamed from: b  reason: collision with root package name */
    private a f693b = null;

    public c(Context context, int i) {
        super(context, i);
    }

    public void a(TXCloudVideoView tXCloudVideoView) {
        if (tXCloudVideoView != null) {
            this.f692a = tXCloudVideoView;
        }
        TXCloudVideoView tXCloudVideoView2 = this.f692a;
        if (tXCloudVideoView2 != null) {
            tXCloudVideoView2.setVisibility(0);
            TextureView textureView = new TextureView(this.f692a.getContext());
            this.f692a.addVideoView(textureView);
            q().a(textureView);
        }
    }

    public a a() {
        return this.f693b;
    }

    public void a(a aVar) {
        this.f693b = aVar;
    }
}
