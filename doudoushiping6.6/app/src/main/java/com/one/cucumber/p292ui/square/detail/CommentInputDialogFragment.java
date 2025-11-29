package com.one.cucumber.p292ui.square.detail;

import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.DialogFragment;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.ShinfanCommentBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10691d;
import com.one.cucumber.utils.C10705k;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.Locale;
import java.util.Objects;

/* renamed from: com.one.cucumber.ui.square.detail.CommentInputDialogFragment */
/* loaded from: classes4.dex */
public class CommentInputDialogFragment extends DialogFragment {

    /* renamed from: a */
    private static final int f34122a = 100;

    /* renamed from: b */
    private static final int f34123b = 50;

    /* renamed from: c */
    private AbstractC10140a f34124c;

    /* renamed from: d */
    private int f34125d;

    /* renamed from: e */
    private int f34126e;

    /* renamed from: f */
    private boolean f34127f = false;

    /* renamed from: g */
    private ImageView f34128g;

    /* renamed from: h */
    private EditText f34129h;

    /* renamed from: i */
    private EditText f34130i;

    /* renamed from: j */
    private TextView f34131j;

    /* renamed from: k */
    private TextView f34132k;

    /* renamed from: l */
    private TextView f34133l;

    /* renamed from: m */
    private PageStatus f34134m;

