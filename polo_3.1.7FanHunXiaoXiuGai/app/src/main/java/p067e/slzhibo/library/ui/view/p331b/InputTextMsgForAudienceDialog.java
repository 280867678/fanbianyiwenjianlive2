package p067e.slzhibo.library.ui.view.p331b;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.p001v4.content.ContextCompat;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.blankj.utilcode.util.SPUtils;
import p067e.slzhibo.library.utils.EmojiFilter;
import p067e.slzhibo.library.utils.SystemUtils;

/* renamed from: e.t.a.h.f.b.a4 */
/* loaded from: classes2.dex */
public class InputTextMsgForAudienceDialog extends Dialog implements View.OnTouchListener, SmoothInputLayout.AbstractC2848b {

    /* renamed from: b */
    public EditText f18600b;

    /* renamed from: c */
    public AbstractC5577c f18601c;

    /* renamed from: d */
    public TextView f18602d;

    /* renamed from: e */
    public TextView f18603e;

    /* renamed from: f */
    public TextView f18604f;

    /* renamed from: g */
    public TextView f18605g;

    /* renamed from: h */
    public ImageButton f18606h;

    /* renamed from: i */
    public ImageButton f18607i;

    /* renamed from: j */
    public ImageButton f18608j;

    /* renamed from: k */
    public ImageButton f18609k;

    /* renamed from: m */
    public List<ImageButton> f18611m;

    /* renamed from: n */
    public boolean f18612n;

    /* renamed from: o */
    public SmoothInputLayout f18613o;

    /* renamed from: p */
    public boolean f18614p;

    /* renamed from: r */
    public String f18616r;

    /* renamed from: s */
    public boolean f18617s;

    /* renamed from: t */
    public int f18618t;

    /* renamed from: v */
    public String f18620v;

    /* renamed from: w */
    public int f18621w;

    /* renamed from: x */
    public View f18622x;

    /* renamed from: y */
    public Context f18623y;

    /* renamed from: l */
    public int f18610l = 0;

    /* renamed from: q */
    public int f18615q = ConstantUtils.NO_BAN_TYPE;

    /* renamed from: u */
    public int f18619u = 15;

    /* renamed from: z */
    public int f18624z = -1;

    /* renamed from: A */
    public View.OnClickListener f18599A = new View$OnClickListenerC5575a();

    /* compiled from: InputTextMsgForAudienceDialog.java */
    /* renamed from: e.t.a.h.f.b.a4$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5575a implements View.OnClickListener {
        public View$OnClickListenerC5575a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R$id.ib_nobility) {
                if (InputTextMsgForAudienceDialog.this.f18601c != null) {
                    InputTextMsgForAudienceDialog.this.f18601c.mo3448a(view, 2);
                }
            } else if (view.getId() == R$id.ib_normal) {
                InputTextMsgForAudienceDialog.this.m3454o();
            } else if (view.getId() == R$id.ib_guard) {
                if (InputTextMsgForAudienceDialog.this.f18601c != null) {
                    InputTextMsgForAudienceDialog.this.f18601c.mo3448a(view, 1);
                }
            } else if (view.getId() == R$id.ib_trumpet && InputTextMsgForAudienceDialog.this.f18601c != null) {
                InputTextMsgForAudienceDialog.this.f18601c.mo3448a(view, 3);
            }
        }
    }

    /* compiled from: InputTextMsgForAudienceDialog.java */
    /* renamed from: e.t.a.h.f.b.a4$b */
    /* loaded from: classes2.dex */
    public class C5576b implements TextWatcher {
        public C5576b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (EmojiFilter.m1470a(editable.toString())) {
                InputTextMsgForAudienceDialog.this.f18600b.setText(EmojiFilter.m1469b(editable.toString()));
                InputTextMsgForAudienceDialog.this.f18600b.setSelection(InputTextMsgForAudienceDialog.this.f18600b.getText().length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: InputTextMsgForAudienceDialog.java */
    /* renamed from: e.t.a.h.f.b.a4$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5577c {
        /* renamed from: a */
        void mo3448a(View view, int i);

        /* renamed from: a */
        void mo3447a(String str, int i);
    }

    public InputTextMsgForAudienceDialog(Context context, AbstractC5577c cVar) {
        super(context);
        this.f18623y = context;
        this.f18601c = cVar;
        setContentView(R$layout.fq_dialog_input_audience_send_msg);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
        getWindow().setSoftInputMode(20);
        m3461h();
        m3463f();
        m3466d();
        m3464e();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.SmoothInputLayout.AbstractC2848b
    /* renamed from: a */
    public void mo3475a(boolean z) {
    }

    /* renamed from: c */
    public final void m3468c() {
        this.f18613o.m14314a(true);
    }

    /* renamed from: d */
    public final void m3466d() {
        m3474a(false, 0);
        this.f18604f.setText(Html.fromHtml(this.f18623y.getString(R$string.trumpet_count_rule)));
        this.f18610l = SPUtils.m10252a().m10250a(ConstantUtils.INPUT_TYPE, 0);
        if (this.f18610l == 3) {
            this.f18610l = 0;
        }
        m3462g();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.f18613o.m14310c()) {
            this.f18613o.m14317a();
        }
        this.f18614p = false;
        m3468c();
        SPUtils.m10252a().m10241b(ConstantUtils.INPUT_TYPE, this.f18610l);
        super.dismiss();
    }

    /* renamed from: e */
    public final void m3464e() {
        this.f18624z = SystemUtils.m1598a(this.f18624z, (Activity) this.f18623y);
        ((FrameLayout) ((Activity) this.f18623y).findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: e.t.a.h.f.b.g1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                InputTextMsgForAudienceDialog.this.m3458k();
            }
        });
    }

