package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p001v4.app.FragmentTransaction;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.fragment.HotVideoRankDialogFragment;
import com.comod.baselib.fragment.AbsDialogFragment;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p135d.DpUtil;

/* loaded from: classes.dex */
public class HotVideoRankDialogFragment extends AbsDialogFragment {

    /* renamed from: c */
    public TextView f1200c;

    /* renamed from: d */
    public ImageView f1201d;

    /* renamed from: a */
    public /* synthetic */ void m20443a(View view) {
        dismiss();
    }

    @Override // com.comod.baselib.fragment.AbsDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_hot_video_rank;
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            if (!m20441r()) {
                m20442q();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public final void m20442q() {
        try {
            this.f1200c = (TextView) this.f1518b.findViewById(R.id.tv_title);
            this.f1201d = (ImageView) this.f1518b.findViewById(R.id.img_close);
            this.f1201d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotVideoRankDialogFragment.this.m20443a(view);
                }
            });
            Bundle arguments = getArguments();
            if (arguments != null) {
                int i = arguments.getInt("key_type", 1);
                if (i == 1) {
                    this.f1200c.setText(getString(R.string.str_hot_play));
                } else if (i == 2) {
                    this.f1200c.setText(getString(R.string.str_hot_buy));
                }
                HotVideoRankListFragment a = HotVideoRankListFragment.m20440a(i, 2);
                FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
                beginTransaction.replace(R.id.container, a);
                beginTransaction.commitAllowingStateLoss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: r */
    public final boolean m20441r() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return true;
        }
        Window window = getDialog().getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setWindowAnimations(R.style.anim_slide_bottom_in_out);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, DpUtil.m9101a((Context) Objects.requireNonNull(getContext()), 500));
        window.setGravity(80);
        window.setDimAmount(0.0f);
        return false;
    }
}
