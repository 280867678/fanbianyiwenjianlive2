package com.one.cucumber.main;

import android.app.AlertDialog;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.EverydayPromoteBean;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.WithDrawActivity;
import com.one.cucumber.p292ui.pay.core.C10001a;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10634ao;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.SpacesItemDecoration;
import org.xutils.common.util.DensityUtil;

/* loaded from: classes4.dex */
public class EverybodyPromoteFragment extends BaseFragment {

    /* renamed from: a */
    private RecyclerView f30269a;

    /* renamed from: b */
    private RecyclerView f30270b;

    /* renamed from: c */
    private TextView f30271c;

    /* renamed from: d */
    private TextView f30272d;

    /* renamed from: e */
    private TextView f30273e;

    /* renamed from: f */
    private ParamBean f30274f;

    /* renamed from: g */
    private UserInfoBean f30275g;

    /* renamed from: h */
    private Gloading.Holder f30276h;

    /* renamed from: i */
    private TextView f30277i;

    /* renamed from: a */
    public static EverybodyPromoteFragment m41130a() {
        return new EverybodyPromoteFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f30274f = C10633an.m36595a().m36553q();
        this.f30275g = C10633an.m36595a().m36558l();
        setTopFocus(this.f30271c);
        this.f30276h = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.-$$Lambda$EverybodyPromoteFragment$NwIsxYYEAB82SUQlZ1hJgtIJb2M
            @Override // java.lang.Runnable
            public final void run() {
                EverybodyPromoteFragment.this.m41122b();
            }
        });
        this.f30276h.showLoading();
        m41122b();
        return this.f30276h.getWrapper();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_everybody_promote;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30269a = (RecyclerView) findViewById(C8607R.C8610id.rv_game);
        this.f30270b = (RecyclerView) findViewById(C8607R.C8610id.rv_chat);
        this.f30271c = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f30272d = (TextView) findViewById(C8607R.C8610id.tv_yesterday_get);
        this.f30273e = (TextView) findViewById(C8607R.C8610id.tv_total_get);
        this.f30277i = (TextView) findViewById(C8607R.C8610id.tv_empty);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_withdraw);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.tv_withdraw) {
            C8932e.m41311a("首页", C9025c.C9074h.f29966a, C9025c.C9074h.f29970e, C9025c.C9074h.f29971f);
            Bundle bundle = new Bundle();
            bundle.putInt("type", 3);
            Intent intent = new Intent(getActivity(), WithDrawActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m41122b() {
        C8940b.m41306a(C8915i.f29324dh, EverydayPromoteBean.class).m41253a(new RequestCallback<EverydayPromoteBean>() { // from class: com.one.cucumber.main.EverybodyPromoteFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<EverydayPromoteBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() != 0) {
                    EverybodyPromoteFragment.this.m41125a(baseModel2.dataList.get(0));
                    EverybodyPromoteFragment.this.f30276h.showLoadSuccess();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<EverydayPromoteBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                EverybodyPromoteFragment.this.f30276h.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41125a(EverydayPromoteBean everydayPromoteBean) {
        if (everydayPromoteBean.getUserIncome() != null) {
            TextView textView = this.f30272d;
            textView.setText((everydayPromoteBean.getUserIncome().getYesterdayIncome() / 100.0f) + "");
            TextView textView2 = this.f30273e;
            textView2.setText((((float) everydayPromoteBean.getUserIncome().getTotalIncome()) / 100.0f) + "");
        }
        this.f30269a.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f30269a.addItemDecoration(new SpacesItemDecoration(DensityUtil.dip2px(10.0f)));
        boolean z = true;
        boolean z2 = everydayPromoteBean.getGameList() == null;
        if (everydayPromoteBean.getGameList().size() != 0) {
            z = false;
        }
        if (z2 || z) {
            this.f30277i.setVisibility(0);
            this.f30269a.setVisibility(8);
        } else {
            this.f30277i.setVisibility(8);
            this.f30269a.setVisibility(0);
        }
        final BaseQuickAdapter<EverydayPromoteBean.GameListBean, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<EverydayPromoteBean.GameListBean, BaseViewHolder>(C8607R.C8611layout.layout_everyday_promote_item, everydayPromoteBean.getGameList()) { // from class: com.one.cucumber.main.EverybodyPromoteFragment.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, EverydayPromoteBean.GameListBean gameListBean) {
                C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), gameListBean.getLogo());
                baseViewHolder.setText(C8607R.C8610id.tv_title, gameListBean.getName());
                baseViewHolder.setText(C8607R.C8610id.tv_des, gameListBean.getDescs());
                baseViewHolder.setText(C8607R.C8610id.tv_back_percent, EverybodyPromoteFragment.this.getString(C8607R.string.txt_back_percent2, gameListBean.getShareProportionStr()));
            }
        };
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.-$$Lambda$EverybodyPromoteFragment$TsVzToGnNbYnejp-Qy5PKJq_GzQ
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                EverybodyPromoteFragment.this.m41121b(baseQuickAdapter, baseQuickAdapter2, view, i);
            }
        });
        this.f30269a.setAdapter(baseQuickAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.f30270b.setLayoutManager(linearLayoutManager);
        final BaseQuickAdapter<EverydayPromoteBean.PayBean, BaseViewHolder> baseQuickAdapter2 = new BaseQuickAdapter<EverydayPromoteBean.PayBean, BaseViewHolder>(C8607R.C8611layout.layout_everyday_chart_item, everydayPromoteBean.getSerlist()) { // from class: com.one.cucumber.main.EverybodyPromoteFragment.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, EverydayPromoteBean.PayBean payBean) {
                char c;
                baseViewHolder.setText(C8607R.C8610id.tv_name, payBean.getName());
                baseViewHolder.getView(C8607R.C8610id.f27765ll);
                String type = payBean.getType();
                switch (type.hashCode()) {
                    case 48:
                        if (type.equals("0")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 49:
                        if (type.equals("1")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 50:
                        if (type.equals("2")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 51:
                        if (type.equals("3")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    baseViewHolder.setImageResource(C8607R.C8610id.iv_logo, C8607R.C8609drawable.customerservice);
                } else if (c == 1) {
                    baseViewHolder.setImageResource(C8607R.C8610id.iv_logo, C8607R.C8609drawable.f27759qq);
                } else if (c == 2) {
                    baseViewHolder.setImageResource(C8607R.C8610id.iv_logo, C8607R.C8609drawable.potato_pay);
                } else if (c == 3) {
                    baseViewHolder.setImageResource(C8607R.C8610id.iv_logo, C8607R.C8609drawable.wechat);
                }
            }
        };
        baseQuickAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.-$$Lambda$EverybodyPromoteFragment$cPLJvXhRJZ3SnZFunzAosZPqHnI
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i) {
                EverybodyPromoteFragment.this.m41128a(baseQuickAdapter2, baseQuickAdapter3, view, i);
            }
        });
        this.f30270b.setAdapter(baseQuickAdapter2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41121b(BaseQuickAdapter baseQuickAdapter, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
        m41127a((EverydayPromoteBean.GameListBean) baseQuickAdapter.getData().get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public /* synthetic */ void m41128a(BaseQuickAdapter baseQuickAdapter, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
        char c;
        EverydayPromoteBean.PayBean payBean = (EverydayPromoteBean.PayBean) baseQuickAdapter2.getData().get(i);
        ClipboardManager clipboardManager = (ClipboardManager) this.mContext.getSystemService("clipboard");
        C8932e.m41311a("首页", C9025c.C9074h.f29966a, C9025c.C9074h.f29969d, payBean.getName());
        String type = payBean.getType();
        switch (type.hashCode()) {
            case 48:
                if (type.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (type.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (type.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (type.equals("3")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c == 1) {
                clipboardManager.setText(((EverydayPromoteBean.PayBean) baseQuickAdapter.getData().get(i)).getAccount());
                C10650ay.m36467a("QQ号【" + ((EverydayPromoteBean.PayBean) baseQuickAdapter.getData().get(i)).getAccount() + "】已经复制，需要通过QQ添加好友联系推广客服");
            } else if (c != 2) {
                if (c == 3) {
                    clipboardManager.setText(((EverydayPromoteBean.PayBean) baseQuickAdapter.getData().get(i)).getAccount());
                    C10650ay.m36467a("微信号【" + ((EverydayPromoteBean.PayBean) baseQuickAdapter.getData().get(i)).getAccount() + "】已经复制，需要通过微信搜索微信号联系推广客服");
                }
            } else if (!TextUtils.isEmpty(((EverydayPromoteBean.PayBean) baseQuickAdapter.getData().get(i)).getLink())) {
                openBrower(((EverydayPromoteBean.PayBean) baseQuickAdapter.getData().get(i)).getLink());
            } else {
                C10650ay.m36467a(getString(C8607R.string.cant_get_pt_link));
            }
        } else if (getActivity() != null) {
            showWaitingDialog();
            C10001a.m38465a().m38461a(getActivity(), new C10001a.AbstractC10012a() { // from class: com.one.cucumber.main.EverybodyPromoteFragment.4
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38223a() {
                    EverybodyPromoteFragment.this.hideWaitingDialog();
                }

                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38222a(String str) {
                    EverybodyPromoteFragment.this.hideWaitingDialog();
                    C10650ay.m36467a(str);
                }
            });
        }
    }

    /* renamed from: a */
    private void m41127a(final EverydayPromoteBean.GameListBean gameListBean) {
        C8932e.m41311a("首页", C9025c.C9074h.f29966a, C9025c.C9074h.f29972g, gameListBean.getName());
        View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.dialog_everyday_promote_game, (ViewGroup) null);
        final AlertDialog create = new AlertDialog.Builder(this.mContext).setView(inflate).create();
        create.setCancelable(false);
        Window window = create.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            ((TextView) inflate.findViewById(C8607R.C8610id.tv_title)).setText(gameListBean.getName());
            ((TextView) inflate.findViewById(C8607R.C8610id.tv_back_percent)).setText(getString(C8607R.string.txt_back_percent, gameListBean.getShareProportionStr()));
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_qr_code)).setImageBitmap(C10634ao.m36547a(gameListBean.getLink() + "?t=" + this.f30275g.getMyInviteCode(), 600, BitmapFactory.decodeResource(getResources(), C8607R.mipmap.ic_launcher)));
            create.show();
            Display defaultDisplay = getActivity().getWindowManager().getDefaultDisplay();
            WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
            double width = (double) defaultDisplay.getWidth();
            Double.isNaN(width);
            attributes.width = (int) (width * 0.7d);
            create.getWindow().setAttributes(attributes);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$EverybodyPromoteFragment$1GpdDuMKG0JrAe6gXCRNyQpDOes
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    create.dismiss();
                }
            });
            ((TextView) inflate.findViewById(C8607R.C8610id.tv_copy)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$EverybodyPromoteFragment$LrJKb8AMITnF8KyEEsWaETwVUgw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EverybodyPromoteFragment.this.m41126a(gameListBean, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41126a(EverydayPromoteBean.GameListBean gameListBean, View view) {
        ((ClipboardManager) this.mContext.getSystemService("clipboard")).setText(gameListBean.getLink() + "?t=" + this.f30275g.getMyInviteCode());
        C10650ay.m36467a("复制推广链接成功");
    }
}
