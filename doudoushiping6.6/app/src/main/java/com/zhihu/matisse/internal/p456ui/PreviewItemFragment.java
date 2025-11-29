package com.zhihu.matisse.internal.p456ui;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.p455a.C17391e;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase;

/* renamed from: com.zhihu.matisse.internal.ui.PreviewItemFragment */
/* loaded from: classes5.dex */
public class PreviewItemFragment extends Fragment {

    /* renamed from: a */
    private static final String f55343a = "args_item";

    /* renamed from: a */
    public static PreviewItemFragment m18360a(Item item) {
        PreviewItemFragment previewItemFragment = new PreviewItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f55343a, item);
        previewItemFragment.setArguments(bundle);
        return previewItemFragment;
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(C17369R.C17373layout.fragment_preview_item, viewGroup, false);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewCreated(View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        final Item item = (Item) getArguments().getParcelable(f55343a);
        if (item != null) {
            View findViewById = view.findViewById(C17369R.C17372id.video_play_button);
            if (item.m18424e()) {
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.zhihu.matisse.internal.ui.PreviewItemFragment.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setDataAndType(item.f55241e, "video/*");
                        try {
                            PreviewItemFragment.this.startActivity(intent);
                        } catch (ActivityNotFoundException unused) {
                            Toast.makeText(PreviewItemFragment.this.getContext(), C17369R.string.error_no_video_activity, 0).show();
                        }
                    }
                });
            } else {
                findViewById.setVisibility(8);
            }
            ImageViewTouch imageViewTouch = (ImageViewTouch) view.findViewById(C17369R.C17372id.image_view);
            imageViewTouch.setDisplayType(ImageViewTouchBase.DisplayType.FIT_TO_SCREEN);
            Point a = C17391e.m18480a(item.m18429a(), getActivity());
            if (item.m18425d()) {
                C17402c.m18420a().f55268p.mo18531b(getContext(), a.x, a.y, imageViewTouch, item.m18429a());
            } else {
                C17402c.m18420a().f55268p.mo18533a(getContext(), a.x, a.y, imageViewTouch, item.m18429a());
            }
        }
    }

    /* renamed from: a */
    public void m18361a() {
        if (getView() != null) {
            ((ImageViewTouch) getView().findViewById(C17369R.C17372id.image_view)).m15006c();
        }
    }
}