    /* renamed from: com.one.cucumber.ui.square.detail.CommentInputDialogFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10140a {
        /* renamed from: a */
        void mo38023a(@AbstractC10141b int i, CommentListBean commentListBean);
    }

    /* renamed from: com.one.cucumber.ui.square.detail.CommentInputDialogFragment$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC10141b {

        /* renamed from: a */
        public static final int f34144a = 1;

        /* renamed from: b */
        public static final int f34145b = 2;
    }

    /* renamed from: a */
    public static CommentInputDialogFragment m38035a(int i, @AbstractC10141b int i2, AbstractC10140a aVar) {
        CommentInputDialogFragment commentInputDialogFragment = new CommentInputDialogFragment();
        commentInputDialogFragment.m38032a(aVar);
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        bundle.putInt("type", i2);
        commentInputDialogFragment.setArguments(bundle);
        return commentInputDialogFragment;
    }

    /* renamed from: a */
    public void m38032a(AbstractC10140a aVar) {
        this.f34124c = aVar;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams(-1, -2);
            } else {
                attributes.width = -1;
                attributes.height = -2;
            }
            attributes.horizontalMargin = 0.0f;
            attributes.verticalMargin = 0.0f;
            attributes.dimAmount = 0.0f;
            attributes.windowAnimations = C8607R.style.Anim_Bottom;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, 0);
        Bundle bundle2 = (Bundle) Objects.requireNonNull(getArguments());
        this.f34126e = bundle2.getInt("id", Integer.MIN_VALUE);
        this.f34125d = bundle2.getInt("type", 1);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        View inflate = layoutInflater.inflate(C8607R.C8611layout.fragment_comment_input, viewGroup, false);
        m38033a(inflate);
        m38037a();
        return inflate;
    }

    /* renamed from: a */
    private void m38033a(View view) {
        this.f34134m = PageStatus.with((ViewGroup) view.findViewById(C8607R.C8610id.layout_status_container));
        this.f34128g = (ImageView) view.findViewById(C8607R.C8610id.btn_close);
        this.f34133l = (TextView) view.findViewById(C8607R.C8610id.btn_submit);
        this.f34129h = (EditText) view.findViewById(C8607R.C8610id.et_comment);
        this.f34130i = (EditText) view.findViewById(C8607R.C8610id.et_av_num);
        this.f34131j = (TextView) view.findViewById(C8607R.C8610id.tv_input_length1);
        this.f34132k = (TextView) view.findViewById(C8607R.C8610id.tv_input_length2);
        if (this.f34125d == 2) {
            this.f34130i.setVisibility(0);
            this.f34131j.setVisibility(0);
        } else {
            this.f34130i.setVisibility(8);
            this.f34131j.setVisibility(8);
        }
        this.f34129h.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100), new C10705k()});
        this.f34130i.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new C10691d()});
        m38036a(0);
    }

    /* renamed from: a */
    private void m38037a() {
        this.f34128g.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.square.detail.CommentInputDialogFragment.1
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                CommentInputDialogFragment.this.dismiss();
            }
        });
        this.f34133l.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.square.detail.CommentInputDialogFragment.2
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                CommentInputDialogFragment.this.m38026b();
            }
        });
        this.f34129h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.square.detail.CommentInputDialogFragment.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                CommentInputDialogFragment.this.m38036a(editable.length());
            }
        });
        getDialog().setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.one.cucumber.ui.square.detail.CommentInputDialogFragment.4
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                C10708m.m36159a(CommentInputDialogFragment.this.f34129h);
            }
        });
    }

    @Override // android.support.p019v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.f34129h.setText("");
        this.f34130i.setText("");
        this.f34134m.hide();
        C10708m.m36149b(this.f34129h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38036a(int i) {
        if (i < 100) {
            this.f34127f = false;
        } else if (!this.f34127f) {
            this.f34127f = true;
            C10650ay.m36465b(C8607R.string.input_over_max_input_length, 1);
        }
        String format = String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(i), 100);
        this.f34131j.setText(format);
        this.f34132k.setText(format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38026b() {
        String obj = this.f34129h.getText().toString();
        if (this.f34125d == 2) {
            String obj2 = this.f34130i.getText().toString();
            if (TextUtils.isEmpty(obj2)) {
                C10650ay.m36465b(C8607R.string.please_enter_the_snori, 1);
                return;
            }
            C8967c.m41225a(C8987b.C9017f.C9018a.f29720f);
            m38027a(obj, obj2);
        } else if (TextUtils.isEmpty(obj)) {
            C10650ay.m36465b(C8607R.string.please_input_comment, 1);
        } else {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29720f);
            m38028a(obj);
        }
    }

    /* renamed from: a */
    private void m38027a(final String str, final String str2) {
        this.f34134m.showLoading(C8607R.string.sending_comment);
        C8940b.m41302c(C8915i.f29250cM, ShinfanCommentBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f34126e)).m41250a("movSnOri", str2).m41250a("msg", str).m41253a(new RequestCallback<ShinfanCommentBean>() { // from class: com.one.cucumber.ui.square.detail.CommentInputDialogFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShinfanCommentBean> baseModel2, boolean z) {
                CommentInputDialogFragment.this.f34134m.hide();
                CommentInputDialogFragment.this.m38034a(C10708m.m36158a(baseModel2) ? baseModel2.dataList.get(0).getId() : Integer.MIN_VALUE, str, str2);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<ShinfanCommentBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                CommentInputDialogFragment.this.f34134m.hide();
                C10650ay.m36464b(!TextUtils.isEmpty(baseModel2.msg) ? baseModel2.msg : CommentInputDialogFragment.this.getString(C8607R.string.send_comment_failed), 1);
            }
        });
    }

    /* renamed from: a */
    private void m38028a(final String str) {
        this.f34134m.showLoading(C8607R.string.sending_comment);
        C8940b.m41302c(C8915i.f29137aF, CommentListBean.class).m41250a("movId", Integer.valueOf(this.f34126e)).m41250a("channel", (Object) 2).m41250a("msg", str).m41253a(new RequestCallback<CommentListBean>() { // from class: com.one.cucumber.ui.square.detail.CommentInputDialogFragment.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommentListBean> baseModel2, boolean z) {
                CommentInputDialogFragment.this.f34134m.hide();
                CommentInputDialogFragment.this.m38034a(C10708m.m36158a(baseModel2) ? baseModel2.dataList.get(0).getId() : Integer.MIN_VALUE, str, "");
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<CommentListBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                CommentInputDialogFragment.this.f34134m.hide();
                C10650ay.m36464b(!TextUtils.isEmpty(baseModel2.msg) ? baseModel2.msg : CommentInputDialogFragment.this.getString(C8607R.string.send_comment_failed), 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38034a(int i, String str, String str2) {
        C10650ay.m36465b(C8607R.string.send_comment_success, 1);
        dismiss();
        if (this.f34124c != null) {
            CommentListBean commentListBean = new CommentListBean();
            commentListBean.setId(i);
            commentListBean.setMsg(str);
            commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
            UserInfoBean l = C10633an.m36595a().m36558l();
            commentListBean.setUserId(l.getUserId());
            commentListBean.setIcon(l.getIcon());
            commentListBean.setNickName(C10633an.m36595a().m36578b(l));
            commentListBean.setVipLogo(l.getVipLogo());
            commentListBean.setIsExpired(l.getIsExpired());
            commentListBean.setIsMcn(l.getIsMcn());
            commentListBean.setIsUper(l.getIsUper());
            commentListBean.setIsWanghong(l.getIsWanghong());
            commentListBean.setIsZhenren(l.getIsZhenren());
            commentListBean.setIsZhubo(l.getIsZhubo());
            commentListBean.setSex(l.getGender());
            commentListBean.setMovName(str2);
            this.f34124c.mo38023a(this.f34125d, commentListBean);
        }
    }
}
