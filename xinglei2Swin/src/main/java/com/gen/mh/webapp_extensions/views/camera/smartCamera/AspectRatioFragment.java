package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog.Builder;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import java.util.Arrays;
import java.util.Set;

public class AspectRatioFragment extends DialogFragment {
    private AspectRatioFragment$Listener mListener;

    public static AspectRatioFragment newInstance(Set<AspectRatio> set, AspectRatio aspectRatio) {
        Fragment aspectRatioFragment = new AspectRatioFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("aspect_ratios", (Parcelable[]) set.toArray(new AspectRatio[set.size()]));
        bundle.putParcelable("current_aspect_ratio", aspectRatio);
        aspectRatioFragment.setArguments(bundle);
        return aspectRatioFragment;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.mListener = (AspectRatioFragment$Listener) context;
    }

    public void onDetach() {
        this.mListener = null;
        super.onDetach();
    }

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        bundle = getArguments();
        AspectRatio[] aspectRatioArr = (AspectRatio[]) bundle.getParcelableArray("aspect_ratios");
        if (aspectRatioArr != null) {
            Arrays.sort(aspectRatioArr);
            return new Builder(getActivity()).setAdapter(new AspectRatioFragment$AspectRatioAdapter(aspectRatioArr, (AspectRatio) bundle.getParcelable("current_aspect_ratio")), new AspectRatioFragment$1(this, aspectRatioArr)).create();
        }
        throw new RuntimeException("No ratios");
    }
}
