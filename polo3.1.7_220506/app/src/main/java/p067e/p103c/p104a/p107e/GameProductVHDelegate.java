package p067e.p103c.p104a.p107e;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.GameProductBean;
import com.blmvl.blvl.bean.PayWayBean;
import com.comod.baselib.view.CustomTextView;
import p067e.p103c.p104a.p108f.GameRechargeConfirmDialog;
import p067e.p103c.p104a.p108f.GameRechargeWayDialog;
import p067e.p103c.p104a.p108f.GraphVerifyCodeDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WebViewUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.j0 */
/* loaded from: classes.dex */
public class GameProductVHDelegate extends VHDelegateImpl<GameProductBean> {

    /* renamed from: g */
    public CustomTextView f12468g;

    /* renamed from: h */
    public TextView f12469h;

    /* renamed from: i */
    public GameProductBean f12470i;

    /* renamed from: j */
    public PayWayBean f12471j;

    /* compiled from: GameProductVHDelegate.java */
    /* renamed from: e.c.a.e.j0$a */
    /* loaded from: classes.dex */
    public class C4097a implements GameRechargeWayDialog.AbstractC4129a {
        public C4097a() {
        }

        @Override // p067e.p103c.p104a.p108f.GameRechargeWayDialog.AbstractC4129a
        /* renamed from: a */
        public void mo9919a(GameProductBean gameProductBean, PayWayBean payWayBean) {
            if (ObjUtil.m9224a(gameProductBean) && ObjUtil.m9224a(payWayBean)) {
                GameProductVHDelegate.this.f12470i = gameProductBean;
                GameProductVHDelegate.this.f12471j = payWayBean;
                GameProductVHDelegate.this.m10098a(gameProductBean.getPrice(), gameProductBean.getType(), payWayBean.getCode(), "");
            }
        }
    }

    /* compiled from: GameProductVHDelegate.java */
    /* renamed from: e.c.a.e.j0$b */
    /* loaded from: classes.dex */
    public class C4098b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ Dialog f12473a;

        public C4098b(Dialog dialog) {
            this.f12473a = dialog;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            C4326m.m9110a(this.f12473a);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            C4326m.m9110a(this.f12473a);
            if (i == 666) {
                GameProductVHDelegate.this.m10092g();
            } else if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            C4326m.m9110a(this.f12473a);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            C4326m.m9110a(this.f12473a);
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("payUrl")) {
                    String string = parseObject.getString("payUrl");
                    if (!TextUtils.isEmpty(string)) {
                        WebViewUtil.m9087a(GameProductVHDelegate.this.m9232b(), string);
                    }
                }
                if (parseObject.containsKey("pop_text")) {
                    String string2 = parseObject.getString("pop_text");
                    if (!TextUtils.isEmpty(string2)) {
                        new GameRechargeConfirmDialog(GameProductVHDelegate.this.m9232b(), string2).show();
                    }
                }
            }
        }
    }

    /* compiled from: GameProductVHDelegate.java */
    /* renamed from: e.c.a.e.j0$c */
    /* loaded from: classes.dex */
    public class C4099c implements GraphVerifyCodeDialog.AbstractC4132b {
        public C4099c() {
        }

        @Override // p067e.p103c.p104a.p108f.GraphVerifyCodeDialog.AbstractC4132b
        /* renamed from: a */
        public void mo9915a(String str) {
            GameProductVHDelegate j0Var = GameProductVHDelegate.this;
            j0Var.m10098a(j0Var.f12470i.getPrice(), GameProductVHDelegate.this.f12470i.getType(), GameProductVHDelegate.this.f12471j.getCode(), str);
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_game_product;
    }

    /* renamed from: g */
    public final void m10092g() {
        C4326m.m9108a(m9232b(), new GraphVerifyCodeDialog(m9232b(), new C4099c()));
    }

    /* renamed from: b */
    public final void m10097b(View view) {
        this.f12468g = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f12469h = (TextView) view.findViewById(R.id.tv_gift_hint);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10097b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameProductBean gameProductBean, int i) {
        super.mo9233a((GameProductVHDelegate) gameProductBean, i);
        if (ObjUtil.m9224a(gameProductBean)) {
            this.f12468g.setText(CustomWordUtil.m9462a(gameProductBean.getPrice()));
            this.f12469h.setText(CustomWordUtil.m9462a(gameProductBean.getTips()));
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, GameProductBean gameProductBean, int i) {
        super.mo9235a(view, (View) gameProductBean, i);
        GameRechargeWayDialog f0Var = new GameRechargeWayDialog(m9232b(), gameProductBean);
        f0Var.m9921a(new C4097a());
        f0Var.show();
    }

    /* renamed from: a */
    public final void m10098a(String str, String str2, String str3, String str4) {
        Dialog a = C4326m.m9109a(m9232b());
        C4326m.m9108a(m9232b(), a);
        HttpUtil.m9748a(str, str2, str3, str4, new C4098b(a));
    }
}
