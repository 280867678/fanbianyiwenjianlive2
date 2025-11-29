package com.kwad.components.ad.splashscreen.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.at;

/* loaded from: classes6.dex */
public class SkipView extends LinearLayout implements com.kwad.components.ad.splashscreen.widget.a {

    /* renamed from: b  reason: collision with root package name */
    private View f2462b;
    private TextView c;
    private TextView d;
    private a e;
    private Context h;

    /* renamed from: a  reason: collision with root package name */
    private final b f2461a = new b((byte) 0);
    private int f = -1;
    private boolean g = false;
    private Runnable i = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.SkipView.1
        @Override // java.lang.Runnable
        public final void run() {
            if (SkipView.this.g) {
                SkipView.this.postDelayed(this, 300L);
                return;
            }
            SkipView skipView = SkipView.this;
            skipView.a(skipView.f2461a);
            if (!SkipView.this.f2461a.b()) {
                SkipView.this.postDelayed(this, 1000L);
                b.a(SkipView.this.f2461a);
            } else if (SkipView.this.e == null) {
            } else {
                SkipView.this.e.b();
            }
        }
    };

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private String f2465a;

        /* renamed from: b  reason: collision with root package name */
        private String f2466b;
        private int c;
        private int d;
        private boolean e;
        private boolean f;

        private b() {
            this.f2465a = "跳过";
            this.f2466b = "";
            this.c = 5;
            this.d = 5;
            this.e = true;
            this.f = true;
        }

        /* synthetic */ b(byte b2) {
            this();
        }

        static /* synthetic */ int a(b bVar) {
            int i = bVar.d;
            bVar.d = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            return this.e && this.f;
        }

        public final String a() {
            StringBuilder sb;
            int i;
            int i2 = this.d;
            if (i2 < 0) {
                return this.f2466b;
            }
            if (i2 == 0) {
                sb = new StringBuilder();
                sb.append(this.f2466b);
                i = 1;
            } else {
                sb = new StringBuilder();
                sb.append(this.f2466b);
                i = this.d;
            }
            sb.append(i);
            return sb.toString();
        }

        public final void a(int i) {
            this.c = i;
            this.d = i;
        }

        public final void a(String str) {
            this.d = -1;
            this.f2466b = str;
        }

        public final boolean b() {
            return this.d <= 0;
        }
    }

    public SkipView(Context context) {
        super(context);
        a(context);
    }

    public SkipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public SkipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public SkipView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    private void a() {
        a(this.f2461a);
        post(this.i);
    }

    private void a(Context context) {
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.ksad_skip_view, this);
        this.h = context;
        this.c = (TextView) findViewById(R.id.ksad_skip_view_skip);
        this.d = (TextView) findViewById(R.id.ksad_skip_view_timer);
        this.f2462b = findViewById(R.id.ksad_skip_view_divider);
        setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.SkipView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (SkipView.this.e != null) {
                    SkipView.this.e.a();
                }
            }
        });
        setSkipBtnVisible(true);
        setTimerBtnVisible(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        int i = 0;
        if (this.c != null) {
            if (bVar.f2465a != null) {
                this.c.setText(bVar.f2465a);
            }
            this.c.setVisibility(this.f2461a.e ? 0 : 8);
        }
        String a2 = bVar.a();
        TextView textView = this.d;
        if (textView != null) {
            if (a2 != null) {
                textView.setText(a2);
            }
            this.d.setVisibility(this.f2461a.f ? 0 : 8);
        }
        if (this.f2462b == null) {
            return;
        }
        boolean c = this.f2461a.c();
        if (!c) {
            i = 8;
        }
        this.f2462b.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (!c) {
            layoutParams.width = -2;
            invalidate();
            return;
        }
        int i2 = this.f;
        if (i2 <= 0) {
            return;
        }
        layoutParams.width = i2;
        invalidate();
    }

    private static boolean a(SplashSkipViewModel splashSkipViewModel) {
        return splashSkipViewModel.needShowMiniWindow && com.kwad.components.ad.splashscreen.a.b.g() > 0 && !at.a(com.kwad.components.ad.splashscreen.a.b.c());
    }

    private void b() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(500L).start();
    }

    private void b(SplashSkipViewModel splashSkipViewModel, AdInfo adInfo) {
        setTimerBtnVisible(a(splashSkipViewModel) ? false : com.kwad.sdk.core.response.a.a.aQ(adInfo));
    }

    private void d() {
        this.g = true;
    }

    private void e() {
        this.g = false;
    }

    @Override // com.kwad.components.ad.splashscreen.widget.a
    public final int a(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = com.kwad.sdk.b.kwai.a.a(this.h, 35.0f);
        int width = getWidth();
        setLayoutParams(layoutParams);
        return width;
    }

    @Override // com.kwad.components.ad.splashscreen.widget.a
    public final void a(SplashSkipViewModel splashSkipViewModel, AdInfo adInfo) {
        String aF;
        setTimerPrefixText(com.kwad.components.ad.splashscreen.a.b.h());
        setTimerSecond(splashSkipViewModel.skipSecond);
        if (!com.kwad.sdk.core.response.a.a.W(adInfo)) {
            a();
        }
        if (!splashSkipViewModel.needShowMiniWindow || at.a(com.kwad.components.ad.splashscreen.a.b.c())) {
            aF = com.kwad.sdk.core.response.a.a.aF(adInfo);
        } else {
            aF = com.kwad.components.ad.splashscreen.a.b.c() + " " + com.kwad.components.ad.splashscreen.a.b.g();
        }
        setSkipText(aF);
        setVisibility(4);
        b(splashSkipViewModel, adInfo);
    }

    @Override // com.kwad.components.ad.splashscreen.widget.a
    public final void a(AdInfo adInfo) {
        if (!com.kwad.sdk.core.response.a.a.W(adInfo)) {
            d();
        }
    }

    public final void a(String str) {
        if (str == null) {
            return;
        }
        this.f2461a.a(str);
        a(this.f2461a);
    }

    @Override // com.kwad.components.ad.splashscreen.widget.a
    public final void b(AdInfo adInfo) {
        b();
        if (!com.kwad.sdk.core.response.a.a.W(adInfo)) {
            e();
        }
    }

    @Override // com.kwad.components.ad.splashscreen.widget.a
    public final void c() {
        if (getHandler() != null) {
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f = layoutParams.width;
    }

    @Override // com.kwad.components.ad.splashscreen.widget.a
    public void setOnViewListener(a aVar) {
        this.e = aVar;
    }

    public void setSkipBtnVisible(boolean z) {
        this.f2461a.e = z;
        a(this.f2461a);
    }

    public void setSkipText(String str) {
        this.f2461a.f2465a = str;
        a(this.f2461a);
    }

    public void setTimerBtnVisible(boolean z) {
        this.f2461a.f = z;
        a(this.f2461a);
    }

    public void setTimerPrefixText(String str) {
        this.f2461a.f2466b = str;
        a(this.f2461a);
    }

    public void setTimerSecond(int i) {
        this.f2461a.a(i);
        a(this.f2461a);
    }
}
