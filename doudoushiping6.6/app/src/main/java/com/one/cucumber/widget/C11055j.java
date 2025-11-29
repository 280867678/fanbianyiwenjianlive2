package com.one.cucumber.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.PopupWindow;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.GameLinkBean;
import com.one.cucumber.entity.GameTransferBean;
import com.one.cucumber.entity.GameTransferResultBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.event.GameEvent;
import com.one.cucumber.entity.event.GameMoneyDialogDismissEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.GameActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.tape.applet.C12143a;
import com.tape.applet.C12144b;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.one.cucumber.widget.j */
/* loaded from: classes3.dex */
public class C11055j extends C11019c {

    /* renamed from: c */
    public static final HashMap<Integer, String> f37847c = new HashMap<>();

    /* renamed from: d */
    private C11019c f37848d;

    /* renamed from: e */
    private EditText f37849e;

    /* renamed from: f */
    private EditText f37850f;

    /* renamed from: g */
    private EditText f37851g;

    /* renamed from: h */
    private GameBean f37852h;

    /* renamed from: i */
    private boolean f37853i = false;

    /* renamed from: d */
    private boolean m34836d(int i) {
        return i == 2;
    }

    static {
        f37847c.put(1, "冰冰棋牌");
        f37847c.put(2, "BG棋牌");
        f37847c.put(3, "AG亚游");
        f37847c.put(4, "AG亚游");
        f37847c.put(5, "AG亚游");
        f37847c.put(6, "瓦力游戏");
    }

    /* renamed from: a */
    public static C11055j m34850a(Activity activity, GameBean gameBean) {
        return new C11055j(activity, gameBean);
    }

    public C11055j(Activity activity, GameBean gameBean) {
        super(activity);
        this.f37852h = gameBean;
        m34834e();
        m34832f();
    }

    /* renamed from: e */
    private void m34834e() {
        m35009a(C8607R.C8611layout.pop_game_door);
        m35005a(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$j$EhRItiw8X0UggyYNPTkR2Y27i9c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11055j.this.m34839c(view);
            }
        }, C8607R.C8610id.tv_open_game, C8607R.C8610id.ll_free_open_game, C8607R.C8610id.tv_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m34839c(View view) {
        int id = view.getId();
        dismiss();
        if (id == C8607R.C8610id.tv_open_game) {
            if (this.f37852h.getGameCorp() == 1) {
                m34843b(this.f37852h);
            } else {
                m34849a(this.f37852h);
            }
        } else if (id == C8607R.C8610id.ll_free_open_game) {
            m34845a(true);
        } else if (id == C8607R.C8610id.tv_cancel) {
            dismiss();
        }
    }

