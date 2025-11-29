package com.seven.movie.lvideo.mvp.ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

class ReportActivity$1 implements TextWatcher {
    final /* synthetic */ ReportActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    ReportActivity$1(ReportActivity reportActivity) {
        this.this$0 = reportActivity;
    }

    public void afterTextChanged(Editable editable) {
        TextView textView = this.this$0.tvUserSize;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(editable.length());
        stringBuilder.append("/200");
        textView.setText(stringBuilder.toString());
        ReportActivity.access$000(this.this$0);
    }
}
