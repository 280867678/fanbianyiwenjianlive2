package e.t.a.h.f.b;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.v4.content.ContextCompat;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.SmoothInputLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.m;
import e.t.a.i.e0;
import e.t.a.i.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: InputTextMsgForAudienceDialog.java */
/* loaded from: classes2.dex */
public class a4 extends Dialog implements View.OnTouchListener, SmoothInputLayout.b {

    /* renamed from: b  reason: collision with root package name */
    public EditText f12799b;

    /* renamed from: c  reason: collision with root package name */
    public c f12800c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f12801d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f12802e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f12803f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f12804g;

    /* renamed from: h  reason: collision with root package name */
    public ImageButton f12805h;

    /* renamed from: i  reason: collision with root package name */
    public ImageButton f12806i;
    public ImageButton j;
    public ImageButton k;
    public List<ImageButton> m;
    public boolean n;
    public SmoothInputLayout o;
    public boolean p;
    public String r;
    public boolean s;
    public int t;
    public String v;
    public int w;
    public View x;
    public Context y;
    public int l = 0;
    public int q = ConstantUtils.NO_BAN_TYPE;
    public int u = 15;
    public int z = -1;
    public View.OnClickListener A = new a();

    /* compiled from: InputTextMsgForAudienceDialog.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R$id.ib_nobility) {
                if (a4.this.f12800c != null) {
                    a4.this.f12800c.a(view, 2);
                }
            } else if (view.getId() == R$id.ib_normal) {
                a4.this.o();
            } else if (view.getId() == R$id.ib_guard) {
                if (a4.this.f12800c != null) {
                    a4.this.f12800c.a(view, 1);
                }
            } else if (view.getId() == R$id.ib_trumpet && a4.this.f12800c != null) {
                a4.this.f12800c.a(view, 3);
            }
        }
    }

    /* compiled from: InputTextMsgForAudienceDialog.java */
    /* loaded from: classes2.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (j.a(editable.toString())) {
                a4.this.f12799b.setText(j.b(editable.toString()));
                a4.this.f12799b.setSelection(a4.this.f12799b.getText().length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: InputTextMsgForAudienceDialog.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(View view, int i2);

        void a(String str, int i2);
    }

    public a4(Context context, c cVar) {
        super(context);
        this.y = context;
        this.f12800c = cVar;
        setContentView(R$layout.fq_dialog_input_audience_send_msg);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
        getWindow().setSoftInputMode(20);
        h();
        f();
        d();
        e();
    }

    @Override // com.slzhibo.library.ui.view.widget.SmoothInputLayout.b
    public void a(boolean z) {
    }

    public final void c() {
        this.o.a(true);
    }

    public final void d() {
        a(false, 0);
        this.f12803f.setText(Html.fromHtml(this.y.getString(R$string.trumpet_count_rule)));
        this.l = m.a().a(ConstantUtils.INPUT_TYPE, 0);
        if (this.l == 3) {
            this.l = 0;
        }
        g();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.o.c()) {
            this.o.a();
        }
        this.p = false;
        c();
        m.a().b(ConstantUtils.INPUT_TYPE, this.l);
        super.dismiss();
    }

    public final void e() {
        this.z = e0.a(this.z, (Activity) this.y);
        ((FrameLayout) ((Activity) this.y).findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: e.t.a.h.f.b.g1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                a4.this.k();
            }
        });
    }

    public final void f() {
        this.o.setOnKeyboardChangeListener(this);
        this.f12806i.setOnClickListener(this.A);
        this.k.setOnClickListener(this.A);
        this.j.setOnClickListener(this.A);
        this.f12805h.setOnClickListener(this.A);
        this.f12799b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.t.a.h.f.b.h1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return a4.this.a(textView, i2, keyEvent);
            }
        });
        this.f12799b.addTextChangedListener(new b());
    }

    public final void g() {
        ImageButton imageButton;
        int i2 = this.l;
        if (i2 == 0) {
            this.f12801d.setText(R$string.fq_normal_danmu);
            imageButton = this.j;
        } else if (i2 == 1) {
            imageButton = this.f12806i;
            this.f12801d.setText(R$string.fq_guard_danmu);
        } else if (i2 != 2) {
            imageButton = null;
        } else {
            imageButton = this.k;
            this.f12801d.setText(R$string.fq_nobility_danmu);
        }
        a(imageButton);
        int i3 = this.q;
        if (i3 != 2320) {
            switch (i3) {
                case ConstantUtils.NO_BAN_TYPE /* 2311 */:
                    s();
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /* 2312 */:
                    b(this.r);
                    return;
                case ConstantUtils.ALL_BAN_TYPE /* 2313 */:
                    r();
                    return;
                default:
                    return;
            }
        } else {
            q();
        }
    }

    public final void h() {
        this.x = findViewById(R$id.sil_v_list);
        this.x.setOnTouchListener(this);
        this.f12804g = (TextView) findViewById(R$id.tv_trumpet);
        this.o = (SmoothInputLayout) findViewById(R$id.sil_lyt_content);
        this.o.setOutSideView(this.x);
        this.f12803f = (TextView) findViewById(R$id.tv_trumpet_rule);
        this.f12805h = (ImageButton) findViewById(R$id.ib_trumpet);
        this.f12806i = (ImageButton) findViewById(R$id.ib_guard);
        this.j = (ImageButton) findViewById(R$id.ib_normal);
        this.k = (ImageButton) findViewById(R$id.ib_nobility);
        this.f12802e = (TextView) findViewById(R$id.tv_trumpet_count);
        this.m = new ArrayList();
        this.m.add(this.j);
        this.m.add(this.f12806i);
        this.m.add(this.k);
        this.m.add(this.f12805h);
        this.f12801d = (TextView) findViewById(R$id.tv_input_type);
        this.f12799b = (EditText) findViewById(R$id.et_input_message);
        this.f12799b.setFocusable(true);
        this.f12799b.setFocusableInTouchMode(true);
        this.f12799b.requestFocus();
    }

    public void i() {
        if (!this.n && this.p) {
            dismiss();
        }
    }

    public void j() {
        this.p = true;
        if (this.l == 3) {
            this.n = false;
        }
    }

    public /* synthetic */ void k() {
        int a2 = e0.a(this.z, (Activity) this.y);
        if (this.z != a2) {
            this.z = a2;
            int i2 = this.z;
            if (i2 > 0) {
                this.o.b(i2);
                j();
                return;
            }
            this.o.setKeyboardBoolean(false);
            i();
        }
    }

    public void l() {
        List<ImageButton> list = this.m;
        if (list != null) {
            list.clear();
            this.m = null;
        }
        if (this.f12800c != null) {
            this.f12800c = null;
        }
        EditText editText = this.f12799b;
        if (editText != null) {
            editText.clearFocus();
            this.f12799b.setOnEditorActionListener(null);
        }
    }

    public void m() {
        this.l = 1;
        p();
    }

    public void n() {
        this.l = 2;
        p();
    }

    public void o() {
        this.l = 0;
        p();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() != R$id.sil_v_list) {
            return false;
        }
        this.o.a(true);
        this.o.a();
        dismiss();
        return false;
    }

    public final void p() {
        this.o.setNoSaveHeight(false);
        this.f12804g.setVisibility(8);
        this.n = false;
        t();
        g();
    }

    public void q() {
        this.q = ConstantUtils.SUPER_BAN_TYPE;
        a(this.y.getString(R$string.fq_super_manager));
    }

    public void r() {
        this.q = ConstantUtils.ALL_BAN_TYPE;
        if (this.l != 3) {
            a(this.y.getString(R$string.fq_text_input_banned_hint));
        }
    }

    public final void s() {
        if (this.f12799b != null) {
            int i2 = 53;
            if (AppUtils.isAudience(this.v) && !AppUtils.isNobilityUser() && !AppUtils.isGuardUser(this.t) && this.w < this.u) {
                i2 = 10;
            }
            int i3 = this.l;
            String str = "";
            if (i3 != 0) {
                if (i3 == 1) {
                    str = this.y.getString(R$string.fq_send_danmu_tips);
                    this.f12799b.setText(str);
                } else if (i3 == 2) {
                    str = this.y.getString(R$string.fq_send_danmu_nobility_tips);
                    this.f12799b.setText(str);
                } else if (i3 == 3) {
                    i2 = 20;
                }
                i2 = 15;
            } else {
                this.f12799b.setText(str);
                str = this.y.getString(R$string.fq_text_input_hint);
            }
            this.f12799b.setHint(str);
            this.f12799b.setFocusableInTouchMode(true);
            this.f12799b.setFocusable(true);
            this.f12799b.requestFocus();
            this.f12799b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i2)});
            this.f12799b.setTextColor(ContextCompat.getColor(this.y, R$color.fq_colorBlack));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
        if (r0 != 3) goto L_0x0068;
     */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show() {
        /*
            r6 = this;
            boolean r0 = r6.s
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0025
            android.widget.ImageButton r0 = r6.f12805h
            r6.a(r0)
            r6.s = r4
            r6.n = r3
            r6.l = r1
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.o
            r0.settShowInputPane(r3)
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.o
            r0.setNoSaveHeight(r3)
            android.view.Window r0 = r6.getWindow()
            r0.setSoftInputMode(r2)
            goto L_0x007b
        L_0x0025:
            int r0 = r6.l
            r5 = 8
            if (r0 == 0) goto L_0x005e
            if (r0 == r3) goto L_0x004b
            if (r0 == r2) goto L_0x0032
            if (r0 == r1) goto L_0x005e
            goto L_0x0068
        L_0x0032:
            com.slzhibo.library.utils.UserInfoManager r0 = com.slzhibo.library.utils.UserInfoManager.getInstance()
            int r0 = r0.getNobilityType()
            boolean r0 = com.slzhibo.library.utils.AppUtils.highThanBoJue(r0)
            if (r0 != 0) goto L_0x0042
            r6.l = r4
        L_0x0042:
            android.widget.TextView r0 = r6.f12804g
            r0.setVisibility(r5)
            r6.g()
            goto L_0x0068
        L_0x004b:
            int r0 = r6.t
            boolean r0 = com.slzhibo.library.utils.AppUtils.isGuardUser(r0)
            if (r0 != 0) goto L_0x0055
            r6.l = r4
        L_0x0055:
            android.widget.TextView r0 = r6.f12804g
            r0.setVisibility(r5)
            r6.g()
            goto L_0x0068
        L_0x005e:
            r6.l = r4
            android.widget.TextView r0 = r6.f12804g
            r0.setVisibility(r5)
            r6.g()
        L_0x0068:
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.o
            r0.settShowInputPane(r4)
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.o
            r0.setNoSaveHeight(r4)
            android.view.Window r0 = r6.getWindow()
            r1 = 20
            r0.setSoftInputMode(r1)
        L_0x007b:
            super.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.b.a4.show():void");
    }

    public final void t() {
        this.o.f();
    }

    public void a(boolean z, int i2) {
        this.f12802e.setText(Html.fromHtml(this.y.getString(z ? R$string.trumpet_count_status_normal : R$string.trumpet_count_status_freeze, String.valueOf(i2))));
    }

    public void b(boolean z) {
        this.s = z;
        show();
    }

    public void c(String str) {
        this.v = str;
    }

    public void a(View view) {
        int i2 = this.q;
        if (i2 != 2320) {
            switch (i2) {
                case ConstantUtils.NO_BAN_TYPE /* 2311 */:
                    break;
                default:
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /* 2312 */:
                case ConstantUtils.ALL_BAN_TYPE /* 2313 */:
                    this.f12799b.setText("");
                    break;
            }
            this.l = 3;
            s();
        }
        this.f12804g.setVisibility(0);
        this.n = true;
        this.f12801d.setText(R$string.fq_trumpet_danmu);
        this.l = 3;
        if (!this.s) {
            this.o.b(false);
        }
        if (view instanceof ImageButton) {
            a((ImageButton) view);
        }
    }

    public void b(int i2) {
        this.u = i2;
    }

    public void b() {
        this.q = ConstantUtils.NO_BAN_TYPE;
        a();
    }

    public void b(String str) {
        this.q = ConstantUtils.NORMAL_BAN_TYPE;
        this.r = str;
        String format = String.format(this.y.getString(R$string.fq_banned_time_to), str);
        if (this.l != 3) {
            a(format);
        }
    }

    public void d(String str) {
        this.w = NumberUtils.string2int(str);
    }

    public final void a(ImageButton imageButton) {
        Iterator<ImageButton> it = this.m.iterator();
        while (it.hasNext()) {
            ImageButton next = it.next();
            next.setSelected(next == imageButton);
        }
    }

    public /* synthetic */ boolean a(TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            String trim = this.f12799b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                return true;
            }
            c cVar = this.f12800c;
            if (cVar == null) {
                return false;
            }
            cVar.a(trim, this.l);
            this.f12799b.setText("");
            dismiss();
            return false;
        } else if (i2 != 4) {
            return false;
        } else {
            dismiss();
            return false;
        }
    }

    public final void a() {
        s();
    }

    public void a(int i2) {
        this.t = i2;
    }

    public final void a(String str) {
        EditText editText = this.f12799b;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(53)});
            this.f12799b.setText(str);
            this.f12799b.setTextColor(ContextCompat.getColor(this.y, R$color.fq_colorPrimary));
            this.f12799b.setFocusable(false);
            this.f12799b.setFocusableInTouchMode(false);
        }
    }
}
