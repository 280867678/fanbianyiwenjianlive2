package com.slzhibo.library.p095ui.view.widget.svga;

import android.media.SoundPool;
import com.slzhibo.library.p095ui.view.widget.svga.proto.AudioEntity;
import com.slzhibo.library.p095ui.view.widget.svga.proto.MovieEntity;
import java.util.List;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity$setupSoundPool$1 */
/* compiled from: SVGAVideoEntity.kt */
public final class SVGAVideoEntity$setupSoundPool$1 implements SoundPool.OnLoadCompleteListener {
    final /* synthetic */ Functions $completionBlock;
    final /* synthetic */ MovieEntity $entity;
    final /* synthetic */ Ref$IntRef $soundLoaded;

    SVGAVideoEntity$setupSoundPool$1(Ref$IntRef ref$IntRef, MovieEntity movieEntity, Functions function0) {
        this.$soundLoaded = ref$IntRef;
        this.$entity = movieEntity;
        this.$completionBlock = function0;
    }

    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        Ref$IntRef ref$IntRef = this.$soundLoaded;
        ref$IntRef.element++;
        int i3 = ref$IntRef.element;
        List<AudioEntity> list = this.$entity.audios;
        Intrinsics.checkExpressionValueIsNotNull(list, "entity.audios");
        if (i3 >= list.size()) {
            this.$completionBlock.invoke();
        }
    }
}
