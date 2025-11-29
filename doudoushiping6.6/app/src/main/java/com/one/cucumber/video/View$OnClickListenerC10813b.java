package com.one.cucumber.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.one.cucumber.video.b */
/* loaded from: classes4.dex */
public class View$OnClickListenerC10813b extends PopupWindow implements Handler.Callback, View.OnClickListener {

    /* renamed from: a */
    private static final int f36835a = 50;

    /* renamed from: b */
    private static final int f36836b = 20;

    /* renamed from: c */
    private static final int f36837c = 100;

    /* renamed from: d */
    private static final int f36838d = 0;

    /* renamed from: e */
    private View f36839e;

    /* renamed from: f */
    private TextView f36840f;

    /* renamed from: g */
    private ProgressBar f36841g;

    /* renamed from: h */
    private ImageView f36842h;

    /* renamed from: i */
    private ImageView f36843i;

    /* renamed from: j */
    private ViewGroup f36844j;

    /* renamed from: k */
    private ViewGroup f36845k;

    /* renamed from: l */
    private ImageView f36846l;

    /* renamed from: m */
    private ProgressBar f36847m;

    /* renamed from: n */
    private TextView f36848n;

    /* renamed from: o */
    private final Context f36849o;

    /* renamed from: s */
    private AbstractC10817b f36853s;

    /* renamed from: u */
    private C10816a f36855u;

    /* renamed from: p */
    private int f36850p = 0;

    /* renamed from: q */
    private boolean f36851q = false;
    @SuppressLint({"HandlerLeak"})

