package com.limit.cache.p348ui.fragment.mine;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.R$id;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import p063c.p089d.p090a.p093l.C1467b0;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.mine.MySignatureFragment */
/* loaded from: classes.dex */
public final class MySignatureFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5913a f24146c = new C5913a(null);

    /* renamed from: com.limit.cache.ui.fragment.mine.MySignatureFragment$a */
    /* loaded from: classes.dex */
    public static final class C5913a {
        private C5913a() {
        }

        public /* synthetic */ C5913a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.MySignatureFragment$b */
    /* loaded from: classes.dex */
    public static final class C5914b implements TextWatcher {
        C5914b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7603l.m1980e(editable, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ImageView imageView;
            int i4;
            C7603l.m1980e(charSequence, C6817am.f26892aB);
            View view = null;
            if (TextUtils.isEmpty(charSequence)) {
                View view2 = MySignatureFragment.this.getView();
                View findViewById = view2 == null ? null : view2.findViewById(R$id.btnClear);
                C7603l.m1982c(findViewById);
                if (((ImageView) findViewById).getVisibility() != 0) {
                    return;
                }
                View view3 = MySignatureFragment.this.getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.btnClear);
                }
                C7603l.m1982c(view);
                imageView = (ImageView) view;
                i4 = 4;
            } else {
                View view4 = MySignatureFragment.this.getView();
                View findViewById2 = view4 == null ? null : view4.findViewById(R$id.btnClear);
                C7603l.m1982c(findViewById2);
                if (((ImageView) findViewById2).getVisibility() == 0) {
                    return;
                }
                View view5 = MySignatureFragment.this.getView();
                if (view5 != null) {
                    view = view5.findViewById(R$id.btnClear);
                }
                C7603l.m1982c(view);
                imageView = (ImageView) view;
                i4 = 0;
            }
            imageView.setVisibility(i4);
        }
    }

    /* renamed from: O */
    private final void m6903O() {
        View view = getView();
        ((ImageView) (view == null ? null : view.findViewById(R$id.btnClear))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MySignatureFragment.m6902P(MySignatureFragment.this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m6902P(MySignatureFragment mySignatureFragment, View view) {
        C7603l.m1980e(mySignatureFragment, "this$0");
        mySignatureFragment.clear();
    }

    /* renamed from: Q */
    private final void m6901Q() {
        requireView().findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySignatureFragment.m6900S(MySignatureFragment.this, view);
            }
        });
        ((TextView) requireView().findViewById(R.id.tvTitle)).setText("修改签名");
        TextView textView = (TextView) requireView().findViewById(R.id.tvRight);
        textView.setText("保存");
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySignatureFragment.m6899T(MySignatureFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m6900S(MySignatureFragment mySignatureFragment, View view) {
        C7603l.m1980e(mySignatureFragment, "this$0");
        mySignatureFragment.requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m6899T(MySignatureFragment mySignatureFragment, View view) {
        C7603l.m1980e(mySignatureFragment, "this$0");
        mySignatureFragment.m6894Y();
    }

    /* renamed from: U */
    private final void m6898U() {
        m15547M(getView());
        m6901Q();
        m6903O();
        View view = getView();
        View findViewById = view == null ? null : view.findViewById(R$id.edit);
        C7603l.m1982c(findViewById);
        ((EditText) findViewById).addTextChangedListener(new C5914b());
    }

    /* renamed from: Y */
    private final void m6894Y() {
        Context requireContext;
        String str;
        View view = getView();
        View findViewById = view == null ? null : view.findViewById(R$id.edit);
        C7603l.m1982c(findViewById);
        String obj = ((EditText) findViewById).getText().toString();
        int length = obj.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C7603l.m1978g(obj.charAt(!z ? i : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String obj2 = obj.subSequence(i, length + 1).toString();
        if (TextUtils.isEmpty(obj2)) {
            requireContext = requireContext();
            str = "签名不能为空";
        } else if (obj2.length() <= 20) {
            return;
        } else {
            requireContext = requireContext();
            str = "签名不能超过20";
        }
        C1467b0.m21713e(requireContext, str);
    }

    private final void clear() {
        View view = getView();
        ((EditText) (view == null ? null : view.findViewById(R$id.edit))).setText((CharSequence) null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_my_signature, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m6898U();
    }
}
