package com.one.cucumber.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.GridItemDecoration;
import com.tomatolive.library.utils.AppUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.util.DensityUtil;

/* loaded from: classes4.dex */
public class GameDialog extends DialogFragment implements BaseQuickAdapter.OnItemClickListener {

    /* renamed from: a */
    public static String f37291a = "messageHandlers";

    /* renamed from: b */
    public static final int f37292b = 1001;

    /* renamed from: c */
    public static final int f37293c = 1002;

    /* renamed from: d */
    private static final String f37294d = "GameDialog";

    /* renamed from: e */
    private static boolean f37295e;

    /* renamed from: h */
    private Context f37298h;

    /* renamed from: i */
    private WebView f37299i;

    /* renamed from: j */
    private RecyclerView f37300j;

    /* renamed from: k */
    private TextView f37301k;

    /* renamed from: l */
    private int f37302l;

    /* renamed from: m */
    private BaseQuickAdapter<GameBean, BaseViewHolder> f37303m;

    /* renamed from: n */
    private int f37304n;

    /* renamed from: o */
    private GameBean f37305o;

    /* renamed from: q */
    private List<GameBean> f37307q;

    /* renamed from: t */
    private View f37310t;

    /* renamed from: f */
    private final String f37296f = "action";

    /* renamed from: g */
    private final String f37297g = "live_open_recharge";

    /* renamed from: p */
    private final int f37306p = 4;

    /* renamed from: r */
    private boolean f37308r = true;

    /* renamed from: s */
    private boolean f37309s = true;

    /* renamed from: a */
    public static void m35369a(Activity activity, View view, boolean z) {
        GameDialog gameDialog = new GameDialog();
        gameDialog.m35363a(z);
        gameDialog.m35373a(1002);
        gameDialog.m35357b(false);
        gameDialog.show(activity.getFragmentManager(), "asdw");
    }

    /* renamed from: a */
    public static void m35370a(Activity activity, View view, GameBean gameBean) {
        if (!f37295e) {
            f37295e = true;
            GameDialog gameDialog = new GameDialog();
            gameDialog.m35373a(1001);
            gameDialog.m35367a(gameBean);
            gameDialog.show(activity.getFragmentManager(), "asdw");
            new Handler().postDelayed($$Lambda$GameDialog$VT7sJoQJaa4caIZPWScjHMKkj0.INSTANCE, 500L);
        }
    }

    /* renamed from: b */
    public static void m35361b(Activity activity, View view, GameBean gameBean) {
        GameDialog gameDialog = new GameDialog();
        gameDialog.m35373a(1002);
        gameDialog.m35367a(gameBean);
        gameDialog.show(activity.getFragmentManager(), "asdasdasdw");
    }

