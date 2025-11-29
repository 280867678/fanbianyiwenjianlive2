package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.ErrorFragment */
/* loaded from: classes2.dex */
public class ErrorFragment extends Fragment {
    private TextView mTvErrorView;

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(C5080R.C5087layout.view_wallet_error, viewGroup, false);
        this.mTvErrorView = (TextView) inflate.findViewById(C5080R.C5085id.tv_btn_error);
        this.mTvErrorView.setOnClickListener($$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY.INSTANCE);
        return inflate;
    }
}
