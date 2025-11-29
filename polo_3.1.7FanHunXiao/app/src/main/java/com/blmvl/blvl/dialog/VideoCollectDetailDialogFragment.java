package com.blmvl.blvl.dialog;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.FragmentTransaction;
import android.view.Window;
import com.comod.baselib.fragment.AbsDialogFragment;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p135d.ScreenUtil;

/* loaded from: classes.dex */
public class VideoCollectDetailDialogFragment extends AbsDialogFragment {
    @Override // com.comod.baselib.fragment.AbsDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_dialog_video_collect_detail;
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            if (!m20561r()) {
                m20562q();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public final void m20562q() {
        int i = getArguments().getInt("VIDEO_COLLECT_ID", -1);
        if (i != -1) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, VideoCollectDetailFragment.m20548d(i));
            beginTransaction.commitAllowingStateLoss();
        }
    }

    /* renamed from: r */
    public final boolean m20561r() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return true;
        }
        Window window = getDialog().getWindow();
        window.setWindowAnimations(R.style.anim_slide_bottom_in_out);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, (ScreenUtil.m9203a(getContext()) * 9) / 10);
        window.setGravity(80);
        window.setDimAmount(0.0f);
        return false;
    }
}
