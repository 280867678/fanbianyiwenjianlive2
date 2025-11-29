package com.mh.webappStart.view;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.mh.webappStart.android_plugin_impl.adapter.ImagePager;

class CZImagePreviewOnWindow$1 implements Runnable {
    final /* synthetic */ CZImagePreviewOnWindow this$0;

    CZImagePreviewOnWindow$1(CZImagePreviewOnWindow cZImagePreviewOnWindow) {
        this.this$0 = cZImagePreviewOnWindow;
    }

    public void run() {
        FrameLayout frameLayout = this.this$0;
        CZImagePreviewOnWindow.access$002(frameLayout, new ImagePager(frameLayout.getContext(), CZImagePreviewOnWindow.access$100(this.this$0).getUrls(), CZImagePreviewOnWindow.access$200(this.this$0)));
        CZImagePreviewOnWindow.access$000(this.this$0).setMyClickListener(this.this$0);
        CZImagePreviewOnWindow.access$300(this.this$0).setAdapter(CZImagePreviewOnWindow.access$000(this.this$0));
        CZImagePreviewOnWindow cZImagePreviewOnWindow = this.this$0;
        CZImagePreviewOnWindow.access$402(cZImagePreviewOnWindow, CZImagePreviewOnWindow.access$500(cZImagePreviewOnWindow, CZImagePreviewOnWindow.access$100(cZImagePreviewOnWindow).getUrls(), CZImagePreviewOnWindow.access$100(this.this$0).getCurrent()));
        CZImagePreviewOnWindow.access$300(this.this$0).setCurrentItem(CZImagePreviewOnWindow.access$400(this.this$0));
        TextView access$700 = CZImagePreviewOnWindow.access$700(this.this$0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(CZImagePreviewOnWindow.access$400(this.this$0) + 1);
        stringBuilder.append("/");
        stringBuilder.append(CZImagePreviewOnWindow.access$600(this.this$0));
        access$700.setText(stringBuilder.toString());
        if (CZImagePreviewOnWindow.access$600(this.this$0) <= 1) {
            CZImagePreviewOnWindow.access$700(this.this$0).setVisibility(8);
        } else {
            CZImagePreviewOnWindow.access$700(this.this$0).setVisibility(0);
        }
    }
}
