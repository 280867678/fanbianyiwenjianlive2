package com.cjt2325.cameralibrary;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.VideoView;
import com.cjt2325.cameralibrary.C2948c;
import com.cjt2325.cameralibrary.CameraInterface;
import com.cjt2325.cameralibrary.p261a.CaptureListener;
import com.cjt2325.cameralibrary.p261a.ClickListener;
import com.cjt2325.cameralibrary.p261a.ErrorListener;
import com.cjt2325.cameralibrary.p261a.JCameraListener;
import com.cjt2325.cameralibrary.p261a.TypeListener;
import com.cjt2325.cameralibrary.p262b.CameraMachine;
import com.cjt2325.cameralibrary.p263c.FileUtil;
import com.cjt2325.cameralibrary.p263c.LogUtil;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.cjt2325.cameralibrary.p264d.CameraView;
import java.io.IOException;

/* loaded from: classes.dex */
public class JCameraView extends FrameLayout implements SurfaceHolder.Callback, CameraInterface.AbstractC2934a, CameraView {

    /* renamed from: A */
    private float f14417A;

    /* renamed from: B */
    private ErrorListener f14418B;

    /* renamed from: a */
    private CameraMachine f14419a;

    /* renamed from: b */
    private int f14420b;

    /* renamed from: c */
    private JCameraListener f14421c;

    /* renamed from: d */
    private ClickListener f14422d;

    /* renamed from: e */
    private ClickListener f14423e;

    /* renamed from: f */
    private Context f14424f;

    /* renamed from: g */
    private VideoView f14425g;

    /* renamed from: h */
    private ImageView f14426h;

    /* renamed from: i */
    private ImageView f14427i;

    /* renamed from: j */
    private ImageView f14428j;

    /* renamed from: k */
    private CaptureLayout f14429k;

    /* renamed from: l */
    private FoucsView f14430l;

    /* renamed from: m */
    private MediaPlayer f14431m;

    /* renamed from: n */
    private int f14432n;

    /* renamed from: o */
    private float f14433o;

    /* renamed from: p */
    private Bitmap f14434p;

    /* renamed from: q */
    private Bitmap f14435q;

    /* renamed from: r */
    private String f14436r;

    /* renamed from: s */
    private int f14437s;

    /* renamed from: t */
    private int f14438t;

    /* renamed from: u */
    private int f14439u;

    /* renamed from: v */
    private int f14440v;

    /* renamed from: w */
    private int f14441w;

    /* renamed from: x */
    private int f14442x;

    /* renamed from: y */
    private int f14443y;

    /* renamed from: z */
    private boolean f14444z;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    /* renamed from: a */
    static /* synthetic */ int m10391a(JCameraView jCameraView) {
        int i = jCameraView.f14420b;
        jCameraView.f14420b = i + 1;
        return i;
    }

