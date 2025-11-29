package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch.OnImageViewTouchSingleTapListener;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.DisplayType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import com.slzhibo.library.ui.view.widget.matisse.listener.OnFragmentInteractionListener;

public class PreviewItemFragment extends Fragment {
    private static final String ARGS_ITEM = "args_item";
    private OnFragmentInteractionListener mListener;

    public static PreviewItemFragment newInstance(Item item) {
        Fragment previewItemFragment = new PreviewItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(ARGS_ITEM, item);
        previewItemFragment.setArguments(bundle);
        return previewItemFragment;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fq_matisse_fragment_preview_item, viewGroup, false);
    }

    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        final Item item = (Item) getArguments().getParcelable(ARGS_ITEM);
        if (item != null) {
            View findViewById = view.findViewById(R.id.video_play_button);
            if (item.isVideo()) {
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new OnClickListener() {
                    public void onClick(android.view.View r3) {
                        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                        /*
                        r2 = this;
                        r3 = new android.content.Intent;
                        r0 = "android.intent.action.VIEW";
                        r3.<init>(r0);
                        r0 = r8;
                        r0 = r0.uri;
                        r1 = "video/*";
                        r3.setDataAndType(r0, r1);
                        r0 = com.slzhibo.library.ui.view.widget.matisse.internal.ui.PreviewItemFragment.this;	 Catch:{ ActivityNotFoundException -> 0x0016 }
                        r0.startActivity(r3);	 Catch:{ ActivityNotFoundException -> 0x0016 }
                        goto L_0x0026;
                    L_0x0016:
                        r3 = com.slzhibo.library.ui.view.widget.matisse.internal.ui.PreviewItemFragment.this;
                        r3 = r3.getContext();
                        r0 = com.slzhibo.library.R.string.fq_matisse_error_no_video_activity;
                        r1 = 0;
                        r3 = android.widget.Toast.makeText(r3, r0, r1);
                        r3.show();
                    L_0x0026:
                        return;
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.matisse.internal.ui.PreviewItemFragment.1.onClick(android.view.View):void");
                    }
                });
            } else {
                findViewById.setVisibility(8);
            }
            ImageViewTouch imageViewTouch = (ImageViewTouch) view.findViewById(R.id.image_view);
            imageViewTouch.setDisplayType(DisplayType.FIT_TO_SCREEN);
            imageViewTouch.setSingleTapListener(new OnImageViewTouchSingleTapListener() {
                public void onSingleTapConfirmed() {
                    if (PreviewItemFragment.this.mListener != null) {
                        PreviewItemFragment.this.mListener.onClick();
                    }
                }
            });
            view = PhotoMetadataUtils.getBitmapSize(item.getContentUri(), getActivity());
            if (item.isGif()) {
                SelectionSpec.getInstance().imageEngine.loadGifImage(getContext(), view.x, view.y, imageViewTouch, item.getContentUri());
            } else {
                SelectionSpec.getInstance().imageEngine.loadImage(getContext(), view.x, view.y, imageViewTouch, item.getContentUri());
            }
        }
    }

    public void resetView() {
        if (getView() != null) {
            ((ImageViewTouch) getView().findViewById(R.id.image_view)).resetMatrix();
        }
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            this.mListener = (OnFragmentInteractionListener) context;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.toString());
        stringBuilder.append(" must implement OnFragmentInteractionListener");
        throw new RuntimeException(stringBuilder.toString());
    }

    public void onDetach() {
        super.onDetach();
        this.mListener = null;
    }
}
