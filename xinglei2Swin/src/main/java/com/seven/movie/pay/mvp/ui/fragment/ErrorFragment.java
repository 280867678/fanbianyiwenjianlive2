package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.seven.movie.pay.R;

public class ErrorFragment extends Fragment {
    private TextView mTvErrorView;

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        layoutInflater = layoutInflater.inflate(R.layout.view_wallet_error, viewGroup, false);
        this.mTvErrorView = (TextView) layoutInflater.findViewById(R.id.tv_btn_error);
        this.mTvErrorView.setOnClickListener(-$$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY.INSTANCE);
        return layoutInflater;
    }
}
