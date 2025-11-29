package com.xsl.exvideolib.view;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class SwitchVideo extends XVideoPlayer2 {
    public SwitchVideo(Context context, Boolean bool) {
        super(context, bool);
    }

    public SwitchVideo(Context context) {
        super(context);
    }

    public SwitchVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setSwitchUrl(String str) {
        this.f34215bA = str;
        this.f34247bz = str;
    }

    public void setSwitchCache(boolean z) {
        this.f34233bl = z;
    }

    public void setSwitchTitle(String str) {
        this.f34216bB = str;
    }

    /* renamed from: b */
    public void m4370b() {
        m5065ae();
        getGSYVideoManager().mo4983a(this);
        m5092R();
    }

    /* renamed from: i */
    public SwitchVideo m4369i() {
        SwitchVideo switchVideo = new SwitchVideo(getContext());
        mo4346a(this, switchVideo);
        return switchVideo;
    }

    /* renamed from: a */
    public void m4371a(SwitchVideo switchVideo) {
        mo4346a(switchVideo, this);
    }
}
