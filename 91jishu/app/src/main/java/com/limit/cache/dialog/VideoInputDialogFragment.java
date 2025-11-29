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
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoData;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;

/* loaded from: classes.dex */
public class VideoInputDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    private String f23023a;

    /* renamed from: b */
    private EditText f23024b;

    /* renamed from: c */
    private int f23025c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.VideoInputDialogFragment$a */
    /* loaded from: classes.dex */
    public class C5426a extends AbstractC5471c<VideoData> {

        /* renamed from: d */
        final /* synthetic */ String f23026d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5426a(Activity activity, boolean z, String str) {
            super(activity, z);
            this.f23026d = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(VideoData videoData) {
            VideoInputDialogFragment.this.f23024b.setText("");
            C1483z.m20581e(((AbsDialogFragment) VideoInputDialogFragment.this).mContext, "提交成功");
            C7786c.m177c().m168l(new SendCommentEvent(this.f23026d));
            VideoInputDialogFragment.this.dismiss();
        }
    }

    public VideoInputDialogFragment(String str) {
        this.f23023a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ boolean m7270L(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (C3341f.m14558a()) {
                if (TextUtils.isEmpty(this.f23024b.getText().toString())) {
                    C1483z.m20581e(this.mContext, getString(R.string.input_comment_content_tips));
                    return true;
                }
                m7269M();
            }
            return true;
        }
        return false;
    }

    /* renamed from: M */
    private void m7269M() {
        String trim = this.f23024b.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            C1483z.m20581e(this.mContext, "请输入1-200字符");
            return;
        }
        C3387l.m14371c(this.f23024b);
        C5482i.m7101b().m7145l(this.f23023a, trim).m2454k(C1477v.m20621f((RxAppCompatActivity) this.mContext)).mo2376d(new C5426a(getActivity(), true, trim));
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
        this.f23024b = editText;
        C3387l.m14370d(editText);
        this.f23024b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.w
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return VideoInputDialogFragment.this.m7270L(textView, i, keyEvent);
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
        this.f23025c = m20689a;
        attributes.height = m20689a;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }
}