    public JCameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public JCameraView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14420b = 35;
        this.f14433o = 0.0f;
        this.f14437s = 0;
        this.f14438t = 0;
        this.f14439u = 0;
        this.f14440v = 0;
        this.f14441w = 0;
        this.f14442x = 0;
        this.f14443y = 0;
        this.f14444z = true;
        this.f14417A = 0.0f;
        this.f14424f = context;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2948c.C2952d.JCameraView, i, 0);
        this.f14437s = obtainStyledAttributes.getDimensionPixelSize(C2948c.C2952d.JCameraView_iconSize, (int) TypedValue.applyDimension(2, 35.0f, getResources().getDisplayMetrics()));
        this.f14438t = obtainStyledAttributes.getDimensionPixelSize(C2948c.C2952d.JCameraView_iconMargin, (int) TypedValue.applyDimension(2, 15.0f, getResources().getDisplayMetrics()));
        this.f14439u = obtainStyledAttributes.getResourceId(C2948c.C2952d.JCameraView_iconSrc, C2948c.C2949a.ic_camera);
        this.f14440v = obtainStyledAttributes.getResourceId(C2948c.C2952d.JCameraView_iconLeft, 0);
        this.f14441w = obtainStyledAttributes.getResourceId(C2948c.C2952d.JCameraView_iconRight, 0);
        this.f14442x = obtainStyledAttributes.getInteger(C2948c.C2952d.JCameraView_duration_max, 10000);
        obtainStyledAttributes.recycle();
        m10379e();
        m10377f();
    }

    /* renamed from: e */
    private void m10379e() {
        this.f14432n = ScreenUtils.m10269b(this.f14424f);
        this.f14443y = (int) (this.f14432n / 16.0f);
        LogUtil.m10272a("zoom = " + this.f14443y);
        this.f14419a = new CameraMachine(getContext(), this, this);
    }

    /* renamed from: f */
    private void m10377f() {
        setWillNotDraw(false);
        View inflate = LayoutInflater.from(this.f14424f).inflate(C2948c.C2951c.camera_view, this);
        this.f14425g = (VideoView) inflate.findViewById(C2948c.C2950b.video_preview);
        this.f14426h = (ImageView) inflate.findViewById(C2948c.C2950b.image_photo);
        this.f14427i = (ImageView) inflate.findViewById(C2948c.C2950b.image_switch);
        this.f14427i.setImageResource(this.f14439u);
        this.f14428j = (ImageView) inflate.findViewById(C2948c.C2950b.image_flash);
        m10375g();
        this.f14428j.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.JCameraView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCameraView.m10391a(JCameraView.this);
                if (JCameraView.this.f14420b > 35) {
                    JCameraView.this.f14420b = 33;
                }
                JCameraView.this.m10375g();
            }
        });
        this.f14429k = (CaptureLayout) inflate.findViewById(C2948c.C2950b.capture_layout);
        this.f14429k.setDuration(this.f14442x);
        this.f14429k.m10402a(this.f14440v, this.f14441w);
        this.f14430l = (FoucsView) inflate.findViewById(C2948c.C2950b.fouce_view);
        this.f14425g.getHolder().addCallback(this);
        this.f14427i.setOnClickListener(new View.OnClickListener() { // from class: com.cjt2325.cameralibrary.JCameraView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCameraView.this.f14419a.mo10289b(JCameraView.this.f14425g.getHolder(), JCameraView.this.f14433o);
            }
        });
        this.f14429k.setCaptureLisenter(new CaptureListener() { // from class: com.cjt2325.cameralibrary.JCameraView.3
            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10366a() {
                JCameraView.this.f14427i.setVisibility(4);
                JCameraView.this.f14428j.setVisibility(4);
                JCameraView.this.f14419a.mo10297a();
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: b */
            public void mo10330b() {
                JCameraView.this.f14427i.setVisibility(4);
                JCameraView.this.f14428j.setVisibility(4);
                JCameraView.this.f14419a.mo10294a(JCameraView.this.f14425g.getHolder().getSurface(), JCameraView.this.f14433o);
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10331a(final long j, long j2) {
                JCameraView.this.f14429k.setTextWithAnimation(String.format("视频拍摄不能小于%s秒", Long.valueOf(j2 / 1000)));
                JCameraView.this.f14427i.setVisibility(0);
                JCameraView.this.f14428j.setVisibility(0);
                JCameraView.this.postDelayed(new Runnable() { // from class: com.cjt2325.cameralibrary.JCameraView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JCameraView.this.f14419a.mo10291a(true, j);
                    }
                }, 1500 - j);
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10332a(long j) {
                JCameraView.this.f14419a.mo10291a(false, j);
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: a */
            public void mo10333a(float f) {
                LogUtil.m10272a("recordZoom");
                JCameraView.this.f14419a.mo10295a(f, com.tencent.qcloud.tim.uikit.component.video.CameraInterface.TYPE_RECORDER);
            }

            @Override // com.cjt2325.cameralibrary.p261a.CaptureListener
            /* renamed from: c */
            public void mo10329c() {
                if (JCameraView.this.f14418B != null) {
                    JCameraView.this.f14418B.mo4746b();
                }
            }
        });
        this.f14429k.setTypeLisenter(new TypeListener() { // from class: com.cjt2325.cameralibrary.JCameraView.4
            @Override // com.cjt2325.cameralibrary.p261a.TypeListener
            /* renamed from: a */
            public void mo10328a() {
                JCameraView.this.f14419a.mo10288c(JCameraView.this.f14425g.getHolder(), JCameraView.this.f14433o);
            }

            @Override // com.cjt2325.cameralibrary.p261a.TypeListener
            /* renamed from: b */
            public void mo10327b() {
                JCameraView.this.f14419a.mo10290b();
            }
        });
        this.f14429k.setLeftClickListener(new ClickListener() { // from class: com.cjt2325.cameralibrary.JCameraView.5
            @Override // com.cjt2325.cameralibrary.p261a.ClickListener
            /* renamed from: a */
            public void mo4743a() {
                if (JCameraView.this.f14422d != null) {
                    JCameraView.this.f14422d.mo4743a();
                }
            }
        });
        this.f14429k.setRightClickListener(new ClickListener() { // from class: com.cjt2325.cameralibrary.JCameraView.6
            @Override // com.cjt2325.cameralibrary.p261a.ClickListener
            /* renamed from: a */
            public void mo4743a() {
                if (JCameraView.this.f14423e != null) {
                    JCameraView.this.f14423e.mo4743a();
                }
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float measuredWidth = this.f14425g.getMeasuredWidth();
        float measuredHeight = this.f14425g.getMeasuredHeight();
        if (this.f14433o == 0.0f) {
            this.f14433o = measuredHeight / measuredWidth;
        }
    }

    @Override // com.cjt2325.cameralibrary.CameraInterface.AbstractC2934a
    /* renamed from: a */
    public void mo10334a() {
        CameraInterface.m10364a().m10343b(this.f14425g.getHolder(), this.f14433o);
    }

    /* renamed from: b */
    public void m10387b() {
        LogUtil.m10272a("JCameraView onResume");
        mo10267a(4);
        CameraInterface.m10364a().m10359a(this.f14424f);
        CameraInterface.m10364a().m10355a(this.f14427i, this.f14428j);
        this.f14419a.mo10293a(this.f14425g.getHolder(), this.f14433o);
    }

    /* renamed from: c */
    public void m10384c() {
        LogUtil.m10272a("JCameraView onPause");
        m10381d();
        mo10267a(1);
        CameraInterface.m10364a().m10348a(false);
        CameraInterface.m10364a().m10344b(this.f14424f);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.cjt2325.cameralibrary.JCameraView$7] */
    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        LogUtil.m10272a("JCameraView SurfaceCreated");
        new Thread() { // from class: com.cjt2325.cameralibrary.JCameraView.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                CameraInterface.m10364a().m10354a(JCameraView.this);
            }
        }.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        LogUtil.m10272a("JCameraView SurfaceDestroyed");
        CameraInterface.m10364a().m10340c();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                if (motionEvent.getPointerCount() == 1) {
                    m10386b(motionEvent.getX(), motionEvent.getY());
                }
                if (motionEvent.getPointerCount() == 2) {
                    Log.i("CJT", "ACTION_DOWN = 2");
                    break;
                }
                break;
            case 1:
                this.f14444z = true;
                break;
            case 2:
                if (motionEvent.getPointerCount() == 1) {
                    this.f14444z = true;
                }
                if (motionEvent.getPointerCount() == 2) {
                    float x = motionEvent.getX(0);
                    float y = motionEvent.getY(0);
                    float sqrt = (float) Math.sqrt(Math.pow(x - motionEvent.getX(1), 2.0d) + Math.pow(y - motionEvent.getY(1), 2.0d));
                    if (this.f14444z) {
                        this.f14417A = sqrt;
                        this.f14444z = false;
                    }
                    float f = this.f14417A;
                    if (((int) (sqrt - f)) / this.f14443y != 0) {
                        this.f14444z = true;
                        this.f14419a.mo10295a(sqrt - f, com.tencent.qcloud.tim.uikit.component.video.CameraInterface.TYPE_CAPTURE);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* renamed from: b */
    private void m10386b(float f, float f2) {
        this.f14419a.mo10296a(f, f2, new CameraInterface.AbstractC2936c() { // from class: com.cjt2325.cameralibrary.JCameraView.8
            @Override // com.cjt2325.cameralibrary.CameraInterface.AbstractC2936c
            /* renamed from: a */
            public void mo10365a() {
                JCameraView.this.f14430l.setVisibility(4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m10383c(float f, float f2) {
        if (f > f2) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) ((f2 / f) * getWidth()));
            layoutParams.gravity = 17;
            this.f14425g.setLayoutParams(layoutParams);
        }
    }

    public void setSaveVideoPath(String str) {
        CameraInterface.m10364a().m10349a(str);
    }

    public void setJCameraLisenter(JCameraListener dVar) {
        this.f14421c = dVar;
    }

    public void setErrorLisenter(ErrorListener cVar) {
        this.f14418B = cVar;
        CameraInterface.m10364a().m10352a(cVar);
    }

    public void setFeatures(int i) {
        this.f14429k.setButtonFeatures(i);
    }

    public void setMediaQuality(int i) {
        CameraInterface.m10364a().m10361a(i);
    }

    @Override // com.cjt2325.cameralibrary.p264d.CameraView
    /* renamed from: a */
    public void mo10267a(int i) {
        switch (i) {
            case 1:
                this.f14426h.setVisibility(4);
                break;
            case 2:
                m10381d();
                FileUtil.m10273a(this.f14436r);
                this.f14425g.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f14419a.mo10293a(this.f14425g.getHolder(), this.f14433o);
                break;
            case 4:
                this.f14425g.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                break;
        }
        this.f14427i.setVisibility(0);
        this.f14428j.setVisibility(0);
        this.f14429k.m10398c();
    }

    @Override // com.cjt2325.cameralibrary.p264d.CameraView
    /* renamed from: b */
    public void mo10264b(int i) {
        switch (i) {
            case 1:
                this.f14426h.setVisibility(4);
                JCameraListener dVar = this.f14421c;
                if (dVar != null) {
                    dVar.mo4745a(this.f14434p);
                    break;
                }
                break;
            case 2:
                m10381d();
                this.f14425g.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f14419a.mo10293a(this.f14425g.getHolder(), this.f14433o);
                JCameraListener dVar2 = this.f14421c;
                if (dVar2 != null) {
                    dVar2.mo4744a(this.f14436r, this.f14435q);
                    break;
                }
                break;
        }
        this.f14429k.m10398c();
    }

    @Override // com.cjt2325.cameralibrary.p264d.CameraView
    /* renamed from: a */
    public void mo10265a(Bitmap bitmap, boolean z) {
        if (z) {
            this.f14426h.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            this.f14426h.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        this.f14434p = bitmap;
        this.f14426h.setImageBitmap(bitmap);
        this.f14426h.setVisibility(0);
        this.f14429k.m10396d();
        this.f14429k.m10400b();
    }

    @Override // com.cjt2325.cameralibrary.p264d.CameraView
    /* renamed from: a */
    public void mo10266a(Bitmap bitmap, final String str) {
        this.f14436r = str;
        this.f14435q = bitmap;
        new Thread(new Runnable() { // from class: com.cjt2325.cameralibrary.JCameraView.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (JCameraView.this.f14431m == null) {
                        JCameraView.this.f14431m = new MediaPlayer();
                    } else {
                        JCameraView.this.f14431m.reset();
                    }
                    JCameraView.this.f14431m.setDataSource(str);
                    JCameraView.this.f14431m.setSurface(JCameraView.this.f14425g.getHolder().getSurface());
                    JCameraView.this.f14431m.setVideoScalingMode(1);
                    JCameraView.this.f14431m.setAudioStreamType(3);
                    JCameraView.this.f14431m.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.cjt2325.cameralibrary.JCameraView.9.1
                        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                            JCameraView.this.m10383c(JCameraView.this.f14431m.getVideoWidth(), JCameraView.this.f14431m.getVideoHeight());
                        }
                    });
                    JCameraView.this.f14431m.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.cjt2325.cameralibrary.JCameraView.9.2
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            JCameraView.this.f14431m.start();
                        }
                    });
                    JCameraView.this.f14431m.setLooping(true);
                    JCameraView.this.f14431m.prepare();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /* renamed from: d */
    public void m10381d() {
        MediaPlayer mediaPlayer = this.f14431m;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.f14431m.stop();
            this.f14431m.release();
            this.f14431m = null;
        }
    }

    public void setTip(String str) {
        this.f14429k.setTip(str);
    }

    @Override // com.cjt2325.cameralibrary.p264d.CameraView
    /* renamed from: a */
    public boolean mo10268a(float f, float f2) {
        FoucsView foucsView;
        FoucsView foucsView2;
        if (f2 > this.f14429k.getTop()) {
            return false;
        }
        this.f14430l.setVisibility(0);
        if (f < this.f14430l.getWidth() / 2) {
            f = this.f14430l.getWidth() / 2;
        }
        if (f > this.f14432n - (this.f14430l.getWidth() / 2)) {
            f = this.f14432n - (this.f14430l.getWidth() / 2);
        }
        if (f2 < this.f14430l.getWidth() / 2) {
            f2 = this.f14430l.getWidth() / 2;
        }
        if (f2 > this.f14429k.getTop() - (this.f14430l.getWidth() / 2)) {
            f2 = this.f14429k.getTop() - (this.f14430l.getWidth() / 2);
        }
        this.f14430l.setX(f - (foucsView.getWidth() / 2));
        this.f14430l.setY(f2 - (foucsView2.getHeight() / 2));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f14430l, "scaleX", 1.0f, 0.6f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f14430l, "scaleY", 1.0f, 0.6f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f14430l, "alpha", 1.0f, 0.4f, 1.0f, 0.4f, 1.0f, 0.4f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).before(ofFloat3);
        animatorSet.setDuration(400L);
        animatorSet.start();
        return true;
    }

    public void setLeftClickListener(ClickListener bVar) {
        this.f14422d = bVar;
    }

    public void setRightClickListener(ClickListener bVar) {
        this.f14423e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m10375g() {
        switch (this.f14420b) {
            case 33:
                this.f14428j.setImageResource(C2948c.C2949a.ic_flash_auto);
                this.f14419a.mo10292a("auto");
                return;
            case 34:
                this.f14428j.setImageResource(C2948c.C2949a.ic_flash_on);
                this.f14419a.mo10292a("on");
                return;
            case 35:
                this.f14428j.setImageResource(C2948c.C2949a.ic_flash_off);
                this.f14419a.mo10292a("off");
                return;
            default:
                return;
        }
    }
}
