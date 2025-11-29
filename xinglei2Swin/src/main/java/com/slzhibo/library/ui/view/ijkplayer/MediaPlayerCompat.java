package com.slzhibo.library.ui.view.ijkplayer;

import com.amazonaws.services.s3.internal.Constants;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import com.tomato.ijk.media.player.MediaPlayerProxy;
import com.tomato.ijk.media.player.TextureMediaPlayer;

public class MediaPlayerCompat {
    public static String getName(IMediaPlayer iMediaPlayer) {
        if (iMediaPlayer == null) {
            return Constants.NULL_VERSION_ID;
        }
        if (!(iMediaPlayer instanceof TextureMediaPlayer)) {
            return iMediaPlayer.getClass().getSimpleName();
        }
        StringBuilder stringBuilder = new StringBuilder("TextureMediaPlayer <");
        iMediaPlayer = ((TextureMediaPlayer) iMediaPlayer).getInternalMediaPlayer();
        if (iMediaPlayer == null) {
            stringBuilder.append("null>");
        } else {
            stringBuilder.append(iMediaPlayer.getClass().getSimpleName());
            stringBuilder.append(">");
        }
        return stringBuilder.toString();
    }

    public static IjkMediaPlayer getIjkMediaPlayer(IMediaPlayer iMediaPlayer) {
        IjkMediaPlayer ijkMediaPlayer = null;
        if (iMediaPlayer == null) {
            return null;
        }
        if (iMediaPlayer instanceof IjkMediaPlayer) {
            ijkMediaPlayer = (IjkMediaPlayer) iMediaPlayer;
        } else if (iMediaPlayer instanceof MediaPlayerProxy) {
            MediaPlayerProxy mediaPlayerProxy = (MediaPlayerProxy) iMediaPlayer;
            if (mediaPlayerProxy.getInternalMediaPlayer() instanceof IjkMediaPlayer) {
                ijkMediaPlayer = (IjkMediaPlayer) mediaPlayerProxy.getInternalMediaPlayer();
            }
        }
        return ijkMediaPlayer;
    }

    public static void selectTrack(IMediaPlayer iMediaPlayer, int i) {
        iMediaPlayer = getIjkMediaPlayer(iMediaPlayer);
        if (iMediaPlayer != null) {
            iMediaPlayer.selectTrack(i);
        }
    }

    public static void deselectTrack(IMediaPlayer iMediaPlayer, int i) {
        iMediaPlayer = getIjkMediaPlayer(iMediaPlayer);
        if (iMediaPlayer != null) {
            iMediaPlayer.deselectTrack(i);
        }
    }

    public static int getSelectedTrack(IMediaPlayer iMediaPlayer, int i) {
        iMediaPlayer = getIjkMediaPlayer(iMediaPlayer);
        if (iMediaPlayer == null) {
            return -1;
        }
        return iMediaPlayer.getSelectedTrack(i);
    }
}