    /* renamed from: f */
    private void m34832f() {
        this.f37853i = false;
        this.f37848d = new C11019c(this.f37720a);
        this.f37848d.m35009a(C8607R.C8611layout.dialog_game_money_exchange);
        this.f37848d.setWidth(-2);
        this.f37849e = (EditText) this.f37848d.m35000c(C8607R.C8610id.et_game_money);
        this.f37849e.setEnabled(false);
        this.f37850f = (EditText) this.f37848d.m35000c(C8607R.C8610id.et_money_tran);
        this.f37850f.setEnabled(false);
        this.f37851g = (EditText) this.f37848d.m35000c(C8607R.C8610id.et_money);
        this.f37848d.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.widget.-$$Lambda$j$yy3RIpP2P_8CCy3mBKchjYnobnI
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C11055j.this.m34825j();
            }
        });
        this.f37848d.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$j$28ZrMRe08PzRZeRvgGfDWHDhVwE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11055j.this.m34844b(view);
            }
        }, C8607R.C8610id.tv_start_game, C8607R.C8610id.tv_fast_recharge, C8607R.C8610id.tv_retry, C8607R.C8610id.tv_sure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m34825j() {
        m35010a(1.0f);
        m35006a(this.f37720a, this.f37851g);
        if (!this.f37853i) {
            EventBus.getDefault().post(new GameMoneyDialogDismissEvent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m34844b(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_start_game) {
            this.f37853i = true;
            m35006a(this.f37720a, this.f37851g);
            this.f37848d.dismiss();
            if (this.f37852h.getGameCorp() == 1) {
                m34843b(this.f37852h);
            } else {
                m34845a(false);
            }
        } else if (id == C8607R.C8610id.tv_fast_recharge) {
            this.f37848d.dismiss();
            WalletActivity.m38329a((Context) this.f37720a, 1);
        } else if (id == C8607R.C8610id.tv_retry) {
            m34849a(this.f37852h);
        } else if (id == C8607R.C8610id.tv_sure) {
            m35006a(this.f37720a, this.f37851g);
            String trim = this.f37851g.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                C10650ay.m36467a("请输入整数金额");
                return;
            }
            try {
                int parseInt = Integer.parseInt(trim);
                if (parseInt > 500000) {
                    C10650ay.m36467a("请您输入500000元以内的金额");
                } else {
                    m34848a(this.f37852h, parseInt * 100);
                }
            } catch (Exception unused) {
                C10650ay.m36467a("请您输入500000元以内的金额");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m34849a(final GameBean gameBean) {
        this.f37849e.setHint("");
        this.f37849e.setText("");
        this.f37850f.setHint("");
        this.f37850f.setText("");
        this.f37851g.setHint("");
        this.f37851g.setText("");
        if (gameBean == null) {
            C10650ay.m36467a("余额信息获取失败");
        } else {
            C8940b.m41304b(C8915i.f29299dI, GameTransferBean.class).m41250a("gameCorp", Integer.valueOf(gameBean.getGameCorp())).m41253a(new RequestCallback<GameTransferBean>() { // from class: com.one.cucumber.widget.j.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void before() {
                    super.before();
                    C11055j.this.m34828h();
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GameTransferBean> baseModel2, boolean z) {
                    ArrayList<GameTransferBean> arrayList = baseModel2.dataList;
                    if (arrayList.size() <= 0) {
                        C10650ay.m36467a("余额信息获取失败");
                        return;
                    }
                    GameTransferBean gameTransferBean = arrayList.get(0);
                    C11055j.this.f37849e.setText(String.format("游戏余额(¥%s)", Float.valueOf(gameTransferBean.getHgBalance() / 100.0f)));
                    if (gameTransferBean.isGameBalanceIsError()) {
                        C11055j.this.f37850f.setText("获取异常");
                    } else {
                        C11055j.this.f37850f.setText(String.format("%s(¥%s)", C11055j.f37847c.containsKey(Integer.valueOf(C11055j.this.f37852h.getGameCorp())) ? C11055j.f37847c.get(Integer.valueOf(C11055j.this.f37852h.getGameCorp())) : C9025c.C9089w.C9093d.f30009d, Float.valueOf(gameTransferBean.getGameBalance() / 100.0f)));
                    }
                    if (gameTransferBean.isHasJump()) {
                        C11055j.this.m34843b(gameBean);
                    } else {
                        C11055j.this.f37848d.m35011a();
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<GameTransferBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    C10650ay.m36467a("游戏金额获取异常");
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    C11055j jVar = C11055j.this;
                    jVar.m35006a(jVar.f37720a, C11055j.this.f37851g);
                    C11055j.this.m34830g();
                    C11055j.this.f37851g.setHint("请输入整数金额");
                }
            });
        }
    }

    /* renamed from: a */
    private void m34845a(boolean z) {
        C8940b.m41302c(C8915i.f29309dS, GameLinkBean.class).m41250a("bgGameCls", Integer.valueOf(this.f37852h.getBgGameCls())).m41250a("isTrial", Integer.valueOf(!z ? 1 : 0)).m41250a("gameId", this.f37852h.getGameId()).m41250a("buyuGameType", Integer.valueOf(this.f37852h.getBuyuGameType())).m41250a("gameCorp", Integer.valueOf(this.f37852h.getGameCorp())).m41250a("agGameType", this.f37852h.getAgGameType()).m41253a(new RequestCallback<GameLinkBean>() { // from class: com.one.cucumber.widget.j.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                C11055j.this.m34828h();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameLinkBean> baseModel2, boolean z2) {
                C11055j.this.dismiss();
                if (baseModel2.dataList.size() <= 0) {
                    C10650ay.m36467a("游戏打开失败！");
                    return;
                }
                GameLinkBean gameLinkBean = baseModel2.dataList.get(0);
                if (gameLinkBean.getCode() != 0) {
                    C10650ay.m36467a("游戏打开失败！");
                    return;
                }
                C11055j.this.m34826i();
                GameActivity.m39546a(C11055j.this.f37720a, gameLinkBean.getGameLink(), C11055j.this.f37852h.getDirection());
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameLinkBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a("游戏打开失败！");
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                C11055j.this.m34830g();
            }
        });
    }

    /* renamed from: a */
    private void m34848a(GameBean gameBean, int i) {
        C8940b.m41302c(C8915i.f29311dU, GameTransferResultBean.class).m41250a("gameCorp", Integer.valueOf(gameBean.getGameCorp())).m41250a("exchange", "1").m41250a("amount", Integer.valueOf(i)).m41253a(new RequestCallback<GameTransferResultBean>() { // from class: com.one.cucumber.widget.j.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                C11055j.this.m34828h();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferResultBean> baseModel2, boolean z) {
                C10650ay.m36467a(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameTransferResultBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                C11055j.this.m34830g();
                C11055j jVar = C11055j.this;
                jVar.m34849a(jVar.f37852h);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m34830g() {
        if (this.f37720a instanceof BaseActivity) {
            ((BaseActivity) this.f37720a).hideWaitingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m34828h() {
        if (this.f37720a instanceof BaseActivity) {
            ((BaseActivity) this.f37720a).showWaitingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m34843b(final GameBean gameBean) {
        final C12144b a = C12143a.m31176a(this.f37720a, gameBean.getProgramId(), gameBean.getSecretKey(), gameBean.getGameLink(), gameBean.getAppid());
        if (this.f37720a instanceof BaseActivity) {
            ((BaseActivity) this.f37720a).showWaitingDialog(false);
        }
        if (a.m31168a()) {
            C8940b.m41306a(C8915i.f29282cs, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.widget.j.4
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                    if (baseModel2.dataList.size() > 0) {
                        C11055j.this.m34826i();
                        C12144b bVar = a;
                        String distrId = gameBean.getDistrId();
                        String gameId = gameBean.getGameId();
                        String platform = gameBean.getPlatform();
                        String gamePath = gameBean.getGamePath();
                        C12143a.m31171a(bVar, distrId, gameId, platform, gamePath, C10633an.m36595a().m36558l().getUserId() + "", baseModel2.dataList.get(0).getToken());
                        C8940b.m41307a(C8915i.f29149aR).m41250a("gameId", Integer.valueOf(gameBean.getId())).m41244d();
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<LiveLoginInfo> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    if (C11055j.this.f37720a instanceof BaseActivity) {
                        ((BaseActivity) C11055j.this.f37720a).hideWaitingDialog();
                    }
                }
            });
            return;
        }
        C10650ay.m36472a(C8607R.string.game_into_fail);
        if (this.f37720a instanceof BaseActivity) {
            ((BaseActivity) this.f37720a).hideWaitingDialog();
        }
    }

    /* renamed from: c */
    public void m34840c() {
        if (m34836d(this.f37852h.getGameCorp())) {
            m35003b();
        } else {
            m34849a(this.f37852h);
        }
    }

    /* renamed from: d */
    public void m34837d() {
        int gameCorp = this.f37852h.getGameCorp();
        if (gameCorp == 1) {
            m34843b(this.f37852h);
        } else if (gameCorp == 6) {
            m34845a(false);
        } else {
            m34849a(this.f37852h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m34826i() {
        EventBus.getDefault().post(new GameEvent(1003, this.f37852h));
    }
}
