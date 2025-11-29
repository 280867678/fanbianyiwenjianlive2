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
import com.basics.frame.widget.C3412i;
import com.blankj.utilcode.util.C3460l;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoData;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1493w;

/* loaded from: classes.dex */
public class VideoInputDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    private String f23317a;

    /* renamed from: b */
    private EditText f23318b;

    /* renamed from: c */
    private int f23319c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.VideoInputDialogFragment$a */
    /* loaded from: classes.dex */
    public class C5531a extends AbstractC5583c<VideoData> {

        /* renamed from: d */
        final /* synthetic */ String f23320d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5531a(Activity activity, boolean z, String str) {
            super(activity, z);
            this.f23320d = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(VideoData videoData) {
            VideoInputDialogFragment.this.f23318b.setText("");
            C1467b0.m21713e(((AbsDialogFragment) VideoInputDialogFragment.this).mContext, "提交成功");
            C8162c.m177c().m168l(new SendCommentEvent(this.f23320d));
            VideoInputDialogFragment.this.dismiss();
        }
    }

    public VideoInputDialogFragment(String str) {
        this.f23317a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ boolean m8033P(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (C3412i.m15482a()) {
                if (TextUtils.isEmpty(this.f23318b.getText().toString())) {
                    C1467b0.m21713e(this.mContext, getString(R.string.input_comment_content_tips));
                    return true;
                }
                m8032Q();
            }
            return true;
        }
        return false;
    }

    /* renamed from: Q */
    private void m8032Q() {
        String trim = this.f23318b.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            C1467b0.m21713e(this.mContext, "请输入1-200字符");
            return;
        }
        C3460l.m15282c(this.f23318b);
        C5594i.m7839b().m7889l(this.f23317a, trim).m2583k(C1493w.m21634f((RxAppCompatActivity) this.mContext)).mo2505d(new C5531a(getActivity(), true, trim));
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
        this.f23318b = editText;
        C3460l.m15281d(editText);
        this.f23318b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.c0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return VideoInputDialogFragment.this.m8033P(textView, i, keyEvent);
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
        int m21710a = C1471d0.m21710a(this.mContext, 48);
        this.f23319c = m21710a;
        attributes.height = m21710a;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }
}
