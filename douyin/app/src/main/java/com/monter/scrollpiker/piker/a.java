package com.monter.scrollpiker.piker;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.monter.scrollpiker.R;

/* compiled from: DefaultItemViewProvider.java */
/* loaded from: classes2.dex */
public class a implements c<String> {
    @Override // com.monter.scrollpiker.piker.c
    public void a(@NonNull View view, int i) {
    }

    @Override // com.monter.scrollpiker.piker.c
    public int a() {
        return R.layout.scroll_picker_default_item_layout;
    }

    public void a(@NonNull View view, @Nullable String str) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        textView.setText(str);
        view.setTag(str);
        textView.setTextSize(18.0f);
    }

    @Override // com.monter.scrollpiker.piker.c
    public void a(@NonNull View view, boolean z) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        textView.setTextSize(z ? 18.0f : 14.0f);
        textView.setTextColor(Color.parseColor(z ? "#ED5275" : "#000000"));
    }
}
