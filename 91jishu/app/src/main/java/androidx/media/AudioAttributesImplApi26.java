package androidx.media;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImplApi21;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.media.AudioAttributesImplApi26$a */
    /* loaded from: classes.dex */
    public static class C0653a extends AudioAttributesImplApi21.C0651a {
        @Override // androidx.media.AudioAttributesImplApi21.C0651a, androidx.media.AudioAttributesImpl.AbstractC0650a
        /* renamed from: a */
        public AudioAttributesImpl mo23899a() {
            return new AudioAttributesImplApi26(this.f3368a.build());
        }
    }

    public AudioAttributesImplApi26() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi26(AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }
}
