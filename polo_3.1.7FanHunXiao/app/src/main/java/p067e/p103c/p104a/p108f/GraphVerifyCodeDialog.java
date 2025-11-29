package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p260n.p261a.GlideApp;

/* renamed from: e.c.a.f.g0 */
/* loaded from: classes.dex */
public class GraphVerifyCodeDialog extends AbsDialog implements View.OnClickListener {

    /* renamed from: b */
    public ImageView f12770b;

    /* renamed from: c */
    public EditText f12771c;

    /* renamed from: d */
    public TextView f12772d;

    /* renamed from: e */
    public AbstractC4132b f12773e;

    /* compiled from: GraphVerifyCodeDialog.java */
    /* renamed from: e.c.a.f.g0$a */
    /* loaded from: classes.dex */
    public class C4131a extends HttpCallback {
        public C4131a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                GlideApp.m4954a(GraphVerifyCodeDialog.this.f12770b.getContext()).load(JSON.parseObject(str).getString("verifyUrl")).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).into(GraphVerifyCodeDialog.this.f12770b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: GraphVerifyCodeDialog.java */
    /* renamed from: e.c.a.f.g0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4132b {
        /* renamed from: a */
        void mo9915a(String str);
    }

    public GraphVerifyCodeDialog(@NonNull Context context, AbstractC4132b bVar) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f12773e = bVar;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        try {
            m9917c(window);
            m9916h();
            this.f12770b.setOnClickListener(this);
            this.f12772d.setOnClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m9917c(Window window) {
        this.f12770b = (ImageView) window.findViewById(R.id.img_code);
        this.f12771c = (EditText) window.findViewById(R.id.et_input_code);
        this.f12772d = (TextView) window.findViewById(R.id.btn_confirm);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_graph_verify_code;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return (ScreenUtil.m9202b(getContext()) * 3) / 4;
    }

    /* renamed from: h */
    public final void m9916h() {
        HttpUtil.m9667k(new C4131a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_confirm) {
            try {
                String obj = this.f12771c.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    ToastUtil.m9104a("请输入验证码");
                    return;
                }
                if (this.f12773e != null) {
                    this.f12773e.mo9915a(obj);
                }
                dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (view.getId() == R.id.img_code) {
            m9916h();
        }
    }

    public GraphVerifyCodeDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
