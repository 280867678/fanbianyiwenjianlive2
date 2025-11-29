package com.p262mh.webappStart.view;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: com.mh.webappStart.view.a */
/* loaded from: classes4.dex */
public class View$OnTouchListenerC8273a implements View.OnTouchListener {

    /* renamed from: a */
    private static int f26542a = 400;

    /* renamed from: b */
    private int f26543b = 0;

    /* renamed from: c */
    private Handler f26544c = new Handler();

    /* renamed from: d */
    private AbstractC8275a f26545d;

    /* renamed from: e */
    private Context f26546e;

    /* renamed from: f */
    private boolean f26547f;

    /* renamed from: g */
    private boolean f26548g;

    /* renamed from: h */
    private float f26549h;

    /* renamed from: i */
    private float f26550i;

    /* renamed from: com.mh.webappStart.view.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8275a {
        /* renamed from: a */
        void mo43264a();

        /* renamed from: b */
        void mo43263b();
    }

    public View$OnTouchListenerC8273a(Context context, AbstractC8275a aVar) {
        this.f26546e = context;
        this.f26545d = aVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f26549h = motionEvent.getX();
            this.f26550i = motionEvent.getY();
            this.f26547f = false;
            this.f26548g = false;
        } else if (action == 1) {
            this.f26543b++;
            this.f26544c.postDelayed(new Runnable() { // from class: com.mh.webappStart.view.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (View$OnTouchListenerC8273a.this.f26543b == 1) {
                        if (!View$OnTouchListenerC8273a.this.f26547f && !View$OnTouchListenerC8273a.this.f26548g) {
                            View$OnTouchListenerC8273a.this.f26545d.mo43264a();
                        }
                    } else if (View$OnTouchListenerC8273a.this.f26543b == 2) {
                        View$OnTouchListenerC8273a.this.f26545d.mo43263b();
                    }
                    View$OnTouchListenerC8273a.this.f26544c.removeCallbacksAndMessages(null);
                    View$OnTouchListenerC8273a.this.f26543b = 0;
                    View$OnTouchListenerC8273a.this.f26547f = false;
                    View$OnTouchListenerC8273a.this.f26548g = false;
                }
            }, f26542a);
        } else if (action == 2) {
            if (Math.abs(this.f26549h - motionEvent.getX()) >= ViewConfiguration.get(this.f26546e).getScaledTouchSlop() || Math.abs(this.f26550i - motionEvent.getY()) >= ViewConfiguration.get(this.f26546e).getScaledTouchSlop()) {
                this.f26547f = true;
            } else {
                this.f26547f = false;
            }
            if (Math.abs(this.f26549h - motionEvent.getX()) >= 20.0f || Math.abs(this.f26550i - motionEvent.getY()) >= 20.0f) {
                this.f26548g = true;
            } else {
                this.f26548g = false;
            }
        }
        return false;
    }
}
