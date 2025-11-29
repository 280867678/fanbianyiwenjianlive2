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
        this.f30582bA = str;
        this.f30614bz = str;
    }

    public void setSwitchCache(boolean z) {
        this.f30600bl = z;
    }

    public void setSwitchTitle(String str) {
        this.f30583bB = str;
    }

    /* renamed from: b */
    public void m4454b() {
        m5146ad();
        getGSYVideoManager().mo5067a(this);
        m5172Q();
    }

    /* renamed from: l */
    public SwitchVideo m4453l() {
        SwitchVideo switchVideo = new SwitchVideo(getContext());
        mo4419a(this, switchVideo);
        return switchVideo;
    }

    /* renamed from: a */
    public void m4455a(SwitchVideo switchVideo) {
        mo4419a(switchVideo, this);
    }
}
