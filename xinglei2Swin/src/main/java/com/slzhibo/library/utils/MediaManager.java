package com.slzhibo.library.utils;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.os.Build.VERSION;
import android.text.TextUtils;

public class MediaManager {

    private static class SingletonHolder {
        private static final MediaManager INSTANCE = new MediaManager();

        private SingletonHolder() {
        }
    }

    private MediaManager() {
    }

    public static MediaManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public android.media.MediaPlayer createMediaByAsset(android.content.Context r7, java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0049 }
        r0.<init>();	 Catch:{ Exception -> 0x0049 }
        r1 = "media";	 Catch:{ Exception -> 0x0049 }
        r0.append(r1);	 Catch:{ Exception -> 0x0049 }
        r1 = "/";	 Catch:{ Exception -> 0x0049 }
        r0.append(r1);	 Catch:{ Exception -> 0x0049 }
        r0.append(r8);	 Catch:{ Exception -> 0x0049 }
        r8 = r0.toString();	 Catch:{ Exception -> 0x0049 }
        r7 = r7.getAssets();	 Catch:{ Exception -> 0x0049 }
        r7 = r7.openFd(r8);	 Catch:{ Exception -> 0x0049 }
        r8 = new android.media.MediaPlayer;	 Catch:{ Exception -> 0x0049 }
        r8.<init>();	 Catch:{ Exception -> 0x0049 }
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0049 }
        r1 = 24;	 Catch:{ Exception -> 0x0049 }
        if (r0 < r1) goto L_0x002d;	 Catch:{ Exception -> 0x0049 }
    L_0x0029:
        r8.setDataSource(r7);	 Catch:{ Exception -> 0x0049 }
        goto L_0x003d;	 Catch:{ Exception -> 0x0049 }
    L_0x002d:
        r1 = r7.getFileDescriptor();	 Catch:{ Exception -> 0x0049 }
        r2 = r7.getStartOffset();	 Catch:{ Exception -> 0x0049 }
        r4 = r7.getStartOffset();	 Catch:{ Exception -> 0x0049 }
        r0 = r8;	 Catch:{ Exception -> 0x0049 }
        r0.setDataSource(r1, r2, r4);	 Catch:{ Exception -> 0x0049 }
    L_0x003d:
        r7 = 3;	 Catch:{ Exception -> 0x0049 }
        r8.setAudioStreamType(r7);	 Catch:{ Exception -> 0x0049 }
        r7 = 1;	 Catch:{ Exception -> 0x0049 }
        r8.setLooping(r7);	 Catch:{ Exception -> 0x0049 }
        r8.prepare();	 Catch:{ Exception -> 0x0049 }
        return r8;
    L_0x0049:
        r7 = 0;
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.MediaManager.createMediaByAsset(android.content.Context, java.lang.String):android.media.MediaPlayer");
    }

    public void prepareMedia(MediaPlayer mediaPlayer, OnPreparedListener onPreparedListener, OnErrorListener onErrorListener, OnCompletionListener onCompletionListener) {
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(onPreparedListener);
            mediaPlayer.setOnErrorListener(onErrorListener);
            mediaPlayer.setOnCompletionListener(onCompletionListener);
        }
    }

    public void play(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public void pause(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void closeMedia(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                mediaPlayer.reset();
                mediaPlayer.release();
            } catch (MediaPlayer mediaPlayer2) {
                mediaPlayer2.printStackTrace();
            }
        }
    }

    public void switchAudioByAsset(Context context, MediaPlayer mediaPlayer, String str) {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("media");
                stringBuilder.append("/");
                stringBuilder.append(str);
                context = context.getAssets().openFd(stringBuilder.toString());
                mediaPlayer.stop();
                mediaPlayer.reset();
                if (VERSION.SDK_INT >= 24) {
                    mediaPlayer.setDataSource(context);
                } else {
                    mediaPlayer.setDataSource(context.getFileDescriptor(), context.getStartOffset(), context.getLength());
                }
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Context context2) {
                context2.printStackTrace();
            }
        }
    }

    private void switchAudioForUrl(MediaPlayer mediaPlayer, String str) {
        if (mediaPlayer != null && mediaPlayer.isPlaying() && !TextUtils.isEmpty(str)) {
            try {
                mediaPlayer.stop();
                mediaPlayer.reset();
                mediaPlayer.setDataSource(str);
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (MediaPlayer mediaPlayer2) {
                mediaPlayer2.printStackTrace();
            }
        }
    }

    private void switchAudioForFile(MediaPlayer mediaPlayer, String str) {
        if (mediaPlayer != null && mediaPlayer.isPlaying() && !TextUtils.isEmpty(str)) {
            try {
                mediaPlayer.stop();
                mediaPlayer.reset();
                mediaPlayer.setDataSource(str);
                mediaPlayer.prepareAsync();
                mediaPlayer.start();
            } catch (MediaPlayer mediaPlayer2) {
                mediaPlayer2.printStackTrace();
            }
        }
    }
}