    /* renamed from: a */
    public static void m35371a(final Activity activity, final View view, final ImageView imageView) {
        if (!f37295e) {
            C8940b.m41304b(C8915i.f29296dF, GameBean.class).m41253a(new RequestCallback<GameBean>() { // from class: com.one.cucumber.widget.GameDialog.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void before() {
                    super.before();
                    boolean unused = GameDialog.f37295e = true;
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GameBean> baseModel2, boolean z) {
                    if (baseModel2.dataList.size() > 0) {
                        GameBean gameBean = baseModel2.dataList.get(0);
                        ImageView imageView2 = imageView;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                            C8930b.m41336b(imageView, gameBean.getRoundPicUrl());
                        }
                        GameDialog.m35361b(activity, view, gameBean);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    boolean unused = GameDialog.f37295e = false;
                }
            });
        }
    }

    /* renamed from: a */
    public void m35363a(boolean z) {
        this.f37309s = z;
    }

    /* renamed from: b */
    public void m35357b(boolean z) {
        this.f37308r = z;
    }

    /* renamed from: a */
    public void m35367a(GameBean gameBean) {
        this.f37305o = gameBean;
    }

    /* renamed from: a */
    public void m35373a(int i) {
        this.f37304n = i;
    }

    @Override // android.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        this.f37298h = getActivity();
        this.f37310t = layoutInflater.inflate(C8607R.C8611layout.dialog_web_game, viewGroup, false);
        m35374a();
        return this.f37310t;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8607R.color.dd_page_bg)));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.windowAnimations = C8607R.style.AnimBottom;
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }

    /* renamed from: a */
    private void m35374a() {
        this.f37299i = (WebView) this.f37310t.findViewById(C8607R.C8610id.web_view);
        this.f37300j = (RecyclerView) this.f37310t.findViewById(C8607R.C8610id.recycler_view);
        this.f37301k = (TextView) this.f37310t.findViewById(C8607R.C8610id.tv_title);
        this.f37310t.findViewById(C8607R.C8610id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$GameDialog$zAvKbQnHkCDIDc8iMs2469GTNGY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameDialog.this.m35350d(view);
            }
        });
        this.f37301k.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$GameDialog$omQsx2D7dw-2CYhJ6CTxx7KcQDY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameDialog.this.m35355c(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m35350d(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m35355c(View view) {
        m35359b(this.f37305o);
    }

    @Override // android.app.Fragment
    public void onViewCreated(@AbstractC0208af View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m35362b();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: b */
    private void m35362b() {
        this.f37302l = DensityUtil.getScreenWidth();
        this.f37310t.findViewById(C8607R.C8610id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$GameDialog$0tfVhc1_-y1D6SLKM2eJyFfo-jA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameDialog.this.m35360b(view);
            }
        });
        this.f37301k.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$GameDialog$bySrsW2gUY52_S39zWYhWSGCcYY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameDialog.this.m35368a(view);
            }
        });
        this.f37303m = new BaseQuickAdapter<GameBean, BaseViewHolder>(C8607R.C8611layout.item_game) { // from class: com.one.cucumber.widget.GameDialog.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, GameBean gameBean) {
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover);
                if (gameBean.isMore()) {
                    imageView.setImageResource(C8607R.C8609drawable.more_game);
                } else {
                    C8930b.m41336b(imageView, gameBean.getPicUrl());
                }
            }
        };
        this.f37303m.setOnItemClickListener(this);
        this.f37300j.setAdapter(this.f37303m);
        this.f37300j.setLayoutManager(new GridLayoutManager(this.f37298h, 4));
        this.f37300j.addItemDecoration(new GridItemDecoration.C10933a(this.f37298h).m35329c(C8607R.dimen.dp_13).m35328d(C8607R.dimen.dp_24).m35333a(C8607R.color.layer_background).m35335a());
        ViewGroup.LayoutParams layoutParams = this.f37299i.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = C10714r.m36110a(this.f37298h, 0.0f);
        this.f37299i.setLayoutParams(layoutParams);
        this.f37299i.getSettings().setJavaScriptEnabled(true);
        this.f37299i.getSettings().setBlockNetworkImage(false);
        this.f37299i.setWebViewClient(new C10931a());
        this.f37299i.setWebChromeClient(new WebChromeClient());
        this.f37299i.addJavascriptInterface(this, f37291a);
        int i = this.f37304n;
        if (i == 1002) {
            m35356c();
        } else if (i == 1001) {
            m35372a(this.f37305o.getContWidth(), this.f37305o.getContHeight());
            this.f37301k.setText(this.f37305o.getGameName());
            m35354c(this.f37305o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m35360b(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35368a(View view) {
        m35359b(this.f37305o);
    }

    @JavascriptInterface
    public double receiveMessageFromJS(String str) {
        C10624ag.m36660a(f37294d, "receiveMessageFromJS: " + str);
        try {
            if (new JSONObject(str).getString("action").equals("live_open_recharge")) {
                if (!TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
                    AppUtils.onRechargeListener(this.f37298h);
                } else {
                    AppUtils.onLoginListener(this.f37298h);
                }
            }
            return 0.0d;
        } catch (JSONException e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    /* renamed from: c */
    private void m35356c() {
        C8940b.m41304b(C8915i.f29297dG, GameBean.class).m41253a(new RequestCallback<GameBean>() { // from class: com.one.cucumber.widget.GameDialog.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameBean> baseModel2, boolean z) {
                GameDialog.this.f37307q = new ArrayList(baseModel2.dataList);
                GameDialog.this.f37303m.addData((Collection) GameDialog.this.f37307q);
                if (GameDialog.this.f37308r) {
                    GameDialog gameDialog = GameDialog.this;
                    gameDialog.m35359b(gameDialog.f37305o);
                    return;
                }
                GameDialog.this.f37301k.setVisibility(8);
            }
        });
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        GameBean gameBean = (GameBean) baseQuickAdapter.getData().get(i);
        if (gameBean.isMore()) {
            List<GameBean> list = this.f37307q;
            if (list != null) {
                this.f37303m.setNewData(list);
                this.f37299i.setVisibility(8);
                this.f37301k.setVisibility(0);
                this.f37301k.setClickable(true);
                m35372a(0, 0);
                return;
            }
            return;
        }
        this.f37301k.setVisibility(8);
        m35359b(gameBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m35359b(GameBean gameBean) {
        if (gameBean != null) {
            int i = this.f37304n;
            if (i == 1002) {
                if (this.f37309s) {
                    List<GameBean> list = this.f37307q;
                    if (list != null) {
                        if (list.size() > 4) {
                            ArrayList arrayList = new ArrayList();
                            for (int i2 = 0; i2 < 3; i2++) {
                                arrayList.add(this.f37307q.get(i2));
                            }
                            arrayList.add(new GameBean(true));
                            this.f37303m.setNewData(arrayList);
                        }
                        this.f37300j.setVisibility(0);
                        this.f37301k.setVisibility(8);
                    } else {
                        return;
                    }
                } else {
                    this.f37300j.setVisibility(8);
                    this.f37301k.setVisibility(0);
                    this.f37301k.setText(gameBean.getGameName());
                }
            } else if (i == 1001) {
                this.f37301k.setVisibility(0);
                this.f37301k.setText(gameBean.getGameName());
            }
            this.f37305o = gameBean;
            this.f37299i.setVisibility(0);
            this.f37301k.setClickable(false);
            m35372a(gameBean.getContWidth(), gameBean.getContHeight());
            m35351d();
            m35354c(gameBean);
        }
    }

    /* renamed from: d */
    private void m35351d() {
        WebView webView = this.f37299i;
        if (webView != null) {
            webView.stopLoading();
            this.f37299i.clearHistory();
            this.f37299i.clearCache(true);
            this.f37299i.loadUrl("about:blank");
        }
    }

    /* renamed from: c */
    private void m35354c(final GameBean gameBean) {
        C8940b.m41306a(C8915i.f29282cs, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.widget.GameDialog.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    GameDialog.this.f37299i.loadUrl(gameBean.getGameLink() + "?game_id=" + gameBean.getGameId() + "&appid=" + gameBean.getDistrId() + "&platform=" + gameBean.getPlatform() + "&account=" + C10633an.m36595a().m36558l().getUserId() + "&token=" + baseModel2.dataList.get(0).getToken());
                }
            }
        });
    }

    /* renamed from: a */
    private void m35372a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.f37299i.getLayoutParams();
        int i3 = (i <= 0 || i2 == 0) ? 0 : (i2 * this.f37302l) / i;
        layoutParams.width = -1;
        layoutParams.height = i3;
        this.f37299i.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.widget.GameDialog$a */
    /* loaded from: classes4.dex */
    public static class C10931a extends WebViewClient {
        C10931a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            webView.loadUrl(str);
            return true;
        }
    }
}
