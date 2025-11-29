package e.c.a.e;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.GameProductBean;
import com.blmvl.blvl.bean.PayWayBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.f.e0;
import e.c.a.f.f0;
import e.c.a.f.g0;
import e.c.a.k.n;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.f.a.d.p0;
import me.pzyhe.gdlrup.R;

/* compiled from: GameProductVHDelegate.java */
/* loaded from: classes.dex */
public class j0 extends d<GameProductBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8147g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8148h;

    /* renamed from: i  reason: collision with root package name */
    public GameProductBean f8149i;
    public PayWayBean j;

    /* compiled from: GameProductVHDelegate.java */
    /* loaded from: classes.dex */
    public class a implements f0.a {
        public a() {
        }

        @Override // e.c.a.f.f0.a
        public void a(GameProductBean gameProductBean, PayWayBean payWayBean) {
            if (a0.a(gameProductBean) && a0.a(payWayBean)) {
                j0.this.f8149i = gameProductBean;
                j0.this.j = payWayBean;
                j0.this.a(gameProductBean.getPrice(), gameProductBean.getType(), payWayBean.getCode(), "");
            }
        }
    }

    /* compiled from: GameProductVHDelegate.java */
    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Dialog f8151a;

        public b(Dialog dialog) {
            this.f8151a = dialog;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            m.a(this.f8151a);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            m.a(this.f8151a);
            if (i2 == 666) {
                j0.this.g();
            } else if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            m.a(this.f8151a);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m.a(this.f8151a);
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("payUrl")) {
                    String string = parseObject.getString("payUrl");
                    if (!TextUtils.isEmpty(string)) {
                        p0.a(j0.this.b(), string);
                    }
                }
                if (parseObject.containsKey("pop_text")) {
                    String string2 = parseObject.getString("pop_text");
                    if (!TextUtils.isEmpty(string2)) {
                        new e0(j0.this.b(), string2).show();
                    }
                }
            }
        }
    }

    /* compiled from: GameProductVHDelegate.java */
    /* loaded from: classes.dex */
    public class c implements g0.b {
        public c() {
        }

        @Override // e.c.a.f.g0.b
        public void a(String str) {
            j0 j0Var = j0.this;
            j0Var.a(j0Var.f8149i.getPrice(), j0.this.f8149i.getType(), j0.this.j.getCode(), str);
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_game_product;
    }

    public final void g() {
        m.a(b(), new g0(b(), new c()));
    }

    public final void b(View view) {
        this.f8147g = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f8148h = (TextView) view.findViewById(R.id.tv_gift_hint);
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(GameProductBean gameProductBean, int i2) {
        super.a((j0) gameProductBean, i2);
        if (a0.a(gameProductBean)) {
            this.f8147g.setText(n.a(gameProductBean.getPrice()));
            this.f8148h.setText(n.a(gameProductBean.getTips()));
        }
    }

    public void a(View view, GameProductBean gameProductBean, int i2) {
        super.a(view, (View) gameProductBean, i2);
        f0 f0Var = new f0(b(), gameProductBean);
        f0Var.a(new a());
        f0Var.show();
    }

    public final void a(String str, String str2, String str3, String str4) {
        Dialog a2 = m.a(b());
        m.a(b(), a2);
        e.c.a.i.d.a(str, str2, str3, str4, new b(a2));
    }
}
