package com.slzhibo.library.p018ui.view.dialog;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.p017db.MsgDetailListEntity;
import com.slzhibo.library.model.p017db.MsgListEntity;
import com.slzhibo.library.model.p017db.ShortcutItemEntity;
import com.slzhibo.library.p018ui.adapter.MsgDetailListAdapter;
import com.slzhibo.library.p018ui.adapter.MsgListAdapter;
import com.slzhibo.library.p018ui.view.dialog.PrivateMsgDialog;
import com.slzhibo.library.p018ui.view.dialog.ShortcutPopDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.PrivateMsgTipsView;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.DBUtils;
import p067e.p304t.p305a.p432i.SoftKeyboardUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog */
/* loaded from: classes2.dex */
public class PrivateMsgDialog extends BaseBottomDialogFragment {

    /* renamed from: P */
    public static String f7147P = "CONTENT_TYPE_KEY";

    /* renamed from: Q */
    public static String f7148Q = "TARGET_ID_KEY";

    /* renamed from: R */
    public static String f7149R = "TARGET_NAME_KEY";

    /* renamed from: S */
    public static String f7150S = "TYPE_FORM_ANCHOR";

    /* renamed from: T */
    public static String f7151T = "TYPE_SOCKET_STATUS";

    /* renamed from: B */
    public MsgListEntity f7153B;

    /* renamed from: C */
    public List<MsgListEntity> f7154C;

    /* renamed from: D */
    public List<MsgDetailListEntity> f7155D;

    /* renamed from: E */
    public ShortcutPopDialog f7156E;

    /* renamed from: F */
    public String f7157F;

    /* renamed from: J */
    public ViewStub f7161J;

    /* renamed from: K */
    public View f7162K;

    /* renamed from: L */
    public TextView f7163L;

    /* renamed from: M */
    public TextView f7164M;

    /* renamed from: N */
    public boolean f7165N;

    /* renamed from: O */
    public AbstractC2620o f7166O;

    /* renamed from: f */
    public FrameLayout f7167f;

    /* renamed from: g */
    public ImageView f7168g;

    /* renamed from: h */
    public ImageView f7169h;

    /* renamed from: i */
    public TextView f7170i;

    /* renamed from: j */
    public TextView f7171j;

    /* renamed from: k */
    public RecyclerView f7172k;

    /* renamed from: l */
    public LinearLayout f7173l;

    /* renamed from: m */
    public LinearLayout f7174m;

    /* renamed from: n */
    public RecyclerView f7175n;

    /* renamed from: o */
    public EditText f7176o;

    /* renamed from: p */
    public TextView f7177p;

    /* renamed from: q */
    public ImageView f7178q;

    /* renamed from: r */
    public LinearLayout f7179r;

    /* renamed from: s */
    public TextView f7180s;

    /* renamed from: t */
    public EditText f7181t;

    /* renamed from: u */
    public TextView f7182u;

    /* renamed from: v */
    public Html5WebView f7183v;

    /* renamed from: w */
    public ClipboardManager f7184w;

    /* renamed from: y */
    public MsgListAdapter f7186y;

    /* renamed from: z */
    public MsgDetailListAdapter f7187z;

    /* renamed from: x */
    public int f7185x = 1;

    /* renamed from: A */
    public List<MsgDetailListEntity> f7152A = new ArrayList();

    /* renamed from: G */
    public String f7158G = "";

    /* renamed from: H */
    public String f7159H = "";

