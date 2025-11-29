package com.uuzuche.lib_zxing.activity;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Vibrator;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.uuzuche.lib_zxing.C16551R;
import com.uuzuche.lib_zxing.activity.C16568a;
import com.uuzuche.lib_zxing.decoding.C16577e;
import com.uuzuche.lib_zxing.decoding.CaptureActivityHandler;
import com.uuzuche.lib_zxing.p434a.C16560d;
import com.uuzuche.lib_zxing.view.ViewfinderView;
import java.util.Vector;

/* loaded from: classes5.dex */
public class CaptureFragment extends Fragment implements SurfaceHolder.Callback {

    /* renamed from: j */
    private static final float f52029j = 0.1f;

    /* renamed from: q */
    private static final long f52030q = 200;
    @AbstractC0209ag

    /* renamed from: a */
    AbstractC16567a f52031a;

    /* renamed from: b */
    private CaptureActivityHandler f52032b;

    /* renamed from: c */
    private ViewfinderView f52033c;

    /* renamed from: d */
    private boolean f52034d;

    /* renamed from: e */
    private Vector<BarcodeFormat> f52035e;

    /* renamed from: f */
    private String f52036f;

    /* renamed from: g */
    private C16577e f52037g;

    /* renamed from: h */
    private MediaPlayer f52038h;

    /* renamed from: i */
    private boolean f52039i;

    /* renamed from: k */
    private boolean f52040k;

    /* renamed from: l */
    private SurfaceView f52041l;

    /* renamed from: m */
    private SurfaceHolder f52042m;

    /* renamed from: n */
    private C16568a.AbstractC16569a f52043n;

    /* renamed from: o */
    private Camera f52044o;

    /* renamed from: p */
    private TextView f52045p;

    /* renamed from: r */
    private final MediaPlayer.OnCompletionListener f52046r = new MediaPlayer.OnCompletionListener() { // from class: com.uuzuche.lib_zxing.activity.CaptureFragment.1
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.seekTo(0);
        }
    };

    /* renamed from: com.uuzuche.lib_zxing.activity.CaptureFragment$a */
    /* loaded from: classes5.dex */
    public interface AbstractC16567a {
        /* renamed from: a */
        void mo22341a(Exception exc);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        C16560d.m22382a(getActivity().getApplication());
        this.f52034d = false;
        this.f52037g = new C16577e(getActivity());
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        View view;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            int i = arguments.getInt(C16568a.f52052e);
            view = i != -1 ? layoutInflater.inflate(i, (ViewGroup) null) : null;
            str = arguments.getString(C16568a.f52053f, str);
        } else {
            view = null;
        }
        if (view == null) {
            view = layoutInflater.inflate(C16551R.C16555layout.fragment_capture, (ViewGroup) null);
        }
        this.f52033c = (ViewfinderView) view.findViewById(C16551R.C16554id.viewfinder_view);
        this.f52041l = (SurfaceView) view.findViewById(C16551R.C16554id.preview_view);
        this.f52045p = (TextView) view.findViewById(C16551R.C16554id.tv_scan_hint);
        this.f52045p.setText(str);
        this.f52042m = this.f52041l.getHolder();
        return view;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f52034d) {
            m22349a(this.f52042m);
        } else {
            this.f52042m.addCallback(this);
            this.f52042m.setType(3);
        }
        this.f52035e = null;
        this.f52036f = null;
        this.f52039i = true;
        FragmentActivity activity = getActivity();
        getActivity();
        if (((AudioManager) activity.getSystemService("audio")).getRingerMode() != 2) {
            this.f52039i = false;
        }
        m22343d();
        this.f52040k = true;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        CaptureActivityHandler captureActivityHandler = this.f52032b;
        if (captureActivityHandler != null) {
            captureActivityHandler.m22329a();
            this.f52032b = null;
        }
        C16560d.m22383a().m22377b();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f52037g.m22321b();
    }

    /* renamed from: a */
    public void m22348a(C7107k kVar, Bitmap bitmap) {
        this.f52037g.m22322a();
        m22342e();
        if (kVar == null || TextUtils.isEmpty(kVar.m46555a())) {
            C16568a.AbstractC16569a aVar = this.f52043n;
            if (aVar != null) {
                aVar.mo22335a();
                return;
            }
            return;
        }
        C16568a.AbstractC16569a aVar2 = this.f52043n;
        if (aVar2 != null) {
            aVar2.mo22334a(bitmap, kVar.m46555a());
        }
    }

    /* renamed from: a */
    private void m22349a(SurfaceHolder surfaceHolder) {
        try {
            C16560d.m22383a().m22380a(surfaceHolder);
            this.f52044o = C16560d.m22383a().m22370h();
            AbstractC16567a aVar = this.f52031a;
            if (aVar != null) {
                aVar.mo22341a(null);
            }
            if (this.f52032b == null) {
                this.f52032b = new CaptureActivityHandler(this, this.f52035e, this.f52036f, this.f52033c);
            }
        } catch (Exception e) {
            AbstractC16567a aVar2 = this.f52031a;
            if (aVar2 != null) {
                aVar2.mo22341a(e);
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (!this.f52034d) {
            this.f52034d = true;
            m22349a(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f52034d = false;
        Camera camera = this.f52044o;
        if (camera != null && camera != null && C16560d.m22383a().m22369i()) {
            if (!C16560d.m22383a().m22368j()) {
                this.f52044o.setPreviewCallback(null);
            }
            this.f52044o.stopPreview();
            C16560d.m22383a().m22367k().m22351a(null, 0);
            C16560d.m22383a().m22366l().m22396a(null, 0);
            C16560d.m22383a().m22379a(false);
        }
    }

    /* renamed from: a */
    public Handler m22350a() {
        return this.f52032b;
    }

    /* renamed from: b */
    public void m22345b() {
        this.f52033c.m22319a();
    }

    /* renamed from: d */
    private void m22343d() {
        if (this.f52039i && this.f52038h == null) {
            getActivity().setVolumeControlStream(3);
            this.f52038h = new MediaPlayer();
            this.f52038h.setAudioStreamType(3);
            this.f52038h.setOnCompletionListener(this.f52046r);
        }
    }

    /* renamed from: e */
    private void m22342e() {
        if (this.f52039i) {
            MediaPlayer mediaPlayer = this.f52038h;
        }
        if (this.f52040k) {
            FragmentActivity activity = getActivity();
            getActivity();
            ((Vibrator) activity.getSystemService("vibrator")).vibrate(f52030q);
        }
    }

    /* renamed from: c */
    public C16568a.AbstractC16569a m22344c() {
        return this.f52043n;
    }

    /* renamed from: a */
    public void m22346a(C16568a.AbstractC16569a aVar) {
        this.f52043n = aVar;
    }

    /* renamed from: a */
    public void m22347a(AbstractC16567a aVar) {
        this.f52031a = aVar;
    }
}
