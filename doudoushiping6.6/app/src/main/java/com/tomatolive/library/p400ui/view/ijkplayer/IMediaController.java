package com.tomatolive.library.p400ui.view.ijkplayer;

import android.view.View;
import android.widget.MediaController;

/* renamed from: com.tomatolive.library.ui.view.ijkplayer.IMediaController */
/* loaded from: classes5.dex */
public interface IMediaController {
    void hide();

    boolean isShowing();

    void setAnchorView(View view);

    void setEnabled(boolean z);

    void setMediaPlayer(MediaController.MediaPlayerControl mediaPlayerControl);

    void show();

    void show(int i);

    void showOnce(View view);
}
