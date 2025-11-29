package com.google.android.exoplayer2.util;

import android.content.Context;
import android.media.AudioManager;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import cn.jzvd.R$id;
import cn.jzvd.R$string;
import com.google.android.exoplayer2.util.o000O00;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public abstract class o000O00 extends FrameLayout implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, View.OnTouchListener {
    public static o000O00 CURRENT_JZVD = null;
    public static final int SCREEN_FULLSCREEN = 1;
    public static final int SCREEN_NORMAL = 0;
    public static final int SCREEN_TINY = 2;
    public static final int STATE_AUTO_COMPLETE = 7;
    public static final int STATE_ERROR = 8;
    public static final int STATE_IDLE = -1;
    public static final int STATE_NORMAL = 0;
    public static final int STATE_PAUSE = 6;
    public static final int STATE_PLAYING = 5;
    public static final int STATE_PREPARED = 4;
    public static final int STATE_PREPARING = 1;
    public static final int STATE_PREPARING_CHANGE_URL = 2;
    public static final int STATE_PREPARING_PLAYING = 3;
    public static final String TAG = "JZVD";
    public static final int THRESHOLD = 80;
    public static final int VIDEO_IMAGE_DISPLAY_TYPE_ADAPTER = 0;
    public static final int VIDEO_IMAGE_DISPLAY_TYPE_FILL_PARENT = 1;
    public static final int VIDEO_IMAGE_DISPLAY_TYPE_FILL_SCROP = 2;
    public static final int VIDEO_IMAGE_DISPLAY_TYPE_ORIGINAL = 3;
    public Timer UPDATE_PROGRESS_TIMER;
    public int blockHeight;
    public int blockIndex;
    public ViewGroup.LayoutParams blockLayoutParams;
    public int blockWidth;
    public ViewGroup bottomContainer;
    public TextView currentTimeTextView;
    public ImageView fullscreenButton;
    public o0000OO0 jzDataSource;
    public Context jzvdContext;
    public AudioManager mAudioManager;
    public boolean mChangeBrightness;
    public boolean mChangePosition;
    public boolean mChangeVolume;
    public long mCurrentPosition;
    public float mDownX;
    public float mDownY;
    public float mGestureDownBrightness;
    public long mGestureDownPosition;
    public int mGestureDownVolume;
    public OooO0O0 mProgressTimerTask;
    public int mScreenHeight;
    public int mScreenWidth;
    public long mSeekTimePosition;
    public boolean mTouchingProgressBar;
    public o000 mediaInterface;
    public Class mediaInterfaceClass;
    public SeekBar progressBar;
    public ImageView startButton;
    public o000O0o textureView;
    public ViewGroup textureViewContainer;
    public ViewGroup topContainer;
    public TextView totalTimeTextView;
    public static LinkedList<ViewGroup> CONTAINER_LIST = new LinkedList<>();
    public static boolean TOOL_BAR_EXIST = true;
    public static int FULLSCREEN_ORIENTATION = 6;
    public static int NORMAL_ORIENTATION = 1;
    public static boolean SAVE_PROGRESS = true;
    public static boolean WIFI_TIP_DIALOG_SHOWED = false;
    public static int VIDEO_IMAGE_DISPLAY_TYPE = 0;
    public static long lastAutoFullscreenTime = 0;
    public static int ON_PLAY_PAUSE_TMP_STATE = 0;
    public static int backUpBufferState = -1;
    public static float PROGRESS_DRAG_RATE = 1.0f;
    public static AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new OooO00o();
    public int state = -1;
    public int screen = -1;
    public int widthRatio = 0;
    public int heightRatio = 0;
    public int positionInList = -1;
    public int videoRotation = 0;
    public int seekToManulPosition = -1;
    public long seekToInAdvance = 0;
    public boolean preloading = false;
    public long gobakFullscreenTime = 0;
    public long gotoFullscreenTime = 0;

    /* loaded from: classes3.dex */
    public class OooO00o implements AudioManager.OnAudioFocusChangeListener {
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            if (i == -2) {
                try {
                    o000O00 o000o00 = o000O00.CURRENT_JZVD;
                    if (o000o00 != null && o000o00.state == 5) {
                        o000o00.startButton.performClick();
                    }
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                }
                String str = "AUDIOFOCUS_LOSS_TRANSIENT [" + hashCode() + "]";
            } else if (i == -1) {
                o000O00.releaseAllVideos();
                String str2 = "AUDIOFOCUS_LOSS [" + hashCode() + "]";
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 extends TimerTask {
        public OooO0O0() {
        }

        public /* synthetic */ void OooO00o() {
            long currentPositionWhenPlaying = o000O00.this.getCurrentPositionWhenPlaying();
            long duration = o000O00.this.getDuration();
            o000O00.this.onProgress((int) ((100 * currentPositionWhenPlaying) / (duration == 0 ? 1L : duration)), currentPositionWhenPlaying, duration);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i = o000O00.this.state;
            if (i == 5 || i == 6 || i == 3) {
                o000O00.this.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o0000oo
                    @Override // java.lang.Runnable
                    public final void run() {
                        o000O00.OooO0O0.this.OooO00o();
                    }
                });
            }
        }
    }

    public o000O00(Context context) {
        super(context);
        init(context);
    }

    public static boolean backPress() {
        o000O00 o000o00;
        o000O00 o000o002;
        if (CONTAINER_LIST.size() != 0 && (o000o002 = CURRENT_JZVD) != null) {
            o000o002.gotoNormalScreen();
            return true;
        } else if (CONTAINER_LIST.size() != 0 || (o000o00 = CURRENT_JZVD) == null || o000o00.screen == 0) {
            return false;
        } else {
            o000o00.clearFloatScreen();
            return true;
        }
    }

    public static void goOnPlayOnPause() {
        o000O00 o000o00 = CURRENT_JZVD;
        if (o000o00 != null) {
            int i = o000o00.state;
            if (i == 7 || i == 0 || i == 8) {
                releaseAllVideos();
            } else if (i == 1) {
                setCurrentJzvd(o000o00);
                CURRENT_JZVD.state = 1;
            } else {
                ON_PLAY_PAUSE_TMP_STATE = i;
                o000o00.onStatePause();
                CURRENT_JZVD.mediaInterface.pause();
            }
        }
    }

    public static void goOnPlayOnResume() {
        o000O00 o000o00 = CURRENT_JZVD;
        if (o000o00 != null) {
            int i = o000o00.state;
            if (i == 6) {
                if (ON_PLAY_PAUSE_TMP_STATE == 6) {
                    o000o00.onStatePause();
                    CURRENT_JZVD.mediaInterface.pause();
                } else {
                    o000o00.onStatePlaying();
                    CURRENT_JZVD.mediaInterface.start();
                }
                ON_PLAY_PAUSE_TMP_STATE = 0;
            } else if (i == 1) {
                o000o00.startVideo();
            }
            o000O00 o000o002 = CURRENT_JZVD;
            if (o000o002.screen == 1) {
                o000Oo0.OooO0o(o000o002.jzvdContext);
                o000Oo0.OooO0oO(CURRENT_JZVD.jzvdContext);
            }
        }
    }

    public static void releaseAllVideos() {
        o000O00 o000o00 = CURRENT_JZVD;
        if (o000o00 != null) {
            o000o00.reset();
            CURRENT_JZVD = null;
        }
    }

    public static void setCurrentJzvd(o000O00 o000o00) {
        o000O00 o000o002 = CURRENT_JZVD;
        if (o000o002 != null) {
            o000o002.reset();
        }
        CURRENT_JZVD = o000o00;
    }

    public static void setTextureViewRotation(int i) {
        o000O0o o000o0o;
        o000O00 o000o00 = CURRENT_JZVD;
        if (o000o00 != null && (o000o0o = o000o00.textureView) != null) {
            o000o0o.setRotation(i);
        }
    }

    public static void setVideoImageDisplayType(int i) {
        o000O0o o000o0o;
        VIDEO_IMAGE_DISPLAY_TYPE = i;
        o000O00 o000o00 = CURRENT_JZVD;
        if (o000o00 != null && (o000o0o = o000o00.textureView) != null) {
            o000o0o.requestLayout();
        }
    }

    public static void startFullscreenDirectly(Context context, Class cls, String str, String str2) {
        startFullscreenDirectly(context, cls, new o0000OO0(str, str2));
    }

    public void addTextureView() {
        String str = "addTextureView [" + hashCode() + "] ";
        o000O0o o000o0o = this.textureView;
        if (o000o0o != null) {
            this.textureViewContainer.removeView(o000o0o);
        }
        o000O0o o000o0o2 = new o000O0o(getContext().getApplicationContext());
        this.textureView = o000o0o2;
        o000o0o2.setSurfaceTextureListener(this.mediaInterface);
        this.textureViewContainer.addView(this.textureView, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public void autoFullscreen(float f) {
        int i;
        if (CURRENT_JZVD != null) {
            int i2 = this.state;
            if ((i2 == 5 || i2 == 6) && (i = this.screen) != 1 && i != 2) {
                if (f > 0.0f) {
                    o000Oo0.OooOO0O(getContext(), 0);
                } else {
                    o000Oo0.OooOO0O(getContext(), 8);
                }
                gotoFullscreen();
            }
        }
    }

    public void autoQuitFullscreen() {
        if (System.currentTimeMillis() - lastAutoFullscreenTime > 2000 && this.state == 5 && this.screen == 1) {
            lastAutoFullscreenTime = System.currentTimeMillis();
            backPress();
        }
    }

    public void cancelProgressTimer() {
        Timer timer = this.UPDATE_PROGRESS_TIMER;
        if (timer != null) {
            timer.cancel();
        }
        OooO0O0 oooO0O0 = this.mProgressTimerTask;
        if (oooO0O0 != null) {
            oooO0O0.cancel();
        }
    }

    public void changeUrl(o0000OO0 o0000oo0, long j) {
        this.jzDataSource = o0000oo0;
        this.seekToInAdvance = j;
        onStatePreparingChangeUrl();
    }

    public void clearFloatScreen() {
        o000Oo0.OooOO0o(getContext());
        o000Oo0.OooOO0O(getContext(), NORMAL_ORIENTATION);
        o000Oo0.OooOOO0(getContext());
        ((ViewGroup) o000Oo0.OooOO0(getContext()).getWindow().getDecorView()).removeView(this);
        o000 o000Var = this.mediaInterface;
        if (o000Var != null) {
            o000Var.release();
        }
        CURRENT_JZVD = null;
    }

    public void clickFullscreen() {
        String str = "onClick fullscreen [" + hashCode() + "] ";
        if (this.state != 7) {
            if (this.screen == 1) {
                backPress();
                return;
            }
            String str2 = "toFullscreenActivity [" + hashCode() + "] ";
            gotoFullscreen();
        }
    }

    public void clickStart() {
        String str = "onClick start [" + hashCode() + "] ";
        o0000OO0 o0000oo0 = this.jzDataSource;
        if (o0000oo0 == null || o0000oo0.OooO0O0.isEmpty() || this.jzDataSource.OooO0Oo() == null) {
            Toast.makeText(getContext(), getResources().getString(R$string.no_url), 0).show();
            return;
        }
        int i = this.state;
        if (i == 0) {
            if (this.jzDataSource.OooO0Oo().toString().startsWith("file") || this.jzDataSource.OooO0Oo().toString().startsWith("/") || o000Oo0.OooO0oo(getContext()) || WIFI_TIP_DIALOG_SHOWED) {
                startVideo();
            } else {
                showWifiDialog();
            }
        } else if (i == 5) {
            String str2 = "pauseVideo [" + hashCode() + "] ";
            this.mediaInterface.pause();
            onStatePause();
        } else if (i == 6) {
            this.mediaInterface.start();
            onStatePlaying();
        } else if (i == 7) {
            startVideo();
        }
    }

    public void cloneAJzvd(ViewGroup viewGroup) {
        try {
            o000O00 o000o00 = (o000O00) getClass().getConstructor(Context.class).newInstance(getContext());
            o000o00.setId(getId());
            o000o00.setMinimumWidth(this.blockWidth);
            o000o00.setMinimumHeight(this.blockHeight);
            viewGroup.addView(o000o00, this.blockIndex, this.blockLayoutParams);
            o000o00.setUp(this.jzDataSource.OooO00o(), 0, this.mediaInterfaceClass);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public void dismissBrightnessDialog() {
    }

    public void dismissProgressDialog() {
    }

    public void dismissVolumeDialog() {
    }

    public Context getApplicationContext() {
        Context applicationContext;
        Context context = getContext();
        return (context == null || (applicationContext = context.getApplicationContext()) == null) ? context : applicationContext;
    }

    public long getCurrentPositionWhenPlaying() {
        int i = this.state;
        if (i != 5 && i != 6 && i != 3) {
            return 0L;
        }
        try {
            return this.mediaInterface.getCurrentPosition();
        } catch (IllegalStateException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public long getDuration() {
        try {
            return this.mediaInterface.getDuration();
        } catch (IllegalStateException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public abstract int getLayoutId();

    public void gotoFullscreen() {
        this.gotoFullscreenTime = System.currentTimeMillis();
        ViewGroup viewGroup = (ViewGroup) getParent();
        this.jzvdContext = viewGroup.getContext();
        this.blockLayoutParams = getLayoutParams();
        this.blockIndex = viewGroup.indexOfChild(this);
        this.blockWidth = getWidth();
        this.blockHeight = getHeight();
        viewGroup.removeView(this);
        cloneAJzvd(viewGroup);
        CONTAINER_LIST.add(viewGroup);
        ((ViewGroup) o000Oo0.OooOO0(this.jzvdContext).getWindow().getDecorView()).addView(this, new FrameLayout.LayoutParams(-1, -1));
        setScreenFullscreen();
        o000Oo0.OooO0o(this.jzvdContext);
        o000Oo0.OooOO0O(this.jzvdContext, FULLSCREEN_ORIENTATION);
        o000Oo0.OooO0oO(this.jzvdContext);
    }

    public void gotoNormalCompletion() {
        this.gobakFullscreenTime = System.currentTimeMillis();
        ((ViewGroup) o000Oo0.OooOO0(this.jzvdContext).getWindow().getDecorView()).removeView(this);
        this.textureViewContainer.removeView(this.textureView);
        CONTAINER_LIST.getLast().removeViewAt(this.blockIndex);
        CONTAINER_LIST.getLast().addView(this, this.blockIndex, this.blockLayoutParams);
        CONTAINER_LIST.pop();
        setScreenNormal();
        o000Oo0.OooOO0o(this.jzvdContext);
        o000Oo0.OooOO0O(this.jzvdContext, NORMAL_ORIENTATION);
        o000Oo0.OooOOO0(this.jzvdContext);
    }

    public void gotoNormalScreen() {
        this.gobakFullscreenTime = System.currentTimeMillis();
        ((ViewGroup) o000Oo0.OooOO0(this.jzvdContext).getWindow().getDecorView()).removeView(this);
        CONTAINER_LIST.getLast().removeViewAt(this.blockIndex);
        CONTAINER_LIST.getLast().addView(this, this.blockIndex, this.blockLayoutParams);
        CONTAINER_LIST.pop();
        setScreenNormal();
        o000Oo0.OooOO0o(this.jzvdContext);
        o000Oo0.OooOO0O(this.jzvdContext, NORMAL_ORIENTATION);
        o000Oo0.OooOOO0(this.jzvdContext);
    }

    public void init(Context context) {
        View.inflate(context, getLayoutId(), this);
        this.jzvdContext = context;
        this.startButton = (ImageView) findViewById(R$id.start);
        this.fullscreenButton = (ImageView) findViewById(R$id.fullscreen);
        this.progressBar = (SeekBar) findViewById(R$id.bottom_seek_progress);
        this.currentTimeTextView = (TextView) findViewById(R$id.current);
        this.totalTimeTextView = (TextView) findViewById(R$id.total);
        this.bottomContainer = (ViewGroup) findViewById(R$id.layout_bottom);
        this.textureViewContainer = (ViewGroup) findViewById(R$id.surface_container);
        this.topContainer = (ViewGroup) findViewById(R$id.layout_top);
        if (this.startButton == null) {
            this.startButton = new ImageView(context);
        }
        if (this.fullscreenButton == null) {
            this.fullscreenButton = new ImageView(context);
        }
        if (this.progressBar == null) {
            this.progressBar = new SeekBar(context);
        }
        if (this.currentTimeTextView == null) {
            this.currentTimeTextView = new TextView(context);
        }
        if (this.totalTimeTextView == null) {
            this.totalTimeTextView = new TextView(context);
        }
        if (this.bottomContainer == null) {
            this.bottomContainer = new LinearLayout(context);
        }
        if (this.textureViewContainer == null) {
            this.textureViewContainer = new FrameLayout(context);
        }
        if (this.topContainer == null) {
            this.topContainer = new RelativeLayout(context);
        }
        this.startButton.setOnClickListener(this);
        this.fullscreenButton.setOnClickListener(this);
        this.progressBar.setOnSeekBarChangeListener(this);
        this.bottomContainer.setOnClickListener(this);
        this.textureViewContainer.setOnClickListener(this);
        this.textureViewContainer.setOnTouchListener(this);
        this.mScreenWidth = getContext().getResources().getDisplayMetrics().widthPixels;
        this.mScreenHeight = getContext().getResources().getDisplayMetrics().heightPixels;
        this.state = -1;
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.start) {
            clickStart();
        } else if (id == R$id.fullscreen) {
            clickFullscreen();
        }
    }

    public void onCompletion() {
        Runtime.getRuntime().gc();
        String str = "onAutoCompletion  [" + hashCode() + "] ";
        cancelProgressTimer();
        dismissBrightnessDialog();
        dismissProgressDialog();
        dismissVolumeDialog();
        onStateAutoComplete();
        this.mediaInterface.release();
        o000Oo0.OooOO0(getContext()).getWindow().clearFlags(128);
        o000Oo0.OooO(getContext(), this.jzDataSource.OooO0Oo(), 0L);
        if (this.screen != 1) {
            return;
        }
        if (CONTAINER_LIST.size() == 0) {
            clearFloatScreen();
        } else {
            gotoNormalCompletion();
        }
    }

    public void onError(int i, int i2) {
        String str = "onError " + i + " - " + i2 + " [" + hashCode() + "] ";
        if (i != 38 && i2 != -38 && i != -38 && i2 != 38 && i2 != -19) {
            onStateError();
            this.mediaInterface.release();
        }
    }

    public void onInfo(int i, int i2) {
        int i3;
        String str = "onInfo what - " + i + " extra - " + i2;
        if (i == 3) {
            int i4 = this.state;
            if (i4 == 4 || i4 == 2 || i4 == 3) {
                onStatePlaying();
            }
        } else if (i == 701) {
            backUpBufferState = this.state;
            setState(3);
        } else if (i == 702 && (i3 = backUpBufferState) != -1) {
            setState(i3);
            backUpBufferState = -1;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.screen;
        if (i3 == 1 || i3 == 2) {
            super.onMeasure(i, i2);
        } else if (this.widthRatio == 0 || this.heightRatio == 0) {
            super.onMeasure(i, i2);
        } else {
            int size = View.MeasureSpec.getSize(i);
            int i4 = (int) ((size * this.heightRatio) / this.widthRatio);
            setMeasuredDimension(size, i4);
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        }
    }

    public void onPrepared() {
        String str = "onPrepared  [" + hashCode() + "] ";
        this.state = 4;
        if (!this.preloading) {
            this.mediaInterface.start();
            this.preloading = false;
        }
        if (this.jzDataSource.OooO0Oo().toString().toLowerCase().contains("mp3") || this.jzDataSource.OooO0Oo().toString().toLowerCase().contains("wma") || this.jzDataSource.OooO0Oo().toString().toLowerCase().contains("aac") || this.jzDataSource.OooO0Oo().toString().toLowerCase().contains("m4a") || this.jzDataSource.OooO0Oo().toString().toLowerCase().contains("wav")) {
            onStatePlaying();
        }
    }

    public void onProgress(int i, long j, long j2) {
        this.mCurrentPosition = j;
        if (!this.mTouchingProgressBar) {
            int i2 = this.seekToManulPosition;
            if (i2 != -1) {
                if (i2 <= i) {
                    this.seekToManulPosition = -1;
                } else {
                    return;
                }
            } else if (i != 0) {
                this.progressBar.setProgress(i);
            }
        }
        if (j != 0) {
            this.currentTimeTextView.setText(o000Oo0.OooOOO(j));
        }
        this.totalTimeTextView.setText(o000Oo0.OooOOO(j2));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            this.currentTimeTextView.setText(o000Oo0.OooOOO((i * getDuration()) / 100));
        }
    }

    public void onSeekComplete() {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        String str = "bottomProgress onStartTrackingTouch [" + hashCode() + "] ";
        cancelProgressTimer();
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public void onStateAutoComplete() {
        String str = "onStateAutoComplete  [" + hashCode() + "] ";
        this.state = 7;
        cancelProgressTimer();
        this.progressBar.setProgress(100);
        this.currentTimeTextView.setText(this.totalTimeTextView.getText());
    }

    public void onStateError() {
        String str = "onStateError  [" + hashCode() + "] ";
        this.state = 8;
        cancelProgressTimer();
    }

    public void onStateNormal() {
        String str = "onStateNormal  [" + hashCode() + "] ";
        this.state = 0;
        cancelProgressTimer();
        o000 o000Var = this.mediaInterface;
        if (o000Var != null) {
            o000Var.release();
        }
    }

    public void onStatePause() {
        String str = "onStatePause  [" + hashCode() + "] ";
        this.state = 6;
        startProgressTimer();
    }

    public void onStatePlaying() {
        String str = "onStatePlaying  [" + hashCode() + "] ";
        if (this.state == 4) {
            long j = this.seekToInAdvance;
            if (j != 0) {
                this.mediaInterface.seekTo(j);
                this.seekToInAdvance = 0L;
            } else {
                long OooO0O02 = o000Oo0.OooO0O0(getContext(), this.jzDataSource.OooO0Oo());
                if (OooO0O02 != 0) {
                    this.mediaInterface.seekTo(OooO0O02);
                }
            }
        }
        this.state = 5;
        startProgressTimer();
    }

    public void onStatePreparing() {
        String str = "onStatePreparing  [" + hashCode() + "] ";
        this.state = 1;
        resetProgressAndTime();
    }

    public void onStatePreparingChangeUrl() {
        String str = "onStatePreparingChangeUrl  [" + hashCode() + "] ";
        this.state = 2;
        releaseAllVideos();
        startVideo();
    }

    public void onStatePreparingPlaying() {
        String str = "onStatePreparingPlaying  [" + hashCode() + "] ";
        this.state = 3;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        String str = "bottomProgress onStopTrackingTouch [" + hashCode() + "] ";
        startProgressTimer();
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        int i = this.state;
        if (i == 5 || i == 6) {
            long progress = (seekBar.getProgress() * getDuration()) / 100;
            this.seekToManulPosition = seekBar.getProgress();
            this.mediaInterface.seekTo(progress);
            String str2 = "seekTo " + progress + " [" + hashCode() + "] ";
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (view.getId() != R$id.surface_container) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            touchActionDown(x, y);
            return false;
        } else if (action == 1) {
            touchActionUp();
            return false;
        } else if (action != 2) {
            return false;
        } else {
            touchActionMove(x, y);
            return false;
        }
    }

    public void onVideoSizeChanged(int i, int i2) {
        String str = "onVideoSizeChanged  [" + hashCode() + "] ";
        o000O0o o000o0o = this.textureView;
        if (o000o0o != null) {
            int i3 = this.videoRotation;
            if (i3 != 0) {
                o000o0o.setRotation(i3);
            }
            this.textureView.OooO00o(i, i2);
        }
    }

    public void reset() {
        String str = "reset  [" + hashCode() + "] ";
        int i = this.state;
        if (i == 5 || i == 6) {
            o000Oo0.OooO(getContext(), this.jzDataSource.OooO0Oo(), getCurrentPositionWhenPlaying());
        }
        cancelProgressTimer();
        dismissBrightnessDialog();
        dismissProgressDialog();
        dismissVolumeDialog();
        onStateNormal();
        this.textureViewContainer.removeAllViews();
        ((AudioManager) getApplicationContext().getSystemService("audio")).abandonAudioFocus(onAudioFocusChangeListener);
        o000Oo0.OooOO0(getContext()).getWindow().clearFlags(128);
        o000 o000Var = this.mediaInterface;
        if (o000Var != null) {
            o000Var.release();
        }
    }

    public void resetProgressAndTime() {
        this.mCurrentPosition = 0L;
        this.progressBar.setProgress(0);
        this.progressBar.setSecondaryProgress(0);
        this.currentTimeTextView.setText(o000Oo0.OooOOO(0L));
        this.totalTimeTextView.setText(o000Oo0.OooOOO(0L));
    }

    public void setBufferProgress(int i) {
        if (i != 0) {
            this.progressBar.setSecondaryProgress(i);
        }
    }

    public void setMediaInterface(Class cls) {
        reset();
        this.mediaInterfaceClass = cls;
    }

    public void setScreen(int i) {
        if (i == 0) {
            setScreenNormal();
        } else if (i == 1) {
            setScreenFullscreen();
        } else if (i == 2) {
            setScreenTiny();
        }
    }

    public void setScreenFullscreen() {
        this.screen = 1;
    }

    public void setScreenNormal() {
        this.screen = 0;
    }

    public void setScreenTiny() {
        this.screen = 2;
    }

    public void setState(int i) {
        switch (i) {
            case 0:
                onStateNormal();
                return;
            case 1:
                onStatePreparing();
                return;
            case 2:
                onStatePreparingChangeUrl();
                return;
            case 3:
                onStatePreparingPlaying();
                return;
            case 4:
            default:
                return;
            case 5:
                onStatePlaying();
                return;
            case 6:
                onStatePause();
                return;
            case 7:
                onStateAutoComplete();
                return;
            case 8:
                onStateError();
                return;
        }
    }

    public void setUp(String str, String str2) {
        setUp(new o0000OO0(str, str2), 0);
    }

    public void showBrightnessDialog(int i) {
    }

    public void showProgressDialog(float f, String str, long j, String str2, long j2) {
    }

    public void showVolumeDialog(float f, int i) {
    }

    public void showWifiDialog() {
    }

    public void startPreloading() {
        this.preloading = true;
        startVideo();
    }

    public void startProgressTimer() {
        String str = "startProgressTimer:  [" + hashCode() + "] ";
        cancelProgressTimer();
        this.UPDATE_PROGRESS_TIMER = new Timer();
        OooO0O0 oooO0O0 = new OooO0O0();
        this.mProgressTimerTask = oooO0O0;
        this.UPDATE_PROGRESS_TIMER.schedule(oooO0O0, 0L, 300L);
    }

    public void startVideo() {
        String str = "startVideo [" + hashCode() + "] ";
        setCurrentJzvd(this);
        try {
            this.mediaInterface = (o000) this.mediaInterfaceClass.getConstructor(o000O00.class).newInstance(this);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
        addTextureView();
        AudioManager audioManager = (AudioManager) getApplicationContext().getSystemService("audio");
        this.mAudioManager = audioManager;
        audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, 2);
        o000Oo0.OooOO0(getContext()).getWindow().addFlags(128);
        onStatePreparing();
    }

    public void startVideoAfterPreloading() {
        if (this.state == 4) {
            this.mediaInterface.start();
            return;
        }
        this.preloading = false;
        startVideo();
    }

    public void touchActionDown(float f, float f2) {
        String str = "onTouch surfaceContainer actionDown [" + hashCode() + "] ";
        this.mTouchingProgressBar = true;
        this.mDownX = f;
        this.mDownY = f2;
        this.mChangeVolume = false;
        this.mChangePosition = false;
        this.mChangeBrightness = false;
    }

    public void touchActionMove(float f, float f2) {
        int streamMaxVolume;
        int i;
        String str = "onTouch surfaceContainer actionMove [" + hashCode() + "] ";
        float f3 = f - this.mDownX;
        float f4 = f2 - this.mDownY;
        float abs = Math.abs(f3);
        float abs2 = Math.abs(f4);
        if (this.screen == 1) {
            if (this.mDownX <= o000Oo0.OooO0OO(getContext()) && this.mDownY >= o000Oo0.OooO0Oo(getContext())) {
                if (!this.mChangePosition && !this.mChangeVolume && !this.mChangeBrightness && (abs > 80.0f || abs2 > 80.0f)) {
                    cancelProgressTimer();
                    if (i >= 0) {
                        if (this.state != 8) {
                            this.mChangePosition = true;
                            this.mGestureDownPosition = getCurrentPositionWhenPlaying();
                        }
                    } else if (this.mDownX < this.mScreenHeight * 0.5f) {
                        this.mChangeBrightness = true;
                        float f5 = o000Oo0.OooO0o0(getContext()).getAttributes().screenBrightness;
                        if (f5 < 0.0f) {
                            try {
                                this.mGestureDownBrightness = Settings.System.getInt(getContext().getContentResolver(), "screen_brightness");
                                r0 = "current system brightness: " + this.mGestureDownBrightness;
                            } catch (Settings.SettingNotFoundException e) {
                                e.printStackTrace();
                            }
                        } else {
                            this.mGestureDownBrightness = f5 * 255.0f;
                            r0 = "current activity brightness: " + this.mGestureDownBrightness;
                        }
                    } else {
                        this.mChangeVolume = true;
                        this.mGestureDownVolume = this.mAudioManager.getStreamVolume(3);
                    }
                }
            } else {
                return;
            }
        }
        if (this.mChangePosition) {
            long duration = getDuration();
            if (PROGRESS_DRAG_RATE <= 0.0f) {
                PROGRESS_DRAG_RATE = 1.0f;
            }
            long j = (int) (((float) this.mGestureDownPosition) + ((((float) duration) * f3) / (this.mScreenWidth * PROGRESS_DRAG_RATE)));
            this.mSeekTimePosition = j;
            if (j > duration) {
                this.mSeekTimePosition = duration;
            }
            showProgressDialog(f3, o000Oo0.OooOOO(this.mSeekTimePosition), this.mSeekTimePosition, o000Oo0.OooOOO(duration), duration);
        }
        if (this.mChangeVolume) {
            f4 = -f4;
            this.mAudioManager.setStreamVolume(3, this.mGestureDownVolume + ((int) (((this.mAudioManager.getStreamMaxVolume(3) * f4) * 3.0f) / this.mScreenHeight)), 0);
            showVolumeDialog(-f4, (int) (((this.mGestureDownVolume * 100) / streamMaxVolume) + (((f4 * 3.0f) * 100.0f) / this.mScreenHeight)));
        }
        if (this.mChangeBrightness) {
            float f6 = -f4;
            WindowManager.LayoutParams attributes = o000Oo0.OooO0o0(getContext()).getAttributes();
            float f7 = this.mGestureDownBrightness;
            float f8 = (int) (((f6 * 255.0f) * 3.0f) / this.mScreenHeight);
            if ((f7 + f8) / 255.0f >= 1.0f) {
                attributes.screenBrightness = 1.0f;
            } else if ((f7 + f8) / 255.0f <= 0.0f) {
                attributes.screenBrightness = 0.01f;
            } else {
                attributes.screenBrightness = (f7 + f8) / 255.0f;
            }
            o000Oo0.OooO0o0(getContext()).setAttributes(attributes);
            showBrightnessDialog((int) (((this.mGestureDownBrightness * 100.0f) / 255.0f) + (((f6 * 3.0f) * 100.0f) / this.mScreenHeight)));
        }
    }

    public void touchActionUp() {
        String str = "onTouch surfaceContainer actionUp [" + hashCode() + "] ";
        this.mTouchingProgressBar = false;
        dismissProgressDialog();
        dismissVolumeDialog();
        dismissBrightnessDialog();
        if (this.mChangePosition) {
            this.mediaInterface.seekTo(this.mSeekTimePosition);
            long duration = getDuration();
            long j = this.mSeekTimePosition * 100;
            if (duration == 0) {
                duration = 1;
            }
            this.progressBar.setProgress((int) (j / duration));
        }
        startProgressTimer();
    }

    public static void startFullscreenDirectly(Context context, Class cls, o0000OO0 o0000oo0) {
        o000Oo0.OooO0o(context);
        o000Oo0.OooOO0O(context, FULLSCREEN_ORIENTATION);
        o000Oo0.OooO0oO(context);
        ViewGroup viewGroup = (ViewGroup) o000Oo0.OooOO0(context).getWindow().getDecorView();
        try {
            o000O00 o000o00 = (o000O00) cls.getConstructor(Context.class).newInstance(context);
            viewGroup.addView(o000o00, new FrameLayout.LayoutParams(-1, -1));
            o000o00.setUp(o0000oo0, 1);
            o000o00.startVideo();
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setUp(String str, String str2, int i) {
        setUp(new o0000OO0(str, str2), i);
    }

    public void setUp(o0000OO0 o0000oo0, int i) {
        setUp(o0000oo0, i, o000O000.class);
    }

    public void setUp(String str, String str2, int i, Class cls) {
        setUp(new o0000OO0(str, str2), i, cls);
    }

    public void setUp(o0000OO0 o0000oo0, int i, Class cls) {
        this.jzDataSource = o0000oo0;
        this.screen = i;
        onStateNormal();
        this.mediaInterfaceClass = cls;
    }

    public o000O00(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }
}