    /* renamed from: I */
    public boolean f7160I = false;

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2605a implements View.OnClickListener {
        public View$OnClickListenerC2605a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PrivateMsgDialog.this.f7164M.setVisibility(4);
            PrivateMsgDialog.this.f7163L.setText(PrivateMsgDialog.this.getString(R$string.fq_conning_socket));
            AbstractC2620o oVar = PrivateMsgDialog.this.f7166O;
            if (oVar != null) {
                oVar.mo15194l();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$b */
    /* loaded from: classes2.dex */
    public class C2606b extends SimpleRxObserver<List<MsgListEntity>> {
        public C2606b() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            PrivateMsgDialog.this.m15240H();
        }

        public void accept(List<MsgListEntity> list) {
            PrivateMsgDialog.this.f7154C = list;
            PrivateMsgDialog.this.f7186y.setNewData(PrivateMsgDialog.this.f7154C);
            PrivateMsgDialog.this.m15241F();
            PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
            privateMsgDialog.m15221d(!privateMsgDialog.f7165N);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$c */
    /* loaded from: classes2.dex */
    public class C2607c extends SimpleRxObserver<List<MsgDetailListEntity>> {
        public C2607c() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            PrivateMsgDialog.this.m15240H();
        }

        public void accept(List<MsgDetailListEntity> list) {
            if (list != null) {
                PrivateMsgDialog.this.f7155D = list;
                PrivateMsgDialog.this.f7187z.setNewData(PrivateMsgDialog.this.f7155D);
                ((LinearLayoutManager) PrivateMsgDialog.this.f7175n.getLayoutManager()).scrollToPositionWithOffset(PrivateMsgDialog.this.f7155D.size() - 1, 0);
                PrivateMsgDialog.this.m15241F();
                PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                privateMsgDialog.m15221d(!privateMsgDialog.f7165N);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$d */
    /* loaded from: classes2.dex */
    public class C2608d extends SimpleRxObserver<H5WebDataEntity> {
        public C2608d() {
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                PrivateMsgDialog.this.m15241F();
                PrivateMsgDialog.this.f7183v.m14372a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            PrivateMsgDialog.this.m15240H();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$e */
    /* loaded from: classes2.dex */
    public class C2609e extends ServerResultFunction<H5WebDataEntity> {
        public C2609e(PrivateMsgDialog privateMsgDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2611g implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$g$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2612a implements View.OnClickListener {
            public View$OnClickListenerC2612a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DBUtils.m1549b();
                PrivateMsgDialog.this.f7154C.clear();
                PrivateMsgDialog.this.f7186y.notifyDataSetChanged();
            }
        }

        public View$OnClickListenerC2611g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PrivateMsgDialog.this.f7185x == 1) {
                if (DBUtils.m1521i()) {
                    SureCancelDialog.m14652a(PrivateMsgDialog.this.getString(R$string.fq_msg_list), PrivateMsgDialog.this.getString(R$string.fq_sure_clear_all_msg_record), PrivateMsgDialog.this.getString(R$string.fq_btn_cancel), PrivateMsgDialog.this.getString(R$string.fq_btn_confirm), R$color.fq_text_black, new View$OnClickListenerC2612a()).show(PrivateMsgDialog.this.getFragmentManager());
                }
            } else if (PrivateMsgDialog.this.f7185x == 2 || PrivateMsgDialog.this.f7185x == 4) {
                SoftKeyboardUtils.m1630a(PrivateMsgDialog.this.f7176o);
                PrivateMsgDialog.this.f7185x = 1;
                PrivateMsgDialog.this.m15204t();
            } else if (PrivateMsgDialog.this.f7185x == 3) {
                SoftKeyboardUtils.m1630a(PrivateMsgDialog.this.f7181t);
                PrivateMsgDialog.this.f7185x = 2;
                PrivateMsgDialog.this.m15204t();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$h */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC2613h implements View.OnTouchListener {
        public View$OnTouchListenerC2613h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 1) {
                return false;
            }
            SoftKeyboardUtils.m1630a(PrivateMsgDialog.this.f7176o);
            return false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$i */
    /* loaded from: classes2.dex */
    public class C2614i implements BaseQuickAdapter.OnItemLongClickListener {
        public C2614i() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
        public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MsgDetailListEntity msgDetailListEntity = (MsgDetailListEntity) baseQuickAdapter.getItem(i);
            if (msgDetailListEntity == null) {
                return false;
            }
            if (PrivateMsgDialog.this.f7184w == null) {
                PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                privateMsgDialog.f7184w = (ClipboardManager) privateMsgDialog.mContext.getSystemService("clipboard");
            }
            PrivateMsgDialog.this.f7184w.setPrimaryClip(ClipData.newPlainText("text/plain", msgDetailListEntity.msg));
            PrivateMsgDialog.this.showToast(R$string.fq_copy_success);
            return false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2615j implements View.OnClickListener {
        public View$OnClickListenerC2615j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PrivateMsgDialog.this.m15244A();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$k */
    /* loaded from: classes2.dex */
    public class C2616k implements TextView.OnEditorActionListener {
        public C2616k() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return true;
            }
            PrivateMsgDialog.this.m15244A();
            return true;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$l */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2617l implements View.OnClickListener {
        public View$OnClickListenerC2617l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PrivateMsgDialog.this.f7156E != null && !PrivateMsgDialog.this.f7156E.m13556e()) {
                PrivateMsgDialog.this.f7156E.m13558d(PrivateMsgDialog.this.f7174m);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$m */
    /* loaded from: classes2.dex */
    public class C2618m implements TextView.OnEditorActionListener {
        public C2618m() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 6) {
                return true;
            }
            PrivateMsgDialog.this.m15199w();
            return true;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$n */
    /* loaded from: classes2.dex */
    public class C2619n extends SimpleRxObserver<CharSequence> {
        public C2619n() {
        }

        /* renamed from: a */
        public void accept(CharSequence charSequence) {
            int length = charSequence.toString().length();
            if (length <= 20) {
                PrivateMsgDialog.this.f7182u.setText(length + "/20");
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$o */
    /* loaded from: classes2.dex */
    public interface AbstractC2620o {
        /* renamed from: a */
        void mo15195a(MsgDetailListEntity msgDetailListEntity);

        /* renamed from: l */
        void mo15194l();
    }

    public static PrivateMsgDialog newInstance(boolean z) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putInt(f7147P, 1);
        bundle.putBoolean(f7151T, z);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    /* renamed from: A */
    public final void m15244A() {
        String trim = this.f7176o.getEditableText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(getString(R$string.fq_msg_not_allow_empty));
        } else if (trim.length() > 52) {
            showToast(getString(R$string.fq_private_msg_length));
        } else {
            MsgDetailListEntity a = m15230a(trim);
            this.f7176o.setText("");
            AbstractC2620o oVar = this.f7166O;
            if (oVar != null) {
                oVar.mo15195a(a);
            }
        }
    }

    /* renamed from: D */
    public final void m15243D() {
        Observable.m503a(DBUtils.m1537c(UserInfoManager.getInstance().getUserId(), this.f7157F)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2607c());
    }

    /* renamed from: E */
    public final void m15242E() {
        Observable.m503a(DBUtils.m1535d()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2606b());
    }

    /* renamed from: F */
    public final void m15241F() {
        int i = 4;
        this.f7171j.setVisibility(4);
        this.f7172k.setVisibility(this.f7185x == 1 ? 0 : 4);
        this.f7173l.setVisibility(this.f7185x == 2 ? 0 : 4);
        this.f7179r.setVisibility(this.f7185x == 3 ? 0 : 4);
        Html5WebView html5WebView = this.f7183v;
        if (this.f7185x == 4) {
            i = 0;
        }
        html5WebView.setVisibility(i);
    }

    /* renamed from: H */
    public final void m15240H() {
        this.f7171j.setVisibility(0);
        this.f7172k.setVisibility(4);
        this.f7173l.setVisibility(4);
        this.f7179r.setVisibility(4);
        this.f7183v.setVisibility(4);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7160I = bundle.getBoolean(f7150S);
        this.f7185x = bundle.getInt(f7147P, 1);
        this.f7157F = bundle.getString(f7148Q);
        this.f7158G = bundle.getString(f7149R);
        this.f7165N = bundle.getBoolean(f7151T);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.5d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_private_msg;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        this.f7167f.setOnClickListener(new View$OnClickListenerC2611g());
        this.f7175n.setOnTouchListener(new View$OnTouchListenerC2613h());
        this.f7169h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateMsgDialog.this.m15239a(view2);
            }
        });
        this.f7186y.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.h2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                PrivateMsgDialog.this.m15231a(baseQuickAdapter, view2, i);
            }
        });
        this.f7187z.setOnItemLongClickListener(new C2614i());
        this.f7177p.setOnClickListener(new View$OnClickListenerC2615j());
        this.f7176o.setOnEditorActionListener(new C2616k());
        this.f7178q.setOnClickListener(new View$OnClickListenerC2617l());
        this.f7180s.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateMsgDialog.this.m15226b(view2);
            }
        });
        this.f7181t.setOnEditorActionListener(new C2618m());
        RxTextView.m2837a(this.f7181t).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).m508a(bindToLifecycle()).mo118a(new C2619n());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7167f = (FrameLayout) view.findViewById(R$id.fl_left_icon);
        this.f7170i = (TextView) view.findViewById(R$id.tv_title);
        this.f7168g = (ImageView) view.findViewById(R$id.iv_left_icon);
        this.f7169h = (ImageView) view.findViewById(R$id.iv_right_icon);
        this.f7171j = (TextView) view.findViewById(R$id.tv_loading);
        this.f7172k = (RecyclerView) view.findViewById(R$id.rv_msg_list);
        this.f7175n = (RecyclerView) view.findViewById(R$id.rv_msg_detail_list);
        this.f7186y = new MsgListAdapter(R$layout.fq_item_list_msg_center);
        this.f7187z = new MsgDetailListAdapter(this.f7152A);
        this.f7173l = (LinearLayout) view.findViewById(R$id.ll_msg_detail_root);
        this.f7174m = (LinearLayout) view.findViewById(R$id.ll_msg_send_bg);
        this.f7176o = (EditText) view.findViewById(R$id.et_msg_detail);
        this.f7177p = (TextView) view.findViewById(R$id.tv_msg_detail_send);
        this.f7178q = (ImageView) view.findViewById(R$id.iv_shortcut);
        this.f7179r = (LinearLayout) view.findViewById(R$id.ll_msg_shortcut_root);
        this.f7180s = (TextView) view.findViewById(R$id.tv_save);
        this.f7182u = (TextView) view.findViewById(R$id.tv_length);
        this.f7181t = (EditText) view.findViewById(R$id.et_msg_shortcut_detail);
        this.f7183v = (Html5WebView) view.findViewById(R$id.web_view);
        this.f7161J = (ViewStub) view.findViewById(R$id.view_stub);
        this.f7183v.getSettings().setLoadWithOverviewMode(false);
        this.f7183v.getSettings().setUseWideViewPort(false);
        m15207r();
        m15201v();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m15204t();
    }

    /* renamed from: w */
    public final void m15199w() {
        String trim = this.f7181t.getEditableText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(R$string.fq_create_shortcut_not_empty);
            return;
        }
        SoftKeyboardUtils.m1630a(this.f7181t);
        ShortcutItemEntity shortcutItemEntity = new ShortcutItemEntity();
        shortcutItemEntity.userId = UserInfoManager.getInstance().getUserId();
        shortcutItemEntity.content = trim;
        shortcutItemEntity.createTime = String.valueOf(System.currentTimeMillis());
        DBUtils.m1565a(shortcutItemEntity);
        showToast(R$string.fq_achieve_save_success);
        ShortcutPopDialog shortcutPopDialog = this.f7156E;
        if (shortcutPopDialog != null) {
            shortcutPopDialog.m14997a(shortcutItemEntity);
        }
        this.f7181t.setText("");
        this.f7185x = 2;
        m15204t();
    }

    /* renamed from: x */
    public final void m15198x() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_PRIVATE_MSG)).m484c(new C2609e(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2608d());
    }

