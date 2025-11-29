package com.mh.webappStart.view;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.mh.webappStart.android_plugin_impl.adapter.ImagePager;

class CZImagePreviewOnWebViewFragment$1 implements Runnable {
    final /* synthetic */ CZImagePreviewOnWebViewFragment this$0;

    CZImagePreviewOnWebViewFragment$1(CZImagePreviewOnWebViewFragment cZImagePreviewOnWebViewFragment) {
        this.this$0 = cZImagePreviewOnWebViewFragment;
    }

    public void run() {
        FrameLayout frameLayout = this.this$0;
        CZImagePreviewOnWebViewFragment.access$002(frameLayout, new ImagePager(frameLayout.getContext(), CZImagePreviewOnWebViewFragment.access$100(this.this$0).getUrls(), CZImagePreviewOnWebViewFragment.access$200(this.this$0)));
        CZImagePreviewOnWebViewFragment.access$000(this.this$0).setMyClickListener(this.this$0);
        CZImagePreviewOnWebViewFragment.access$300(this.this$0).setAdapter(CZImagePreviewOnWebViewFragment.access$000(this.this$0));
        CZImagePreviewOnWebViewFragment cZImagePreviewOnWebViewFragment = this.this$0;
        CZImagePreviewOnWebViewFragment.access$402(cZImagePreviewOnWebViewFragment, CZImagePreviewOnWebViewFragment.access$500(cZImagePreviewOnWebViewFragment, CZImagePreviewOnWebViewFragment.access$100(cZImagePreviewOnWebViewFragment).getUrls(), CZImagePreviewOnWebViewFragment.access$100(this.this$0).getCurrent()));
        CZImagePreviewOnWebViewFragment.access$300(this.this$0).setCurrentItem(CZImagePreviewOnWebViewFragment.access$400(this.this$0));
        TextView access$700 = CZImagePreviewOnWebViewFragment.access$700(this.this$0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(CZImagePreviewOnWebViewFragment.access$400(this.this$0) + 1);
        stringBuilder.append("/");
        stringBuilder.append(CZImagePreviewOnWebViewFragment.access$600(this.this$0));
        access$700.setText(stringBuilder.toString());
        if (CZImagePreviewOnWebViewFragment.access$600(this.this$0) <= 1) {
            CZImagePreviewOnWebViewFragment.access$700(this.this$0).setVisibility(8);
        } else {
            CZImagePreviewOnWebViewFragment.access$700(this.this$0).setVisibility(0);
        }
    }
}
