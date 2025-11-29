package e.c.a.f;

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
import e.c.a.i.d;
import e.f.a.d.e0;
import e.f.a.d.m0;
import me.pzyhe.gdlrup.R;

/* compiled from: GraphVerifyCodeDialog.java */
/* loaded from: classes.dex */
public class g0 extends e.f.a.a.a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f8356b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f8357c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8358d;

    /* renamed from: e  reason: collision with root package name */
    public b f8359e;

    /* compiled from: GraphVerifyCodeDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                e.n.a.b.a(g0.this.f8356b.getContext()).load(JSON.parseObject(str).getString("verifyUrl")).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).into(g0.this.f8356b);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: GraphVerifyCodeDialog.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str);
    }

    public g0(@NonNull Context context, b bVar) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f8359e = bVar;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        try {
            c(window);
            h();
            this.f8356b.setOnClickListener(this);
            this.f8358d.setOnClickListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(Window window) {
        this.f8356b = (ImageView) window.findViewById(R.id.img_code);
        this.f8357c = (EditText) window.findViewById(R.id.et_input_code);
        this.f8358d = (TextView) window.findViewById(R.id.btn_confirm);
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_graph_verify_code;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return (e0.b(getContext()) * 3) / 4;
    }

    public final void h() {
        d.k(new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_confirm) {
            try {
                String obj = this.f8357c.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    m0.a("请输入验证码");
                    return;
                }
                if (this.f8359e != null) {
                    this.f8359e.a(obj);
                }
                dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (view.getId() == R.id.img_code) {
            h();
        }
    }

    public g0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
