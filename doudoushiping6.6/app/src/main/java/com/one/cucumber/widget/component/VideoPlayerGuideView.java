package com.one.cucumber.widget.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class VideoPlayerGuideView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    private ViewGroup f37739a;

    /* renamed from: b */
    private ViewGroup f37740b;

    /* renamed from: c */
    private ImageView f37741c;

    /* renamed from: d */
    private ImageView f37742d;

    /* renamed from: e */
    private GestureDetector f37743e;

    /* renamed from: f */
    private ClickArea f37744f = ClickArea.RIGHT;

    /* renamed from: g */
    private AbstractC11029b f37745g;

    /* loaded from: classes4.dex */
    public enum ClickArea {
        LEFT,
        RIGHT
    }

    /* renamed from: com.one.cucumber.widget.component.VideoPlayerGuideView$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11029b {
        /* renamed from: a */
        void mo34971a(ClickArea clickArea);
    }

    public VideoPlayerGuideView(Context context) {
        super(context);
        m34978b();
    }

    public VideoPlayerGuideView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34978b();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: b */
    private void m34978b() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_video_player_guide_view, (ViewGroup) this, true);
        this.f37743e = new GestureDetector(getContext(), new C11028a());
        this.f37739a = (ViewGroup) findViewById(C8607R.C8610id.first_guide_zone);
        this.f37739a.setVisibility(8);
        this.f37739a.setOnClickListener(this);
        this.f37740b = (ViewGroup) findViewById(C8607R.C8610id.second_guide_zone);
        this.f37740b.setVisibility(8);
        this.f37740b.setOnClickListener(this);
        this.f37741c = (ImageView) findViewById(C8607R.C8610id.iv_guide_back);
        this.f37741c.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.widget.component.VideoPlayerGuideView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                VideoPlayerGuideView.this.f37744f = ClickArea.LEFT;
                return VideoPlayerGuideView.this.f37743e.onTouchEvent(motionEvent);
            }
        });
        this.f37742d = (ImageView) findViewById(C8607R.C8610id.iv_guide_forward);
        this.f37742d.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.widget.component.VideoPlayerGuideView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                VideoPlayerGuideView.this.f37744f = ClickArea.RIGHT;
                return VideoPlayerGuideView.this.f37743e.onTouchEvent(motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.component.VideoPlayerGuideView$a */
    /* loaded from: classes4.dex */
    public class C11028a extends GestureDetector.SimpleOnGestureListener {
        private C11028a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            VideoPlayerGuideView.this.m34976c();
            if (VideoPlayerGuideView.this.f37745g != null) {
                VideoPlayerGuideView.this.f37745g.mo34971a(VideoPlayerGuideView.this.f37744f);
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            VideoPlayerGuideView.this.m34976c();
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != C8607R.C8610id.first_guide_zone && view.getId() == C8607R.C8610id.second_guide_zone) {
            m34976c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m34976c() {
        setVisibility(8);
    }

    /* renamed from: a */
    public void m34981a() {
        this.f37739a.setVisibility(0);
        this.f37740b.setVisibility(8);
        setVisibility(0);
        this.f37739a.postDelayed(new Runnable() { // from class: com.one.cucumber.widget.component.VideoPlayerGuideView.3
            @Override // java.lang.Runnable
            public void run() {
                if (VideoPlayerGuideView.this.f37739a != null) {
                    VideoPlayerGuideView.this.f37739a.setVisibility(8);
                }
                if (VideoPlayerGuideView.this.f37740b != null) {
                    VideoPlayerGuideView.this.f37740b.setVisibility(0);
                }
            }
        }, 3000L);
    }

    public void setOnGuideGestureListener(AbstractC11029b bVar) {
        this.f37745g = bVar;
    }
}
