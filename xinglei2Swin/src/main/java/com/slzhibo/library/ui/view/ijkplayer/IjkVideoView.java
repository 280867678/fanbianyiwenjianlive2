package com.slzhibo.library.ui.view.ijkplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import android.widget.MediaController.MediaPlayerControl;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C;
import com.slzhibo.library.ui.view.ijkplayer.IRenderView.IRenderCallback;
import com.slzhibo.library.ui.view.ijkplayer.IRenderView.ISurfaceHolder;
import com.slzhibo.library.utils.LogManager;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnCompletionListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnPreparedListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnSeekCompleteListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnTimedTextListener;
import com.tomato.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import com.tomato.ijk.media.player.IjkTimedText;
import com.tomato.ijk.media.player.misc.ITrackInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class IjkVideoView extends FrameLayout implements MediaPlayerControl {
    public static final int RENDER_NONE = 0;
    public static final int RENDER_SURFACE_VIEW = 1;
    public static final int RENDER_TEXTURE_VIEW = 2;
    private static final int STATE_ERROR = -1;
    private static final int STATE_IDLE = 0;
    private static final int STATE_PAUSED = 4;
    private static final int STATE_PLAYBACK_COMPLETED = 5;
    private static final int STATE_PLAYING = 3;
    private static final int STATE_PREPARED = 2;
    private static final int STATE_PREPARING = 1;
    private static final int[] s_allAspectRatio = new int[]{0, 1, 2, 4, 5};
    private String TAG = "IjkVideoView";
    private List<Integer> mAllRenders = new ArrayList();
    private Context mAppContext;
    private OnBufferingUpdateListener mBufferingUpdateListener = new OnBufferingUpdateListener() {
        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
            IjkVideoView.this.mCurrentBufferPercentage = i;
        }
    };
    private boolean mCanPause = true;
    private boolean mCanSeekBack = true;
    private boolean mCanSeekForward = true;
    private OnCompletionListener mCompletionListener = new OnCompletionListener() {
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            IjkVideoView.this.mCurrentState = 5;
            IjkVideoView.this.mTargetState = 5;
            if (IjkVideoView.this.mMediaController != null) {
                IjkVideoView.this.mMediaController.hide();
            }
            if (IjkVideoView.this.mOnPlayStateListener != null) {
                IjkVideoView.this.mOnPlayStateListener.onCompletion(IjkVideoView.this.mMediaPlayer);
            }
        }
    };
    private int mCurrentAspectRatio = s_allAspectRatio[1];
    private int mCurrentAspectRatioIndex = 1;
    private int mCurrentBufferPercentage;
    private int mCurrentRender = 2;
    private int mCurrentRenderIndex = 0;
    private int mCurrentState = 0;
    private OnErrorListener mErrorListener = new OnErrorListener() {
        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            iMediaPlayer = IjkVideoView.this.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error: ");
            stringBuilder.append(i);
            stringBuilder.append(",");
            stringBuilder.append(i2);
            Log.d(iMediaPlayer, stringBuilder.toString());
            IjkVideoView.this.mCurrentState = -1;
            IjkVideoView.this.mTargetState = -1;
            if (IjkVideoView.this.mMediaController != null) {
                IjkVideoView.this.mMediaController.hide();
            }
            return (IjkVideoView.this.mOnPlayStateListener == null || IjkVideoView.this.mOnPlayStateListener.onError(IjkVideoView.this.mMediaPlayer, i, i2) != null) ? true : true;
        }
    };
    private Map<String, String> mHeaders;
    private OnInfoListener mInfoListener = new OnInfoListener() {
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (IjkVideoView.this.mOnPlayStateListener != null) {
                IjkVideoView.this.mOnPlayStateListener.onInfo(iMediaPlayer, i, i2);
            }
            if (i == 3) {
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_RENDERING_START:");
            } else if (i == 901) {
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
            } else if (i == 902) {
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
            } else if (i == 10001) {
                IjkVideoView.this.mVideoRotationDegree = i2;
                iMediaPlayer = IjkVideoView.this.TAG;
                i = new StringBuilder();
                i.append("MEDIA_INFO_VIDEO_ROTATION_CHANGED: ");
                i.append(i2);
                Log.d(iMediaPlayer, i.toString());
                if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoRotation(i2);
                }
            } else if (i != 10002) {
                switch (i) {
                    case 700:
                        Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                        break;
                    case 701:
                        Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_START:");
                        break;
                    case 702:
                        Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_END:");
                        break;
                    case 703:
                        iMediaPlayer = IjkVideoView.this.TAG;
                        i = new StringBuilder();
                        i.append("MEDIA_INFO_NETWORK_BANDWIDTH: ");
                        i.append(i2);
                        Log.d(iMediaPlayer, i.toString());
                        break;
                    default:
                        switch (i) {
                            case 800:
                                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BAD_INTERLEAVING:");
                                break;
                            case 801:
                                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NOT_SEEKABLE:");
                                break;
                            case 802:
                                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_METADATA_UPDATE:");
                                break;
                            default:
                                break;
                        }
                }
            } else {
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_AUDIO_RENDERING_START:");
            }
            return true;
        }
    };
    private IMediaController mMediaController;
    private IMediaPlayer mMediaPlayer = null;
    private boolean mMuted = false;
    private OnPlayStateListener mOnPlayStateListener;
    private OnTimedTextListener mOnTimedTextListener = new OnTimedTextListener() {
        public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
            if (ijkTimedText != null) {
                IjkVideoView.this.subtitleDisplay.setText(ijkTimedText.getText());
            }
        }
    };
    private long mPrepareEndTime = 0;
    private long mPrepareStartTime = 0;
    OnPreparedListener mPreparedListener = new OnPreparedListener() {
        public void onPrepared(IMediaPlayer iMediaPlayer) {
            IjkVideoView.this.mPrepareEndTime = System.currentTimeMillis();
            IjkVideoView.this.mCurrentState = 2;
            if (IjkVideoView.this.mOnPlayStateListener != null) {
                IjkVideoView.this.mOnPlayStateListener.onPrepared(IjkVideoView.this.mMediaPlayer);
            }
            if (IjkVideoView.this.mMediaController != null) {
                IjkVideoView.this.mMediaController.setEnabled(true);
            }
            IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
            IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
            iMediaPlayer = IjkVideoView.this.mSeekWhenPrepared;
            if (iMediaPlayer != null) {
                IjkVideoView.this.seekTo(iMediaPlayer);
            }
            if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                if (IjkVideoView.this.mTargetState == 3) {
                    IjkVideoView.this.start();
                }
            } else if (IjkVideoView.this.mRenderView != null) {
                IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                if (IjkVideoView.this.mRenderView.shouldWaitForResize() && (IjkVideoView.this.mSurfaceWidth != IjkVideoView.this.mVideoWidth || IjkVideoView.this.mSurfaceHeight != IjkVideoView.this.mVideoHeight)) {
                    return;
                }
                if (IjkVideoView.this.mTargetState == 3) {
                    IjkVideoView.this.start();
                    if (IjkVideoView.this.mMediaController != null) {
                        IjkVideoView.this.mMediaController.show();
                    }
                } else if (!IjkVideoView.this.isPlaying()) {
                    if ((iMediaPlayer != null || IjkVideoView.this.getCurrentPosition() > null) && IjkVideoView.this.mMediaController != null) {
                        IjkVideoView.this.mMediaController.show(0);
                    }
                }
            }
        }
    };
    private IRenderView mRenderView;
    IRenderCallback mSHCallback = new IRenderCallback() {
        public void onSurfaceChanged(@NonNull ISurfaceHolder iSurfaceHolder, int i, int i2, int i3) {
            if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                Log.e(IjkVideoView.this.TAG, "onSurfaceChanged: unmatched render callback\n");
                return;
            }
            IjkVideoView.this.mSurfaceWidth = i2;
            IjkVideoView.this.mSurfaceHeight = i3;
            Object obj = 1;
            iSurfaceHolder = IjkVideoView.this.mTargetState == 3 ? true : null;
            if (IjkVideoView.this.mRenderView.shouldWaitForResize() != 0) {
                if (IjkVideoView.this.mVideoWidth != i2 || IjkVideoView.this.mVideoHeight != i3) {
                    obj = null;
                }
            }
            if (!(IjkVideoView.this.mMediaPlayer == 0 || iSurfaceHolder == null || r0 == null)) {
                if (IjkVideoView.this.mSeekWhenPrepared != null) {
                    iSurfaceHolder = IjkVideoView.this;
                    iSurfaceHolder.seekTo(iSurfaceHolder.mSeekWhenPrepared);
                }
                IjkVideoView.this.start();
            }
        }

        public void onSurfaceCreated(@NonNull ISurfaceHolder iSurfaceHolder, int i, int i2) {
            if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                Log.e(IjkVideoView.this.TAG, "onSurfaceCreated: unmatched render callback\n");
                return;
            }
            IjkVideoView.this.mSurfaceHolder = iSurfaceHolder;
            if (IjkVideoView.this.mMediaPlayer != 0) {
                i = IjkVideoView.this;
                i.bindSurfaceHolder(i.mMediaPlayer, iSurfaceHolder);
            } else {
                IjkVideoView.this.openVideo();
            }
        }

        public void onSurfaceDestroyed(@NonNull ISurfaceHolder iSurfaceHolder) {
            if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                Log.e(IjkVideoView.this.TAG, "onSurfaceDestroyed: unmatched render callback\n");
                return;
            }
            IjkVideoView.this.mSurfaceHolder = null;
            IjkVideoView.this.releaseWithoutStop();
        }
    };
    private OnSeekCompleteListener mSeekCompleteListener = new OnSeekCompleteListener() {
        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            IjkVideoView.this.mSeekEndTime = System.currentTimeMillis();
        }
    };
    private long mSeekEndTime = 0;
    private long mSeekStartTime = 0;
    private int mSeekWhenPrepared;
    OnVideoSizeChangedListener mSizeChangedListener = new OnVideoSizeChangedListener() {
        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
            IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
            IjkVideoView.this.mVideoSarNum = iMediaPlayer.getVideoSarNum();
            IjkVideoView.this.mVideoSarDen = iMediaPlayer.getVideoSarDen();
            if (IjkVideoView.this.mVideoWidth != null && IjkVideoView.this.mVideoHeight != null) {
                if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                }
                IjkVideoView.this.requestLayout();
            }
        }
    };
    private int mSurfaceHeight;
    private ISurfaceHolder mSurfaceHolder = null;
    private int mSurfaceWidth;
    private int mTargetState = 0;
    private Uri mUri;
    private int mVideoHeight;
    private int mVideoRotationDegree;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private TextView subtitleDisplay;
    private boolean usingMediaCodec = false;
    private boolean usingMediaCodecAutoRotate = false;
    private boolean usingOpenSLES = false;

    public static class OnPlayStateListener implements OnPreparedListener, OnCompletionListener, OnErrorListener, OnInfoListener {
        public void onCompletion(IMediaPlayer iMediaPlayer) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            return true;
        }

        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            return true;
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
        }
    }

    public int getAudioSessionId() {
        return 0;
    }

    public IjkVideoView(Context context) {
        super(context);
        initVideoView(context);
    }

    public IjkVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initVideoView(context);
    }

    public IjkVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initVideoView(context);
    }

    @TargetApi(21)
    public IjkVideoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initVideoView(context);
    }

    private void initVideoView(Context context) {
        this.mAppContext = context.getApplicationContext();
        initRenders();
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.subtitleDisplay = new TextView(context);
        this.subtitleDisplay.setTextSize(24.0f);
        this.subtitleDisplay.setGravity(17);
        addView(this.subtitleDisplay, new LayoutParams(-1, -2, 80));
    }

    public void setRenderView(IRenderView iRenderView) {
        if (this.mRenderView != null) {
            IMediaPlayer iMediaPlayer = this.mMediaPlayer;
            if (iMediaPlayer != null) {
                iMediaPlayer.setDisplay(null);
            }
            View view = this.mRenderView.getView();
            this.mRenderView.removeRenderCallback(this.mSHCallback);
            this.mRenderView = null;
            removeView(view);
        }
        if (iRenderView != null) {
            int i;
            this.mRenderView = iRenderView;
            iRenderView.setAspectRatio(this.mCurrentAspectRatio);
            int i2 = this.mVideoWidth;
            if (i2 > 0) {
                i = this.mVideoHeight;
                if (i > 0) {
                    iRenderView.setVideoSize(i2, i);
                }
            }
            i2 = this.mVideoSarNum;
            if (i2 > 0) {
                i = this.mVideoSarDen;
                if (i > 0) {
                    iRenderView.setVideoSampleAspectRatio(i2, i);
                }
            }
            iRenderView = this.mRenderView.getView();
            iRenderView.setLayoutParams(new LayoutParams(-2, -2, 17));
            addView(iRenderView);
            this.mRenderView.addRenderCallback(this.mSHCallback);
            this.mRenderView.setVideoRotation(this.mVideoRotationDegree);
        }
    }

    public void setRender(int i) {
        if (i == 0) {
            setRenderView(0);
        } else if (i == 1) {
            setRenderView(new SurfaceRenderView(getContext()));
        } else if (i != 2) {
            Log.e(this.TAG, String.format(Locale.getDefault(), "invalid render %d\n", new Object[]{Integer.valueOf(i)}));
        } else {
            i = new TextureRenderView(getContext());
            if (this.mMediaPlayer != null) {
                i.getSurfaceHolder().bindToMediaPlayer(this.mMediaPlayer);
                i.setVideoSize(this.mMediaPlayer.getVideoWidth(), this.mMediaPlayer.getVideoHeight());
                i.setVideoSampleAspectRatio(this.mMediaPlayer.getVideoSarNum(), this.mMediaPlayer.getVideoSarDen());
                i.setAspectRatio(this.mCurrentAspectRatio);
            }
            setRenderView(i);
        }
    }

    public void setMute(boolean z) {
        this.mMuted = z;
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer == null) {
            return;
        }
        if (z) {
            iMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            iMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        setVideoURI(uri, null);
    }

    private void setVideoURI(Uri uri, Map<String, String> map) {
        this.mUri = uri;
        this.mHeaders = map;
        this.mSeekWhenPrepared = null;
        openVideo();
        requestLayout();
        invalidate();
    }

    public void stopPlayback() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mCurrentState = 0;
            this.mTargetState = 0;
            ((AudioManager) this.mAppContext.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    @TargetApi(23)
    private void openVideo() {
        String str;
        StringBuilder stringBuilder;
        String str2 = "Unable to open content: ";
        if (this.mUri != null) {
            if (this.mSurfaceHolder != null) {
                release(false);
                ((AudioManager) this.mAppContext.getSystemService("audio")).requestAudioFocus(null, 3, 1);
                try {
                    this.mMediaPlayer = createPlayer();
                    this.mMediaPlayer.setOnPreparedListener(this.mPreparedListener);
                    this.mMediaPlayer.setOnVideoSizeChangedListener(this.mSizeChangedListener);
                    this.mMediaPlayer.setOnCompletionListener(this.mCompletionListener);
                    this.mMediaPlayer.setOnErrorListener(this.mErrorListener);
                    this.mMediaPlayer.setOnInfoListener(this.mInfoListener);
                    this.mMediaPlayer.setOnBufferingUpdateListener(this.mBufferingUpdateListener);
                    this.mMediaPlayer.setOnSeekCompleteListener(this.mSeekCompleteListener);
                    this.mMediaPlayer.setOnTimedTextListener(this.mOnTimedTextListener);
                    this.mCurrentBufferPercentage = 0;
                    this.mUri.getScheme();
                    if (VERSION.SDK_INT >= 14) {
                        this.mMediaPlayer.setDataSource(this.mAppContext, this.mUri, this.mHeaders);
                    } else {
                        this.mMediaPlayer.setDataSource(this.mUri.toString());
                    }
                    bindSurfaceHolder(this.mMediaPlayer, this.mSurfaceHolder);
                    this.mMediaPlayer.setAudioStreamType(3);
                    this.mMediaPlayer.setScreenOnWhilePlaying(true);
                    this.mPrepareStartTime = System.currentTimeMillis();
                    this.mMediaPlayer.prepareAsync();
                    setMute(this.mMuted);
                    this.mCurrentState = 1;
                    attachMediaController();
                } catch (Throwable e) {
                    str = this.TAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(this.mUri);
                    Log.w(str, stringBuilder.toString(), e);
                    this.mCurrentState = -1;
                    this.mTargetState = -1;
                    this.mErrorListener.onError(this.mMediaPlayer, 1, 0);
                } catch (Throwable e2) {
                    str = this.TAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(this.mUri);
                    Log.w(str, stringBuilder.toString(), e2);
                    this.mCurrentState = -1;
                    this.mTargetState = -1;
                    this.mErrorListener.onError(this.mMediaPlayer, 1, 0);
                }
            }
        }
    }

    public void setMediaController(IMediaController iMediaController) {
        IMediaController iMediaController2 = this.mMediaController;
        if (iMediaController2 != null) {
            iMediaController2.hide();
        }
        this.mMediaController = iMediaController;
        attachMediaController();
    }

    private void attachMediaController() {
        if (this.mMediaPlayer != null) {
            IMediaController iMediaController = this.mMediaController;
            if (iMediaController != null) {
                iMediaController.setMediaPlayer(this);
                this.mMediaController.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
                this.mMediaController.setEnabled(isInPlaybackState());
            }
        }
    }

    public void setOnPlayStateListener(OnPlayStateListener onPlayStateListener) {
        this.mOnPlayStateListener = onPlayStateListener;
    }

    public OnPlayStateListener getOnPlayStateListener() {
        return this.mOnPlayStateListener;
    }

    private void bindSurfaceHolder(IMediaPlayer iMediaPlayer, ISurfaceHolder iSurfaceHolder) {
        if (iMediaPlayer != null) {
            if (iSurfaceHolder == null) {
                iMediaPlayer.setDisplay(null);
            } else {
                iSurfaceHolder.bindToMediaPlayer(iMediaPlayer);
            }
        }
    }

    public void releaseWithoutStop() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.setDisplay(null);
        }
    }

    public void release(boolean z) {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.reset();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mCurrentState = 0;
            if (z) {
                this.mTargetState = 0;
            }
            ((AudioManager) this.mAppContext.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!(isInPlaybackState() == null || this.mMediaController == null)) {
            toggleMediaControlsVisiblity();
        }
        return null;
    }

    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!(isInPlaybackState() == null || this.mMediaController == null)) {
            toggleMediaControlsVisiblity();
        }
        return null;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Object obj = (i == 4 || i == 24 || i == 25 || i == 164 || i == 82 || i == 5 || i == 6) ? null : 1;
        if (!(!isInPlaybackState() || obj == null || this.mMediaController == null)) {
            if (i != 79) {
                if (i != 85) {
                    if (i == 126) {
                        if (this.mMediaPlayer.isPlaying() == 0) {
                            start();
                            this.mMediaController.hide();
                        }
                        return true;
                    }
                    if (i != 86) {
                        if (i != 127) {
                            toggleMediaControlsVisiblity();
                        }
                    }
                    if (this.mMediaPlayer.isPlaying() != 0) {
                        pause();
                        this.mMediaController.show();
                    }
                    return true;
                }
            }
            if (this.mMediaPlayer.isPlaying() != 0) {
                pause();
                this.mMediaController.show();
            } else {
                start();
                this.mMediaController.hide();
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private void toggleMediaControlsVisiblity() {
        if (this.mMediaController.isShowing()) {
            this.mMediaController.hide();
        } else {
            this.mMediaController.show();
        }
    }

    public void setLoop(boolean z) {
        z = this.mMediaPlayer;
        if (z) {
            z.setLooping(true);
        }
    }

    public void start() {
        if (isInPlaybackState()) {
            this.mMediaPlayer.start();
            this.mCurrentState = 3;
        }
        this.mTargetState = 3;
    }

    public void pause() {
        if (isInPlaybackState() && this.mMediaPlayer.isPlaying()) {
            this.mMediaPlayer.pause();
            this.mCurrentState = 4;
        }
        this.mTargetState = 4;
    }

    public void suspend() {
        release(false);
    }

    public void resume() {
        openVideo();
    }

    public int getDuration() {
        return isInPlaybackState() ? (int) this.mMediaPlayer.getDuration() : -1;
    }

    public int getCurrentPosition() {
        return isInPlaybackState() ? (int) this.mMediaPlayer.getCurrentPosition() : 0;
    }

    public void seekTo(int i) {
        if (isInPlaybackState()) {
            this.mSeekStartTime = System.currentTimeMillis();
            this.mMediaPlayer.seekTo((long) i);
            this.mSeekWhenPrepared = 0;
            return;
        }
        this.mSeekWhenPrepared = i;
    }

    public boolean isPlaying() {
        return isInPlaybackState() && this.mMediaPlayer.isPlaying();
    }

    public int getBufferPercentage() {
        return this.mMediaPlayer != null ? this.mCurrentBufferPercentage : 0;
    }

    private boolean isInPlaybackState() {
        if (this.mMediaPlayer != null) {
            int i = this.mCurrentState;
            if (!(i == -1 || i == 0 || i == 1)) {
                return true;
            }
        }
        return false;
    }

    public boolean canPause() {
        return this.mCanPause;
    }

    public boolean canSeekBackward() {
        return this.mCanSeekBack;
    }

    public boolean canSeekForward() {
        return this.mCanSeekForward;
    }

    public int toggleAspectRatio() {
        this.mCurrentAspectRatioIndex++;
        int i = this.mCurrentAspectRatioIndex;
        int[] iArr = s_allAspectRatio;
        this.mCurrentAspectRatioIndex = i % iArr.length;
        this.mCurrentAspectRatio = iArr[this.mCurrentAspectRatioIndex];
        IRenderView iRenderView = this.mRenderView;
        if (iRenderView != null) {
            iRenderView.setAspectRatio(this.mCurrentAspectRatio);
        }
        return this.mCurrentAspectRatio;
    }

    public void setVideoFitParent() {
        this.mCurrentAspectRatio = s_allAspectRatio[0];
        IRenderView iRenderView = this.mRenderView;
        if (iRenderView != null) {
            iRenderView.setAspectRatio(this.mCurrentAspectRatio);
        }
    }

    private void initRenders() {
        this.mAllRenders.clear();
        this.mAllRenders.add(Integer.valueOf(1));
        this.mCurrentRender = ((Integer) this.mAllRenders.get(this.mCurrentRenderIndex)).intValue();
        setRender(2);
    }

    public int toggleRender() {
        this.mCurrentRenderIndex++;
        this.mCurrentRenderIndex %= this.mAllRenders.size();
        this.mCurrentRender = ((Integer) this.mAllRenders.get(this.mCurrentRenderIndex)).intValue();
        setRender(this.mCurrentRender);
        return this.mCurrentRender;
    }

    public IMediaPlayer createPlayer() {
        if (this.mUri == null) {
            return null;
        }
        IMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(3);
        String str = "mediacodec";
        if (this.usingMediaCodec) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.TAG);
            stringBuilder.append(">>硬编码");
            LogManager.t(stringBuilder.toString());
            ijkMediaPlayer.setOption(4, str, 1);
            ijkMediaPlayer.setOption(4, "mediacodec_all_videos", 1);
            ijkMediaPlayer.setOption(4, "mediacodec_hevc", 1);
            str = "mediacodec-auto-rotate";
            if (this.usingMediaCodecAutoRotate) {
                ijkMediaPlayer.setOption(4, str, 1);
            } else {
                ijkMediaPlayer.setOption(4, str, 0);
            }
        } else {
            ijkMediaPlayer.setOption(4, str, 0);
        }
        str = "opensles";
        if (this.usingOpenSLES) {
            ijkMediaPlayer.setOption(4, str, 1);
        } else {
            ijkMediaPlayer.setOption(4, str, 0);
        }
        Object obj = "";
        String str2 = "overlay-format";
        if (TextUtils.isEmpty(obj)) {
            ijkMediaPlayer.setOption(4, str2, 842225234);
        } else {
            ijkMediaPlayer.setOption(4, str2, obj);
        }
        ijkMediaPlayer.setOption(4, "framedrop", 1);
        ijkMediaPlayer.setOption(4, "start-on-prepared", 0);
        ijkMediaPlayer.setOption(1, "http-detect-range-support", 0);
        ijkMediaPlayer.setOption(1, "analyzemaxduration", 100);
        ijkMediaPlayer.setOption(1, "probesize", 10240);
        ijkMediaPlayer.setOption(1, "flush_packets", 1);
        ijkMediaPlayer.setOption(1, "dns_cache_clear", 1);
        ijkMediaPlayer.setOption(4, "packet-buffering", 0);
        ijkMediaPlayer.setOption(2, "skip_loop_filter", 0);
        return ijkMediaPlayer;
    }

    private String buildResolution(int i, int i2, int i3, int i4) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append(" x ");
        stringBuilder.append(i2);
        if (i3 > 1 || i4 > 1) {
            stringBuilder.append("[");
            stringBuilder.append(i3);
            stringBuilder.append(":");
            stringBuilder.append(i4);
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }

    private String buildTimeMilli(long j) {
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        j2 %= 60;
        if (j <= 0) {
            return "--:--";
        }
        if (j3 >= 100) {
            return String.format(Locale.US, "%d:%02d:%02d", new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j2)});
        } else if (j3 > 0) {
            return String.format(Locale.US, "%02d:%02d:%02d", new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j2)});
        } else {
            return String.format(Locale.US, "%02d:%02d", new Object[]{Long.valueOf(j4), Long.valueOf(j2)});
        }
    }

    private String buildLanguage(String str) {
        return TextUtils.isEmpty(str) ? C.LANGUAGE_UNDETERMINED : str;
    }

    public ITrackInfo[] getTrackInfo() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer == null) {
            return null;
        }
        return iMediaPlayer.getTrackInfo();
    }

    public void selectTrack(int i) {
        MediaPlayerCompat.selectTrack(this.mMediaPlayer, i);
    }

    public void deselectTrack(int i) {
        MediaPlayerCompat.deselectTrack(this.mMediaPlayer, i);
    }

    public int getSelectedTrack(int i) {
        return MediaPlayerCompat.getSelectedTrack(this.mMediaPlayer, i);
    }

    @android.annotation.TargetApi(15)
    public android.graphics.Bitmap getShortcut() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r10.mRenderView;
        r1 = r0 instanceof com.slzhibo.library.ui.view.ijkplayer.TextureRenderView;
        r2 = 0;
        if (r1 == 0) goto L_0x002b;
    L_0x0007:
        r0 = (com.slzhibo.library.ui.view.ijkplayer.TextureRenderView) r0;
        r1 = r0.getBitmap();	 Catch:{ OutOfMemoryError -> 0x000e }
        goto L_0x000f;
    L_0x000e:
        r1 = r2;
    L_0x000f:
        if (r1 == 0) goto L_0x0029;
    L_0x0011:
        r8 = r0.getTransform(r2);
        r4 = 0;
        r5 = 0;
        r6 = r1.getWidth();
        r7 = r1.getHeight();
        r9 = 1;
        r3 = r1;
        r0 = android.graphics.Bitmap.createBitmap(r3, r4, r5, r6, r7, r8, r9);
        r1.recycle();
        goto L_0x002a;
    L_0x0029:
        r0 = r1;
    L_0x002a:
        return r0;
    L_0x002b:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.getShortcut():android.graphics.Bitmap");
    }

    public void switchStream(String str) {
        setVideoPath(str);
        setRender(2);
        start();
    }

    public boolean isUsingMediaCodec() {
        return this.usingMediaCodec;
    }

    public void setUsingMediaCodec(boolean z) {
        this.usingMediaCodec = z;
    }

    public boolean isUsingMediaCodecAutoRotate() {
        return this.usingMediaCodecAutoRotate;
    }

    public void setUsingMediaCodecAutoRotate(boolean z) {
        this.usingMediaCodecAutoRotate = z;
    }

    public boolean isUsingOpenSLES() {
        return this.usingOpenSLES;
    }

    public void setUsingOpenSLES(boolean z) {
        this.usingOpenSLES = z;
    }
}
