package com.mh.webappStart.view;

import android.view.View;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.util.MainHandler;

public class WebViewFragmentController {
    private boolean isRemoved = false;
    private View view;
    private IWebFragmentController webViewFragment;

    public WebViewFragmentController(IWebFragmentController iWebFragmentController, View view2) {
        this.webViewFragment = iWebFragmentController;
        this.view = view2;
        this.isRemoved = false;
    }

    public void remove() {
        if (!this.isRemoved) {
            MainHandler.getInstance().post(new Runnable() {
                /* class com.mh.webappStart.view.WebViewFragmentController.AnonymousClass1 */

                public void run() {
                    WebViewFragmentController.this.webViewFragment.getContentView().removeView(WebViewFragmentController.this.view);
                    WebViewFragmentController.this.isRemoved = true;
                }
            });
        }
    }
}
