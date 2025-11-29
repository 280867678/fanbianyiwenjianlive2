package com.limit.cache.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.basics.frame.widget.C3341f;
import com.blankj.utilcode.util.C3387l;
import com.p481cw.p482x173d658.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p092k.C1448a;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;

/* loaded from: classes.dex */
public class InputDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    private String f22963a;

    /* renamed from: b */
    private String f22964b;

    /* renamed from: c */
    private EditText f22965c;

    /* renamed from: d */
    private int f22966d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.InputDialogFragment$a */
    /* loaded from: classes.dex */
    public class C5413a extends AbstractC3159d<Object> {

        /* renamed from: d */
        final /* synthetic */ String f22967d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5413a(Activity activity, boolean z, String str) {
            super(activity, z);
            this.f22967d = str;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: g */
        protected void mo5436g(Object obj) {
            InputDialogFragment.this.f22965c.setText("");
            C1483z.m20581e(((AbsDialogFragment) InputDialogFragment.this).mContext, "提交成功");
            C7786c.m177c().m168l(new C1448a(this.f22967d));
            InputDialogFragment.this.dismiss();
        }
    }

    public InputDialogFragment(String str, String str2) {
        this.f22964b = str;
        this.f22963a = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ boolean m7327L(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (C3341f.m14558a()) {
                if (TextUtils.isEmpty(this.f22965c.getText().toString())) {
                    C1483z.m20581e(this.mContext, getString(R.string.input_comment_content_tips));
                    return true;
                }
                m7326M();
            }
            return true;
        }
        return false;
    }

    /* renamed from: M */
    private void m7326M() {
        String trim = this.f22965c.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            C1483z.m20581e(this.mContext, "请输入1-200字符");
            return;
        }
        C3387l.m14371c(this.f22965c);
        C3158c.m14947c().m14934i(this.f22964b, this.f22963a, trim).m2454k(C1477v.m20621f((RxAppCompatActivity) this.mContext)).mo2376d(new C5413a(getActivity(), true, trim));
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.inputDialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_video_input;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        EditText editText = (EditText) this.mRootView.findViewById(R.id.input);
        this.f22965c = editText;
        C3387l.m14370d(editText);
        this.f22965c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return InputDialogFragment.this.m7327L(textView, i, keyEvent);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        window.setWindowAnimations(R.style.bottomToTopAnim);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        int m20689a = C1454b0.m20689a(this.mContext, 48);
        this.f22966d = m20689a;
        attributes.height = m20689a;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }
}
