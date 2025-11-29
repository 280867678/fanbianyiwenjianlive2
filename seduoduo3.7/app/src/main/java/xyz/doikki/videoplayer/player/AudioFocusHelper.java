package xyz.doikki.videoplayer.player;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class AudioFocusHelper implements AudioManager.OnAudioFocusChangeListener {
    public AudioManager mAudioManager;
    public WeakReference<VideoView> mWeakVideoView;
    public Handler mHandler = new Handler(Looper.getMainLooper());
    public boolean mStartRequested = false;
    public boolean mPausedForLoss = false;
    public int mCurrentFocus = 0;

    public AudioFocusHelper(@NonNull VideoView videoView) {
        this.mWeakVideoView = new WeakReference<>(videoView);
        this.mAudioManager = (AudioManager) videoView.getContext().getApplicationContext().getSystemService("audio");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAudioFocusChange(int i) {
        VideoView videoView = this.mWeakVideoView.get();
        if (videoView != null) {
            if (i != -3) {
                if (i == -2 || i == -1) {
                    if (videoView.isPlaying()) {
                        this.mPausedForLoss = true;
                        videoView.pause();
                    }
                } else if (i == 1 || i == 2) {
                    if (this.mStartRequested || this.mPausedForLoss) {
                        videoView.start();
                        this.mStartRequested = false;
                        this.mPausedForLoss = false;
                    }
                    if (!videoView.isMute()) {
                        videoView.setVolume(1.0f, 1.0f);
                    }
                }
            } else if (videoView.isPlaying() && !videoView.isMute()) {
                videoView.setVolume(0.1f, 0.1f);
            }
        }
    }

    public void abandonFocus() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            this.mStartRequested = false;
            audioManager.abandonAudioFocus(this);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(final int i) {
        if (this.mCurrentFocus != i) {
            this.mHandler.post(new Runnable() { // from class: xyz.doikki.videoplayer.player.AudioFocusHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    AudioFocusHelper.this.handleAudioFocusChange(i);
                }
            });
            this.mCurrentFocus = i;
        }
    }

    public void requestFocus() {
        AudioManager audioManager;
        if (this.mCurrentFocus != 1 && (audioManager = this.mAudioManager) != null) {
            if (1 == audioManager.requestAudioFocus(this, 3, 1)) {
                this.mCurrentFocus = 1;
            } else {
                this.mStartRequested = true;
            }
        }
    }
}
