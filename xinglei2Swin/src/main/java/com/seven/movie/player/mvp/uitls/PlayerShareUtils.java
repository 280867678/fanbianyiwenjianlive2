package com.seven.movie.player.mvp.uitls;

import android.graphics.Bitmap;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0014\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000fR\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/seven/movie/player/mvp/uitls/PlayerShareUtils;", "", "()V", "isPlaying", "", "()Z", "setPlaying", "(Z)V", "mPlayer", "Lcom/seven/movie/player/mvp/ui/widget/player/HVideoViewNew;", "getMPlayer", "()Lcom/seven/movie/player/mvp/ui/widget/player/HVideoViewNew;", "setMPlayer", "(Lcom/seven/movie/player/mvp/ui/widget/player/HVideoViewNew;)V", "pauseBitmap", "Landroid/graphics/Bitmap;", "getPauseBitmap", "()Landroid/graphics/Bitmap;", "setPauseBitmap", "(Landroid/graphics/Bitmap;)V", "hasSharePlayer", "remove", "", "removeAndRelease", "savePauseBitmap", "bitmap", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PlayerShareUtils {
    public static final PlayerShareUtils INSTANCE = new PlayerShareUtils();
    private static boolean isPlaying = true;
    @Nullable
    private static HVideoViewNew mPlayer;
    @Nullable
    private static Bitmap pauseBitmap;

    private PlayerShareUtils() {
    }

    @Nullable
    public final HVideoViewNew getMPlayer() {
        return mPlayer;
    }

    public final void setMPlayer(@Nullable HVideoViewNew hVideoViewNew) {
        mPlayer = hVideoViewNew;
    }

    public final boolean isPlaying() {
        return isPlaying;
    }

    public final void setPlaying(boolean z) {
        isPlaying = z;
    }

    @Nullable
    public final Bitmap getPauseBitmap() {
        return pauseBitmap;
    }

    public final void setPauseBitmap(@Nullable Bitmap bitmap) {
        pauseBitmap = bitmap;
    }

    public final boolean hasSharePlayer() {
        return mPlayer != null;
    }

    public final void removeAndRelease() {
        if (hasSharePlayer()) {
            HVideoView hVideoView = mPlayer;
            if (hVideoView != null) {
                hVideoView.release();
            }
        }
        remove();
    }

    public final void remove() {
        isPlaying = true;
        if (hasSharePlayer()) {
            mPlayer = null;
            Bitmap bitmap = pauseBitmap;
            if (bitmap != null) {
                bitmap.recycle();
            }
            pauseBitmap = null;
        }
    }

    public final void savePauseBitmap(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (hasSharePlayer()) {
            pauseBitmap = bitmap;
        }
    }
}
