package com.kwad.components.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public class KsAutoCloseView extends LinearLayout implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    private static String f2982b = "%s秒后自动关闭";
    private TextView c;
    private ImageView d;
    private a e;

    /* renamed from: a  reason: collision with root package name */
    private int f2983a = 10;
    private boolean f = true;
    private boolean g = false;

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b();
    }

    public KsAutoCloseView(Context context) {
        super(context);
        a(context);
    }

    public KsAutoCloseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsAutoCloseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsAutoCloseView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_auto_close, this);
        this.c = (TextView) findViewById(R.id.ksad_auto_close_text);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_auto_close_btn);
        this.d = imageView;
        imageView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.c.setText(String.format(f2982b, Integer.valueOf(i)));
    }

    static /* synthetic */ int e(KsAutoCloseView ksAutoCloseView) {
        int i = ksAutoCloseView.f2983a;
        ksAutoCloseView.f2983a = i - 1;
        return i;
    }

    public final void a(int i) {
        if (i <= 0) {
            return;
        }
        this.f2983a = i;
        post(new Runnable() { // from class: com.kwad.components.core.widget.KsAutoCloseView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!KsAutoCloseView.this.f) {
                    return;
                }
                if (!KsAutoCloseView.this.g) {
                    if (KsAutoCloseView.this.f2983a == 0) {
                        if (KsAutoCloseView.this.e == null) {
                            return;
                        }
                        KsAutoCloseView.this.e.a();
                        return;
                    }
                    KsAutoCloseView ksAutoCloseView = KsAutoCloseView.this;
                    ksAutoCloseView.b(ksAutoCloseView.f2983a);
                    KsAutoCloseView.e(KsAutoCloseView.this);
                }
                KsAutoCloseView.this.postDelayed(this, 1000L);
            }
        });
    }

    public final void a(boolean z) {
        this.f = z;
        int i = z ? 0 : 8;
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.e != null && view.equals(this.d)) {
            this.e.b();
        }
    }

    public void setCountDownPaused(boolean z) {
        this.g = z;
    }

    public void setViewListener(a aVar) {
        this.e = aVar;
    }
}
