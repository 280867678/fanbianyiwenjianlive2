package com.slzhibo.library.ui.view.widget.matisse.internal.p021ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnFragmentInteractionListener;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.PreviewItemFragment */
/* loaded from: classes2.dex */
public class PreviewItemFragment extends Fragment {

    /* renamed from: b */
    public OnFragmentInteractionListener f8926b;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.PreviewItemFragment$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2925a implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ Item f8927b;

        public View$OnClickListenerC2925a(Item item) {
            this.f8927b = item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(this.f8927b.f8881d, "video/*");
            try {
                PreviewItemFragment.this.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(PreviewItemFragment.this.getContext(), R$string.fq_matisse_error_no_video_activity, 0).show();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.PreviewItemFragment$b */
    /* loaded from: classes2.dex */
    public class C2926b implements ImageViewTouch.AbstractC2901c {
        public C2926b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.imagezoom.ImageViewTouch.AbstractC2901c
        /* renamed from: a */
        public void mo13753a() {
            if (PreviewItemFragment.this.f8926b != null) {
                PreviewItemFragment.this.f8926b.mo1973c();
            }
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            this.f8926b = (OnFragmentInteractionListener) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
    }

    @Override // android.support.p001v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.fq_matisse_fragment_preview_item, viewGroup, false);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f8926b = null;
    }

    @Override // android.support.p001v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Item item = (Item) getArguments().getParcelable("args_item");
        if (item != null) {
            View findViewById = view.findViewById(R$id.video_play_button);
            if (item.m13792r()) {
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new View$OnClickListenerC2925a(item));
            } else {
                findViewById.setVisibility(8);
            }
            ImageViewTouch imageViewTouch = (ImageViewTouch) view.findViewById(R$id.image_view);
            imageViewTouch.setDisplayType(ImageViewTouchBase.DisplayType.FIT_TO_SCREEN);
            imageViewTouch.setSingleTapListener(new C2926b());
            Point a = PhotoMetadataUtils.m1981a(item.m13796n(), getActivity());
            if (item.m13794p()) {
                SelectionSpec.m2024g().f19721p.mo2034b(getContext(), a.x, a.y, imageViewTouch, item.m13796n());
            } else {
                SelectionSpec.m2024g().f19721p.mo2036a(getContext(), a.x, a.y, imageViewTouch, item.m13796n());
            }
        }
    }

    /* renamed from: q */
    public void m13754q() {
        if (getView() != null) {
            ((ImageViewTouch) getView().findViewById(R$id.image_view)).m13854d();
        }
    }

    /* renamed from: a */
    public static PreviewItemFragment m13756a(Item item) {
        PreviewItemFragment previewItemFragment = new PreviewItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_item", item);
        previewItemFragment.setArguments(bundle);
        return previewItemFragment;
    }
}
