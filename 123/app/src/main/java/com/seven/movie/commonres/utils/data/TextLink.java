package com.seven.movie.commonres.utils.data;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class TextLink {
    public void textClick(Context context, TextView textView) {
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        String charSequence = textView.getText().toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.clearSpans();
        LinkedList<String> links = new TextUrlPattern().getLinks(charSequence);
        for (int i = 0; i < links.size(); i++) {
            String str = links.get(i);
            MyURLSpan myURLSpan = new MyURLSpan(str, context);
            int indexOf = charSequence.indexOf(str);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(myURLSpan, indexOf, str.length() + indexOf, 34);
            }
        }
        textView.setText(spannableStringBuilder);
    }

    /* loaded from: classes10.dex */
    private class MyURLSpan extends ClickableSpan {
        private Context mContext;
        private String mUrl;
        private long time = 0;

        public MyURLSpan(String str, Context context) {
            this.mContext = context;
            this.mUrl = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (System.currentTimeMillis() - this.time >= 500) {
                this.time = System.currentTimeMillis();
                Uri parse = Uri.parse(this.mUrl);
                Context context = view.getContext();
                Intent intent = new Intent("android.intent.action.VIEW", parse);
                intent.putExtra("com.android.browser.application_id", context.getPackageName());
                try {
                    context.startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    Log.w("URLSpan", "Actvity was not found for intent, " + intent.toString());
                }
            }
        }
    }
}
