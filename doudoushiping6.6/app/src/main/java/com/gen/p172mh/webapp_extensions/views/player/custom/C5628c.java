package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.player.AbstractC5667d;
import com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.c */
/* loaded from: classes4.dex */
public class C5628c extends AbstractView$OnClickListenerC5614a {

    /* renamed from: f */
    public static int f16322f = 2;

    /* renamed from: g */
    TextView f16323g;

    /* renamed from: h */
    TextView f16324h;

    /* renamed from: i */
    TextView f16325i;

    /* renamed from: j */
    TextView f16326j;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.c$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5630b extends AbstractC5667d {
        /* renamed from: a */
        void mo51709a(float f, float f2, String str, int i);
    }

    public C5628c() {
    }

    public C5628c(Context context) {
        super(context);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.custom_view_video_speed_play;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16323g = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_video_speed_bit_one);
        this.f16324h = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_video_speed_bit_two);
        this.f16325i = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_video_speed_bit_three);
        this.f16326j = (TextView) this.f16283c.findViewById(C5201R.C5204id.tv_video_speed_bit_four);
        this.f16323g.setOnClickListener(this);
        this.f16324h.setOnClickListener(this);
        this.f16325i.setOnClickListener(this);
        this.f16326j.setOnClickListener(this);
        m51801a(f16322f, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: d */
    public void mo51667d() {
        super.mo51667d();
        m51801a(f16322f, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5201R.C5204id.tv_video_speed_bit_one) {
            m51801a(1, true);
        } else if (id == C5201R.C5204id.tv_video_speed_bit_two) {
            m51801a(2, true);
        } else if (id == C5201R.C5204id.tv_video_speed_bit_three) {
            m51801a(3, true);
        } else if (id == C5201R.C5204id.tv_video_speed_bit_four) {
            m51801a(4, true);
        }
    }

    /* renamed from: a */
    public void m51801a(int i, boolean z) {
        m51800a(this.f16323g);
        m51800a(this.f16324h);
        m51800a(this.f16325i);
        m51800a(this.f16326j);
        f16322f = i;
        C5629a a = m51802a(i);
        if (i == 1) {
            m51799b(this.f16323g);
        } else if (i == 2) {
            m51799b(this.f16324h);
        } else if (i == 3) {
            m51799b(this.f16325i);
        } else if (i == 4) {
            m51799b(this.f16326j);
        }
        if (a != null && z && this.f16284d != null && (this.f16284d instanceof AbstractC5630b)) {
            ((AbstractC5630b) this.f16284d).mo51709a(a.f16327a, a.f16328b, a.f16329c, a.f16330d);
            ToastUtils.showShort(a.f16331e);
        }
    }

    /* renamed from: a */
    private void m51800a(TextView textView) {
        textView.setTextColor(this.f16282b.getResources().getColor(C5201R.color.white));
    }

    /* renamed from: b */
    private void m51799b(TextView textView) {
        textView.setTextColor(this.f16282b.getResources().getColor(C5201R.color.yellow));
    }

    /* renamed from: a */
    public C5629a m51802a(int i) {
        if (i == 1) {
            return new C5629a(0.5f, 1.2f, "0.5x", 1, "正在以0.5x倍速播放");
        }
        if (i == 2) {
            return new C5629a(1.0f, 1.0f, "倍速", 2, "正在以1.0x倍数播放");
        }
        if (i == 3) {
            return new C5629a(1.5f, 0.8f, "1.5x", 3, "正在以1.5x倍数播放");
        }
        if (i != 4) {
            return new C5629a(1.0f, 1.0f, "倍速", 1, "正在以1.0x倍速播放");
        }
        return new C5629a(2.0f, 0.6f, "2.0x", 4, "正在以2.0x倍数播放");
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.c$a */
    /* loaded from: classes4.dex */
    public class C5629a {

        /* renamed from: a */
        public float f16327a;

        /* renamed from: b */
        public float f16328b;

        /* renamed from: c */
        public String f16329c;

        /* renamed from: d */
        public int f16330d;

        /* renamed from: e */
        public String f16331e;

        public C5629a(float f, float f2, String str, int i, String str2) {
            this.f16327a = f;
            this.f16328b = f2;
            this.f16329c = str;
            this.f16331e = str2;
            this.f16330d = i;
        }
    }
}
