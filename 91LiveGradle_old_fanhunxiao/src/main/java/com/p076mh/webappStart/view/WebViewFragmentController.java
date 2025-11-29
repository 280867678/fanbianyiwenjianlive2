package com.p076mh.webappStart.view;

import android.view.View;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.p076mh.webappStart.util.MainHandler;

/* renamed from: com.mh.webappStart.view.WebViewFragmentController */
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
                /* class com.p076mh.webappStart.view.WebViewFragmentController.RunnableC23261 */

                public void run() {
                    WebViewFragmentController.this.webViewFragment.getContentView().removeView(WebViewFragmentController.this.view);
                    WebViewFragmentController.this.isRemoved = true;
                }
            });
        }
    }
}
