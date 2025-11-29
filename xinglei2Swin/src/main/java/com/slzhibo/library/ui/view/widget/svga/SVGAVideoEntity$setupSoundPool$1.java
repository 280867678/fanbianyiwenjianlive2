package com.slzhibo.library.ui.view.widget.svga;

import android.media.SoundPool;
import android.media.SoundPool.OnLoadCompleteListener;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/media/SoundPool;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "<anonymous parameter 2>", "onLoadComplete"}, k = 3, mv = {1, 4, 0})
final class SVGAVideoEntity$setupSoundPool$1 implements OnLoadCompleteListener {
    final /* synthetic */ Function0 $completionBlock;
    final /* synthetic */ MovieEntity $entity;
    final /* synthetic */ IntRef $soundLoaded;

    SVGAVideoEntity$setupSoundPool$1(IntRef intRef, MovieEntity movieEntity, Function0 function0) {
        this.$soundLoaded = intRef;
        this.$entity = movieEntity;
        this.$completionBlock = function0;
    }

    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        soundPool = this.$soundLoaded;
        soundPool.element++;
        soundPool = soundPool.element;
        i = this.$entity.audios;
        Intrinsics.checkNotNullExpressionValue(i, "entity.audios");
        if (soundPool >= i.size()) {
            this.$completionBlock.invoke();
        }
    }
}
