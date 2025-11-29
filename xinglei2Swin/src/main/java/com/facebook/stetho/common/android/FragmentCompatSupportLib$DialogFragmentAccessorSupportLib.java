package com.facebook.stetho.common.android;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.stetho.common.android.FragmentCompatSupportLib.FragmentAccessorSupportLib;

class FragmentCompatSupportLib$DialogFragmentAccessorSupportLib extends FragmentAccessorSupportLib implements DialogFragmentAccessor<DialogFragment, Fragment, FragmentManager> {
    private FragmentCompatSupportLib$DialogFragmentAccessorSupportLib() {
        super(null);
    }

    public Dialog getDialog(DialogFragment dialogFragment) {
        return dialogFragment.getDialog();
    }
}