    /* renamed from: d */
    public void m15221d(boolean z) {
        this.f7165N = !z;
        if (z) {
            View view = this.f7162K;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f7162K == null) {
            this.f7162K = this.f7161J.inflate();
            this.f7163L = (TextView) this.f7162K.findViewById(R$id.tv_reconn_tip);
            this.f7164M = (TextView) this.f7162K.findViewById(R$id.tv_click_reconn);
            this.f7164M.setOnClickListener(new View$OnClickListenerC2605a());
        }
        this.f7162K.setVisibility(0);
        this.f7163L.setText(getString(R$string.fq_socket_conn_error));
        this.f7164M.setVisibility(0);
    }

    /* renamed from: r */
    public final void m15207r() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.f7172k.setLayoutManager(linearLayoutManager);
        this.f7172k.setHasFixedSize(true);
        this.f7186y.bindToRecyclerView(this.f7172k);
        this.f7172k.setItemAnimator(null);
        this.f7186y.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 49));
        this.f7172k.setAdapter(this.f7186y);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext);
        linearLayoutManager2.setAutoMeasureEnabled(false);
        linearLayoutManager2.setOrientation(1);
        this.f7175n.setLayoutManager(linearLayoutManager2);
        this.f7175n.setHasFixedSize(true);
        this.f7175n.addItemDecoration(new RVDividerListMsg(this.mContext, 17170445));
        this.f7187z.addHeaderView(new PrivateMsgTipsView(this.mContext, this.f7160I));
        this.f7187z.bindToRecyclerView(this.f7175n);
        this.f7175n.setAdapter(this.f7187z);
    }

    /* renamed from: t */
    public final void m15204t() {
        int i = this.f7185x;
        int i2 = 0;
        if (i == 1) {
            this.f7170i.setText(R$string.fq_msg_center);
            this.f7168g.setImageResource(R$drawable.fq_ic_delete);
            this.f7169h.setVisibility(0);
            this.f7180s.setVisibility(8);
            m15242E();
        } else if (i == 2) {
            this.f7170i.setText(this.f7158G);
            this.f7168g.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f7169h.setVisibility(8);
            this.f7180s.setVisibility(8);
            ImageView imageView = this.f7178q;
            if (!this.f7160I) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            m15243D();
        } else if (i == 3) {
            this.f7170i.setText(R$string.fq_create_shortcut);
            this.f7168g.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f7169h.setVisibility(8);
            this.f7180s.setVisibility(0);
            m15241F();
        } else if (i == 4) {
            this.f7170i.setText(R$string.fq_msg_center_desc);
            this.f7168g.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f7169h.setVisibility(8);
            this.f7180s.setVisibility(8);
            m15198x();
        }
    }

    /* renamed from: v */
    public final void m15201v() {
        String[] stringArray;
        this.f7156E = new ShortcutPopDialog(this);
        this.f7156E.m14996a(new C2610f()).m13560d(0).m13528q(48);
        ArrayList arrayList = new ArrayList();
        for (String str : this.mContext.getResources().getStringArray(R$array.fq_private_msg_shortcut_tips)) {
            ShortcutItemEntity shortcutItemEntity = new ShortcutItemEntity();
            shortcutItemEntity.content = str;
            arrayList.add(shortcutItemEntity);
        }
        arrayList.addAll(DBUtils.m1531e());
        this.f7156E.m14994a(arrayList);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PrivateMsgDialog$f */
    /* loaded from: classes2.dex */
    public class C2610f implements ShortcutPopDialog.AbstractC2714a {
        public C2610f() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.ShortcutPopDialog.AbstractC2714a
        /* renamed from: a */
        public void mo14990a(ShortcutItemEntity shortcutItemEntity) {
            MsgDetailListEntity a = PrivateMsgDialog.this.m15230a(shortcutItemEntity.content);
            AbstractC2620o oVar = PrivateMsgDialog.this.f7166O;
            if (oVar != null) {
                oVar.mo15195a(a);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.ShortcutPopDialog.AbstractC2714a
        /* renamed from: a */
        public void mo14991a() {
            PrivateMsgDialog.this.f7185x = 3;
            PrivateMsgDialog.this.m15204t();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m15226b(View view) {
        m15199w();
    }

    /* renamed from: a */
    public static PrivateMsgDialog m15227a(boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putBoolean(f7150S, z);
        bundle.putInt(f7147P, 1);
        bundle.putBoolean(f7151T, z2);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    /* renamed from: a */
    public static PrivateMsgDialog m15228a(String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putBoolean(f7150S, true);
        bundle.putInt(f7147P, 2);
        bundle.putString(f7148Q, str2);
        bundle.putString(f7149R, str);
        bundle.putBoolean(f7151T, z);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15239a(View view) {
        this.f7185x = 4;
        m15204t();
    }

    /* renamed from: a */
    public /* synthetic */ void m15231a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f7153B = (MsgListEntity) baseQuickAdapter.getItem(i);
        MsgListEntity msgListEntity = this.f7153B;
        if (msgListEntity != null) {
            this.f7157F = msgListEntity.targetId;
            String str = "";
            this.f7158G = msgListEntity.getLastMsgDetailListEntity() == null ? str : this.f7153B.getLastMsgDetailListEntity().targetName;
            if (this.f7153B.getLastMsgDetailListEntity() != null) {
                str = this.f7153B.getLastMsgDetailListEntity().targetAvatar;
            }
            this.f7159H = str;
            this.f7185x = 2;
            m15204t();
        }
    }

    /* renamed from: a */
    public final MsgDetailListEntity m15230a(String str) {
        MsgDetailListEntity msgDetailListEntity = new MsgDetailListEntity();
        msgDetailListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgDetailListEntity.targetId = this.f7157F;
        msgDetailListEntity.targetAvatar = this.f7159H;
        msgDetailListEntity.targetName = this.f7158G;
        msgDetailListEntity.msg = str;
        msgDetailListEntity.type = 1;
        msgDetailListEntity.time = String.valueOf(System.currentTimeMillis());
        msgDetailListEntity.status = -1;
        msgDetailListEntity.messageId = UUID.randomUUID().toString().replaceAll("-", "") + System.currentTimeMillis();
        DBUtils.m1568a(msgDetailListEntity);
        MsgListEntity msgListEntity = new MsgListEntity();
        msgListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgListEntity.appId = UserInfoManager.getInstance().getAppId();
        msgListEntity.targetId = this.f7157F;
        msgListEntity.time = String.valueOf(System.currentTimeMillis());
        DBUtils.m1567a(msgListEntity);
        this.f7187z.m16973a(msgDetailListEntity);
        return msgDetailListEntity;
    }

    /* renamed from: a */
    public void m15229a(String str, String str2) {
        MsgDetailListAdapter msgDetailListAdapter = this.f7187z;
        if (msgDetailListAdapter != null) {
            msgDetailListAdapter.m16970a(str, NumberUtils.string2int(str2));
        }
    }

    /* renamed from: a */
    public void m15237a(AbstractC2620o oVar) {
        this.f7166O = oVar;
    }

    /* renamed from: a */
    public void m15238a(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        int i = this.f7185x;
        if (i == 1) {
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f7154C.size()) {
                    break;
                } else if (TextUtils.equals(this.f7154C.get(i2).targetId, msgListEntity.targetId)) {
                    MsgListAdapter msgListAdapter = this.f7186y;
                    msgListAdapter.notifyItemChanged(i2 + msgListAdapter.getHeaderLayoutCount());
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (!z) {
                this.f7186y.m16966a(msgListEntity);
            }
        } else if (i == 2 && TextUtils.equals(this.f7157F, msgDetailListEntity.targetId)) {
            this.f7187z.m16973a(msgDetailListEntity);
        }
    }
}
