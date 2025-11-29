package com.wasai.apk.view;

import android.content.Context;
import android.graphics.Rect;
import android.support.p036v7.widget.AppCompatTextView;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class ExpandTextView extends AppCompatTextView {

    /* renamed from: b */
    boolean f23265b;

    /* renamed from: c */
    AbstractC6097a f23266c;

    /* renamed from: d */
    String f23267d = "";

    /* renamed from: e */
    final int f23268e = 4;

    /* renamed from: f */
    final String f23269f = "...";

    /* renamed from: com.wasai.apk.view.ExpandTextView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6097a {
        /* renamed from: a */
        void mo3657a();

        /* renamed from: b */
        void mo3656b();

        /* renamed from: c */
        void mo3655c();
    }

    public ExpandTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int lineStart;
        super.onMeasure(i, i2);
        if (!TextUtils.isEmpty(this.f23267d)) {
            StaticLayout staticLayout = new StaticLayout(this.f23267d, getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            int lineCount = staticLayout.getLineCount();
            if (lineCount <= 4) {
                setText(this.f23267d);
                AbstractC6097a aVar = this.f23266c;
                if (aVar != null) {
                    aVar.mo3655c();
                }
            } else if (this.f23265b) {
                setText(this.f23267d);
                AbstractC6097a aVar2 = this.f23266c;
                if (aVar2 != null) {
                    aVar2.mo3657a();
                }
            } else {
                float measureText = getPaint().measureText("...");
                String substring = this.f23267d.substring(staticLayout.getLineStart(3), staticLayout.getLineEnd(3));
                int length = substring.length() - 1;
                while (true) {
                    if (length < 0) {
                        length = 0;
                        break;
                    }
                    if (getPaint().measureText(substring.substring(length, substring.length())) >= measureText) {
                        break;
                    }
                    length--;
                }
                setText(this.f23267d.substring(0, lineStart) + (substring.substring(0, length) + "..."));
                AbstractC6097a aVar3 = this.f23266c;
                if (aVar3 != null) {
                    aVar3.mo3656b();
                }
                lineCount = 4;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < lineCount; i4++) {
                Rect rect = new Rect();
                staticLayout.getLineBounds(i4, rect);
                i3 += rect.height();
            }
            setMeasuredDimension(getMeasuredWidth(), i3 + getPaddingTop() + getPaddingBottom());
        }
    }

    /* renamed from: a */
    public void m3658a(String str, boolean z, AbstractC6097a aVar) {
        this.f23267d = str;
        this.f23265b = z;
        this.f23266c = aVar;
        setText(str);
    }

    public void setChanged(boolean z) {
        this.f23265b = z;
        requestLayout();
    }
}
