package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.player.AbstractC5667d;
import com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.b */
/* loaded from: classes4.dex */
public class C5625b extends AbstractView$OnClickListenerC5614a {

    /* renamed from: f */
    ImageView f16315f;

    /* renamed from: g */
    TextView f16316g;

    /* renamed from: h */
    TextView[] f16317h;

    /* renamed from: i */
    LinearLayout f16318i;

    /* renamed from: j */
    boolean f16319j;

    /* renamed from: k */
    boolean f16320k;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.b$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5627a extends AbstractC5667d {
        /* renamed from: a */
        void mo51718a(int i);

        /* renamed from: a */
        void mo51717a(boolean z);
    }

    public C5625b(Context context, boolean z, boolean z2) {
        super(context);
        this.f16319j = z;
        this.f16320k = z2;
        m51804f();
        m51805c(z);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.custom_player_view_video_setting;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16318i = (LinearLayout) this.f16283c.findViewById(C5201R.C5204id.ll_collect);
        this.f16315f = (ImageView) this.f16283c.findViewById(C5201R.C5204id.img_collect);
        this.f16315f.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.b.1
            /* renamed from: a */
            public void m51803a(View view) {
                ((AbstractC5627a) C5625b.this.f16284d).mo51717a(!C5625b.this.f16319j);
            }
        });
        this.f16316g = (TextView) this.f16283c.findViewById(C5201R.C5204id.text_collect);
        this.f16317h = new TextView[3];
        int i = 0;
        this.f16317h[0] = (TextView) this.f16283c.findViewById(C5201R.C5204id.text_type1);
        this.f16317h[0].setOnClickListener(this);
        this.f16317h[1] = (TextView) this.f16283c.findViewById(C5201R.C5204id.text_type2);
        this.f16317h[1].setOnClickListener(this);
        this.f16317h[2] = (TextView) this.f16283c.findViewById(C5201R.C5204id.text_type3);
        this.f16317h[2].setOnClickListener(this);
        if (GSYVideoType.getShowType() == -4) {
            i = 1;
        } else if (GSYVideoType.getShowType() == 4) {
            i = 2;
        }
        m51807a(this.f16317h, i);
    }

    /* renamed from: b */
    public void m51806b(boolean z) {
        this.f16319j = z;
        m51805c(z);
    }

    /* renamed from: c */
    public void m51805c(boolean z) {
        this.f16315f.setImageResource(z ? C5201R.mipmap.ic_playpage_collect_white_click : C5201R.mipmap.ic_playpage_collect_white);
        this.f16316g.setText(z ? "已收藏" : "收藏");
        this.f16316g.setTextColor(ContextCompat.getColor(this.f16282b, z ? C5201R.color.yellow : C5201R.color.white));
    }

    /* renamed from: f */
    public void m51804f() {
        this.f16318i.setVisibility(this.f16320k ? 8 : 0);
    }

    /* renamed from: a */
    public void m51807a(TextView[] textViewArr, int i) {
        int i2 = 0;
        int max = Math.max(0, i);
        while (i2 < textViewArr.length) {
            textViewArr[i2].setTextColor(this.f16282b.getResources().getColor(max == i2 ? C5201R.color.yellow : C5201R.color.white));
            i2++;
        }
        if (this.f16284d != null) {
            ((AbstractC5627a) this.f16284d).mo51718a(max);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5201R.C5204id.text_type1) {
            m51807a(this.f16317h, 0);
        } else if (id == C5201R.C5204id.text_type2) {
            m51807a(this.f16317h, 1);
        } else if (id == C5201R.C5204id.text_type3) {
            m51807a(this.f16317h, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: d */
    public void mo51667d() {
        super.mo51667d();
    }
}
