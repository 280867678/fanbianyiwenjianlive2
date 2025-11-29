package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.C5201R;

/* renamed from: com.gen.mh.webapp_extensions.views.player.h */
/* loaded from: classes4.dex */
public class C5674h extends AbstractView$OnClickListenerC5614a {

    /* renamed from: f */
    public static int f16460f = 1;

    /* renamed from: g */
    TextView f16461g;

    /* renamed from: h */
    TextView f16462h;

    /* renamed from: i */
    TextView f16463i;

    /* renamed from: j */
    TextView f16464j;

    /* renamed from: k */
    ImageView f16465k;

    /* renamed from: l */
    ImageView f16466l;

    /* renamed from: m */
    ImageView f16467m;

    /* renamed from: n */
    ImageView f16468n;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.h$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5676b extends AbstractC5667d {
        /* renamed from: a */
        void mo51665a(float f, float f2, String str);
    }

    public C5674h() {
    }

    public C5674h(Context context) {
        super(context);
    }

    /* renamed from: f */
    public static String m51666f() {
        return m51675a(f16460f).f16471c;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.web_sdk_video_speed_play;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16461g = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_speed_bit_one);
        this.f16462h = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_speed_bit_two);
        this.f16463i = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_speed_bit_three);
        this.f16464j = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_sdk_video_speed_bit_four);
        this.f16465k = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_speed_bit_one);
        this.f16466l = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_speed_bit_two);
        this.f16467m = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_speed_bit_three);
        this.f16468n = (ImageView) this.f16283c.findViewById(C5201R.C5204id.iv_sdk_video_speed_bit_four);
        this.f16461g.setOnClickListener(this);
        this.f16462h.setOnClickListener(this);
        this.f16463i.setOnClickListener(this);
        this.f16464j.setOnClickListener(this);
        m51674a(f16460f, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: d */
    public void mo51667d() {
        super.mo51667d();
        m51674a(f16460f, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5201R.C5204id.tv_sdk_video_speed_bit_one) {
            m51674a(1, true);
        } else if (id == C5201R.C5204id.tv_sdk_video_speed_bit_two) {
            m51674a(2, true);
        } else if (id == C5201R.C5204id.tv_sdk_video_speed_bit_three) {
            m51674a(3, true);
        } else if (id == C5201R.C5204id.tv_sdk_video_speed_bit_four) {
            m51674a(4, true);
        }
    }

    /* renamed from: a */
    public void m51674a(int i, boolean z) {
        m51672a(this.f16461g);
        m51672a(this.f16462h);
        m51672a(this.f16463i);
        m51672a(this.f16464j);
        m51673a(this.f16465k);
        m51673a(this.f16466l);
        m51673a(this.f16467m);
        m51673a(this.f16468n);
        f16460f = i;
        C5675a a = m51675a(i);
        if (i == 1) {
            m51669b(this.f16461g);
            m51670b(this.f16465k);
        } else if (i == 2) {
            m51669b(this.f16462h);
            m51670b(this.f16466l);
        } else if (i == 3) {
            m51669b(this.f16463i);
            m51670b(this.f16467m);
        } else if (i == 4) {
            m51669b(this.f16464j);
            m51670b(this.f16468n);
        }
        if (a != null && z && this.f16284d != null && (this.f16284d instanceof AbstractC5676b)) {
            ((AbstractC5676b) this.f16284d).mo51665a(a.f16469a, a.f16470b, a.f16471c);
            Toast.makeText(this.f16283c.getContext(), a.f16473e, 0).show();
        }
    }

    /* renamed from: a */
    private void m51672a(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    /* renamed from: a */
    public void m51673a(ImageView imageView) {
        imageView.setVisibility(4);
    }

    /* renamed from: b */
    private void m51669b(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    /* renamed from: b */
    private void m51670b(ImageView imageView) {
        imageView.setVisibility(0);
    }

    /* renamed from: a */
    public static C5675a m51675a(int i) {
        if (i == 1) {
            return new C5675a(1.0f, 1.0f, "1.0倍", 1, "正在以正常速度播放");
        }
        if (i == 2) {
            return new C5675a(1.25f, 0.9f, "1.25倍", 2, "正在以1.25倍数播放");
        }
        if (i == 3) {
            return new C5675a(1.5f, 0.8f, "1.5倍", 3, "正在以1.5倍数播放");
        }
        if (i != 4) {
            return new C5675a(1.0f, 1.0f, "倍速", 1, "正在以正常速度播放");
        }
        return new C5675a(2.0f, 0.6f, "2.0倍", 4, "正在以2.0倍数播放");
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.player.h$a */
    /* loaded from: classes4.dex */
    public static class C5675a {

        /* renamed from: a */
        public float f16469a;

        /* renamed from: b */
        public float f16470b;

        /* renamed from: c */
        public String f16471c;

        /* renamed from: d */
        public int f16472d;

        /* renamed from: e */
        public String f16473e;

        public C5675a(float f, float f2, String str, int i, String str2) {
            this.f16469a = f;
            this.f16470b = f2;
            this.f16471c = str;
            this.f16473e = str2;
            this.f16472d = i;
        }
    }
}
