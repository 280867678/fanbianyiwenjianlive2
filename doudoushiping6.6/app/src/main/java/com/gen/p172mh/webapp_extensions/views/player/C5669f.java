package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.C5201R;

/* renamed from: com.gen.mh.webapp_extensions.views.player.f */
/* loaded from: classes4.dex */
public class C5669f extends AbstractView$OnClickListenerC5614a {

    /* renamed from: f */
    public static int f16445f = 1;

    /* renamed from: g */
    TextView f16446g;

    /* renamed from: h */
    TextView f16447h;

    /* renamed from: i */
    TextView f16448i;

    /* renamed from: j */
    TextView f16449j;

    /* renamed from: k */
    ImageView f16450k;

    /* renamed from: l */
    ImageView f16451l;

    /* renamed from: m */
    ImageView f16452m;

    /* renamed from: n */
    ImageView f16453n;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.f$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5671b extends AbstractC5667d {
        /* renamed from: a */
        void mo51679a(int i, int i2, String str);
    }

    public C5669f() {
    }

    public C5669f(Context context) {
        super(context);
    }

    /* renamed from: a */
    public static String m51685a(Context context) {
        return m51684a(context, f16445f).f16455b;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.web_sdk_video_scale_play;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16446g = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_scale_bit_one);
        this.f16447h = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_scale_bit_two);
        this.f16448i = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_scale_bit_three);
        this.f16449j = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_scale_bit_four);
        this.f16450k = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_scale_bit_one);
        this.f16451l = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_scale_bit_two);
        this.f16452m = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_scale_bit_three);
        this.f16453n = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_scale_bit_four);
        this.f16446g.setOnClickListener(this);
        this.f16447h.setOnClickListener(this);
        this.f16448i.setOnClickListener(this);
        this.f16449j.setOnClickListener(this);
        m51686a(f16445f, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: d */
    public void mo51667d() {
        super.mo51667d();
        m51686a(f16445f, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5201R.C5204id.tv_sdk_video_scale_bit_one) {
            m51686a(1, true);
        } else if (id == C5201R.C5204id.tv_sdk_video_scale_bit_two) {
            m51686a(2, true);
        } else if (id == C5201R.C5204id.tv_sdk_video_scale_bit_three) {
            m51686a(3, true);
        } else if (id == C5201R.C5204id.tv_sdk_video_scale_bit_four) {
            m51686a(4, true);
        }
    }

    /* renamed from: a */
    public void m51686a(int i, boolean z) {
        m51682a(this.f16446g);
        m51682a(this.f16447h);
        m51682a(this.f16448i);
        m51682a(this.f16449j);
        m51683a(this.f16450k);
        m51683a(this.f16451l);
        m51683a(this.f16452m);
        m51683a(this.f16453n);
        f16445f = i;
        C5670a a = m51684a(this.f16282b, i);
        if (i == 1) {
            m51680b(this.f16446g);
            m51681b(this.f16450k);
        } else if (i == 2) {
            m51680b(this.f16447h);
            m51681b(this.f16451l);
        } else if (i == 3) {
            m51680b(this.f16448i);
            m51681b(this.f16452m);
        } else if (i == 4) {
            m51680b(this.f16449j);
            m51681b(this.f16453n);
        }
        if (a != null && z && this.f16284d != null && (this.f16284d instanceof AbstractC5671b)) {
            ((AbstractC5671b) this.f16284d).mo51679a(a.f16454a, a.f16456c, a.f16455b);
            Toast.makeText(this.f16283c.getContext(), a.f16457d, 0).show();
        }
    }

    /* renamed from: a */
    private void m51682a(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    /* renamed from: a */
    public void m51683a(ImageView imageView) {
        imageView.setVisibility(4);
    }

    /* renamed from: b */
    private void m51680b(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    /* renamed from: b */
    private void m51681b(ImageView imageView) {
        imageView.setVisibility(0);
    }

    /* renamed from: a */
    public static C5670a m51684a(Context context, int i) {
        if (i == 1) {
            return new C5670a(0, context.getString(C5201R.string.no_scale), 1, context.getString(C5201R.string.no_scale));
        }
        if (i == 2) {
            return new C5670a(1, context.getString(C5201R.string.aspect_fit), 1, context.getString(C5201R.string.aspect_fit));
        }
        if (i == 3) {
            return new C5670a(-4, context.getString(C5201R.string.aspect_fill), 1, context.getString(C5201R.string.aspect_fill));
        }
        if (i != 4) {
            return new C5670a(0, context.getString(C5201R.string.no_scale), 1, context.getString(C5201R.string.no_scale));
        }
        return new C5670a(4, context.getString(C5201R.string.fill), 1, context.getString(C5201R.string.fill));
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.player.f$a */
    /* loaded from: classes4.dex */
    public static class C5670a {

        /* renamed from: a */
        public int f16454a;

        /* renamed from: b */
        public String f16455b;

        /* renamed from: c */
        public int f16456c;

        /* renamed from: d */
        public String f16457d;

        public C5670a(int i, String str, int i2, String str2) {
            this.f16454a = i;
            this.f16455b = str;
            this.f16456c = i2;
            this.f16457d = str2;
        }
    }
}
