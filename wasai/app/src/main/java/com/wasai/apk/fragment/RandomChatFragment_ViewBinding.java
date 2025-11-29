package com.wasai.apk.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.RandomChatFragment;

/* loaded from: classes2.dex */
public class RandomChatFragment_ViewBinding<T extends RandomChatFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22732b;

    /* renamed from: c */
    private View f22733c;

    public RandomChatFragment_ViewBinding(final T t, View view) {
        this.f22732b = t;
        t.videoLl = (LinearLayout) Utils.m21577a(view, R.id.video_ll, "field 'videoLl'", LinearLayout.class);
        t.headIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'headIv'", ImageView.class);
        View a = Utils.m21578a(view, R.id.update_tv, "method 'onClick'");
        this.f22733c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.RandomChatFragment_ViewBinding.1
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
        T t = this.f22732b;
        if (t != null) {
            t.videoLl = null;
            t.headIv = null;
            this.f22733c.setOnClickListener(null);
            this.f22733c = null;
            this.f22732b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