    /* renamed from: r */
    private final Handler f36852r = new Handler() { // from class: com.one.cucumber.video.b.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            View$OnClickListenerC10813b.this.f36841g.setProgress(View$OnClickListenerC10813b.m35715a(View$OnClickListenerC10813b.this));
            if (View$OnClickListenerC10813b.this.f36850p < 20) {
                View$OnClickListenerC10813b.this.f36840f.setText(C8607R.string.gif_record_start_tip);
            } else if (View$OnClickListenerC10813b.this.f36850p <= 100) {
                View$OnClickListenerC10813b.this.f36840f.setText(C8607R.string.gif_record_finish_tip);
                if (View$OnClickListenerC10813b.this.f36850p == 20 && View$OnClickListenerC10813b.this.f36853s != null) {
                    View$OnClickListenerC10813b.this.f36853s.mo35693a();
                }
            }
            if (View$OnClickListenerC10813b.this.f36850p < 100) {
                View$OnClickListenerC10813b.this.f36852r.sendEmptyMessageDelayed(0, 50L);
            } else {
                View$OnClickListenerC10813b.this.m35707d();
            }
        }
    };

    /* renamed from: t */
    private final Timer f36854t = new Timer();

    /* renamed from: v */
    private int f36856v = 0;

    /* renamed from: com.one.cucumber.video.b$b */
    /* loaded from: classes4.dex */
    public interface AbstractC10817b {
        /* renamed from: a */
        void mo35693a();

        /* renamed from: a */
        void mo35692a(int i);

        /* renamed from: b */
        void mo35691b();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    /* renamed from: a */
    static /* synthetic */ int m35715a(View$OnClickListenerC10813b bVar) {
        int i = bVar.f36850p + 1;
        bVar.f36850p = i;
        return i;
    }

    /* renamed from: k */
    static /* synthetic */ int m35697k(View$OnClickListenerC10813b bVar) {
        int i = bVar.f36856v;
        bVar.f36856v = i + 1;
        return i;
    }

    public View$OnClickListenerC10813b(Context context) {
        super(context);
        this.f36849o = context;
        m35718a(context);
    }

    /* renamed from: a */
    public void m35718a(Context context) {
        View inflate = LinearLayout.inflate(context, C8607R.C8611layout.layout_gif_record_popup_window, null);
        setWidth(-1);
        setHeight(-1);
        setContentView(inflate);
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        m35716a(inflate);
        m35709c();
    }

    /* renamed from: a */
    private void m35716a(View view) {
        this.f36839e = view.findViewById(C8607R.C8610id.blank_zone);
        this.f36840f = (TextView) view.findViewById(C8607R.C8610id.tv_record_tip);
        this.f36841g = (ProgressBar) view.findViewById(C8607R.C8610id.progress_bar_time);
        this.f36841g.setMax(100);
        this.f36842h = (ImageView) view.findViewById(C8607R.C8610id.iv_share_gif);
        this.f36843i = (ImageView) view.findViewById(C8607R.C8610id.iv_gif_record);
        this.f36844j = (ViewGroup) view.findViewById(C8607R.C8610id.share_gif_zone);
        this.f36844j.setVisibility(8);
        this.f36845k = (ViewGroup) view.findViewById(C8607R.C8610id.gif_recording_zone);
        this.f36845k.setVisibility(8);
        this.f36846l = (ImageView) view.findViewById(C8607R.C8610id.iv_load_bg);
        this.f36847m = (ProgressBar) view.findViewById(C8607R.C8610id.progress_bar_mock_loading);
        this.f36848n = (TextView) view.findViewById(C8607R.C8610id.btn_share);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: c */
    private void m35709c() {
        this.f36839e.setOnClickListener(this);
        this.f36848n.setOnClickListener(this);
        this.f36843i.setClickable(true);
        this.f36843i.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.video.b.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    View$OnClickListenerC10813b.this.f36851q = false;
                    View$OnClickListenerC10813b.this.f36850p = 0;
                    View$OnClickListenerC10813b.this.f36841g.setProgress(View$OnClickListenerC10813b.this.f36850p);
                    View$OnClickListenerC10813b.this.f36840f.setText(C8607R.string.gif_record_start_tip);
                    View$OnClickListenerC10813b.this.f36840f.setVisibility(0);
                    View$OnClickListenerC10813b.this.f36852r.sendEmptyMessage(0);
                } else if ((action == 1 || action == 3) && !View$OnClickListenerC10813b.this.f36851q) {
                    View$OnClickListenerC10813b.this.m35707d();
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m35707d() {
        this.f36851q = true;
        this.f36852r.removeMessages(0);
        if (this.f36850p < 20) {
            this.f36843i.setEnabled(true);
            this.f36840f.setText(C8607R.string.gif_record_un_finish_tip);
            this.f36840f.setVisibility(0);
            this.f36850p = 0;
            this.f36841g.setProgress(this.f36850p);
            return;
        }
        this.f36843i.setEnabled(false);
        this.f36840f.setText("");
        this.f36840f.setVisibility(8);
        AbstractC10817b bVar = this.f36853s;
        if (bVar != null) {
            bVar.mo35692a((this.f36850p * 50) / 1000);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.blank_zone) {
            if (this.f36844j.getVisibility() == 0) {
                dismiss();
            }
        } else if (view.getId() == C8607R.C8610id.btn_share) {
            dismiss();
            AbstractC10817b bVar = this.f36853s;
            if (bVar != null) {
                bVar.mo35691b();
            }
        }
    }

    /* renamed from: a */
    public void m35712a(File file) {
        this.f36843i.setEnabled(false);
        m35703f();
        C8930b.m41343a(this.f36842h, file, (RequestOptions) null);
        this.f36844j.setVisibility(0);
        this.f36845k.setVisibility(8);
        this.f36841g.setProgress(0);
    }

    /* renamed from: a */
    public void m35719a() {
        this.f36843i.setEnabled(true);
        this.f36842h.setImageBitmap(null);
        this.f36844j.setVisibility(8);
        this.f36845k.setVisibility(8);
        this.f36850p = 0;
        this.f36841g.setProgress(this.f36850p);
        this.f36840f.setText(C8607R.string.gif_record_pre_tip);
        this.f36840f.setVisibility(0);
    }

    /* renamed from: a */
    public void m35717a(Bitmap bitmap) {
        if (bitmap != null) {
            C8930b.m41344a(this.f36846l, bitmap, (RequestOptions) null);
        }
        this.f36845k.setVisibility(0);
        this.f36856v = 0;
        this.f36847m.setProgress(this.f36856v);
        m35705e();
    }

    /* renamed from: b */
    public void m35711b() {
        this.f36845k.setVisibility(8);
    }

    public void setOnGifRecordListener(AbstractC10817b bVar) {
        this.f36853s = bVar;
    }

    /* renamed from: e */
    private void m35705e() {
        this.f36855u = new C10816a();
        this.f36854t.schedule(this.f36855u, 0L, 100L);
    }

    /* renamed from: f */
    private void m35703f() {
        C10816a aVar = this.f36855u;
        if (aVar != null) {
            aVar.cancel();
            this.f36855u = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.video.b$a */
    /* loaded from: classes4.dex */
    public class C10816a extends TimerTask {
        private C10816a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (View$OnClickListenerC10813b.this.f36856v >= 100) {
                cancel();
            } else if (View$OnClickListenerC10813b.this.f36847m != null) {
                View$OnClickListenerC10813b.this.f36847m.setProgress(View$OnClickListenerC10813b.m35697k(View$OnClickListenerC10813b.this));
            }
        }
    }
}
