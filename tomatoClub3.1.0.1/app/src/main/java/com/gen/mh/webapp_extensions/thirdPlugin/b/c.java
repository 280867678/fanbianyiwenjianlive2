package com.gen.mh.webapp_extensions.thirdPlugin.b;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public class c implements View.OnTouchListener {
    private static int i = 400;
    private int a = 0;
    private Handler b = new Handler();
    private b c;
    private Context d;
    private boolean e;
    private boolean f;
    private float g;
    private float h;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.a == 1) {
                if (!c.this.e && !c.this.f) {
                    c.this.c.a();
                }
            } else if (c.this.a == 2) {
                c.this.c.b();
            }
            c.this.b.removeCallbacksAndMessages(null);
            c.this.a = 0;
            c.this.e = false;
            c.this.f = false;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        void b();
    }

    public c(Context context, b bVar) {
        this.d = context;
        this.c = bVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.a++;
                this.b.postDelayed(new a(), i);
            } else if (action == 2) {
                if (Math.abs(this.g - motionEvent.getX()) >= ViewConfiguration.get(this.d).getScaledTouchSlop() || Math.abs(this.h - motionEvent.getY()) >= ViewConfiguration.get(this.d).getScaledTouchSlop()) {
                    this.e = true;
                } else {
                    this.e = false;
                }
                if (Math.abs(this.g - motionEvent.getX()) >= 20.0f || Math.abs(this.h - motionEvent.getY()) >= 20.0f) {
                    this.f = true;
                }
            }
            return false;
        }
        this.g = motionEvent.getX();
        this.h = motionEvent.getY();
        this.e = false;
        this.f = false;
        return false;
    }
}
