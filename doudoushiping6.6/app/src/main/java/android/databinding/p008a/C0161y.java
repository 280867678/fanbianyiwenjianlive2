package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.SeekBar;

@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = SeekBar.class, m72275b = "android:progress")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.y */
/* loaded from: classes3.dex */
public class C0161y {

    /* renamed from: android.databinding.a.y$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0163a {
        /* renamed from: a */
        void m72318a(SeekBar seekBar, int i, boolean z);
    }

    /* renamed from: android.databinding.a.y$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0164b {
        /* renamed from: a */
        void m72317a(SeekBar seekBar);
    }

    /* renamed from: android.databinding.a.y$c */
    /* loaded from: classes3.dex */
    public interface AbstractC0165c {
        /* renamed from: a */
        void m72316a(SeekBar seekBar);
    }

    @AbstractC0170d(m72314a = {"android:progress"})
    /* renamed from: a */
    public static void m72320a(SeekBar seekBar, int i) {
        if (i != seekBar.getProgress()) {
            seekBar.setProgress(i);
        }
    }

    @AbstractC0170d(m72314a = {"android:onStartTrackingTouch", "android:onStopTrackingTouch", "android:onProgressChanged", "android:progressAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72319a(SeekBar seekBar, final AbstractC0164b bVar, final AbstractC0165c cVar, final AbstractC0163a aVar, final AbstractC0180m mVar) {
        if (bVar == null && cVar == null && aVar == null && mVar == null) {
            seekBar.setOnSeekBarChangeListener(null);
        } else {
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: android.databinding.a.y.1
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                    AbstractC0163a aVar2 = AbstractC0163a.this;
                    if (aVar2 != null) {
                        aVar2.m72318a(seekBar2, i, z);
                    }
                    AbstractC0180m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.m72277a();
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar2) {
                    AbstractC0164b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.m72317a(seekBar2);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar2) {
                    AbstractC0165c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.m72316a(seekBar2);
                    }
                }
            });
        }
    }
}