    /* renamed from: f */
    public final void m3463f() {
        this.f18613o.setOnKeyboardChangeListener(this);
        this.f18607i.setOnClickListener(this.f18599A);
        this.f18609k.setOnClickListener(this.f18599A);
        this.f18608j.setOnClickListener(this.f18599A);
        this.f18606h.setOnClickListener(this.f18599A);
        this.f18600b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.t.a.h.f.b.h1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return InputTextMsgForAudienceDialog.this.m3478a(textView, i, keyEvent);
            }
        });
        this.f18600b.addTextChangedListener(new C5576b());
    }

    /* renamed from: g */
    public final void m3462g() {
        ImageButton imageButton;
        int i = this.f18610l;
        if (i == 0) {
            this.f18602d.setText(R$string.fq_normal_danmu);
            imageButton = this.f18608j;
        } else if (i == 1) {
            imageButton = this.f18607i;
            this.f18602d.setText(R$string.fq_guard_danmu);
        } else if (i != 2) {
            imageButton = null;
        } else {
            imageButton = this.f18609k;
            this.f18602d.setText(R$string.fq_nobility_danmu);
        }
        m3479a(imageButton);
        int i2 = this.f18615q;
        if (i2 != 2320) {
            switch (i2) {
                case ConstantUtils.NO_BAN_TYPE /* 2311 */:
                    m3450s();
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /* 2312 */:
                    m3470b(this.f18616r);
                    return;
                case ConstantUtils.ALL_BAN_TYPE /* 2313 */:
                    m3451r();
                    return;
                default:
                    return;
            }
        } else {
            m3452q();
        }
    }

    /* renamed from: h */
    public final void m3461h() {
        this.f18622x = findViewById(R$id.sil_v_list);
        this.f18622x.setOnTouchListener(this);
        this.f18605g = (TextView) findViewById(R$id.tv_trumpet);
        this.f18613o = (SmoothInputLayout) findViewById(R$id.sil_lyt_content);
        this.f18613o.setOutSideView(this.f18622x);
        this.f18604f = (TextView) findViewById(R$id.tv_trumpet_rule);
        this.f18606h = (ImageButton) findViewById(R$id.ib_trumpet);
        this.f18607i = (ImageButton) findViewById(R$id.ib_guard);
        this.f18608j = (ImageButton) findViewById(R$id.ib_normal);
        this.f18609k = (ImageButton) findViewById(R$id.ib_nobility);
        this.f18603e = (TextView) findViewById(R$id.tv_trumpet_count);
        this.f18611m = new ArrayList();
        this.f18611m.add(this.f18608j);
        this.f18611m.add(this.f18607i);
        this.f18611m.add(this.f18609k);
        this.f18611m.add(this.f18606h);
        this.f18602d = (TextView) findViewById(R$id.tv_input_type);
        this.f18600b = (EditText) findViewById(R$id.et_input_message);
        this.f18600b.setFocusable(true);
        this.f18600b.setFocusableInTouchMode(true);
        this.f18600b.requestFocus();
    }

    /* renamed from: i */
    public void m3460i() {
        if (!this.f18612n && this.f18614p) {
            dismiss();
        }
    }

    /* renamed from: j */
    public void m3459j() {
        this.f18614p = true;
        if (this.f18610l == 3) {
            this.f18612n = false;
        }
    }

    /* renamed from: k */
    public /* synthetic */ void m3458k() {
        int a = SystemUtils.m1598a(this.f18624z, (Activity) this.f18623y);
        if (this.f18624z != a) {
            this.f18624z = a;
            int i = this.f18624z;
            if (i > 0) {
                this.f18613o.m14312b(i);
                m3459j();
                return;
            }
            this.f18613o.setKeyboardBoolean(false);
            m3460i();
        }
    }

    /* renamed from: l */
    public void m3457l() {
        List<ImageButton> list = this.f18611m;
        if (list != null) {
            list.clear();
            this.f18611m = null;
        }
        if (this.f18601c != null) {
            this.f18601c = null;
        }
        EditText editText = this.f18600b;
        if (editText != null) {
            editText.clearFocus();
            this.f18600b.setOnEditorActionListener(null);
        }
    }

    /* renamed from: m */
    public void m3456m() {
        this.f18610l = 1;
        m3453p();
    }

    /* renamed from: n */
    public void m3455n() {
        this.f18610l = 2;
        m3453p();
    }

    /* renamed from: o */
    public void m3454o() {
        this.f18610l = 0;
        m3453p();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() != R$id.sil_v_list) {
            return false;
        }
        this.f18613o.m14314a(true);
        this.f18613o.m14317a();
        dismiss();
        return false;
    }

    /* renamed from: p */
    public final void m3453p() {
        this.f18613o.setNoSaveHeight(false);
        this.f18605g.setVisibility(8);
        this.f18612n = false;
        m3449t();
        m3462g();
    }

    /* renamed from: q */
    public void m3452q() {
        this.f18615q = ConstantUtils.SUPER_BAN_TYPE;
        m3476a(this.f18623y.getString(R$string.fq_super_manager));
    }

    /* renamed from: r */
    public void m3451r() {
        this.f18615q = ConstantUtils.ALL_BAN_TYPE;
        if (this.f18610l != 3) {
            m3476a(this.f18623y.getString(R$string.fq_text_input_banned_hint));
        }
    }

    /* renamed from: s */
    public final void m3450s() {
        if (this.f18600b != null) {
            int i = 53;
            if (AppUtils.isAudience(this.f18620v) && !AppUtils.isNobilityUser() && !AppUtils.isGuardUser(this.f18618t) && this.f18621w < this.f18619u) {
                i = 10;
            }
            int i2 = this.f18610l;
            String str = "";
            if (i2 != 0) {
                if (i2 == 1) {
                    str = this.f18623y.getString(R$string.fq_send_danmu_tips);
                    this.f18600b.setText(str);
                } else if (i2 == 2) {
                    str = this.f18623y.getString(R$string.fq_send_danmu_nobility_tips);
                    this.f18600b.setText(str);
                } else if (i2 == 3) {
                    i = 20;
                }
                i = 15;
            } else {
                this.f18600b.setText(str);
                str = this.f18623y.getString(R$string.fq_text_input_hint);
            }
            this.f18600b.setHint(str);
            this.f18600b.setFocusableInTouchMode(true);
            this.f18600b.setFocusable(true);
            this.f18600b.requestFocus();
            this.f18600b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
            this.f18600b.setTextColor(ContextCompat.getColor(this.f18623y, R$color.fq_colorBlack));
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
            boolean r0 = r6.f18617s
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0025
            android.widget.ImageButton r0 = r6.f18606h
            r6.m3480a(r0)
            r6.f18617s = r4
            r6.f18612n = r3
            r6.f18610l = r1
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.f18613o
            r0.settShowInputPane(r3)
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.f18613o
            r0.setNoSaveHeight(r3)
            android.view.Window r0 = r6.getWindow()
            r0.setSoftInputMode(r2)
            goto L_0x007b
        L_0x0025:
            int r0 = r6.f18610l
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
            r6.f18610l = r4
        L_0x0042:
            android.widget.TextView r0 = r6.f18605g
            r0.setVisibility(r5)
            r6.m3462g()
            goto L_0x0068
        L_0x004b:
            int r0 = r6.f18618t
            boolean r0 = com.slzhibo.library.utils.AppUtils.isGuardUser(r0)
            if (r0 != 0) goto L_0x0055
            r6.f18610l = r4
        L_0x0055:
            android.widget.TextView r0 = r6.f18605g
            r0.setVisibility(r5)
            r6.m3462g()
            goto L_0x0068
        L_0x005e:
            r6.f18610l = r4
            android.widget.TextView r0 = r6.f18605g
            r0.setVisibility(r5)
            r6.m3462g()
        L_0x0068:
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.f18613o
            r0.settShowInputPane(r4)
            com.slzhibo.library.ui.view.widget.SmoothInputLayout r0 = r6.f18613o
            r0.setNoSaveHeight(r4)
            android.view.Window r0 = r6.getWindow()
            r1 = 20
            r0.setSoftInputMode(r1)
        L_0x007b:
            super.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p316h.p328f.p331b.InputTextMsgForAudienceDialog.show():void");
    }

    /* renamed from: t */
    public final void m3449t() {
        this.f18613o.m14307f();
    }

    /* renamed from: a */
    public void m3474a(boolean z, int i) {
        this.f18603e.setText(Html.fromHtml(this.f18623y.getString(z ? R$string.trumpet_count_status_normal : R$string.trumpet_count_status_freeze, String.valueOf(i))));
    }

    /* renamed from: b */
    public void m3469b(boolean z) {
        this.f18617s = z;
        show();
    }

    /* renamed from: c */
    public void m3467c(String str) {
        this.f18620v = str;
    }

    /* renamed from: a */
    public void m3480a(View view) {
        int i = this.f18615q;
        if (i != 2320) {
            switch (i) {
                case ConstantUtils.NO_BAN_TYPE /* 2311 */:
                    break;
                default:
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /* 2312 */:
                case ConstantUtils.ALL_BAN_TYPE /* 2313 */:
                    this.f18600b.setText("");
                    break;
            }
            this.f18610l = 3;
            m3450s();
        }
        this.f18605g.setVisibility(0);
        this.f18612n = true;
        this.f18602d.setText(R$string.fq_trumpet_danmu);
        this.f18610l = 3;
        if (!this.f18617s) {
            this.f18613o.m14311b(false);
        }
        if (view instanceof ImageButton) {
            m3479a((ImageButton) view);
        }
    }

    /* renamed from: b */
    public void m3472b(int i) {
        this.f18619u = i;
    }

    /* renamed from: b */
    public void m3473b() {
        this.f18615q = ConstantUtils.NO_BAN_TYPE;
        m3482a();
    }

    /* renamed from: b */
    public void m3470b(String str) {
        this.f18615q = ConstantUtils.NORMAL_BAN_TYPE;
        this.f18616r = str;
        String format = String.format(this.f18623y.getString(R$string.fq_banned_time_to), str);
        if (this.f18610l != 3) {
            m3476a(format);
        }
    }

    /* renamed from: d */
    public void m3465d(String str) {
        this.f18621w = NumberUtils.string2int(str);
    }

    /* renamed from: a */
    public final void m3479a(ImageButton imageButton) {
        Iterator<ImageButton> it = this.f18611m.iterator();
        while (it.hasNext()) {
            ImageButton next = it.next();
            next.setSelected(next == imageButton);
        }
    }

    /* renamed from: a */
    public /* synthetic */ boolean m3478a(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            String trim = this.f18600b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                return true;
            }
            AbstractC5577c cVar = this.f18601c;
            if (cVar == null) {
                return false;
            }
            cVar.mo3447a(trim, this.f18610l);
            this.f18600b.setText("");
            dismiss();
            return false;
        } else if (i != 4) {
            return false;
        } else {
            dismiss();
            return false;
        }
    }

    /* renamed from: a */
    public final void m3482a() {
        m3450s();
    }

    /* renamed from: a */
    public void m3481a(int i) {
        this.f18618t = i;
    }

    /* renamed from: a */
    public final void m3476a(String str) {
        EditText editText = this.f18600b;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(53)});
            this.f18600b.setText(str);
            this.f18600b.setTextColor(ContextCompat.getColor(this.f18623y, R$color.fq_colorPrimary));
            this.f18600b.setFocusable(false);
            this.f18600b.setFocusableInTouchMode(false);
        }
    }
}
