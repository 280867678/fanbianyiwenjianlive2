package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;

/* renamed from: com.one.cucumber.ui.video.b */
/* loaded from: classes4.dex */
public class C10534b implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a */
    private AudioManager f35796a;

    /* renamed from: b */
    private AudioFocusRequest f35797b;

    /* renamed from: c */
    private AudioAttributes f35798c;

    /* renamed from: d */
    private AbstractC10536b f35799d;

    /* renamed from: e */
    private AbstractC10535a f35800e;

    /* renamed from: com.one.cucumber.ui.video.b$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10535a {
        /* renamed from: a */
        void mo36893a(int i);
    }

    /* renamed from: com.one.cucumber.ui.video.b$b */
    /* loaded from: classes4.dex */
    public interface AbstractC10536b {
        /* renamed from: a */
        void m36892a(int i);
    }

    public C10534b(Context context) {
        this.f35796a = (AudioManager) context.getSystemService("audio");
    }

    /* renamed from: a */
    public void m36896a() {
        int i;
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.f35797b == null) {
                if (this.f35798c == null) {
                    this.f35798c = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
                }
                this.f35797b = new AudioFocusRequest.Builder(1).setAudioAttributes(this.f35798c).setWillPauseWhenDucked(true).setOnAudioFocusChangeListener(this).build();
            }
            i = this.f35796a.requestAudioFocus(this.f35797b);
        } else {
            i = this.f35796a.requestAudioFocus(this, 3, 1);
        }
        AbstractC10536b bVar = this.f35799d;
        if (bVar != null) {
            bVar.m36892a(i);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        AbstractC10535a aVar = this.f35800e;
        if (aVar != null) {
            aVar.mo36893a(i);
        }
    }

    /* renamed from: b */
    public void m36894b() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f35796a.abandonAudioFocusRequest(this.f35797b);
        } else {
            this.f35796a.abandonAudioFocus(this);
        }
    }

    /* renamed from: a */
    public void m36895a(AbstractC10536b bVar) {
        this.f35799d = bVar;
    }

    public void setOnAudioFocusChangeListener(AbstractC10535a aVar) {
        this.f35800e = aVar;
    }
}
