package com.wasai.apk.activity;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SetChargeActivity;

/* loaded from: classes2.dex */
public class SetChargeActivity_ViewBinding<T extends SetChargeActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21218b;

    /* renamed from: c */
    private View f21219c;

    /* renamed from: d */
    private View f21220d;

    /* renamed from: e */
    private View f21221e;

    /* renamed from: f */
    private View f21222f;

    /* renamed from: g */
    private View f21223g;

    /* renamed from: h */
    private View f21224h;

    /* renamed from: i */
    private View f21225i;

    public SetChargeActivity_ViewBinding(final T t, View view) {
        this.f21218b = t;
        t.mVideoChatTv = (TextView) Utils.m21577a(view, R.id.video_chat_tv, "field 'mVideoChatTv'", TextView.class);
        t.mAudioChatTv = (TextView) Utils.m21577a(view, R.id.audio_chat_tv, "field 'mAudioChatTv'", TextView.class);
        t.mTextChatTv = (TextView) Utils.m21577a(view, R.id.text_chat_tv, "field 'mTextChatTv'", TextView.class);
        t.mPhoneTv = (TextView) Utils.m21577a(view, R.id.phone_tv, "field 'mPhoneTv'", TextView.class);
        t.mWeChatTv = (TextView) Utils.m21577a(view, R.id.we_chat_tv, "field 'mWeChatTv'", TextView.class);
        t.mQQTv = (TextView) Utils.m21577a(view, R.id.qq_tv, "field 'mQQTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.video_chat_rl, "method 'onClick'");
        this.f21219c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.submit_tv, "method 'onClick'");
        this.f21220d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.text_rl, "method 'onClick'");
        this.f21221e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.phone_rl, "method 'onClick'");
        this.f21222f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.we_chat_rl, "method 'onClick'");
        this.f21223g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.audio_rl, "method 'onClick'");
        this.f21224h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.qq_rl, "method 'onClick'");
        this.f21225i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetChargeActivity_ViewBinding.7
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f21218b;
        if (t != null) {
            t.mVideoChatTv = null;
            t.mAudioChatTv = null;
            t.mTextChatTv = null;
            t.mPhoneTv = null;
            t.mWeChatTv = null;
            t.mQQTv = null;
            this.f21219c.setOnClickListener(null);
            this.f21219c = null;
            this.f21220d.setOnClickListener(null);
            this.f21220d = null;
            this.f21221e.setOnClickListener(null);
            this.f21221e = null;
            this.f21222f.setOnClickListener(null);
            this.f21222f = null;
            this.f21223g.setOnClickListener(null);
            this.f21223g = null;
            this.f21224h.setOnClickListener(null);
            this.f21224h = null;
            this.f21225i.setOnClickListener(null);
            this.f21225i = null;
            this.f21218b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
