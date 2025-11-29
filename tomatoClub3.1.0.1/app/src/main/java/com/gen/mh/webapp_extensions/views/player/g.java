package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.gen.mh.webapp_extensions.R$id;
import com.gen.mh.webapp_extensions.R$layout;

/* loaded from: classes.dex */
public class g extends com.gen.mh.webapp_extensions.views.player.a {
    public static int l = 1;
    TextView d;
    TextView e;
    TextView f;
    TextView g;
    ImageView h;
    ImageView i;
    ImageView j;
    ImageView k;

    /* loaded from: classes.dex */
    public static class a {
        public float a;
        public float b;
        public String c;
        public String d;

        public a(float f, float f2, String str, int i, String str2) {
            this.a = f;
            this.b = f2;
            this.c = str;
            this.d = str2;
        }
    }

    /* loaded from: classes.dex */
    public interface b extends d {
        void a(float f, float f2, String str);
    }

    public g(Context context) {
        super(context);
    }

    public static a a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new a(1.0f, 1.0f, "倍速", 1, "正在以正常速度播放") : new a(2.0f, 0.6f, "2.0倍", 4, "正在以2.0倍数播放") : new a(1.5f, 0.8f, "1.5倍", 3, "正在以1.5倍数播放") : new a(1.25f, 0.9f, "1.25倍", 2, "正在以1.25倍数播放") : new a(1.0f, 1.0f, "1.0倍", 1, "正在以正常速度播放");
    }

    private void a(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    private void b(ImageView imageView) {
        imageView.setVisibility(0);
    }

    private void b(TextView textView) {
        textView.setTextColor(Color.parseColor("#333333"));
    }

    public static String e() {
        return a(l).c;
    }

    public void a(int i, boolean z) {
        d dVar;
        ImageView imageView;
        a(this.d);
        a(this.e);
        a(this.f);
        a(this.g);
        a(this.h);
        a(this.i);
        a(this.j);
        a(this.k);
        l = i;
        a a2 = a(i);
        if (i == 1) {
            b(this.d);
            imageView = this.h;
        } else if (i == 2) {
            b(this.e);
            imageView = this.i;
        } else if (i != 3) {
            if (i == 4) {
                b(this.g);
                imageView = this.k;
            }
            if (a2 != null && z && (dVar = this.c) != null && (dVar instanceof b)) {
                ((b) dVar).a(a2.a, a2.b, a2.c);
                Toast.makeText(this.b.getContext(), a2.d, 0).show();
            }
            return;
        } else {
            b(this.f);
            imageView = this.j;
        }
        b(imageView);
        if (a2 != null) {
            ((b) dVar).a(a2.a, a2.b, a2.c);
            Toast.makeText(this.b.getContext(), a2.d, 0).show();
        }
    }

    public void a(ImageView imageView) {
        imageView.setVisibility(4);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.a
    protected int b() {
        return R$layout.web_sdk_video_speed_play;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.mh.webapp_extensions.views.player.a
    public void c() {
        super.c();
        this.d = (TextView) this.b.findViewById(R$id.tv_sdk_video_speed_bit_one);
        this.e = (TextView) this.b.findViewById(R$id.tv_sdk_video_speed_bit_two);
        this.f = (TextView) this.b.findViewById(R$id.tv_sdk_video_speed_bit_three);
        this.g = (TextView) this.b.findViewById(R$id.tv_sdk_video_speed_bit_four);
        this.h = (ImageView) this.b.findViewById(R$id.iv_sdk_video_speed_bit_one);
        this.i = (ImageView) this.b.findViewById(R$id.iv_sdk_video_speed_bit_two);
        this.j = (ImageView) this.b.findViewById(R$id.iv_sdk_video_speed_bit_three);
        this.k = (ImageView) this.b.findViewById(R$id.iv_sdk_video_speed_bit_four);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        a(l, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int id = view.getId();
        if (id == R$id.tv_sdk_video_speed_bit_one) {
            a(1, true);
            return;
        }
        if (id == R$id.tv_sdk_video_speed_bit_two) {
            i = 2;
        } else if (id == R$id.tv_sdk_video_speed_bit_three) {
            i = 3;
        } else if (id == R$id.tv_sdk_video_speed_bit_four) {
            i = 4;
        } else {
            return;
        }
        a(i, true);
    }
}
