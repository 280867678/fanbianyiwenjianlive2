package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.google.android.exoplayer2.util.AbstractC1264bw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class ImageDecoderKt {
    @RequiresApi(28)
    public static final Bitmap decodeBitmap(ImageDecoder.Source source, final AbstractC1264bw<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, C2122zs> bwVar) {
        C1907tw.OooO0o0(source, "<this>");
        C1907tw.OooO0o0(bwVar, "action");
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: androidx.core.graphics.ImageDecoderKt$decodeBitmap$1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                C1907tw.OooO0o0(imageDecoder, "decoder");
                C1907tw.OooO0o0(imageInfo, "info");
                C1907tw.OooO0o0(source2, GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME);
                bwVar.OooO00o(imageDecoder, imageInfo, source2);
            }
        });
        C1907tw.OooO0Oo(decodeBitmap, "crossinline action: ImageDecoder.(info: ImageInfo, source: Source) -> Unit\n): Bitmap {\n    return ImageDecoder.decodeBitmap(this) { decoder, info, source ->\n        decoder.action(info, source)\n    }");
        return decodeBitmap;
    }

    @RequiresApi(28)
    public static final Drawable decodeDrawable(ImageDecoder.Source source, final AbstractC1264bw<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, C2122zs> bwVar) {
        C1907tw.OooO0o0(source, "<this>");
        C1907tw.OooO0o0(bwVar, "action");
        Drawable decodeDrawable = ImageDecoder.decodeDrawable(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: androidx.core.graphics.ImageDecoderKt$decodeDrawable$1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                C1907tw.OooO0o0(imageDecoder, "decoder");
                C1907tw.OooO0o0(imageInfo, "info");
                C1907tw.OooO0o0(source2, GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME);
                bwVar.OooO00o(imageDecoder, imageInfo, source2);
            }
        });
        C1907tw.OooO0Oo(decodeDrawable, "crossinline action: ImageDecoder.(info: ImageInfo, source: Source) -> Unit\n): Drawable {\n    return ImageDecoder.decodeDrawable(this) { decoder, info, source ->\n        decoder.action(info, source)\n    }");
        return decodeDrawable;
    }
}
