package com.seven.movie.commonres.utils.data;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.util.LinkedList;

public class TextLink {

    private class MyURLSpan extends ClickableSpan {
        private Context mContext;
        private String mUrl;
        private long time = 0;

        public MyURLSpan(String str, Context context) {
            this.mContext = context;
            this.mUrl = str;
        }

        public void onClick(android.view.View r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r0 = java.lang.System.currentTimeMillis();
            r2 = r5.time;
            r0 = r0 - r2;
            r2 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
            r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
            if (r4 >= 0) goto L_0x000e;
        L_0x000d:
            return;
        L_0x000e:
            r0 = java.lang.System.currentTimeMillis();
            r5.time = r0;
            r0 = r5.mUrl;
            r0 = android.net.Uri.parse(r0);
            r6 = r6.getContext();
            r1 = new android.content.Intent;
            r2 = "android.intent.action.VIEW";
            r1.<init>(r2, r0);
            r0 = r6.getPackageName();
            r2 = "com.android.browser.application_id";
            r1.putExtra(r2, r0);
            r6.startActivity(r1);	 Catch:{ ActivityNotFoundException -> 0x0032 }
            goto L_0x004c;
        L_0x0032:
            r6 = new java.lang.StringBuilder;
            r6.<init>();
            r0 = "Actvity was not found for intent, ";
            r6.append(r0);
            r0 = r1.toString();
            r6.append(r0);
            r6 = r6.toString();
            r0 = "URLSpan";
            android.util.Log.w(r0, r6);
        L_0x004c:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.data.TextLink.MyURLSpan.onClick(android.view.View):void");
        }
    }

    public void textClick(Context context, TextView textView) {
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        Object charSequence = textView.getText().toString();
        CharSequence spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.clearSpans();
        LinkedList links = new TextUrlPattern().getLinks(charSequence);
        for (int i = 0; i < links.size(); i++) {
            String str = (String) links.get(i);
            MyURLSpan myURLSpan = new MyURLSpan(str, context);
            int indexOf = charSequence.indexOf(str);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(myURLSpan, indexOf, str.length() + indexOf, 34);
            }
        }
        textView.setText(spannableStringBuilder);
    }
}
