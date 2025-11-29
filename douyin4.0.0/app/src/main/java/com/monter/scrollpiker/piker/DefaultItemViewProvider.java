package com.monter.scrollpiker.piker;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.monter.scrollpiker.C5087R;

/* renamed from: com.monter.scrollpiker.piker.a */
/* loaded from: classes2.dex */
public class DefaultItemViewProvider implements IViewProvider<String> {
    @Override // com.monter.scrollpiker.piker.IViewProvider
    /* renamed from: a */
    public void mo12316a(@NonNull View view, int i) {
    }

    @Override // com.monter.scrollpiker.piker.IViewProvider
    /* renamed from: a */
    public int mo12317a() {
        return C5087R.C5090layout.scroll_picker_default_item_layout;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo12315a(@NonNull View view, @Nullable String str) {
        TextView textView = (TextView) view.findViewById(C5087R.C5089id.tv_content);
        textView.setText(str);
        view.setTag(str);
        textView.setTextSize(18.0f);
    }

    @Override // com.monter.scrollpiker.piker.IViewProvider
    /* renamed from: a */
    public void mo12314a(@NonNull View view, boolean z) {
        TextView textView = (TextView) view.findViewById(C5087R.C5089id.tv_content);
        textView.setTextSize(z ? 18.0f : 14.0f);
        textView.setTextColor(Color.parseColor(z ? "#ED5275" : "#000000"));
    }
}
