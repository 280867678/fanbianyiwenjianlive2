package com.wasai.apk.view;

import android.content.Context;
import android.support.p036v7.widget.AppCompatSeekBar;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* loaded from: classes2.dex */
public class ThridSwitchSeekBar extends AppCompatSeekBar implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a */
    private AbstractC6106a f23309a;

    /* renamed from: b */
    private int f23310b = 5;

    /* renamed from: com.wasai.apk.view.ThridSwitchSeekBar$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6106a {
        /* renamed from: a */
        void mo3626a(SeekBar seekBar);

        /* renamed from: b */
        void mo3625b(SeekBar seekBar);

        /* renamed from: c */
        void mo3624c(SeekBar seekBar);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    public ThridSwitchSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnSeekBarChangeListener(this);
        setProgress(5);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.f23310b = i;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        int i = this.f23310b;
        if (i < 30) {
            this.f23310b = 5;
            setProgress(5);
            AbstractC6106a aVar = this.f23309a;
            if (aVar != null) {
                aVar.mo3626a(seekBar);
            }
        } else if (i >= 70) {
            this.f23310b = 95;
            setProgress(95);
            AbstractC6106a aVar2 = this.f23309a;
            if (aVar2 != null) {
                aVar2.mo3624c(seekBar);
            }
        } else {
            this.f23310b = 50;
            setProgress(50);
            AbstractC6106a aVar3 = this.f23309a;
            if (aVar3 != null) {
                aVar3.mo3625b(seekBar);
            }
        }
    }

    public void setSeekTouchListenr(AbstractC6106a aVar) {
        this.f23309a = aVar;
    }
}
