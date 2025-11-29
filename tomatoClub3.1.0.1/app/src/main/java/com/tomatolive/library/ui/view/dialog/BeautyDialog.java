package com.tomatolive.library.ui.view.dialog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.tomatolive.library.R$id;
import com.tomatolive.library.R$layout;

/* loaded from: classes2.dex */
public class BeautyDialog extends DialogFragment implements SeekBar.OnSeekBarChangeListener {
    public static final String BEAUTY_KEY = "beauty_key";
    public static final int BEAUTY_PARAM = 3;
    public static final int RUBBY_PARAM = 2;
    public static final String RUDDY_KEY = "ruddy_key";
    public static final int WHITEN_PARAM = 1;
    public static final String WHITE_KEY = "white_key";
    private SeekBar beautySeekBar;
    private Dialog dialog;
    private BeautyParams mBeautyParams;
    private OnBeautyParamsChangeListener mBeautyParamsChangeListener;
    private SeekBar ruddySeekBar;
    private SeekBar whiteBar;

    /* loaded from: classes2.dex */
    public class BeautyParams {
        public int whiten = 7;
        public int ruddy = 5;
        public int beauty = 3;

        public BeautyParams() {
        }
    }

    /* loaded from: classes2.dex */
    public interface OnBeautyParamsChangeListener {
        void onBeautyParamsChange(BeautyParams beautyParams, int i);

        void onDismiss();
    }

    public static BeautyDialog newInstance(int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt(RUDDY_KEY, i);
        bundle.putInt(BEAUTY_KEY, i2);
        bundle.putInt(WHITE_KEY, i3);
        BeautyDialog beautyDialog = new BeautyDialog();
        beautyDialog.setArguments(bundle);
        return beautyDialog;
    }

    @Override // android.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        this.dialog = getDialog();
        if (this.dialog.getWindow() != null) {
            this.dialog.getWindow().requestFeature(1);
            this.dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        View inflate = layoutInflater.inflate(R$layout.fq_layout_beauty_dialog, viewGroup, false);
        this.ruddySeekBar = (SeekBar) inflate.findViewById(R$id.ruddy_seekbar);
        this.beautySeekBar = (SeekBar) inflate.findViewById(R$id.beauty_seekbar);
        this.whiteBar = (SeekBar) inflate.findViewById(R$id.whiten_seekbar);
        this.ruddySeekBar.setOnSeekBarChangeListener(this);
        this.beautySeekBar.setOnSeekBarChangeListener(this);
        this.whiteBar.setOnSeekBarChangeListener(this);
        this.mBeautyParams = new BeautyParams();
        this.ruddySeekBar.setProgress(getArguments().getInt(RUDDY_KEY) == -1 ? this.mBeautyParams.ruddy : getArguments().getInt(RUDDY_KEY));
        this.beautySeekBar.setProgress(getArguments().getInt(BEAUTY_KEY) == -1 ? this.mBeautyParams.beauty : getArguments().getInt(BEAUTY_KEY));
        this.whiteBar.setProgress(getArguments().getInt(WHITE_KEY) == -1 ? this.mBeautyParams.whiten : getArguments().getInt(WHITE_KEY));
        return inflate;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        OnBeautyParamsChangeListener onBeautyParamsChangeListener = this.mBeautyParamsChangeListener;
        if (onBeautyParamsChangeListener != null) {
            onBeautyParamsChangeListener.onDismiss();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        OnBeautyParamsChangeListener onBeautyParamsChangeListener;
        int id = seekBar.getId();
        if (id == R$id.ruddy_seekbar) {
            OnBeautyParamsChangeListener onBeautyParamsChangeListener2 = this.mBeautyParamsChangeListener;
            if (onBeautyParamsChangeListener2 != null) {
                BeautyParams beautyParams = this.mBeautyParams;
                beautyParams.ruddy = i;
                onBeautyParamsChangeListener2.onBeautyParamsChange(beautyParams, 2);
            }
        } else if (id == R$id.beauty_seekbar) {
            OnBeautyParamsChangeListener onBeautyParamsChangeListener3 = this.mBeautyParamsChangeListener;
            if (onBeautyParamsChangeListener3 != null) {
                BeautyParams beautyParams2 = this.mBeautyParams;
                beautyParams2.beauty = i;
                onBeautyParamsChangeListener3.onBeautyParamsChange(beautyParams2, 3);
            }
        } else if (id == R$id.whiten_seekbar && (onBeautyParamsChangeListener = this.mBeautyParamsChangeListener) != null) {
            BeautyParams beautyParams3 = this.mBeautyParams;
            beautyParams3.whiten = i;
            onBeautyParamsChangeListener.onBeautyParamsChange(beautyParams3, 1);
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.dialog != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            if (this.dialog.getWindow() != null) {
                this.dialog.getWindow().setLayout(-1, -2);
                this.dialog.getWindow().setGravity(80);
                this.dialog.getWindow().setDimAmount(0.0f);
            }
            this.dialog.setCancelable(true);
            this.dialog.setCanceledOnTouchOutside(true);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public void setBeautyParamsListener(OnBeautyParamsChangeListener onBeautyParamsChangeListener) {
        this.mBeautyParamsChangeListener = onBeautyParamsChangeListener;
    }
}
