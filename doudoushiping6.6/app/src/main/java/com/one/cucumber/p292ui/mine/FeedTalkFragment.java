package com.one.cucumber.p292ui.mine;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.p019v4.app.DialogFragment;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.FeedBackImgAdapter;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.ViewTreeObserver$OnGlobalLayoutListenerC10622af;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.FeedTalkFragment */
/* loaded from: classes4.dex */
public class FeedTalkFragment extends DialogFragment implements DialogInterface.OnShowListener, View.OnClickListener, BaseQuickAdapter.OnItemClickListener, ViewTreeObserver$OnGlobalLayoutListenerC10622af.AbstractC10623a {

    /* renamed from: a */
    public static final int f33082a = 1001;

    /* renamed from: b */
    private EditText f33083b;

    /* renamed from: c */
    private TextView f33084c;

    /* renamed from: d */
    private TextView f33085d;

    /* renamed from: e */
    private RecyclerView f33086e;

    /* renamed from: f */
    private ViewTreeObserver$OnGlobalLayoutListenerC10622af f33087f;

    /* renamed from: g */
    private List<String> f33088g;

    /* renamed from: h */
    private FeedBackImgAdapter f33089h;

    /* renamed from: i */
    private AbstractC9875a f33090i;

    /* renamed from: com.one.cucumber.ui.mine.FeedTalkFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9875a {
        /* renamed from: a */
        void mo38927a(String str, List<String> list);
    }

    @Override // com.one.cucumber.utils.ViewTreeObserver$OnGlobalLayoutListenerC10622af.AbstractC10623a
    /* renamed from: a */
    public void mo36664a(boolean z, int i) {
    }

    /* renamed from: a */
    public static FeedTalkFragment m38942a() {
        return new FeedTalkFragment();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.MyDialog);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View inflate = layoutInflater.inflate(C8607R.C8611layout.fragment_feed_talk, (ViewGroup) null);
        m38935b(inflate);
        m38939a(inflate);
        return inflate;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        window.setAttributes(attributes);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().setCancelable(true);
        getDialog().setCanceledOnTouchOutside(true);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f33087f.m36668a();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        m38941a(1.0f);
    }

    /* renamed from: b */
    private void m38935b(View view) {
        this.f33087f = new ViewTreeObserver$OnGlobalLayoutListenerC10622af(getActivity());
        this.f33083b = (EditText) view.findViewById(C8607R.C8610id.et_type);
        this.f33084c = (TextView) view.findViewById(C8607R.C8610id.tv_textsize);
        this.f33085d = (TextView) view.findViewById(C8607R.C8610id.tv_complete);
        this.f33086e = (RecyclerView) view.findViewById(C8607R.C8610id.recyclerView);
        this.f33088g = new ArrayList();
        this.f33088g.add("add");
        this.f33089h = new FeedBackImgAdapter(C8607R.C8611layout.item_feedback_img, this.f33088g);
        this.f33086e.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        this.f33086e.setAdapter(this.f33089h);
        this.f33089h.setOnItemClickListener(this);
        this.f33083b.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.mine.FeedTalkFragment.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextView textView = FeedTalkFragment.this.f33084c;
                textView.setText(charSequence.length() + "/300");
            }
        });
        getDialog().setOnShowListener(this);
        this.f33087f.m36666a(this);
        this.f33085d.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m38939a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* renamed from: a */
    public void m38938a(EditText editText) {
        if (editText != null) {
            editText.setFocusable(true);
            editText.setFocusableInTouchMode(true);
            editText.requestFocus();
            if (getContext() != null) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText, 0);
            }
        }
    }

    /* renamed from: a */
    private void m38941a(float f) {
        WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
        attributes.alpha = f;
        getActivity().getWindow().setAttributes(attributes);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        m38941a(0.618f);
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.mine.FeedTalkFragment.2
            @Override // java.lang.Runnable
            public void run() {
                FeedTalkFragment feedTalkFragment = FeedTalkFragment.this;
                feedTalkFragment.m38938a(feedTalkFragment.f33083b);
            }
        }, 700L);
    }

    /* renamed from: a */
    public void m38940a(Intent intent) {
        List<String> b = C17381b.m18536b(intent);
        List<String> list = this.f33088g;
        if (list == null) {
            this.f33088g = new ArrayList();
        } else {
            list.clear();
        }
        this.f33088g.addAll(b);
        this.f33089h.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.tv_complete) {
            AbstractC9875a aVar = this.f33090i;
            if (aVar != null) {
                aVar.mo38927a(this.f33083b.getText().toString(), this.f33088g);
                this.f33083b.setText((CharSequence) null);
            }
            dismiss();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        new RxPermissions(getActivity()).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.mine.FeedTalkFragment.3
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            /* renamed from: a */
            public void onNext(Boolean bool) {
                if (!bool.booleanValue()) {
                    C10650ay.m36467a("请打开拍照和存储权限");
                    return;
                }
                C17384c a = C17381b.m18542a(FeedTalkFragment.this.getActivity()).m18538a(MimeType.ofImage(), false).m18519a(true).m18517b(true).m18515c(false).m18528a(C8607R.style.Matisse_theme1).m18528a(C8607R.style.Matisse_Dracula);
                a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18511e(false).m18525a(new C17383a()).m18506j(1001);
            }
        });
    }

    /* renamed from: a */
    public void m38937a(AbstractC9875a aVar) {
        this.f33090i = aVar;
    }
}
