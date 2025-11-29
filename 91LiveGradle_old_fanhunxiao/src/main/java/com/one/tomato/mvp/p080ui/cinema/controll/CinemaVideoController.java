package com.one.tomato.mvp.p080ui.cinema.controll;

import android.app.Activity;
import android.content.Context;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.dueeeke.videoplayer.controller.BaseVideoController;
import com.dueeeke.videoplayer.controller.MediaPlayerControl;
import com.dueeeke.videoplayer.player.BaseIjkVideoView;
import com.dueeeke.videoplayer.util.WindowUtil;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.VideoRateBean;
import com.one.tomato.mvp.p080ui.cinema.adapter.VideoRateAdapter;
import com.one.tomato.thirdpart.domain.DomainRequest;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.BaseToTVideoController;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.widget.MarqueeTextView;
import com.totfq.liverr.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoController */
/* compiled from: CinemaVideoController.kt */
public final class CinemaVideoController extends BaseToTVideoController implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
    private HashMap _$_findViewCache;
    private Activity activity;
    private PostUtils.BackObserver backObserver;
    private Function1<? super Integer, Unit> clickFullScreamCallBack;
    private Functions<Unit> clickMenu;
    private int getCurrentPostion;
    private boolean isFull;
    private final Animation mHideAnim = AnimationUtils.loadAnimation(getContext(), R.anim.post_video_alph_hide);
    private boolean mIsDragging;
    private final boolean mIsLive;
    private final Animation mShowAnim = AnimationUtils.loadAnimation(getContext(), R.anim.post_video_alph_show);
    private Function2<? super Long, ? super String, Unit> onCallBackChooseRate;
    private Function3<? super Long, ? super Long, ? super Integer, Unit> onProgressListener;
    private Function1<? super PostList, Unit> payComplete;
    private PostList postList;
    private VideoRateAdapter rateAdapter;
    private String videoPlayType;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public int getLayoutId() {
        return R.layout.new_post_list_video_controller;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CinemaVideoController(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.activity = (Activity) context;
        setOnclick();
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: kotlin.jvm.functions.Function3<? super java.lang.Long, ? super java.lang.Long, ? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function3<java.lang.Long, java.lang.Long, java.lang.Integer, kotlin.Unit> */
    public final Function3<Long, Long, Integer, Unit> getOnProgressListener() {
        return this.onProgressListener;
    }

    public final void setOnProgressListener(Function3<? super Long, ? super Long, ? super Integer, Unit> function3) {
        this.onProgressListener = function3;
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.String, kotlin.Unit>, kotlin.jvm.functions.Function2<java.lang.Long, java.lang.String, kotlin.Unit> */
    public final Function2<Long, String, Unit> getOnCallBackChooseRate() {
        return this.onCallBackChooseRate;
    }

    public final void setOnCallBackChooseRate(Function2<? super Long, ? super String, Unit> function2) {
        this.onCallBackChooseRate = function2;
    }

    public final PostUtils.BackObserver getBackObserver() {
        return this.backObserver;
    }

    public final void setBackObserver(PostUtils.BackObserver backObserver2) {
        this.backObserver = backObserver2;
    }

    public final String getVideoPlayType() {
        return this.videoPlayType;
    }

    public final void setVideoPlayType(String str) {
        this.videoPlayType = str;
    }

    public final void setPost(PostList postList2, boolean z) {
        String str;
        this.postList = postList2;
        if (postList2 == null || postList2.isAlreadyPaid() || postList2.getPrice() <= 0 || postList2.getMemberId() == DBUtil.getMemberId() || z) {
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_need_pay);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        } else {
            RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_need_pay);
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            String string = AppUtil.getString(R.string.post_video_pay_text_prompt);
            if (PostUtils.INSTANCE.isPost10Video(postList2.getVideoTime())) {
                Intrinsics.checkExpressionValueIsNotNull(string, "string");
                Object[] objArr = {60};
                str = String.format(string, Arrays.copyOf(objArr, objArr.length));
                Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
            } else {
                Intrinsics.checkExpressionValueIsNotNull(string, "string");
                Object[] objArr2 = {15};
                str = String.format(string, Arrays.copyOf(objArr2, objArr2.length));
                Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
            }
            TextView textView = (TextView) _$_findCachedViewById(R$id.text_try);
            if (textView != null) {
                textView.setText(str);
            }
        }
        setVideoRate();
    }

    public final Functions<Unit> getClickMenu() {
        return this.clickMenu;
    }

    public final void setClickMenu(Functions<Unit> function0) {
        this.clickMenu = function0;
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> */
    public final Function1<Integer, Unit> getClickFullScreamCallBack() {
        return this.clickFullScreamCallBack;
    }

    public final void setClickFullScreamCallBack(Function1<? super Integer, Unit> function1) {
        this.clickFullScreamCallBack = function1;
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.one.tomato.entity.PostList, kotlin.Unit>, kotlin.jvm.functions.Function1<com.one.tomato.entity.PostList, kotlin.Unit> */
    public final Function1<PostList, Unit> getPayComplete() {
        return this.payComplete;
    }

    public final void setPayComplete(Function1<? super PostList, Unit> function1) {
        this.payComplete = function1;
    }

    public final void setOnclick() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.fullscreen);
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.back);
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.lock);
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.start_play);
        if (imageView4 != null) {
            imageView4.setOnClickListener(this);
        }
        ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.thumb);
        if (imageView5 != null) {
            imageView5.setOnClickListener(this);
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.iv_replay);
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        SeekBar seekBar = (SeekBar) _$_findCachedViewById(R$id.seekBar);
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
        }
        ImageView imageView6 = (ImageView) _$_findCachedViewById(R$id.iv_menu);
        if (imageView6 != null) {
            imageView6.setOnClickListener(this);
        }
        ImageView imageView7 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
        if (imageView7 != null) {
            imageView7.setOnClickListener(this);
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.complete_container);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_try_pay);
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        ImageView imageView8 = (ImageView) _$_findCachedViewById(R$id.image_left_seek);
        if (imageView8 != null) {
            imageView8.setOnClickListener(this);
        }
        ImageView imageView9 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
        if (imageView9 != null) {
            imageView9.setOnClickListener(this);
        }
        ImageView imageView10 = (ImageView) _$_findCachedViewById(R$id.image_right_seek);
        if (imageView10 != null) {
            imageView10.setOnClickListener(this);
        }
    }

    public void onClick(View view) {
        PostList postList2;
        MediaPlayerControl mediaPlayerControl;
        String str = null;
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf != null && valueOf.intValue() == R.id.fullscreen) {
            changeFullScreem(2);
        } else if (valueOf != null && valueOf.intValue() == R.id.back) {
            changeFullScreem(1);
        } else if (valueOf != null && valueOf.intValue() == R.id.lock) {
            doLockUnlock();
        } else if ((valueOf != null && valueOf.intValue() == R.id.start_play) || ((valueOf != null && valueOf.intValue() == R.id.thumb) || (valueOf != null && valueOf.intValue() == R.id.image_play_pause))) {
            if (this.mMediaPlayer != null) {
                doPauseResume();
            }
        } else if ((valueOf != null && valueOf.intValue() == R.id.iv_replay) || (valueOf != null && valueOf.intValue() == R.id.iv_refresh)) {
            MediaPlayerControl mediaPlayerControl2 = this.mMediaPlayer;
            if (mediaPlayerControl2 != null) {
                mediaPlayerControl2.replay(true);
            }
        } else if (valueOf != null && valueOf.intValue() == R.id.iv_compelte_back) {
            doStartStopFullScreen(1);
        } else if (valueOf != null && valueOf.intValue() == R.id.iv_menu) {
            Functions<Unit> function0 = this.clickMenu;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (valueOf != null && valueOf.intValue() == R.id.complete_container) {
            if (this.mCurrentPlayState == 5 && (mediaPlayerControl = this.mMediaPlayer) != null) {
                mediaPlayerControl.replay(true);
            }
        } else if (valueOf != null && valueOf.intValue() == R.id.text_try_pay) {
            MediaPlayerControl mediaPlayerControl3 = this.mMediaPlayer;
            if (mediaPlayerControl3 != null) {
                mediaPlayerControl3.pause();
            }
            PostUtils postUtils = PostUtils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            PostList postList3 = this.postList;
            String valueOf2 = postList3 != null ? String.valueOf(postList3.getPrice()) : null;
            PostList postList4 = this.postList;
            if (postList4 != null) {
                str = String.valueOf(postList4.getId());
            }
            PostList postList5 = this.postList;
            postUtils.showImageNeedPayDialog(context, valueOf2, str, (postList5 == null || postList5.getSubscribeSwitch() != 1 || (postList2 = this.postList) == null) ? 0 : postList2.getMemberId(), new CinemaVideoController$onClick$1(this), CinemaVideoController$onClick$2.INSTANCE);
        } else {
            long j = 0;
            if (valueOf != null && valueOf.intValue() == R.id.image_left_seek) {
                MediaPlayerControl mediaPlayerControl4 = this.mMediaPlayer;
                long currentPosition = (mediaPlayerControl4 != null ? mediaPlayerControl4.getCurrentPosition() : 0) - ((long) 15000);
                if (currentPosition < 0) {
                    currentPosition = 0;
                }
                MediaPlayerControl mediaPlayerControl5 = this.mMediaPlayer;
                if (mediaPlayerControl5 != null) {
                    mediaPlayerControl5.seekTo(currentPosition);
                }
            } else if ((valueOf == null || valueOf.intValue() != R.id.image_play_pause) && valueOf != null && valueOf.intValue() == R.id.image_right_seek) {
                MediaPlayerControl mediaPlayerControl6 = this.mMediaPlayer;
                if (mediaPlayerControl6 != null) {
                    j = mediaPlayerControl6.getCurrentPosition();
                }
                long j2 = j + ((long) 15000);
                MediaPlayerControl mediaPlayerControl7 = this.mMediaPlayer;
                if (mediaPlayerControl7 != null) {
                    mediaPlayerControl7.seekTo(j2);
                }
            }
        }
    }

    private final void doStartStopFullScreen(int i) {
        if (i == 1) {
            Activity scanForActivity = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity, "WindowUtil.scanForActivity(activity)");
            if (scanForActivity.getRequestedOrientation() == 0) {
                this.isFull = true;
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.fullscreen);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "fullscreen");
                imageView.setSelected(false);
                Activity scanForActivity2 = WindowUtil.scanForActivity(this.activity);
                Intrinsics.checkExpressionValueIsNotNull(scanForActivity2, "WindowUtil.scanForActivity(activity)");
                scanForActivity2.setRequestedOrientation(1);
                return;
            }
            Activity scanForActivity3 = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity3, "WindowUtil.scanForActivity(activity)");
            if (1 == scanForActivity3.getRequestedOrientation()) {
                BaseVideoController.FullScreamCallBack fullScreamCallBack = this.fullScreamCallBack;
                if (fullScreamCallBack != null) {
                    fullScreamCallBack.fullCallBack(false);
                }
                this.mMediaPlayer.stopFullScreen();
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.fullscreen);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "fullscreen");
                imageView2.setSelected(false);
                this.isFull = false;
                PostUtils.INSTANCE.deleteBackObserver(this.backObserver);
                this.backObserver = null;
                ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        registerBackPressed();
        BaseVideoController.FullScreamCallBack fullScreamCallBack2 = this.fullScreamCallBack;
        if (fullScreamCallBack2 != null) {
            fullScreamCallBack2.fullCallBack(true);
        }
        this.mMediaPlayer.startFullScreen();
        if (this.isFull) {
            this.isFull = false;
            ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.fullscreen);
            Intrinsics.checkExpressionValueIsNotNull(imageView4, "fullscreen");
            imageView4.setSelected(true);
            Activity scanForActivity4 = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity4, "WindowUtil.scanForActivity(activity)");
            scanForActivity4.setRequestedOrientation(0);
            return;
        }
        this.isFull = true;
        ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.fullscreen);
        Intrinsics.checkExpressionValueIsNotNull(imageView5, "fullscreen");
        imageView5.setSelected(false);
        Activity scanForActivity5 = WindowUtil.scanForActivity(this.activity);
        Intrinsics.checkExpressionValueIsNotNull(scanForActivity5, "WindowUtil.scanForActivity(activity)");
        scanForActivity5.setRequestedOrientation(1);
    }

    public final void changeFullScreem(int i) {
        if (i == 1) {
            Activity scanForActivity = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity, "WindowUtil.scanForActivity(activity)");
            if (scanForActivity.getRequestedOrientation() == 0) {
                this.isFull = true;
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.fullscreen);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "fullscreen");
                imageView.setSelected(false);
                Activity scanForActivity2 = WindowUtil.scanForActivity(this.activity);
                Intrinsics.checkExpressionValueIsNotNull(scanForActivity2, "WindowUtil.scanForActivity(activity)");
                scanForActivity2.setRequestedOrientation(1);
                return;
            }
            Activity scanForActivity3 = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity3, "WindowUtil.scanForActivity(activity)");
            if (1 == scanForActivity3.getRequestedOrientation()) {
                BaseVideoController.FullScreamCallBack fullScreamCallBack = this.fullScreamCallBack;
                if (fullScreamCallBack != null) {
                    fullScreamCallBack.fullCallBack(false);
                }
                this.mMediaPlayer.stopFullScreen();
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.fullscreen);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "fullscreen");
                imageView2.setSelected(false);
                this.isFull = false;
                this.backObserver = null;
                ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        registerBackPressed();
        BaseVideoController.FullScreamCallBack fullScreamCallBack2 = this.fullScreamCallBack;
        if (fullScreamCallBack2 != null) {
            fullScreamCallBack2.fullCallBack(true);
        }
        this.mMediaPlayer.startFullScreen();
        if (this.isFull) {
            this.isFull = false;
            ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.fullscreen);
            Intrinsics.checkExpressionValueIsNotNull(imageView4, "fullscreen");
            imageView4.setSelected(true);
            Activity scanForActivity4 = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity4, "WindowUtil.scanForActivity(activity)");
            scanForActivity4.setRequestedOrientation(1);
            return;
        }
        this.isFull = true;
        ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.fullscreen);
        Intrinsics.checkExpressionValueIsNotNull(imageView5, "fullscreen");
        imageView5.setSelected(false);
        Activity scanForActivity5 = WindowUtil.scanForActivity(this.activity);
        Intrinsics.checkExpressionValueIsNotNull(scanForActivity5, "WindowUtil.scanForActivity(activity)");
        scanForActivity5.setRequestedOrientation(0);
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public void setPlayerState(int i) {
        super.setPlayerState(i);
        if (i == 10) {
            LogUtil.m2060i("PLAYER_NORMAL");
            if (!this.mIsLocked) {
                setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.mIsGestureEnabled = false;
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.fullscreen);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "fullscreen");
                imageView.setSelected(false);
                ((ImageView) _$_findCachedViewById(R$id.back)).setVisibility(8);
                ((ImageView) _$_findCachedViewById(R$id.lock)).setVisibility(8);
                ((MarqueeTextView) _$_findCachedViewById(R$id.title)).setVisibility(4);
                ((TextView) _$_findCachedViewById(R$id.sys_time)).setVisibility(8);
                ((LinearLayout) _$_findCachedViewById(R$id.top_container)).setVisibility(8);
            }
        } else if (i == 11) {
            LogUtil.m2060i("PLAYER_FULL_SCREEN");
            if (!this.mIsLocked) {
                this.mIsGestureEnabled = true;
                ((ImageView) _$_findCachedViewById(R$id.back)).setVisibility(0);
                ((MarqueeTextView) _$_findCachedViewById(R$id.title)).setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.sys_time)).setVisibility(8);
                if (this.mShowing) {
                    ((ImageView) _$_findCachedViewById(R$id.lock)).setVisibility(0);
                    ((LinearLayout) _$_findCachedViewById(R$id.top_container)).setVisibility(0);
                    return;
                }
                ((ImageView) _$_findCachedViewById(R$id.lock)).setVisibility(8);
            }
        }
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController, com.one.tomato.utils.BaseToTVideoController
    public void setPlayState(int i) {
        RelativeLayout relativeLayout;
        super.setPlayState(i);
        switch (i) {
            case -1:
                MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
                Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl, "mMediaPlayer");
                long currentPosition = mediaPlayerControl.getCurrentPosition();
                MediaPlayerControl mediaPlayerControl2 = this.mMediaPlayer;
                Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl2, "mMediaPlayer");
                if (currentPosition == mediaPlayerControl2.getDuration()) {
                    setPlayState(5);
                    setKeepScreenOn(false);
                    MediaPlayerControl mediaPlayerControl3 = this.mMediaPlayer;
                    if (mediaPlayerControl3 != null) {
                        ((BaseIjkVideoView) mediaPlayerControl3).onPlayStopped();
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.dueeeke.videoplayer.player.BaseIjkVideoView");
                }
                LogUtil.m2060i("STATE_ERROR");
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "start_play");
                imageView.setVisibility(8);
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout, "bottom_container");
                linearLayout.setVisibility(8);
                ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R$id.loading);
                Intrinsics.checkExpressionValueIsNotNull(progressBar, "loading");
                progressBar.setVisibility(8);
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.thumb);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "thumb");
                imageView2.setVisibility(8);
                ((ProgressBar) _$_findCachedViewById(R$id.bottom_progress)).setVisibility(8);
                ((LinearLayout) _$_findCachedViewById(R$id.top_container)).setVisibility(8);
                ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
                if (imageView3 != null) {
                    imageView3.setSelected(false);
                }
                DomainRequest.getInstance().switchDomainUrlByType("ttViewVideoNew");
                RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_rate);
                if (relativeLayout2 != null && relativeLayout2.getVisibility() == 0 && (relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_rate)) != null) {
                    relativeLayout.setVisibility(8);
                    return;
                }
                return;
            case 0:
                LogUtil.m2060i("STATE_IDLE");
                hide();
                this.mIsLocked = false;
                ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.lock);
                Intrinsics.checkExpressionValueIsNotNull(imageView4, "lock");
                imageView4.setSelected(false);
                MediaPlayerControl mediaPlayerControl4 = this.mMediaPlayer;
                if (mediaPlayerControl4 != null) {
                    mediaPlayerControl4.setLock(false);
                }
                ProgressBar progressBar2 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                Intrinsics.checkExpressionValueIsNotNull(progressBar2, "bottom_progress");
                progressBar2.setProgress(0);
                ProgressBar progressBar3 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                Intrinsics.checkExpressionValueIsNotNull(progressBar3, "bottom_progress");
                progressBar3.setSecondaryProgress(0);
                SeekBar seekBar = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                Intrinsics.checkExpressionValueIsNotNull(seekBar, "seekBar");
                seekBar.setProgress(0);
                SeekBar seekBar2 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                Intrinsics.checkExpressionValueIsNotNull(seekBar2, "seekBar");
                seekBar2.setSecondaryProgress(0);
                LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.complete_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "complete_container");
                linearLayout2.setVisibility(8);
                ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
                Intrinsics.checkExpressionValueIsNotNull(imageView5, "iv_compelte_back");
                imageView5.setVisibility(8);
                ProgressBar progressBar4 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                Intrinsics.checkExpressionValueIsNotNull(progressBar4, "bottom_progress");
                progressBar4.setVisibility(8);
                ProgressBar progressBar5 = (ProgressBar) _$_findCachedViewById(R$id.loading);
                Intrinsics.checkExpressionValueIsNotNull(progressBar5, "loading");
                progressBar5.setVisibility(8);
                ImageView imageView6 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView6, "start_play");
                imageView6.setSelected(false);
                ImageView imageView7 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView7, "start_play");
                imageView7.setVisibility(0);
                ImageView imageView8 = (ImageView) _$_findCachedViewById(R$id.thumb);
                Intrinsics.checkExpressionValueIsNotNull(imageView8, "thumb");
                imageView8.setVisibility(0);
                ImageView imageView9 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
                if (imageView9 != null) {
                    imageView9.setSelected(false);
                    return;
                }
                return;
            case 1:
                LogUtil.m2060i("STATE_PREPARING");
                ((LinearLayout) _$_findCachedViewById(R$id.complete_container)).setVisibility(8);
                ImageView imageView10 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
                Intrinsics.checkExpressionValueIsNotNull(imageView10, "iv_compelte_back");
                imageView10.setVisibility(8);
                ((ImageView) _$_findCachedViewById(R$id.start_play)).setVisibility(8);
                LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout3, "bottom_container");
                linearLayout3.setVisibility(8);
                ((ProgressBar) _$_findCachedViewById(R$id.loading)).setVisibility(0);
                ImageView imageView11 = (ImageView) _$_findCachedViewById(R$id.thumb);
                Intrinsics.checkExpressionValueIsNotNull(imageView11, "thumb");
                imageView11.setVisibility(8);
                return;
            case 2:
                LogUtil.m2060i("STATE_PREPARED");
                if (!this.mIsLive) {
                    ProgressBar progressBar6 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                    Intrinsics.checkExpressionValueIsNotNull(progressBar6, "bottom_progress");
                    progressBar6.setVisibility(0);
                }
                ImageView imageView12 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView12, "start_play");
                imageView12.setVisibility(8);
                LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout4, "bottom_container");
                linearLayout4.setVisibility(8);
                ImageView imageView13 = (ImageView) _$_findCachedViewById(R$id.thumb);
                Intrinsics.checkExpressionValueIsNotNull(imageView13, "thumb");
                imageView13.setVisibility(8);
                return;
            case 3:
                postDelayed(new CinemaVideoController$setPlayState$1(this), 100);
                return;
            case 4:
                LogUtil.m2060i("STATE_PAUSED");
                ImageView imageView14 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView14, "start_play");
                imageView14.setSelected(false);
                ImageView imageView15 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView15, "start_play");
                imageView15.setVisibility(0);
                LinearLayout linearLayout5 = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout5, "bottom_container");
                linearLayout5.setVisibility(0);
                ImageView imageView16 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
                if (imageView16 != null) {
                    imageView16.setSelected(false);
                    return;
                }
                return;
            case 5:
                LogUtil.m2060i("STATE_PLAYBACK_COMPLETED");
                hide();
                removeCallbacks(this.mShowProgress);
                ProgressBar progressBar7 = (ProgressBar) _$_findCachedViewById(R$id.loading);
                Intrinsics.checkExpressionValueIsNotNull(progressBar7, "loading");
                progressBar7.setVisibility(8);
                ImageView imageView17 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView17, "start_play");
                imageView17.setVisibility(8);
                LinearLayout linearLayout6 = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout6, "bottom_container");
                linearLayout6.setVisibility(8);
                ImageView imageView18 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
                if (imageView18 != null) {
                    imageView18.setSelected(false);
                }
                ImageView imageView19 = (ImageView) _$_findCachedViewById(R$id.thumb);
                Intrinsics.checkExpressionValueIsNotNull(imageView19, "thumb");
                imageView19.setVisibility(8);
                LinearLayout linearLayout7 = (LinearLayout) _$_findCachedViewById(R$id.complete_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout7, "complete_container");
                linearLayout7.setVisibility(0);
                MediaPlayerControl mediaPlayerControl5 = this.mMediaPlayer;
                if (mediaPlayerControl5 == null || !mediaPlayerControl5.isFullScreen()) {
                    ImageView imageView20 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
                    Intrinsics.checkExpressionValueIsNotNull(imageView20, "iv_compelte_back");
                    imageView20.setVisibility(8);
                } else {
                    ImageView imageView21 = (ImageView) _$_findCachedViewById(R$id.iv_compelte_back);
                    Intrinsics.checkExpressionValueIsNotNull(imageView21, "iv_compelte_back");
                    imageView21.setVisibility(0);
                }
                ((ProgressBar) _$_findCachedViewById(R$id.bottom_progress)).setProgress(0);
                ProgressBar progressBar8 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                Intrinsics.checkExpressionValueIsNotNull(progressBar8, "bottom_progress");
                progressBar8.setSecondaryProgress(0);
                this.mIsLocked = false;
                MediaPlayerControl mediaPlayerControl6 = this.mMediaPlayer;
                if (mediaPlayerControl6 != null) {
                    mediaPlayerControl6.setLock(false);
                    return;
                }
                return;
            case 6:
                LogUtil.m2060i("STATE_BUFFERING");
                ImageView imageView22 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView22, "start_play");
                imageView22.setVisibility(8);
                LinearLayout linearLayout8 = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout8, "bottom_container");
                linearLayout8.setVisibility(8);
                ((ProgressBar) _$_findCachedViewById(R$id.loading)).setVisibility(0);
                ((ImageView) _$_findCachedViewById(R$id.thumb)).setVisibility(8);
                ImageView imageView23 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView23, "start_play");
                MediaPlayerControl mediaPlayerControl7 = this.mMediaPlayer;
                Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl7, "mMediaPlayer");
                imageView23.setSelected(mediaPlayerControl7.isPlaying());
                ImageView imageView24 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
                if (imageView24 != null) {
                    MediaPlayerControl mediaPlayerControl8 = this.mMediaPlayer;
                    Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl8, "mMediaPlayer");
                    imageView24.setSelected(mediaPlayerControl8.isPlaying());
                    return;
                }
                return;
            case 7:
                LogUtil.m2060i("STATE_BUFFERED");
                ProgressBar progressBar9 = (ProgressBar) _$_findCachedViewById(R$id.loading);
                Intrinsics.checkExpressionValueIsNotNull(progressBar9, "loading");
                progressBar9.setVisibility(8);
                ((ImageView) _$_findCachedViewById(R$id.start_play)).setVisibility(8);
                LinearLayout linearLayout9 = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout9, "bottom_container");
                linearLayout9.setVisibility(8);
                ((ImageView) _$_findCachedViewById(R$id.thumb)).setVisibility(8);
                ImageView imageView25 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView25, "start_play");
                MediaPlayerControl mediaPlayerControl9 = this.mMediaPlayer;
                Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl9, "mMediaPlayer");
                imageView25.setSelected(mediaPlayerControl9.isPlaying());
                ImageView imageView26 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
                if (imageView26 != null) {
                    MediaPlayerControl mediaPlayerControl10 = this.mMediaPlayer;
                    Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl10, "mMediaPlayer");
                    imageView26.setSelected(mediaPlayerControl10.isPlaying());
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: protected */
    public final void doLockUnlock() {
        if (this.mIsLocked) {
            this.mIsLocked = false;
            this.mShowing = false;
            this.mIsGestureEnabled = true;
            show();
            ImageView imageView = (ImageView) _$_findCachedViewById(R$id.lock);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "lock");
            imageView.setSelected(false);
            Toast.makeText(getContext(), (int) R.string.dkplayer_unlocked, 0).show();
        } else {
            hide();
            this.mIsLocked = true;
            this.mIsGestureEnabled = false;
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.lock);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "lock");
            imageView2.setSelected(true);
            Toast.makeText(getContext(), (int) R.string.dkplayer_locked, 0).show();
        }
        MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
        if (mediaPlayerControl != null) {
            mediaPlayerControl.setLock(this.mIsLocked);
        }
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
            long duration = mediaPlayerControl != null ? mediaPlayerControl.getDuration() : 0;
            long max = (((long) i) * duration) / ((long) (seekBar != null ? seekBar.getMax() : 0));
            if (((TextView) _$_findCachedViewById(R$id.curr_time)) != null) {
                this.getCurrentPostion = (int) max;
            }
            TextView textView = (TextView) _$_findCachedViewById(R$id.curr_time);
            Intrinsics.checkExpressionValueIsNotNull(textView, "curr_time");
            textView.setText(stringForTime(this.getCurrentPostion));
            long j = max / ((long) 1000);
            Function3<? super Long, ? super Long, ? super Integer, Unit> function3 = this.onProgressListener;
            if (function3 != null) {
                function3.invoke(Long.valueOf(max), Long.valueOf(duration), Integer.valueOf((int) j));
            }
        }
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        this.mIsDragging = true;
        removeCallbacks(this.mShowProgress);
        removeCallbacks(this.mFadeOut);
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
        this.mMediaPlayer.seekTo(((mediaPlayerControl != null ? mediaPlayerControl.getDuration() : 0) * ((long) (seekBar != null ? seekBar.getProgress() : 0))) / ((long) (seekBar != null ? seekBar.getMax() : 0)));
        this.mIsDragging = false;
        post(this.mShowProgress);
        show();
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public void hide() {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_rate);
        if (!(relativeLayout2 == null || relativeLayout2.getVisibility() != 0 || (relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_rate)) == null)) {
            relativeLayout.setVisibility(8);
        }
        if (this.mShowing) {
            LogUtil.m2060i("hide");
            if (this.mMediaPlayer.isFullScreen()) {
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.lock);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "lock");
                imageView.setVisibility(8);
                if (!this.mIsLocked) {
                    hideAllViews();
                }
            } else {
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout, "bottom_container");
                linearLayout.setVisibility(8);
                ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).startAnimation(this.mHideAnim);
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "start_play");
                imageView2.setVisibility(8);
                ((ImageView) _$_findCachedViewById(R$id.start_play)).startAnimation(this.mHideAnim);
            }
            this.mShowing = false;
        }
    }

    private final void show(int i) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_rate);
        if (!(relativeLayout2 == null || relativeLayout2.getVisibility() != 0 || (relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_rate)) == null)) {
            relativeLayout.setVisibility(8);
        }
        if (((TextView) _$_findCachedViewById(R$id.sys_time)) != null) {
            ((TextView) _$_findCachedViewById(R$id.sys_time)).setText(getCurrentSystemTime());
        }
        if (!this.mShowing) {
            LogUtil.m2060i("show");
            MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
            Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl, "mMediaPlayer");
            if (mediaPlayerControl.isFullScreen()) {
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.lock);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "lock");
                imageView.setVisibility(0);
                if (!this.mIsLocked) {
                    showAllViews();
                }
            } else {
                ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).setVisibility(0);
                ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).startAnimation(this.mShowAnim);
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.start_play);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "start_play");
                imageView2.setVisibility(0);
                ((ImageView) _$_findCachedViewById(R$id.start_play)).startAnimation(this.mShowAnim);
            }
            this.mShowing = true;
        }
        removeCallbacks(this.mFadeOut);
        if (i != 0) {
            postDelayed(this.mFadeOut, (long) i);
        }
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public void show() {
        show(this.mDefaultTimeout);
    }

    private final void hideAllViews() {
        ((LinearLayout) _$_findCachedViewById(R$id.top_container)).setVisibility(8);
        ((LinearLayout) _$_findCachedViewById(R$id.top_container)).startAnimation(this.mHideAnim);
        ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).setVisibility(8);
        ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).startAnimation(this.mHideAnim);
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.start_play);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "start_play");
        imageView.setVisibility(8);
        ((ImageView) _$_findCachedViewById(R$id.start_play)).startAnimation(this.mHideAnim);
    }

    private final void showAllViews() {
        ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).setVisibility(0);
        ((LinearLayout) _$_findCachedViewById(R$id.bottom_container)).startAnimation(this.mShowAnim);
        ((LinearLayout) _$_findCachedViewById(R$id.top_container)).setVisibility(0);
        ((LinearLayout) _$_findCachedViewById(R$id.top_container)).startAnimation(this.mShowAnim);
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.start_play);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "start_play");
        imageView.setVisibility(0);
        ((ImageView) _$_findCachedViewById(R$id.start_play)).startAnimation(this.mShowAnim);
    }

    public final void setonProgressListener(Function3<? super Long, ? super Long, ? super Integer, Unit> function3) {
        this.onProgressListener = function3;
    }

    public final void setOnCallRateChange(Function2<? super Long, ? super String, Unit> function2) {
        this.onCallBackChooseRate = function2;
    }

    public final void payCompleteCallBack(Function1<? super PostList, Unit> function1) {
        this.payComplete = function1;
    }

    /* access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public int setProgress() {
        MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
        if (mediaPlayerControl == null || this.mIsDragging || this.mIsLive) {
            return 0;
        }
        Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl, "mMediaPlayer");
        long currentPosition = mediaPlayerControl.getCurrentPosition();
        MediaPlayerControl mediaPlayerControl2 = this.mMediaPlayer;
        Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl2, "mMediaPlayer");
        long duration = mediaPlayerControl2.getDuration();
        MediaPlayerControl mediaPlayerControl3 = this.mMediaPlayer;
        if (mediaPlayerControl3 != null) {
            if (((BaseIjkVideoView) mediaPlayerControl3).getCurrentPlayState() == 3) {
                Function3<? super Long, ? super Long, ? super Integer, Unit> function3 = this.onProgressListener;
            }
            if (((SeekBar) _$_findCachedViewById(R$id.seekBar)) != null) {
                if (duration > 0) {
                    SeekBar seekBar = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar, "seekBar");
                    seekBar.setEnabled(true);
                    SeekBar seekBar2 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar2, "seekBar");
                    int max = (int) (((((double) currentPosition) * 1.0d) / ((double) duration)) * ((double) seekBar2.getMax()));
                    SeekBar seekBar3 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar3, "seekBar");
                    seekBar3.setProgress(max);
                    ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                    Intrinsics.checkExpressionValueIsNotNull(progressBar, "bottom_progress");
                    progressBar.setProgress(max);
                } else {
                    SeekBar seekBar4 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar4, "seekBar");
                    seekBar4.setEnabled(false);
                }
                MediaPlayerControl mediaPlayerControl4 = this.mMediaPlayer;
                Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl4, "mMediaPlayer");
                int bufferedPercentage = mediaPlayerControl4.getBufferedPercentage();
                if (bufferedPercentage >= 95) {
                    SeekBar seekBar5 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar5, "seekBar");
                    SeekBar seekBar6 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar6, "seekBar");
                    seekBar5.setSecondaryProgress(seekBar6.getMax());
                    ProgressBar progressBar2 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                    Intrinsics.checkExpressionValueIsNotNull(progressBar2, "bottom_progress");
                    ProgressBar progressBar3 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                    Intrinsics.checkExpressionValueIsNotNull(progressBar3, "bottom_progress");
                    progressBar2.setSecondaryProgress(progressBar3.getMax());
                } else {
                    SeekBar seekBar7 = (SeekBar) _$_findCachedViewById(R$id.seekBar);
                    Intrinsics.checkExpressionValueIsNotNull(seekBar7, "seekBar");
                    int i = bufferedPercentage * 10;
                    seekBar7.setSecondaryProgress(i);
                    ProgressBar progressBar4 = (ProgressBar) _$_findCachedViewById(R$id.bottom_progress);
                    Intrinsics.checkExpressionValueIsNotNull(progressBar4, "bottom_progress");
                    progressBar4.setSecondaryProgress(i);
                }
            }
            if (((TextView) _$_findCachedViewById(R$id.total_time)) != null) {
                TextView textView = (TextView) _$_findCachedViewById(R$id.total_time);
                Intrinsics.checkExpressionValueIsNotNull(textView, "total_time");
                textView.setText(stringForTime((int) duration));
            }
            if (((TextView) _$_findCachedViewById(R$id.curr_time)) != null) {
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.curr_time);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "curr_time");
                textView2.setText(stringForTime((int) currentPosition));
            }
            long j = currentPosition / ((long) 1000);
            Function3<? super Long, ? super Long, ? super Integer, Unit> function32 = this.onProgressListener;
            if (function32 != null) {
                function32.invoke(Long.valueOf(currentPosition), Long.valueOf(duration), Integer.valueOf((int) j));
            }
            return (int) currentPosition;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.dueeeke.videoplayer.player.BaseIjkVideoView");
    }

    /* access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.controller.GestureVideoController
    public void slideToChangePosition(float f) {
        super.slideToChangePosition(f);
        if (this.mIsLive) {
            this.mNeedSeek = false;
        } else {
            super.slideToChangePosition(f);
        }
    }

    public final ImageView getThumb() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.thumb);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "thumb");
        return imageView;
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public boolean onBackPressed() {
        if (this.mIsLocked) {
            show();
            Toast.makeText(getContext(), (int) R.string.dkplayer_lock_tip, 0).show();
            return true;
        }
        MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
        Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl, "mMediaPlayer");
        if (!mediaPlayerControl.isFullScreen()) {
            return super.onBackPressed();
        }
        BaseVideoController.FullScreamCallBack fullScreamCallBack = this.fullScreamCallBack;
        if (fullScreamCallBack != null) {
            fullScreamCallBack.fullCallBack(false);
        }
        this.mMediaPlayer.stopFullScreen();
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.fullscreen);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "fullscreen");
        imageView.setSelected(false);
        Activity scanForActivity = WindowUtil.scanForActivity(this.activity);
        Intrinsics.checkExpressionValueIsNotNull(scanForActivity, "WindowUtil.scanForActivity(activity)");
        if (scanForActivity.getRequestedOrientation() == 0) {
            Activity scanForActivity2 = WindowUtil.scanForActivity(this.activity);
            Intrinsics.checkExpressionValueIsNotNull(scanForActivity2, "WindowUtil.scanForActivity(activity)");
            scanForActivity2.setRequestedOrientation(1);
        }
        return true;
    }

    private final void registerBackPressed() {
        if (this.backObserver == null) {
            this.backObserver = new CinemaVideoController$registerBackPressed$1(this);
            PostUtils.INSTANCE.addBackObserver(this.backObserver);
        }
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController
    public void showStatusView() {
        ToastUtil.showCenterToast(AppUtil.getString(R.string.post_video_play_mobile));
    }

    @Override // com.one.tomato.utils.BaseToTVideoController
    public Map<String, Object> getVideoErrorInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("postion", Integer.valueOf(this.getCurrentPostion));
        PostList postList2 = this.postList;
        hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, Integer.valueOf(postList2 != null ? postList2.getId() : 0));
        String str = this.videoPlayType;
        if (str == null) {
            str = "";
        }
        hashMap.put("type", str);
        return hashMap;
    }

    @Override // com.one.tomato.utils.BaseToTVideoController
    public boolean isReplay() {
        setPlayState(5);
        setKeepScreenOn(false);
        MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
        if (mediaPlayerControl != null) {
            ((BaseIjkVideoView) mediaPlayerControl).onPlayStopped();
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.dueeeke.videoplayer.player.BaseIjkVideoView");
    }

    private final void setVideoRate() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_rate);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        this.rateAdapter = new VideoRateAdapter(getContext(), (RecyclerView) _$_findCachedViewById(R$id.recycler_view_rate));
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_rate);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.rateAdapter);
        }
        VideoRateAdapter videoRateAdapter = this.rateAdapter;
        if (videoRateAdapter != null) {
            PostList postList2 = this.postList;
            videoRateAdapter.setNewData(postList2 != null ? postList2.getMovieResolutionVos() : null);
        }
        VideoRateAdapter videoRateAdapter2 = this.rateAdapter;
        if (videoRateAdapter2 != null) {
            videoRateAdapter2.setEnableLoadMore(false);
        }
        VideoRateAdapter videoRateAdapter3 = this.rateAdapter;
        if (videoRateAdapter3 != null) {
            videoRateAdapter3.setOnItemClickListener(new CinemaVideoController$setVideoRate$1(this));
        }
        showRate();
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_multi_rate);
        if (textView != null) {
            textView.setOnClickListener(new CinemaVideoController$setVideoRate$2(this));
        }
    }

    /* access modifiers changed from: private */
    public final void showRate() {
        TextView textView;
        VideoRateAdapter videoRateAdapter = this.rateAdapter;
        List<VideoRateBean> data = videoRateAdapter != null ? videoRateAdapter.getData() : null;
        if (!(data == null || data.isEmpty())) {
            for (VideoRateBean videoRateBean : data) {
                Intrinsics.checkExpressionValueIsNotNull(videoRateBean, "it");
                if (videoRateBean.isSelect() && (textView = (TextView) _$_findCachedViewById(R$id.tv_multi_rate)) != null) {
                    textView.setText(videoRateBean.getCodeRate());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void hideView() {
        hide();
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.start_play);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "start_play");
        imageView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.bottom_container);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "bottom_container");
        linearLayout.setVisibility(8);
        ((ProgressBar) _$_findCachedViewById(R$id.loading)).setVisibility(0);
        ((ImageView) _$_findCachedViewById(R$id.thumb)).setVisibility(8);
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.start_play);
        Intrinsics.checkExpressionValueIsNotNull(imageView2, "start_play");
        MediaPlayerControl mediaPlayerControl = this.mMediaPlayer;
        Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl, "mMediaPlayer");
        imageView2.setSelected(mediaPlayerControl.isPlaying());
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.image_play_pause);
        if (imageView3 != null) {
            MediaPlayerControl mediaPlayerControl2 = this.mMediaPlayer;
            Intrinsics.checkExpressionValueIsNotNull(mediaPlayerControl2, "mMediaPlayer");
            imageView3.setSelected(mediaPlayerControl2.isPlaying());
        }
    }
}
